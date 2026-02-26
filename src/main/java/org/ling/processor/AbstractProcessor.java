package org.ling.processor;

import org.luaj.vm2.Globals;
import org.luaj.vm2.LuaError;
import org.luaj.vm2.lib.jse.JsePlatform;

import java.util.*;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class AbstractProcessor implements Processor {
    private final UUID uuid;

    private final Map<UUID, Process> processMap = new HashMap<>();
    private final ExecutorService pool = Executors.newCachedThreadPool();

    public AbstractProcessor(UUID uuid) {
        this.uuid = uuid;
    }

    @Override
    public UUID getUuid() {
        return this.uuid;
    }

    @Override
    public UUID run(String script) {
        Globals globals = JsePlatform.standardGlobals();

        Process process = new Process(UUID.randomUUID(), script, globals);
        process.setStatus(ProcessStatus.CREATED);
        processMap.put(process.getUuid(), process);

        Future<?> f = pool.submit(() -> {
            try {
                process.setStatus(ProcessStatus.RUNNING);
                globals.load(script).call();
                process.setStatus(ProcessStatus.TERMINATED);
            } catch (LuaError e) {
                process.setStatus(ProcessStatus.CRASHED);
            }
        });

        process.setFuture(f);
        return process.getUuid();
    }

    @Override
    public void kill(UUID pid) {
        Process p = processMap.get(pid);
        if (p == null) return;

        Future<?> f = p.getFuture();
        if (f != null) f.cancel(true);

        p.setStatus(ProcessStatus.TERMINATED);
        processMap.remove(pid);
    }

    @Override
    public Optional<Process> get(UUID pid) {
        return Optional.ofNullable(processMap.get(pid));
    }
}