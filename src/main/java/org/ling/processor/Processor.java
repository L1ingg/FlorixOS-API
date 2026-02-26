package org.ling.processor;

import java.util.Optional;
import java.util.UUID;

public interface Processor {
    UUID getUuid();
    UUID run(String script);
    void kill(UUID pid);
    Optional<Process> get(UUID pid);
}
