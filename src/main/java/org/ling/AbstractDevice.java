package org.ling;

import org.ling.fs.FileSystem;
import org.ling.processor.Processor;
import org.ling.screen.Screen;

import java.util.UUID;

public class AbstractDevice implements Device {
    private final UUID uuid;
    private String name;
    private FileSystem fileSystem;
    private Processor processor;
    private Screen screen;

    public AbstractDevice(UUID uuid, String name, FileSystem fileSystem, Processor processor, Screen screen) {
        this.uuid = uuid;
        this.name = name;
        this.fileSystem = fileSystem;
        this.processor = processor;
        this.screen = screen;
    }

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public void rename(String name) {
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

    @Override
    public Screen getScreen() {
        return this.screen;
    }

    public static class DeviceBuilder {

        private UUID uuid;
        private String name;
        private FileSystem fileSystem;
        private Processor processor;
        private Screen screen;

        public DeviceBuilder uuid(UUID uuid) {
            this.uuid = uuid;
            return this;
        }

        public DeviceBuilder name(String name) {
            this.name = name;
            return this;
        }

        public DeviceBuilder fileSystem(FileSystem fs) {
            this.fileSystem = fs;
            return this;
        }

        public DeviceBuilder processor(Processor processor) {
            this.processor = processor;
            return this;
        }

        public DeviceBuilder screen(Screen screen) {
            this.screen = screen;
            return this;
        }

        public Device build() {

            if (uuid == null)
                throw new IllegalStateException("UUID required");

            if (name == null)
                throw new IllegalStateException("Name required");

            if (fileSystem == null)
                throw new IllegalStateException("FileSystem required");

            if (processor == null)
                throw new IllegalStateException("Processor required");

            if (screen == null)
                throw new IllegalStateException("Screen required");

            return new AbstractDevice(
                    uuid,
                    name,
                    fileSystem,
                    processor,
                    screen
            );
        }
    }

}
