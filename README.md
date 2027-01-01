# Realme T500 Audiophile EQ

An Android equalizer project focused on the **Realme Buds T500 Pro**, targeting clear, balanced, natural sound.

## Project status

**Stage:** Planning and technical validation

The repository is initialized. The Android application scaffold and audio-processing implementation have not yet been added.

## Product goals

- Neutral, detailed listening without excessive bass or harsh treble.
- Configurable graphic and parametric equalization.
- Preamp control and clipping-aware gain handling.
- Offline custom preset management.
- Bluetooth device awareness and device-specific settings where Android permits.
- Honest disclosure of Android audio-routing limitations; no unsupported promise of universal system-wide EQ.

## Target test setup

- Phone: Redmi 15C
- Android: Android 15
- Earphones: Realme Buds T500 Pro

Specifications, codec compatibility, and actual audio-effect routing behavior will be verified before being treated as confirmed.

## Measurement integrity

No AutoEq-derived or measurement-corrected profile will be claimed for this exact earphone model until a reliable exact-model measurement/profile is verified. Initial tuning will be labelled as an adjustable listening preset, not an objective correction.

## Milestones

1. Verify specifications, Android audio-effect APIs, and routing constraints.
2. Establish a reproducible Kotlin Android project.
3. Implement EQ, preamp, and clipping safeguards.
4. Build preset management and Bluetooth-device awareness.
5. Test on the Redmi 15C with the T500 Pro and document limitations.

See [docs/ROADMAP.md](docs/ROADMAP.md) for the detailed task list.
