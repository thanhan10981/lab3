package com.smarthome.device;

public class Thermostat extends Device {
    public Thermostat(String name) {
        super(name);
    }

    public void setTemperature(String temp) {
        setState("Temperature: " + temp);
    }
}
