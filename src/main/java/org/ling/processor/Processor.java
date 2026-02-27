package org.ling.processor;

import org.ling.device.Module;

import java.util.Optional;
import java.util.UUID;

public interface Processor extends Module {
    UUID run(String script);
    void kill(UUID pid);
    Optional<Process> get(UUID pid);
}
