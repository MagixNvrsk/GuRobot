# GuRobot Android modernization

This repository preserves the original GuRobot 1.0.1 APK analysis and contains a modern Android reconstruction under `modern/`.

## Documentation entry point

**Read [REVERSE_ENGINEERING_INDEX.md](REVERSE_ENGINEERING_INDEX.md) first.**

The index links the reverse-engineering evidence, recovered protocols, backend API catalogue, feature inventory, native library analysis and current implementation status.

## Branch policy

- Original baseline: `main` (preserve unchanged).
- Active reconstruction: `android-modernization`.

## Important

The `recovered/` directory is forensic output from Apktool/JADX and the formatted original JavaScript bundle. It is not the original source project. Treat it as read-only reference material. Implement maintainable code under `modern/`.

The original APK contains exposed legacy configuration and uses insecure legacy transport patterns. Do not copy embedded tokens, disable TLS validation, or log passwords. See the security notes in the documentation index.
