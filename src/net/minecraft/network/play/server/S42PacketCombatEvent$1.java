/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.server;

import org.yaml.snakeyaml.nodes.NodeId;

public class S42PacketCombatEvent$1 {
    public static final int[] field_179944_a = new int[NodeId.values().length];

    static {
        try {
            S42PacketCombatEvent$1.field_179944_a[NodeId.mapping.ordinal()] = 1;
        }
        catch (NoSuchFieldError a) {
            // empty catch block
        }
        try {
            S42PacketCombatEvent$1.field_179944_a[NodeId.scalar.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
    }
}

