/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world;

import net.minecraft.util.BlockPos;
import net.minecraft.world.Teleporter;

public class Teleporter$PortalPosition
extends BlockPos {
    public long lastUpdateTime;
    public final Teleporter field_85088_e;

    /*
     * WARNING - void declaration
     */
    public Teleporter$PortalPosition(Teleporter teleporter, BlockPos blockPos, long l) {
        void a;
        Teleporter$PortalPosition a2;
        void a3;
        a2.field_85088_e = a3;
        super(a.getY(), a.getX(), a.getZ());
        a2.lastUpdateTime = l;
    }
}

