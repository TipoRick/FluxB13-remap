/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Multimap
 */
package net.minecraft.item;

import com.google.common.collect.Multimap;
import java.util.Set;
import net.minecraft.block.Block;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.item.Item;
import net.minecraft.item.Item$ToolMaterial;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class ItemTool
extends Item {
    public float efficiencyOnProperMaterial;
    private float damageVsEntity;
    private Set effectiveBlocks;
    public Item$ToolMaterial toolMaterial;

    @Override
    public int getItemEnchantability() {
        ItemTool a;
        return a.toolMaterial.getHarvestLevel();
    }

    @Override
    public boolean getIsRepairable(ItemStack a, ItemStack a2) {
        ItemTool a3;
        if (a3.toolMaterial.getRepairItem() == a2.getItem()) {
            return true;
        }
        return super.getIsRepairable(a, a2);
    }

    @Override
    public boolean isFull3D() {
        return true;
    }

    public float getEfficiencyOnProperMaterial() {
        ItemTool a;
        return a.efficiencyOnProperMaterial;
    }

    @Override
    public float getStrVsBlock(ItemStack a, Block a2) {
        ItemTool a3;
        if (a3.effectiveBlocks.contains(a2)) {
            return a3.efficiencyOnProperMaterial;
        }
        return 1.0f;
    }

    public Item$ToolMaterial getToolMaterial() {
        ItemTool a;
        return a.toolMaterial;
    }

    @Override
    public boolean hitEntity(ItemStack a, EntityLivingBase a2, EntityLivingBase a3) {
        a.damageItem(2, a3);
        return true;
    }

    public String getToolMaterialName() {
        ItemTool a;
        return a.toolMaterial.toString();
    }

    @Override
    public boolean onBlockDestroyed(ItemStack a, World a2, Block a3, BlockPos a4, EntityLivingBase a5) {
        if ((double)a3.getBlockHardness(a2, a4) != 0.0) {
            a.damageItem(1, a5);
        }
        return true;
    }

    /*
     * WARNING - void declaration
     */
    public ItemTool(float f, Item$ToolMaterial item$ToolMaterial, Set set) {
        void a;
        void a2;
        void a3;
        ItemTool a4;
        ItemTool itemTool = a4;
        a4.efficiencyOnProperMaterial = 4.0f;
        itemTool.toolMaterial = a3;
        itemTool.effectiveBlocks = a2;
        a4.maxStackSize = 1;
        a4.setMaxDamage(item$ToolMaterial.getEnchantability());
        a4.efficiencyOnProperMaterial = a3.getDamageVsEntity();
        a4.damageVsEntity = a + a3.getEfficiencyOnProperMaterial();
        a4.setCreativeTab(CreativeTabs.tabAllSearch);
    }

    @Override
    public Multimap getItemAttributeModifiers() {
        ItemTool a;
        Multimap multimap = super.getItemAttributeModifiers();
        multimap.put((Object)SharedMonsterAttributes.movementSpeed.getAttributeUnlocalizedName(), (Object)new AttributeModifier(itemModifierUUID, "Tool modifier", a.damageVsEntity, 0));
        return multimap;
    }
}

