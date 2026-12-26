/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.item;

import org.yaml.snakeyaml.nodes.NodeId;

public class ItemHoe$1 {
    public static final int[] field_179590_a = new int[NodeId.values().length];

    static {
        try {
            ItemHoe$1.field_179590_a[NodeId.scalar.ordinal()] = 1;
        }
        catch (NoSuchFieldError a) {
            // empty catch block
        }
        try {
            ItemHoe$1.field_179590_a[NodeId.mapping.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
    }
}

