package org.ling;

import org.ling.device.DeviceRegistry;
import org.ling.event.EventBus;
import org.ling.fs.api.DirectoryRepository;
import org.ling.fs.repo.FileSystemRepository;
import org.ling.fs.repo.InMemoryDirectory;
import org.ling.fs.repo.InMemoryFileSystem;

public class Florix implements FlorixApi {
    private final DeviceRegistry deviceRegistry = new DeviceRegistry();
    private final FileSystemRepository fileSystemRepository = new InMemoryFileSystem();
    private final DirectoryRepository directoryRepository = new InMemoryDirectory();
    private final EventBus eventBus = new EventBus();

    @Override
    public DeviceRegistry getDeviceRegistry() {
        return this.deviceRegistry;
    }

    @Override
    public FileSystemRepository getFileSystemRepository() {
        return this.fileSystemRepository;
    }

    @Override
    public DirectoryRepository getDirectoryRepository() {
        return this.directoryRepository;
    }

    @Override
    public EventBus getEventBus() {
        return this.eventBus;
    }
}
