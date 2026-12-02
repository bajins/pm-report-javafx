module com.bajins.tools.pmreportjavafx {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;

    requires org.controlsfx.controls;
    requires com.dlsc.gemsfx;
    requires net.synedra.validatorfx;
    requires org.kordamp.ikonli.javafx;
    requires org.kordamp.bootstrapfx.core;
    requires org.apache.poi.poi;
    requires org.apache.poi.ooxml;
    requires cn.hutool;
    requires java.sql;
    requires org.apache.commons.lang3;
    requires io.avaje.inject;
    requires javax.inject;
    requires jdeploy.desktop.lib.core;
    requires jdeploy.desktop.lib.javafx;

    opens com.bajins.tools.pmreportjavafx to javafx.fxml, org.controlsfx.controls;
    exports com.bajins.tools.pmreportjavafx;
    exports com.bajins.tools.pmreportjavafx.utils;
    opens com.bajins.tools.pmreportjavafx.utils to javafx.fxml;
    exports com.bajins.tools.pmreportjavafx.model;
    opens com.bajins.tools.pmreportjavafx.model to javafx.fxml;
    exports com.bajins.tools.pmreportjavafx.controller;
    opens com.bajins.tools.pmreportjavafx.controller to javafx.fxml;
    exports com.bajins.tools.pmreportjavafx.service;
    opens com.bajins.tools.pmreportjavafx.service to javafx.fxml;
    // 必须提供生成的模块类
    provides io.avaje.inject.spi.InjectExtension with com.bajins.tools.pmreportjavafx.PmreportjavafxModule;  // 编译后生成
}