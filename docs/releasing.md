# Releasing

The Android app and the Mac app are released on their own. Phones look for updates in the release GitHub marks as **Latest**, so that mark must always stay on an Android release.

## Android

`android/release.sh 1.3 "What is new"` builds the version, checks its signature and number, and publishes it as `v1.3` with `BloodyTube.apk` and `latest.json`. With `DRY=1` it stops before anything goes online. Only the key whose fingerprint is in `android/release.key.sha256` can sign an update that phones accept. Never commit that key.

For releases from this repository's GitHub Actions, push a version tag such as `v1.3.0` or run **Android release** manually with the version tag to publish. A manual run builds the ref selected when dispatching the workflow and creates or updates the corresponding release. The workflow publishes `BloodyTube.apk` and `latest.json` to this repository's release and points that build's updater feed here. To keep subsequent APKs installable as updates, configure the repository secrets `ANDROID_KEYSTORE_BASE64`, `ANDROID_KEYSTORE_PASSWORD`, `ANDROID_KEY_ALIAS`, and `ANDROID_KEY_PASSWORD` before the first release. Without them the workflow uses Gradle's debug signing key; that APK can be installed after removing an app signed with a different key, but it is not suitable for upgrading a previously released build.

## Mac

```sh
VERSION=1.1.0 scripts/package-macos
(cd out && shasum -a 256 BloodyTube.dmg > BloodyTube.dmg.sha256)
gh release create mac-v1.1.0 --latest=false out/BloodyTube.dmg out/BloodyTube.dmg.sha256 out/ffmpeg/ffmpeg-9.1.tar.xz
```

`--latest=false` matters: without it phones stop finding updates. The FFmpeg source goes along because its license asks for it. Afterwards change the Mac links in the README.

Run `scripts/live-check` first: it plays a real song on your own connection.

The app is signed for no one in particular, so macOS asks people to confirm it once. With a paid Developer ID, `CODESIGN_IDENTITY`, `NOTARY_KEY` and `NOTARY_ISSUER` make `scripts/package-macos` sign and notarize it, and `UPDATER=1` adds the updater, which needs such a signature.
