/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.server;

import java.util.Collection;
import net.minecraft.network.play.server.S20PacketEntityProperties;

public class S20PacketEntityProperties$Snapshot {
    private final Collection field_151411_d;
    public final S20PacketEntityProperties field_151414_a;
    private final String field_151412_b;
    private final double field_151413_c;

    public double func_151410_b() {
        S20PacketEntityProperties$Snapshot a;
        return a.field_151413_c;
    }

    public Collection func_151408_c() {
        S20PacketEntityProperties$Snapshot a;
        return a.field_151411_d;
    }

    public String func_151409_a() {
        S20PacketEntityProperties$Snapshot a;
        return a.field_151412_b;
    }

    /*
     * WARNING - void declaration
     */
    public S20PacketEntityProperties$Snapshot(S20PacketEntityProperties s20PacketEntityProperties, String string, double d, Collection collection) {
        void a;
        void a2;
        void a3;
        S20PacketEntityProperties$Snapshot a4;
        S20PacketEntityProperties$Snapshot s20PacketEntityProperties$Snapshot = a4;
        a4.field_151414_a = a3;
        a4.field_151412_b = a2;
        s20PacketEntityProperties$Snapshot.field_151413_c = a;
        s20PacketEntityProperties$Snapshot.field_151411_d = collection;
    }
}

