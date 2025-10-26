package com.smarthome.factory;

import com.smarthome.device.*;

public class PhilipsFactory extends DeviceFactory {
    @Override
    public Device createLight() {
        return new Light("Philips Light");
    }

    @Override
    public Device createThermostat() {
        return new Thermostat("Philips Thermostat");
    }

    @Override
    public Device createCamera() {
        return new Camera("Philips Camera");
    }
}
