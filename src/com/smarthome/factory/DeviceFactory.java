package com.smarthome.factory;

import com.smarthome.device.Device;

// 🏭 Pattern: Abstract Factory
public abstract class DeviceFactory {
    public abstract Device createLight();
    public abstract Device createThermostat();
    public abstract Device createCamera();
}
