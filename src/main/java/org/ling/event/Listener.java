package org.ling.event;

import org.ling.event.device.OnDeviceCreate;
import org.ling.event.device.keyboard.OnKeyboardInput;

public abstract class Listener {
    public void onDeviceCreate(OnDeviceCreate event) {}
    public void onKeyboardInput(OnKeyboardInput event) {}
}
