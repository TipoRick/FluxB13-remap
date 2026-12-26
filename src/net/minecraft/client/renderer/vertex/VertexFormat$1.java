/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.vertex;

import org.yaml.snakeyaml.nodes.NodeId;

public class VertexFormat$1 {
    public static final int[] field_177382_a = new int[NodeId.values().length];

    static {
        try {
            VertexFormat$1.field_177382_a[NodeId.mapping.ordinal()] = 1;
        }
        catch (NoSuchFieldError a) {
            // empty catch block
        }
        try {
            VertexFormat$1.field_177382_a[NodeId.scalar.ordinal()] = 2;
        }
        catch (NoSuchFieldError a) {
            // empty catch block
        }
        try {
            VertexFormat$1.field_177382_a[NodeId.anchor.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
    }
}

