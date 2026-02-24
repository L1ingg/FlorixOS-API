package org.ling;

import java.util.UUID;

public interface Disk {
    UUID getUUID();
    long getTotalSpace();
}
