package com.smarthome.device;

public class Camera extends Device {
    public Camera(String name) {
        super(name);
    }

    public void startRecording() { setState("Recording"); }
    public void stopRecording() { setState("Stopped"); }
}
