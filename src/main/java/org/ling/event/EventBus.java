package org.ling.event;

import java.util.ArrayList;
import java.util.List;

public class EventBus {
    private final List<Listener> listeners = new ArrayList<>();

    public void register(Listener listener) {
        listeners.add(listener);
    }

    public void post(Event event) {
        for (Listener listener : listeners) {
            event.dispatch(listener);
        }
    }
}
