# Native sine helper trace — GU101 acoustic encoder

Status: Thumb sequence transcribed and ported instruction-for-instruction; native golden-PCM comparison remains outstanding.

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


## Full arithmetic trace: 0x37e4–0x3876

The focused ARMv7 artifact provides the complete Thumb encodings and literal pool. The constant words are:

| Address | Signed value | Use |
|---|---:|---|
| 0x387c | 0x32440 | full angle period |
| 0x3880 | -0x19220 | half-turn subtraction |
| 0x3884 | 0x19220 | half-turn comparison |
| 0x3888 | -32768 | output minimum |
| 0x388c | 32767 | output maximum |
| 0x3890 | 0xc911 | positive fold threshold |
| 0x3894 | -0xc910 | negative fold threshold |
| 0x3898 | -0x19220 | quadrant reflection |
| 0x389c | -5460 | cubic coefficient |

The quintic coefficient is materialized as `0x111 = 273` by `movs r2,#0xff; adds r2,#0x12`.

The multiply veneer at 0x6594 reaches the ARM helper at 0x4a0c. Its decoded body is:

```asm
4a0c: push {r4, r5, lr}
4a10: umull r4, r5, r2, r0
4a14: mul   r2, r1, r2
4a18: mla   r1, r3, r0, r2
4a1c: mov   r0, r4
4a20: add   r1, r1, r5
4a24: pop   {r4, r5, pc}
```

This is the low 64 bits of a 64×64-bit product: `low = low32(a)*low32(b)`; `high = high32(low product) + high32(a)*low32(b) + low32(a)*high32(b)`, modulo 2^32. It does not retain the high×high term.

The Thumb body now has an executable register-level interpretation:

1. 0x37e4–0x37f4 form the signed 64-bit representation of `x * 2^17`, preserving the carry from `LSLS #17`.
2. 0x37f6–0x3802 multiply that value by signed `x`; the high word plus the incoming carry becomes the square intermediate.
3. 0x3804–0x3814 multiply `x * 2^17` by the signed square intermediate; the high word plus the carry from `ASRS #31` becomes the cube intermediate.
4. 0x3816–0x3828 multiply square by cube, then construct the shifted Q15 fifth-power intermediate, including the carry from `LSLS #17`.
5. 0x382a–0x383e multiply by +273 and round with +0x4000 before the arithmetic Q15 shift.
6. 0x3840–0x3856 multiply the cube intermediate by -5460 and apply the same rounding/shift.
7. 0x3858–0x3866 add the original folded angle and both polynomial terms, then apply the saved quadrant sign.
8. 0x3868–0x3876 clamp to signed 16-bit bounds.

The production-side TypeScript translation is `modern/src/services/acousticSinePolynomial.ts`. It uses BigInt only to reproduce the native low-64-bit multiply and explicitly models the ARM carry flag at each `ADCS` boundary. It does not call floating-point `Math.sin()`.

## Validation boundary

The implementation is instruction-faithful to the available Thumb listing and decoded multiply helper. Unit vectors test the port deterministically, but they are **not** a substitute for native equivalence. The original JNI fixture has not yet supplied a golden WAV, so PCM sample-for-sample equivalence and recognition by the physical GU101 remain unverified. Keep the credential encoder and pairing UI gated until that comparison is completed.
