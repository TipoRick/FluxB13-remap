/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 *  com.google.common.util.concurrent.FutureCallback
 *  com.google.common.util.concurrent.Futures
 *  com.google.common.util.concurrent.ListenableFuture
 *  com.mojang.authlib.GameProfile
 *  io.netty.buffer.Unpooled
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.minecraft.client.network;

import com.google.common.collect.Maps;
import com.google.common.util.concurrent.FutureCallback;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.mojang.authlib.GameProfile;
import io.netty.buffer.Unpooled;
import java.io.File;
import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.UUID;
import net.minecraft.block.Block;
import net.minecraft.client.ClientBrandRetriever;
import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.GuardianSound;
import net.minecraft.client.entity.EntityOtherPlayerMP;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.GuiChat;
import net.minecraft.client.gui.GuiDisconnected;
import net.minecraft.client.gui.GuiDownloadTerrain;
import net.minecraft.client.gui.GuiMainMenu;
import net.minecraft.client.gui.GuiMerchant;
import net.minecraft.client.gui.GuiMultiplayer;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiScreenBook;
import net.minecraft.client.gui.GuiScreenDemo;
import net.minecraft.client.gui.GuiScreenRealmsProxy;
import net.minecraft.client.gui.GuiWinGame;
import net.minecraft.client.gui.IProgressMeter;
import net.minecraft.client.gui.inventory.GuiContainerCreative;
import net.minecraft.client.multiplayer.PlayerControllerMP;
import net.minecraft.client.multiplayer.ServerData$ServerResourceMode;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.network.NetHandlerPlayClient$1;
import net.minecraft.client.network.NetHandlerPlayClient$2;
import net.minecraft.client.network.NetHandlerPlayClient$3;
import net.minecraft.client.network.NetHandlerPlayClient$4;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.client.particle.EntityPickupFX;
import net.minecraft.client.player.inventory.ContainerLocalMenu;
import net.minecraft.client.player.inventory.LocalBlockIntercommunication;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.resources.data.LanguageMetadataSection;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.client.stream.Metadata;
import net.minecraft.client.stream.MetadataAchievement;
import net.minecraft.client.stream.MetadataCombat;
import net.minecraft.client.stream.MetadataPlayerDeath;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLeashKnot;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.IMerchant;
import net.minecraft.entity.NpcMerchant;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.entity.ai.attributes.BaseAttributeMap;
import net.minecraft.entity.ai.attributes.IAttributeInstance;
import net.minecraft.entity.ai.attributes.RangedAttribute;
import net.minecraft.entity.effect.EntityLightningBolt;
import net.minecraft.entity.item.EntityArmorStand;
import net.minecraft.entity.item.EntityBoat;
import net.minecraft.entity.item.EntityEnderCrystal;
import net.minecraft.entity.item.EntityEnderEye;
import net.minecraft.entity.item.EntityEnderPearl;
import net.minecraft.entity.item.EntityExpBottle;
import net.minecraft.entity.item.EntityFallingBlock;
import net.minecraft.entity.item.EntityFireworkRocket;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.item.EntityItemFrame;
import net.minecraft.entity.item.EntityMinecart;
import net.minecraft.entity.item.EntityMinecart$EnumMinecartType;
import net.minecraft.entity.item.EntityPainting;
import net.minecraft.entity.item.EntityTNTPrimed;
import net.minecraft.entity.item.EntityXPOrb;
import net.minecraft.entity.monster.EntityGuardian;
import net.minecraft.entity.passive.EntityHorse;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.entity.projectile.EntityEgg;
import net.minecraft.entity.projectile.EntityFishHook;
import net.minecraft.entity.projectile.EntityLargeFireball;
import net.minecraft.entity.projectile.EntityPotion;
import net.minecraft.entity.projectile.EntitySmallFireball;
import net.minecraft.entity.projectile.EntitySnowball;
import net.minecraft.entity.projectile.EntityWitherSkull;
import net.minecraft.init.Items;
import net.minecraft.inventory.AnimalChest;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.InventoryBasic;
import net.minecraft.item.Item;
import net.minecraft.item.ItemMap;
import net.minecraft.item.ItemStack;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.PacketThreadUtil;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.network.play.client.C00PacketKeepAlive;
import net.minecraft.network.play.client.C03PacketPlayer$C06PacketPlayerPosLook;
import net.minecraft.network.play.client.C0FPacketConfirmTransaction;
import net.minecraft.network.play.client.C17PacketCustomPayload;
import net.minecraft.network.play.client.C19PacketResourcePackStatus;
import net.minecraft.network.play.client.C19PacketResourcePackStatus$Action;
import net.minecraft.network.play.server.S00PacketKeepAlive;
import net.minecraft.network.play.server.S01PacketJoinGame;
import net.minecraft.network.play.server.S02PacketChat;
import net.minecraft.network.play.server.S03PacketTimeUpdate;
import net.minecraft.network.play.server.S04PacketEntityEquipment;
import net.minecraft.network.play.server.S05PacketSpawnPosition;
import net.minecraft.network.play.server.S06PacketUpdateHealth;
import net.minecraft.network.play.server.S07PacketRespawn;
import net.minecraft.network.play.server.S08PacketPlayerPosLook;
import net.minecraft.network.play.server.S08PacketPlayerPosLook$EnumFlags;
import net.minecraft.network.play.server.S09PacketHeldItemChange;
import net.minecraft.network.play.server.S0APacketUseBed;
import net.minecraft.network.play.server.S0BPacketAnimation;
import net.minecraft.network.play.server.S0CPacketSpawnPlayer;
import net.minecraft.network.play.server.S0DPacketCollectItem;
import net.minecraft.network.play.server.S0EPacketSpawnObject;
import net.minecraft.network.play.server.S0FPacketSpawnMob;
import net.minecraft.network.play.server.S10PacketSpawnPainting;
import net.minecraft.network.play.server.S11PacketSpawnExperienceOrb;
import net.minecraft.network.play.server.S12PacketEntityVelocity;
import net.minecraft.network.play.server.S13PacketDestroyEntities;
import net.minecraft.network.play.server.S14PacketEntity;
import net.minecraft.network.play.server.S18PacketEntityTeleport;
import net.minecraft.network.play.server.S19PacketEntityHeadLook;
import net.minecraft.network.play.server.S19PacketEntityStatus;
import net.minecraft.network.play.server.S1BPacketEntityAttach;
import net.minecraft.network.play.server.S1CPacketEntityMetadata;
import net.minecraft.network.play.server.S1DPacketEntityEffect;
import net.minecraft.network.play.server.S1EPacketRemoveEntityEffect;
import net.minecraft.network.play.server.S1FPacketSetExperience;
import net.minecraft.network.play.server.S20PacketEntityProperties;
import net.minecraft.network.play.server.S20PacketEntityProperties$Snapshot;
import net.minecraft.network.play.server.S21PacketChunkData;
import net.minecraft.network.play.server.S22PacketMultiBlockChange;
import net.minecraft.network.play.server.S22PacketMultiBlockChange$BlockUpdateData;
import net.minecraft.network.play.server.S23PacketBlockChange;
import net.minecraft.network.play.server.S24PacketBlockAction;
import net.minecraft.network.play.server.S25PacketBlockBreakAnim;
import net.minecraft.network.play.server.S26PacketMapChunkBulk;
import net.minecraft.network.play.server.S27PacketExplosion;
import net.minecraft.network.play.server.S28PacketEffect;
import net.minecraft.network.play.server.S29PacketSoundEffect;
import net.minecraft.network.play.server.S2APacketParticles;
import net.minecraft.network.play.server.S2BPacketChangeGameState;
import net.minecraft.network.play.server.S2CPacketSpawnGlobalEntity;
import net.minecraft.network.play.server.S2DPacketOpenWindow;
import net.minecraft.network.play.server.S2EPacketCloseWindow;
import net.minecraft.network.play.server.S2FPacketSetSlot;
import net.minecraft.network.play.server.S30PacketWindowItems;
import net.minecraft.network.play.server.S31PacketWindowProperty;
import net.minecraft.network.play.server.S32PacketConfirmTransaction;
import net.minecraft.network.play.server.S33PacketUpdateSign;
import net.minecraft.network.play.server.S34PacketMaps;
import net.minecraft.network.play.server.S35PacketUpdateTileEntity;
import net.minecraft.network.play.server.S36PacketSignEditorOpen;
import net.minecraft.network.play.server.S37PacketStatistics;
import net.minecraft.network.play.server.S38PacketPlayerListItem;
import net.minecraft.network.play.server.S38PacketPlayerListItem$Action;
import net.minecraft.network.play.server.S38PacketPlayerListItem$AddPlayerData;
import net.minecraft.network.play.server.S39PacketPlayerAbilities;
import net.minecraft.network.play.server.S3APacketTabComplete;
import net.minecraft.network.play.server.S3BPacketScoreboardObjective;
import net.minecraft.network.play.server.S3CPacketUpdateScore;
import net.minecraft.network.play.server.S3CPacketUpdateScore$Action;
import net.minecraft.network.play.server.S3DPacketDisplayScoreboard;
import net.minecraft.network.play.server.S3EPacketTeams;
import net.minecraft.network.play.server.S3FPacketCustomPayload;
import net.minecraft.network.play.server.S40PacketDisconnect;
import net.minecraft.network.play.server.S41PacketServerDifficulty;
import net.minecraft.network.play.server.S42PacketCombatEvent;
import net.minecraft.network.play.server.S42PacketCombatEvent$Event;
import net.minecraft.network.play.server.S43PacketCamera;
import net.minecraft.network.play.server.S44PacketWorldBorder;
import net.minecraft.network.play.server.S45PacketTitle;
import net.minecraft.network.play.server.S45PacketTitle$Type;
import net.minecraft.network.play.server.S46PacketSetCompressionLevel;
import net.minecraft.network.play.server.S47PacketPlayerListHeaderFooter;
import net.minecraft.network.play.server.S48PacketResourcePackSend;
import net.minecraft.network.play.server.S49PacketUpdateEntityNBT;
import net.minecraft.potion.PotionEffect;
import net.minecraft.realms.DisconnectedRealmsScreen;
import net.minecraft.scoreboard.IScoreObjectiveCriteria;
import net.minecraft.scoreboard.ScoreObjective;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.scoreboard.Team$EnumVisible;
import net.minecraft.stats.Achievement;
import net.minecraft.stats.AchievementList;
import net.minecraft.stats.StatBase;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityBanner;
import net.minecraft.tileentity.TileEntityBeacon;
import net.minecraft.tileentity.TileEntityCommandBlock;
import net.minecraft.tileentity.TileEntityFlowerPot;
import net.minecraft.tileentity.TileEntityMobSpawner;
import net.minecraft.tileentity.TileEntitySign;
import net.minecraft.tileentity.TileEntitySkull;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.MathHelper;
import net.minecraft.util.StringUtils;
import net.minecraft.village.MerchantRecipeList;
import net.minecraft.world.Explosion;
import net.minecraft.world.World;
import net.minecraft.world.WorldProviderSurface;
import net.minecraft.world.WorldSettings;
import net.minecraft.world.WorldSettings$GameType;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.storage.MapData;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.yaml.snakeyaml.representer.SafeRepresenter$RepresentEnum;
import today.flux.Flux;
import today.flux.event.RespawnEvent;

public class NetHandlerPlayClient
implements INetHandlerPlayClient {
    private final NetworkManager netManager;
    private Minecraft gameController;
    private final Map playerInfoMap;
    private boolean doneLoadingTerrain;
    public int currentServerMaxPlayers;
    private final Random avRandomizer;
    private static final Logger logger = LogManager.getLogger();
    private WorldClient clientWorldController;
    private final GuiScreen guiScreenServer;
    private final GameProfile profile;
    private boolean field_147308_k;

    public NetworkPlayerInfo getPlayerInfo(String a) {
        NetHandlerPlayClient a2;
        for (NetworkPlayerInfo a3 : a2.playerInfoMap.values()) {
            if (!a3.getGameProfile().getName().equals(a)) continue;
            return a3;
        }
        return null;
    }

    @Override
    public void handleEffect(S28PacketEffect a) {
        NetHandlerPlayClient a2;
        S28PacketEffect s28PacketEffect = a;
        NetHandlerPlayClient netHandlerPlayClient = a2;
        PacketThreadUtil.checkThreadAndEnqueue(s28PacketEffect, netHandlerPlayClient, netHandlerPlayClient.gameController);
        if (s28PacketEffect.isSoundServerwide()) {
            a2.gameController.theWorld.playBroadcastSound(a.getSoundType(), a.getSoundPos(), a.getSoundData());
            return;
        }
        a2.gameController.theWorld.playAuxSFX(a.getSoundType(), a.getSoundPos(), a.getSoundData());
    }

    @Override
    public void handleServerDifficulty(S41PacketServerDifficulty a) {
        NetHandlerPlayClient a2;
        NetHandlerPlayClient netHandlerPlayClient = a2;
        PacketThreadUtil.checkThreadAndEnqueue(a, netHandlerPlayClient, a2.gameController);
        netHandlerPlayClient.gameController.theWorld.getWorldInfo().setDifficulty(a.getDifficulty());
        netHandlerPlayClient.gameController.theWorld.getWorldInfo().setServerInitialized(a.isDifficultyLocked());
    }

    @Override
    public void handleEntityMetadata(S1CPacketEntityMetadata a) {
        NetHandlerPlayClient a2;
        NetHandlerPlayClient netHandlerPlayClient = a2;
        PacketThreadUtil.checkThreadAndEnqueue(a, netHandlerPlayClient, netHandlerPlayClient.gameController);
        Entity a3 = netHandlerPlayClient.clientWorldController.getEntityByID(a.getEntityId());
        if (a3 != null && a.func_149376_c() != null) {
            a3.getDataWatcher().updateWatchedObjectsFromList(a.func_149376_c());
        }
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void handleEntityNBT(S49PacketUpdateEntityNBT s49PacketUpdateEntityNBT) {
        NetHandlerPlayClient a;
        void a2;
        void v0 = a2;
        NetHandlerPlayClient netHandlerPlayClient = a;
        PacketThreadUtil.checkThreadAndEnqueue((Packet)v0, netHandlerPlayClient, netHandlerPlayClient.gameController);
        Entity a3 = v0.getEntity(this.clientWorldController);
        if (a3 != null) {
            a3.readFromNBT(a2.getTagCompound());
        }
    }

    public static NetworkManager access$000(NetHandlerPlayClient a) {
        return a.netManager;
    }

    @Override
    public void handleTimeUpdate(S03PacketTimeUpdate a) {
        NetHandlerPlayClient a2;
        NetHandlerPlayClient netHandlerPlayClient = a2;
        PacketThreadUtil.checkThreadAndEnqueue(a, netHandlerPlayClient, a2.gameController);
        netHandlerPlayClient.gameController.theWorld.setTotalWorldTime(a.getWorldTime());
        netHandlerPlayClient.gameController.theWorld.setWorldTime(a.getTotalWorldTime());
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void handleScoreboardObjective(S3BPacketScoreboardObjective s3BPacketScoreboardObjective) {
        NetHandlerPlayClient a;
        void a2;
        void v0 = a2;
        NetHandlerPlayClient netHandlerPlayClient = a;
        PacketThreadUtil.checkThreadAndEnqueue((Packet)v0, netHandlerPlayClient, netHandlerPlayClient.gameController);
        Scoreboard a3 = this.clientWorldController.getScoreboard();
        if (v0.func_149338_e() == 0) {
            ScoreObjective a4;
            ScoreObjective scoreObjective = a4 = a3.addScoreObjective(a2.func_149339_c(), IScoreObjectiveCriteria.totalKillCount);
            scoreObjective.setDisplayName(a2.func_149337_d());
            scoreObjective.setRenderType(a2.func_179817_d());
            return;
        }
        ScoreObjective a5 = a3.getObjective(a2.func_149339_c());
        if (a2.func_149338_e() == 1) {
            a3.onObjectiveDisplayNameChanged(a5);
            return;
        }
        if (a2.func_149338_e() == 2) {
            ScoreObjective scoreObjective = a5;
            scoreObjective.setDisplayName(a2.func_149337_d());
            scoreObjective.setRenderType(a2.func_179817_d());
        }
    }

    @Override
    public void handleSignEditorOpen(S36PacketSignEditorOpen a) {
        NetHandlerPlayClient a2;
        NetHandlerPlayClient netHandlerPlayClient = a2;
        PacketThreadUtil.checkThreadAndEnqueue(a, netHandlerPlayClient, a2.gameController);
        netHandlerPlayClient.gameController.thePlayer.setSpawnPoint(a.getSignPosition(), true);
        netHandlerPlayClient.gameController.theWorld.getWorldInfo().setSpawn(a.getSignPosition());
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void handleUseBed(S0APacketUseBed s0APacketUseBed) {
        NetHandlerPlayClient a;
        void a2;
        void v0 = a2;
        NetHandlerPlayClient netHandlerPlayClient = a;
        PacketThreadUtil.checkThreadAndEnqueue((Packet)v0, netHandlerPlayClient, netHandlerPlayClient.gameController);
        v0.getPlayer(this.clientWorldController).trySleep(a2.getBedPosition());
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void handleTeams(S3EPacketTeams s3EPacketTeams) {
        String a;
        Iterator iterator;
        ScorePlayerTeam a2;
        Scoreboard a3;
        void a4;
        block16: {
            block15: {
                block14: {
                    block13: {
                        void v2;
                        NetHandlerPlayClient a5;
                        void v0 = a4;
                        NetHandlerPlayClient netHandlerPlayClient = a5;
                        PacketThreadUtil.checkThreadAndEnqueue((Packet)v0, netHandlerPlayClient, netHandlerPlayClient.gameController);
                        a3 = this.clientWorldController.getScoreboard();
                        if (v0.func_149307_h() == 0) {
                            a2 = a3.getTeam(a4.func_149309_f());
                            v2 = a4;
                        } else {
                            a2 = a3.getPlayersTeam(a4.func_149309_f());
                            v2 = a4;
                        }
                        if (v2.func_149307_h() == 0) break block13;
                        if (a4.func_149307_h() != 2) break block14;
                    }
                    ScorePlayerTeam scorePlayerTeam = a2;
                    void v4 = a4;
                    ScorePlayerTeam scorePlayerTeam2 = a2;
                    void v6 = a4;
                    a2.setNamePrefix(v6.func_179814_i());
                    scorePlayerTeam2.setNameSuffix(v6.func_149312_c());
                    scorePlayerTeam2.setTeamName(a4.func_149311_e());
                    scorePlayerTeam.setChatFormat(EnumChatFormatting.func_175744_a(v4.func_179813_h()));
                    scorePlayerTeam.func_98298_a(v4.func_149308_i());
                    Team$EnumVisible a6 = Team$EnumVisible.func_178824_a(a4.func_149306_d());
                    if (a6 != null) {
                        a2.setNameTagVisibility(a6);
                    }
                }
                if (a4.func_149307_h() == 0) break block15;
                if (a4.func_149307_h() != 3) break block16;
            }
            Iterator iterator2 = iterator = a4.func_149310_g().iterator();
            while (iterator2.hasNext()) {
                String string = (String)iterator.next();
                iterator2 = iterator;
                a3.addPlayerToTeam(a, a4.func_149309_f());
            }
        }
        if (a4.func_149307_h() == 4) {
            iterator = a4.func_149310_g().iterator();
            Iterator iterator3 = iterator;
            while (iterator3.hasNext()) {
                a = (String)iterator.next();
                iterator3 = iterator;
                a3.removePlayerFromTeam(a, a2);
            }
        }
        if (a4.func_149307_h() == 1) {
            a3.removeTeam(a2);
        }
    }

    public NetworkManager getNetworkManager() {
        NetHandlerPlayClient a;
        return a.netManager;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void handleDestroyEntities(S13PacketDestroyEntities s13PacketDestroyEntities) {
        int a;
        void a2;
        NetHandlerPlayClient a3;
        NetHandlerPlayClient netHandlerPlayClient = a3;
        PacketThreadUtil.checkThreadAndEnqueue((Packet)a2, netHandlerPlayClient, netHandlerPlayClient.gameController);
        int n = a = 0;
        while (n < a2.getEntityIDs().length) {
            a3.clientWorldController.removeEntityFromWorld(a2.getEntityIDs()[a++]);
            n = a;
        }
    }

    @Override
    public void handleOpenWindow(S2DPacketOpenWindow a) {
        NetHandlerPlayClient a2;
        NetHandlerPlayClient netHandlerPlayClient = a2;
        PacketThreadUtil.checkThreadAndEnqueue(a, netHandlerPlayClient, netHandlerPlayClient.gameController);
        EntityPlayerSP a3 = netHandlerPlayClient.gameController.thePlayer;
        if ("minecraft:container".equals(a.getGuiId())) {
            a3.displayGUIChest(new InventoryBasic(a.getWindowTitle(), a.getWindowId()));
            a3.inventoryContainer.dragMode = a.getSlotCount();
            return;
        }
        if ("minecraft:villager".equals(a.getGuiId())) {
            a3.displayVillagerTradeGui(new NpcMerchant(a3, a.getWindowTitle()));
            a3.inventoryContainer.dragMode = a.getSlotCount();
            return;
        }
        if ("EntityHorse".equals(a.getGuiId())) {
            Entity a4 = a2.clientWorldController.getEntityByID(a.getEntityId());
            if (a4 instanceof EntityHorse) {
                a3.displayGUIHorse((EntityHorse)a4, new AnimalChest(a.getWindowTitle(), a.getWindowId()));
                a3.inventoryContainer.dragMode = a.getSlotCount();
                return;
            }
        } else {
            if (!a.hasSlots()) {
                a3.displayGui(new LocalBlockIntercommunication(a.getGuiId(), a.getWindowTitle()));
                a3.inventoryContainer.dragMode = a.getSlotCount();
                return;
            }
            ContainerLocalMenu a5 = new ContainerLocalMenu(a.getGuiId(), a.getWindowTitle(), a.getWindowId());
            a3.displayGUIChest(a5);
            a3.inventoryContainer.dragMode = a.getSlotCount();
        }
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void handleConfirmTransaction(S32PacketConfirmTransaction s32PacketConfirmTransaction) {
        Container container;
        NetHandlerPlayClient a;
        void a2;
        void v0 = a2;
        NetHandlerPlayClient netHandlerPlayClient = a;
        PacketThreadUtil.checkThreadAndEnqueue((Packet)v0, netHandlerPlayClient, netHandlerPlayClient.gameController);
        Container a3 = null;
        EntityPlayerSP a4 = a.gameController.thePlayer;
        if (v0.getWindowId() == 0) {
            container = a3 = a4.openContainer;
        } else {
            if (a2.getWindowId() == a4.inventoryContainer.dragMode) {
                a3 = a4.inventoryContainer;
            }
            container = a3;
        }
        if (container != null && !a2.func_148888_e()) {
            a.addToSendQueue(new C0FPacketConfirmTransaction(a2.getWindowId(), a2.getActionNumber(), true));
        }
    }

    public void cleanup() {
        a.clientWorldController = null;
    }

    @Override
    public void handleBlockAction(S24PacketBlockAction a) {
        NetHandlerPlayClient a2;
        NetHandlerPlayClient netHandlerPlayClient = a2;
        PacketThreadUtil.checkThreadAndEnqueue(a, netHandlerPlayClient, netHandlerPlayClient.gameController);
        netHandlerPlayClient.gameController.theWorld.addBlockEvent(a.getBlockPosition(), a.getBlockType(), a.getData1(), a.getData2());
    }

    @Override
    public void handleExplosion(S27PacketExplosion a) {
        NetHandlerPlayClient a2;
        NetHandlerPlayClient netHandlerPlayClient = a2;
        PacketThreadUtil.checkThreadAndEnqueue(a, netHandlerPlayClient, netHandlerPlayClient.gameController);
        new Explosion(a2.gameController.theWorld, null, a.getZ(), a.getY(), a.getX(), a.func_149149_c(), a.getAffectedBlockPositions()).doExplosionB(true);
        NetHandlerPlayClient netHandlerPlayClient2 = a2;
        netHandlerPlayClient2.gameController.thePlayer.flyToggleTimer += (double)a.getField_149159_h();
        netHandlerPlayClient2.gameController.thePlayer.mc += (double)a.getField_149152_f();
        netHandlerPlayClient2.gameController.thePlayer.prevPosX += (double)a.getStrength();
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void handleKeepAlive(S00PacketKeepAlive s00PacketKeepAlive) {
        void a;
        NetHandlerPlayClient a2;
        a2.addToSendQueue(new C00PacketKeepAlive(a.func_149134_c()));
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void handleEntityProperties(S20PacketEntityProperties a) {
        NetHandlerPlayClient a2;
        NetHandlerPlayClient netHandlerPlayClient = a2;
        PacketThreadUtil.checkThreadAndEnqueue(a, netHandlerPlayClient, netHandlerPlayClient.gameController);
        Entity a3 = netHandlerPlayClient.clientWorldController.getEntityByID(a.getEntityId());
        if (a3 != null) {
            if (!(a3 instanceof EntityLivingBase)) {
                throw new IllegalStateException(new StringBuilder().insert(0, "Server tried to update attributes of a non-living entity (actually: ").append(a3).append(")").toString());
            }
            BaseAttributeMap a4 = ((EntityLivingBase)a3).getAttributeMap();
            for (S20PacketEntityProperties$Snapshot a5 : a.func_149441_d()) {
                IAttributeInstance a6 = a4.getAttributeInstanceByName(a5.func_151409_a());
                if (a6 == null) {
                    a6 = a4.registerAttribute(new RangedAttribute(null, a5.func_151409_a(), 0.0, Double.MIN_NORMAL, Double.MAX_VALUE));
                }
                IAttributeInstance iAttributeInstance = a6;
                iAttributeInstance.setBaseValue(a5.func_151410_b());
                iAttributeInstance.removeAllModifiers();
                Iterator iterator = a5.func_151408_c().iterator();
                while (iterator.hasNext()) {
                    void a7;
                    Iterator iterator2;
                    AttributeModifier attributeModifier = (AttributeModifier)iterator2.next();
                    iterator = iterator2;
                    a6.removeModifier((AttributeModifier)a7);
                }
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    @Override
    public void handleTitle(S45PacketTitle a) {
        NetHandlerPlayClient netHandlerPlayClient;
        NetHandlerPlayClient a2;
        S45PacketTitle s45PacketTitle = a;
        NetHandlerPlayClient netHandlerPlayClient2 = a2;
        PacketThreadUtil.checkThreadAndEnqueue(s45PacketTitle, netHandlerPlayClient2, netHandlerPlayClient2.gameController);
        S45PacketTitle$Type a3 = s45PacketTitle.getType();
        String a4 = null;
        String a5 = null;
        String a6 = s45PacketTitle.getMessage() != null ? a.getMessage().getUnformattedTextForChat() : "";
        switch (a3) {
            case RESET: {
                a4 = a6;
                netHandlerPlayClient = a2;
                break;
            }
            case TITLE: {
                a5 = a6;
                netHandlerPlayClient = a2;
                break;
            }
            case CLEAR: {
                NetHandlerPlayClient netHandlerPlayClient3 = a2;
                netHandlerPlayClient3.gameController.ingameGUI.displayTitle("", "", -1, -1, -1);
                netHandlerPlayClient3.gameController.ingameGUI.func_181029_i();
                return;
            }
            default: {
                netHandlerPlayClient = a2;
            }
        }
        netHandlerPlayClient.gameController.ingameGUI.displayTitle(a4, a5, a.getFadeInTime(), a.getDisplayTime(), a.getFadeOutTime());
    }

    @Override
    public void handleSetCompressionLevel(S46PacketSetCompressionLevel a) {
        NetHandlerPlayClient a2;
        if (!a2.netManager.isLocalChannel()) {
            a2.netManager.setCompressionTreshold(a.func_179760_a());
        }
    }

    @Override
    public void handleSpawnPainting(S10PacketSpawnPainting a) {
        NetHandlerPlayClient a2;
        NetHandlerPlayClient netHandlerPlayClient = a2;
        PacketThreadUtil.checkThreadAndEnqueue(a, netHandlerPlayClient, netHandlerPlayClient.gameController);
        EntityPainting a3 = new EntityPainting(a2.clientWorldController, a.getPosition(), a.getFacing(), a.getTitle());
        a2.clientWorldController.addEntityToWorld(a.getEntityID(), a3);
    }

    @Override
    public void handleUpdateHealth(S06PacketUpdateHealth a) {
        NetHandlerPlayClient a2;
        NetHandlerPlayClient netHandlerPlayClient = a2;
        PacketThreadUtil.checkThreadAndEnqueue(a, netHandlerPlayClient, a2.gameController);
        a2.gameController.thePlayer.setPlayerSPHealth(a.getSaturationLevel());
        netHandlerPlayClient.gameController.thePlayer.getFoodStats().setFoodLevel(a.getFoodLevel());
        netHandlerPlayClient.gameController.thePlayer.getFoodStats().setFoodSaturationLevel(a.getHealth());
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void handleMapChunkBulk(S26PacketMapChunkBulk s26PacketMapChunkBulk) {
        int a;
        void a2;
        NetHandlerPlayClient a3;
        NetHandlerPlayClient netHandlerPlayClient = a3;
        PacketThreadUtil.checkThreadAndEnqueue((Packet)a2, netHandlerPlayClient, netHandlerPlayClient.gameController);
        int n = a = 0;
        while (n < a2.getChunkCount()) {
            void v2 = a2;
            int a4 = v2.getChunkZ(a);
            int a5 = v2.getChunkSize(a);
            NetHandlerPlayClient netHandlerPlayClient2 = a3;
            a3.clientWorldController.doPreChunk(a4, a5, true);
            netHandlerPlayClient2.clientWorldController.invalidateBlockReceiveRegion(a4 << 4, 0, a5 << 4, (a4 << 4) + 15, 256, (a5 << 4) + 15);
            Chunk a6 = netHandlerPlayClient2.clientWorldController.getChunkFromChunkCoords(a4, a5);
            a6.fillChunk(a2.getChunkBytes(a), a2.getChunkX(a), true);
            netHandlerPlayClient2.clientWorldController.markBlockRangeForRenderUpdate(a4 << 4, 0, a5 << 4, (a4 << 4) + 15, 256, (a5 << 4) + 15);
            if (!(netHandlerPlayClient2.clientWorldController.provider instanceof WorldProviderSurface)) {
                a6.setChunkModified();
            }
            n = ++a;
        }
    }

    @Override
    public void handleUpdateTileEntity(S35PacketUpdateTileEntity a) {
        block2: {
            TileEntity a2;
            block3: {
                NetHandlerPlayClient a3;
                NetHandlerPlayClient netHandlerPlayClient = a3;
                PacketThreadUtil.checkThreadAndEnqueue(a, netHandlerPlayClient, netHandlerPlayClient.gameController);
                if (!netHandlerPlayClient.gameController.theWorld.isWater(a.getPos())) break block2;
                a2 = a3.gameController.theWorld.getTileEntity(a.getPos());
                int a4 = a.getTileEntityType();
                if (a4 == 1 && a2 instanceof TileEntityMobSpawner) break block3;
                if (a4 == 2 && a2 instanceof TileEntityCommandBlock) break block3;
                if (a4 == 3 && a2 instanceof TileEntityBeacon) break block3;
                if (a4 == 4 && a2 instanceof TileEntitySkull) break block3;
                if (a4 == 5 && a2 instanceof TileEntityFlowerPot) break block3;
                if (a4 != 6 || !(a2 instanceof TileEntityBanner)) break block2;
            }
            a2.writeToNBT(a.getNbtCompound());
        }
    }

    @Override
    public void handleChat(S02PacketChat a) {
        NetHandlerPlayClient a2;
        S02PacketChat s02PacketChat = a;
        NetHandlerPlayClient netHandlerPlayClient = a2;
        PacketThreadUtil.checkThreadAndEnqueue(s02PacketChat, netHandlerPlayClient, netHandlerPlayClient.gameController);
        if (s02PacketChat.getType() == 2) {
            a2.gameController.ingameGUI.setRecordPlaying(a.getChatComponent(), false);
            return;
        }
        a2.gameController.ingameGUI.getChatGUI().printChatMessage(a.getChatComponent());
    }

    public static Minecraft access$100(NetHandlerPlayClient a) {
        return a.gameController;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void handleCombatEvent(S42PacketCombatEvent a) {
        Entity a2;
        EntityLivingBase a3;
        NetHandlerPlayClient a4;
        NetHandlerPlayClient netHandlerPlayClient = a4;
        PacketThreadUtil.checkThreadAndEnqueue(a, netHandlerPlayClient, netHandlerPlayClient.gameController);
        Entity a5 = netHandlerPlayClient.clientWorldController.getEntityByID(a.field_179775_c);
        EntityLivingBase entityLivingBase = a3 = a5 instanceof EntityLivingBase ? (EntityLivingBase)a5 : null;
        if (a.eventType == S42PacketCombatEvent$Event.ENTITY_DIED) {
            long a6 = 1000 * a.field_179774_b / 20;
            MetadataCombat a7 = new MetadataCombat(a4.gameController.thePlayer, a3);
            a4.gameController.getTwitchStream().func_176026_a(a7, 0L - a6, 0L);
            return;
        }
        if (a.eventType == S42PacketCombatEvent$Event.END_COMBAT && (a2 = a4.clientWorldController.getEntityByID(a.field_179772_d)) instanceof EntityPlayer) {
            void a8;
            MetadataPlayerDeath metadataPlayerDeath = new MetadataPlayerDeath((EntityPlayer)a2, a3);
            a8(a.deathMessage);
            a4.gameController.getTwitchStream().func_152911_a((Metadata)a8, 0L);
        }
    }

    public static Minecraft access$102(NetHandlerPlayClient a, Minecraft a2) {
        a.gameController = a2;
        return a.gameController;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void handleSpawnMob(S0FPacketSpawnMob a) {
        void a2;
        NetHandlerPlayClient a3;
        S0FPacketSpawnMob s0FPacketSpawnMob = a;
        NetHandlerPlayClient netHandlerPlayClient = a3;
        PacketThreadUtil.checkThreadAndEnqueue(s0FPacketSpawnMob, netHandlerPlayClient, netHandlerPlayClient.gameController);
        double a4 = (double)s0FPacketSpawnMob.getVelocityY() / 32.0;
        double a5 = (double)s0FPacketSpawnMob.getX() / 32.0;
        double a6 = (double)s0FPacketSpawnMob.getZ() / 32.0;
        float a7 = (float)(s0FPacketSpawnMob.getPitch() * 360) / 256.0f;
        float a8 = (float)(s0FPacketSpawnMob.getHeadPitch() * 360) / 256.0f;
        EntityLivingBase entityLivingBase = (EntityLivingBase)EntityList.createEntityByID(s0FPacketSpawnMob.getEntityType(), a3.gameController.theWorld);
        void v2 = a2;
        S0FPacketSpawnMob s0FPacketSpawnMob2 = a;
        a2.onGroundSpeedFactor = a.getVelocityY();
        a2.attackingPlayer = (EntityPlayer)s0FPacketSpawnMob2.getX();
        v2.renderYawOffset = s0FPacketSpawnMob2.getZ();
        v2.cameraPitch = v2.lastDamage = (float)(a.getYaw() * 360) / 256.0f;
        Entity[] a9 = a2.getParts();
        if (a9 != null) {
            int a10;
            int a11 = a.getY() - a2.getPortalCooldown();
            int n = a10 = 0;
            while (n < a9.length) {
                Entity entity = a9[a10];
                int n2 = a9[a10].getPortalCooldown();
                entity.setEntityId(n2 + a11);
                n = ++a10;
            }
        }
        void v7 = a2;
        S0FPacketSpawnMob s0FPacketSpawnMob3 = a;
        a2.setEntityId(a.getY());
        a2.setPositionAndRotation(a4, a5, a6, a7, a8);
        a2.dead = (float)a.getVelocityX() / 8000.0f;
        v7.jumpMovementFactor = (float)((double)((float)s0FPacketSpawnMob3.getEntityID() / 8000.0f));
        v7.prevPosX = (float)s0FPacketSpawnMob3.getVelocityZ() / 8000.0f;
        S0FPacketSpawnMob s0FPacketSpawnMob4 = a;
        a3.clientWorldController.addEntityToWorld(s0FPacketSpawnMob4.getY(), (Entity)a2);
        List a12 = s0FPacketSpawnMob4.func_149027_c();
        if (a12 != null) {
            a2.getDataWatcher().updateWatchedObjectsFromList(a12);
        }
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void handleEntityAttach(S1BPacketEntityAttach s1BPacketEntityAttach) {
        NetHandlerPlayClient a;
        void a2;
        NetHandlerPlayClient netHandlerPlayClient = this;
        void v1 = a2;
        NetHandlerPlayClient netHandlerPlayClient2 = a;
        PacketThreadUtil.checkThreadAndEnqueue((Packet)v1, netHandlerPlayClient2, netHandlerPlayClient2.gameController);
        Entity a3 = netHandlerPlayClient.clientWorldController.getEntityByID(a2.getEntityId());
        Entity a4 = netHandlerPlayClient.clientWorldController.getEntityByID(a2.getLeash());
        if (v1.getVehicleEntityId() == 0) {
            Entity entity;
            boolean a5 = false;
            if (a2.getEntityId() == a.gameController.thePlayer.getPortalCooldown()) {
                a3 = a.gameController.thePlayer;
                if (a4 instanceof EntityBoat) {
                    ((EntityBoat)a4).setIsBoatEmpty(false);
                }
                a5 = a3.riddenByEntity == null && a4 != null;
                entity = a3;
            } else {
                if (a4 instanceof EntityBoat) {
                    ((EntityBoat)a4).setIsBoatEmpty(true);
                }
                entity = a3;
            }
            if (entity == null) {
                return;
            }
            a3.copyLocationAndAnglesFrom(a4);
            if (a5) {
                NetHandlerPlayClient netHandlerPlayClient3 = a;
                GameSettings a6 = netHandlerPlayClient3.gameController.gameSettings;
                Object[] objectArray = new Object[1];
                objectArray[0] = GameSettings.getKeyDisplayString(a6.keyBindChat.getKeyCode());
                netHandlerPlayClient3.gameController.ingameGUI.setRecordPlaying(I18n.format("mount.onboard", objectArray), false);
                return;
            }
        } else if (a2.getVehicleEntityId() == 1 && a3 instanceof EntityLiving) {
            Entity entity = a3;
            if (a4 != null) {
                ((EntityLiving)entity).setLeashedToEntity(a4, false);
                return;
            }
            ((EntityLiving)entity).clearLeashed(false, false);
        }
    }

    @Override
    public void handleAnimation(S0BPacketAnimation a) {
        NetHandlerPlayClient a2;
        NetHandlerPlayClient netHandlerPlayClient = a2;
        PacketThreadUtil.checkThreadAndEnqueue(a, netHandlerPlayClient, netHandlerPlayClient.gameController);
        Entity a3 = netHandlerPlayClient.clientWorldController.getEntityByID(a.getEntityID());
        if (a3 != null) {
            if (a.getAnimationType() == 0) {
                EntityLivingBase a4 = (EntityLivingBase)a3;
                a4.setBeenAttacked();
                return;
            }
            if (a.getAnimationType() == 1) {
                a3.spawnRunningParticles();
                return;
            }
            if (a.getAnimationType() == 2) {
                EntityPlayer a5 = (EntityPlayer)a3;
                a5.wakeUpPlayer(false, false, false);
                return;
            }
            if (a.getAnimationType() == 4) {
                a2.gameController.effectRenderer.emitParticleAtEntity(a3, EnumParticleTypes.BARRIER);
                return;
            }
            if (a.getAnimationType() == 5) {
                a2.gameController.effectRenderer.emitParticleAtEntity(a3, EnumParticleTypes.SPELL_WITCH);
            }
        }
    }

    @Override
    public void handleSpawnPosition(S05PacketSpawnPosition a) {
        NetHandlerPlayClient a2;
        NetHandlerPlayClient netHandlerPlayClient = a2;
        PacketThreadUtil.checkThreadAndEnqueue(a, netHandlerPlayClient, netHandlerPlayClient.gameController);
        TileEntity a3 = netHandlerPlayClient.clientWorldController.getTileEntity(a.getSpawnPos());
        if (!(a3 instanceof TileEntitySign)) {
            TileEntity tileEntity = a3 = new TileEntitySign();
            tileEntity.setWorldObj(a2.clientWorldController);
            tileEntity.setPos(a.getSpawnPos());
        }
        a2.gameController.thePlayer.openEditSign((TileEntitySign)a3);
    }

    /*
     * WARNING - void declaration
     */
    public NetHandlerPlayClient(Minecraft minecraft, GuiScreen guiScreen, NetworkManager networkManager, GameProfile gameProfile) {
        void a;
        void a2;
        void a3;
        NetHandlerPlayClient a4;
        NetHandlerPlayClient netHandlerPlayClient = a4;
        NetHandlerPlayClient netHandlerPlayClient2 = a4;
        NetHandlerPlayClient netHandlerPlayClient3 = a4;
        a4.playerInfoMap = Maps.newHashMap();
        netHandlerPlayClient3.currentServerMaxPlayers = 20;
        netHandlerPlayClient3.field_147308_k = false;
        NetHandlerPlayClient netHandlerPlayClient4 = a4;
        netHandlerPlayClient3.avRandomizer = new Random();
        netHandlerPlayClient2.gameController = a3;
        netHandlerPlayClient2.guiScreenServer = a2;
        netHandlerPlayClient.netManager = a;
        netHandlerPlayClient.profile = gameProfile;
    }

    @Override
    public void handleBlockChange(S23PacketBlockChange a) {
        NetHandlerPlayClient a2;
        NetHandlerPlayClient netHandlerPlayClient = a2;
        PacketThreadUtil.checkThreadAndEnqueue(a, netHandlerPlayClient, netHandlerPlayClient.gameController);
        netHandlerPlayClient.clientWorldController.invalidateRegionAndSetBlock(a.getBlockPosition(), a.getBlockState());
    }

    @Override
    public void handleMultiBlockChange(S22PacketMultiBlockChange a) {
        int n;
        NetHandlerPlayClient a2;
        S22PacketMultiBlockChange s22PacketMultiBlockChange = a;
        NetHandlerPlayClient netHandlerPlayClient = a2;
        PacketThreadUtil.checkThreadAndEnqueue(s22PacketMultiBlockChange, netHandlerPlayClient, netHandlerPlayClient.gameController);
        S22PacketMultiBlockChange$BlockUpdateData[] s22PacketMultiBlockChange$BlockUpdateDataArray = s22PacketMultiBlockChange.getChangedBlocks();
        int n2 = s22PacketMultiBlockChange$BlockUpdateDataArray.length;
        int n3 = n = 0;
        while (n3 < n2) {
            S22PacketMultiBlockChange$BlockUpdateData a3 = s22PacketMultiBlockChange$BlockUpdateDataArray[n];
            a2.clientWorldController.invalidateRegionAndSetBlock(a3.getPos(), a3.getBlockState());
            n3 = ++n;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void handleCamera(S43PacketCamera s43PacketCamera) {
        NetHandlerPlayClient a;
        void a2;
        void v0 = a2;
        NetHandlerPlayClient netHandlerPlayClient = a;
        PacketThreadUtil.checkThreadAndEnqueue((Packet)v0, netHandlerPlayClient, netHandlerPlayClient.gameController);
        Entity a3 = v0.getEntity(this.clientWorldController);
        if (a3 != null) {
            a.gameController.setRenderViewEntity(a3);
        }
    }

    @Override
    public void handleWindowProperty(S31PacketWindowProperty a) {
        NetHandlerPlayClient a2;
        NetHandlerPlayClient netHandlerPlayClient = a2;
        PacketThreadUtil.checkThreadAndEnqueue(a, netHandlerPlayClient, netHandlerPlayClient.gameController);
        EntityPlayerSP a3 = netHandlerPlayClient.gameController.thePlayer;
        if (a3.inventoryContainer != null && a3.inventoryContainer.dragMode == a.getVarValue()) {
            a3.inventoryContainer.updateProgressBar(a.getVarIndex(), a.getWindowId());
        }
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void handleJoinGame(S01PacketJoinGame s01PacketJoinGame) {
        void a;
        NetHandlerPlayClient a2;
        NetHandlerPlayClient netHandlerPlayClient = a2;
        PacketThreadUtil.checkThreadAndEnqueue((Packet)a, netHandlerPlayClient, a2.gameController);
        NetHandlerPlayClient netHandlerPlayClient2 = a2;
        NetHandlerPlayClient netHandlerPlayClient3 = a2;
        netHandlerPlayClient3.gameController.playerController = new PlayerControllerMP(a2.gameController, a2);
        NetHandlerPlayClient netHandlerPlayClient4 = a2;
        netHandlerPlayClient3.clientWorldController = new WorldClient(a2, new WorldSettings(0L, a.getGameType(), false, a.isReducedDebugInfo(), a.getWorldType()), a.getMaxPlayers(), a.getDifficulty(), a2.gameController.mcProfiler);
        netHandlerPlayClient4.gameController.gameSettings.difficulty = a.getDifficulty();
        netHandlerPlayClient3.gameController.loadWorld(a2.clientWorldController);
        netHandlerPlayClient3.gameController.thePlayer.experience = a.getMaxPlayers();
        netHandlerPlayClient3.gameController.displayGuiScreen(new GuiDownloadTerrain(a2));
        netHandlerPlayClient2.gameController.thePlayer.setEntityId(a.getEntityId());
        a2.currentServerMaxPlayers = a.getDimension();
        netHandlerPlayClient2.gameController.thePlayer.setReducedDebug(a.isHardcoreMode());
        a2.gameController.playerController.setGameType(a.getGameType());
        netHandlerPlayClient.gameController.gameSettings();
        netHandlerPlayClient.netManager.sendPacket(new C17PacketCustomPayload("MC|Brand", new PacketBuffer(Unpooled.buffer()).writeString(ClientBrandRetriever.getClientModName())));
        Flux.flag = false;
        SafeRepresenter$RepresentEnum.method238(new RespawnEvent());
        SafeRepresenter$RepresentEnum.method238(new LanguageMetadataSection(Flux.fluxClient.serverData != null ? Flux.fluxClient.serverData.gameVersion : null));
    }

    @Override
    public void handleCloseWindow(S2EPacketCloseWindow a) {
        NetHandlerPlayClient a2;
        NetHandlerPlayClient netHandlerPlayClient = a2;
        PacketThreadUtil.checkThreadAndEnqueue(a, netHandlerPlayClient, netHandlerPlayClient.gameController);
        netHandlerPlayClient.gameController.thePlayer.sendHorseJump();
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void handleEntityStatus(S19PacketEntityStatus s19PacketEntityStatus) {
        NetHandlerPlayClient a;
        void a2;
        void v0 = a2;
        NetHandlerPlayClient netHandlerPlayClient = a;
        PacketThreadUtil.checkThreadAndEnqueue((Packet)v0, netHandlerPlayClient, netHandlerPlayClient.gameController);
        Entity a3 = v0.getEntity(this.clientWorldController);
        if (a3 != null) {
            if (a2.getOpCode() == 21) {
                a.gameController.getSoundHandler().stopSound(new GuardianSound((EntityGuardian)a3));
                return;
            }
            a3.handleStatusUpdate(a2.getOpCode());
        }
    }

    @Override
    public void handlePlayerListHeaderFooter(S47PacketPlayerListHeaderFooter a) {
        NetHandlerPlayClient a2;
        a2.gameController.ingameGUI.getTabList().setHeader(a.getHeader().getUnformattedTextForChat().length() == 0 ? null : a.getHeader());
        a2.gameController.ingameGUI.getTabList().setFooter(a.getFooter().getUnformattedTextForChat().length() == 0 ? null : a.getFooter());
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void handleDisplayScoreboard(S3DPacketDisplayScoreboard s3DPacketDisplayScoreboard) {
        NetHandlerPlayClient a;
        void a2;
        void v0 = a2;
        NetHandlerPlayClient netHandlerPlayClient = a;
        PacketThreadUtil.checkThreadAndEnqueue((Packet)v0, netHandlerPlayClient, netHandlerPlayClient.gameController);
        Scoreboard a3 = this.clientWorldController.getScoreboard();
        if (v0.func_149370_d().length() == 0) {
            a3.setObjectiveInDisplaySlot(a2.func_149371_c(), null);
            return;
        }
        Scoreboard scoreboard = a3;
        ScoreObjective a4 = scoreboard.getObjective(a2.func_149370_d());
        scoreboard.setObjectiveInDisplaySlot(a2.func_149371_c(), a4);
    }

    @Override
    public void handleSetExperience(S1FPacketSetExperience a) {
        NetHandlerPlayClient a2;
        NetHandlerPlayClient netHandlerPlayClient = a2;
        PacketThreadUtil.checkThreadAndEnqueue(a, netHandlerPlayClient, netHandlerPlayClient.gameController);
        netHandlerPlayClient.gameController.thePlayer.setXPStats(a.func_149397_c(), a.getTotalExperience(), a.getLevel());
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void handleChangeGameState(S2BPacketChangeGameState s2BPacketChangeGameState) {
        NetHandlerPlayClient a;
        void a2;
        void v0 = a2;
        NetHandlerPlayClient netHandlerPlayClient = a;
        PacketThreadUtil.checkThreadAndEnqueue((Packet)v0, netHandlerPlayClient, netHandlerPlayClient.gameController);
        EntityPlayerSP a3 = this.gameController.thePlayer;
        int a4 = v0.getGameState();
        float a5 = v0.func_149137_d();
        int a6 = MathHelper.floor_float(a5 + 0.5f);
        if (a4 >= 0 && a4 < S2BPacketChangeGameState.MESSAGE_NAMES.length && S2BPacketChangeGameState.MESSAGE_NAMES[a4] != null) {
            ((EntityPlayer)a3).addChatComponentMessage(new ChatComponentTranslation(S2BPacketChangeGameState.MESSAGE_NAMES[a4], new Object[0]));
        }
        if (a4 == 1) {
            NetHandlerPlayClient netHandlerPlayClient2 = a;
            netHandlerPlayClient2.clientWorldController.getWorldInfo().setDifficultyLocked(true);
            netHandlerPlayClient2.clientWorldController.setThunderStrength(0.0f);
            return;
        }
        if (a4 == 2) {
            NetHandlerPlayClient netHandlerPlayClient3 = a;
            netHandlerPlayClient3.clientWorldController.getWorldInfo().setDifficultyLocked(false);
            netHandlerPlayClient3.clientWorldController.setThunderStrength(1.0f);
            return;
        }
        if (a4 == 3) {
            a.gameController.playerController.setGameType(WorldSettings$GameType.getByID(a6));
            return;
        }
        if (a4 == 4) {
            a.gameController.displayGuiScreen(new GuiWinGame());
            return;
        }
        if (a4 == 5) {
            GameSettings a7 = a.gameController.gameSettings;
            if (a5 == 0.0f) {
                GuiScreenDemo guiScreenDemo;
                Minecraft minecraft = a.gameController;
                guiScreenDemo.updateScreen();
                minecraft.displayGuiScreen(guiScreenDemo);
                return;
            }
            if (a5 == 101.0f) {
                Object[] objectArray = new Object[4];
                objectArray[0] = GameSettings.getKeyDisplayString(a7.keyBindSneak.getKeyCode());
                objectArray[1] = GameSettings.getKeyDisplayString(a7.keyBindDrop.getKeyCode());
                objectArray[2] = GameSettings.getKeyDisplayString(a7.keyBindJump.getKeyCode());
                objectArray[3] = GameSettings.getKeyDisplayString(a7.keyBindUseItem.getKeyCode());
                a.gameController.ingameGUI.getChatGUI().printChatMessage(new ChatComponentTranslation("demo.help.movement", objectArray));
                return;
            }
            if (a5 == 102.0f) {
                Object[] objectArray = new Object[1];
                objectArray[0] = GameSettings.getKeyDisplayString(a7.keyBindLeft.getKeyCode());
                a.gameController.ingameGUI.getChatGUI().printChatMessage(new ChatComponentTranslation("demo.help.jump", objectArray));
                return;
            }
            if (a5 == 103.0f) {
                Object[] objectArray = new Object[1];
                objectArray[0] = GameSettings.getKeyDisplayString(a7.keyBindStreamCommercials.getKeyCode());
                a.gameController.ingameGUI.getChatGUI().printChatMessage(new ChatComponentTranslation("demo.help.inventory", objectArray));
                return;
            }
        } else {
            if (a4 == 6) {
                a.clientWorldController.playSound(a3.movedDistance, a3.renderOffsetY + (double)a3.getAbsorptionAmount(), a3.limbSwingAmount, "random.successful_hit", 0.18f, 0.45f, false);
                return;
            }
            if (a4 == 7) {
                a.clientWorldController.setThunderStrength(a5);
                return;
            }
            if (a4 == 8) {
                a.clientWorldController.setRainStrength(a5);
                return;
            }
            if (a4 == 10) {
                NetHandlerPlayClient netHandlerPlayClient4 = a;
                netHandlerPlayClient4.clientWorldController.spawnParticle(EnumParticleTypes.DRIP_LAVA, a3.movedDistance, (double)a3.renderOffsetY, a3.limbSwingAmount, 0.0, 0.0, 0.0, new int[0]);
                netHandlerPlayClient4.clientWorldController.playSound(a3.movedDistance, a3.renderOffsetY, a3.limbSwingAmount, "mob.guardian.curse", 1.0f, 1.0f, false);
            }
        }
    }

    @Override
    public void handleRemoveEntityEffect(S1EPacketRemoveEntityEffect a) {
        NetHandlerPlayClient a2;
        NetHandlerPlayClient netHandlerPlayClient = a2;
        PacketThreadUtil.checkThreadAndEnqueue(a, netHandlerPlayClient, netHandlerPlayClient.gameController);
        Entity a3 = netHandlerPlayClient.clientWorldController.getEntityByID(a.getEffectId());
        if (a3 instanceof EntityLivingBase) {
            ((EntityLivingBase)a3).setArrowCountInEntity(a.getEntityId());
        }
    }

    @Override
    public void handleSpawnObject(S0EPacketSpawnObject a) {
        Entity[] a2;
        Entity entity;
        NetHandlerPlayClient a3;
        S0EPacketSpawnObject s0EPacketSpawnObject = a;
        NetHandlerPlayClient netHandlerPlayClient = a3;
        PacketThreadUtil.checkThreadAndEnqueue(s0EPacketSpawnObject, netHandlerPlayClient, netHandlerPlayClient.gameController);
        double a4 = (double)s0EPacketSpawnObject.getSpeedY() / 32.0;
        double a5 = (double)s0EPacketSpawnObject.getYaw() / 32.0;
        double a6 = (double)s0EPacketSpawnObject.getY() / 32.0;
        Entity a7 = null;
        if (s0EPacketSpawnObject.getPitch() == 10) {
            a7 = EntityMinecart.func_180458_a(a3.clientWorldController, a4, a5, a6, EntityMinecart$EnumMinecartType.byNetworkID(a.getType()));
            entity = a7;
        } else if (a.getPitch() == 90) {
            a2 = a3.clientWorldController.getEntityByID(a.getType());
            if (a2 instanceof EntityPlayer) {
                a7 = new EntityFishHook(a3.clientWorldController, a4, a5, a6, (EntityPlayer)a2);
            }
            a.func_149002_g(0);
            entity = a7;
        } else if (a.getPitch() == 60) {
            a7 = new EntityArrow(a3.clientWorldController, a4, a5, a6);
            entity = a7;
        } else if (a.getPitch() == 61) {
            a7 = new EntitySnowball(a3.clientWorldController, a4, a5, a6);
            entity = a7;
        } else if (a.getPitch() == 71) {
            a7 = new EntityItemFrame(a3.clientWorldController, new BlockPos(MathHelper.floor_double(a4), MathHelper.floor_double(a5), MathHelper.floor_double(a6)), EnumFacing.getFront(a.getType()));
            entity = a7;
            a.func_149002_g(0);
        } else if (a.getPitch() == 77) {
            a7 = new EntityLeashKnot(a3.clientWorldController, new BlockPos(MathHelper.floor_double(a4), MathHelper.floor_double(a5), MathHelper.floor_double(a6)));
            entity = a7;
            a.func_149002_g(0);
        } else if (a.getPitch() == 65) {
            a7 = new EntityEnderPearl(a3.clientWorldController, a4, a5, a6);
            entity = a7;
        } else if (a.getPitch() == 72) {
            a7 = new EntityEnderEye(a3.clientWorldController, a4, a5, a6);
            entity = a7;
        } else if (a.getPitch() == 76) {
            a7 = new EntityFireworkRocket(a3.clientWorldController, a4, a5, a6, null);
            entity = a7;
        } else if (a.getPitch() == 63) {
            a7 = new EntityLargeFireball(a3.clientWorldController, a4, a5, a6, (double)a.getZ() / 8000.0, (double)a.getEntityID() / 8000.0, (double)a.getSpeedZ() / 8000.0);
            entity = a7;
            a.func_149002_g(0);
        } else if (a.getPitch() == 64) {
            a7 = new EntitySmallFireball(a3.clientWorldController, a4, a5, a6, (double)a.getZ() / 8000.0, (double)a.getEntityID() / 8000.0, (double)a.getSpeedZ() / 8000.0);
            entity = a7;
            a.func_149002_g(0);
        } else if (a.getPitch() == 66) {
            a7 = new EntityWitherSkull(a3.clientWorldController, a4, a5, a6, (double)a.getZ() / 8000.0, (double)a.getEntityID() / 8000.0, (double)a.getSpeedZ() / 8000.0);
            entity = a7;
            a.func_149002_g(0);
        } else if (a.getPitch() == 62) {
            a7 = new EntityEgg(a3.clientWorldController, a4, a5, a6);
            entity = a7;
        } else if (a.getPitch() == 73) {
            a7 = new EntityPotion((World)a3.clientWorldController, a4, a5, a6, a.getType());
            entity = a7;
            a.func_149002_g(0);
        } else if (a.getPitch() == 75) {
            a7 = new EntityExpBottle(a3.clientWorldController, a4, a5, a6);
            entity = a7;
            a.func_149002_g(0);
        } else if (a.getPitch() == 1) {
            a7 = new EntityBoat(a3.clientWorldController, a4, a5, a6);
            entity = a7;
        } else if (a.getPitch() == 50) {
            a7 = new EntityTNTPrimed(a3.clientWorldController, a4, a5, a6, null);
            entity = a7;
        } else if (a.getPitch() == 78) {
            a7 = new EntityArmorStand(a3.clientWorldController, a4, a5, a6);
            entity = a7;
        } else if (a.getPitch() == 51) {
            a7 = new EntityEnderCrystal(a3.clientWorldController, a4, a5, a6);
            entity = a7;
        } else if (a.getPitch() == 2) {
            a7 = new EntityItem(a3.clientWorldController, a4, a5, a6);
            entity = a7;
        } else {
            if (a.getPitch() == 70) {
                a7 = new EntityFallingBlock(a3.clientWorldController, a4, a5, a6, Block.getStateFromMeta(a.getType() & 0xFFFF));
                a.func_149002_g(0);
            }
            entity = a7;
        }
        if (entity != null) {
            S0EPacketSpawnObject s0EPacketSpawnObject2 = a;
            EntityMinecart entityMinecart = a7;
            entityMinecart.timeUntilPortal = a.getSpeedY();
            entityMinecart.entityId = a.getYaw();
            a7.chunkCoordZ = s0EPacketSpawnObject2.getY();
            a7.stepHeight = (float)(s0EPacketSpawnObject2.getX() * 360) / 256.0f;
            a7.prevDistanceWalkedModified = (float)(a.getSpeedX() * 360) / 256.0f;
            a2 = a7.getParts();
            if (a2 != null) {
                int a8;
                int a9 = a.func_149009_m() - a7.getPortalCooldown();
                int n = a8 = 0;
                while (n < a2.length) {
                    Entity entity2 = a2[a8];
                    int n2 = a2[a8].getPortalCooldown();
                    entity2.setEntityId(n2 + a9);
                    n = ++a8;
                }
            }
            a7.setEntityId(a.func_149009_m());
            S0EPacketSpawnObject s0EPacketSpawnObject3 = a;
            a3.clientWorldController.addEntityToWorld(s0EPacketSpawnObject3.func_149009_m(), a7);
            if (s0EPacketSpawnObject3.getType() > 0) {
                Entity a10;
                if (a.getPitch() == 60 && (a10 = a3.clientWorldController.getEntityByID(a.getType())) instanceof EntityLivingBase && a7 instanceof EntityArrow) {
                    ((EntityArrow)a7).shootingEntity = a10;
                }
                a7.moveEntity((double)a.getZ() / 8000.0, (double)a.getEntityID() / 8000.0, (double)a.getSpeedZ() / 8000.0);
            }
        }
    }

    public NetworkPlayerInfo getPlayerInfo(UUID a) {
        NetHandlerPlayClient a2;
        return (NetworkPlayerInfo)a2.playerInfoMap.get(a);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * WARNING - void declaration
     */
    @Override
    public void handleCustomPayload(S3FPacketCustomPayload s3FPacketCustomPayload) {
        ItemStack a;
        void a2;
        NetHandlerPlayClient a3;
        NetHandlerPlayClient netHandlerPlayClient = a3;
        PacketThreadUtil.checkThreadAndEnqueue((Packet)a2, netHandlerPlayClient, netHandlerPlayClient.gameController);
        if ("MC|TrList".equals(a2.getChannelName())) {
            PacketBuffer a4 = a2.getBufferData();
            try {
                int a5 = a4.readInt();
                GuiScreen a6 = a3.gameController.currentScreen;
                if (a6 != null && a6 instanceof GuiMerchant && a5 == a3.gameController.thePlayer.inventoryContainer.dragMode) {
                    IMerchant a7 = ((GuiMerchant)a6).getMerchant();
                    MerchantRecipeList a8 = MerchantRecipeList.readFromBuf(a4);
                    a7.setRecipes(a8);
                }
                return;
            }
            catch (IOException a9) {
                logger.error("Couldn't load trade info", (Throwable)a9);
                return;
            }
            finally {
                a4.release();
            }
        }
        if ("MC|Brand".equals(a2.getChannelName())) {
            a3.gameController.thePlayer.setClientBrand(a2.getBufferData().readStringFromBuffer(Short.MAX_VALUE));
            return;
        }
        if ("MC|BOpen".equals(a2.getChannelName()) && (a = a3.gameController.thePlayer.getItemInUse()) != null && a.getItem() == Items.spawn_egg) {
            a3.gameController.displayGuiScreen(new GuiScreenBook(a3.gameController.thePlayer, a, false));
        }
    }

    @Override
    public void handleSpawnGlobalEntity(S2CPacketSpawnGlobalEntity a) {
        NetHandlerPlayClient a2;
        S2CPacketSpawnGlobalEntity s2CPacketSpawnGlobalEntity = a;
        NetHandlerPlayClient netHandlerPlayClient = a2;
        PacketThreadUtil.checkThreadAndEnqueue(s2CPacketSpawnGlobalEntity, netHandlerPlayClient, netHandlerPlayClient.gameController);
        double a3 = (double)s2CPacketSpawnGlobalEntity.func_149050_e() / 32.0;
        double a4 = (double)s2CPacketSpawnGlobalEntity.func_149052_c() / 32.0;
        double a5 = (double)s2CPacketSpawnGlobalEntity.func_149049_f() / 32.0;
        EntityLightningBolt a6 = null;
        if (s2CPacketSpawnGlobalEntity.func_149053_g() == 1) {
            a6 = new EntityLightningBolt(a2.clientWorldController, a3, a4, a5);
        }
        if (a6 != null) {
            EntityLightningBolt entityLightningBolt = a6;
            S2CPacketSpawnGlobalEntity s2CPacketSpawnGlobalEntity2 = a;
            a6.timeUntilPortal = a.func_149050_e();
            a6.entityId = s2CPacketSpawnGlobalEntity2.func_149052_c();
            entityLightningBolt.chunkCoordZ = s2CPacketSpawnGlobalEntity2.func_149049_f();
            entityLightningBolt.prevDistanceWalkedModified = 0.0f;
            a6.stepHeight = 0.0f;
            a6.setEntityId(a.func_149051_d());
            a2.clientWorldController.addWeatherEffect(a6);
        }
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void handleStatistics(S37PacketStatistics s37PacketStatistics) {
        Iterator iterator;
        NetHandlerPlayClient a;
        void a2;
        void v0 = a2;
        NetHandlerPlayClient netHandlerPlayClient = a;
        PacketThreadUtil.checkThreadAndEnqueue((Packet)v0, netHandlerPlayClient, netHandlerPlayClient.gameController);
        boolean a3 = false;
        Iterator iterator2 = iterator = v0.func_148974_c().entrySet().iterator();
        while (iterator2.hasNext()) {
            Map.Entry a4 = iterator.next();
            StatBase a5 = (StatBase)a4.getKey();
            int a6 = (Integer)a4.getValue();
            if (a5.isAchievement() && a6 > 0) {
                if (a.field_147308_k && a.gameController.thePlayer.getStatFileWriter().readStat(a5) == 0) {
                    void a7;
                    Achievement achievement = (Achievement)a5;
                    NetHandlerPlayClient netHandlerPlayClient2 = a;
                    netHandlerPlayClient2.gameController.guiAchievement.displayAchievement((Achievement)a7);
                    netHandlerPlayClient2.gameController.getTwitchStream().func_152911_a(new MetadataAchievement((Achievement)a7), 0L);
                    if (a5 == AchievementList.openInventory) {
                        a.gameController.gameSettings.chatLinksPrompt = false;
                        a.gameController.gameSettings.loadOptions();
                    }
                }
                a3 = true;
            }
            a.gameController.thePlayer.getStatFileWriter().unlockAchievement(a.gameController.thePlayer, a5, a6);
            iterator2 = iterator;
        }
        if (!a.field_147308_k && !a3 && a.gameController.gameSettings.chatLinksPrompt) {
            a.gameController.guiAchievement.displayUnformattedAchievement(AchievementList.openInventory);
        }
        a.field_147308_k = true;
        if (a.gameController.currentScreen instanceof IProgressMeter) {
            ((IProgressMeter)((Object)a.gameController.currentScreen)).doneLoading();
        }
    }

    @Override
    public void handleSpawnPlayer(S0CPacketSpawnPlayer a) {
        EntityOtherPlayerMP entityOtherPlayerMP;
        NetHandlerPlayClient a2;
        S0CPacketSpawnPlayer s0CPacketSpawnPlayer = a;
        NetHandlerPlayClient netHandlerPlayClient = a2;
        PacketThreadUtil.checkThreadAndEnqueue(s0CPacketSpawnPlayer, netHandlerPlayClient, netHandlerPlayClient.gameController);
        double a3 = (double)s0CPacketSpawnPlayer.getCurrentItemID() / 32.0;
        double a4 = (double)s0CPacketSpawnPlayer.getY() / 32.0;
        double a5 = (double)s0CPacketSpawnPlayer.getX() / 32.0;
        float a6 = (float)(s0CPacketSpawnPlayer.getYaw() * 360) / 256.0f;
        float a7 = (float)(s0CPacketSpawnPlayer.getPitch() * 360) / 256.0f;
        EntityOtherPlayerMP a8 = new EntityOtherPlayerMP(a2.gameController.theWorld, a2.getPlayerInfo(a.getPlayer()).getGameProfile());
        new EntityOtherPlayerMP(a2.gameController.theWorld, a2.getPlayerInfo(a.getPlayer()).getGameProfile()).chasingPosY = a.getCurrentItemID();
        new EntityOtherPlayerMP(a2.gameController.theWorld, a2.getPlayerInfo(a.getPlayer()).getGameProfile()).inventoryContainer = new EntityOtherPlayerMP(a2.gameController.theWorld, a2.getPlayerInfo(a.getPlayer()).getGameProfile()).prevCameraPitch = (double)new EntityOtherPlayerMP(a2.gameController.theWorld, a2.getPlayerInfo(a.getPlayer()).getGameProfile()).chasingPosY;
        EntityOtherPlayerMP entityOtherPlayerMP2 = a8;
        entityOtherPlayerMP2.attackingPlayer = a.getY();
        entityOtherPlayerMP2.attributeMap = entityOtherPlayerMP2.attackingPlayer;
        entityOtherPlayerMP2.isItemInUse = entityOtherPlayerMP2.attributeMap;
        a8.renderYawOffset = a.getX();
        a8.landMovementFactor = a8.foodStats = (double)a8.renderYawOffset;
        int a9 = a.getEntityID();
        if (a9 == 0) {
            EntityOtherPlayerMP entityOtherPlayerMP3 = a8;
            entityOtherPlayerMP = entityOtherPlayerMP3;
            a8.inventory.mainInventory[entityOtherPlayerMP3.inventory.currentItem] = null;
        } else {
            EntityOtherPlayerMP entityOtherPlayerMP4 = a8;
            entityOtherPlayerMP = entityOtherPlayerMP4;
            entityOtherPlayerMP4.inventory.mainInventory[a8.inventory.currentItem] = new ItemStack(Item.getItemById(a9), 1, 0);
        }
        entityOtherPlayerMP.setPositionAndRotation(a3, a4, a5, a6, a7);
        S0CPacketSpawnPlayer s0CPacketSpawnPlayer2 = a;
        a2.clientWorldController.addEntityToWorld(s0CPacketSpawnPlayer2.getZ(), a8);
        List a10 = s0CPacketSpawnPlayer2.func_148944_c();
        if (a10 != null) {
            a8.getDataWatcher().updateWatchedObjectsFromList(a10);
        }
    }

    @Override
    public void handlePlayerPosLook(S08PacketPlayerPosLook a) {
        S08PacketPlayerPosLook s08PacketPlayerPosLook;
        S08PacketPlayerPosLook s08PacketPlayerPosLook2;
        S08PacketPlayerPosLook s08PacketPlayerPosLook3;
        NetHandlerPlayClient a2;
        S08PacketPlayerPosLook s08PacketPlayerPosLook4 = a;
        S08PacketPlayerPosLook s08PacketPlayerPosLook5 = a;
        NetHandlerPlayClient netHandlerPlayClient = a2;
        PacketThreadUtil.checkThreadAndEnqueue(s08PacketPlayerPosLook5, netHandlerPlayClient, netHandlerPlayClient.gameController);
        EntityPlayerSP a3 = a2.gameController.thePlayer;
        double a4 = s08PacketPlayerPosLook4.getX();
        double a5 = s08PacketPlayerPosLook5.getZ();
        double a6 = s08PacketPlayerPosLook4.getY();
        float a7 = s08PacketPlayerPosLook4.getYaw();
        float a8 = s08PacketPlayerPosLook4.getPitch();
        if (s08PacketPlayerPosLook4.func_179834_f().contains((Object)S08PacketPlayerPosLook$EnumFlags.X)) {
            a4 += a3.movedDistance;
            s08PacketPlayerPosLook3 = a;
        } else {
            a3.flyToggleTimer = (int)0.0;
            s08PacketPlayerPosLook3 = a;
        }
        if (s08PacketPlayerPosLook3.func_179834_f().contains((Object)S08PacketPlayerPosLook$EnumFlags.Z)) {
            a5 += a3.renderOffsetY;
            s08PacketPlayerPosLook2 = a;
        } else {
            a3.itemInUseCount = (int)0.0;
            s08PacketPlayerPosLook2 = a;
        }
        if (s08PacketPlayerPosLook2.func_179834_f().contains((Object)S08PacketPlayerPosLook$EnumFlags.X_ROT)) {
            a6 += a3.limbSwingAmount;
            s08PacketPlayerPosLook = a;
        } else {
            a3.prevPosX = 0.0;
            s08PacketPlayerPosLook = a;
        }
        if (s08PacketPlayerPosLook.func_179834_f().contains((Object)S08PacketPlayerPosLook$EnumFlags.Y_ROT)) {
            a8 += a3.isJumping;
        }
        if (a.func_179834_f().contains((Object)S08PacketPlayerPosLook$EnumFlags.Y)) {
            a7 += a3.experienceTotal;
        }
        a3.setPositionAndRotation(a4, a5, a6, a7, a8);
        NetHandlerPlayClient netHandlerPlayClient2 = a2;
        EntityPlayerSP entityPlayerSP = a3;
        netHandlerPlayClient2.netManager.sendPacket(new C03PacketPlayer$C06PacketPlayerPosLook(a3.movedDistance, a3.getEntityBoundingBox().minZ, a3.limbSwingAmount, entityPlayerSP.experienceTotal, entityPlayerSP.isJumping, false));
        if (!netHandlerPlayClient2.doneLoadingTerrain) {
            a2.gameController.thePlayer.inventoryContainer = (double)a2.gameController.thePlayer.statWriter;
            a2.gameController.thePlayer.moveForward = a2.gameController.thePlayer.renderOffsetY;
            a2.gameController.thePlayer.landMovementFactor = a2.gameController.thePlayer.limbSwingAmount;
            a2.doneLoadingTerrain = true;
            a2.gameController.displayGuiScreen(null);
        }
    }

    @Override
    public void handlePlayerListItem(S38PacketPlayerListItem a) {
        NetHandlerPlayClient a2;
        S38PacketPlayerListItem s38PacketPlayerListItem = a;
        NetHandlerPlayClient netHandlerPlayClient = a2;
        PacketThreadUtil.checkThreadAndEnqueue(s38PacketPlayerListItem, netHandlerPlayClient, netHandlerPlayClient.gameController);
        for (S38PacketPlayerListItem$AddPlayerData a3 : s38PacketPlayerListItem.func_179767_a()) {
            if (a.func_179768_b() == S38PacketPlayerListItem$Action.UPDATE_GAME_MODE) {
                a2.playerInfoMap.remove(a3.getProfile().getId());
                continue;
            }
            NetworkPlayerInfo a4 = (NetworkPlayerInfo)a2.playerInfoMap.get(a3.getProfile().getId());
            if (a.func_179768_b() == S38PacketPlayerListItem$Action.ADD_PLAYER) {
                a4 = new NetworkPlayerInfo(a3);
                a2.playerInfoMap.put(a4.getGameProfile().getId(), a4);
            }
            if (a4 == null) continue;
            switch (NetHandlerPlayClient$4.field_178885_a[a.func_179768_b().ordinal()]) {
                case 1: {
                    NetworkPlayerInfo networkPlayerInfo = a4;
                    while (false) {
                    }
                    S38PacketPlayerListItem$AddPlayerData s38PacketPlayerListItem$AddPlayerData = a3;
                    networkPlayerInfo.setGameType(s38PacketPlayerListItem$AddPlayerData.getGameMode());
                    networkPlayerInfo.func_178857_c(s38PacketPlayerListItem$AddPlayerData.getPing());
                    break;
                }
                case 2: {
                    a4.setGameType(a3.getGameMode());
                    break;
                }
                case 3: {
                    a4.func_178857_c(a3.getPing());
                    break;
                }
                case 4: {
                    a4.setDisplayName(a3.getDisplayName());
                }
            }
        }
    }

    @Override
    public void handleEntityEffect(S1DPacketEntityEffect a) {
        NetHandlerPlayClient a2;
        NetHandlerPlayClient netHandlerPlayClient = a2;
        PacketThreadUtil.checkThreadAndEnqueue(a, netHandlerPlayClient, netHandlerPlayClient.gameController);
        Entity a3 = netHandlerPlayClient.clientWorldController.getEntityByID(a.getDuration());
        if (a3 instanceof EntityLivingBase) {
            PotionEffect a4 = new PotionEffect(a.getEffectId(), a.getEntityId(), a.getAmplifier(), false, a.func_149429_c());
            a4.setSplashPotion(a.func_179707_f());
            ((EntityLivingBase)a3).onFinishedPotionEffect(a4);
        }
    }

    @Override
    public void handlePlayerAbilities(S39PacketPlayerAbilities a) {
        NetHandlerPlayClient a2;
        NetHandlerPlayClient netHandlerPlayClient = a2;
        PacketThreadUtil.checkThreadAndEnqueue(a, netHandlerPlayClient, netHandlerPlayClient.gameController);
        EntityPlayerSP entityPlayerSP = netHandlerPlayClient.gameController.thePlayer;
        entityPlayerSP.capabilities.disableDamage = a.isCreativeMode();
        entityPlayerSP.capabilities.isCreativeMode = a.isAllowFlying();
        entityPlayerSP.capabilities.allowFlying = a.isFlying();
        entityPlayerSP.capabilities.isFlying = a.isInvulnerable();
        entityPlayerSP.capabilities.setFlySpeed(a.getFlySpeed());
        entityPlayerSP.capabilities.setPlayerWalkSpeed(a.getWalkSpeed());
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void handleEntityHeadLook(S19PacketEntityHeadLook s19PacketEntityHeadLook) {
        NetHandlerPlayClient a;
        void a2;
        void v0 = a2;
        NetHandlerPlayClient netHandlerPlayClient = a;
        PacketThreadUtil.checkThreadAndEnqueue((Packet)v0, netHandlerPlayClient, netHandlerPlayClient.gameController);
        Entity a3 = v0.getEntity(this.clientWorldController);
        if (a3 != null) {
            a3.setRotationYawHead((float)(a2.getYaw() * 360) / 256.0f);
        }
    }

    @Override
    public void handleSoundEffect(S29PacketSoundEffect a) {
        NetHandlerPlayClient a2;
        NetHandlerPlayClient netHandlerPlayClient = a2;
        PacketThreadUtil.checkThreadAndEnqueue(a, netHandlerPlayClient, netHandlerPlayClient.gameController);
        netHandlerPlayClient.gameController.theWorld.playSound(a.getY(), a.getZ(), a.getX(), a.getSoundName(), a.getPitch(), a.getVolume(), false);
    }

    public Collection getPlayerInfoMap() {
        NetHandlerPlayClient a;
        return a.playerInfoMap.values();
    }

    public GameProfile getGameProfile() {
        NetHandlerPlayClient a;
        return a.profile;
    }

    @Override
    public void handleParticles(S2APacketParticles a) {
        int a2;
        NetHandlerPlayClient a3;
        S2APacketParticles s2APacketParticles = a;
        NetHandlerPlayClient netHandlerPlayClient = a3;
        PacketThreadUtil.checkThreadAndEnqueue(s2APacketParticles, netHandlerPlayClient, netHandlerPlayClient.gameController);
        if (s2APacketParticles.getParticleCount() == 0) {
            S2APacketParticles s2APacketParticles2 = a;
            S2APacketParticles s2APacketParticles3 = a;
            double a4 = s2APacketParticles2.getZOffset() * s2APacketParticles3.getParticleSpeed();
            double a5 = s2APacketParticles2.getZOffset() * a.getYOffset();
            double a6 = s2APacketParticles3.getZOffset() * a.getXOffset();
            try {
                a3.clientWorldController.spawnParticle(a.getParticleType(), a.isLongDistance(), a.getXCoordinate(), a.getZCoordinate(), a.getYCoordinate(), a4, a5, a6, a.getParticleArgs());
                return;
            }
            catch (Throwable a7) {
                logger.warn(new StringBuilder().insert(0, "Could not spawn particle effect ").append((Object)a.getParticleType()).toString());
                return;
            }
        }
        int n = a2 = 0;
        while (n < a.getParticleCount()) {
            NetHandlerPlayClient netHandlerPlayClient2 = a3;
            double a8 = netHandlerPlayClient2.avRandomizer.nextGaussian() * (double)a.getParticleSpeed();
            double a9 = netHandlerPlayClient2.avRandomizer.nextGaussian() * (double)a.getYOffset();
            double a10 = netHandlerPlayClient2.avRandomizer.nextGaussian() * (double)a.getXOffset();
            double a11 = netHandlerPlayClient2.avRandomizer.nextGaussian() * (double)a.getZOffset();
            double a12 = netHandlerPlayClient2.avRandomizer.nextGaussian() * (double)a.getZOffset();
            double a13 = netHandlerPlayClient2.avRandomizer.nextGaussian() * (double)a.getZOffset();
            try {
                a3.clientWorldController.spawnParticle(a.getParticleType(), a.isLongDistance(), a.getXCoordinate() + a8, a.getZCoordinate() + a9, a.getYCoordinate() + a10, a11, a12, a13, a.getParticleArgs());
            }
            catch (Throwable a14) {
                logger.warn(new StringBuilder().insert(0, "Could not spawn particle effect ").append((Object)a.getParticleType()).toString());
                return;
            }
            n = ++a2;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void handleEntityMovement(S14PacketEntity s14PacketEntity) {
        NetHandlerPlayClient a;
        void a2;
        void v0 = a2;
        NetHandlerPlayClient netHandlerPlayClient = a;
        PacketThreadUtil.checkThreadAndEnqueue((Packet)v0, netHandlerPlayClient, netHandlerPlayClient.gameController);
        Entity a3 = v0.getEntity(this.clientWorldController);
        if (a3 != null) {
            void a4;
            float a5;
            Entity entity = a3;
            entity.timeUntilPortal += a2.func_149064_e();
            entity.entityId += a2.func_149061_d();
            entity.chunkCoordZ += a2.func_149066_f();
            double a6 = (double)entity.timeUntilPortal / 32.0;
            double a7 = (double)entity.entityId / 32.0;
            double a8 = (double)entity.chunkCoordZ / 32.0;
            float f = a2.func_149060_h() ? (float)(a2.func_149063_g() * 360) / 256.0f : (a5 = a3.prevDistanceWalkedModified);
            float f2 = a2.func_149060_h() ? (float)(a2.func_149062_c() * 360) / 256.0f : a3.stepHeight;
            a3.setPositionAndRotation2(a6, a7, a8, a5, (float)a4, 3, false);
            a3.isCollidedHorizontally = a2.getOnGround();
        }
    }

    public void addToSendQueue(Packet a) {
        NetHandlerPlayClient a2;
        a2.netManager.sendPacket(a);
    }

    @Override
    public void handleCollectItem(S0DPacketCollectItem a) {
        NetHandlerPlayClient a2;
        NetHandlerPlayClient netHandlerPlayClient = a2;
        PacketThreadUtil.checkThreadAndEnqueue(a, netHandlerPlayClient, a2.gameController);
        Entity a3 = netHandlerPlayClient.clientWorldController.getEntityByID(a.getEntityID());
        EntityLivingBase a4 = (EntityLivingBase)netHandlerPlayClient.clientWorldController.getEntityByID(a.getCollectedItemEntityID());
        if (a4 == null) {
            a4 = a2.gameController.thePlayer;
        }
        if (a3 != null) {
            NetHandlerPlayClient netHandlerPlayClient2;
            if (a3 instanceof EntityXPOrb) {
                NetHandlerPlayClient netHandlerPlayClient3 = a2;
                netHandlerPlayClient2 = netHandlerPlayClient3;
                netHandlerPlayClient3.clientWorldController.playSoundAtEntity(a3, "random.orb", 0.2f, ((a2.avRandomizer.nextFloat() - a2.avRandomizer.nextFloat()) * 0.7f + 1.0f) * 2.0f);
            } else {
                NetHandlerPlayClient netHandlerPlayClient4 = a2;
                netHandlerPlayClient2 = netHandlerPlayClient4;
                netHandlerPlayClient4.clientWorldController.playSoundAtEntity(a3, "random.pop", 0.2f, ((a2.avRandomizer.nextFloat() - a2.avRandomizer.nextFloat()) * 0.7f + 1.0f) * 2.0f);
            }
            netHandlerPlayClient2.gameController.effectRenderer.moveToAlphaLayer(new EntityPickupFX((World)a2.clientWorldController, a3, a4, 0.5f));
            a2.clientWorldController.removeEntityFromWorld(a.getEntityID());
        }
    }

    @Override
    public void handleHeldItemChange(S09PacketHeldItemChange a) {
        NetHandlerPlayClient a2;
        S09PacketHeldItemChange s09PacketHeldItemChange = a;
        NetHandlerPlayClient netHandlerPlayClient = a2;
        PacketThreadUtil.checkThreadAndEnqueue(s09PacketHeldItemChange, netHandlerPlayClient, netHandlerPlayClient.gameController);
        if (s09PacketHeldItemChange.getHeldItemHotbarIndex() >= 0 && a.getHeldItemHotbarIndex() < InventoryPlayer.getTotalArmorValue()) {
            a2.gameController.thePlayer.inventory.currentItem = a.getHeldItemHotbarIndex();
        }
    }

    @Override
    public void handleBlockBreakAnim(S25PacketBlockBreakAnim a) {
        NetHandlerPlayClient a2;
        NetHandlerPlayClient netHandlerPlayClient = a2;
        PacketThreadUtil.checkThreadAndEnqueue(a, netHandlerPlayClient, netHandlerPlayClient.gameController);
        netHandlerPlayClient.gameController.theWorld.sendBlockBreakProgress(a.getBreakerId(), a.getPosition(), a.getProgress());
    }

    @Override
    public void handleDisconnect(S40PacketDisconnect a) {
        NetHandlerPlayClient a2;
        a2.netManager.closeChannel(a.getReason());
    }

    @Override
    public void handleEntityTeleport(S18PacketEntityTeleport a) {
        NetHandlerPlayClient a2;
        NetHandlerPlayClient netHandlerPlayClient = a2;
        PacketThreadUtil.checkThreadAndEnqueue(a, netHandlerPlayClient, netHandlerPlayClient.gameController);
        Entity a3 = netHandlerPlayClient.clientWorldController.getEntityByID(a.getY());
        if (a3 != null) {
            Entity entity;
            Entity entity2 = a3;
            S18PacketEntityTeleport s18PacketEntityTeleport = a;
            a3.timeUntilPortal = s18PacketEntityTeleport.getZ();
            a3.entityId = s18PacketEntityTeleport.getX();
            a3.chunkCoordZ = a.getEntityId();
            double a4 = (double)a3.timeUntilPortal / 32.0;
            double a5 = (double)entity2.entityId / 32.0;
            double a6 = (double)entity2.chunkCoordZ / 32.0;
            float a7 = (float)(a.getPitch() * 360) / 256.0f;
            float a8 = (float)(a.getYaw() * 360) / 256.0f;
            if (Math.abs(entity2.lastTickPosX - a4) < 0.03125 && Math.abs(a3.motionY - a5) < 0.015625 && Math.abs(a3.posZ - a6) < 0.03125) {
                Entity entity3 = a3;
                entity = entity3;
                Entity entity4 = a3;
                entity4.setPositionAndRotation2(entity3.lastTickPosX, entity4.motionY, a3.posZ, a7, a8, 3, true);
            } else {
                Entity entity5 = a3;
                entity = entity5;
                entity5.setPositionAndRotation2(a4, a5, a6, a7, a8, 3, true);
            }
            entity.isCollidedHorizontally = a.getOnGround();
        }
    }

    @Override
    public void handleMaps(S34PacketMaps a) {
        NetHandlerPlayClient a2;
        S34PacketMaps s34PacketMaps = a;
        NetHandlerPlayClient netHandlerPlayClient = a2;
        PacketThreadUtil.checkThreadAndEnqueue(s34PacketMaps, netHandlerPlayClient, netHandlerPlayClient.gameController);
        MapData a3 = ItemMap.loadMapData(s34PacketMaps.getMapId(), a2.gameController.theWorld);
        s34PacketMaps.setMapdataTo(a3);
        a2.gameController.entityRenderer.getMapItemRenderer().updateMapTexture(a3);
    }

    @Override
    public void handleRespawn(S07PacketRespawn a) {
        NetHandlerPlayClient a2;
        S07PacketRespawn s07PacketRespawn = a;
        NetHandlerPlayClient netHandlerPlayClient = a2;
        PacketThreadUtil.checkThreadAndEnqueue(s07PacketRespawn, netHandlerPlayClient, netHandlerPlayClient.gameController);
        if (s07PacketRespawn.getDimensionID() != a2.gameController.thePlayer.experience) {
            NetHandlerPlayClient netHandlerPlayClient2 = a2;
            netHandlerPlayClient2.doneLoadingTerrain = false;
            Scoreboard a3 = netHandlerPlayClient2.clientWorldController.getScoreboard();
            NetHandlerPlayClient netHandlerPlayClient3 = a2;
            NetHandlerPlayClient netHandlerPlayClient4 = a2;
            a2.clientWorldController = new WorldClient(a2, new WorldSettings(0L, a.getGameType(), false, a2.gameController.theWorld.getWorldInfo().areCommandsAllowed(), a.getWorldType()), a.getDimensionID(), a.getDifficulty(), a2.gameController.mcProfiler);
            netHandlerPlayClient2.clientWorldController.setWorldScoreboard(a3);
            netHandlerPlayClient2.gameController.loadWorld(a2.clientWorldController);
            netHandlerPlayClient2.gameController.thePlayer.experience = a.getDimensionID();
            netHandlerPlayClient2.gameController.displayGuiScreen(new GuiDownloadTerrain(a2));
        }
        NetHandlerPlayClient netHandlerPlayClient5 = a2;
        netHandlerPlayClient5.gameController.setDimensionAndSpawnPlayer(a.getDimensionID());
        netHandlerPlayClient5.gameController.playerController.setGameType(a.getGameType());
        SafeRepresenter$RepresentEnum.method238(new RespawnEvent());
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void handleUpdateScore(S3CPacketUpdateScore s3CPacketUpdateScore) {
        void a;
        NetHandlerPlayClient netHandlerPlayClient = this;
        PacketThreadUtil.checkThreadAndEnqueue(s3CPacketUpdateScore, netHandlerPlayClient, netHandlerPlayClient.gameController);
        Scoreboard a2 = netHandlerPlayClient.clientWorldController.getScoreboard();
        void v1 = a;
        ScoreObjective a3 = a2.getObjective(v1.getPlayerName());
        if (v1.getScoreAction() == S3CPacketUpdateScore$Action.CHANGE) {
            a2.getValueFromObjective(a.getObjectiveName(), a3).setScorePoints(a.getScoreValue());
            return;
        }
        if (a.getScoreAction() == S3CPacketUpdateScore$Action.REMOVE) {
            if (StringUtils.isNullOrEmpty(a.getPlayerName())) {
                a2.func_178820_a(a.getObjectiveName(), null);
                return;
            }
            if (a3 != null) {
                a2.func_178820_a(a.getObjectiveName(), a3);
            }
        }
    }

    @Override
    public void handleResourcePack(S48PacketResourcePackSend a) {
        NetHandlerPlayClient a2;
        S48PacketResourcePackSend s48PacketResourcePackSend = a;
        String a3 = s48PacketResourcePackSend.getHash();
        String a4 = s48PacketResourcePackSend.getURL();
        if (a3.startsWith("level://")) {
            File a5 = new File(a2.gameController.fileResourcepacks, "saves");
            String a6 = a3.substring("level://".length());
            File a7 = new File(a5, a6);
            if (a7.isFile()) {
                NetHandlerPlayClient netHandlerPlayClient = a2;
                netHandlerPlayClient.netManager.sendPacket(new C19PacketResourcePackStatus(a4, C19PacketResourcePackStatus$Action.SUCCESSFULLY_LOADED));
                Futures.addCallback((ListenableFuture)netHandlerPlayClient.gameController.getResourcePackRepository().setResourcePackInstance(a7), (FutureCallback)new NetHandlerPlayClient$2(a2, a4));
                return;
            }
            a2.netManager.sendPacket(new C19PacketResourcePackStatus(a4, C19PacketResourcePackStatus$Action.FAILED_DOWNLOAD));
            return;
        }
        if (a2.gameController.getCurrentServerData() != null && a2.gameController.getCurrentServerData().getResourceMode() == ServerData$ServerResourceMode.DISABLED) {
            NetHandlerPlayClient netHandlerPlayClient = a2;
            netHandlerPlayClient.netManager.sendPacket(new C19PacketResourcePackStatus(a4, C19PacketResourcePackStatus$Action.SUCCESSFULLY_LOADED));
            Futures.addCallback((ListenableFuture)netHandlerPlayClient.gameController.getResourcePackRepository().downloadResourcePack(a3, a4), (FutureCallback)new NetHandlerPlayClient$1(a2, a4));
            return;
        }
        if (a2.gameController.getCurrentServerData() != null && a2.gameController.getCurrentServerData().getResourceMode() != ServerData$ServerResourceMode.ENABLED) {
            a2.netManager.sendPacket(new C19PacketResourcePackStatus(a4, C19PacketResourcePackStatus$Action.DECLINED));
            return;
        }
        a2.gameController.addScheduledTask(new NetHandlerPlayClient$3(a2, a4, a3));
    }

    @Override
    public void onDisconnect(IChatComponent a) {
        GuiMainMenu guiMainMenu;
        NetHandlerPlayClient a2;
        a2.gameController.loadWorld(null);
        if (a2.guiScreenServer != null) {
            if (a2.guiScreenServer instanceof GuiScreenRealmsProxy) {
                a2.gameController.displayGuiScreen(new DisconnectedRealmsScreen(((GuiScreenRealmsProxy)a2.guiScreenServer).func_154321_a(), "disconnect.lost", a).getProxy());
                return;
            }
            a2.gameController.displayGuiScreen(new GuiDisconnected(a2.guiScreenServer, "disconnect.lost", a));
            return;
        }
        Minecraft minecraft = a2.gameController;
        guiMainMenu.<clinit>();
        minecraft.displayGuiScreen(new GuiDisconnected(new GuiMultiplayer(guiMainMenu), "disconnect.lost", a));
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void handleSpawnExperienceOrb(S11PacketSpawnExperienceOrb a) {
        void a2;
        NetHandlerPlayClient a3;
        NetHandlerPlayClient netHandlerPlayClient = a3;
        PacketThreadUtil.checkThreadAndEnqueue(a, netHandlerPlayClient, netHandlerPlayClient.gameController);
        EntityXPOrb entityXPOrb = new EntityXPOrb(a3.clientWorldController, (double)a.getEntityID() / 32.0, (double)a.getX() / 32.0, (double)a.getY() / 32.0, a.getXPValue());
        void v1 = a2;
        S11PacketSpawnExperienceOrb s11PacketSpawnExperienceOrb = a;
        a2.timeUntilPortal = a.getEntityID();
        a2.entityId = s11PacketSpawnExperienceOrb.getX();
        v1.chunkCoordZ = s11PacketSpawnExperienceOrb.getY();
        v1.prevDistanceWalkedModified = 0.0f;
        a2.stepHeight = 0.0f;
        a2.setEntityId(a.getZ());
        a3.clientWorldController.addEntityToWorld(a.getZ(), (Entity)a2);
    }

    @Override
    public void handleChunkData(S21PacketChunkData a) {
        NetHandlerPlayClient a2;
        S21PacketChunkData s21PacketChunkData = a;
        NetHandlerPlayClient netHandlerPlayClient = a2;
        PacketThreadUtil.checkThreadAndEnqueue(s21PacketChunkData, netHandlerPlayClient, netHandlerPlayClient.gameController);
        if (s21PacketChunkData.func_149274_i()) {
            if (a.getChunkX() == 0) {
                a2.clientWorldController.doPreChunk(a.getChunkZ(), a.getExtractedSize(), false);
                return;
            }
            a2.clientWorldController.doPreChunk(a.getChunkZ(), a.getExtractedSize(), true);
        }
        NetHandlerPlayClient netHandlerPlayClient2 = a2;
        netHandlerPlayClient2.clientWorldController.invalidateBlockReceiveRegion(a.getChunkZ() << 4, 0, a.getExtractedSize() << 4, (a.getChunkZ() << 4) + 15, 256, (a.getExtractedSize() << 4) + 15);
        Chunk a3 = netHandlerPlayClient2.clientWorldController.getChunkFromChunkCoords(a.getChunkZ(), a.getExtractedSize());
        a3.fillChunk(a.func_149272_d(), a.getChunkX(), a.func_149274_i());
        netHandlerPlayClient2.clientWorldController.markBlockRangeForRenderUpdate(a.getChunkZ() << 4, 0, a.getExtractedSize() << 4, (a.getChunkZ() << 4) + 15, 256, (a.getExtractedSize() << 4) + 15);
        if (!a.func_149274_i() || !(a2.clientWorldController.provider instanceof WorldProviderSurface)) {
            a3.setChunkModified();
        }
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void handleUpdateSign(S33PacketUpdateSign s33PacketUpdateSign) {
        TileEntity a;
        void a2;
        NetHandlerPlayClient a3;
        NetHandlerPlayClient netHandlerPlayClient = a3;
        PacketThreadUtil.checkThreadAndEnqueue((Packet)a2, netHandlerPlayClient, a3.gameController);
        boolean a4 = false;
        if (netHandlerPlayClient.gameController.theWorld.isWater(a2.getPos()) && (a = a3.gameController.theWorld.getTileEntity(a2.getPos())) instanceof TileEntitySign) {
            TileEntitySign a5 = (TileEntitySign)a;
            if (a5.getIsEditable()) {
                TileEntitySign tileEntitySign = a5;
                System.arraycopy(a2.getLines(), 0, tileEntitySign.signText, 0, 4);
                tileEntitySign.updateContainingBlockInfo();
            }
            a4 = true;
        }
        if (!a4 && a3.gameController.thePlayer != null) {
            a3.gameController.thePlayer.addChatMessage(new ChatComponentText(new StringBuilder().insert(0, "Unable to locate sign at ").append(a2.getPos().getY()).append(", ").append(a2.getPos().getX()).append(", ").append(a2.getPos().getZ()).toString()));
        }
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void handleWorldBorder(S44PacketWorldBorder s44PacketWorldBorder) {
        NetHandlerPlayClient a;
        void a2;
        void v0 = a2;
        NetHandlerPlayClient netHandlerPlayClient = a;
        PacketThreadUtil.checkThreadAndEnqueue((Packet)v0, netHandlerPlayClient, netHandlerPlayClient.gameController);
        v0.func_179788_a(this.clientWorldController.getWorldBorder());
    }

    @Override
    public void handleTabComplete(S3APacketTabComplete a) {
        NetHandlerPlayClient a2;
        S3APacketTabComplete s3APacketTabComplete = a;
        NetHandlerPlayClient netHandlerPlayClient = a2;
        PacketThreadUtil.checkThreadAndEnqueue(s3APacketTabComplete, netHandlerPlayClient, netHandlerPlayClient.gameController);
        String[] a3 = s3APacketTabComplete.func_149630_c();
        if (a2.gameController.currentScreen instanceof GuiChat) {
            ((GuiChat)a2.gameController.currentScreen).onAutocompleteResponse(a3);
        }
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void handleSetSlot(S2FPacketSetSlot s2FPacketSetSlot) {
        Object a;
        NetHandlerPlayClient a2;
        void a3;
        void v0 = a3;
        NetHandlerPlayClient netHandlerPlayClient = a2;
        PacketThreadUtil.checkThreadAndEnqueue((Packet)v0, netHandlerPlayClient, netHandlerPlayClient.gameController);
        EntityPlayerSP a4 = this.gameController.thePlayer;
        if (v0.func_149175_c() == -1) {
            a4.inventory.setItemStack(a3.func_149174_e());
            return;
        }
        boolean a5 = false;
        if (a2.gameController.currentScreen instanceof GuiContainerCreative) {
            a = (GuiContainerCreative)a2.gameController.currentScreen;
            a5 = ((GuiContainerCreative)a).getSelectedTabIndex() != CreativeTabs.tabTools.getTabIndex();
        }
        if (a3.func_149175_c() == 0) {
            if (a3.func_149173_d() >= 36) {
                if (a3.func_149173_d() < 45) {
                    a = a4.openContainer.getSlot(a3.func_149173_d()).getStack();
                    if (a3.func_149174_e() != null && (a == null || ((ItemStack)a).itemDamage < a3.func_149174_e().itemDamage)) {
                        a3.func_149174_e().stackSize = 5;
                    }
                    a4.openContainer.putStackInSlot(a3.func_149173_d(), a3.func_149174_e());
                    return;
                }
            }
        }
        if (!(a3.func_149175_c() != a4.inventoryContainer.dragMode || a3.func_149175_c() == 0 && a5)) {
            a4.inventoryContainer.putStackInSlot(a3.func_149173_d(), a3.func_149174_e());
        }
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void handleWindowItems(S30PacketWindowItems s30PacketWindowItems) {
        NetHandlerPlayClient a;
        void a2;
        void v0 = a2;
        NetHandlerPlayClient netHandlerPlayClient = a;
        PacketThreadUtil.checkThreadAndEnqueue((Packet)v0, netHandlerPlayClient, netHandlerPlayClient.gameController);
        EntityPlayerSP a3 = this.gameController.thePlayer;
        if (v0.func_148911_c() == 0) {
            a3.openContainer.putStacksInSlots(a2.getItemStacks());
            return;
        }
        if (a2.func_148911_c() == a3.inventoryContainer.dragMode) {
            a3.inventoryContainer.putStacksInSlots(a2.getItemStacks());
        }
    }

    @Override
    public void handleEntityEquipment(S04PacketEntityEquipment a) {
        NetHandlerPlayClient a2;
        NetHandlerPlayClient netHandlerPlayClient = a2;
        PacketThreadUtil.checkThreadAndEnqueue(a, netHandlerPlayClient, netHandlerPlayClient.gameController);
        Entity a3 = netHandlerPlayClient.clientWorldController.getEntityByID(a.getEquipmentSlot());
        if (a3 != null) {
            a3.setCurrentItemOrArmor(a.getEntityID(), a.getItemStack());
        }
    }

    @Override
    public void handleEntityVelocity(S12PacketEntityVelocity a) {
        NetHandlerPlayClient a2;
        NetHandlerPlayClient netHandlerPlayClient = a2;
        PacketThreadUtil.checkThreadAndEnqueue(a, netHandlerPlayClient, netHandlerPlayClient.gameController);
        Entity a3 = netHandlerPlayClient.clientWorldController.getEntityByID(a.getMotionZ());
        if (a3 != null) {
            a3.moveEntity((double)a.getMotionX() / 8000.0, (double)a.getEntityID() / 8000.0, (double)a.getMotionY() / 8000.0);
        }
    }
}

