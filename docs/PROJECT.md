# AetherTV 项目地图

## 权威入口

- `AGENTS.md`：仓库级安全、代码、构建和设备操作约束。
- `docs/AGENT_WORKFLOW.md`：Goldilocks 风格的 Owner/Worker/Reviewer、工作包和交接规则。
- `docs/work/`：每个可验收工作单元的 Spec、Plan、Status 和证据。
- `docs/handoffs/`：只有发生真实所有权或会话转移时才创建的交接包。
- `docs/HANDOFF.md`、`docs/ARCHITECTURE.md`、`docs/devices/`：上游 Aerial 的行为和设备资料。
- 外部设备约束：Hermes 交接目录中的 `codex_aerial_handover.md`（不复制到公开仓库）。
- 产品目标：`ROADMAP.md`；视觉身份：`BRANDING.md`。

发生冲突时，安全边界和设备禁忌以 `AGENTS.md` 及外部当贝交接为准；当前源码和构建产物决定事实状态，旧文档不能覆盖新证据。

## 固定边界

- Android `applicationId` 必须是 `com.dangbei.tvlauncher`。
- Kotlin namespace 必须保持 `app.orchard.tv`；外部组件使用白名单包名加完整源码类名。
- 桌面构建和测试必须使用 Java 17；Compose/Media3 依赖保持 Android 5/6 兼容线。AetherCinema 的 Java21/min23 例外仅适用于独立播放器，不传播到桌面。
- 当贝原厂桌面 `com.dangbei.leard.leradlauncher` 保持启用，不得卸载或停用。
- 不覆盖现有无障碍服务，不修改 `local/`、签名密钥、IP、凭据或户主数据。
- 没有当贝 F3 真机证据的行为只能标记为“未验证”。

## 当前结构

```text
app/src/main/java/app/orchard/tv/
├── MainActivity.kt                 生命周期、HOME 入口和覆盖层
├── HomeViewModel.kt                应用目录、布局和首页状态
├── apps/                           应用发现、磁贴、布局和文件夹
├── ui/home/                        首页、焦点、长按菜单和屏保入口
├── ui/control/                     控制中心、系统输入和音量亮度
├── wallpaper/                      壁纸、屏保和手机 Web 服务
├── media/                          独立播放器启动桥与签名保护的只读旧配置导出
├── guard/                          开机复活、桌面守护和同步适配器
├── system/                         厂商能力检测和信号源适配
└── update/                         应用内升级
```

Roadmap 的新功能必须沿现有依赖方向接入：入口/状态 → 功能模块 → 系统适配。IPTV、NAS 和 Lite 先做独立边界，再由首页消费稳定的只读状态接口，不能把网络失败带入 `HomeViewModel.reload()` 或 HomeGuard 链路。

桌面根Gradle只加载`:app`，不需要任何`players/`目录或播放器构建产物；`contracts/src/main/java`仅包含无运行时依赖的v1协议常量。`media/MediaBridge`显式启动独立AetherLive，未安装时显示本地化提示；`LegacyMediaProvider`仅向相同签名的应用只读导出旧配置，桌面不再刷新频道库、管理直播源或分配直播解码器。旧偏好和缓存保留，迁移由播放器中的用户操作触发。

桌面、直播、NAS各用独立worktree/分支/构建入口。桌面Owner维护`app/**`、根构建和`contracts/**`；播放器Owner分别维护自己的目录、工作包和交接。桌面分支`codex/aerial/aerial-20261102-desktop-independent`；直播分支`codex/aerial/aerial-20261102-live-independent`（43项测试与独立Release通过，检查点3ff74e9）；NAS分支与最新证据由对应交接记录。本机路径仅在`local/`。接口改变先审阅，播放器工作树或后端状态不阻塞桌面，设备测试仍须共享协调。源协作目录保持原样，不作为新的桌面开发入口。

## 桌面定制与本地工具

- `AERIAL-20261026-desktop-personalization`：每排4–8个入口、航拍播放策略、素材分类偏好和受限局域网互传。
- `AERIAL-20261026-liquid-glass`：共享设计规范、同帧GPU视频玻璃和控制中心内的电视管家；详细证据与未验证边界见对应工作包。
- `system/SystemMonitor.kt` 只读系统状态；清理只移除应用可重建缓存。
- `system/TransferStore.kt` 使用应用私有 `files/exchange/`，单文件100MB、总量512MB、64项；文件访问通过随机ID，系统选择器负责本机导入/另存。PhoneServer 的二维码令牌保护全部网络入口。
- `docs/UPSTREAM_SYNC.md` 追踪选择性上游合入；每日维护避开活动开发，不整体覆盖定制。

## 版本规则

产品基线为 **0.3.0**。系统级更新、功能增改、普通优化分别递增第一、第二、第三位，高位递增后低位归零；构建次数不影响产品版本。Android 安装序号 `versionCode` 独立保持递增。早期 1.x 开发编号由该基线替代；当前优化测试版为 0.3.1 / 106，保留覆盖升级能力。

## 当前工作前沿

- `AERIAL-20261208-upstream-review`：逐项审查 `fa8b978c..d38f1f59` 的 v2.26–v2.27 范围；从 `d1067cf3` 选择性吸收 Activity 绘制监听器/延迟回调释放和 Guard 重绑定的 application context 安全修复。AOSP 软件解码器候选、Fire OS/JMGO/HISENSE 输入、游戏手柄和 Home 生命周期改动按本地架构与 Android 5/6 边界暂缓或略过，版本仍 0.3.1/106；F3 与 Android 5/6 实际行为未验证。见[工作包](work/AERIAL-20261208-upstream-review.md)。
- `AERIAL-20261206-upstream-review`：逐项审查 `844535af..fa8b978c` 的 v2.25 范围；选择性吸收 Android 5/6 航拍 Apple HTTPS 连接、可取消的手动屏保启动，以及信源/固件快捷入口的 Home Guard 放行。JMGO/VIMGO 亮度、Sony setup Home、Cultraview/OPPO/Xiaomi 信源、上游 Kids 手机页、自检脚本和版本/发布元数据按边界略过，版本仍 0.3.1/106；F3 与 Android 5/6 行为未验证。见[工作包](work/AERIAL-20261206-upstream-review.md)。
- `AERIAL-20261204-upstream-review`：逐项审查 `9117ec28..844535af` 的 v2.24 范围；选择性吸收自治区全称天气匹配、控制中心音量读取时序和桌面网络读取时序。Kids、keep_adb、JMGO 无障碍广播、VIMGO 设备 profile 及 Lite/设备/发布元数据按边界略过，版本仍 0.3.1/106，F3 与 Android 5/6 行为未验证。见[工作包](work/AERIAL-20261204-upstream-review.md)。
- `AERIAL-20261202-upstream-review`：逐项审查 `979e574a..9117ec28` 的 v2.23 范围；选择性吸收 Lite 照片屏保减负、TCL `targetSource` 输入名和 Xiaomi 电视商城入口。Guard/开机应用、XGIMI GMUI HAL、Xiaomi 手柄过滤以及 Lite 独立工程、设备/发布元数据按边界略过，版本仍 0.3.1/106，F3 与 Android 5/6 行为未验证。见[工作包](work/AERIAL-20261202-upstream-review.md)。
- `AERIAL-20261130-upstream-review`：逐项审查 `fd7ff5ed..979e574a` 的 v2.22 范围；选择性吸收 adopted storage 应用挂载后的桌面刷新、默认 Home 下更新安装器返回 Home，以及 Home Guard 缺失授权的只读诊断提示。Kids 模式与本地结构不匹配的双击 Home 修复按边界略过，版本仍 0.3.1/106，Android5/6 与 F3 行为未验证。见[工作包](work/AERIAL-20261130-upstream-review.md)。
- `AERIAL-20261128-upstream-review`：逐项审查 `f30f942a..fd7ff5ed` 的 11 个提交（v2.21）；选择性吸收屏幕关闭时暂停航拍并在待机跨过片长后回到循环位置、Coocaa AI 桌面 HOME 识别和 TCL 开机进入诊断字段，版本仍 0.3.1/106，设备行为未验证。Guard 使用统计线程、Vidda 解锁前焦点、Cultraview 信源、BootOpen 解锁门槛及版本/发布元数据按边界暂缓或略过。见[工作包](work/AERIAL-20261128-upstream-review.md)。
- `AERIAL-20261126-upstream-review`：逐项审查 `cf97c6f3..f30f942a` 的 7 个提交（v2.20）；选择性吸收个性化/隐藏应用返回焦点和 Xiaomi 双背光键读取写入，版本仍 0.3.1/106，设备行为未验证。个性化逐选项说明回调、厂商文档、版本与发布元数据按边界暂缓或略过。见[工作包](work/AERIAL-20261126-upstream-review.md)。
- `AERIAL-20261125-upstream-review`：逐项审查 `7af23a46..cf97c6f3` 的 10 个提交（v2.19）；选择性吸收输入设置、个性化行边界、TCL Quick Panel、Home 键诊断和 PIN 焦点组，视频/Amlogic 取帧链暂缓，版本仍 0.3.1/106。见[工作包](work/AERIAL-20261125-upstream-review.md)。

- `AERIAL-20261124-upstream-review`：逐项审查 `c6721912..7af23a46` 的 8 个提交（v2.18）；选择性吸收文件夹聚焦行滚动、时钟回拨后的每日一图重试和 GLES2 大时钟软绘制。Whaley CEC、Lite 独立产品线、设备文档及版本/发布元数据按边界暂缓或略过；版本仍 0.3.1/106，实机行为未验证。见[工作包](work/AERIAL-20261124-upstream-review.md)。
- `AERIAL-20261123-upstream-review`：逐项审查 `695e4a16..c6721912` 的 14 个提交（v2.17）；选择性吸收静音变化广播和 Android 5/6 usage-stats 未来时间桶修复。Guard 开机/更新前台链、Xiaomi MediaTek `running_package_name`、Hisense 磁贴、HOME 属性及版本/发布元数据按边界暂缓或略过；版本仍 0.3.1/106，实机行为未验证。见[工作包](work/AERIAL-20261123-upstream-review.md)。
- `AERIAL-20261122-upstream-review`：逐项审查 `0c750221..695e4a16` 的 12 个提交（v2.16）；选择性适配 MiTV 背光 Binder 槽位 80/81 的 descriptor 检测，以及屏保大时钟沿用 Home 的 cut/tracking。守护更新后前台保护、海信 HOME 写入、电池、海尔信源和外部图标库按边界暂缓；版本仍 0.3.1/106，实机行为未验证。
- `AERIAL-20261121-upstream-review`：逐项审查 `982f231..0c750221` 的 15 个提交（v2.14/v2.15）；补充仅有峰米桌面包的固件检测，复用现有亮度读写保护与控件过滤。Guard/HOME、海信安装/还原、电池及外部图标库按边界暂缓；本地 PIN 仍是最后一项，不导入依赖上游 About 重排的滚动改动。每 flavor 3 项 L0 测试、Java17 双 Release 与 APK 契约检查通过，见[工作包](work/AERIAL-20261121-upstream-review.md)；版本仍 0.3.1/106，实机行为未验证。
- `AERIAL-20261120-upstream-review`：逐项审查 `29be8ad..982f231` 的 25 个提交（v2.12/v2.13）；选择性适配每日一图 UTC 日期、上传长图采样、FengOS 亮度保护、控件无障碍语义、Baofeng 应用发现、屏保时钟字距及五语言天气定位提示。每 flavor 20 项受影响 host-side 测试、Java17 双 Release 与 APK 契约检查通过，见[工作包](work/AERIAL-20261120-upstream-review.md)；保留独立控件、材质、天气调度与媒体契约，版本仍 0.3.1/106，目标机行为未验证。
- `AERIAL-20261119-upstream-review`：上游从 `3d4571b` 前进至 `29be8ad`（v2.11，共 10 个提交）。选择性适配前台天气定时刷新、失败退避和并发保护，以及 TCL 图像设置服务参数；Guard/HOME、Whaley LED、Lite 和发布元数据按边界暂缓或略过。每 flavor 23 项受影响测试、Java17 双 Release 与 APK 契约检查通过，见[工作包](work/AERIAL-20261119-upstream-review.md)；版本仍 0.3.1/106，F3/TCL 实机行为未验证。
- `AERIAL-20261118-upstream-review`：上游从 `b7c3624` 前进至 `3d4571b`（v2.1，共 15 个提交）。选择性吸收 System/永不屏保状态恢复、Baofeng 能力检测信源/设置回退、TCL 旧信源面板避让；Lite、视频海报/AV1、Tencent 厂商路由和发布元数据按边界暂缓或略过。Standard/Guard 单测通过，双 Release 与 APK 契约检查见[工作包](work/AERIAL-20261118-upstream-review.md)；版本仍 0.3.1/106，F3 行为未验证。
- `AERIAL-20261117-upstream-review`：上游从 `d5a3473` 前进至 `b7c3624`（11 个提交，含 v2.0 元数据）。仅吸收无 Android 输入列表时遥控器 Input 键调用现有原生信源面板能力检测的行为；Lite、Guard/HOME、Dream、版本、发布和交接提交按边界暂缓或略过。Java17 双 Release、受影响单测、规则与 APK 契约检查见[工作包](work/AERIAL-20261117-upstream-review.md)；版本仍 0.3.1/106，F3 行为未验证。
- `AERIAL-20261116-upstream-review`：上游从 `50ba53c` 前进至 `d5a3473`（v1.99，共 18 个提交）。选择性吸收天气 TLS 超时回退与三分钟失败重试、航拍/照片屏保地点标题开关；个性化滚动、厂商信源、Guard/HOME、Lite、播放器和发布元数据按边界暂缓或略过。Java17 双 Release、Standard/Guard 单测、规则与 APK 契约检查通过；版本仍 0.3.1/106，F3 行为未验证。见[工作包](work/AERIAL-20261116-upstream-review.md)。
- `AERIAL-20261115-upstream-review`：上游从 `31deac6` 前进至 `50ba53c`（v1.95–v1.98，共 62 个提交）。选择性吸收更新断点续传、设置候选可启动性保护、信源页打开时刷新状态和天气失败诊断；Guard/HOME、厂商信源/设置、Lite、4K 画布、发布与播放器改动均按边界暂缓或略过。Java17 双 Release、受影响单测、APK/签名/包名检查通过；版本仍 0.3.1/106，F3 行为未验证。见[工作包](work/AERIAL-20261115-upstream-review.md)。

- AERIAL-20261112-upstream-review：上游从 f1a4315 前进至 31deac6，逐项评估 37 个 v1.91–v1.94 提交；图标库、壁纸取帧、守护启动、FengOS、Lite 和厂商信源改动均因本地定制冲突、资源/性能风险或缺少 Android 5/6/F3 证据暂缓，版本仍 0.3.1/106。规则与空白检查通过，未改 Android 源码、未操作设备。见工作包 work/AERIAL-20261112-upstream-review.md。

- `AERIAL-20261110-install-preflight`：适配已知 mt5873 的 standard 安装禁用预检，显式选择 guard 后检查实际 APK；兼容 TCL Android5.1 的文本式安装拒绝。15项安装测试及6项受影响构建/下载离线测试通过，Java17双Release与APK/签名/独立播放器边界检查通过；两份真实APK通过替身ADB检查错版拒绝与guard放行。逐项登记60个新增上游提交；本轮未改Android源码，APK与11月8日检查点一致，版本仍0.3.1/106，相关目标机行为未验证。见[工作包](work/AERIAL-20261110-install-preflight.md)。

- `AERIAL-20261108-source-routing`：选择性适配MStar信源面板兜底、JMGO HDMI播放器路由与襄阳现名/旧名别名；保留本地信源内页、原候选优先级及用户选城。每flavor9项Android6 host-side信源测试、3项离线地名生成测试、Java17双Release与APK/签名/打包资产检查通过，18个上游新增提交已登记。版本仍0.3.1/106；F3及对应厂商的实际信源/HDMI行为未验证，未操作设备。见[工作包](work/AERIAL-20261108-source-routing.md)。

- `AERIAL-20261107-guard-usage-worker`：周期usage-stats查询移到共享IO池，每服务单一未完成请求；复查权限/屏幕/可见Home/主动原桌面、窗口/按键/生命周期代次与结果年龄，解绑/销毁不投递旧结果。每flavor23项受影响守护测试、Java17双Release及APK/签名检查通过；仅适配旧ccf1172周期范围，独立开机/唤醒查询仍同步。新增两个上游提交已登记，版本仍0.3.1/106；F3 HOME/遥控器/性能未验证，未操作设备。见[工作包](work/AERIAL-20261107-guard-usage-worker.md)。

- `AERIAL-20261106-app-menu-bounds`：长按菜单按实际画布/页面高度定位，整页有界滚动与柔和渐隐，返回/重进恢复首焦点；逐项登记16个新增提交。两项基线回归先失败、修复后每flavor两项通过（Robolectric SDK23），Java17双Release与APK/签名检查通过。版本仍0.3.1/106，F3外观/遥控器未验证，未操作设备。见[工作包](work/AERIAL-20261106-app-menu-bounds.md)。

- `AERIAL-20261105-home-render-budget`：选择性适配Home航拍不请求影片帧率、磁贴阴影/焦点框阈值避免逐帧整块重组、名称淡化时保留阴影；逐项登记32个上游新增提交。Java17双Release/API与APK/签名检查通过，版本仍0.3.1/106。无对应现成单测，未重复无关用例；实际刷新率、焦点外观和F3性能未验证，未操作设备。见[工作包](work/AERIAL-20261105-home-render-budget.md)。

- `AERIAL-20261104-legacy-update-diagnostics`：为Android5/6更新连接补充公开ISRG Root X1，保留系统信任/hostname校验和本仓库渠道；只读诊断兼容无cmd并修正组件/相邻IPv4脱敏。每flavor13项受影响测试、13项离线报告测试、Java17双Release与APK检查通过；真实旧系统/F3连接未验证，版本仍0.3.1/106。见[工作包](work/AERIAL-20261104-legacy-update-diagnostics.md)。

- `AERIAL-20261103-upstream-install`：逐项登记上游e8c251e..b09b4ed共58个提交，选择性适配安装结果/下载校验/构建失败、Android6/7通知监听器和T-Cast修复。43项离线测试通过，Java17双Release与APK契约通过；APK与0da7ad7检查点逐字节一致，设备行为未验证。见[工作包](work/AERIAL-20261103-upstream-install.md)。

- `AERIAL-20261102-desktop-independent`：桌面worktree与构建隔离；仅保留独立播放器v1接口，选择性适配T-Cast异常长度及Android5 ADB兼容修复。证据与未验证范围见[工作包](work/AERIAL-20261102-desktop-independent.md)。

- `AERIAL-20261028-f3-three-apps`：F3 / Android6上已安装并启动桌面standard 0.3.1/106、AetherLive 0.1.0/1、AetherCinema 0.1.0/1，保留现有配置与系统默认项。仅安装/启动范围通过，真实遥控器、播放/解码与性能仍未验证；见[设备记录](devices/dangbei-f3.md)。
- `AERIAL-20261028-nas-cinema`：已授权并启动独立NAS应用对话AetherCinema；基于固定Jellyfin源码重做Android TV UI并适配Emby/MoonTV；独立应用已获Java21授权，min23/JVM17。播放器Owner独占自身工作区的players/nas及NAS工作包；实际协议、手机与后端验收以其最新交接为准，桌面快照接口尚未集成。
- `AERIAL-20261027-modular-controls`：独立玻璃控件、遥控器编辑顺序/尺寸/显隐、网络/设置内页；个性化适度压暗、宽选项和手机卡片对齐，控制中心仅右侧渐变虚化。Java17双Release与Redmi L1通过；首版每flavor92测试，直播拆分工作树桌面各70测试，F3未验证。
- NAS独立播放器候选及只读桌面接口见[选型方案](NAS_PLAYER_PLAN.md)：优先Jellyfin的Java17兼容基线，Android6和实际媒体库尚待原型验证；当前上游JDK21不能直接采用。

- `AERIAL-20261027-lite-performance`：0.3.1 / 106，Lite缓冲与解码减负、静态玻璃/视频边缘光、图片字节限额及视口附近磁贴绘制缓存。双 Release、每 flavor 88 项单测和 Redmi L1 对照；静态/航拍/菜单 PSS 中位数约下降17%/15%/22%，F3降幅和流畅度未验证。
- `AERIAL-20261027-liquid-controls`：0.3.0 / 105，定向玻璃边缘、焦点伸展、独立菜单材质/明暗、溢出渐隐、应用菜单名称、四个可选独立控件及前台直播；双 Release、单测和 Redmi L1 验收，F3 L3 未验证。
- `AERIAL-20261027-upstream-network`：1.2.1 / 104 选择性适配上游二维码LAN/VPN选址修复；48项L0网络场景、双Release与APK契约通过，未安装设备，真实网络/手机/F3均未验证。其他上游条目继续由 `docs/UPSTREAM_SYNC.md` 逐项追踪。
- `AERIAL-20261026-liquid-glass`：1.2.0 / 103 动态玻璃和控制中心内的电视管家，双 Release、受影响单测及 Redmi K40S L1 已验收；当贝 F3 L3 仍未验证，详细证据见对应工作包。
- `AERIAL-20261026-desktop-personalization`：1.1.0 / 102 桌面定制与系统工具，双 Release 和 Redmi K40S L1 已验收；当前交付与限制见对应工作包。
- `AERIAL-20261025-dangbei-home`：迁移和首屏基线已在工作树中，真机仍未验证。
- `AERIAL-20261026-roadmap-phase2`：v0.1 品牌、Lite、手机配置和直播数据基线总包。
- `AERIAL-20261026-phone-acceptance`：Redmi K40S L1 验收与运行时修复，最新设备证据入口。
- 后续按独立工作包推进直播首页预览、NAS Dock 和 F3 L3；历史设备记录不能作为当前验收证据。
