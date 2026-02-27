package org.ling.event;

public interface Event {
    void dispatch(Listener listener);
}
