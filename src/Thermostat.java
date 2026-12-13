public class Thermostat extends Device {
    private int targetTemperature;

    public Thermostat(String name) {
        super(name);
        this.targetTemperature = 22;
    }

    public int getTargetTemperature() {
        return targetTemperature;
    }

    public void setTargetTemperature(int value) {
        if (value >= 16 && value <= 30) {
            this.targetTemperature = value;
        }
    }

    @Override
    public void operate() {
        System.out.println(getName() + ": Regulating temperature to " + targetTemperature + " C");
    }

    @Override
    public String toString() {
        return super.toString() + " | Target: " + targetTemperature + " C";
    }
}