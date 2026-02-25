package org.ling;

import org.ling.fs.FileSystem;
import org.ling.processor.Processor;

import java.util.UUID;

public class Phone implements Device {
    private String name;
    private final UUID uuid;
    private FileSystem fileSystem;
    private Processor processor;

    public Phone(UUID uuid, FileSystem fileSystem, Processor processor) {
        this.uuid = uuid;
        this.fileSystem = fileSystem;
        this.processor = processor;
    }

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public void rename(String string) {
        this.name = name;
    }


    @Override
    public UUID getUuid() {
        return this.uuid;
    }

    @Override
    public FileSystem getFileSystem() {
        return this.fileSystem;
    }

    @Override
    public Processor getProcessor() {
        return this.processor;
    }

    public void setFileSystem(FileSystem fileSystem) {
        this.fileSystem = fileSystem;
    }

    public void setProcessor(Processor processor) {
        this.processor = processor;
    }
}
