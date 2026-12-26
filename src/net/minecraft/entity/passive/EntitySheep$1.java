/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.passive;

import net.minecraft.entity.passive.EntitySheep;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.Container;

public class EntitySheep$1
extends Container {
    public final EntitySheep field_90034_a;

    public EntitySheep$1(EntitySheep a) {
        EntitySheep$1 a2;
        a2.field_90034_a = a;
    }

    @Override
    public boolean canInteractWith(EntityPlayer a) {
        return false;
    }
}

