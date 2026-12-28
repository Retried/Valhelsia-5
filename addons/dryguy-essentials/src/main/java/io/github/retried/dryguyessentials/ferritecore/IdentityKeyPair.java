package io.github.retried.dryguyessentials.ferritecore;

import java.util.Objects;
import org.apache.commons.lang3.tuple.Pair;

/** A pair that is equal to another one only if both have the very same left object. */
public final class IdentityKeyPair<L, R> extends Pair<L, R> {
    private final L left;
    private final R right;

    public IdentityKeyPair(L left, R right) {
        this.left = left;
        this.right = right;
    }

    @Override
    public L getLeft() {
        return left;
    }

    @Override
    public R getRight() {
        return right;
    }

    @Override
    public R setValue(R value) {
        throw new UnsupportedOperationException();
    }

    @Override
    public boolean equals(Object other) {
        return other instanceof IdentityKeyPair<?, ?> pair && left == pair.left && Objects.equals(right, pair.right);
    }

    @Override
    public int hashCode() {
        return 31 * System.identityHashCode(left) + Objects.hashCode(right);
    }
}
