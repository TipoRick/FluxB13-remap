/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen.structure;

import org.yaml.snakeyaml.nodes.NodeId;

public class ComponentScatteredFeaturePieces$1 {
    public static final int[] field_175956_a = new int[NodeId.values().length];

    static {
        try {
            ComponentScatteredFeaturePieces$1.field_175956_a[NodeId.anchor.ordinal()] = 1;
        }
        catch (NoSuchFieldError a) {
            // empty catch block
        }
        try {
            ComponentScatteredFeaturePieces$1.field_175956_a[NodeId.mapping.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
    }
}

