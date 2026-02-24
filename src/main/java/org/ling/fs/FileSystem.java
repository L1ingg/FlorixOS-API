package org.ling.fs;

import java.util.Map;
import java.util.UUID;

public interface FileSystem {
    Map<UUID, File> getFiles();
    File getFile(String path);
    File addFile(String path, File file);

    Map<UUID, Directory> getDirectories();
    Directory getDirectory(String path);
    Directory addDirectory(String path, Directory directory);

    Disk getDisk();

    String getPath(File file);
    String getPath(Directory directory);

    boolean fileExists(String path);
    boolean directoryExists(String path);
}
