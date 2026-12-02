# pm-report-javafx

研发项目管理报表桌面工具（JavaFX 版），功能对等的 Rust + GPUI 版本见 `pm-report-gpui`。

## 功能

- **Excel 与数据库比对（主视图）**：导入项目编码与金额，查询各人员的项目工时与分摊金额
- **工时统计**：按日期区间与排产人筛选工时明细
- **全屏数据查看**：主表数据的最大化视图
- **个人结案金额**：按人汇总主担/协从项目数与金额

## 构建

Java 25 + Maven（JPMS 模块化 JavaFX 应用）。

```bash
mvn clean javafx:run   # 运行
mvn clean package      # 打 shaded fat-jar
mvn clean test         # 测试
```

## JavaFX Property 类层级笔记

```
ObservableValue<T>（只读可观察值）    WritableValue<T>（可写值）
               ↑                    ↑
                \                  /
                 \                /
                  \              /
                     Property<T>
                         ↑
      ┌──────────────────┴──────────────────┐
        │
        ├─ BooleanProperty ─┬─ SimpleBooleanProperty (标准实现类)
        │                   ├─ BooleanPropertyBase (抽象基类)
        │                   ├─ JavaBeanBooleanProperty (适配传统 JavaBean)
        │                   ├─ StyleableBooleanProperty (CSS 样式支持)
        │                   ├─ SimpleStyleableBooleanProperty
        │                   └─ ReadOnlyBooleanWrapper (包装器)
        │
        ├─ IntegerProperty （实现类命名规则基本与上面类似）
        │
        ├─ LongProperty
        │
        ├─ DoubleProperty
        │
        ├─ FloatProperty
        │
        ├─ StringProperty
        │
        ├─ ObjectProperty<T>
        │
        ├─ ListProperty<E>
        │
        ├─ SetProperty<E>
        │
        ├─ MapProperty<K,V>
        │
        └─ MapProperty<K,V>
```