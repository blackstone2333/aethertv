# AERIAL-20261208-upstream-review

Status: complete
Owner: desktop worktree
Branch: `codex/aerial/aerial-20261102-desktop-independent`

## Spec

Review the upstream range `fa8b978c..d38f1f59` through v2.27. Preserve the
`com.dangbei.tvlauncher` package, `app.orchard.tv` namespace, Java 17, Android 5/6 compatibility,
the local update channel, the independent-player boundary, and product version `0.3.1 / 106`.

## Decisions

| Upstream commit | Decision | Local scope and boundary |
| --- | --- | --- |
| `a4ad6276` | Skipped | Upstream adds a `FilmKeyFrame` MediaCodec-name fallback. The desktop already uses its own `FrameReader`/`MediaMetadataRetriever` chain with Lite, same-frame glass, and single-decoder rules. There is no local `FilmKeyFrame` implementation to patch without creating a second frame path. |
| `edf6a288` | Skipped | Fire OS's `MainSettingsActivity` is not present in the target Android 5/6 desktop boundary and has no capability evidence. |
| `aa22a2fc` | Skipped | JMGO Android 13 Home-task behavior is outside the F3 Android 6 target and would change the guarded Home candidate chain. |
| `bdd64f55` | Deferred | Reopening Aerial after an external task closes its Home changes `MainActivity`/HomeGuard lifecycle timing. It needs a separate local Guard state review and Android 5/6 regression, so it is not copied into maintenance. |
| `cb245c0e` | Skipped | Hisense VIDAA HDMI release and backlight range are device-specific and have no local capability path. |
| `55ed03f1` | Deferred | Gamepad crash attribution is useful, but the local remote/input filtering chain differs. It needs a focused input package before changing HomeGuard behavior. |
| `d1067cf3` | Selected, adapted | Applied only the lifecycle/resource-safety pieces that match the local desktop. `MainActivity` now retains and removes both draw listeners and clears its delayed callbacks on destruction. Guard rebind scheduling uses the application context so a delayed callback does not retain the Activity. The local bitmap recycling and transient-cache release paths were already equivalent and were not duplicated. |
| `2741fdf4`, `5f6673dc`, `f41462a7`, `ca5077f5`, `d38f1f59` | Skipped | README, handoff, version, release and metadata changes do not enter the local desktop product. The local version remains `0.3.1 / 106`. |

## Evidence

- The desktop worktree is `/Users/black/.codex/worktrees/aethertv-desktop/AetherTV` on the expected
  branch. It was clean before this review and no player worktree or shared test device was touched.
- `git fetch upstream --prune` advanced `upstream/main` from `fa8b978c` to `d38f1f59`, including v2.26 and v2.27.
- `git diff --check` passed after the adapted lifecycle cleanup.
- `JAVA_HOME=/opt/homebrew/opt/openjdk@17 ANDROID_HOME=/Users/black/Library/Android/sdk
  ./tools/check-project-rules.sh` passed.
- `JAVA_HOME=/opt/homebrew/opt/openjdk@17 ANDROID_HOME=/Users/black/Library/Android/sdk
  ./gradlew :app:testStandardDebugUnitTest :app:testGuardDebugUnitTest` passed.
- `JAVA_HOME=/opt/homebrew/opt/openjdk@17 ANDROID_HOME=/Users/black/Library/Android/sdk
  ./gradlew assembleStandardRelease assembleGuardRelease` passed.
- APK badging and manifest inspection passed. Both APKs use `com.dangbei.tvlauncher`,
  `app.orchard.tv.MainActivity`, and versionCode `106`; Standard retains HOME/Leanback filters,
  Guard retains Leanback without HOME, and both include the signed read-only
  `LegacyMediaProvider`. `apksigner verify --print-certs` passed for both outputs. No player
  implementation entries were present.
- No default Home, stock launcher, accessibility list, user data, signing material, `local/` file,
  or independent player source was changed.

## Verification boundary

The adapted cleanup is host/build evidence only. Android 5/6 runtime behavior,当贝 F3 HOME,
HomeGuard, remote, HDMI, screensaver and memory outcomes remain **未验证**. The upstream AOSP
software-decoder fallback is also **未验证** on hardware because it was not applicable to the
local MediaMetadataRetriever frame path.
