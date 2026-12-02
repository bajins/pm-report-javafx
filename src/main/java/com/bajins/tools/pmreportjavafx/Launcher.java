package com.bajins.tools.pmreportjavafx;

import javafx.application.Application;

import java.lang.module.ModuleFinder;
import java.nio.file.Path;

/**
 * JavaFX 启动代理类。
 * <p>
 * 当项目不以 Java 模块方式运行（如 IDE 直接运行 main）时，
 * JVM 无法自动加载 JavaFX 模块，需要通过一个不继承 Application 的类触发启动，
 * 让 JavaFX 通过 classpath 自动发现并初始化自身。
 * </p>
 * <pre>
 * --add-opens javafx.controls/javafx.scene.control.skin=org.controlsfx.controls
 * --add-exports javafx.controls/javafx.scene.control.skin=org.controlsfx.controls
 * --add-opens javafx.graphics/javafx.scene=org.controlsfx.controls
 * --add-exports javafx.graphics/javafx.scene=org.controlsfx.controls
 * --enable-native-access=javafx.graphics
 * </pre>
 *
 * @author bajin
 */
public class Launcher {
    public static void main(String[] args) {
        /*System.setProperty("java.system.class.loader", "jdk.internal.loader.ClassLoaders$AppClassLoader");
        // Add the VM argument programmatically
        ModuleLayer.Controller controller = ModuleLayer.boot().defineModulesWithOneLoader(
                ModuleFinder.of(Path.of("/path/to/controlsfx.jar")),
                ClassLoader.getSystemClassLoader()
        );*/
        Application.launch(PmreportjavafxApplication.class, args);
        // PmreportjavafxApplication.main(args);
    }
}
