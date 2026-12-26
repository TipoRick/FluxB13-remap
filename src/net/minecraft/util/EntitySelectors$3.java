/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 */
package net.minecraft.util;

import com.google.common.base.Predicate;
import net.minecraft.entity.Entity;
import net.minecraft.inventory.IInventory;

public final class EntitySelectors$3
implements Predicate {
    public EntitySelectors$3() {
        EntitySelectors$3 a;
    }

    public boolean apply(Entity a) {
        if (a instanceof IInventory && a.doesEntityNotTriggerPressurePlate()) {
            return true;
        }
        return false;
    }
}

