public class SecurityCamera extends Device {
    private boolean nightVision;

    public SecurityCamera(String name) {
        super(name);
        this.nightVision = false;
    }

    public boolean isNightVision() {
        return nightVision;
    }

    public void setNightVision(boolean enabled) {
        this.nightVision = enabled;
    }

    @Override
    public void operate() {
        String nvStatus;
        if (nightVision) {
            nvStatus = "ON";
        } else {
            nvStatus = "OFF";
        }
        System.out.println(getName() + ": Recording (Night Vision: " + nvStatus + ")");
    }

    @Override
    public String toString() {
        String nvStatus;
        if (nightVision) {
            nvStatus = "ON";
        } else {
            nvStatus = "OFF";
        }
        return super.toString() + " | Night Vision: " + nvStatus;
    }
}