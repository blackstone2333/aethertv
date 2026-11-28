# AERIAL-20261128-upstream-review

Status: complete
Owner: desktop worktree
Branch: `codex/aerial/aerial-20261102-desktop-independent`

## Scope

Review the v2.21 range from `f30f942a` through `fd7ff5ed` while preserving the desktop/player
boundary, the local liquid-glass UI, Java 17, Android 5/6 compatibility and the 0.3.1/106 baseline.

## Decisions

| Upstream commit | Decision | Local scope and boundary |
| --- | --- | --- |
| `ce9ed30e` | Selected, adapted | Stop the live wallpaper when a TV reports screen-off even if Home remains resumed, restore the panel state on resume, and wrap a looping film position after standby advances beyond its duration. The local app has one LiveWallpaper path, so no separate VideoWallpaper change was imported. |
| `c90db38a` | Selected, adapted | Recognize Coocaa's AI launcher activity when it is hosted by `com.tianci.movieplatform`, keeping the existing capability check and stock-home boundary. |
| `060bd7e3` | Selected, adapted | Add read-only TCL `boot_app_*` and install-preserved values to diagnostics when present. |
| `8bc85c37` | Skipped | The local Guard implementation has no matching wake chooser recheck path, so there is no safe partial patch to apply. |
| `bfa7d3eb` | Skipped | Local `onWindowFocusChanged` only logs, and the Vidda install property change is outside the desktop app's verified device scope. |
| `a2faa16d` | Skipped | Cultraview's exported input action is vendor-specific and has no target-device evidence. |
| `0970342e` | Skipped | The local Guard branch has no corresponding `BootOpen.dueAfterMissedWake` call. |
| `4da674f9`, `4ae14486`, `fd7ff5ed` | Skipped | Device records, handoff and release/site metadata do not change desktop behavior. |
| `412851cd` | Skipped | Upstream version metadata. Local remains 0.3.1/106. |

## Verification

- Worktree ownership and branch were checked before editing. Other worktrees and shared devices were untouched.
- `git fetch upstream --prune` advanced upstream from `f30f942a` to `fd7ff5ed` with tag `v2.21`.
- Java 17 rules, `git diff --check`, both flavor unit tests, both Release builds and APK contract checks passed.
- No default HOME, accessibility service, system app, user data, signing key or formal Release was changed.
- F3 runtime behavior remains **未验证** because no target device was connected.
