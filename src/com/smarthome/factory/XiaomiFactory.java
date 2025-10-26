package com.smarthome.factory;

import com.smarthome.device.*;

public class XiaomiFactory extends DeviceFactory {
    @Override
    public Device createLight() {
        return new Light("Xiaomi Light");
    }

    @Override
    public Device createThermostat() {
        return new Thermostat("Xiaomi Thermostat");
    }

    @Override
    public Device createCamera() {
        return new Camera("Xiaomi Camera");
    }
}
