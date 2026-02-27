package org.ling.event.device;

import org.ling.device.Device;
import org.ling.event.Event;

public abstract class DeviceEvent implements Event {
    private final Device device;

    public DeviceEvent(Device device) {
        this.device = device;
    }

    public Device getDevice() {
        return device;
    }
}
