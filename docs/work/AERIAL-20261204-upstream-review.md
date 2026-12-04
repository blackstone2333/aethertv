# AERIAL-20261204-upstream-review

Status: complete
Owner: desktop worktree
Branch: `codex/aerial/aerial-20261102-desktop-independent`

## Spec

Review the upstream range `9117ec28..844535af` through the `v2.24` release. Preserve
`com.dangbei.tvlauncher`, namespace `app.orchard.tv`, Java 17, Android 5/6 compatibility, the local
update channel, the independent-player boundary, and product version `0.3.1 / 106`.

## Plan

1. Verify the isolated desktop worktree, ownership, clean state, and fetched upstream range.
2. Compare each product change with the local desktop implementation and apply only compatible fixes.
3. Run focused tests, project-rule checks, both Release builds, and APK contract checks.
4. Record selected and skipped commits, verification limits, and the next review boundary.

## Decisions

| Upstream commit | Decision | Local scope and boundary |
| --- | --- | --- |
| `d86aa715` | Selected, adapted | Normalize the full names of autonomous regions before matching the existing city table, preserving aliases and geocoder fallback. |
| `5247c68` | Skipped | The local desktop has no `Restricted.kt`, Kids rules, or Lite Kids path, so the break-warning calculation has no safe partial transplant. |
| `ccd99b24` | Deferred | keep_adb now depends on system screen events, usage-stats bounds, delayed decisions, and new diagnostics state. The local Guard chain needs a separate Android 5/6 review. |
| `50ccdf6a` | Selected, adapted | Read volume after the slower input and brightness reads, and refresh it immediately when Control Center opens. |
| `389d9622` | Selected, adapted | Read network after the slower input and brightness reads so an early offline snapshot cannot overwrite a later network callback. |
| `d1491f07` | Deferred | JMGO's private hippo broadcast changes accessibility binding. It requires firmware-specific permission and hardware evidence, so maintenance does not send it. |
| `8a48c67f` | Skipped | The local desktop has no upstream `devices.json` profile asset and should not add a model-only brightness override without the local capability chain. |
| `eccb65a0`, `28a195f4` | Skipped | Merge commits carry no independent desktop behavior. |
| `228dd462`, `e787b14d`, `844535af` | Skipped | Device notes, architecture, handoff, README, site, and release metadata do not change the local desktop implementation or evidence. |
| `9f168e28` | Skipped | Upstream version metadata conflicts with the local 0.3.x version rule and `versionCode 106`. |

## Status

The selected fixes are implemented in `Cities.kt` and `HomeViewModel.kt`, with focused weather
coverage in `CitiesTest.kt`. The product version remains `0.3.1 / 106`. No player source, root
module, default Home, accessibility service, system app, user data, signing material, or `local/`
file was changed.

## Evidence

- The desktop worktree is `/Users/black/.codex/worktrees/aethertv-desktop/AetherTV` on the expected
  `codex/aerial/aerial-20261102-desktop-independent` branch. Other worktrees were not modified.
- `git fetch upstream --prune` advanced the fetched ref from `9117ec28` to `844535af` with tag
  `v2.24`.
- `JAVA_HOME=/opt/homebrew/opt/openjdk@17 ./tools/check-project-rules.sh`: passed.
- `git diff --check`: passed.
- Standard/Guard focused unit tests for `CitiesTest` and `WeatherRefreshTest`: passed.
- `JAVA_HOME=/opt/homebrew/opt/openjdk@17 ./gradlew :app:testStandardDebugUnitTest :app:testGuardDebugUnitTest :app:assembleStandardRelease :app:assembleGuardRelease`: passed.
- `aapt2` and `apksigner` checks passed. Both APKs use `com.dangbei.tvlauncher`, versionCode `106`,
  minSdk `21`, `app.orchard.tv.MainActivity`, the signed `LegacyMediaProvider`, and the CONFIG action.
  Standard is `0.3.1` and contains HOME plus Leanback filters. Guard is `0.3.1-guard` and contains
  Leanback without HOME. Both signatures verify with the existing Android Debug certificate
  (`108a0bd59d7b0ce05fc52dbd43be95566db2d86912b499f3ebcf89fcec4f7217`). SHA-256 is
  `ce090f7be938bfe99488ee627ebf53e6982bd1badbaad25b04dbceee1943bddc` for standard and
  `3a934644e18da300b2b43a1d756a9a80a15b42aee9e25a38a6d41ba62b118ae1` for guard. No player
  implementation entries were present in either APK.
- Android 5/6 runtime, 当贝 F3 HOME/遥控器/待机 behavior, network/volume timing on hardware, and
  phone-entered autonomous-region names on a real device remain **未验证**.

## Deferred

- keep_adb screen-event and diagnostic changes remain pending a local Guard concurrency review.
- JMGO hippo accessibility rebinding remains pending firmware-specific evidence.
- Kids mode, VIMGO profile data, Lite standalone changes, device documentation, release metadata,
  and player changes remain outside the desktop root worktree.
