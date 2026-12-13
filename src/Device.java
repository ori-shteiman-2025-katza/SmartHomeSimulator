public abstract class Device {
    private static int nextId = 1000;

    private final int id;
    private String name;
    private boolean poweredOn;

    public Device(String name) {
        this.id = nextId++;
        this.name = name;
        this.poweredOn = false;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public final boolean isPoweredOn() {
        return poweredOn;
    }

    public final void turnOn() {
        this.poweredOn = true;
    }

    public final void turnOff() {
        this.poweredOn = false;
    }

    public abstract void operate();

    @Override
    public String toString() {
        String state;
        if (poweredOn) {
            state = "ON";
        } else {
            state = "OFF";
        }
        return "#" + id + " | " + name + " | " + state;
    }
}