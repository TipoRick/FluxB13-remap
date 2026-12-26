/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Sets
 *  com.mojang.authlib.GameProfile
 *  io.netty.buffer.Unpooled
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.minecraft.entity.player;

import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import com.mojang.authlib.GameProfile;
import io.netty.buffer.Unpooled;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.BlockFence;
import net.minecraft.block.BlockFenceGate;
import net.minecraft.block.BlockWall;
import net.minecraft.block.material.Material;
import net.minecraft.crash.CrashReport;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.EntityList$EntityEggInfo;
import net.minecraft.entity.IMerchant;
import net.minecraft.entity.passive.EntityHorse;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayer$EnumChatVisibility;
import net.minecraft.entity.player.EntityPlayer$EnumStatus;
import net.minecraft.entity.player.PlayerCapabilities;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.init.Items;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.ContainerChest;
import net.minecraft.inventory.ContainerHorseInventory;
import net.minecraft.inventory.ContainerMerchant;
import net.minecraft.inventory.ICrafting;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.InventoryMerchant;
import net.minecraft.inventory.SlotCrafting;
import net.minecraft.item.EnumAction;
import net.minecraft.item.ItemMapBase;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.NetHandlerPlayServer;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.client.C15PacketClientSettings;
import net.minecraft.network.play.server.S02PacketChat;
import net.minecraft.network.play.server.S05PacketSpawnPosition;
import net.minecraft.network.play.server.S06PacketUpdateHealth;
import net.minecraft.network.play.server.S0APacketUseBed;
import net.minecraft.network.play.server.S0BPacketAnimation;
import net.minecraft.network.play.server.S13PacketDestroyEntities;
import net.minecraft.network.play.server.S19PacketEntityStatus;
import net.minecraft.network.play.server.S1BPacketEntityAttach;
import net.minecraft.network.play.server.S1DPacketEntityEffect;
import net.minecraft.network.play.server.S1EPacketRemoveEntityEffect;
import net.minecraft.network.play.server.S1FPacketSetExperience;
import net.minecraft.network.play.server.S21PacketChunkData;
import net.minecraft.network.play.server.S26PacketMapChunkBulk;
import net.minecraft.network.play.server.S29PacketSoundEffect;
import net.minecraft.network.play.server.S2BPacketChangeGameState;
import net.minecraft.network.play.server.S2DPacketOpenWindow;
import net.minecraft.network.play.server.S2EPacketCloseWindow;
import net.minecraft.network.play.server.S2FPacketSetSlot;
import net.minecraft.network.play.server.S30PacketWindowItems;
import net.minecraft.network.play.server.S31PacketWindowProperty;
import net.minecraft.network.play.server.S39PacketPlayerAbilities;
import net.minecraft.network.play.server.S3FPacketCustomPayload;
import net.minecraft.network.play.server.S42PacketCombatEvent;
import net.minecraft.network.play.server.S42PacketCombatEvent$Event;
import net.minecraft.network.play.server.S43PacketCamera;
import net.minecraft.network.play.server.S48PacketResourcePackSend;
import net.minecraft.potion.PotionEffect;
import net.minecraft.scoreboard.IScoreObjectiveCriteria;
import net.minecraft.scoreboard.ScoreObjective;
import net.minecraft.scoreboard.Team;
import net.minecraft.scoreboard.Team$EnumVisible;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.management.ItemInWorldManager;
import net.minecraft.server.management.UserListOpsEntry;
import net.minecraft.stats.AchievementList;
import net.minecraft.stats.StatBase;
import net.minecraft.stats.StatList;
import net.minecraft.stats.StatisticsFile;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntitySign;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EntityDamageSource;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.JsonSerializableSet;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ReportedException;
import net.minecraft.village.MerchantRecipeList;
import net.minecraft.world.ChunkCoordIntPair;
import net.minecraft.world.IInteractionObject;
import net.minecraft.world.ILockableContainer;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraft.world.WorldSettings$GameType;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.chunk.Chunk;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class EntityPlayerMP
extends EntityPlayer
implements ICrafting {
    public int lastFoodLevel;
    public final List loadedChunks;
    public NetHandlerPlayServer playerNetServerHandler;
    public final ItemInWorldManager theItemInWorldManager;
    private float combinedHealth;
    private final List destroyedItemsNetCache;
    private int lastExperience;
    private String translator;
    private int respawnInvulnerabilityTicks;
    private Entity spectatingEntity;
    public double managedPosX;
    private EntityPlayer$EnumChatVisibility chatVisibility;
    private boolean wasHungry;
    private long playerLastActiveTime;
    public double managedPosZ;
    private static final Logger logger;
    private int currentWindowId;
    private int ping;
    public final MinecraftServer mcServer;
    public boolean chatColours;
    public boolean isChangingQuantityOnly;
    private float lastHealth;
    private final StatisticsFile statsFile;
    private boolean playerConqueredTheEnd;

    @Override
    public void mountEntity(Entity a) {
        EntityPlayerMP a2;
        a2.getServerForPlayer().getEntityTracker().func_151248_b(a2, new S0BPacketAnimation(a, 4));
    }

    @Override
    public BlockPos getPosition() {
        EntityPlayerMP a;
        return new BlockPos((double)a.mcServer, (double)(a.chatVisibility + 0.5), (double)a.loadedChunks);
    }

    private void sendTileEntityUpdate(TileEntity a) {
        Packet a2;
        if (a != null && (a2 = a.getDescriptionPacket()) != null) {
            EntityPlayerMP a3;
            a3.playerNetServerHandler.sendPacket(a2);
        }
    }

    @Override
    public void displayVillagerTradeGui(IMerchant a) {
        EntityPlayerMP a2;
        EntityPlayerMP entityPlayerMP = a2;
        entityPlayerMP.updateHeldItem();
        EntityPlayerMP entityPlayerMP2 = a2;
        entityPlayerMP.inventoryContainer = new ContainerMerchant(a2.inventory, a, a2.worldObj);
        entityPlayerMP2.inventoryContainer.dragMode = a2.ping;
        entityPlayerMP.inventoryContainer.onCraftGuiOpened(a2);
        InventoryMerchant a3 = ((ContainerMerchant)entityPlayerMP.inventoryContainer).getMerchantInventory();
        IMerchant iMerchant = a;
        IChatComponent a4 = iMerchant.getDisplayName();
        EntityPlayerMP entityPlayerMP3 = a2;
        entityPlayerMP3.playerNetServerHandler.sendPacket(new S2DPacketOpenWindow(a2.ping, "minecraft:villager", a4, a3.getInventoryStackLimit()));
        MerchantRecipeList a5 = iMerchant.getRecipes(entityPlayerMP3);
        if (a5 != null) {
            PacketBuffer a6 = new PacketBuffer(Unpooled.buffer());
            a6.writeInt(a2.ping);
            a5.writeToBuf(a6);
            a2.playerNetServerHandler.sendPacket(new S3FPacketCustomPayload("MC|TrList", a6));
        }
    }

    @Override
    public void setItemInUse(ItemStack a, int a2) {
        EntityPlayerMP a3;
        ItemStack itemStack = a;
        super.updateItemUse(itemStack, a2);
        if (itemStack != null && a.getItem() != null && a.getItem().getItemUseAction(a) == EnumAction.NONE) {
            EntityPlayerMP entityPlayerMP = a3;
            EntityPlayerMP entityPlayerMP2 = a3;
            a3.getServerForPlayer().getEntityTracker().func_151248_b(entityPlayerMP2, new S0BPacketAnimation(entityPlayerMP2, 3));
        }
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void addExperienceLevel(int n) {
        void a;
        EntityPlayerMP a2;
        super.removeExperienceLevel((int)a);
        a2.currentWindowId = -1;
    }

    @Override
    public void addChatComponentMessage(IChatComponent a) {
        EntityPlayerMP a2;
        a2.playerNetServerHandler.sendPacket(new S02PacketChat(a));
    }

    public long getLastActiveTime() {
        EntityPlayerMP a;
        return a.playerLastActiveTime;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void addStat(StatBase a, int a2) {
        if (a != null) {
            Iterator iterator;
            EntityPlayerMP a3;
            EntityPlayerMP entityPlayerMP = a3;
            a3.statsFile.increaseStat(entityPlayerMP, a, a2);
            Iterator iterator2 = iterator = entityPlayerMP.getWorldScoreboard().getObjectivesFromCriteria(a.func_150952_k()).iterator();
            while (iterator2.hasNext()) {
                void a4;
                ScoreObjective scoreObjective = (ScoreObjective)iterator.next();
                iterator2 = iterator;
                a3.getWorldScoreboard().getValueFromObjective(a3.getName(), (ScoreObjective)a4).decreaseScore(a2);
            }
            if (a3.statsFile.func_150879_e()) {
                a3.statsFile.func_150876_a(a3);
            }
        }
    }

    @Override
    public void openEditSign(TileEntitySign a) {
        EntityPlayerMP a2;
        EntityPlayerMP entityPlayerMP = a2;
        a.setPlayer(entityPlayerMP);
        entityPlayerMP.playerNetServerHandler.sendPacket(new S05PacketSpawnPosition(a.getPos()));
    }

    public void addSelfToInternalCraftingInventory() {
        EntityPlayerMP a;
        EntityPlayerMP entityPlayerMP = a;
        entityPlayerMP.playerNetServerHandler.sendPacket(new S2EPacketCloseWindow(a.inventoryContainer.dragMode));
        entityPlayerMP.getNextWindowId();
    }

    @Override
    public void addChatMessage(IChatComponent a) {
        EntityPlayerMP a2;
        a2.playerNetServerHandler.sendPacket(new S02PacketChat(a));
    }

    @Override
    public void sendEnterCombat() {
        EntityPlayerMP a;
        EntityPlayerMP entityPlayerMP = a;
        String a2 = entityPlayerMP.worldObj.getBiomeGenForCoords((BlockPos)new BlockPos((int)MathHelper.floor_double((double)a.mcServer), (int)0, (int)MathHelper.floor_double((double)a.loadedChunks))).biomeName;
        JsonSerializableSet a3 = (JsonSerializableSet)entityPlayerMP.getStatFile().func_150870_b(AchievementList.ghast);
        if (a3 == null) {
            a3 = (JsonSerializableSet)a.getStatFile().func_150872_a(AchievementList.ghast, new JsonSerializableSet());
        }
        a3.add(a2);
        if (a.getStatFile().canUnlockAchievement(AchievementList.ghast) && a3.size() >= BiomeGenBase.explorationBiomesList.size()) {
            HashSet hashSet;
            block5: {
                HashSet a4 = Sets.newHashSet((Iterable)BiomeGenBase.explorationBiomesList);
                Iterator iterator = a3.iterator();
                while (iterator.hasNext()) {
                    String a5 = (String)iterator.next();
                    Iterator a6 = a4.iterator();
                    while (a6.hasNext()) {
                        if (!((BiomeGenBase)a6.next()).biomeName.equals(a5)) continue;
                        a6.remove();
                    }
                    if (!a4.isEmpty()) continue;
                    hashSet = a4;
                    break block5;
                }
                hashSet = a4;
            }
            if (hashSet.isEmpty()) {
                a.triggerAchievement(AchievementList.ghast);
            }
        }
    }

    @Override
    public void displayGui(IInteractionObject iInteractionObject) {
        EntityPlayerMP a;
        EntityPlayerMP entityPlayerMP = this;
        this.updateHeldItem();
        entityPlayerMP.playerNetServerHandler.sendPacket(new S2DPacketOpenWindow(this.ping, iInteractionObject.getGuiID(), iInteractionObject.getDisplayName()));
        entityPlayerMP.inventoryContainer = iInteractionObject.createContainer(entityPlayerMP.inventory, this);
        EntityPlayerMP entityPlayerMP2 = a;
        entityPlayerMP.inventoryContainer.dragMode = entityPlayerMP2.ping;
        entityPlayerMP2.inventoryContainer.onCraftGuiOpened(a);
    }

    /*
     * WARNING - void declaration
     */
    public EntityPlayerMP(MinecraftServer minecraftServer, WorldServer worldServer, GameProfile gameProfile, ItemInWorldManager itemInWorldManager) {
        void a;
        void a2;
        void a3;
        EntityPlayerMP a4;
        WorldServer worldServer2 = worldServer;
        EntityPlayerMP entityPlayerMP = a4;
        EntityPlayerMP entityPlayerMP2 = a4;
        EntityPlayerMP entityPlayerMP3 = a4;
        EntityPlayerMP entityPlayerMP4 = a4;
        EntityPlayerMP entityPlayerMP5 = a4;
        super((World)a3, (GameProfile)a2);
        a4.translator = "en_US";
        entityPlayerMP5.loadedChunks = Lists.newLinkedList();
        entityPlayerMP5.destroyedItemsNetCache = Lists.newLinkedList();
        entityPlayerMP5.combinedHealth = Float.MIN_VALUE;
        entityPlayerMP4.lastHealth = -1.0E8f;
        entityPlayerMP4.lastExperience = -99999999;
        entityPlayerMP3.wasHungry = true;
        entityPlayerMP3.currentWindowId = -99999999;
        entityPlayerMP2.respawnInvulnerabilityTicks = 60;
        entityPlayerMP2.playerConqueredTheEnd = true;
        entityPlayerMP2.playerLastActiveTime = System.currentTimeMillis();
        entityPlayerMP.spectatingEntity = null;
        itemInWorldManager.thisPlayerMP = a4;
        entityPlayerMP.theItemInWorldManager = itemInWorldManager;
        BlockPos a5 = worldServer2.getSpawnPoint();
        if (!worldServer2.provider.doesWaterVaporize() && a3.getWorldInfo().getGameType() != WorldSettings$GameType.ADVENTURE) {
            int a6 = Math.max(5, a.aw() - 6);
            int a7 = MathHelper.floor_double(a3.getWorldBorder().getClosestDistance(a5.getY(), a5.getZ()));
            if (a7 < a6) {
                a6 = a7;
            }
            if (a7 <= 1) {
                a6 = 1;
            }
            a5 = a3.getTopSolidOrLiquidBlock(a5.add(a4.lastXPSound.nextInt(a6 * 2) - a6, 0, a4.lastXPSound.nextInt(a6 * 2) - a6));
        }
        EntityPlayerMP entityPlayerMP6 = a4;
        a4.mcServer = a;
        entityPlayerMP6.statsFile = a4.mcServer.ap().getPlayerStatsFile(a4);
        entityPlayerMP6.theInventoryEnderChest = 0.0f;
        a4.moveToBlockPosAndAngles(a5, 0.0f, 0.0f);
        void v7 = a3;
        while (true) {
            EntityPlayerMP entityPlayerMP7 = a4;
            if (v7.getEntitiesWithinAABBExcludingEntity(entityPlayerMP7, entityPlayerMP7.getEntityBoundingBox()).isEmpty() || !(a4.chatVisibility < 255.0)) break;
            v7 = a3;
            EntityPlayerMP entityPlayerMP8 = a4;
            entityPlayerMP8.setPosition((double)a4.mcServer, (double)(entityPlayerMP8.chatVisibility + 1.0), (double)a4.loadedChunks);
        }
    }

    public boolean canPlayersAttack() {
        EntityPlayerMP a;
        if (a.theItemInWorldManager.getGameType() == WorldSettings$GameType.SPECTATOR) {
            return true;
        }
        return false;
    }

    @Override
    public void setGameType(WorldSettings$GameType a) {
        EntityPlayerMP entityPlayerMP;
        EntityPlayerMP a2;
        EntityPlayerMP entityPlayerMP2 = a2;
        WorldSettings$GameType worldSettings$GameType = a;
        entityPlayerMP2.theItemInWorldManager.initializeGameType(worldSettings$GameType);
        entityPlayerMP2.playerNetServerHandler.sendPacket(new S2BPacketChangeGameState(3, a.getID()));
        if (worldSettings$GameType == WorldSettings$GameType.SPECTATOR) {
            a2.onEnchantmentCritical(null);
            entityPlayerMP = a2;
        } else {
            EntityPlayerMP entityPlayerMP3 = a2;
            entityPlayerMP = entityPlayerMP3;
            entityPlayerMP3.removeEntity(entityPlayerMP3);
        }
        entityPlayerMP.onUpdateEntity();
        a2.updateArmSwingProgress();
    }

    public void setEntityActionState(float a, float a2, boolean a3, boolean a4) {
        EntityPlayerMP a5;
        if (a5.arrowHitTimer != null) {
            if (a >= -1.0f && a <= 1.0f) {
                a5.chasingPosX = a;
            }
            if (a2 >= -1.0f && a2 <= 1.0f) {
                a5.statsFile = (StatisticsFile)a2;
            }
            a5.isJumping = a3;
            a5.setSilent(a4);
        }
    }

    public void onCriticalHit(Entity a) {
        EntityPlayerMP a2;
        if (a instanceof EntityPlayer) {
            int[] nArray = new int[1];
            nArray[0] = a.getPortalCooldown();
            a2.playerNetServerHandler.sendPacket(new S13PacketDestroyEntities(nArray));
            return;
        }
        a2.destroyedItemsNetCache.add(a.getPortalCooldown());
    }

    /*
     * WARNING - void declaration
     */
    public void handleClientSettings(C15PacketClientSettings c15PacketClientSettings) {
        EntityPlayerMP a;
        void a2;
        void v0 = a2;
        a.translator = v0.getLang();
        a.chatVisibility = v0.getChatVisibility();
        a.playerConqueredTheEnd = c15PacketClientSettings.isColorsEnabled();
        a.getDataWatcher().addObject(10, (byte)a2.getModelPartFlags());
    }

    @Override
    public void sendAllWindowProperties(Container a, IInventory a2) {
        int a3;
        int n = a3 = 0;
        while (n < a2.getSizeInventory()) {
            EntityPlayerMP a4;
            int n2 = a3++;
            a4.playerNetServerHandler.sendPacket(new S31PacketWindowProperty(a.dragMode, n2, a2.getField(n2)));
            n = a3;
        }
    }

    @Override
    public void func_175145_a(StatBase a) {
        if (a != null) {
            Iterator iterator;
            EntityPlayerMP a2;
            EntityPlayerMP entityPlayerMP = a2;
            a2.statsFile.unlockAchievement(entityPlayerMP, a, 0);
            Iterator iterator2 = iterator = entityPlayerMP.getWorldScoreboard().getObjectivesFromCriteria(a.func_150952_k()).iterator();
            while (iterator2.hasNext()) {
                ScoreObjective a3 = (ScoreObjective)iterator.next();
                iterator2 = iterator;
                a2.getWorldScoreboard().getValueFromObjective(a2.getName(), a3).setScorePoints(0);
            }
            if (a2.statsFile.func_150879_e()) {
                a2.statsFile.func_150876_a(a2);
            }
        }
    }

    @Override
    public boolean isSpectatedByPlayer(EntityPlayerMP a) {
        EntityPlayerMP a2;
        if (a.canPlayersAttack()) {
            if (a2.getSpectatingEntity() == a2) {
                return true;
            }
            return false;
        }
        if (a2.canPlayersAttack()) {
            return false;
        }
        return super.isSpectatedByPlayer(a);
    }

    @Override
    public boolean attackEntityFrom(DamageSource a, float a2) {
        EntityPlayerMP a3;
        if (a3.isEntityInvulnerable(a)) {
            return false;
        }
        boolean a4 = a3.mcServer.v() && a3.isSpectator() && "fall".equals(a.damageType);
        if (!a4 && a3.respawnInvulnerabilityTicks > 0 && a != DamageSource.inWall) {
            return false;
        }
        if (a instanceof EntityDamageSource) {
            Entity a5 = a.getSourceOfDamage();
            if (a5 instanceof EntityPlayer && !a3.canAttackPlayer((EntityPlayer)a5)) {
                return false;
            }
            if (a5 instanceof EntityArrow) {
                EntityArrow a6 = (EntityArrow)a5;
                if (a6.shootingEntity instanceof EntityPlayer && !a3.canAttackPlayer((EntityPlayer)a6.shootingEntity)) {
                    return false;
                }
            }
        }
        return super.attackEntityFrom(a, a2);
    }

    @Override
    public void sendEndCombat() {
        EntityPlayerMP a;
        if (a.itemInUse != null) {
            a.itemInUse.copyLocationAndAnglesFrom(a);
        }
        if (a.playerNetServerHandler != false) {
            a.wakeUpPlayer(true, false, false);
        }
    }

    @Override
    public void onUpdate() {
        EntityPlayerMP a;
        EntityPlayerMP entityPlayerMP = a;
        entityPlayerMP.playerNetServerHandler.sendPacket(new S19PacketEntityStatus(a, 9));
        super.onLivingUpdate();
    }

    @Override
    public void wakeUpPlayer(boolean a, boolean a2, boolean a3) {
        EntityPlayerMP a4;
        if (a4.canTriggerWalking()) {
            EntityPlayerMP entityPlayerMP = a4;
            EntityPlayerMP entityPlayerMP2 = a4;
            a4.getServerForPlayer().getEntityTracker().func_151248_b(entityPlayerMP2, new S0BPacketAnimation(entityPlayerMP2, 2));
        }
        EntityPlayerMP entityPlayerMP = a4;
        super.wakeUpPlayer(a, a2, a3);
        if (entityPlayerMP.playerNetServerHandler != null) {
            EntityPlayerMP entityPlayerMP3 = a4;
            EntityPlayerMP entityPlayerMP4 = a4;
            entityPlayerMP3.playerNetServerHandler.setPlayerLocation((double)entityPlayerMP3.mcServer, (double)a4.chatVisibility, (double)a4.loadedChunks, entityPlayerMP4.experienceTotal, entityPlayerMP4.isJumping);
        }
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public EntityPlayer$EnumStatus trySleep(BlockPos a) {
        EntityPlayerMP a2;
        EntityPlayer$EnumStatus a3 = super.trySleep(a);
        if (a3 == EntityPlayer$EnumStatus.TOO_FAR_AWAY) {
            void a4;
            S0APacketUseBed s0APacketUseBed = new S0APacketUseBed(a2, a);
            EntityPlayerMP entityPlayerMP = a2;
            EntityPlayerMP entityPlayerMP2 = a2;
            entityPlayerMP.getServerForPlayer().getEntityTracker().sendToAllTrackingEntity(entityPlayerMP2, (Packet)a4);
            EntityPlayerMP entityPlayerMP3 = a2;
            entityPlayerMP.playerNetServerHandler.setPlayerLocation((double)a2.mcServer, (double)a2.chatVisibility, (double)a2.loadedChunks, entityPlayerMP3.experienceTotal, entityPlayerMP3.isJumping);
            entityPlayerMP2.playerNetServerHandler.sendPacket((Packet)a4);
        }
        return a3;
    }

    @Override
    public boolean canCommandSenderUseCommand(int a, String a2) {
        EntityPlayerMP a3;
        if ("seed".equals(a2) && !a3.mcServer.v()) {
            return true;
        }
        if (!("tell".equals(a2) || "help".equals(a2) || "me".equals(a2) || "trigger".equals(a2))) {
            if (a3.mcServer.ap().canSendCommands(a3.getGameProfile())) {
                UserListOpsEntry a4 = (UserListOpsEntry)a3.mcServer.ap().getOppedPlayers().getEntry(a3.getGameProfile());
                if (a4 != null) {
                    if (a4.getPermissionLevel() >= a) {
                        return true;
                    }
                    return false;
                }
                if (a3.mcServer.an() >= a) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public void onUpdateEntity() {
        EntityPlayerMP a;
        if (a.playerNetServerHandler != null) {
            EntityPlayerMP entityPlayerMP = a;
            entityPlayerMP.playerNetServerHandler.sendPacket(new S39PacketPlayerAbilities((PlayerCapabilities)a.managedPosX));
            entityPlayerMP.mountEntityAndWakeUp();
        }
    }

    @Override
    public void updateFallState(double a, boolean a2, Block a3, BlockPos a4) {
    }

    public String getPlayerIP() {
        EntityPlayerMP a;
        String a2 = a.playerNetServerHandler.netManager.getRemoteAddress().toString();
        a2 = a2.substring(a2.indexOf("/") + 1);
        String string = a2;
        a2 = string.substring(0, string.indexOf(":"));
        return a2;
    }

    @Override
    public void onEnchantmentCritical(Entity a) {
        EntityPlayerMP a2;
        EntityPlayerMP entityPlayerMP = a2;
        Entity a3 = entityPlayerMP.arrowHitTimer;
        super.collideWithEntity(a);
        if (a != a3) {
            EntityPlayerMP entityPlayerMP2 = a2;
            EntityPlayerMP entityPlayerMP3 = a2;
            entityPlayerMP2.playerNetServerHandler.sendPacket(new S1BPacketEntityAttach(0, entityPlayerMP3, entityPlayerMP3.arrowHitTimer));
            EntityPlayerMP entityPlayerMP4 = a2;
            entityPlayerMP2.playerNetServerHandler.setPlayerLocation((double)a2.mcServer, (double)a2.chatVisibility, (double)a2.loadedChunks, entityPlayerMP4.experienceTotal, entityPlayerMP4.isJumping);
        }
    }

    public EntityPlayer$EnumChatVisibility getChatVisibility() {
        EntityPlayerMP a;
        return a.chatVisibility;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public void removeExperienceLevel(int a) {
        if (a.experience == 1) {
            if (a == 1) {
                v0 = a;
                a.triggerAchievement(AchievementList.diamonds);
                v0.worldObj.removeEntity(a);
                v0.isChangingQuantityOnly = true;
                v0.playerNetServerHandler.sendPacket(new S2BPacketChangeGameState(4, 0.0f));
                return;
            }
        }
        if (a.experience != 0) ** GOTO lbl-1000
        if (a == 1) {
            v1 = a;
            v1.triggerAchievement(AchievementList.theEnd);
            a = v1.mcServer.a(a).getSpawnCoordinate();
            if (a != null) {
                a.playerNetServerHandler.setPlayerLocation(a.getY(), a.getX(), a.getZ(), 0.0f, 0.0f);
            }
            a = 1;
            v2 = a;
        } else lbl-1000:
        // 2 sources

        {
            v3 = a;
            v2 = v3;
            v3.triggerAchievement(AchievementList.overpowered);
        }
        v2.mcServer.ap().transferPlayerToDimension(a, a);
        v4 = a;
        a.currentWindowId = -1;
        v4.lastHealth = -1.0f;
        v4.lastExperience = -1;
    }

    @Override
    public void displayGUIBook(ItemStack a) {
        if (a.getItem() == Items.spawn_egg) {
            EntityPlayerMP a2;
            a2.playerNetServerHandler.sendPacket(new S3FPacketCustomPayload("MC|BOpen", new PacketBuffer(Unpooled.buffer())));
        }
    }

    public WorldServer getServerForPlayer() {
        EntityPlayerMP a;
        return (WorldServer)a.worldObj;
    }

    public void updateBiomesExplored() {
        EntityPlayerMP a;
        EntityPlayerMP entityPlayerMP = a;
        super.addRandomDrop();
        entityPlayerMP.playerNetServerHandler.sendPacket(new S42PacketCombatEvent(a.getCombatTracker(), S42PacketCombatEvent$Event.ENTER_COMBAT));
    }

    @Override
    public boolean canAttackPlayer(EntityPlayer a) {
        EntityPlayerMP a2;
        if (!a2.isSpectator()) {
            return false;
        }
        return super.canAttackPlayer(a);
    }

    public void removeEntity(Entity a) {
        EntityPlayerMP a2;
        Entity a3 = a2.getSpectatingEntity();
        Entity entity = a2.spectatingEntity = a == null ? a2 : a;
        if (a3 != a2.spectatingEntity) {
            EntityPlayerMP entityPlayerMP = a2;
            entityPlayerMP.playerNetServerHandler.sendPacket(new S43PacketCamera(a2.spectatingEntity));
            EntityPlayerMP entityPlayerMP2 = a2;
            entityPlayerMP2.setPositionAndUpdate(entityPlayerMP.spectatingEntity.lastTickPosX, entityPlayerMP2.spectatingEntity.motionY, a2.spectatingEntity.posZ);
        }
    }

    public StatisticsFile getStatFile() {
        EntityPlayerMP a;
        return a.statsFile;
    }

    public void getNextWindowId() {
        EntityPlayerMP a;
        EntityPlayerMP entityPlayerMP = this;
        entityPlayerMP.inventoryContainer.onContainerClosed(a);
        a.inventoryContainer = entityPlayerMP.openContainer;
    }

    public void handleFalling(double a, boolean a2) {
        Block a3;
        int a4;
        int a5;
        EntityPlayerMP a6;
        EntityPlayerMP entityPlayerMP = a6;
        int a7 = MathHelper.floor_double((double)entityPlayerMP.mcServer);
        BlockPos a8 = new BlockPos(a7, a5 = MathHelper.floor_double((double)(entityPlayerMP.chatVisibility - (double)0.2f)), a4 = MathHelper.floor_double((double)entityPlayerMP.loadedChunks));
        Block a9 = entityPlayerMP.worldObj.getBlockState(a8).getBlock();
        if (a9.getMaterial() == Material.clay && ((a3 = a6.worldObj.getBlockState(a8.up()).getBlock()) instanceof BlockFence || a3 instanceof BlockWall || a3 instanceof BlockFenceGate)) {
            a8 = a8.up();
            a9 = a6.worldObj.getBlockState(a8).getBlock();
        }
        super.updateFallState(a, a2, a9, a8);
    }

    public Entity getSpectatingEntity() {
        EntityPlayerMP a;
        if (a.spectatingEntity == null) {
            return a;
        }
        return a.spectatingEntity;
    }

    public static void closeScreen() {
        logger = LogManager.getLogger();
    }

    public IChatComponent getTabListDisplayName() {
        return null;
    }

    @Override
    public void sendProgressBarUpdate(Container a, int a2, int a3) {
        EntityPlayerMP a4;
        a4.playerNetServerHandler.sendPacket(new S31PacketWindowProperty(a.dragMode, a2, a3));
    }

    private void updateHeldItem() {
        EntityPlayerMP a;
        a.ping = a.ping % 100 + 1;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void travelToDimension(int n) {
        void a;
        EntityPlayerMP a2;
        super.addExperience((int)a);
        a2.currentWindowId = -1;
    }

    public void closeContainer() {
        a.playerLastActiveTime = MinecraftServer.az();
    }

    @Override
    public void onNewPotionEffect(PotionEffect a) {
        EntityPlayerMP a2;
        EntityPlayerMP entityPlayerMP = a2;
        super.onNewPotionEffect(a);
        entityPlayerMP.playerNetServerHandler.sendPacket(new S1DPacketEntityEffect(a2.getPortalCooldown(), a));
    }

    public void mountEntityAndWakeUp() {
        EntityPlayerMP entityPlayerMP;
        EntityPlayerMP a;
        if (a.canPlayersAttack()) {
            EntityPlayerMP entityPlayerMP2 = a;
            entityPlayerMP = entityPlayerMP2;
            entityPlayerMP2.onEntityUpdate();
            entityPlayerMP2.setSneaking(true);
        } else {
            EntityPlayerMP entityPlayerMP3 = a;
            entityPlayerMP = entityPlayerMP3;
            super.collideWithNearbyEntities();
        }
        entityPlayerMP.getServerForPlayer().getEntityTracker().removePlayerFromTrackers(a);
    }

    @Override
    public void onDeath(DamageSource a) {
        Object a2;
        EntityPlayerMP entityPlayerMP;
        Object a3;
        EntityPlayerMP a4;
        block7: {
            block4: {
                block5: {
                    block6: {
                        if (!a4.worldObj.getGameRules().getBoolean("showDeathMessages")) break block4;
                        a3 = a4.getTeam();
                        if (a3 == null || ((Team)a3).getNameTagVisibility() == Team$EnumVisible.HIDE_FOR_OTHER_TEAMS) break block5;
                        if (((Team)a3).getNameTagVisibility() != Team$EnumVisible.ALWAYS) break block6;
                        EntityPlayerMP entityPlayerMP2 = a4;
                        entityPlayerMP = entityPlayerMP2;
                        a4.mcServer.ap().sendMessageToAllTeamMembers(entityPlayerMP2, entityPlayerMP2.getCombatTracker().getDeathMessage());
                        break block7;
                    }
                    if (((Team)a3).getNameTagVisibility() != Team$EnumVisible.HIDE_FOR_OWN_TEAM) break block4;
                    EntityPlayerMP entityPlayerMP3 = a4;
                    entityPlayerMP = entityPlayerMP3;
                    a4.mcServer.ap().sendMessageToTeamOrEvryPlayer(entityPlayerMP3, entityPlayerMP3.getCombatTracker().getDeathMessage());
                    break block7;
                }
                a4.mcServer.ap().sendChatMsg(a4.getCombatTracker().getDeathMessage());
            }
            entityPlayerMP = a4;
        }
        if (!entityPlayerMP.worldObj.getGameRules().getBoolean("keepInventory")) {
            a4.inventory.clear();
        }
        Object object = a3 = a4.worldObj.getScoreboard().getObjectivesFromCriteria(IScoreObjectiveCriteria.playerKillCount).iterator();
        while (object.hasNext()) {
            a2 = (ScoreObjective)a3.next();
            object = a3;
            a4.getWorldScoreboard().getValueFromObjective(a4.getName(), (ScoreObjective)a2).func_96648_a();
        }
        a3 = a4.getAITarget();
        if (a3 != null) {
            a2 = (EntityList$EntityEggInfo)EntityList.classToIDMapping.get(EntityList.getEntityID((Entity)a3));
            if (a2 != null) {
                a4.triggerAchievement(((EntityList$EntityEggInfo)a2).field_151513_e);
            }
            EntityPlayerMP entityPlayerMP4 = a4;
            ((Entity)a3).addToPlayerScore(entityPlayerMP4, (int)entityPlayerMP4.translator);
        }
        EntityPlayerMP entityPlayerMP5 = a4;
        entityPlayerMP5.triggerAchievement(StatList.field_181735_S);
        entityPlayerMP5.func_175145_a(StatList.field_181731_O);
        entityPlayerMP5.getCombatTracker().func_94545_a();
    }

    public void sendContainerToPlayer(Container a) {
        EntityPlayerMP a2;
        Container container = a;
        a2.updateCraftingInventory(container, container.getInventory());
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void setPlayerHealthUpdated() {
        Object a;
        Object a2;
        EntityPlayerMP a3;
        try {
            block15: {
                block14: {
                    EntityPlayerMP entityPlayerMP;
                    boolean bl;
                    int a4;
                    super.stopUsingItem();
                    int n = a4 = 0;
                    while (n < a3.inventory.getHotbarSize()) {
                        a2 = a3.inventory.removeStackFromSlot(a4);
                        if (a2 != null && ((ItemStack)a2).getItem().shouldRotateAroundWhenRendering() && (a = ((ItemMapBase)((ItemStack)a2).getItem()).createMapDataPacket((ItemStack)a2, a3.worldObj, a3)) != null) {
                            a3.playerNetServerHandler.sendPacket((Packet)a);
                        }
                        n = ++a4;
                    }
                    if (a3.getSoundPitch() != a3.lastHealth) break block14;
                    EntityPlayerMP entityPlayerMP2 = a3;
                    if (entityPlayerMP2.lastExperience != entityPlayerMP2.foodStats.getPrevFoodLevel()) break block14;
                    if (a3.foodStats.getSaturationLevel() == 0.0f) {
                        bl = true;
                        entityPlayerMP = a3;
                    } else {
                        bl = false;
                        entityPlayerMP = a3;
                    }
                    if (bl == entityPlayerMP.wasHungry) break block15;
                }
                EntityPlayerMP entityPlayerMP = a3;
                entityPlayerMP.playerNetServerHandler.sendPacket(new S06PacketUpdateHealth(a3.getSoundPitch(), a3.foodStats.getPrevFoodLevel(), a3.foodStats.getSaturationLevel()));
                entityPlayerMP.lastHealth = entityPlayerMP.getSoundPitch();
                entityPlayerMP.lastExperience = entityPlayerMP.foodStats.getPrevFoodLevel();
                entityPlayerMP.wasHungry = entityPlayerMP.foodStats.getSaturationLevel() == 0.0f;
            }
            if (a3.getSoundPitch() + a3.getEyeHeight() != a3.combinedHealth) {
                Iterator a4;
                EntityPlayerMP entityPlayerMP = a3;
                a3.combinedHealth = a3.getSoundPitch() + entityPlayerMP.getEyeHeight();
                Iterator iterator = a4 = entityPlayerMP.getWorldScoreboard().getObjectivesFromCriteria(IScoreObjectiveCriteria.DUMMY).iterator();
                while (iterator.hasNext()) {
                    a2 = (ScoreObjective)a4.next();
                    EntityPlayer[] entityPlayerArray = new EntityPlayer[1];
                    entityPlayerArray[0] = a3;
                    a3.getWorldScoreboard().getValueFromObjective(a3.getName(), (ScoreObjective)a2).func_96651_a(Arrays.asList(entityPlayerArray));
                    iterator = a4;
                }
            }
            EntityPlayerMP entityPlayerMP = a3;
            if (entityPlayerMP.experienceTotal != entityPlayerMP.currentWindowId) {
                EntityPlayerMP entityPlayerMP3 = a3;
                entityPlayerMP3.currentWindowId = entityPlayerMP3.experienceTotal;
                EntityPlayerMP entityPlayerMP4 = a3;
                entityPlayerMP3.playerNetServerHandler.sendPacket(new S1FPacketSetExperience(entityPlayerMP4.renderOffsetZ, entityPlayerMP4.experienceTotal, a3.flyToggleTimer));
            }
            if (a3.managedPosX % 20 * 5 != false) return;
            if (a3.getStatFile().hasAchievementUnlocked(AchievementList.ghast)) return;
            a3.sendEnterCombat();
            return;
        }
        catch (Throwable a5) {
            a2 = CrashReport.makeCrashReport(a5, "Ticking player");
            a = ((CrashReport)a2).makeCategory("Player being ticked");
            a3.addEntityCrashInfo((CrashReportCategory)a);
            throw new ReportedException((CrashReport)a2);
        }
    }

    @Override
    public void displayGUIChest(IInventory a) {
        EntityPlayerMP entityPlayerMP;
        ILockableContainer a2;
        EntityPlayerMP a3;
        EntityPlayerMP entityPlayerMP2 = a3;
        if (entityPlayerMP2.inventoryContainer != entityPlayerMP2.openContainer) {
            a3.addSelfToInternalCraftingInventory();
        }
        if (a instanceof ILockableContainer && (a2 = (ILockableContainer)a).isLocked() && !a3.canOpen(a2.getLockCode()) && !a3.canPlayersAttack()) {
            Object[] objectArray = new Object[1];
            objectArray[0] = a.getDisplayName();
            a3.playerNetServerHandler.sendPacket(new S02PacketChat(new ChatComponentTranslation("container.isLocked", objectArray), 2));
            a3.playerNetServerHandler.sendPacket(new S29PacketSoundEffect("random.door_close", (double)a3.mcServer, (double)a3.chatVisibility, (double)a3.loadedChunks, 1.0f, 1.0f));
            return;
        }
        a3.updateHeldItem();
        if (a instanceof IInteractionObject) {
            a3.playerNetServerHandler.sendPacket(new S2DPacketOpenWindow(a3.ping, ((IInteractionObject)((Object)a)).getGuiID(), a.getDisplayName(), a.getInventoryStackLimit()));
            a3.inventoryContainer = ((IInteractionObject)((Object)a)).createContainer(a3.inventory, a3);
            entityPlayerMP = a3;
        } else {
            EntityPlayerMP entityPlayerMP3 = a3;
            entityPlayerMP = entityPlayerMP3;
            entityPlayerMP3.playerNetServerHandler.sendPacket(new S2DPacketOpenWindow(a3.ping, "minecraft:container", a.getDisplayName(), a.getInventoryStackLimit()));
            EntityPlayerMP entityPlayerMP4 = a3;
            a3.inventoryContainer = new ContainerChest(a3.inventory, a, a3);
        }
        entityPlayerMP.inventoryContainer.dragMode = a3.ping;
        a3.inventoryContainer.onCraftGuiOpened(a3);
    }

    @Override
    public void onItemUseFinish() {
        EntityPlayerMP a;
        a.inventoryContainer.onCraftGuiOpened(a);
    }

    public void setSpectatingEntity(Entity a) {
        EntityPlayerMP a2;
        if (a2.theItemInWorldManager.getGameType() == WorldSettings$GameType.SPECTATOR) {
            a2.removeEntity(a);
            return;
        }
        super.attackTargetEntityWithCurrentItem(a);
    }

    @Override
    public void sendPlayerAbilities() {
        EntityPlayerMP a;
        EntityPlayerMP entityPlayerMP = a;
        super.onLivingUpdate();
        entityPlayerMP.playerNetServerHandler.sendPacket(new S42PacketCombatEvent(a.getCombatTracker(), S42PacketCombatEvent$Event.ENTITY_DIED));
    }

    @Override
    public void setPositionAndUpdate(double a, double a2, double a3) {
        EntityPlayerMP a4;
        EntityPlayerMP entityPlayerMP = a4;
        a4.playerNetServerHandler.setPlayerLocation(a, a2, a3, entityPlayerMP.experienceTotal, entityPlayerMP.isJumping);
    }

    public void markPlayerActive() {
        a.lastHealth = -1.0E8f;
    }

    @Override
    public void updatePotionMetadata() {
        Entity a;
        Object a2;
        Object a3;
        EntityPlayerMP a4;
        EntityPlayerMP entityPlayerMP = a4;
        entityPlayerMP.theItemInWorldManager.cancelDestroyingBlock();
        --entityPlayerMP.respawnInvulnerabilityTicks;
        if (entityPlayerMP.openContainer > 0) {
            --a4.openContainer;
        }
        EntityPlayerMP entityPlayerMP2 = a4;
        entityPlayerMP2.inventoryContainer.resetDrag();
        if (!entityPlayerMP2.worldObj.scheduledUpdatesAreImmediate && !a4.inventoryContainer.getCanCraft(a4)) {
            EntityPlayerMP entityPlayerMP3 = a4;
            entityPlayerMP3.addSelfToInternalCraftingInventory();
            entityPlayerMP3.inventoryContainer = entityPlayerMP3.openContainer;
        }
        EntityPlayerMP entityPlayerMP4 = a4;
        while (!entityPlayerMP4.destroyedItemsNetCache.isEmpty()) {
            EntityPlayerMP entityPlayerMP5 = a4;
            int a5 = Math.min(entityPlayerMP5.destroyedItemsNetCache.size(), Integer.MAX_VALUE);
            a3 = new int[a5];
            a2 = entityPlayerMP5.destroyedItemsNetCache.iterator();
            int a6 = 0;
            Object object = a2;
            while (object.hasNext() && a6 < a5) {
                a3[a6++] = (Integer)a2.next();
                Object object2 = a2;
                object = object2;
                object2.remove();
            }
            EntityPlayerMP entityPlayerMP6 = a4;
            entityPlayerMP4 = entityPlayerMP6;
            entityPlayerMP6.playerNetServerHandler.sendPacket(new S13PacketDestroyEntities((int[])a3));
        }
        if (!a4.loadedChunks.isEmpty()) {
            Object a7;
            ArrayList a8 = Lists.newArrayList();
            a3 = a4.loadedChunks.iterator();
            a2 = Lists.newArrayList();
            while (a3.hasNext()) {
                if (a8.size() >= 10) break;
                ChunkCoordIntPair a9 = (ChunkCoordIntPair)a3.next();
                if (a9 != null) {
                    if (!a4.worldObj.isWater(new BlockPos(a9.chunkXPos << 4, 0, a9.chunkZPos << 4))) continue;
                    ChunkCoordIntPair chunkCoordIntPair = a9;
                    a7 = a4.worldObj.getChunkFromChunkCoords(chunkCoordIntPair.chunkXPos, chunkCoordIntPair.chunkZPos);
                    if (!((Chunk)a7).isLoaded()) continue;
                    a8.add(a7);
                    a2.addAll(((WorldServer)a4.worldObj).getTileEntitiesIn(a9.chunkXPos * 16, 0, a9.chunkZPos * 16, a9.chunkXPos * 16 + 16, 256, a9.chunkZPos * 16 + 16));
                    a3.remove();
                    continue;
                }
                a3.remove();
            }
            if (!a8.isEmpty()) {
                Iterator iterator;
                Object object;
                if (a8.size() == 1) {
                    a4.playerNetServerHandler.sendPacket(new S21PacketChunkData((Chunk)a8.get(0), true, 65535));
                    object = a2;
                } else {
                    a4.playerNetServerHandler.sendPacket(new S26PacketMapChunkBulk(a8));
                    object = a2;
                }
                Iterator iterator2 = iterator = object.iterator();
                while (iterator2.hasNext()) {
                    a7 = (TileEntity)iterator.next();
                    iterator2 = iterator;
                    a4.sendTileEntityUpdate((TileEntity)a7);
                }
                iterator = a8.iterator();
                Iterator iterator3 = iterator;
                while (iterator3.hasNext()) {
                    a7 = (Chunk)iterator.next();
                    iterator3 = iterator;
                    a4.getServerForPlayer().getEntityTracker().func_85172_a(a4, (Chunk)a7);
                }
            }
        }
        if ((a = a4.getSpectatingEntity()) != a4) {
            EntityPlayerMP entityPlayerMP7 = a4;
            if (!a.doesEntityNotTriggerPressurePlate()) {
                entityPlayerMP7.removeEntity(a4);
                return;
            }
            Entity entity = a;
            entityPlayerMP7.setPositionAndRotation(a.lastTickPosX, a.motionY, a.posZ, entity.prevDistanceWalkedModified, entity.stepHeight);
            EntityPlayerMP entityPlayerMP8 = a4;
            a4.mcServer.ap().playerLoggedIn(entityPlayerMP8);
            if (entityPlayerMP8.isSilent()) {
                EntityPlayerMP entityPlayerMP9 = a4;
                entityPlayerMP9.removeEntity(entityPlayerMP9);
            }
        }
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void clonePlayer(EntityPlayer entityPlayer, boolean bl) {
        void a;
        void a2;
        EntityPlayerMP a3;
        super.clonePlayer((EntityPlayer)a2, (boolean)a);
        a3.currentWindowId = -1;
        a3.lastHealth = -1.0f;
        a3.lastExperience = -1;
        a3.destroyedItemsNetCache.addAll(((EntityPlayerMP)a2).destroyedItemsNetCache);
    }

    @Override
    public void onItemPickup(Entity a, int a2) {
        EntityPlayerMP a3;
        EntityPlayerMP entityPlayerMP = a3;
        super.onItemPickup(a, a2);
        entityPlayerMP.inventoryContainer.resetDrag();
    }

    @Override
    public void attackTargetEntityWithCurrentItem(Entity a) {
        EntityPlayerMP a2;
        a2.getServerForPlayer().getEntityTracker().func_151248_b(a2, new S0BPacketAnimation(a, 5));
    }

    @Override
    public void displayGUIHorse(EntityHorse a, IInventory a2) {
        EntityPlayerMP a3;
        EntityPlayerMP entityPlayerMP = a3;
        if (entityPlayerMP.inventoryContainer != entityPlayerMP.openContainer) {
            a3.addSelfToInternalCraftingInventory();
        }
        EntityPlayerMP entityPlayerMP2 = a3;
        entityPlayerMP2.updateHeldItem();
        entityPlayerMP2.playerNetServerHandler.sendPacket(new S2DPacketOpenWindow(a3.ping, "EntityHorse", a2.getDisplayName(), a2.getInventoryStackLimit(), a.getPortalCooldown()));
        EntityPlayerMP entityPlayerMP3 = a3;
        a3.inventoryContainer = new ContainerHorseInventory(a3.inventory, a2, a, a3);
        entityPlayerMP2.inventoryContainer.dragMode = a3.ping;
        entityPlayerMP2.inventoryContainer.onCraftGuiOpened(a3);
    }

    @Override
    public void onChangedPotionEffect(PotionEffect a, boolean a2) {
        EntityPlayerMP a3;
        EntityPlayerMP entityPlayerMP = a3;
        super.onChangedPotionEffect(a, a2);
        entityPlayerMP.playerNetServerHandler.sendPacket(new S1DPacketEntityEffect(a3.getPortalCooldown(), a));
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void readEntityFromNBT(NBTTagCompound nBTTagCompound) {
        EntityPlayerMP a;
        void a2;
        void v0 = a2;
        super.writeEntityToNBT((NBTTagCompound)v0);
        v0.setInteger("playerGameType", a.theItemInWorldManager.getGameType().getID());
    }

    public void loadResourcePack(String a, String a2) {
        EntityPlayerMP a3;
        a3.playerNetServerHandler.sendPacket(new S48PacketResourcePackSend(a, a2));
    }

    @Override
    private boolean isSpectator() {
        EntityPlayerMP a;
        return a.mcServer.ak();
    }

    @Override
    public void updateCraftingInventory(Container a, List a2) {
        EntityPlayerMP a3;
        EntityPlayerMP entityPlayerMP = a3;
        entityPlayerMP.playerNetServerHandler.sendPacket(new S30PacketWindowItems(a.dragMode, a2));
        entityPlayerMP.playerNetServerHandler.sendPacket(new S2FPacketSetSlot(-1, -1, a3.inventory.getCurrentItem()));
    }

    /*
     * Exception decompiling
     */
    static {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * java.lang.IllegalStateException: Invisible function parameters on a non-constructor (or reads of uninitialised local variables).
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.assignSSAIdentifiers(Op02WithProcessedDataAndRefs.java:1631)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.discoverStorageLiveness(Op02WithProcessedDataAndRefs.java:1871)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:461)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    @Override
    public void onFinishedPotionEffect(PotionEffect a) {
        EntityPlayerMP a2;
        EntityPlayerMP entityPlayerMP = a2;
        super.addPotionEffect(a);
        entityPlayerMP.playerNetServerHandler.sendPacket(new S1EPacketRemoveEntityEffect(a2.getPortalCooldown(), a));
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writeEntityToNBT(NBTTagCompound nBTTagCompound) {
        EntityPlayerMP a;
        void a2;
        void v0 = a2;
        super.readEntityFromNBT((NBTTagCompound)v0);
        if (v0.hasKey("playerGameType", 99)) {
            if (MinecraftServer.N().u_()) {
                a.theItemInWorldManager.initializeGameType(MinecraftServer.N().m());
                return;
            }
            a.theItemInWorldManager.initializeGameType(WorldSettings$GameType.getByID(a2.getInteger("playerGameType")));
        }
    }

    @Override
    public void sendSlotContents(Container a, int a2, ItemStack a3) {
        EntityPlayerMP a4;
        if (!(a.getSlot(a2) instanceof SlotCrafting) && !a4.chatColours) {
            a4.playerNetServerHandler.sendPacket(new S2FPacketSetSlot(a.dragMode, a2, a3));
        }
    }
}

