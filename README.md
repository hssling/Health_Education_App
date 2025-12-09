# Health Education App

This repository contains the Android code and publishing assets for the Health Education App, a self‑contained suite of calculators and learning resources for medical students, residents, and clinicians.

## Development

- **Build & run**: `./gradlew assembleDebug` or open the project in Android Studio.
- **Testing**: Run instrumentation tests with `./gradlew connectedAndroidTest` and unit tests with `./gradlew test`.
- **Versioning**: Update `app/build.gradle`’s `versionCode`/`versionName` before releasing.

## Publishing Assets

- All Play Store metadata, screenshots, feature graphics, and policies live under `publishing_assets`.
- `publishing_assets/play_store` holds working art assets for uploading directly to the Play Console.
- The `publishing_assets/privacy_policy.*` files describe the app’s offline data posture for both Play Console and any other Android storefront.

## Release Workflow

1. Use `scripts/prepare-release.sh` to build signed artifacts (`APK` + `AAB`), copy them into `publishing_assets/releases/v<version>`, and generate a `release_info.md` that captures the version code/name and file locations.
2. Upload the generated files (listed in `release_info.md`) together with the metadata folder under `publishing_assets` to the Play Console (or other Android store) while maintaining the same file tree in version control.
3. Tag the release (e.g., `git tag v2.0`) to keep a git-safe record of the published version.

```
./scripts/prepare-release.sh
git add publishing_assets/releases
git commit -m "Release vX.Y"
git tag vX.Y
git push && git push origin vX.Y
```

## Further Work

- For feature development, branch from `main`, keep `publishing_assets` in sync with the Play Console listing, and rerun `scripts/prepare-release.sh` each time you bump the version.
