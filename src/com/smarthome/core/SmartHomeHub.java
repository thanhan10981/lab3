package com.smarthome.core;

import com.smarthome.device.Device;
import java.util.ArrayList;
import java.util.List;

// 🧍‍♂️ Pattern: Singleton
public class SmartHomeHub {
    private static SmartHomeHub instance;
    private List<Device> devices = new ArrayList<>();

    private SmartHomeHub() {}

    public static SmartHomeHub getInstance() {
        if (instance == null) {
            instance = new SmartHomeHub();
        }
        return instance;
    }

    public void addDevice(Device d) {
        devices.add(d);
    }

    public void showAllDevices() {
        for (Device d : devices) {
            System.out.println(d.getName() + " - " + d.getState());
        }
    }
}
