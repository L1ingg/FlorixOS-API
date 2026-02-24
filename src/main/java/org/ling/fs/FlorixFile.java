package org.ling.fs;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class FlorixFile implements File {
    private final UUID uuid;
    private String name;
    private byte[] data;
    private Directory parent;
    private final Map<String, String> meta = new HashMap<>();
    private final long createdAt;
    private long modifiedAt;


    public FlorixFile(UUID uuid, String name, byte[] data) {
        this.uuid = uuid;
        this.name = name;
        this.data = data;
        this.createdAt = System.currentTimeMillis();
        this.meta.put("createdAt", String.valueOf(this.createdAt));
        this.modifiedAt = System.currentTimeMillis();
        this.meta.put("modifiedAt", String.valueOf(this.modifiedAt));
    }

    @Override
    public UUID getUUID() {
        return this.uuid;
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
    public byte[] read() {
        return data.clone();
    }

    @Override
    public void write(byte[] data) {
        this.data = data;
    }

    @Override
    public boolean isEmpty() {
        return this.data.length < 0;
    }

    @Override
    public Directory getParent() {
        return this.parent;
    }

    @Override
    public void setParent(Directory parent) {
        this.parent = parent;
    }

    @Override
    public long getSize() {
        return this.data.length;
    }

    @Override
    public long getCreatedAt() {
        return this.createdAt;
    }

    @Override
    public long getModifiedAt() {
        return this.modifiedAt;
    }

    @Override
    public Map<String, String> getMetadata() {
        return Map.copyOf(this.meta);
    }

    @Override
    public String addMetadata(String key, String value) {
        return this.meta.put(key, value);
    }

    @Override
    public String removeMetadata(String key) {
        return this.meta.remove(key);
    }
}
