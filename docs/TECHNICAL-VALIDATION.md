# Technical Validation Notes

Last reviewed: 2027-01-01

## Verified: Android audio effects

- Android's `DynamicsProcessing` is an `AudioEffect` introduced in API level 28.
- It supports configurable processing stages including pre-EQ, multi-band compression, post-EQ, and a limiter.
- Android documents attaching this effect to a particular `AudioTrack` or `MediaPlayer` by supplying that player's audio session ID.
- Android documents global output-mix attachment using session ID 0 as deprecated for insert effects such as equalizer, bass boost, and virtualizer.
- Android 15 Compatibility Definition Document requires implementations declaring audio output support to support the DynamicsProcessing effect. This platform requirement does not prove that every third-party app's audio session can be controlled by this app, nor does it prove identical vendor behavior on every phone.

### Engineering consequence

The first implementation should be session-scoped and must report whether effect creation and control actually succeed. Do not advertise universal system-wide EQ. A separate playback path owned by this app may be considered later, but it is not a substitute for EQ across every other app.

## Verified: Realme Buds T500 Pro

The official realme product manual identifies:
- Product: realme Buds T500 Pro
- Model: RMA2502
- Bluetooth version: 6.1
- Bluetooth protocols: A2DP / AVRCP / HFP / BLE
- Listed codecs: LHDC / AAC / SBC

The official realme India store also lists the product as realme Buds T500 Pro.

### Still unverified

- Whether the user's exact Redmi 15C regional variant and firmware expose LHDC in Android Bluetooth codec negotiation.
- Whether HyperOS permits the desired effect attachment for each target playback app.
- Whether a reliable, exact RMA2502 measurement or AutoEq profile exists.
- Whether the user's earbuds firmware has changed audio behavior from the published manual.

No measured/AutoEq correction curve is claimed.

## Sources

1. Android Developers — DynamicsProcessing API: https://developer.android.com/reference/android/media/audiofx/DynamicsProcessing
2. Android Developers — AudioEffect API: https://developer.android.com/reference/android/media/audiofx/AudioEffect
3. Android Open Source Project — Android 15 Compatibility Definition Document, Audio Playback / Audio Effects: https://source.android.com/docs/compatibility/15/android-15-cdd
4. realme official manual (product model and codec table): https://image01.realme.net/general/20260611/17811457009743c02d40b57f34a7698ee3cdf3c93f6eb.pdf
5. realme official store: https://buy.realme.com/in/goods/800
