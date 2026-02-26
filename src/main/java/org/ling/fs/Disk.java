package org.ling.fs;

import java.util.UUID;

public interface Disk {
    UUID getUuid();
    long getTotalSpace();
}
