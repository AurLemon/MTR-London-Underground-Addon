# MTR-London-Underground-Addon

伦敦地铁站徽、站名投影、北线到站屏、隧道信号灯和环境广播。

## 1.21.1 维护版

改站徽时同时看单面、双面和北线字体。广播由服务端定时触发，避免重复排程。

入口在 neoforge/src/main/java/net/londonunderground。站徽与投影共用 RenderRoundel，北线到站屏继承 MTR 的双块结构。

## 构建

JDK 21，NeoForge 1.21.1，编译基线为官方 MTR 4.1.0-beta.2。buildSrc 还需要 JDK 8 工具链。后续 Beta 可加载，升级时需复核接口。

```sh
bash gradlew -Pminecraft_version=1.21.1 :neoforge:assemble
```

## 2.2.5 Compat 1（2027-01-01）

- 刷子换色遵守建造权限和区域保护。
- 修复创造模式拆除残缺北线到站屏时可能误删相邻方块的问题。
- 复用站徽字体和信号灯纹理标识，减少逐帧分配。

[上游 4.0.0](https://github.com/cherbert/mtr-london-underground-addon/tree/4bd5f22c) 对应 upstream。本次已编译打包，游戏内回归待做。
