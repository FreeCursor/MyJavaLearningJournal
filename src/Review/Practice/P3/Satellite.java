package Review.Practice.P3;

/**
 * 这是一个符合 AP CSA FRQ 标准的类定义
 */
public class Satellite {
    // 1. 私有成员变量 (Encapsulation - 必考)
    private String id;
    private double altitude; // 轨道高度
    private boolean isActive;

    // 2. 静态变量 (Static Variable - 考点：所有对象共享)
    private static int totalSatellites = 0;

    // 3. 构造函数重载 (Constructor Overloading)
    // 默认构造函数
    public Satellite() {
        id = "Unknown";
        altitude = 0.0;
        isActive = false;
        totalSatellites++;
    }

    // 带参数的构造函数
    public Satellite(String id, double altitude) {
        this.id = id;        // 使用 this 区分成员变量和参数
        this.altitude = altitude;
        this.isActive = true;
        totalSatellites++;
    }

    // 4. 访问器方法 (Accessor Methods / Getters)
    public double getAltitude() {
        return altitude;
    }

    public static int getTotalSatellites() {
        return totalSatellites; // 静态方法访问静态变量
    }

    // 5. 修改器方法 (Mutator Methods / Setters)
    public void setAltitude(double newAlt) {
        if (newAlt > 0) { // 逻辑校验
            altitude = newAlt;
        }
    }

    // 6. 功能性实例方法 (Instance Method)
    public void decommission() {
        isActive = false;
        System.out.println(id + " is now offline.");
    }

    // 7. toString 方法 (Override - 必考)
    public String toString() {
        return "Satellite " + id + " is at " + altitude + "km. Active: " + isActive;
    }
}