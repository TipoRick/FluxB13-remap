/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.item;

import net.minecraft.entity.item.EntityMinecart;
import net.minecraft.entity.item.EntityMinecart$EnumMinecartType;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;

public class EntityMinecartEmpty
extends EntityMinecart {
    @Override
    public void onActivatorRailPass(int a, int a2, int a3, boolean a4) {
        if (a4) {
            EntityMinecartEmpty a5;
            if (a5.ridingEntity != null) {
                a5.ridingEntity.copyLocationAndAnglesFrom(null);
            }
            if (a5.getDisplayTileOffset() == 0) {
                EntityMinecartEmpty entityMinecartEmpty = a5;
                EntityMinecartEmpty entityMinecartEmpty2 = a5;
                entityMinecartEmpty2.setRollingDirection(-entityMinecartEmpty2.getDefaultDisplayTileOffset());
                entityMinecartEmpty.setRollingAmplitude(10);
                entityMinecartEmpty.setDamage(50.0f);
                entityMinecartEmpty.setOnFireFromLava();
            }
        }
    }

    @Override
    public EntityMinecart$EnumMinecartType getMinecartType() {
        return EntityMinecart$EnumMinecartType.COMMAND_BLOCK;
    }

    @Override
    public boolean interactFirst(EntityPlayer a) {
        EntityMinecartEmpty a2;
        if (a2.ridingEntity != null && a2.ridingEntity instanceof EntityPlayer && a2.ridingEntity != a) {
            return true;
        }
        if (a2.ridingEntity != null && a2.ridingEntity != a) {
            return false;
        }
        if (!a2.worldObj.scheduledUpdatesAreImmediate) {
            a.collideWithEntity(a2);
        }
        return true;
    }

    public EntityMinecartEmpty(World a) {
        super(a);
        EntityMinecartEmpty a2;
    }

    public EntityMinecartEmpty(World a, double a2, double a3, double a4) {
        super(a, a2, a3, a4);
        EntityMinecartEmpty a5;
    }
}

