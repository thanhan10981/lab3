package com.smarthome.device;

public class Light extends Device {
    public Light(String name) {
        super(name);
    }

    public void turnOn() { setState("ON"); }
    public void turnOff() { setState("OFF"); }
}
