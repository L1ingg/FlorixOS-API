package org.ling.fs.repo;

import org.ling.Repository;
import org.ling.fs.api.Directory;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

public class InMemoryDirectory implements Repository<UUID, Directory> {
    private final Map<UUID, Directory> directories = new HashMap<>();

    @Override
    public Map<UUID, Directory> getAll() {
        return Map.copyOf(directories);
    }

    @Override
    public Optional<Directory> get(UUID key) {
        return Optional.ofNullable(this.directories.get(key));
    }

    @Override
    public Directory set(UUID key, Directory value) {
        return this.directories.put(key, value);
    }

    @Override
    public boolean hasKey(UUID key) {
        return this.directories.containsKey(key);
    }

    @Override
    public boolean hasValue(Directory value) {
        return this.directories.containsValue(value);
    }
}
