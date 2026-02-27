package org.ling.fs.api;

import java.util.Map;
import java.util.UUID;

public interface Directory {
    UUID getUuid();

    String getName();
    void rename(String name);

    Directory getParent();
    void setParent(Directory parent);

    Map<String, File> getFiles();
    File getFileByName(String name);
    File getFileByUuid(UUID uuid);
    void addFile(File file);
    void removeFile(String name);
    void removeFile(UUID uuid);

    Map<String, Directory> getSubDirectories();
    Directory getDirectoryByName(String name);
    Directory getDirectoryByUuid(UUID uuid);
    void addDirectory(Directory directory);
    void removeDirectory(String name);
    void removeDirectory(UUID uuid);

    Map<String, String> getMetadata();
    String addMetadata(String key, String value);
    void removeMetadata(String key);

    long getCreatedAt();

    FileSystem getFileSystem();
}
