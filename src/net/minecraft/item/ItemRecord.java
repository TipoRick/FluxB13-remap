/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 */
package net.minecraft.item;

import com.google.common.collect.Maps;
import java.util.List;
import java.util.Map;
import net.minecraft.block.BlockJukebox;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.EnumRarity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.stats.StatList;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.StatCollector;
import net.minecraft.world.World;

public class ItemRecord
extends Item {
    public final String recordName;
    private static final Map RECORDS = Maps.newHashMap();

    public static ItemRecord getRecord(String a) {
        return (ItemRecord)RECORDS.get(a);
    }

    /*
     * WARNING - void declaration
     */
    public ItemRecord(String string) {
        void a;
        ItemRecord a2;
        a2.recordName = a;
        a2.maxStackSize = 1;
        a2.setCreativeTab(CreativeTabs.tabMaterials);
        RECORDS.put(new StringBuilder().insert(0, "records.").append((String)a).toString(), a2);
    }

    @Override
    public void addInformation(ItemStack a, EntityPlayer a2, List a3, boolean a4) {
        ItemRecord a5;
        a3.add(a5.getRecordNameLocal());
    }

    @Override
    public boolean onItemUse(ItemStack a, EntityPlayer a2, World a3, BlockPos a4, EnumFacing a5, float a6, float a7, float a8) {
        IBlockState a9 = a3.getBlockState(a4);
        if (a9.getBlock() == Blocks.snow && !((Boolean)a9.getValue(BlockJukebox.HAS_RECORD)).booleanValue()) {
            ItemRecord a10;
            if (a3.scheduledUpdatesAreImmediate) {
                return true;
            }
            ((BlockJukebox)Blocks.snow).insertRecord(a3, a4, a9, a);
            a3.playAuxSFXAtEntity(null, 1005, a4, Item.getIdFromItem(a10));
            --a.itemDamage;
            a2.triggerAchievement(StatList.leaveGameStat);
            return true;
        }
        return false;
    }

    @Override
    public EnumRarity getRarity(ItemStack a) {
        return EnumRarity.UNCOMMON;
    }

    public String getRecordNameLocal() {
        ItemRecord a;
        return StatCollector.translateToLocal(new StringBuilder().insert(0, "item.record.").append(a.recordName).append(".desc").toString());
    }
}

