#!/usr/bin/env bash
set -euo pipefail

ROOT_DIR="$(cd "$(dirname "$0")/.." && pwd)"
cd "$ROOT_DIR"

VERSION_INFO="$(./gradlew -q :app:printVersionInfo)"
VERSION_CODE=$(printf "%s" "$VERSION_INFO" | awk -F= '/versionCode/ {print $2}')
VERSION_NAME=$(printf "%s" "$VERSION_INFO" | awk -F= '/versionName/ {print $2}')

if [[ -z "$VERSION_CODE" || -z "$VERSION_NAME" ]]; then
  echo "Unable to resolve versionCode/versionName from Gradle output." >&2
  exit 1
fi

RELEASE_DIR="publishing_assets/releases/v${VERSION_NAME}"
mkdir -p "$RELEASE_DIR"

./gradlew clean :app:bundleRelease :app:assembleRelease

cp "app/build/outputs/bundle/release/app-release.aab" "$RELEASE_DIR/HealthEducationApp-v${VERSION_NAME}.aab"
cp "app/build/outputs/apk/release/app-release.apk" "$RELEASE_DIR/HealthEducationApp-v${VERSION_NAME}.apk"

cat <<EOF > "$RELEASE_DIR/release_info.md"
# Health Education App v${VERSION_NAME}

- versionCode: ${VERSION_CODE}
- versionName: ${VERSION_NAME}
- artifacts:
  - aab: HealthEducationApp-v${VERSION_NAME}.aab
  - apk: HealthEducationApp-v${VERSION_NAME}.apk
- publishing_assets: includes all files under \`publishing_assets\` (screenshots, feature graphic, privacy policy, store copy)
- next steps:
  1. Upload the artifacts above to the Play Console or another Android storefront.
  2. Reuse assets at \`publishing_assets/play_store\` during submission for summaries and screenshots.
  3. Tag this commit (for example, \`git tag v${VERSION_NAME}\`) to make the release traceable.
EOF

echo "Release artifacts and metadata ready in $RELEASE_DIR"
