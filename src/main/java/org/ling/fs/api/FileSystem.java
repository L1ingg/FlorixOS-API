package org.ling.fs.api;

import org.ling.device.Module;

import java.util.Map;
import java.util.UUID;

public interface FileSystem extends Module {
    Map<UUID, File> getFiles();
    File getFile(String path);
    File addFile(String path, File file);

    Map<UUID, Directory> getDirectories();
    Directory getDirectory(String path);
    Directory addDirectory(String path, Directory directory);

    long getTotalSpace();
    long getFreeSpace();
    long setTotalSpace(long space);

    String getPath(File file);
    String getPath(Directory directory);

    boolean fileExists(String path);
    boolean directoryExists(String path);
}
