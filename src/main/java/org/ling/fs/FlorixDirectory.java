package org.ling.fs;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class FlorixDirectory implements Directory {
    private final UUID uuid;
    private String name;
    private Directory parent;
    private Map<String, File> filesByName = new HashMap<>();
    private Map<String, Directory> subByName = new HashMap<>();
    private Map<String, String> meta = new HashMap<>();
    private final long createdAt;

    public FlorixDirectory(UUID uuid, String name, Directory parent) {
        this.uuid = uuid;
        this.name = name;
        this.parent = parent;
        this.createdAt = System.currentTimeMillis();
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
    public Directory getParent() {
        return this.parent;
    }

    @Override
    public void setParent(Directory parent) {
        this.parent = parent;
    }

    @Override
    public Map<String, File> getFiles() {
        return Collections.unmodifiableMap(filesByName);
    }

    @Override
    public File getFileByName(String name) {
        return filesByName.get(name);
    }

    @Override
    public File getFileByUuid(UUID uuid) {
        for (File f : filesByName.values()) {
            if (f.getUUID().equals(uuid)) return f;
        }
        return null;
    }

    @Override
    public void addFile(File file) {
        filesByName.put(file.getName(), file);
    }

    @Override
    public void removeFile(String name) {
        filesByName.remove(name);
    }

    @Override
    public void removeFile(UUID uuid) {
        filesByName.values().removeIf(f -> f.getUUID().equals(uuid));
    }

    @Override
    public Map<String, Directory> getSubDirectories() {
        return Collections.unmodifiableMap(subByName);
    }

    @Override
    public Directory getDirectoryByName(String name) {
        return subByName.get(name);
    }

    @Override
    public Directory getDirectoryByUuid(UUID uuid) {
        for (Directory d : subByName.values()) {
            if (d.getUUID().equals(uuid)) return d;
        }
        return null;
    }

    @Override
    public void addDirectory(Directory sub) {
        subByName.put(sub.getName(), sub);
    }

    @Override
    public void removeDirectory(String name) {
        subByName.remove(name);
    }

    @Override
    public void removeDirectory(UUID uuid) {
        subByName.values().removeIf(d -> d.getUUID().equals(uuid));
    }

    @Override
    public Map<String, String> getMetadata() {
        return Collections.unmodifiableMap(meta);
    }

    @Override
    public String addMetadata(String key, String value) {
        return meta.put(key, value);
    }

    @Override
    public void removeMetadata(String key) {
        meta.remove(key);
    }

    @Override
    public long getCreatedAt() {
        return this.createdAt;
    }
}