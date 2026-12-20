#!/usr/bin/env bash
set -euo pipefail

ROOT="$(cd "$(dirname "$0")/.." && pwd)"
WORK="$ROOT/.build-api15"
DIST="$ROOT/dist"
DECODED="$WORK/apktool"
UNSIGNED="$WORK/GuRobot-api15-unsigned.apk"
ALIGNED="$WORK/GuRobot-api15-aligned.apk"
KEYSTORE="$WORK/test-signing.jks"

rm -rf "$WORK" "$DIST"
mkdir -p "$WORK" "$DIST"
cp -a "$ROOT/recovered/apktool" "$DECODED"

# This compatibility experiment changes the SDK floor only in the temporary
# decoded copy. The checked-in project and source APK remain untouched.
python3 - "$DECODED/apktool.yml" <<'PY'
from pathlib import Path
import re, sys
p = Path(sys.argv[1])
s = p.read_text(encoding="utf-8")
s, count = re.subn(r"minSdkVersion:\\s*'16'", "minSdkVersion: '15'", s, count=1)
if count != 1:
    raise SystemExit("Expected exactly one sdkInfo.minSdkVersion: '16' in apktool.yml")
p.write_text(s, encoding="utf-8")
PY

# The recovered project contains a JPEG image stored under a .png filename.
# Apktool's resource compiler correctly rejects that mismatched file signature.
# Normalize that one temporary resource to a real PNG so resources can be rebuilt.
python3 - "$DECODED/res/drawable-mdpi-v4/src_assets_login_bg_screen.png" <<'PY'
from pathlib import Path
import sys
from PIL import Image
p = Path(sys.argv[1])
data = p.read_bytes()
if data.startswith(bytes.fromhex("ffd8ff")):
    from io import BytesIO
    with Image.open(BytesIO(data)) as im:
        im.load()
        im.save(p, format="PNG")
elif not data.startswith(bytes.fromhex("89504e470d0a1a0a")):
    raise SystemExit(f"Unexpected image signature for {p.name}")
PY

apktool b "$DECODED" -o "$UNSIGNED"
zipalign -p -f 4 "$UNSIGNED" "$ALIGNED"

keytool -genkeypair -noprompt \
  -keystore "$KEYSTORE" -storepass android -keypass android \
  -alias gurobot-api15-test -keyalg RSA -keysize 2048 -validity 3650 \
  -dname "CN=GuRobot API15 Test,O=Local Compatibility Experiment,C=US"

apksigner sign --ks "$KEYSTORE" --ks-pass pass:android --key-pass pass:android \
  --out "$DIST/GuRobot-1.0.1-android-4.0.3-test.apk" "$ALIGNED"

echo "Built test APK; original APK and recovered sources were not modified."
