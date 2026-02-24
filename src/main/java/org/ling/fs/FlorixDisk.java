package org.ling.fs;

import java.util.UUID;

public class FlorixDisk implements Disk {
    private final UUID uuid;
    private final long capacity;

    public FlorixDisk(UUID uuid, long capacity) {
        this.uuid = uuid;
        this.capacity = capacity;
    }

    @Override
    public UUID getUUID() {
        return this.uuid;
    }

    @Override
    public long getTotalSpace() {
        return capacity;
    }


}
