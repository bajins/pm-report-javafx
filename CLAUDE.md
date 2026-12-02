# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## 项目概述

JavaFX 桌面工具集（单窗口多视图），核心功能：Excel 与数据库比对（`excel-diff-db` 主视图）、工时统计（`work-hour-count`）、全屏数据查看（`fullscreen-view`）。UI 全中文。Java 25 + JavaFX 21 + Maven，模块化 JPMS 应用。

## 常用命令

```bash
# 运行应用（JavaFX 插件，自动带 add-opens 参数）
mvn clean javafx:run

# 编译 + 打 shaded fat-jar（主类 Launcher）
mvn clean package

# 运行测试（src/test 尚不存在，命令备用）
mvn clean test
```

IDE 直接运行 main 时入口是 `Launcher`（非 `PmreportjavafxApplication`）：模块以 classpath 方式运行时需由非 Application 子类触发 JavaFX 启动，且需在 VM 参数中加上 pom.xml javafx-maven-plugin `options` 中列出的 `--add-opens/--add-exports` 系列（ControlsFX 反射访问 JavaFX 内部 API 必需）。

## 架构

### 依赖注入（Avaje Inject）

- `utils/AppContext`：静态持有 `BeanScope`，`init()` 在 `Application.init()` 中调用，`close()` 在 `stop()` 中调用。
- Controller 均为 `@Singleton` + 构造器 `@Inject`（jakarta.inject）；FXML 加载时 `loader.setControllerFactory(AppContext::get)` 由容器创建 Controller。
- `avaje-inject-generator` 注解处理器在编译期生成 `PmreportjavafxModule`，`module-info.java` 末尾的 `provides io.avaje.inject.spi.InjectExtension` 语句依赖它，**新增 Bean 或依赖后需完整重新编译**。
- 新增类/包需在 `module-info.java` 补 `opens ... to javafx.fxml`，否则 FXML 无法注入 `@FXML` 字段。

### MVC 结构

- `controller/`：`ExcelDiffDbController`（主控制器，业务最重）、`WorkHourCountController`、`FullscreenViewController`。
- `service/`：`MainService` 持有大段 PostgreSQL SQL 常量（项目工时统计），通过**替换 SQL 中注释占位行**注入日期/项目编码/排产人条件（见 `queryProjectDetail`），不要改成拼接式 SQL，保持此模式。
- `view/ViewNavigator`：FXML 路径约定 `/com/bajins/tools/pmreportjavafx/fxml/<name>`；弹窗用 `loadSceneMaxWindow(fxml, title, parentWindow, func)`，函数参数用于加载后调 `initData()` 传数据。
- `model/`：JavaFX Property 风格 POJO，字段用 `StringProperty` + 生成器方法。
- FXML 中 `fx:controller` 指向全限定类名，实际实例化由 DI 容器完成。

### 表格列注解驱动（核心复用模式）

- `utils/TableCol` 注解标注在 model 字段上（表头、宽度、对齐、numeric 排序、defaultSort 等），`JfxUtils.createColumnsFromAnnotations(tableView, ModelClass, filteredData)` 反射建列。
- 搜索/过滤统一走 `JfxTableFilterUtils.setupSearch(txtSearch, observableList, tableView)` 返回 `FilteredList`，随后传入建列方法。
- 列反射结果有 `FIELD_CACHE` 缓存，新增注解属性时同步维护 `JfxUtils` 中的解析逻辑。
- 继承字段支持：`ProjectDevAmountData extends ProjectDevData`，建列时会递归取父类字段。

### 其他约定

- 数据库连接为动态构建（用户输入 IP/端口/库名/账号），`utils/JdbcUtil` 用连接参数字符串做 key 缓存 `SimpleDataSource`（无连接池），查询用 Hutool `Db.use(dataSource)`。
- `ToastUtils.show(window, msg)` 做 Toast 提示；异常统一 `ToastUtils.showExceptionDialog` 弹窗。
- 启动时 `System.setProperty("controlsfx.locale", "zh")`，ControlsFX 中文化资源在 `src/main/resources/controlsfx_zh_CN.properties`。
- JDeploy 桌面集成：`PmreportjavafxApplication.start` 中注册 `JDeployOpenHandler`（文件/URI 打开、激活置前）。

## 注意事项

- `dependency-reduced-pom.xml` 是 shade 插件生成物，勿手动编辑、勿提交。
- pom 中被注释的依赖/插件（calendarfx、guice、jlink 执行等）是历史尝试，保留注释即表示作者不想启用，不要顺手放开。
- moditect 插件为 SparseBitSet 和 jdeploy 库合成 module-info，新增非模块化依赖需评估同样处理。
