#!/usr/bin/env python3
"""Compare two mono/stereo PCM WAV files without resampling or lossy conversion.

The comparator reports container/format differences separately from PCM sample
differences. Exact equality is evaluated on decoded integer sample values.
"""
from __future__ import annotations

import argparse
import hashlib
import json
import math
import struct
import sys
import wave
from pathlib import Path
from typing import Any


def read_wav(path: Path) -> dict[str, Any]:
    with wave.open(str(path), "rb") as wav:
        params = {
            "channels": wav.getnchannels(),
            "sample_width": wav.getsampwidth(),
            "sample_rate": wav.getframerate(),
            "frames": wav.getnframes(),
            "compression": wav.getcomptype(),
        }
        raw = wav.readframes(wav.getnframes())
    if params["compression"] != "NONE":
        raise ValueError(f"{path}: compressed WAV ({params['compression']}) is unsupported")
    width = params["sample_width"]
    if width not in (1, 2, 3, 4):
        raise ValueError(f"{path}: unsupported PCM sample width {width}")
    if width == 1:
        samples = [b - 128 for b in raw]
    elif width == 2:
        count = len(raw) // 2
        samples = list(struct.unpack("<" + "h" * count, raw))
    elif width == 3:
        samples = []
        for i in range(0, len(raw), 3):
            value = raw[i] | (raw[i + 1] << 8) | (raw[i + 2] << 16)
            samples.append(value - (1 << 24) if value & (1 << 23) else value)
    else:
        count = len(raw) // 4
        samples = list(struct.unpack("<" + "i" * count, raw))
    digest = hashlib.sha256(raw).hexdigest()
    return {**params, "raw": raw, "samples": samples, "sha256_pcm": digest}


def compare(reference: dict[str, Any], candidate: dict[str, Any], block_frames: int) -> dict[str, Any]:
    fmt_keys = ("channels", "sample_width", "sample_rate", "compression")
    format_match = all(reference[k] == candidate[k] for k in fmt_keys)
    if reference["channels"] != candidate["channels"]:
        raise ValueError("Channel count differs; channel-wise comparison is not meaningful")
    if reference["sample_width"] != candidate["sample_width"]:
        raise ValueError("Sample width differs; normalize neither file silently")
    a, b = reference["samples"], candidate["samples"]
    common = min(len(a), len(b))
    mismatch = next((i for i in range(common) if a[i] != b[i]), None)
    errors = [b[i] - a[i] for i in range(common)]
    abs_errors = [abs(x) for x in errors]
    mse = (sum(x * x for x in errors) / common) if common else 0.0
    peak = max(abs_errors, default=0)
    rms = math.sqrt(mse)
    blocks = []
    for start in range(0, common, block_frames):
        end = min(start + block_frames, common)
        block_errors = errors[start:end]
        block_mismatches = sum(x != 0 for x in block_errors)
        blocks.append({
            "start_sample": start,
            "sample_count": end - start,
            "mismatch_count": block_mismatches,
            "max_abs_error": max((abs(x) for x in block_errors), default=0),
            "rms_error": math.sqrt(sum(x * x for x in block_errors) / max(1, len(block_errors))),
        })
    return {
        "format_match": format_match,
        "format": {k: reference[k] for k in fmt_keys},
        "candidate_format": {k: candidate[k] for k in fmt_keys},
        "reference_sample_count": len(a),
        "candidate_sample_count": len(b),
        "sample_count_compared": common,
        "sample_count_delta": len(b) - len(a),
        "exact_pcm_match": reference["raw"] == candidate["raw"] and format_match,
        "first_mismatch_sample": mismatch,
        "first_mismatch_frame": (mismatch // reference["channels"]) if mismatch is not None else None,
        "mismatch_count": sum(x != 0 for x in errors),
        "max_abs_error": peak,
        "rms_error": rms,
        "mean_error": (sum(errors) / common) if common else 0.0,
        "reference_pcm_sha256": reference["sha256_pcm"],
        "candidate_pcm_sha256": candidate["sha256_pcm"],
        "blocks": blocks,
    }


def main() -> int:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("reference", type=Path, help="Original libsound.so WAV")
    parser.add_argument("candidate", type=Path, help="Modern encoder WAV")
    parser.add_argument("--block-frames", type=int, default=2048,
                        help="Samples per channel per diagnostic block (default: 2048)")
    parser.add_argument("--json", type=Path, help="Also write the full report to this path")
    args = parser.parse_args()
    if args.block_frames <= 0:
        parser.error("--block-frames must be positive")
    try:
        report = compare(read_wav(args.reference), read_wav(args.candidate), args.block_frames)
    except (OSError, wave.Error, ValueError, EOFError, struct.error) as exc:
        print(f"ERROR: {exc}", file=sys.stderr)
        return 2
    rendered = json.dumps(report, indent=2, sort_keys=True)
    print(rendered)
    if args.json:
        args.json.write_text(rendered + "\n", encoding="utf-8")
    return 0 if report["exact_pcm_match"] else 1


if __name__ == "__main__":
    raise SystemExit(main())
