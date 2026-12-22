import importlib.util
import struct
import tempfile
import unittest
import wave
from pathlib import Path

SCRIPT = Path(__file__).resolve().parents[1] / "scripts" / "compare_acoustic_pcm.py"
SPEC = importlib.util.spec_from_file_location("compare_acoustic_pcm", SCRIPT)
MODULE = importlib.util.module_from_spec(SPEC)
SPEC.loader.exec_module(MODULE)


def wav_data(samples, rate=32000):
    with tempfile.NamedTemporaryFile(suffix=".wav", delete=False) as handle:
        path = Path(handle.name)
    with wave.open(str(path), "wb") as out:
        out.setnchannels(1)
        out.setsampwidth(2)
        out.setframerate(rate)
        out.writeframes(struct.pack("<" + "h" * len(samples), *samples))
    return path


class PcmComparatorTests(unittest.TestCase):
    def test_identical_pcm_is_exact(self):
        a = wav_data([0, 1, -1, 32767, -32768])
        b = wav_data([0, 1, -1, 32767, -32768])
        try:
            result = MODULE.compare(MODULE.read_wav(a), MODULE.read_wav(b), 2)
            self.assertTrue(result["exact_pcm_match"])
            self.assertEqual(result["mismatch_count"], 0)
        finally:
            a.unlink()
            b.unlink()

    def test_reports_first_mismatch_and_block_metrics(self):
        a = wav_data([10, 20, 30, 40, 50])
        b = wav_data([10, 20, 31, 40, 55])
        try:
            result = MODULE.compare(MODULE.read_wav(a), MODULE.read_wav(b), 2)
            self.assertFalse(result["exact_pcm_match"])
            self.assertEqual(result["first_mismatch_sample"], 2)
            self.assertEqual(result["mismatch_count"], 2)
            self.assertEqual(result["blocks"][1]["mismatch_count"], 1)
        finally:
            a.unlink()
            b.unlink()

    def test_detects_sample_rate_difference(self):
        a = wav_data([1, 2], 32000)
        b = wav_data([1, 2], 44100)
        try:
            result = MODULE.compare(MODULE.read_wav(a), MODULE.read_wav(b), 2048)
            self.assertFalse(result["format_match"])
            self.assertFalse(result["exact_pcm_match"])
        finally:
            a.unlink()
            b.unlink()


if __name__ == "__main__":
    unittest.main()
