package org.ling.fs.repo;

import org.ling.Repository;
import org.ling.fs.api.FileSystem;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

public class InMemoryFileSystem implements Repository<UUID, FileSystem> {

    private final Map<UUID, FileSystem> fileSystems = new HashMap<>();

    @Override
    public Map<UUID, FileSystem> getAll() {
        return Map.copyOf(fileSystems);
    }

    @Override
    public Optional<FileSystem> get(UUID key) {
        return Optional.ofNullable(this.fileSystems.get(key));
    }

    @Override
    public FileSystem set(UUID key, FileSystem value) {
        return this.fileSystems.put(key, value);
    }

    @Override
    public boolean hasKey(UUID key) {
        return this.fileSystems.containsKey(key);
    }

    @Override
    public boolean hasValue(FileSystem value) {
        return this.fileSystems.containsValue(value);
    }
}
