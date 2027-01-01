# Development Roadmap

## 0. Baseline
- [x] Confirm repository exists and is writable through repository metadata.
- [ ] Commit project scope and evidence policy.
- [ ] Record verified official device specifications and sources.
- [ ] Verify Android 15 audio-effect APIs and device routing behavior.

## 1. Technical validation
- [ ] Confirm exact Realme Buds T500 Pro model and firmware details.
- [ ] Check for a trustworthy exact-model measurement or AutoEq profile.
- [ ] Determine whether Android audio effects can attach to intended playback sessions on Redmi 15C.
- [ ] Document behavior when other apps or the system own audio sessions.
- [ ] Select minimum Android version based on API support.

## 2. Android foundation
- [ ] Create a buildable Kotlin Android project.
- [ ] Add Gradle wrapper and reproducible build configuration.
- [ ] Add basic navigation and persistent settings.
- [ ] Add tests for EQ math, gain staging, and preset serialization.

## 3. Audio engine
- [ ] Implement graphic EQ.
- [ ] Implement parametric EQ if supported by the selected audio path.
- [ ] Add preamp and output headroom controls.
- [ ] Add clipping and invalid-value safeguards.
- [ ] Handle audio-effect lifecycle and failures safely.

## 4. User experience
- [ ] Add a studio/neutral starting listening preset, clearly labelled as non-measurement-derived unless verified.
- [ ] Add custom preset save, rename, duplicate, and delete.
- [ ] Add Bluetooth connection awareness.
- [ ] Add per-device preset selection where Android permits reliable identification.

## 5. QA and release
- [ ] Build and install on Redmi 15C / Android 15.
- [ ] Test with Realme Buds T500 Pro across playback apps.
- [ ] Test clipping, stability, latency, and audio interruptions.
- [ ] Document tested apps, limitations, and reproducible results.
- [ ] Prepare signing, privacy disclosures, and release assets.

## Evidence rule

Never label an EQ curve as AutoEq, measured, or scientifically corrected unless the source and exact headphone-model match have been verified.
