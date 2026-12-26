/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 */
package net.minecraft.util;

import com.google.common.base.Predicate;
import net.minecraft.entity.Entity;

public final class EntitySelectors$2
implements Predicate {
    public boolean apply(Entity a) {
        if (a.doesEntityNotTriggerPressurePlate() && a.ridingEntity == null && a.riddenByEntity == null) {
            return true;
        }
        return false;
    }

    public EntitySelectors$2() {
        EntitySelectors$2 a;
    }
}

