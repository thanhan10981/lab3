package com.smarthome.device;

import com.smarthome.observer.Observer;
import com.smarthome.observer.Subject;
import java.util.ArrayList;
import java.util.List;

// 🧱 Abstract Class + Subject trong Observer Pattern
public abstract class Device implements Subject {
    protected List<Observer> observers = new ArrayList<>();
    protected String name;
    protected String state;

    public Device(String name) {
        this.name = name;
        this.state = "OFF";
    }

    public String getName() { return name; }
    public String getState() { return state; }

    public void setState(String state) {
        this.state = state;
        notifyObservers();
    }

    @Override
    public void attach(Observer o) { observers.add(o); }

    @Override
    public void detach(Observer o) { observers.remove(o); }

    @Override
    public void notifyObservers() {
        for (Observer o : observers) {
            o.update(name, state);
        }
    }
}
