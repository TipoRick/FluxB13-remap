/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 */
package net.minecraft.entity.monster;

import com.google.common.base.Predicate;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.monster.EntityGuardian;
import net.minecraft.entity.passive.EntitySquid;
import net.minecraft.entity.player.EntityPlayer;

public class EntityGuardian$GuardianTargetSelector
implements Predicate {
    private EntityGuardian parentEntity;

    public boolean apply(EntityLivingBase a) {
        EntityGuardian$GuardianTargetSelector a2;
        if ((a instanceof EntityPlayer || a instanceof EntitySquid) && a.getDistanceSqToEntity(a2.parentEntity) > 9.0) {
            return true;
        }
        return false;
    }

    public EntityGuardian$GuardianTargetSelector(EntityGuardian entityGuardian) {
        EntityGuardian$GuardianTargetSelector a;
        a.parentEntity = entityGuardian;
    }
}

