package com.bajins.tools.pmreportjavafx.utils;

/**
 * 子窗口的默认位置与尺寸（屏幕坐标系，单位为像素）
 *
 * @param x      窗口左上角横坐标
 * @param y      窗口左上角纵坐标
 * @param width  窗口宽度
 * @param height 窗口高度
 * @author bajins
 */
public record WindowGeometry(double x, double y, double width, double height) {

    /**
     * 以父窗口当前的宽高和位置生成子窗口的默认几何信息
     * <p>子窗口与父窗口同宽高，并从父窗口左上角开始绘制，因此完全覆盖父窗口的客户区。</p>
     *
     * @param parentX      父窗口左上角横坐标
     * @param parentY      父窗口左上角纵坐标
     * @param parentWidth  父窗口宽度
     * @param parentHeight 父窗口高度
     * @return 与父窗口同尺寸、同位置的子窗口几何信息
     */
    public static WindowGeometry of(double parentX, double parentY, double parentWidth, double parentHeight) {
        return new WindowGeometry(parentX, parentY, parentWidth, parentHeight);
    }
}
