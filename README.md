# GTO Fast

GTO Fast 2.0 是面向 Minecraft 1.20.1 Forge 和 GTOCore 0.5.6-beta 的配方处理速度模组。

## 功能

- 按 `durationFactor` 调整 GTCEu 机器完成超频后的配方时长。
- 具有 GTOLib 超频配置界面的机器使用自身配置，不应用 GTO Fast 倍率。
- GTOHJS 注册的机器保留自身处理逻辑。其配方在其他符合条件的 GT 机器中仍可加速。
- 支持熔炉、高炉、烟熏炉和营火烹饪时长。
- 排除发电配方和已识别的发电机配方类型。
- 在配方启动或开始烹饪时计算时长，不修改共享配方数据。

当前实现使用 Forge Mixin 接入机器和烹饪逻辑。旧版 JVMTI 原生代理及其源码已移除。

## 配置

首次启动会生成 `config/gtofast.json`。

```json
{
  "durationFactor": 1.0
}
```

`durationFactor` 是时长倍率。`1.0` 保持原时长，`0.5` 代表一半时长，`0.05` 代表 20 倍处理速度，`0.0` 或负数将时长设为 1 tick。修改配置后重启游戏或服务器，新开始的配方使用新设置。已运行的配方保留此前计算的时长。

## 与 GTOCutCorners 共存

检测到 GTOCutCorners 时，GTO Fast 会尝试关闭该模组自身的配方加速入口，避免两套全局加速同时运行。GTOCutCorners 特有机器的配方处理仍由这些机器自身的逻辑决定。

## 依赖

- Minecraft 1.20.1 和 Forge 47.4.20+
- GTOCore 0.5.6-beta 及其配套的 GTCEu 26.7.3 和 GTOLib 26.7.4
- Java 21 用于构建

## 构建

将配套依赖 JAR 放在 `libs` 目录，使用 Java 21 并允许 Gradle 联网，然后执行 `./gradlew clean build`。构建产物位于 `build/libs`。

## 说明

本模组包含 AI 生成的代码。使用新版本前请备份存档，并在目标整合包中验证机器与其他模组的兼容性。

## 许可

LGPL-3.0
