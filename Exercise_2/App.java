import java.util.ArrayList;

public class App {
    public static void main(String[] args) {
        ArrayList<SmartDevice> homeHub = new ArrayList<SmartDevice>();

        SmartLight livingRoom = new SmartLight("Living Room");
        SmartLight kitchen = new SmartLight("Kitchen");
        SmartThermostat hallway = new SmartThermostat("Hallway");

        homeHub.add(livingRoom);
        homeHub.add(kitchen);
        homeHub.add(hallway);

        livingRoom.turnOn();
        hallway.turnOn();

        kitchen.setLevel(75);

        System.out.println("Active Devices Count: " + SmartDevice.activeDevicesCount);

        for (SmartDevice device : homeHub) {
            device.performSelfDiagnostic();
        }
    }
}

interface Powerable {
    void turnOn();
    void turnOff();
}

interface Adjustable {
    void setLevel(int level);
}

abstract class SmartDevice implements Powerable {
    protected String deviceName;
    protected boolean isOn;
    public static int activeDevicesCount = 0;

    public SmartDevice(String deviceName) {
        this.deviceName = deviceName;
        this.isOn = false;
    }

    public void turnOn() {
        if (!isOn) {
            isOn = true;
            activeDevicesCount++;
            System.out.println(deviceName + " is now ON.");
        } else {
            System.out.println(deviceName + " is already ON.");
        }
    }

    public void turnOff() {
        if (isOn) {
            isOn = false;
            activeDevicesCount--;
            System.out.println(deviceName + " is now OFF.");
        } else {
            System.out.println(deviceName + " is already OFF.");
        }
    }

    public abstract void performSelfDiagnostic();
}

class SmartLight extends SmartDevice implements Adjustable {
    private int brightness;

    public SmartLight(String deviceName) {
        super(deviceName);
        this.brightness = 0;
    }

    @Override
    public void turnOn() {
        if (!isOn) {
            isOn = true;
            activeDevicesCount++;
            System.out.println(deviceName + " Light is now ON.");
        } else {
            System.out.println(deviceName + " Light is already ON.");
        }
    }

    @Override
    public void turnOff() {
        if (isOn) {
            isOn = false;
            activeDevicesCount--;
            System.out.println(deviceName + " Light is now OFF.");
        } else {
            System.out.println(deviceName + " Light is already OFF.");
        }
    }

    @Override
    public void setLevel(int level) {
        if (!isOn) {
            System.out.println("Cannot adjust: Device is OFF.");
            return;
        }

        if (level < 0 || level > 100) {
            throw new IllegalArgumentException("Brightness must be between 0 and 100.");
        }

        brightness = level;
        System.out.println(deviceName + " Light brightness set to " + brightness + ".");
    }

    @Override
    public void performSelfDiagnostic() {
        System.out.println("Checking LED health...");
    }
}

class SmartThermostat extends SmartDevice implements Adjustable {
    private int temperature;

    public SmartThermostat(String deviceName) {
        super(deviceName);
        this.temperature = 70;
    }

    @Override
    public void turnOn() {
        System.out.println("HVAC System Starting...");
        super.turnOn();
    }

    @Override
    public void setLevel(int level) {
        if (!isOn) {
            System.out.println("Cannot adjust: Device is OFF.");
            return;
        }

        if (level < 60 || level > 80) {
            throw new IllegalArgumentException("Temperature must be between 60 and 80.");
        }

        temperature = level;
        System.out.println(deviceName + " Thermostat temperature set to " + temperature + ".");
    }

    @Override
    public void performSelfDiagnostic() {
        System.out.println("Checking temperature sensors...");
    }
}
