package Review.Practice.P2;

public class Device {
    private String location;
    private boolean isOn;

    // 构造函数
    public Device(String loc) {
        location = loc;
        isOn = false;
    }

    public String getLocation() { return location; }
    public boolean getStatus() { return isOn; }

    public void setStatus(boolean status) {
        isOn = status;
    }
}
