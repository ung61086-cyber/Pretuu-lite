
package com.pretuu.client;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

public final class ModuleState {

    private static final ConcurrentMap<String, Boolean> STATES =
            new ConcurrentHashMap<>();

    private ModuleState() {}

    public static boolean isEnabled(String name) {
        return STATES.getOrDefault(name, false);
    }

    public static void toggle(String name) {
        STATES.compute(name, (key, value) ->
                value == null || !value);
    }

    public static void setEnabled(String name, boolean enabled) {
        STATES.put(name, enabled);
    }
}
