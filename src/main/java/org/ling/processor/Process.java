package org.ling.processor;

import org.graalvm.polyglot.Context;

import java.util.UUID;
import java.util.concurrent.Future;

public class Process {
    private final UUID uuid;
    private final String script;
    private final Context context;
    private ProcessStatus processStatus;
    private final long startedAt;
    private Future<?> future;

    public Process(UUID uuid, String script, Context context) {
        this.uuid = uuid;
        this.script = script;
        this.context = context;
        this.startedAt = System.currentTimeMillis();
    }

    public UUID getUuid() {
        return uuid;
    }

    public ProcessStatus getProcessStatus() {
        return processStatus;
    }

    public Future<?> getFuture() {
        return future;
    }

    public void setFuture(Future<?> future) {
        this.future = future;
    }

    public void setProcessStatus(ProcessStatus processStatus) {
        this.processStatus = processStatus;
    }

    public String getScript() {
        return script;
    }

    public Context getContext() {
        return context;
    }

    public long getStartedAt() {
        return startedAt;
    }
}
