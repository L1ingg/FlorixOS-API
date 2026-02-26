package org.ling.fs;

import java.util.UUID;

public class AbstractDisk implements Disk {
    private final UUID uuid;
    private final long totalSpace;

    public AbstractDisk(UUID uuid, long totalSpace) {
        this.uuid = uuid;
        this.totalSpace = totalSpace;
    }

    @Override
    public UUID getUuid() {
        return this.uuid;
    }

    @Override
    public long getTotalSpace() {
        return totalSpace;
    }


}
