/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.ContainerRepair;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.IChatComponent;
import net.minecraft.world.IInteractionObject;
import net.minecraft.world.World;

public class BlockAnvil$Anvil
implements IInteractionObject {
    private final BlockPos position;
    private final World world;

    @Override
    public Container createContainer(InventoryPlayer a, EntityPlayer a2) {
        BlockAnvil$Anvil a3;
        BlockAnvil$Anvil blockAnvil$Anvil = a3;
        return new ContainerRepair(a, blockAnvil$Anvil.world, blockAnvil$Anvil.position, a2);
    }

    @Override
    public String getName() {
        return "anvil";
    }

    /*
     * WARNING - void declaration
     */
    public BlockAnvil$Anvil(World world, BlockPos blockPos) {
        void a;
        BlockAnvil$Anvil a2;
        BlockAnvil$Anvil blockAnvil$Anvil = a2;
        blockAnvil$Anvil.world = a;
        blockAnvil$Anvil.position = blockPos;
    }

    @Override
    public boolean hasCustomName() {
        return false;
    }

    @Override
    public String getGuiID() {
        return "minecraft:anvil";
    }

    @Override
    public IChatComponent getDisplayName() {
        return new ChatComponentTranslation(new StringBuilder().insert(0, Blocks.lever.getLocalizedName()).append(".name").toString(), new Object[0]);
    }
}

