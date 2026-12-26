/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 */
package net.minecraft.world;

import com.google.common.base.Predicate;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.WorldServer;

public class WorldServer$1
implements Predicate {
    public final WorldServer field_180243_a;

    public WorldServer$1(WorldServer a) {
        WorldServer$1 a2;
        a2.field_180243_a = a;
    }

    public boolean apply(EntityLivingBase a) {
        WorldServer$1 a2;
        if (a != null && a.isPlayerSleeping() && a2.field_180243_a.canBlockFreezeWater(a.getPosition())) {
            return true;
        }
        return false;
    }
}

