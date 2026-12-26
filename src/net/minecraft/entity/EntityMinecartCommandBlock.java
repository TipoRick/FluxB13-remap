/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity;

import net.minecraft.block.state.IBlockState;
import net.minecraft.command.server.CommandBlockLogic;
import net.minecraft.entity.EntityMinecartCommandBlock$1;
import net.minecraft.entity.item.EntityMinecart;
import net.minecraft.entity.item.EntityMinecart$EnumMinecartType;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.IChatComponent$Serializer;
import net.minecraft.world.World;

public class EntityMinecartCommandBlock
extends EntityMinecart {
    private int activatorRailCooldown;
    private final CommandBlockLogic commandBlockLogic;

    /*
     * WARNING - void declaration
     */
    public EntityMinecartCommandBlock(World world) {
        super((World)a);
        void a;
        EntityMinecartCommandBlock a2;
        EntityMinecartCommandBlock entityMinecartCommandBlock = a2;
        a2.commandBlockLogic = new EntityMinecartCommandBlock$1(a2);
        a2.activatorRailCooldown = 0;
    }

    @Override
    public void readEntityFromNBT(NBTTagCompound a) {
        EntityMinecartCommandBlock a2;
        EntityMinecartCommandBlock entityMinecartCommandBlock = a2;
        super.readEntityFromNBT(a);
        entityMinecartCommandBlock.commandBlockLogic.writeDataToNBT(a);
        entityMinecartCommandBlock.getDataWatcher().addObject(23, a2.getCommandBlockLogic().getCommand());
        entityMinecartCommandBlock.getDataWatcher().addObject(24, IChatComponent$Serializer.componentToJson(a2.getCommandBlockLogic().getDisplayName()));
    }

    @Override
    public EntityMinecart$EnumMinecartType getMinecartType() {
        return EntityMinecart$EnumMinecartType.CHEST;
    }

    public CommandBlockLogic getCommandBlockLogic() {
        EntityMinecartCommandBlock a;
        return a.commandBlockLogic;
    }

    @Override
    public void writeEntityToNBT(NBTTagCompound a) {
        EntityMinecartCommandBlock a2;
        EntityMinecartCommandBlock entityMinecartCommandBlock = a2;
        super.writeEntityToNBT(a);
        entityMinecartCommandBlock.commandBlockLogic.readDataFromNBT(a);
    }

    @Override
    public void entityInit() {
        EntityMinecartCommandBlock a;
        EntityMinecartCommandBlock entityMinecartCommandBlock = a;
        super.moveDerailedMinecart();
        entityMinecartCommandBlock.getDataWatcher().updateObject(23, "");
        entityMinecartCommandBlock.getDataWatcher().updateObject(24, "");
    }

    @Override
    public void onDataWatcherUpdate(int a) {
        EntityMinecartCommandBlock a2;
        int n = a;
        super.setFire(n);
        if (n == 24) {
            try {
                a2.commandBlockLogic.setLastOutput(IChatComponent$Serializer.jsonToComponent(a2.getDataWatcher().getWatchableObjectString(24)));
                return;
            }
            catch (Throwable throwable) {
                return;
            }
        }
        if (a == 23) {
            a2.commandBlockLogic.setName(a2.getDataWatcher().getWatchableObjectString(23));
        }
    }

    /*
     * WARNING - void declaration
     */
    public EntityMinecartCommandBlock(World world, double d, double d2, double d3) {
        super((World)a4, (double)a3, (double)a2, (double)a);
        void a;
        void a2;
        void a3;
        void a4;
        EntityMinecartCommandBlock a5;
        EntityMinecartCommandBlock entityMinecartCommandBlock = a5;
        a5.commandBlockLogic = new EntityMinecartCommandBlock$1(a5);
        a5.activatorRailCooldown = 0;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public boolean interactFirst(EntityPlayer entityPlayer) {
        void a;
        EntityMinecartCommandBlock a2;
        a2.commandBlockLogic.tryOpenEditCommandBlock((EntityPlayer)a);
        return false;
    }

    @Override
    public IBlockState getDefaultDisplayTile() {
        return Blocks.glass_pane.getDefaultState();
    }

    @Override
    public void onActivatorRailPass(int a, int a2, int a3, boolean a4) {
        if (a4) {
            EntityMinecartCommandBlock a5;
            EntityMinecartCommandBlock entityMinecartCommandBlock = a5;
            if (entityMinecartCommandBlock.chunkCoordY - entityMinecartCommandBlock.activatorRailCooldown >= 4) {
                EntityMinecartCommandBlock entityMinecartCommandBlock2 = a5;
                entityMinecartCommandBlock2.getCommandBlockLogic().trigger(a5.worldObj);
                a5.activatorRailCooldown = entityMinecartCommandBlock2.chunkCoordY;
            }
        }
    }
}

