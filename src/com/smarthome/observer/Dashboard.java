package com.smarthome.observer;

// 👁️ Concrete Observer
public class Dashboard implements Observer {
    @Override
    public void update(String deviceName, String state) {
        System.out.println("[Dashboard] " + deviceName + " changed to " + state);
    }
}
