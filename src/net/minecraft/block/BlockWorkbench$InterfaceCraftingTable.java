/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.ContainerWorkbench;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.IChatComponent;
import net.minecraft.world.IInteractionObject;
import net.minecraft.world.World;

public class BlockWorkbench$InterfaceCraftingTable
implements IInteractionObject {
    private final World world;
    private final BlockPos position;

    /*
     * WARNING - void declaration
     */
    public BlockWorkbench$InterfaceCraftingTable(World world, BlockPos blockPos) {
        void a;
        BlockWorkbench$InterfaceCraftingTable a2;
        BlockWorkbench$InterfaceCraftingTable blockWorkbench$InterfaceCraftingTable = a2;
        blockWorkbench$InterfaceCraftingTable.world = a;
        blockWorkbench$InterfaceCraftingTable.position = blockPos;
    }

    @Override
    public String getName() {
        return "minecraft:crafting_table";
    }

    @Override
    public String getGuiID() {
        return null;
    }

    @Override
    public Container createContainer(InventoryPlayer a, EntityPlayer a2) {
        BlockWorkbench$InterfaceCraftingTable a3;
        BlockWorkbench$InterfaceCraftingTable blockWorkbench$InterfaceCraftingTable = a3;
        return new ContainerWorkbench(a, blockWorkbench$InterfaceCraftingTable.world, blockWorkbench$InterfaceCraftingTable.position);
    }

    @Override
    public IChatComponent getDisplayName() {
        return new ChatComponentTranslation(new StringBuilder().insert(0, Blocks.acacia_fence_gate.getLocalizedName()).append(".name").toString(), new Object[0]);
    }

    @Override
    public boolean hasCustomName() {
        return false;
    }
}

