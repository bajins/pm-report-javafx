package com.bajins.tools.pmreportjavafx.utils;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * 子窗口默认尺寸计算单元测试
 * <p>子窗口默认与父窗口同宽高并位于父窗口左上角；不依赖 JavaFX 运行环境。</p>
 */
class WindowGeometryTest {

    /**
     * 容许的浮点误差
     */
    private static final double DELTA = 1e-9;

    @Test
    void shouldMatchParentSizeAndPosition() {
        // 父窗口被用户缩小到 800x600 并移到 (120, 80)
        WindowGeometry geometry = WindowGeometry.of(120, 80, 800, 600);

        assertEquals(800, geometry.width(), DELTA, "子窗口宽度应等于父窗口宽度");
        assertEquals(600, geometry.height(), DELTA, "子窗口高度应等于父窗口高度");
        assertEquals(120, geometry.x(), DELTA, "子窗口横坐标应与父窗口一致");
        assertEquals(80, geometry.y(), DELTA, "子窗口纵坐标应与父窗口一致");
    }
}
