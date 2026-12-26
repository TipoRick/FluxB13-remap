/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 */
package net.minecraft.entity.monster;

import com.google.common.base.Predicate;
import net.minecraft.entity.monster.EntityGuardian;
import net.minecraft.entity.player.EntityPlayerMP;

public class EntityGuardian$1
implements Predicate {
    public final EntityGuardian field_179914_a;

    public EntityGuardian$1(EntityGuardian a) {
        EntityGuardian$1 a2;
        a2.field_179914_a = a;
    }

    public boolean apply(EntityPlayerMP a) {
        EntityGuardian$1 a2;
        if (a2.field_179914_a.getDistanceSqToEntity(a) < 2500.0 && a.theItemInWorldManager.isCreative()) {
            return true;
        }
        return false;
    }
}

