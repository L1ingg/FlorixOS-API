package org.ling.processor;

import org.graalvm.polyglot.Context;
import org.graalvm.polyglot.HostAccess;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.Semaphore;

public class FlorixProcessor implements Processor {

    private final Map<UUID, org.ling.processor.Process> processMap = new HashMap<>();
    private final ExecutorService pool = Executors.newCachedThreadPool();


    @Override
    public UUID run(String script) {
        Context context = Context.newBuilder("js")
                .allowHostAccess(HostAccess.NONE)
                .build();

        Process process = new Process(UUID.randomUUID(), script, context);
        process.setProcessStatus(ProcessStatus.CREATED);
        processMap.put(process.getUuid(), process);

        Future<?> f = pool.submit(() -> {
            try {
                context.eval("js", script);
                process.setProcessStatus(ProcessStatus.RUNNING);
            } catch (Exception e) {
                process.setProcessStatus(ProcessStatus.CRASHED);
            } finally {
                context.close();
            }
        });

        process.setFuture(f);
        return process.getUuid();
    }

    @Override
    public void kill(UUID pid) {
        Process p = processMap.remove(pid);
        if (p == null) return;

        Future<?> f = p.getFuture();
        if (f != null) f.cancel(true);
        p.getContext().close();
        p.setProcessStatus(ProcessStatus.TERMINATED);
    }

    @Override
    public Optional<Process> get(UUID pid) {
        return Optional.of(processMap.get(pid));
    }
}
