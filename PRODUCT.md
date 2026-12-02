# Product

<!-- impeccable:product-schema 1 -->

## Platform

desktop（JavaFX 21 桌面应用，Windows 为主；schema 标准枚举 web/ios/android/adaptive 均不适用，此为事实记录）

## Stack

Java 25 + JavaFX 21 + Maven，JPMS 模块化；DI 用 Avaje Inject；表格列由 `TableCol` 注解反射驱动；打包为 shaded fat-jar，含 JDeploy 桌面集成。已有代码库，此节为现状记录。

## Users

主要用户是作者本人（开发者），日常用于数据比对、工时排查等研发辅助场景，单机使用。

## Product Purpose

单窗口多视图的桌面工具箱：Excel 与数据库比对（`excel-diff-db`）、项目工时统计（`work-hour-count`）、全屏数据查看（`fullscreen-view`）。目标是把散落的研发辅助操作收进一个桌面入口，成功标准是日常任务比手写 SQL/脚本更快完成。

## Positioning

面向开发者个人的多合一效率工具箱，各功能视图共享统一的表格/过滤/交互基建（注解驱动建列、统一搜索过滤、Toast/异常弹窗），新增工具成本低。

## Operating Context

- 单机桌面环境，数据库连接为用户现场输入 IP/端口/库名/账号动态构建（PostgreSQL 为主）。
- UI 全中文，所有提示、表头、弹窗均为中文。
- 数据以表格呈现为核心交互，量大时依赖过滤与排序。

## Capabilities and Constraints

- Excel 与数据库表数据比对，高亮差异。
- 项目工时统计：SQL 以注释占位行注入条件（保持替换式而非拼接式）。
- 全屏数据查看视图。
- 约束：ControlsFX 需 add-opens 反射访问 JavaFX 内部 API；新增非模块化依赖需评估 moditect 合成 module-info；JavaFX 默认控件体系。

## Product Principles

1. 效率优先：每个功能都以减少手工步骤为验收标准。
2. 复用基建：新工具视图复用注解建列、过滤、Toast 等既有模式，而不是各自造轮子。
3. 中文一致性：界面文案、提示、错误信息统一中文表达。
4. 单机轻量：不做服务端、不引入运行时常驻依赖。

## Evidence on Hand

代码即全部证据（`src/main/java/com/bajins/tools/pmreportjavafx/`），无营销素材、截图或用户数据；未来工作不得虚构这些内容。
