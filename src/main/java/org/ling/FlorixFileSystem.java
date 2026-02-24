package org.ling;

import java.util.*;
import java.util.stream.Collectors;

public class FlorixFileSystem implements FileSystem {

    private final Disk disk;
    private final DirectoryRepository directoryRepository;

    private Map<UUID, Directory> directoryCache = new HashMap<>();
    private Map<UUID, File> fileCache = new HashMap<>();

    public FlorixFileSystem(Disk disk, DirectoryRepository directoryRepository) {
        this.disk = disk;
        this.directoryRepository = directoryRepository;
        initCache();
    }

    public void initCache() {
        this.fileCache = getFiles();
        this.directoryCache = getDirectories();
    }

    @Override
    public Map<UUID, File> getFiles() {
        Map<UUID, File> files = new HashMap<>();
        for (Directory directory : this.directoryRepository.findByDiskUuid(this.disk.getUUID())) {
            for (File file : directory.getFiles().values()) {
                files.put(file.getUUID(), file);
            }
        }
        return files;
    }

    @Override
    public File getFile(String path) {
        String[] segments = Arrays.stream(path.split("/"))
                .filter(s -> !s.isEmpty())
                .toArray(String[]::new);

        Directory parent = directoryCache.values().stream()
                .filter(d -> d.getParent() == null)
                .findFirst()
                .orElse(null);
        if (parent == null) return null;

        for (int i = 0; i < segments.length - 1; i++) {
            parent = parent.getDirectoryByName(segments[i]);
            if (parent == null) return null;
        }

        String fileName = segments[segments.length - 1];
        return parent.getFileByName(fileName);
    }

    @Override
    public File addFile(String path, File file) {
        String[] segments = Arrays.stream(path.split("/"))
                .filter(s -> !s.isEmpty())
                .toArray(String[]::new);

        Directory parent = directoryCache.values().stream()
                .filter(d -> d.getParent() == null)
                .findFirst()
                .orElse(null);
        if (parent == null) return null;

        for (int i = 0; i < segments.length - 1; i++) {
            String segment = segments[i];
            Directory next = parent.getDirectoryByName(segment);
            if (next == null) {
                Directory newDir = new FlorixDirectory(UUID.randomUUID(), segment, parent);
                parent.addDirectory(newDir);
                directoryCache.put(newDir.getUUID(), newDir);
                parent = newDir;
            } else {
                parent = next;
            }
        }

        String fileName = segments[segments.length - 1];
        file.setParent(parent);
        parent.addFile(file);
        fileCache.put(file.getUUID(), file);
        return file;
    }

    @Override
    public Map<UUID, Directory> getDirectories() {
        Map<UUID, Directory> directories = new HashMap<>();
        for (Directory directory : this.directoryRepository.findByDiskUuid(this.disk.getUUID())) {
            directories.put(directory.getUUID(), directory);
        }
        return directories;
    }

    @Override
    public Directory getDirectory(String path) {
        String[] segments = Arrays.stream(path.split("/"))
                .filter(s -> !s.isEmpty())
                .toArray(String[]::new);

        Directory parent = directoryCache.values().stream()
                .filter(d -> d.getParent() == null)
                .findFirst()
                .orElse(null);
        if (parent == null) return null;

        for (int i = 0; i < segments.length; i++) {
            parent = parent.getDirectoryByName(segments[i]);
            if (parent == null) return null;
        }

        return parent;
    }

    @Override
    public Directory addDirectory(String path, Directory directory) {
        String[] segments = Arrays.stream(path.split("/"))
                .filter(s -> !s.isEmpty())
                .toArray(String[]::new);

        Directory parent = directoryCache.values().stream()
                .filter(d -> d.getParent() == null)
                .findFirst()
                .orElse(null);
        if (parent == null) return null;

        for (int i = 0; i < segments.length - 1; i++) {
            String segment = segments[i];
            Directory next = parent.getDirectoryByName(segment);
            if (next == null) {
                Directory newDir = new FlorixDirectory(UUID.randomUUID(), segment, parent);
                parent.addDirectory(newDir);
                directoryCache.put(newDir.getUUID(), newDir);
                parent = newDir;
            } else {
                parent = next;
            }
        }

        String dirName = segments[segments.length - 1];
        directory.setParent(parent);
        parent.addDirectory(directory);
        directoryCache.put(directory.getUUID(), directory);
        return directory;
    }

    @Override
    public Disk getDisk() {
        return this.disk;
    }

    @Override
    public String getPath(File file) {
        String path = "/" + file.getName();
        Directory parent = file.getParent();
        while (parent != null) {
            path = "/" + parent.getName() + path;
            parent = parent.getParent();
        }
        return path;
    }

    @Override
    public String getPath(Directory directory) {
        String path = "/" + directory.getName();
        Directory parent = directory.getParent();
        while (parent != null) {
            path = "/" + parent.getName() + path;
            parent = parent.getParent();
        }
        return path + "/";
    }

    @Override
    public boolean fileExists(String path) {
        return getFile(path) != null;
    }

    @Override
    public boolean directoryExists(String path) {
        return getDirectory(path) != null;
    }
}