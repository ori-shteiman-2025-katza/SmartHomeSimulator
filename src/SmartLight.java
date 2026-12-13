public class SmartLight extends Device {
    private int brightness;
    private int temperature;

    public SmartLight(String name) {
        super(name);
        this.brightness = 50;
        this.temperature = 3000;
    }

    public int getBrightness() {
        return brightness;
    }

    public int getTemperature() {
        return temperature;
    }

    public SmartLight setBrightness(int value) {
        if (value >= 0 && value <= 100) {
            this.brightness = value;
        }
        return this;
    }

    public SmartLight setTemperature(int value) {
        if (value >= 2700 && value <= 6500) {
            this.temperature = value;
        }
        return this;
    }

    @Override
    public void operate() {
        System.out.println(getName() + ": Lighting at " + brightness + "%, " + temperature + "K");
    }

    @Override
    public String toString() {
        return super.toString() + " | Brightness: " + brightness + "% | Temperature: " + temperature + "K";
    }
}