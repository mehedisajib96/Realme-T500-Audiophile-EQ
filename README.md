# Realme T500 Audiophile EQ

An Android equalizer project focused on the **Realme Buds T500 Pro**, targeting clear, balanced, natural sound.

## Project status

**Stage:** Android scaffold plus standalone DSP-core development

The Kotlin/Compose scaffold, EQ gain-staging helpers, and a standalone RBJ peaking-biquad sample processor are committed. The DSP primitive is not yet connected to Android playback. No successful Gradle build, unit-test run, APK, or device test has been verified.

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
