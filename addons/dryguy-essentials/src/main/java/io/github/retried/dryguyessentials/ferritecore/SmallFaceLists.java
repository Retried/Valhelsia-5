package io.github.retried.dryguyessentials.ferritecore;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.core.Direction;

/** Makes the face lists of a model take as little memory as possible. */
public final class SmallFaceLists {
    private static final Direction[] SIDES = Direction.values();
    private static final Map<Direction, List<BakedQuad>> NO_FACES = new EnumMap<>(Direction.class);

    static {
        for (Direction side : SIDES) {
            NO_FACES.put(side, List.of());
        }
    }

    private SmallFaceLists() {
    }

    public static Map<Direction, List<BakedQuad>> shrink(Map<Direction, List<BakedQuad>> faces) {
        // Forge's EmptyModel has no sides at all.
        if (faces.isEmpty()) {
            return faces;
        }
        boolean noFaces = true;
        for (Direction side : SIDES) {
            List<BakedQuad> quads = List.copyOf(faces.get(side));
            faces.put(side, quads);
            noFaces &= quads.isEmpty();
        }
        return noFaces ? NO_FACES : faces;
    }
}
