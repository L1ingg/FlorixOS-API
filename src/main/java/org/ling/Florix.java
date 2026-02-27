package org.ling;

import org.ling.fs.repo.InMemoryDirectory;
import org.ling.fs.repo.InMemoryFileSystem;

public class Florix implements FlorixApi {
    private final DeviceRegistry deviceRegistry = new DeviceRegistry();
    private final Repository fileSystemRepository = new InMemoryFileSystem();
    private final Repository directoryRepository = new InMemoryDirectory();

    @Override
    public DeviceRegistry getDeviceRegistry() {
        return this.deviceRegistry;
    }

    @Override
    public Repository getFileSystemRepository() {
        return this.fileSystemRepository;
    }

    @Override
    public Repository getDirectoryRepository() {
        return this.directoryRepository;
    }
}
