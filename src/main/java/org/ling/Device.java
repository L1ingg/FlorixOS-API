package org.ling;

import org.ling.fs.FileSystem;
import org.ling.processor.Processor;
import org.ling.screen.Screen;

import java.util.UUID;

public interface Device {
    String getName();
    void rename(String string);
    UUID getUuid();
    FileSystem getFileSystem();
    Processor getProcessor();
    Screen getScreen();
}
