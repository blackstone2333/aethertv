# AERIAL-20261130-upstream-review

Status: complete
Owner: desktop worktree
Branch: `codex/aerial/aerial-20261102-desktop-independent`

## Spec

Review the upstream range `fd7ff5ed..979e574a` (v2.22) for desktop-safe fixes. Preserve
`com.dangbei.tvlauncher`, namespace `app.orchard.tv`, Java 17, Android 5/6 compatibility, the
local update channel, the independent-player boundary, and the product baseline 0.3.1 / 106.

## Plan

1. Verify the independent worktree, ownership, clean state, and upstream range.
2. Compare each product commit with the local implementation and apply only compatible fixes.
3. Run affected unit tests, project-rule checks, both Release builds, and APK contract checks.
4. Record selected and skipped commits, verification limits, and the next review boundary.

## Decisions

| Upstream commit | Decision | Local scope and boundary |
| --- | --- | --- |
| `fc6d2055` | Skipped | The local desktop has no `settings/Restricted.kt`, Kids mode, or equivalent daily usage path. No safe partial patch exists. |
| `a3009e16` | Selected, adapted | Register protected external-applications available/unavailable broadcasts and reload the Home catalog after adopted storage mounts. |
| `924390ab` | Selected, adapted | Add `FLAG_ACTIVITY_TASK_ON_HOME` to the existing `ACTION_VIEW` APK installer only when AetherTV is the resolved default Home. Guarded and non-default Home paths retain `NEW_TASK` only. |
| `2ee442a5` | Selected, adapted | Diagnostics now explicitly reports missing usage-stats or notification-listener grants when Home Guard is enabled. |
| `94c74cb5`, `a979ae3e` | Skipped | Device tables and vendor notes do not change desktop behavior or provide AetherTV F3 evidence. |
| `01ad0087` | Skipped | The local HomeGuard key path already has a different double-Home implementation and lacks the upstream `padGame`/`mouseHang` state. A partial transplant could change HOME behavior without a matching regression fixture. |
| `1bedb2a7` | Skipped | Selftest tooling only, outside the desktop app runtime scope. |
| `074440ae`, `355ec9a5`, `979e574a` | Skipped | Issue wording, architecture, handoff, and site metadata do not change the desktop implementation. |
| `4cddbbf3` | Skipped | Upstream version metadata is incompatible with the local 0.3.x product version rule and versionCode 106. |

## Status

The three selected fixes are implemented in `MainActivity.kt`, `Updates.kt`, and `Diagnostics.kt`.
The installer flag calculation is isolated as a pure helper for both flavor unit tests. The
product version remains 0.3.1 / 106. No player source, root module, default Home, accessibility
service, system app, user data, signing material, or `local/` file was changed.

## Evidence

- Worktree ownership and branch verified at `/Users/black/.codex/worktrees/aethertv-desktop/AetherTV`.
- `git fetch upstream --prune` advanced `upstream/main` to `979e574a` with tag `v2.22`.
- `./tools/check-project-rules.sh`: passed.
- `git diff --check`: passed.
- `:app:testStandardDebugUnitTest` and `:app:testGuardDebugUnitTest` with `UpdatesTest`: passed.
- `:app:assembleStandardRelease` and `:app:assembleGuardRelease`: passed with Java 17.
- APK checks passed with `aapt2` and `apksigner`: standard is `com.dangbei.tvlauncher` / `0.3.1` /
  `106` / minSdk 21 and contains the HOME filter; guard is the same package and versionCode with
  `0.3.1-guard` and no HOME filter. Both retain `app.orchard.tv.MainActivity`, the signed
  `LegacyMediaProvider`, and no player implementation. SHA-256 is
  `cc1896a588e783b49684003f812e8ebaaa28281290ecd01d57b251493ae5dd93` (standard) and
  `064e43bd4b333a1b3032e673502baf0cf84c84312d81719f201b02f62dac760f` (guard).
- Android 5/6 runtime,当贝 F3 HOME/遥控器/待机行为、adopted-storage hardware, and installer return behavior remain **未验证**.

## Exact next action

Run both Java 17 Release builds and inspect the generated APKs for package, version, HOME,
provider, signature, and independent-player contracts. Then commit and push this worktree only.

## Deferred

- HomeGuard double-Home behavior from `01ad0087`, pending a local equivalent state path and a
  focused Android 5/6 regression fixture.
- Kids clock rollback handling until a local restricted-mode implementation exists.
- All upstream Lite-only, vendor-specific, device-documentation, release, and site changes.
