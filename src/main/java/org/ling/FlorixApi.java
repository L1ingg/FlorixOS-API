package org.ling;

import org.ling.device.DeviceRegistry;
import org.ling.fs.api.DirectoryRepository;
import org.ling.fs.repo.FileSystemRepository;

public interface FlorixApi {
    DeviceRegistry getDeviceRegistry();
    FileSystemRepository getFileSystemRepository();
    DirectoryRepository getDirectoryRepository();

}
