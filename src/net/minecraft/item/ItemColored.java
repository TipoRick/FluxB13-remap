/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.item;

import net.minecraft.block.Block;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;

public class ItemColored
extends ItemBlock {
    private String[] subtypeNames;
    private final Block coloredBlock;

    @Override
    public int getMetadata(int a) {
        return a;
    }

    @Override
    public int getColorFromItemStack(ItemStack a, int a2) {
        ItemColored a3;
        ItemColored itemColored = a3;
        return itemColored.coloredBlock.damageDropped(itemColored.coloredBlock.getStateById(a.getMetadata()));
    }

    @Override
    public String getUnlocalizedName(ItemStack a) {
        ItemColored a2;
        if (a2.subtypeNames == null) {
            return super.getUnlocalizedName(a);
        }
        int a3 = a.getMetadata();
        if (a3 >= 0 && a3 < a2.subtypeNames.length) {
            return new StringBuilder().insert(0, super.getUnlocalizedName(a)).append(".").append(a2.subtypeNames[a3]).toString();
        }
        return super.getUnlocalizedName(a);
    }

    public ItemColored setSubtypeNames(String[] a) {
        ItemColored a2;
        a2.subtypeNames = a;
        return a2;
    }

    /*
     * WARNING - void declaration
     */
    public ItemColored(Block block, boolean bl) {
        super((Block)a);
        void a;
        ItemColored a2;
        a2.coloredBlock = a;
        if (bl) {
            a2.setMaxDamage(0);
            a2.setHasSubtypes(true);
        }
    }
}

