package org.ling.fs;

import org.ling.fs.api.Directory;
import org.ling.fs.api.DirectoryRepository;
import org.ling.fs.api.File;
import org.ling.fs.api.FileSystem;

import java.util.*;
import java.util.stream.Collectors;

public class AbstractFileSystem implements FileSystem {
    private final UUID uuid;
    private final DirectoryRepository directoryRepository;
    private long totalSpace;

    private final Map<UUID, Directory> directoryCache = new HashMap<>();
    private final Map<UUID, File> fileCache = new HashMap<>();

    public AbstractFileSystem(UUID uuid, DirectoryRepository directoryRepository, long totalSpace) {
        this.uuid = uuid;
        this.directoryRepository = directoryRepository;
        this.totalSpace = totalSpace;
        initCache();
    }

    public synchronized void initCache() {
        directoryCache.clear();
        fileCache.clear();

        for (Directory dir : directoryRepository.findByFileSystemUuid(uuid)) {
            directoryCache.put(dir.getUuid(), dir);
            for (File f : dir.getFiles().values()) {
                fileCache.put(f.getUuid(), f);
            }
        }
    }

    @Override
    public UUID getUuid() {
        return uuid;
    }

    @Override
    public Map<UUID, File> getFiles() {
        return Map.copyOf(fileCache);
    }

    @Override
    public File getFile(String path) {
        Directory parent = findRoot();
        if (parent == null) return null;

        String[] segments = Arrays.stream(path.split("/"))
                .filter(s -> !s.isEmpty())
                .toArray(String[]::new);

        for (int i = 0; i < segments.length - 1; i++) {
            parent = parent.getDirectoryByName(segments[i]);
            if (parent == null) return null;
        }

        return parent.getFileByName(segments[segments.length - 1]);
    }

    @Override
    public File addFile(String path, File file) {
        Directory parent = findRoot();
        if (parent == null) return null;

        String[] segments = Arrays.stream(path.split("/"))
                .filter(s -> !s.isEmpty())
                .toArray(String[]::new);

        for (int i = 0; i < segments.length - 1; i++) {
            String segment = segments[i];
            Directory next = parent.getDirectoryByName(segment);
            if (next == null) {
                Directory newDir = new AbstractDirectory(UUID.randomUUID(), segment, parent, this);
                parent.addDirectory(newDir);
                directoryCache.put(newDir.getUuid(), newDir);
                parent = newDir;
            } else {
                parent = next;
            }
        }

        file.setParent(parent);
        parent.addFile(file);
        fileCache.put(file.getUuid(), file);
        return file;
    }

    @Override
    public Map<UUID, Directory> getDirectories() {
        return Map.copyOf(directoryCache);
    }

    @Override
    public Directory getDirectory(String path) {
        Directory parent = findRoot();
        if (parent == null) return null;

        String[] segments = Arrays.stream(path.split("/"))
                .filter(s -> !s.isEmpty())
                .toArray(String[]::new);

        for (String segment : segments) {
            parent = parent.getDirectoryByName(segment);
            if (parent == null) return null;
        }

        return parent;
    }

    @Override
    public Directory addDirectory(String path, Directory directory) {
        Directory parent = findRoot();
        if (parent == null) return null;

        String[] segments = Arrays.stream(path.split("/"))
                .filter(s -> !s.isEmpty())
                .toArray(String[]::new);

        for (int i = 0; i < segments.length - 1; i++) {
            String segment = segments[i];
            Directory next = parent.getDirectoryByName(segment);
            if (next == null) {
                Directory newDir = new AbstractDirectory(UUID.randomUUID(), segment, parent, this);
                parent.addDirectory(newDir);
                directoryCache.put(newDir.getUuid(), newDir);
                parent = newDir;
            } else {
                parent = next;
            }
        }

        directory.setParent(parent);
        parent.addDirectory(directory);
        directoryCache.put(directory.getUuid(), directory);
        return directory;
    }

    @Override
    public long getTotalSpace() {
        return totalSpace;
    }

    @Override
    public long getFreeSpace() {
        long used = fileCache.values().stream()
                .mapToLong(File::getSize)
                .sum();
        return Math.max(0, totalSpace - used);
    }

    @Override
    public long setTotalSpace(long space) {
        return totalSpace = space;
    }

    @Override
    public String getPath(File file) {
        Directory parent = file.getParent();
        if (parent == null) return "/" + file.getName();

        String path = "/" + file.getName();
        while (parent != null) {
            path = "/" + parent.getName() + path;
            parent = parent.getParent();
        }
        return path;
    }

    @Override
    public String getPath(Directory directory) {
        Directory parent = directory.getParent();
        String path = "/" + directory.getName();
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

    private Directory findRoot() {
        List<Directory> roots = directoryCache.values().stream()
                .filter(d -> d.getParent() == null)
                .collect(Collectors.toList());

        if (roots.isEmpty()) return null;
        if (roots.size() > 1)
            throw new IllegalStateException("Multiple root directories detected");
        return roots.get(0);
    }
}