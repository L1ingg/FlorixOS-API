package org.ling.device;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

public class DeviceRegistry {
    private final Map<UUID, Device> devices = new HashMap<>();

    public Device addDevice(Device device) {
        return this.devices.put(device.getUuid(), device);
    }

    public Optional<Device> getDevice(UUID uuid) {
        return Optional.of(this.devices.get(uuid));
    }

    public Device removeDevice(UUID uuid) {
        if (devices.containsKey(uuid))
            return this.devices.remove(uuid);
        return null;
    }

    public Map<UUID, Device> getDevices() {
        return Map.copyOf(devices);
    }
}
