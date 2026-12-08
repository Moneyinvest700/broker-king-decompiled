# Broker King (com.orangeleaf.bn) — Decompiled Sources

Decompiled from the Android app **Broker King: Real Estate Deals**, package `com.orangeleaf.bn`.

**Source of these files:** XAPK of version **1.00.07** obtained from APKPure (identical file also served by APKCombo). Google Play currently lists a newer version (1.00.34); public mirrors only carry 1.00.07, so this dump is of 1.00.07. The XAPK contained the base APK plus the armeabi-v7a native split (which holds the compiled Flutter code), English/French resource splits and an mdpi asset split.

## What this app is

A Flutter app for real-estate brokers ("Orange Leaf" is the developer/company; the Dart package is `package:orange_leaf`). Brokers post property requirements and inventory, the backend computes matches between posts, and brokers unlock each other's contact details with an in-app coin balance. It includes team/workspace management (invite members, roles), project (builder) leads with brochures/master plans, loan leads, WhatsApp/phone integration, and push-notification deep links. See `DART_APP_ANALYSIS.md` for the full reconstructed feature list.

## Files in this repo

| File | What it is |
|---|---|
| `AndroidManifest.xml` | Decoded manifest of the base APK. Google Play licensing (pairip) entries removed; the application class restored to the app's own `BrokerKingApplication`. |
| `app_strings_xml.xml` | Android string resources. |
| `MainActivity.java` | The app's own Android activity (notification deep-link caching), decompiled with jadx. |
| `MyFirebaseMessagingService.java` | The app's own FCM service: full-screen "new match" alerts, deep links, coin-balance refresh. |
| `GeneratedPluginRegistrant.java` | Generated Flutter plugin registrant — lists every native plugin wired into the app. |
| `DART_APP_ANALYSIS.md` | Reconstruction of the Flutter/Dart layer: dependencies, architecture and the feature inventory recovered from the compiled Dart snapshot. |
| `app_strings_extract.txt` | App-specific strings (UI labels, log messages) extracted from the compiled Dart code — the raw evidence behind the analysis. |
| `FLUTTER_ASSETS.md` | List of the bundled Flutter assets. |

## Deliberately excluded (safety)

- `.env` and `.env.production` (backend URLs/secrets bundled in the app).
- All payment-gateway code and configuration (this build contains no Razorpay code; earlier builds did).
- Google Play licensing (pairip) wrapper code and its manifest entries.
- The compiled native libraries (`libapp.so`, `libflutter.so`). They are machine code, not source, and `libapp.so` embeds a Google/Firebase API key, so they are not published here.
- Third-party library code (Flutter engine, Firebase SDK, AndroidX, Kotlin stdlib, plugin glue).

## Honest limits

Flutter release builds compile Dart to native AOT machine code (`libapp.so`). There is no tool that turns that back into the original Dart source. What is recoverable — and included here — is the app's structure, dependencies, UI text, log messages and flow logic as strings, plus the complete native/Android layer. For an AI to understand exactly what the app does and how its screens and flows work, that is usually enough; exact Dart code is not recoverable from a release APK.
