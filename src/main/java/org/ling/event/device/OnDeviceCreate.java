package org.ling.event.device;

import org.ling.device.Device;
import org.ling.event.Listener;

public class OnDeviceCreate extends DeviceEvent {
    public OnDeviceCreate(Device device) {
        super(device);
    }


    @Override
    public void dispatch(Listener listener) {
        listener.onDeviceCreate(this);
    }
}
