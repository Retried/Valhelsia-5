package io.github.retried.dryguyessentials.ferritecore;

import it.unimi.dsi.fastutil.booleans.BooleanArrays;
import it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet;

/** Finds an equal array that is already in use. */
public final class SharedArrays {
    private static final ObjectOpenCustomHashSet<boolean[]> KNOWN = new ObjectOpenCustomHashSet<>(BooleanArrays.HASH_STRATEGY);

    private SharedArrays() {
    }

    /** ModernFix can build block state caches on several threads. */
    public static boolean[] share(boolean[] array) {
        synchronized (KNOWN) {
            return KNOWN.addOrGet(array);
        }
    }
}
