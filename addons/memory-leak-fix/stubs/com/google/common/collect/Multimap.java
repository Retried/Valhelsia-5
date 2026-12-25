package com.google.common.collect;

import java.util.Collection;

public interface Multimap<K, V> {
    Collection<V> values();

    void clear();
}
