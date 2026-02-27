package org.ling.device;

import java.util.Map;
import java.util.Optional;
import java.util.UUID;

public interface Device {
    String getName();
    void rename(String name);
    UUID getUuid();
    Map<UUID, Module> getModules();
    Optional<Module> getModule(UUID uuid);
    Module removeModule(UUID uuid);
    Module addModule(Module module);
}
