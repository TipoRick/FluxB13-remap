/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.item;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.network.Packet;
import net.minecraft.world.World;

public class ItemMapBase
extends Item {
    public ItemMapBase() {
        ItemMapBase a;
    }

    @Override
    public boolean isMap() {
        return true;
    }

    public Packet createMapDataPacket(ItemStack a, World a2, EntityPlayer a3) {
        return null;
    }
}

