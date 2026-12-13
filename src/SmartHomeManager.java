public class SmartHomeManager {

    private Device[] generateDevices() {
        Device[] devices = new Device[10];

        devices[0] = new SmartLight("Living Room Light")
                .setBrightness(80)
                .setTemperature(4000);

        devices[1] = new SmartLight("Kitchen Light")
                .setBrightness(60)
                .setTemperature(5000);

        RGBLight gamingLight = new RGBLight("Gaming Room Light");
        gamingLight.setColor("Blue");
        gamingLight.setBrightness(90).setTemperature(3500);
        devices[2] = gamingLight;

        RGBLight bedroomLight = new RGBLight("Bedroom Light");
        bedroomLight.setColor("Purple");
        bedroomLight.setBrightness(30).setTemperature(2700);
        devices[3] = bedroomLight;

        Thermostat livingAc = new Thermostat("Living Room AC");
        livingAc.setTargetTemperature(24);
        devices[4] = livingAc;

        Thermostat bedroomAc = new Thermostat("Bedroom AC");
        bedroomAc.setTargetTemperature(20);
        devices[5] = bedroomAc;

        SecurityCamera entranceCam = new SecurityCamera("Entrance Camera");
        entranceCam.setNightVision(true);
        devices[6] = entranceCam;

        SecurityCamera gardenCam = new SecurityCamera("Garden Camera");
        gardenCam.setNightVision(false);
        devices[7] = gardenCam;

        SmartLock frontDoor = new SmartLock("Front Door");
        frontDoor.lock();
        devices[8] = frontDoor;

        SmartLock backDoor = new SmartLock("Back Door");
        backDoor.unlock();
        devices[9] = backDoor;

        return devices;
    }

    public void printDevices(Device[] devices) {
        for (int i = 0; i < devices.length; i++) {
            if (devices[i] != null) {
                System.out.println(devices[i].toString());
            }
        }
    }

    public void operateActiveDevices(Device[] devices) {
        for (int i = 0; i < devices.length; i++) {
            if (devices[i] != null && devices[i].isPoweredOn()) {
                devices[i].operate();
            }
        }
    }

    public int countActiveDevices(Device[] devices) {
        int count = 0;
        for (int i = 0; i < devices.length; i++) {
            if (devices[i] != null && devices[i].isPoweredOn()) {
                count++;
            }
        }
        return count;
    }

    public void turnOffAllDevices(Device[] devices) {
        for (int i = 0; i < devices.length; i++) {
            if (devices[i] != null) {
                devices[i].turnOff();
            }
        }
    }

    public void start() {
        Device[] devices = generateDevices();

        printDevices(devices);
        System.out.println();

        devices[0].turnOn();
        devices[2].turnOn();
        devices[4].turnOn();
        devices[6].turnOn();
        devices[9].turnOn();

        System.out.println("Active devices: " + countActiveDevices(devices));
        System.out.println();

        System.out.println("Operating active devices:");
        operateActiveDevices(devices);
        System.out.println();

        devices[2].turnOff();
        System.out.println("Active devices: " + countActiveDevices(devices));

        turnOffAllDevices(devices);
        System.out.println("Active devices: " + countActiveDevices(devices));
        System.out.println();

        printDevices(devices);
    }
}