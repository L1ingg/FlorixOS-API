package org.ling;

import java.util.Map;

public interface Repository<I, U> {
    Map<I, U> getAll();
    U get(I key);
    U set(I key, U value);
    boolean hasKey(I key);
    boolean hasValue(U value);
}
