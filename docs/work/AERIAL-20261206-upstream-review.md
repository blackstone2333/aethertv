# AERIAL-20261206-upstream-review

Status: complete
Owner: desktop worktree
Branch: `codex/aerial/aerial-20261102-desktop-independent`

## Spec

Review the upstream range `844535af..fa8b978c` through the v2.25 release. Preserve the
`com.dangbei.tvlauncher` package, `app.orchard.tv` namespace, Java 17, Android 5/6 compatibility,
the local update channel, the independent-player boundary, and product version `0.3.1 / 106`.

## Selected

| Upstream commit | Decision | Local scope |
| --- | --- | --- |
| `f05f4117` | Selected, adapted | Use a host-scoped Apple-root HTTPS data source on Android 5/6 for Aerial playback and prefetch. Keep hostname verification, reject non-Apple URLs, and leave Android 7+ HTTP fallback behavior intact. Disable legacy platform frame retrieval where the bundled TLS connection cannot be used. |
| `61862011` | Selected, adapted | Make the manual screensaver start a single cancellable callback. A new key or touch cancels the pending start. |
| `00ac0fd8` | Selected, adapted | Let deliberate source and firmware shortcut launches remain in front of Home Guard until they leave. This covers the existing Xiaomi Kids shortcut without changing the default Home. |

## Deferred or skipped

- `9a3bd7c8` JMGO/VIMGO light-engine reflection is device-specific and has no local capability
  evidence. It remains a candidate for a projector-specific package.
- `0501ce0a` Sony setup Home filtering has no F3 or local device evidence and changes the Guard
  candidate set. It remains deferred for a dedicated Guard review.
- `71c7ea07`, `24186ef8`, and `4e85f78e` are Cultraview, OPPO, and Xiaomi Droidlogic source
  routes. They require vendor hardware validation and do not affect the desktop's current target.
- `5dd88579` targets the upstream Kids phone page, while this desktop's web surface has no matching
  `kidsPinForm` implementation.
- `a78b47ca` only changes the upstream self-test script. It does not alter the desktop runtime.
- `776ce4d6`, `26a0ef66`, `3eff0a16`, `9e61cdfe`, `98a5719c`, and `fa8b978c` are handoff,
  documentation, release metadata, or version changes. The local product remains `0.3.1 / 106`.

## Evidence

- `git fetch upstream --prune` advanced `upstream/main` from `844535af` to `fa8b978c` and fetched
  tag `v2.25`.
- `git diff --check` passed.
- `ANDROID_HOME=/Users/black/Library/Android/sdk JAVA_HOME=/opt/homebrew/opt/openjdk@17
  ./gradlew :app:testStandardDebugUnitTest --tests app.orchard.tv.wallpaper.LegacyAerialDataSourceTest`
  passed.
- `JAVA_HOME=/opt/homebrew/opt/openjdk@17 ANDROID_HOME=/Users/black/Library/Android/sdk
  ./tools/check-project-rules.sh`: passed.
- `./gradlew :app:testStandardDebugUnitTest :app:testGuardDebugUnitTest`: passed.
- `./gradlew assembleStandardRelease assembleGuardRelease`: passed.
- `aapt2` badging/XML and `apksigner verify --print-certs` checks passed. Both APKs use
  `com.dangbei.tvlauncher`, versionCode `106`, minSdk `21`, `app.orchard.tv.MainActivity`, the
  signed `LegacyMediaProvider`, and the expected Standard HOME versus Guard no-HOME split. No
  player implementation entries were present.
- Android 5/6 runtime, Android 5/6 network behavior, and当贝 F3 HOME/遥控器/待机 behavior remain
  pending hardware verification.
- No player worktree, root module, default Home, accessibility service, system app, user data,
  signing material, or `local/` file was changed.

## Verification boundary

The new Apple HTTPS path and shortcut/remote timing behavior are **未验证** on 当贝 F3 and Android
5/6 hardware. Phone or host-side test success does not establish TV evidence.
