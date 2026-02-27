package org.ling.fs.api;

import org.ling.Repository;

import java.util.List;
import java.util.UUID;

public interface DirectoryRepository extends Repository<UUID, Directory> {
    List<Directory> findByFileSystemUuid(UUID uuid);
    List<Directory> findByName(String name);
}
