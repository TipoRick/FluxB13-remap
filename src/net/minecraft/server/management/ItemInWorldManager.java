/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.server.management;

import net.minecraft.block.Block;
import net.minecraft.block.BlockChest;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.player.PlayerCapabilities;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import net.minecraft.network.play.server.S23PacketBlockChange;
import net.minecraft.network.play.server.S38PacketPlayerListItem;
import net.minecraft.network.play.server.S38PacketPlayerListItem$Action;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityChest;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.ILockableContainer;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraft.world.WorldSettings$GameType;

public class ItemInWorldManager {
    private int initialDamage;
    private BlockPos field_180240_f;
    private WorldSettings$GameType gameType;
    private boolean isDestroyingBlock;
    public EntityPlayerMP thisPlayerMP;
    private int curblockDamage;
    private int initialBlockDamage;
    public World theWorld;
    private int durabilityRemainingOnBlock;
    private boolean receivedFinishDiggingPacket;
    private BlockPos field_180241_i;

    public ItemInWorldManager(World world) {
        ItemInWorldManager a;
        ItemInWorldManager itemInWorldManager = a;
        a.gameType = WorldSettings$GameType.CREATIVE;
        a.field_180241_i = BlockPos.ORIGIN;
        a.field_180240_f = BlockPos.ORIGIN;
        itemInWorldManager.initialBlockDamage = -1;
        itemInWorldManager.theWorld = world;
    }

    public void blockRemoving(BlockPos a) {
        ItemInWorldManager a2;
        if (a.equals(a2.field_180241_i)) {
            ItemInWorldManager itemInWorldManager = a2;
            int a3 = a2.initialDamage - itemInWorldManager.durabilityRemainingOnBlock;
            Block a4 = itemInWorldManager.theWorld.getBlockState(a).getBlock();
            if (a4.getMaterial() != Material.clay) {
                ItemInWorldManager itemInWorldManager2 = a2;
                if (a4.getPlayerRelativeBlockHardness(itemInWorldManager2.thisPlayerMP, itemInWorldManager2.thisPlayerMP.worldObj, a) * (float)(a3 + 1) >= 0.7f) {
                    ItemInWorldManager itemInWorldManager3 = a2;
                    itemInWorldManager3.receivedFinishDiggingPacket = false;
                    itemInWorldManager3.theWorld.sendBlockBreakProgress(a2.thisPlayerMP.getPortalCooldown(), a, -1);
                    itemInWorldManager3.removeBlock(a);
                    return;
                }
                if (!a2.isDestroyingBlock) {
                    ItemInWorldManager itemInWorldManager4 = a2;
                    a2.receivedFinishDiggingPacket = false;
                    a2.isDestroyingBlock = true;
                    itemInWorldManager4.field_180240_f = a;
                    itemInWorldManager4.curblockDamage = a2.durabilityRemainingOnBlock;
                }
            }
        }
    }

    public void onBlockClicked(BlockPos a, EnumFacing a2) {
        ItemInWorldManager a3;
        if (a3.survivalOrAdventure()) {
            if (!a3.theWorld.extinguishFire(null, a, a2)) {
                a3.removeBlock(a);
                return;
            }
        } else {
            ItemInWorldManager itemInWorldManager = a3;
            Block a4 = itemInWorldManager.theWorld.getBlockState(a).getBlock();
            if (itemInWorldManager.gameType.isCreative()) {
                if (a3.gameType == WorldSettings$GameType.SPECTATOR) {
                    return;
                }
                if (!a3.thisPlayerMP.shouldHeal()) {
                    ItemStack a5 = a3.thisPlayerMP.getItemInUse();
                    if (a5 == null) {
                        return;
                    }
                    if (!a5.canHarvestBlock(a4)) {
                        return;
                    }
                }
            }
            a3.theWorld.extinguishFire(null, a, a2);
            a3.durabilityRemainingOnBlock = a3.initialDamage;
            float a5 = 1.0f;
            if (a4.getMaterial() != Material.clay) {
                Block block = a4;
                block.onBlockClicked(a3.theWorld, a, a3.thisPlayerMP);
                a5 = block.getPlayerRelativeBlockHardness(a3.thisPlayerMP, a3.thisPlayerMP.worldObj, a);
            }
            if (a4.getMaterial() != Material.clay && a5 >= 1.0f) {
                a3.removeBlock(a);
                return;
            }
            a3.receivedFinishDiggingPacket = true;
            a3.field_180241_i = a;
            int a6 = (int)(a5 * 10.0f);
            a3.theWorld.sendBlockBreakProgress(a3.thisPlayerMP.getPortalCooldown(), a, a6);
            a3.initialBlockDamage = a6;
        }
    }

    public WorldSettings$GameType getGameType() {
        ItemInWorldManager a;
        return a.gameType;
    }

    public static String method2752(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getMethodName()).insert(0, stackTraceElement.getClassName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = (3 ^ 5) << 4 ^ (2 ^ 5) << 1;
        int cfr_ignored_0 = 2 << 3 ^ 3;
        int n5 = (3 ^ 5) << 3 ^ 5;
        int n6 = n = string.length() - 1;
        int n7 = n3;
        String string2 = string;
        while (n7 >= 0) {
            int n8 = n3--;
            cArray[n8] = (char)(n5 ^ (a.charAt(n8) ^ string2.charAt(n)));
            if (n3 < 0) break;
            int n9 = n3--;
            char c = cArray[n9] = (char)(n4 ^ (a.charAt(n9) ^ string2.charAt(n)));
            if (--n < 0) {
                n = n6;
            }
            n7 = n3;
        }
        return new String(cArray);
    }

    public boolean removeBlock(BlockPos a) {
        ItemInWorldManager a2;
        if (a2.gameType.isAdventure() && a2.thisPlayerMP.getHeldItem() != null && a2.thisPlayerMP.getHeldItem().getItem() instanceof ItemSword) {
            return false;
        }
        ItemInWorldManager itemInWorldManager = a2;
        IBlockState a3 = itemInWorldManager.theWorld.getBlockState(a);
        TileEntity a4 = itemInWorldManager.theWorld.getTileEntity(a);
        if (itemInWorldManager.gameType.isCreative()) {
            if (a2.gameType == WorldSettings$GameType.SPECTATOR) {
                return false;
            }
            if (!a2.thisPlayerMP.shouldHeal()) {
                ItemStack a5 = a2.thisPlayerMP.getItemInUse();
                if (a5 == null) {
                    return false;
                }
                if (!a5.canHarvestBlock(a3.getBlock())) {
                    return false;
                }
            }
        }
        ItemInWorldManager itemInWorldManager2 = a2;
        a2.theWorld.playAuxSFXAtEntity(itemInWorldManager2.thisPlayerMP, 2001, a, Block.getMetaFromState(a3));
        boolean a6 = itemInWorldManager2.tryHarvestBlock(a);
        ItemInWorldManager itemInWorldManager3 = a2;
        if (a2.survivalOrAdventure()) {
            itemInWorldManager3.thisPlayerMP.playerNetServerHandler.sendPacket(new S23PacketBlockChange(a2.theWorld, a));
            return a6;
        }
        ItemStack a7 = itemInWorldManager3.thisPlayerMP.getItemInUse();
        boolean a8 = a2.thisPlayerMP.canHarvestBlock(a3.getBlock());
        if (a7 != null) {
            ItemStack itemStack = a7;
            itemStack.onBlockDestroyed(a2.theWorld, a3.getBlock(), a, a2.thisPlayerMP);
            if (itemStack.itemDamage == 0) {
                a2.thisPlayerMP.onItemUseFinish();
            }
        }
        if (a6 && a8) {
            ItemInWorldManager itemInWorldManager4 = a2;
            a3.getBlock().harvestBlock(itemInWorldManager4.theWorld, itemInWorldManager4.thisPlayerMP, a, a3, a4);
        }
        return a6;
    }

    public boolean survivalOrAdventure() {
        ItemInWorldManager a;
        return a.gameType.isAdventure();
    }

    public void updateBlockRemoving() {
        ItemInWorldManager a;
        a.receivedFinishDiggingPacket = false;
        a.theWorld.sendBlockBreakProgress(a.thisPlayerMP.getPortalCooldown(), a.field_180241_i, -1);
    }

    public void cancelDestroyingBlock() {
        ItemInWorldManager a;
        ItemInWorldManager itemInWorldManager = a;
        ++itemInWorldManager.initialDamage;
        if (itemInWorldManager.isDestroyingBlock) {
            ItemInWorldManager itemInWorldManager2 = a;
            int a2 = a.initialDamage - itemInWorldManager2.curblockDamage;
            Block a3 = itemInWorldManager2.theWorld.getBlockState(a.field_180240_f).getBlock();
            if (a3.getMaterial() == Material.clay) {
                a.isDestroyingBlock = false;
                return;
            }
            ItemInWorldManager itemInWorldManager3 = a;
            float a4 = a3.getPlayerRelativeBlockHardness(itemInWorldManager3.thisPlayerMP, itemInWorldManager3.thisPlayerMP.worldObj, a.field_180240_f) * (float)(a2 + 1);
            int a5 = (int)(a4 * 10.0f);
            if (a5 != a.initialBlockDamage) {
                a.theWorld.sendBlockBreakProgress(a.thisPlayerMP.getPortalCooldown(), a.field_180240_f, a5);
                a.initialBlockDamage = a5;
            }
            if (a4 >= 1.0f) {
                ItemInWorldManager itemInWorldManager4 = a;
                itemInWorldManager4.isDestroyingBlock = false;
                itemInWorldManager4.removeBlock(itemInWorldManager4.field_180240_f);
                return;
            }
        } else if (a.receivedFinishDiggingPacket) {
            ItemInWorldManager itemInWorldManager5 = a;
            Block a6 = itemInWorldManager5.theWorld.getBlockState(itemInWorldManager5.field_180241_i).getBlock();
            if (a6.getMaterial() == Material.clay) {
                ItemInWorldManager itemInWorldManager6 = a;
                ItemInWorldManager itemInWorldManager7 = a;
                itemInWorldManager7.theWorld.sendBlockBreakProgress(itemInWorldManager7.thisPlayerMP.getPortalCooldown(), a.field_180241_i, -1);
                itemInWorldManager6.initialBlockDamage = -1;
                itemInWorldManager6.receivedFinishDiggingPacket = false;
                return;
            }
            ItemInWorldManager itemInWorldManager8 = a;
            int a7 = itemInWorldManager8.initialDamage - itemInWorldManager8.durabilityRemainingOnBlock;
            ItemInWorldManager itemInWorldManager9 = a;
            float a8 = a6.getPlayerRelativeBlockHardness(itemInWorldManager9.thisPlayerMP, itemInWorldManager9.thisPlayerMP.worldObj, a.field_180240_f) * (float)(a7 + 1);
            int a9 = (int)(a8 * 10.0f);
            if (a9 != a.initialBlockDamage) {
                a.theWorld.sendBlockBreakProgress(a.thisPlayerMP.getPortalCooldown(), a.field_180241_i, a9);
                a.initialBlockDamage = a9;
            }
        }
    }

    public boolean tryUseItem(EntityPlayer a, World a2, ItemStack a3) {
        ItemInWorldManager a4;
        if (a4.gameType == WorldSettings$GameType.SPECTATOR) {
            return false;
        }
        ItemStack itemStack = a3;
        int a5 = itemStack.itemDamage;
        int a6 = itemStack.getMetadata();
        ItemStack a7 = a3.onItemUseFinish(a2, a);
        if (a7 != a3 || a7 != null && (a7.itemDamage != a5 || a7.getMaxStackSize() > 0 || a7.getMetadata() != a6)) {
            a.inventory.mainInventory[a.inventory.currentItem] = a7;
            if (a4.survivalOrAdventure()) {
                a7.itemDamage = a5;
                if (a7.isItemStackDamageable()) {
                    a7.setItemDamage(a6);
                }
            }
            if (a7.itemDamage == 0) {
                a.inventory.mainInventory[a.inventory.currentItem] = null;
            }
            if (!a.isPlayerFullyAsleep()) {
                ((EntityPlayerMP)a).sendContainerToPlayer(a.openContainer);
            }
            return true;
        }
        return false;
    }

    public void setGameType(WorldSettings$GameType a) {
        ItemInWorldManager a2;
        if (a2.gameType == WorldSettings$GameType.CREATIVE) {
            a2.gameType = a;
        }
        ItemInWorldManager itemInWorldManager = a2;
        itemInWorldManager.initializeGameType(itemInWorldManager.gameType);
    }

    public boolean isCreative() {
        ItemInWorldManager a;
        return a.gameType.isSurvivalOrAdventure();
    }

    public void setWorld(WorldServer a) {
        a.theWorld = a;
    }

    /*
     * WARNING - void declaration
     */
    public void initializeGameType(WorldSettings$GameType worldSettings$GameType) {
        void a;
        ItemInWorldManager a2;
        ItemInWorldManager itemInWorldManager = a2;
        a2.gameType = a;
        worldSettings$GameType.configurePlayerCapabilities((PlayerCapabilities)itemInWorldManager.thisPlayerMP.managedPosX);
        itemInWorldManager.thisPlayerMP.onUpdateEntity();
        EntityPlayerMP[] entityPlayerMPArray = new EntityPlayerMP[1];
        entityPlayerMPArray[0] = a2.thisPlayerMP;
        itemInWorldManager.thisPlayerMP.mcServer.ap().sendPacketToAllPlayers(new S38PacketPlayerListItem(S38PacketPlayerListItem$Action.REMOVE_PLAYER, entityPlayerMPArray));
    }

    /*
     * WARNING - void declaration
     */
    private boolean tryHarvestBlock(BlockPos blockPos) {
        void a;
        ItemInWorldManager a2;
        IBlockState a3 = this.theWorld.getBlockState(blockPos);
        ItemInWorldManager itemInWorldManager = a2;
        a3.getBlock().onBlockHarvested(itemInWorldManager.theWorld, (BlockPos)a, a3, a2.thisPlayerMP);
        boolean a4 = itemInWorldManager.theWorld.canLightningStrike((BlockPos)a);
        if (a4) {
            a3.getBlock().onBlockDestroyedByPlayer(a2.theWorld, (BlockPos)a, a3);
        }
        return a4;
    }

    public boolean activateBlockOrUseItem(EntityPlayer a, World a2, ItemStack a3, BlockPos a4, EnumFacing a5, float a6, float a7, float a8) {
        IBlockState a9;
        ItemInWorldManager a10;
        if (a10.gameType == WorldSettings$GameType.SPECTATOR) {
            TileEntity a11 = a2.getTileEntity(a4);
            if (a11 instanceof ILockableContainer) {
                Block a12 = a2.getBlockState(a4).getBlock();
                ILockableContainer a13 = (ILockableContainer)((Object)a11);
                if (a13 instanceof TileEntityChest && a12 instanceof BlockChest) {
                    a13 = ((BlockChest)a12).getLockableContainer(a2, a4);
                }
                if (a13 != null) {
                    a.displayGUIChest(a13);
                    return true;
                }
            } else if (a11 instanceof IInventory) {
                a.displayGUIChest((IInventory)((Object)a11));
                return true;
            }
            return false;
        }
        if ((!a.isSilent() || a.getHeldItem() == null) && (a9 = a2.getBlockState(a4)).getBlock().onBlockActivated(a2, a4, a9, a, a5, a6, a7, a8)) {
            return true;
        }
        if (a3 == null) {
            return false;
        }
        if (a10.survivalOrAdventure()) {
            ItemStack itemStack = a3;
            int a14 = a3.getMetadata();
            int a15 = itemStack.itemDamage;
            boolean a16 = a3.onItemUse(a, a2, a4, a5, a6, a7, a8);
            itemStack.setItemDamage(a14);
            a3.itemDamage = a15;
            return a16;
        }
        return a3.onItemUse(a, a2, a4, a5, a6, a7, a8);
    }
}

