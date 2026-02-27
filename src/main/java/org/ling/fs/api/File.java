package org.ling.fs.api;

import java.util.Map;
import java.util.UUID;

public interface File {
    UUID getUuid();

    String getName();
    void rename(String name);

    byte[] read();
    void write(byte[] data);

    boolean isEmpty();

    Directory getParent();
    void setParent(Directory parent);

    long getSize();

    long getCreatedAt();
    long getModifiedAt();

    Map<String, String> getMetadata();
    String addMetadata(String key, String value);
    String removeMetadata(String key);

}
