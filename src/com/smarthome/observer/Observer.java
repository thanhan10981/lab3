package com.smarthome.observer;

// 👁️ Pattern: Observer (interface)
public interface Observer {
    void update(String deviceName, String state);
}
