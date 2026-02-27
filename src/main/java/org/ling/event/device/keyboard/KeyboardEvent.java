package org.ling.event.device.keyboard;

import org.ling.device.Device;
import org.ling.event.device.DeviceEvent;
import org.ling.keyboard.Keyboard;

public abstract class KeyboardEvent extends DeviceEvent {
    private final Keyboard keyboard;

    public Keyboard getKeyboard() {
        return keyboard;
    }

    public KeyboardEvent(Device device, Keyboard keyboard) {
        super(device);
        this.keyboard = keyboard;
    }
}
