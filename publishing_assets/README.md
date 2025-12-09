# Play Store Publishing Assets

## Icon
- Location: [`app/src/main/res/mipmap-anydpi-v26/ic_launcher.xml`](app/src/main/res/mipmap-anydpi-v26/ic_launcher.xml) (green square health icon)

## Feature Graphic
- [`publishing_assets/feature_graphic.svg`](publishing_assets/feature_graphic.svg) (1024x500 banner)

## Screenshots (Phone 1080x1920, minimum 2, up to 8 recommended)
- Generate from emulator/device:
  1. Home dashboard with tool grid
  2. IEC Generator with poster preview
  3. CVD Risk Assessment with calculator and graph
  4. Diabetes Risk (FINDRISC) assessment
  5. Mental Health (PHQ-9) screening
  6. Cancer Screening recommendations
  7. Personalized Advice Summary
  8. Counselling Chat interface
  9. Enhanced BMI & BP Calculator
  10. Resources screen with facts
  11. About screen with developer info

## Creator Info
- Name: Dr Siddalingaiah H S
- Title: Professor, Community Medicine
- Organization: Shridevi Institute of Medical Sciences and Research Hospital, Tumkur
- Email: hssling@yahoo.com
- Phone: 8941087719

## Version
- v2.0 (versionCode 2, versionName "2.0")

## Release Builds
- **APK**: `./gradlew app:assembleRelease`
  - Output: [`app/build/outputs/apk/release/app-release.apk`](app/build/outputs/apk/release/app-release.apk)
- **AAB** (recommended): `./gradlew app:bundleRelease`
  - Output: [`app/build/outputs/bundle/release/app-release.aab`](app/build/outputs/bundle/release/app-release.aab)

**Signing**: Already configured in [`app/build.gradle`](app/build.gradle)
using [`app/release-keystore.jks`](app/release-keystore.jks)

Upload to Play Console internal testing or production.

## Privacy & Safety
- Refer to the published policy in [`publishing_assets/privacy_policy.md`](publishing_assets/privacy_policy.md) for statements about offline-only use, the ad-free experience, and device-only storage.

## Release Automation
- Run [`scripts/prepare-release.sh`](../scripts/prepare-release.sh) after bumping `versionCode`/`versionName`; it builds both the release APK and AAB, copies them into `publishing_assets/releases/v<version>`, and records the metadata required for the Play Console or another Android storefront.
- Commit the generated `publishing_assets/releases/v<version>/release_info.md` so every published build stays version-controlled alongside the source code and play-store metadata.
