package org.ling.fs;

import org.ling.fs.api.Directory;
import org.ling.fs.api.File;
import org.ling.fs.api.FileSystem;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class AbstractDirectory implements Directory {
    private final UUID uuid;
    private String name;
    private Directory parent;
    private final FileSystem fileSystem;
    private final Map<UUID, File> filesByUuid = new HashMap<>();
    private final Map<String, UUID> fileNameIndex = new HashMap<>();
    private final Map<UUID, Directory> subByUuid = new HashMap<>();
    private final Map<String, UUID> subNameIndex = new HashMap<>();
    private final Map<String, String> meta = new HashMap<>();
    private final long createdAt;

    public AbstractDirectory(UUID uuid, String name, Directory parent, FileSystem fileSystem) {
        this.uuid = uuid;
        this.name = name;
        this.parent = parent;
        this.fileSystem = fileSystem;
        this.createdAt = System.currentTimeMillis();
    }

    @Override
    public UUID getUuid() {
        return this.uuid;
    }

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public void rename(String name) {
        if (parent != null) {
            parent.removeDirectory(this.uuid);
            this.name = name;
            parent.addDirectory(this);
        } else {
            this.name = name;
        }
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
        Map<String, File> map = new HashMap<>();
        for (Map.Entry<String, UUID> e : fileNameIndex.entrySet()) {
            map.put(e.getKey(), filesByUuid.get(e.getValue()));
        }
        return Collections.unmodifiableMap(map);
    }

    @Override
    public File getFileByName(String name) {
        UUID id = fileNameIndex.get(name);
        return id == null ? null : filesByUuid.get(id);
    }

    @Override
    public File getFileByUuid(UUID uuid) {
        return filesByUuid.get(uuid);
    }

    @Override
    public void addFile(File file) {
        filesByUuid.put(file.getUuid(), file);
        fileNameIndex.put(file.getName(), file.getUuid());
    }

    @Override
    public void removeFile(String name) {
        UUID id = fileNameIndex.remove(name);
        if (id != null) filesByUuid.remove(id);
    }

    @Override
    public void removeFile(UUID uuid) {
        File f = filesByUuid.remove(uuid);
        if (f != null) fileNameIndex.remove(f.getName());
    }

    // --- Subdirectories ---
    @Override
    public Map<String, Directory> getSubDirectories() {
        Map<String, Directory> map = new HashMap<>();
        for (Map.Entry<String, UUID> e : subNameIndex.entrySet()) {
            map.put(e.getKey(), subByUuid.get(e.getValue()));
        }
        return Collections.unmodifiableMap(map);
    }

    @Override
    public Directory getDirectoryByName(String name) {
        UUID id = subNameIndex.get(name);
        return id == null ? null : subByUuid.get(id);
    }

    @Override
    public Directory getDirectoryByUuid(UUID uuid) {
        return subByUuid.get(uuid);
    }

    @Override
    public void addDirectory(Directory sub) {
        subByUuid.put(sub.getUuid(), sub);
        subNameIndex.put(sub.getName(), sub.getUuid());
    }

    @Override
    public void removeDirectory(String name) {
        UUID id = subNameIndex.remove(name);
        if (id != null) subByUuid.remove(id);
    }

    @Override
    public void removeDirectory(UUID uuid) {
        Directory d = subByUuid.remove(uuid);
        if (d != null) subNameIndex.remove(d.getName());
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

    @Override
    public FileSystem getFileSystem() {
        return this.fileSystem;
    }
}