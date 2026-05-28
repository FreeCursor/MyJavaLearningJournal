package Review.Practice.P2;

import java.lang.classfile.Superclass;

public class SmartLight {
    /*属性：一个整数 brightness（亮度），范围 0-100。

    构造函数：接受一个位置字符串 loc。它必须调用父类构造器，并将亮度初始设置为 60。

    方法 setBrightness(int level)：更新亮度。

    重写 toString()：返回格式为 "Location: [location], Status: [on/off], Brightness: [level]" 的字符串。
    */
    private int brightness;
    public SmartLight(int brightness) {
        this.brightness = brightness;
    }
    public int Local(){
        return 60;
    }
}
