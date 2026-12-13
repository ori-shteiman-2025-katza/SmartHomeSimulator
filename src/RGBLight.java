public class RGBLight extends SmartLight {
    private String color;

    public RGBLight(String name) {
        super(name);
        this.color = "White";
    }

    public String getColor() {
        return color;
    }

    public RGBLight setColor(String color) {
        this.color = color;
        return this;
    }

    @Override
    public void operate() {
        super.operate();
        System.out.println(getName() + ": Color is " + color);
    }

    @Override
    public String toString() {
        return super.toString() + " | Color: " + color;
    }
}