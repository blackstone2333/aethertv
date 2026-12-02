# AERIAL-20261202-upstream-review

Status: complete
Owner: desktop worktree
Branch: `codex/aerial/aerial-20261102-desktop-independent`

## Spec

Review the upstream range `979e574a..9117ec28` through the `v2.23` release. Preserve
`com.dangbei.tvlauncher`, namespace `app.orchard.tv`, Java 17, Android 5/6 compatibility, the local
update channel, the independent-player boundary, and product version `0.3.1 / 106`.

## Plan

1. Verify the isolated desktop worktree, ownership, current changes, and the fetched upstream range.
2. Compare each product change with the local desktop implementation and apply only compatible fixes.
3. Run the focused tests, project-rule checks, both Release builds, and APK contract checks.
4. Record selected and skipped commits, the test-only correction, and the remaining device limits.

## Decisions

| Upstream commit | Decision | Local scope and boundary |
| --- | --- | --- |
| `2fca37e0` | Skipped | The Guard wake-back behavior requires the upstream `BootOpen` and standby timing state, which the local desktop does not have. |
| `b251ef2f` | Skipped | Reopening a boot app over a covering launcher depends on the missing `BootOpen` open-cycle and key suppression chain. |
| `77e9c61a` | Skipped | XGIMI GMUI light-engine HAL access has no local capability-detected backend or readback path. |
| `0a23da26` | Selected, adapted | Pass TCL `targetSource` names alongside the existing `targetSourceId` and `referer`. The mapping is a pure top-level helper so tests do not initialize Android-only `SystemProbe` state. |
| `6fdfb4ed` | Skipped | Xiaomi gamepad filtering requires the upstream gamepad/mouse input state chain and a matching HomeGuard regression path. |
| `0c03d81c` | Selected, adapted | Reuse the local `AerialSettings.liteMode` flag to skip continuous photo-screensaver Ken Burns scaling in Lite while retaining the dissolve and Full behavior. |
| `2672c71e` | Selected, adapted | Add Xiaomi 电视商城 to the root app's `UNLISTED_ENTRIES`, retaining exported/enabled checks before listing it. The Lite-only copy stays outside the desktop root. |
| `42f65dcf`, `7e573f55` | Skipped | Merge commits carry no independent desktop behavior beyond the product commits assessed here. |
| `900e3960`, `99720a19`, `5e1ce14b`, `9117ec28` | Skipped | Handoff, model tables, architecture, README, site and release metadata do not change the local desktop implementation or evidence. |
| `408524c6` | Skipped | Upstream version metadata conflicts with the local 0.3.x version rule and `versionCode 106`. |

## Status

The three selected fixes are implemented in `SystemState.kt`, `HomeScreen.kt`, `Screensaver.kt`, and
`Apps.kt`, with focused tests in `TclSourceNameTest.kt` and `AppsTest.kt`. The TCL name mapping uses
an anchored HDMI label match so unrelated labels containing digits are not converted. The product
version remains `0.3.1 / 106`. No player source, root module, default Home, accessibility service,
system app, user data, signing material, or `local/` file was changed.

## Evidence

- The desktop worktree is `/Users/black/.codex/worktrees/aethertv-desktop/AetherTV` on the expected
  `codex/aerial/aerial-20261102-desktop-independent` branch. Other worktrees were not modified.
- The existing fetched `upstream/main` ref is `9117ec28` with tag `v2.23`, and the reviewed range is
  `979e574a..9117ec28`. A later refresh attempt was blocked by the local proxy, so no fetched ref was
  overwritten.
- `JAVA_HOME=/opt/homebrew/opt/openjdk@17 ./tools/check-project-rules.sh`: passed.
- `git diff --check`: passed.
- `:app:testStandardDebugUnitTest` and `:app:testGuardDebugUnitTest` with `TclSourceNameTest` and
  `AppsTest`: passed after extracting the pure helper. The initial test failure was caused by
  `android.net.Uri.parse` in `SystemProbe` static initialization, not by the mapping logic.
- `JAVA_HOME=/opt/homebrew/opt/openjdk@17 ./gradlew :app:testStandardDebugUnitTest :app:testGuardDebugUnitTest :app:assembleStandardRelease :app:assembleGuardRelease`: passed.
- `aapt2` and `apksigner` checks passed. Both APKs use `com.dangbei.tvlauncher`, versionCode `106`,
  minSdk `21`, `app.orchard.tv.MainActivity`, the signed `LegacyMediaProvider`, and the CONFIG action.
  Standard is `0.3.1` and contains HOME plus Leanback filters. Guard is `0.3.1-guard` and contains
  Leanback without HOME. Both signatures verify with the existing Android Debug certificate
  (`108a0bd59d7b0ce05fc52dbd43be95566db2d86912b499f3ebcf89fcec4f7217`). SHA-256 is
  `d7d619e83acc560fd77ad45494477dfe7672df000f3c04537a5c5ff7a50a25ba` for standard and
  `e49fccf5687ce10c99e1ac4f30028e1536d83863352e9fa25eb72e2f912624ec` for guard. No player
  implementation entries were present in either APK.
- Android 5/6 runtime, 当贝 F3 HOME/遥控器/待机 behavior, TCL BeyondTV4 `targetSource`, Lite
  screensaver performance, and Xiaomi 电视商城 on hardware remain **未验证**.

## Deferred

- Guard wake-back and boot-app reopen remain pending a local equivalent state chain and focused
  Android 5/6 regressions.
- XGIMI GMUI HAL and Xiaomi gamepad behavior remain pending capability-specific evidence.
- Lite standalone product, device documentation, release metadata, and player changes remain outside
  the desktop root worktree.
