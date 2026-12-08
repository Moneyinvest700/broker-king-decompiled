# Bundled Flutter assets (assets/flutter_assets/)

From base APK of com.orangeleaf.bn v1.00.07:

- `.env`, `.env.production` — backend configuration. EXCLUDED from this repo on purpose (contains deployment URLs).
- `AssetManifest.bin`, `FontManifest.json`, `NativeAssetsManifest.json` — Flutter asset/font manifests.
- `assets/images/app_icon.png`, `assets/images/app_icon_padded.png` — app icon artwork.
- `assets/lottie-puzzle.lottie` — Lottie animation (waiting/processing screen).
- `fonts/MaterialIcons-Regular.otf` — Material icons font.
- `packages/cupertino_icons/assets/CupertinoIcons.ttf` — Cupertino icons font.
- `packages/flutter_map/lib/assets/flutter_map_logo.png` — flutter_map attribution logo.
- `shaders/ink_sparkle.frag`, `shaders/stretch_effect.frag` — Material shaders.
- `NOTICES.Z` — open-source license notices (lists every bundled dependency).

Native libraries (in the armeabi-v7a split, not published here): `libapp.so` (compiled Dart code), `libflutter.so` (Flutter engine), `libdartjni.so`, `libdatastore_shared_counter.so`.
