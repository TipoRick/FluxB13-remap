/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 */
package net.minecraft.util;

import com.google.common.base.Predicate;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;

public final class EntitySelectors$4
implements Predicate {
    public EntitySelectors$4() {
        EntitySelectors$4 a;
    }

    public boolean apply(Entity a) {
        if (!(a instanceof EntityPlayer) || !((EntityPlayer)a).isUser()) {
            return true;
        }
        return false;
    }
}

