package org.ling.device;

import org.ling.event.EventBus;
import org.ling.event.device.OnDeviceCreate;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

public class AbstractDevice implements Device {
    private final UUID uuid;
    private String name;
    private Map<UUID, Module> modules = new HashMap<>();

    public AbstractDevice(UUID uuid, String name, EventBus eventBus) {
        this.uuid = uuid;
        this.name = name;
        eventBus.post(new OnDeviceCreate(this));
    }

    public AbstractDevice(UUID uuid, String name, Map<UUID, Module> modules, EventBus eventBus) {
        this.uuid = uuid;
        this.name = name;
        this.modules = modules;
        eventBus.post(new OnDeviceCreate(this));
    }

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public void rename(String name) {
        this.name = name;
    }

    @Override
    public UUID getUuid() {
        return this.uuid;
    }

    @Override
    public Map<UUID, Module> getModules() {
        return Map.copyOf(this.modules);
    }


    @Override
    public Optional<Module> getModule(UUID uuid) {
        return Optional.ofNullable(this.modules.get(uuid));
    }

    @Override
    public Module removeModule(UUID uuid) {
        return this.modules.remove(uuid);
    }

    @Override
    public Module addModule(Module module) {
        return this.modules.put(module.getUuid(), module);
    }

    public static class DeviceBuilder {
        private UUID uuid;
        private String name;
        private final Map<UUID, Module> modules = new HashMap<>();
        private EventBus eventBus;

        public DeviceBuilder uuid(UUID uuid) { this.uuid = uuid; return this; }
        public DeviceBuilder name(String name) { this.name = name; return this; }
        public DeviceBuilder module(Module module) { modules.put(module.getUuid(), module); return this; }
        public DeviceBuilder eventBus(EventBus eventBus) { this.eventBus = eventBus; return this; }

        public AbstractDevice build() {
            if (uuid == null) throw new IllegalStateException("UUID required");
            if (name == null) throw new IllegalStateException("Name required");
            if (eventBus == null) throw new IllegalStateException("EventBus required");
            return new AbstractDevice(uuid, name, Map.copyOf(modules), eventBus);
        }
    }
}
