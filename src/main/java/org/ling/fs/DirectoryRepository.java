package org.ling.fs;

import org.ling.Repository;

import java.util.List;
import java.util.UUID;

public interface DirectoryRepository extends Repository<UUID, Directory> {
    List<Directory> findByDiskUuid(UUID uuid);
    List<Directory> findByName(String name);
}
