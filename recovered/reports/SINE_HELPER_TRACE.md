# Native sine helper trace — GU101 acoustic encoder

Status: instruction evidence recorded; the arithmetic port is not yet certified.

Source: `recovered/reports/SOUND_LIBRARY_DISASSEMBLY.md`, Thumb listing for the original `armeabi/libsound.so`, helper entry at `0x3790`.

## Function boundary correction

The function starts at `0x3790`. Address `0x3706` is a call site / sample-loop location, not the helper entry. The helper uses the signed 32-bit divide veneer at `0x63F4` (target `0x3A44`) and the low-64-bit multiply veneer at `0x6594` (target `0x4A0C`).

## Recovered control-flow prefix

```asm
3790: push {r4, r5, r6, r7, lr}
3792: add  r7, sp, #0xc
3794: sub  sp, #0x1c
3796: ldr  r4, [pc, #0xe4]       ; period literal 0x32440
3798: movs r1, r4
379a: bl   0x63f4               ; signed division helper
379e: adds r2, r1, r4          ; normalized candidate
37a0: cmp  r1, #0
37a2: blt  0x37a6
37a4: movs r2, r1
37a6: ldr  r0, [pc, #0xd8]     ; half-turn limit
37a8: adds r0, r2, r0
37aa: ldr  r1, [pc, #0xd8]     ; compare boundary
37ac: cmp  r2, r1
37ae: bgt  0x37b2
37b0: movs r0, r2
...
37b2: movs r4, #1
37b4: lsls r2, r4, #0xe       ; Q15 rounding bias 0x4000
37b6: str  r2, [sp, #0x18]
37b8: ldr  r2, [pc, #0xcc]    ; polynomial coefficient literal
37ba: str  r2, [sp, #0x10]
37bc: ldr  r2, [pc, #0xcc]    ; polynomial coefficient literal
37be: str  r2, [sp, #0x14]
...
37e4: lsrs r0, r1, #0xf
37e6: asrs r3, r1, #0x1f
37e8: lsls r6, r3, #0x11
37ea: orrs r6, r0
37ec: lsls r0, r1, #0x11
37ee: str  r0, [sp, #0x4]
37f0: movs r2, r1
37f2: str  r2, [sp, #0x8]
37f4: movs r1, r6
37f6: bl   0x6594               ; low-64-bit multiply
...
```

The listing continues with a sequence of 64-bit multiplies, carry propagation, Q15 rounding-bias additions, sign application and signed-16-bit saturation through `0x3878`. The two coefficient literals and every intermediate register pair still need a full operand-by-operand transcription before a bit-exact TypeScript implementation is justified.

## Confirmed surrounding PCM structure

- The observed wrapper emits mono signed 16-bit PCM at 32,000 Hz, 2,048 samples per synthesis block.
- The phase accumulator resets at the beginning of each block and advances by the selected frequency per sample.
- The block-position angle is derived from `sampleIndex * 0x32440 / (sampleCount - 1)`.
- The tone angle is derived from `phaseAccumulator * 0x32440 / sampleRate`.
- The Q15 window constants are `0x451f` and `0x3ae1`; the final sample path includes Q15 rounding and signed-16-bit clamping.

## Validation gate

Do not use the reconstructed math to generate credentials or expose pairing in the app until:

1. The entire `0x3790–0x387A` helper is transcribed, including signed register-pair meanings and 32/64-bit overflow behavior.
2. The original JNI fixture produces a golden WAV using dummy strings on compatible ARMv7 hardware.
3. The TypeScript implementation matches every PCM sample of the native WAV for multiple deterministic inputs.
4. The generated signal is tested against the physical GU101 and its UUID response is observed.

This trace is evidence documentation only; it does not claim that the encoder is complete.
