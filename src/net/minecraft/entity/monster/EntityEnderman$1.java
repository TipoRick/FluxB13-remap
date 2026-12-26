/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 */
package net.minecraft.entity.monster;

import com.google.common.base.Predicate;
import net.minecraft.entity.monster.EntityEnderman;
import net.minecraft.entity.monster.EntityEndermite;

public class EntityEnderman$1
implements Predicate {
    public final EntityEnderman field_179949_a;

    public boolean apply(EntityEndermite a) {
        return a.isValidLightLevel();
    }

    public EntityEnderman$1(EntityEnderman a) {
        EntityEnderman$1 a2;
        a2.field_179949_a = a;
    }
}

