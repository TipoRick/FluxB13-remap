/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.multiplayer;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.passive.EntityHorse;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.PlayerCapabilities;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import net.minecraft.network.play.client.C02PacketUseEntity;
import net.minecraft.network.play.client.C02PacketUseEntity$Action;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.network.play.client.C07PacketPlayerDigging$Action;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.network.play.client.C09PacketHeldItemChange;
import net.minecraft.network.play.client.C0EPacketClickWindow;
import net.minecraft.network.play.client.C10PacketCreativeInventoryAction;
import net.minecraft.network.play.client.C11PacketEnchantItem;
import net.minecraft.stats.StatFileWriter;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;
import net.minecraft.world.WorldSettings$GameType;
import today.flux.misc.Class2798;
import today.flux.module.implement.Combat.Reach;

public class PlayerControllerMP {
    private final NetHandlerPlayClient netClientHandler;
    private float curBlockDamageMP;
    private int blockHitDelay;
    private final Minecraft mc;
    private float stepSoundTickCounter;
    private WorldSettings$GameType currentGameType;
    private ItemStack currentItemHittingBlock;
    private boolean isHittingBlock;
    private int currentPlayerItem;
    private BlockPos currentBlock;

    public void attackEntity(EntityPlayer a, Entity a2) {
        PlayerControllerMP a3;
        PlayerControllerMP playerControllerMP = a3;
        playerControllerMP.syncCurrentPlayItem();
        playerControllerMP.netClientHandler.addToSendQueue(new C02PacketUseEntity(a2, C02PacketUseEntity$Action.INTERACT));
        if (playerControllerMP.currentGameType != WorldSettings$GameType.SPECTATOR) {
            a.attackTargetEntityWithCurrentItem(a2);
        }
    }

    public boolean isSpectator() {
        PlayerControllerMP a;
        if (a.currentGameType == WorldSettings$GameType.SPECTATOR) {
            return true;
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    public ItemStack windowClick(int n, int n2, int n3, int n4, EntityPlayer entityPlayer) {
        void a;
        PlayerControllerMP a2;
        void a3;
        void a4;
        void a5;
        void a6;
        void v0 = a6;
        short a7 = entityPlayer.inventoryContainer.getNextTransactionID(v0.inventory);
        ItemStack a8 = v0.inventoryContainer.slotClick((int)a5, (int)a4, (int)a3, (EntityPlayer)a6);
        a2.netClientHandler.addToSendQueue(new C0EPacketClickWindow((int)a, (int)a5, (int)a4, (int)a3, a8, a7));
        return a8;
    }

    public boolean shouldDrawHUD() {
        PlayerControllerMP a;
        return a.isHittingBlock;
    }

    public void setPlayerCapabilities(EntityPlayer a) {
        PlayerControllerMP a2;
        a2.currentGameType.configurePlayerCapabilities(a.capabilities);
    }

    public void flipPlayer(EntityPlayer a) {
        a.experienceTotal = (int)-180.0f;
    }

    public void sendEnchantPacket(int a, int a2) {
        PlayerControllerMP a3;
        a3.netClientHandler.addToSendQueue(new C11PacketEnchantItem(a, a2));
    }

    public boolean gameIsSurvivalOrAdventure() {
        PlayerControllerMP a;
        if (!a.currentGameType.isAdventure()) {
            return true;
        }
        return false;
    }

    private boolean isHittingPosition(BlockPos a) {
        PlayerControllerMP a2;
        PlayerControllerMP playerControllerMP = a2;
        ItemStack a3 = playerControllerMP.mc.thePlayer.getHeldItem();
        boolean a4 = playerControllerMP.currentItemHittingBlock == null && a3 == null;
        if (a2.currentItemHittingBlock != null && a3 != null) {
            a4 = a3.getItem() == a2.currentItemHittingBlock.getItem() && ItemStack.areItemStacksEqual(a3, a2.currentItemHittingBlock) && (a3.isItemStackDamageable() || a3.getMetadata() == a2.currentItemHittingBlock.getMetadata());
        }
        if (a.equals(a2.currentBlock) && a4) {
            return true;
        }
        return false;
    }

    public boolean interactWithEntitySendPacket(EntityPlayer a, Entity a2) {
        PlayerControllerMP a3;
        PlayerControllerMP playerControllerMP = a3;
        playerControllerMP.syncCurrentPlayItem();
        playerControllerMP.netClientHandler.addToSendQueue(new C02PacketUseEntity(a2, C02PacketUseEntity$Action.ATTACK));
        if (playerControllerMP.currentGameType != WorldSettings$GameType.SPECTATOR && a.interactWith(a2)) {
            return true;
        }
        return false;
    }

    public boolean onPlayerDestroyBlock(BlockPos a, EnumFacing a2) {
        ItemStack a3;
        Object a4;
        Object a5;
        PlayerControllerMP a6;
        if (a6.currentGameType.isCreative()) {
            if (a6.currentGameType == WorldSettings$GameType.SPECTATOR) {
                return false;
            }
            if (!a6.mc.thePlayer.shouldHeal()) {
                PlayerControllerMP playerControllerMP = a6;
                a5 = playerControllerMP.mc.theWorld.getBlockState(a).getBlock();
                a4 = playerControllerMP.mc.thePlayer.getItemInUse();
                if (a4 == null) {
                    return false;
                }
                if (!((ItemStack)a4).canHarvestBlock((Block)a5)) {
                    return false;
                }
            }
        }
        if (a6.currentGameType.isAdventure() && a6.mc.thePlayer.getHeldItem() != null && a6.mc.thePlayer.getHeldItem().getItem() instanceof ItemSword) {
            return false;
        }
        a5 = a6.mc.theWorld;
        a4 = ((World)a5).getBlockState(a);
        Block a7 = a4.getBlock();
        if (a7.getMaterial() == Material.clay) {
            return false;
        }
        Object object = a5;
        BlockPos blockPos = a;
        ((World)object).playAuxSFX(2001, blockPos, Block.getMetaFromState((IBlockState)a4));
        boolean a8 = ((World)object).canLightningStrike(blockPos);
        if (a8) {
            a7.onBlockDestroyedByPlayer((World)a5, a, (IBlockState)a4);
        }
        a6.currentBlock = new BlockPos(a6.currentBlock.getY(), -1, a6.currentBlock.getZ());
        if (!a6.currentGameType.isAdventure() && (a3 = a6.mc.thePlayer.getItemInUse()) != null) {
            ItemStack itemStack = a3;
            itemStack.onBlockDestroyed((World)a5, a7, a, a6.mc.thePlayer);
            if (itemStack.itemDamage == 0) {
                a6.mc.thePlayer.onItemUseFinish();
            }
        }
        return a8;
    }

    public void setGameType(WorldSettings$GameType a) {
        PlayerControllerMP a2;
        a2.currentGameType = a;
        a2.currentGameType.configurePlayerCapabilities((PlayerCapabilities)a2.mc.thePlayer.prevRenderArmPitch);
    }

    public void sendPacketDropItem(ItemStack a) {
        PlayerControllerMP a2;
        if (a2.currentGameType.isAdventure() && a != null) {
            a2.netClientHandler.addToSendQueue(new C10PacketCreativeInventoryAction(-1, a));
        }
    }

    public boolean clickBlock(BlockPos a, EnumFacing a2) {
        PlayerControllerMP a3;
        PlayerControllerMP playerControllerMP = a3;
        playerControllerMP.syncCurrentPlayItem();
        if (playerControllerMP.blockHitDelay > 0) {
            --a3.blockHitDelay;
            return 1 != 0;
        }
        if (a3.currentGameType.isAdventure() && a3.mc.theWorld.getWorldBorder().contains(a)) {
            PlayerControllerMP playerControllerMP2 = a3;
            playerControllerMP2.blockHitDelay = 5;
            playerControllerMP2.netClientHandler.addToSendQueue(new C07PacketPlayerDigging(C07PacketPlayerDigging$Action.DROP_ALL_ITEMS, a, a2));
            PlayerControllerMP.clickBlockCreative(playerControllerMP2.mc, a3, a, a2);
            return true;
        }
        if (a3.isHittingPosition(a)) {
            Block a4 = a3.mc.theWorld.getBlockState(a).getBlock();
            if (a4.getMaterial() == Material.clay) {
                a3.isHittingBlock = false;
                return false;
            }
            PlayerControllerMP playerControllerMP3 = a3;
            playerControllerMP3.curBlockDamageMP += a4.getPlayerRelativeBlockHardness(a3.mc.thePlayer, a3.mc.thePlayer.worldObj, a);
            if (playerControllerMP3.stepSoundTickCounter % 4.0f == 0.0f) {
                a3.mc.getSoundHandler().stopSound(new PositionedSoundRecord(new ResourceLocation(a4.soundTypeCloth.getPlaceSound()), (a4.soundTypeCloth.getVolume() + 1.0f) / 8.0f, a4.soundTypeCloth.getFrequency() * 0.5f, (float)a.getY() + 0.5f, (float)a.getX() + 0.5f, (float)a.getZ() + 0.5f));
            }
            PlayerControllerMP playerControllerMP4 = a3;
            playerControllerMP4.stepSoundTickCounter += 1.0f;
            if (playerControllerMP4.curBlockDamageMP >= 1.0f) {
                PlayerControllerMP playerControllerMP5 = a3;
                a3.isHittingBlock = false;
                playerControllerMP5.netClientHandler.addToSendQueue(new C07PacketPlayerDigging(C07PacketPlayerDigging$Action.START_DESTROY_BLOCK, a, a2));
                playerControllerMP5.onPlayerDestroyBlock(a, a2);
                PlayerControllerMP playerControllerMP6 = a3;
                a3.curBlockDamageMP = 0.0f;
                playerControllerMP6.stepSoundTickCounter = 0.0f;
                playerControllerMP6.blockHitDelay = 5;
            }
            PlayerControllerMP playerControllerMP7 = a3;
            a3.mc.theWorld.sendBlockBreakProgress(a3.mc.thePlayer.getPortalCooldown(), playerControllerMP7.currentBlock, (int)(playerControllerMP7.curBlockDamageMP * 10.0f) - 1);
            return true;
        }
        return a3.onPlayerDamageBlock(a, a2);
    }

    public WorldSettings$GameType getCurrentGameType() {
        PlayerControllerMP a;
        return a.currentGameType;
    }

    public void sendSlotPacket(ItemStack a, int a2) {
        PlayerControllerMP a3;
        if (a3.currentGameType.isAdventure()) {
            a3.netClientHandler.addToSendQueue(new C10PacketCreativeInventoryAction(a2, a));
        }
    }

    public int getBlockHitDelay() {
        PlayerControllerMP a;
        return a.blockHitDelay;
    }

    public static String method2240(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getMethodName()).insert(0, stackTraceElement.getClassName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = (2 ^ 5) << 3 ^ (2 ^ 5);
        int cfr_ignored_0 = 4 << 4 ^ (3 << 2 ^ 3);
        int n5 = (3 ^ 5) << 3;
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

    public float getBlockReachDistance() {
        PlayerControllerMP a;
        if (Class2798.reach.isEnabled() && Reach.blockInteract.getValue().booleanValue()) {
            return 5.0f;
        }
        if (a.currentGameType.isAdventure()) {
            return 5.0f;
        }
        return 4.5f;
    }

    public void resetBlockRemoving() {
        PlayerControllerMP a;
        if (a.isHittingBlock) {
            a.netClientHandler.addToSendQueue(new C07PacketPlayerDigging(C07PacketPlayerDigging$Action.RELEASE_USE_ITEM, a.currentBlock, EnumFacing.SOUTH));
            a.isHittingBlock = false;
            a.curBlockDamageMP = 0.0f;
            a.mc.theWorld.sendBlockBreakProgress(a.mc.thePlayer.getPortalCooldown(), a.currentBlock, -1);
        }
    }

    public void onStoppedUsingItem(EntityPlayer entityPlayer) {
        PlayerControllerMP a;
        PlayerControllerMP playerControllerMP = a;
        playerControllerMP.syncCurrentPlayItem();
        playerControllerMP.netClientHandler.addToSendQueue(new C07PacketPlayerDigging(C07PacketPlayerDigging$Action.ABORT_DESTROY_BLOCK, BlockPos.ORIGIN, EnumFacing.SOUTH));
        entityPlayer.setInWeb();
    }

    public boolean isNotCreative() {
        PlayerControllerMP a;
        if (a.currentGameType == WorldSettings$GameType.SPECTATOR) {
            return true;
        }
        return false;
    }

    public boolean isInCreativeMode() {
        PlayerControllerMP a;
        return a.currentGameType.isSurvivalOrAdventure();
    }

    public static void clickBlockCreative(Minecraft a, PlayerControllerMP a2, BlockPos a3, EnumFacing a4) {
        Minecraft minecraft = a;
        if (!minecraft.theWorld.extinguishFire(minecraft.thePlayer, a3, a4)) {
            a2.onPlayerDestroyBlock(a3, a4);
        }
    }

    public boolean extendedReach() {
        PlayerControllerMP a;
        return a.currentGameType.isAdventure();
    }

    public boolean func_178894_a(EntityPlayer a, Entity a2, MovingObjectPosition a3) {
        PlayerControllerMP a4;
        PlayerControllerMP playerControllerMP = a4;
        playerControllerMP.syncCurrentPlayItem();
        Vec3 a5 = new Vec3(a3.hitVec.zCoord - a2.lastTickPosX, a3.hitVec.yCoord - a2.motionY, a3.hitVec.xCoord - a2.posZ);
        playerControllerMP.netClientHandler.addToSendQueue(new C02PacketUseEntity(a2, a5));
        if (playerControllerMP.currentGameType != WorldSettings$GameType.SPECTATOR && a2.interactAt(a, a5)) {
            return true;
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    public boolean onPlayerRightClick(EntityPlayerSP entityPlayerSP, WorldClient worldClient, ItemStack itemStack, BlockPos blockPos, EnumFacing enumFacing, Vec3 vec3) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        void a6;
        PlayerControllerMP a7;
        Vec3 vec32 = vec3;
        PlayerControllerMP playerControllerMP = a7;
        playerControllerMP.syncCurrentPlayItem();
        float a8 = (float)(a6.zCoord - (double)a5.getY());
        float a9 = (float)(vec32.yCoord - (double)a5.getX());
        float a10 = (float)(vec32.xCoord - (double)a5.getZ());
        boolean a11 = false;
        if (!playerControllerMP.mc.theWorld.getWorldBorder().contains((BlockPos)a5)) {
            return false;
        }
        if (a7.currentGameType != WorldSettings$GameType.SPECTATOR) {
            ItemBlock a12;
            IBlockState a13 = a4.getBlockState((BlockPos)a5);
            if ((!a3.isUser() || a3.getHeldItem() == null) && a13.getBlock().onBlockActivated((World)a4, (BlockPos)a5, a13, (EntityPlayer)a3, (EnumFacing)a2, a8, a9, a10)) {
                a11 = true;
            }
            if (!a11 && a != null && a.getItem() instanceof ItemBlock && !(a12 = (ItemBlock)a.getItem()).canPlaceBlockOnSide((World)a4, (BlockPos)a5, (EnumFacing)a2, (EntityPlayer)a3, (ItemStack)a)) {
                return false;
            }
        }
        a7.netClientHandler.addToSendQueue(new C08PacketPlayerBlockPlacement((BlockPos)a5, a2.getFrontOffsetY(), a3.inventory.getItemStack(), a8, a9, a10));
        if (!a11 && a7.currentGameType != WorldSettings$GameType.SPECTATOR) {
            if (a == null) {
                return false;
            }
            if (a7.currentGameType.isAdventure()) {
                void v2 = a;
                int a14 = a.getMetadata();
                int a15 = v2.itemDamage;
                boolean a16 = a.onItemUse((EntityPlayer)a3, (World)a4, (BlockPos)a5, (EnumFacing)a2, a8, a9, a10);
                v2.setItemDamage(a14);
                a.itemDamage = a15;
                return a16;
            }
            return a.onItemUse((EntityPlayer)a3, (World)a4, (BlockPos)a5, (EnumFacing)a2, a8, a9, a10);
        }
        return true;
    }

    /*
     * WARNING - void declaration
     */
    public PlayerControllerMP(Minecraft minecraft, NetHandlerPlayClient netHandlerPlayClient) {
        void a;
        PlayerControllerMP a2;
        PlayerControllerMP playerControllerMP = a2;
        PlayerControllerMP playerControllerMP2 = a2;
        a2.currentBlock = new BlockPos(-1, -1, -1);
        playerControllerMP2.currentGameType = WorldSettings$GameType.NOT_SET;
        playerControllerMP.mc = a;
        playerControllerMP.netClientHandler = netHandlerPlayClient;
    }

    public boolean onPlayerDamageBlock(BlockPos a, EnumFacing a2) {
        Block a3;
        PlayerControllerMP a4;
        if (a4.currentGameType.isCreative()) {
            if (a4.currentGameType == WorldSettings$GameType.SPECTATOR) {
                return false;
            }
            if (!a4.mc.thePlayer.shouldHeal()) {
                PlayerControllerMP playerControllerMP = a4;
                a3 = playerControllerMP.mc.theWorld.getBlockState(a).getBlock();
                ItemStack a5 = playerControllerMP.mc.thePlayer.getItemInUse();
                if (a5 == null) {
                    return false;
                }
                if (!a5.canHarvestBlock(a3)) {
                    return false;
                }
            }
        }
        if (!a4.mc.theWorld.getWorldBorder().contains(a)) {
            return false;
        }
        PlayerControllerMP playerControllerMP = a4;
        if (a4.currentGameType.isAdventure()) {
            playerControllerMP.netClientHandler.addToSendQueue(new C07PacketPlayerDigging(C07PacketPlayerDigging$Action.DROP_ALL_ITEMS, a, a2));
            PlayerControllerMP.clickBlockCreative(a4.mc, a4, a, a2);
            a4.blockHitDelay = 5;
        } else if (!playerControllerMP.isHittingBlock || !a4.isHittingPosition(a)) {
            if (a4.isHittingBlock) {
                a4.netClientHandler.addToSendQueue(new C07PacketPlayerDigging(C07PacketPlayerDigging$Action.RELEASE_USE_ITEM, a4.currentBlock, a2));
            }
            PlayerControllerMP playerControllerMP2 = a4;
            playerControllerMP2.netClientHandler.addToSendQueue(new C07PacketPlayerDigging(C07PacketPlayerDigging$Action.DROP_ALL_ITEMS, a, a2));
            a3 = playerControllerMP2.mc.theWorld.getBlockState(a).getBlock();
            boolean a6 = a3.getMaterial() != Material.clay;
            if (a6 && a4.curBlockDamageMP == 0.0f) {
                a3.onBlockClicked(a4.mc.theWorld, a, a4.mc.thePlayer);
            }
            if (a6 && a3.getPlayerRelativeBlockHardness(a4.mc.thePlayer, a4.mc.thePlayer.worldObj, a) >= 1.0f) {
                a4.onPlayerDestroyBlock(a, a2);
            } else {
                PlayerControllerMP playerControllerMP3 = a4;
                PlayerControllerMP playerControllerMP4 = a4;
                a4.isHittingBlock = true;
                playerControllerMP4.currentBlock = a;
                playerControllerMP4.currentItemHittingBlock = a4.mc.thePlayer.getHeldItem();
                playerControllerMP3.curBlockDamageMP = 0.0f;
                playerControllerMP3.stepSoundTickCounter = 0.0f;
                PlayerControllerMP playerControllerMP5 = a4;
                a4.mc.theWorld.sendBlockBreakProgress(a4.mc.thePlayer.getPortalCooldown(), playerControllerMP5.currentBlock, (int)(playerControllerMP5.curBlockDamageMP * 10.0f) - 1);
            }
        }
        return true;
    }

    public boolean isRidingHorse() {
        PlayerControllerMP a;
        if (a.mc.thePlayer.isPushedByWater() && a.mc.thePlayer.serverSneakState instanceof EntityHorse) {
            return true;
        }
        return false;
    }

    public void updateController() {
        PlayerControllerMP a;
        PlayerControllerMP playerControllerMP = a;
        playerControllerMP.syncCurrentPlayItem();
        if (playerControllerMP.netClientHandler.getNetworkManager().getIsencrypted()) {
            a.netClientHandler.getNetworkManager().disableAutoRead();
            return;
        }
        a.netClientHandler.getNetworkManager().processReceivedPackets();
    }

    private void syncCurrentPlayItem() {
        PlayerControllerMP a;
        int a2 = a.mc.thePlayer.inventory.currentItem;
        if (a2 != a.currentPlayerItem) {
            a.currentPlayerItem = a2;
            a.netClientHandler.addToSendQueue(new C09PacketHeldItemChange(a.currentPlayerItem));
        }
    }

    public EntityPlayerSP func_178892_a(World a, StatFileWriter a2) {
        PlayerControllerMP a3;
        return new EntityPlayerSP(a3.mc, a, a3.netClientHandler, a2);
    }

    public boolean isSpectatorMode() {
        PlayerControllerMP a;
        return a.currentGameType.isSurvivalOrAdventure();
    }

    public void setBlockHitDelay(int a) {
        a.blockHitDelay = a;
    }

    public boolean sendUseItem(EntityPlayer a, World a2, ItemStack a3) {
        PlayerControllerMP a4;
        if (a4.currentGameType == WorldSettings$GameType.SPECTATOR) {
            return false;
        }
        PlayerControllerMP playerControllerMP = a4;
        playerControllerMP.syncCurrentPlayItem();
        playerControllerMP.netClientHandler.addToSendQueue(new C08PacketPlayerBlockPlacement(a.inventory.getItemStack()));
        ItemStack itemStack = a3;
        int a5 = itemStack.itemDamage;
        ItemStack a6 = itemStack.onItemUseFinish(a2, a);
        if (a6 != a3 || a6 != null && a6.itemDamage != a5) {
            a.inventory.mainInventory[a.inventory.currentItem] = a6;
            if (a6.itemDamage == 0) {
                a.inventory.mainInventory[a.inventory.currentItem] = null;
            }
            return true;
        }
        return false;
    }

    public boolean func_181040_m() {
        PlayerControllerMP a;
        return a.currentGameType.isAdventure();
    }
}

