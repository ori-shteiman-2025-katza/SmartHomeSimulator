public final class SmartLock extends Device {
    private boolean locked;

    public SmartLock(String name) {
        super(name);
        this.locked = true;
    }

    public boolean isLocked() {
        return locked;
    }

    public void lock() {
        this.locked = true;
    }

    public void unlock() {
        this.locked = false;
    }

    @Override
    public void operate() {
        String lockState;
        if (locked) {
            lockState = "Locked";
        } else {
            lockState = "Unlocked";
        }
        System.out.println(getName() + ": " + lockState);
    }

    @Override
    public String toString() {
        String lockState;
        if (locked) {
            lockState = "Locked";
        } else {
            lockState = "Unlocked";
        }
        return super.toString() + " | " + lockState;
    }
}