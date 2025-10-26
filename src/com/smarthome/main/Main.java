package com.smarthome.main;

import com.smarthome.core.SmartHomeHub;
import com.smarthome.device.Device;
import com.smarthome.factory.*;
import com.smarthome.observer.Dashboard;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== SMART HOME CONTROL SYSTEM ===\n");

        Dashboard dashboard = new Dashboard();                // Observer
        SmartHomeHub hub = SmartHomeHub.getInstance();         // Singleton

        DeviceFactory factory = new PhilipsFactory();          // Abstract Factory

        Device light = factory.createLight();
        Device camera = factory.createCamera();

        // Đăng ký observer cho thiết bị
        light.attach(dashboard);
        camera.attach(dashboard);

        // Thêm thiết bị vào trung tâm quản lý
        hub.addDevice(light);
        hub.addDevice(camera);

        // Mô phỏng thao tác người dùng
        light.setState("ON");
        camera.setState("Recording");

        // Hiển thị danh sách thiết bị
        System.out.println("\n=== Current Device Status ===");
        hub.showAllDevices();
    }
}
