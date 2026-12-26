/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 */
package net.minecraft.util;

import com.google.common.base.Predicate;
import net.minecraft.entity.Entity;

public final class EntitySelectors$1
implements Predicate {
    public EntitySelectors$1() {
        EntitySelectors$1 a;
    }

    public boolean apply(Entity a) {
        return a.doesEntityNotTriggerPressurePlate();
    }
}

