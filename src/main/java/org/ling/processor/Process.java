package org.ling.processor;

import org.luaj.vm2.Globals;

import java.util.UUID;
import java.util.concurrent.Future;

public class Process {
    private final UUID uuid;
    private final String script;
    private final Globals globals;
    private ProcessStatus status;
    private final long startedAt;
    private Future<?> future;

    public Process(UUID uuid, String script, Globals globals) {
        this.uuid = uuid;
        this.script = script;
        this.globals = globals;
        this.startedAt = System.currentTimeMillis();
    }

    public UUID getUuid() { return uuid; }
    public String getScript() { return script; }
    public Globals getGlobals() { return globals; }
    public ProcessStatus getStatus() { return status; }
    public void setStatus(ProcessStatus status) { this.status = status; }
    public Future<?> getFuture() { return future; }
    public void setFuture(Future<?> future) { this.future = future; }
    public long getStartedAt() { return startedAt; }

}