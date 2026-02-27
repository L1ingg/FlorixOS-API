package org.ling.event.device.keyboard;

import org.ling.device.Device;
import org.ling.event.Listener;
import org.ling.keyboard.Keyboard;

public class OnKeyboardInput extends KeyboardEvent {
    public OnKeyboardInput(Device device, Keyboard keyboard) {
        super(device, keyboard);
    }

    @Override
    public void dispatch(Listener listener) {
        listener.onKeyboardInput(this);
    }
}
