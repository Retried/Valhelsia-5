package io.github.retried.dryguyessentials.twilightforest;

/** Added to the Naga: the charge that breaks through a shield instead of stunning the Naga. */
public interface StunlessNaga {
    boolean twilightforestfix$isStunless();

    void twilightforestfix$setStunless(boolean stunless);

    /** Client only: how far the head has turned red, from 0 to 0.65. */
    float twilightforestfix$redOverlay();
}
