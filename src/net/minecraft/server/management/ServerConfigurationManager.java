/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 *  com.google.common.collect.Sets
 *  com.mojang.authlib.GameProfile
 *  io.netty.buffer.Unpooled
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.minecraft.server.management;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.mojang.authlib.GameProfile;
import io.netty.buffer.Unpooled;
import java.io.File;
import java.net.SocketAddress;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.player.PlayerCapabilities;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.NetHandlerPlayServer;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.server.S01PacketJoinGame;
import net.minecraft.network.play.server.S02PacketChat;
import net.minecraft.network.play.server.S03PacketTimeUpdate;
import net.minecraft.network.play.server.S07PacketRespawn;
import net.minecraft.network.play.server.S09PacketHeldItemChange;
import net.minecraft.network.play.server.S1DPacketEntityEffect;
import net.minecraft.network.play.server.S1FPacketSetExperience;
import net.minecraft.network.play.server.S2BPacketChangeGameState;
import net.minecraft.network.play.server.S36PacketSignEditorOpen;
import net.minecraft.network.play.server.S38PacketPlayerListItem;
import net.minecraft.network.play.server.S38PacketPlayerListItem$Action;
import net.minecraft.network.play.server.S39PacketPlayerAbilities;
import net.minecraft.network.play.server.S3EPacketTeams;
import net.minecraft.network.play.server.S3FPacketCustomPayload;
import net.minecraft.network.play.server.S41PacketServerDifficulty;
import net.minecraft.network.play.server.S44PacketWorldBorder;
import net.minecraft.network.play.server.S44PacketWorldBorder$Action;
import net.minecraft.potion.PotionEffect;
import net.minecraft.scoreboard.ScoreObjective;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.scoreboard.ServerScoreboard;
import net.minecraft.scoreboard.Team;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.management.BanList;
import net.minecraft.server.management.IPBanEntry;
import net.minecraft.server.management.ItemInWorldManager;
import net.minecraft.server.management.PlayerManager;
import net.minecraft.server.management.PlayerProfileCache;
import net.minecraft.server.management.ServerConfigurationManager$1;
import net.minecraft.server.management.UserListBans;
import net.minecraft.server.management.UserListBansEntry;
import net.minecraft.server.management.UserListOps;
import net.minecraft.server.management.UserListOpsEntry;
import net.minecraft.server.management.UserListWhitelist;
import net.minecraft.server.management.UserListWhitelistEntry;
import net.minecraft.stats.StatList;
import net.minecraft.stats.StatisticsFile;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraft.world.WorldSettings$GameType;
import net.minecraft.world.border.WorldBorder;
import net.minecraft.world.demo.DemoWorldManager;
import net.minecraft.world.storage.IPlayerFileData;
import net.minecraft.world.storage.WorldInfo;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public abstract class ServerConfigurationManager {
    public static final File FILE_PLAYERBANS;
    private final List playerEntityList;
    private final Map uuidToPlayerMap;
    private boolean whiteListEnforced;
    public static final File FILE_IPBANS;
    private static final Logger logger;
    public static final File FILE_OPS;
    private IPlayerFileData playerNBTManagerObj;
    private final Map playerStatFiles;
    public int maxPlayers;
    private int viewDistance;
    private final BanList bannedIPs;
    private final UserListBans bannedPlayers;
    private boolean commandsAllowedForAll;
    private final UserListOps ops;
    private final UserListWhitelist whiteListedPlayers;
    private final MinecraftServer mcServer;
    private WorldSettings$GameType gameType;
    public static final File FILE_WHITELIST;
    private static final SimpleDateFormat dateFormat;
    private int playerPingIndex;

    public int getEntityViewDistance() {
        ServerConfigurationManager a;
        return a.playerEntityList.size();
    }

    public void sendPacketToAllPlayersInDimension(Packet a, int a2) {
        ServerConfigurationManager a3;
        int a4;
        int n = a4 = 0;
        while (n < a3.playerEntityList.size()) {
            EntityPlayerMP a5 = (EntityPlayerMP)a3.playerEntityList.get(a4);
            if (a5.experience == a2) {
                a5.playerNetServerHandler.sendPacket(a);
            }
            n = ++a4;
        }
    }

    public void setWhiteListEnabled(boolean a) {
        a.whiteListEnforced = a;
    }

    public void sendToAllNear(double a, double a2, double a3, double a4, int a5, Packet a6) {
        ServerConfigurationManager a7;
        a7.sendToAllNearExcept(null, a, a2, a3, a4, a5, a6);
    }

    public void addOp(GameProfile a) {
        ServerConfigurationManager a2;
        a2.ops.removeEntry(a);
    }

    public NBTTagCompound getHostPlayerData() {
        return null;
    }

    /*
     * WARNING - void declaration
     */
    public void initializeConnectionToPlayer(NetworkManager a, EntityPlayerMP a2) {
        void a3;
        Iterator iterator;
        ChatComponentTranslation chatComponentTranslation;
        ChatComponentTranslation a4;
        void a5;
        void a6;
        ServerConfigurationManager a7;
        GameProfile a8 = a2.getGameProfile();
        PlayerProfileCache a9 = a7.mcServer.aF();
        GameProfile a10 = a9.getProfileByUUID(a8.getId());
        String string = a10 == null ? a8.getName() : a10.getName();
        a9.addEntry(a8);
        NBTTagCompound nBTTagCompound = a7.readPlayerDataFromFile(a2);
        EntityPlayerMP entityPlayerMP = a2;
        entityPlayerMP(a7.mcServer.a(entityPlayerMP.experience));
        entityPlayerMP.theItemInWorldManager.setWorld((WorldServer)a2.worldObj);
        String a11 = "local";
        if (a.getRemoteAddress() != null) {
            a11 = a.getRemoteAddress().toString();
        }
        logger.info(new StringBuilder().insert(0, a2.getName()).append("[").append(a11).append("] logged in with entity id ").append(a2.getPortalCooldown()).append(" at (").append((double)a2.mcServer).append(", ").append((double)a2.chatVisibility).append(", ").append((double)a2.loadedChunks).append(")").toString());
        ServerConfigurationManager serverConfigurationManager = a7;
        WorldServer a12 = serverConfigurationManager.mcServer.a(a2.experience);
        WorldInfo a13 = a12.getWorldInfo();
        BlockPos a14 = a12.getSpawnPoint();
        serverConfigurationManager.setPlayerGameTypeBasedOnOther(a2, null, a12);
        NetHandlerPlayServer netHandlerPlayServer = new NetHandlerPlayServer(a7.mcServer, a, a2);
        EntityPlayerMP entityPlayerMP2 = a2;
        void v3 = a6;
        a6.sendPacket(new S01PacketJoinGame(a2.getPortalCooldown(), a2.theItemInWorldManager.getGameType(), a13.areCommandsAllowed(), a12.provider.getAverageGroundLevel(), a12.getDifficulty(), a7.getViewDistance(), a13.getTerrainType(), a12.getGameRules().getBoolean("reducedDebugInfo")));
        v3.sendPacket(new S3FPacketCustomPayload("MC|Brand", new PacketBuffer(Unpooled.buffer()).writeString(a7.getServerInstance().V())));
        void v4 = a6;
        a6.sendPacket(new S41PacketServerDifficulty(a13.getDifficulty(), a13.isMapFeaturesEnabled()));
        void v5 = a6;
        v3.sendPacket(new S36PacketSignEditorOpen(a14));
        void v6 = a6;
        v3.sendPacket(new S39PacketPlayerAbilities((PlayerCapabilities)a2.managedPosX));
        void v7 = a6;
        v3.sendPacket(new S09PacketHeldItemChange(a2.inventory.currentItem));
        entityPlayerMP2.getStatFile().func_150877_d();
        entityPlayerMP2.getStatFile().sendAchievements(a2);
        a7.sendScoreboard((ServerScoreboard)a12.getScoreboard(), a2);
        a7.mcServer.A();
        if (!a2.getName().equalsIgnoreCase((String)a5)) {
            Object[] objectArray = new Object[2];
            objectArray[0] = a2.getDisplayName();
            objectArray[1] = a5;
            chatComponentTranslation = a4 = new ChatComponentTranslation("multiplayer.player.joined.renamed", objectArray);
        } else {
            Object[] objectArray = new Object[1];
            objectArray[0] = a2.getDisplayName();
            chatComponentTranslation = a4 = new ChatComponentTranslation("multiplayer.player.joined", objectArray);
        }
        chatComponentTranslation.getChatStyle().setColor(EnumChatFormatting.DARK_GRAY);
        EntityPlayerMP entityPlayerMP3 = a2;
        ServerConfigurationManager serverConfigurationManager2 = a7;
        serverConfigurationManager2.sendChatMsg(a4);
        serverConfigurationManager2.serverUpdateMountedMovingPlayer(a2);
        EntityPlayerMP entityPlayerMP4 = a2;
        a6.setPlayerLocation((double)entityPlayerMP3.mcServer, (double)a2.chatVisibility, (double)a2.loadedChunks, entityPlayerMP4.experienceTotal, entityPlayerMP4.isJumping);
        a7.preparePlayer(entityPlayerMP3, a12);
        if (a7.mcServer.ab().length() > 0) {
            a2.loadResourcePack(a7.mcServer.ab(), a7.mcServer.H());
        }
        Iterator iterator2 = iterator = a2.getActivePotionEffects().iterator();
        while (iterator2.hasNext()) {
            void a15;
            PotionEffect potionEffect = (PotionEffect)iterator.next();
            iterator2 = iterator;
            a6.sendPacket(new S1DPacketEntityEffect(a2.getPortalCooldown(), (PotionEffect)a15));
        }
        a2.onItemUseFinish();
        if (a3 != null) {
            Entity a16;
            if (a3.hasKey("Riding", 10) && (a16 = EntityList.createEntityFromNBT(a3.getCompoundTag("Riding"), a12)) != null) {
                a16.isImmuneToFire = true;
                a12.spawnEntityInWorld(a16);
                a2.onEnchantmentCritical(a16);
                a16.isImmuneToFire = false;
            }
        }
    }

    public void onTick() {
        ServerConfigurationManager a;
        if (++a.playerPingIndex > 600) {
            ServerConfigurationManager serverConfigurationManager = a;
            a.sendPacketToAllPlayers(new S38PacketPlayerListItem(S38PacketPlayerListItem$Action.UPDATE_DISPLAY_NAME, a.playerEntityList));
            a.playerPingIndex = 0;
        }
    }

    public String[] getAllUsernames() {
        ServerConfigurationManager a;
        return a.ops.getKeys();
    }

    public int getCurrentPlayerCount() {
        ServerConfigurationManager a;
        return a.viewDistance;
    }

    public String[] getWhitelistedPlayerNames() {
        ServerConfigurationManager a;
        return a.whiteListedPlayers.getKeys();
    }

    public EntityPlayerMP getPlayerByUsername(String a) {
        ServerConfigurationManager a2;
        for (EntityPlayerMP a3 : a2.playerEntityList) {
            if (!a3.getName().equalsIgnoreCase(a)) continue;
            return a3;
        }
        return null;
    }

    public void sendMessageToAllTeamMembers(EntityPlayer a, IChatComponent a2) {
        Team a3 = a.getTeam();
        if (a3 != null) {
            for (String a4 : a3.getMembershipCollection()) {
                ServerConfigurationManager a5;
                EntityPlayerMP a6 = a5.getPlayerByUsername(a4);
                if (a6 == null || a6 == a) continue;
                a6.addChatComponentMessage(a2);
            }
        }
    }

    public int getMaxPlayers() {
        ServerConfigurationManager a;
        return PlayerManager.getFurthestViewableBlock(a.getCurrentPlayerCount());
    }

    public List getPlayersMatchingAddress(String a) {
        ServerConfigurationManager a2;
        ArrayList a3 = Lists.newArrayList();
        for (EntityPlayerMP a4 : a2.playerEntityList) {
            if (!a4.getPlayerIP().equals(a)) continue;
            a3.add(a4);
        }
        return a3;
    }

    public void sendChatMsg(IChatComponent a) {
        ServerConfigurationManager a2;
        a2.sendChatMsgImpl(a, true);
    }

    public boolean canJoin(GameProfile a) {
        ServerConfigurationManager a2;
        if (!a2.commandsAllowedForAll || a2.ops.hasEntry(a) || a2.whiteListedPlayers.hasEntry(a)) {
            return true;
        }
        return false;
    }

    public void sendToAllNearExcept(EntityPlayer a, double a2, double a3, double a4, double a5, int a6, Packet a7) {
        ServerConfigurationManager a8;
        int a9;
        int n = a9 = 0;
        while (n < a8.playerEntityList.size()) {
            EntityPlayerMP a10 = (EntityPlayerMP)a8.playerEntityList.get(a9);
            if (a10 != a && a10.experience == a6) {
                double a11 = a2 - a10.mcServer;
                double a12 = a3 - a10.chatVisibility;
                double a13 = a4 - a10.loadedChunks;
                double d = a11;
                double d2 = a12;
                double d3 = a13;
                double d4 = a5;
                if (d * d + d2 * d2 + d3 * d3 < d4 * d4) {
                    a10.playerNetServerHandler.sendPacket(a7);
                }
            }
            n = ++a9;
        }
    }

    public void writePlayerData(EntityPlayerMP a) {
        EntityPlayerMP entityPlayerMP = a;
        entityPlayerMP.sendContainerToPlayer(entityPlayerMP.openContainer);
        entityPlayerMP.markPlayerActive();
        entityPlayerMP.playerNetServerHandler.sendPacket(new S09PacketHeldItemChange(a.inventory.currentItem));
    }

    public boolean canSendCommands(GameProfile a) {
        block4: {
            block2: {
                ServerConfigurationManager a2;
                block3: {
                    if (a2.ops.hasEntry(a)) break block2;
                    if (!a2.mcServer.W()) break block3;
                    if (a2.mcServer.d[0].getWorldInfo().isInitialized() && a2.mcServer.j().equalsIgnoreCase(a.getName())) break block2;
                }
                if (!a2.whiteListEnforced) break block4;
            }
            return true;
        }
        return false;
    }

    public GameProfile[] getAllProfiles() {
        int a;
        ServerConfigurationManager a2;
        GameProfile[] a3 = new GameProfile[a2.playerEntityList.size()];
        int n = a = 0;
        while (n < a2.playerEntityList.size()) {
            int n2 = a++;
            a3[n2] = ((EntityPlayerMP)a2.playerEntityList.get(n2)).getGameProfile();
            n = a;
        }
        return a3;
    }

    public void preparePlayer(EntityPlayerMP a, WorldServer a2) {
        ServerConfigurationManager a3;
        WorldBorder a4 = a3.mcServer.d[0].getWorldBorder();
        EntityPlayerMP entityPlayerMP = a;
        entityPlayerMP.playerNetServerHandler.sendPacket(new S44PacketWorldBorder(a4, S44PacketWorldBorder$Action.INITIALIZE));
        entityPlayerMP.playerNetServerHandler.sendPacket(new S03PacketTimeUpdate(a2.getTotalWorldTime(), a2.getWorldTime(), a2.getGameRules().getBoolean("doDaylightCycle")));
        if (a2.isFindingSpawnPoint()) {
            EntityPlayerMP entityPlayerMP2 = a;
            entityPlayerMP2.playerNetServerHandler.sendPacket(new S2BPacketChangeGameState(1, 0.0f));
            entityPlayerMP2.playerNetServerHandler.sendPacket(new S2BPacketChangeGameState(7, a2.getThunderStrength(1.0f)));
            entityPlayerMP2.playerNetServerHandler.sendPacket(new S2BPacketChangeGameState(8, a2.getStarBrightness(1.0f)));
        }
    }

    public BanList getBannedIPs() {
        ServerConfigurationManager a;
        return a.bannedIPs;
    }

    public UserListWhitelist getWhitelistedPlayers() {
        ServerConfigurationManager a;
        return a.whiteListedPlayers;
    }

    public void removeOp(GameProfile a) {
        ServerConfigurationManager a2;
        a2.whiteListedPlayers.addEntry(new UserListWhitelistEntry(a));
    }

    public void addWhitelistedPlayer(GameProfile a) {
        ServerConfigurationManager a2;
        a2.whiteListedPlayers.removeEntry(a);
    }

    public void playerLoggedIn(EntityPlayerMP a) {
        a.getServerForPlayer().getPlayerManager().removePlayer(a);
    }

    public void setGameType(WorldSettings$GameType a) {
        a.gameType = a;
    }

    public String func_181058_b(boolean a) {
        int a2;
        ServerConfigurationManager a3;
        String a4 = "";
        ArrayList a5 = Lists.newArrayList((Iterable)a3.playerEntityList);
        int n = a2 = 0;
        while (n < a5.size()) {
            if (a2 > 0) {
                a4 = new StringBuilder().insert(0, a4).append(", ").toString();
            }
            a4 = new StringBuilder().insert(0, a4).append(((EntityPlayerMP)a5.get(a2)).getName()).toString();
            if (a) {
                a4 = new StringBuilder().insert(0, a4).append(" (").append(((EntityPlayerMP)a5.get(a2)).getUniqueID().toString()).append(")").toString();
            }
            n = ++a2;
        }
        return a4;
    }

    /*
     * WARNING - void declaration
     */
    public void transferPlayerToDimension(EntityPlayerMP a, int a2) {
        Iterator iterator;
        ServerConfigurationManager a3;
        EntityPlayerMP entityPlayerMP = a;
        int a4 = a.experience;
        WorldServer a5 = a3.mcServer.a(a.experience);
        a.experience = a2;
        WorldServer a6 = a3.mcServer.a(a.experience);
        EntityPlayerMP entityPlayerMP2 = a;
        entityPlayerMP.playerNetServerHandler.sendPacket(new S07PacketRespawn(entityPlayerMP2.experience, entityPlayerMP2.worldObj.getDifficulty(), a.worldObj.getWorldInfo().getTerrainType(), a.theItemInWorldManager.getGameType()));
        a5.joinEntityInSurroundings(a);
        a.startMinecartRidingCoordinate = false;
        ServerConfigurationManager serverConfigurationManager = a3;
        serverConfigurationManager.transferEntityToWorld(a, a4, a5, a6);
        serverConfigurationManager.updateTimeAndWeatherForPlayer(a, a5);
        EntityPlayerMP entityPlayerMP3 = a;
        entityPlayerMP.playerNetServerHandler.setPlayerLocation((double)a.mcServer, (double)a.chatVisibility, (double)a.loadedChunks, entityPlayerMP3.experienceTotal, entityPlayerMP3.isJumping);
        entityPlayerMP.theItemInWorldManager.setWorld(a6);
        ServerConfigurationManager serverConfigurationManager2 = a3;
        serverConfigurationManager2.preparePlayer(a, a6);
        serverConfigurationManager2.writePlayerData(a);
        Iterator iterator2 = iterator = entityPlayerMP.getActivePotionEffects().iterator();
        while (iterator2.hasNext()) {
            void a7;
            PotionEffect potionEffect = (PotionEffect)iterator.next();
            iterator2 = iterator;
            a.playerNetServerHandler.sendPacket(new S1DPacketEntityEffect(a.getPortalCooldown(), (PotionEffect)a7));
        }
    }

    public void saveAllPlayerData() {
    }

    /*
     * WARNING - void declaration
     */
    public void sendScoreboard(ServerScoreboard a, EntityPlayerMP a2) {
        int a3;
        ScoreObjective a4;
        Iterator iterator;
        HashSet a5 = Sets.newHashSet();
        Iterator iterator2 = iterator = a.getScoreObjectives().iterator();
        while (iterator2.hasNext()) {
            ScorePlayerTeam scorePlayerTeam = (ScorePlayerTeam)iterator.next();
            iterator2 = iterator;
            a2.playerNetServerHandler.sendPacket(new S3EPacketTeams((ScorePlayerTeam)((Object)a4), 0));
        }
        int n = a3 = 0;
        while (true) {
            if (n >= 19) break;
            a4 = a.getObjectiveInDisplaySlot(a3);
            if (a4 != null && !a5.contains(a4)) {
                Iterator iterator3 = a.func_96548_f(a4).iterator();
                while (iterator3.hasNext()) {
                    void a6;
                    Iterator iterator4;
                    Packet packet = (Packet)iterator4.next();
                    iterator3 = iterator4;
                    a2.playerNetServerHandler.sendPacket((Packet)a6);
                }
                a5.add(a4);
            }
            n = ++a3;
        }
    }

    public String[] getOppedPlayerNames() {
        ServerConfigurationManager a;
        return a.mcServer.d[0].getSaveHandler().getPlayerNBTManager().getAvailablePlayerDat();
    }

    public void setViewDistance(int a) {
        ServerConfigurationManager a2;
        a2.viewDistance = a;
        if (a2.mcServer.d != null) {
            int n;
            WorldServer[] worldServerArray = a2.mcServer.d;
            int n2 = a2.mcServer.d.length;
            int n3 = n = 0;
            while (n3 < n2) {
                WorldServer a3 = worldServerArray[n];
                if (a3 != null) {
                    a3.getPlayerManager().setPlayerViewRadius(a);
                }
                n3 = ++n;
            }
        }
    }

    public String[] getAvailablePlayerDat() {
        int a;
        ServerConfigurationManager a2;
        String[] a3 = new String[a2.playerEntityList.size()];
        int n = a = 0;
        while (n < a2.playerEntityList.size()) {
            int n2 = a++;
            a3[n2] = ((EntityPlayerMP)a2.playerEntityList.get(n2)).getName();
            n = a;
        }
        return a3;
    }

    public EntityPlayerMP getPlayerByUUID(UUID a) {
        ServerConfigurationManager a2;
        return (EntityPlayerMP)a2.uuidToPlayerMap.get(a);
    }

    public void sendPacketToAllPlayers(Packet a) {
        ServerConfigurationManager a2;
        int a3;
        int n = a3 = 0;
        while (n < a2.playerEntityList.size()) {
            EntityPlayerMP entityPlayerMP = (EntityPlayerMP)a2.playerEntityList.get(a3);
            entityPlayerMP.playerNetServerHandler.sendPacket(a);
            n = ++a3;
        }
    }

    public void loadWhiteList() {
        ServerConfigurationManager a;
        int a2;
        int n = a2 = 0;
        while (n < a.playerEntityList.size()) {
            ((EntityPlayerMP)a.playerEntityList.get((int)(++a2))).playerNetServerHandler.handleSlashCommand("Server closed");
            n = a2;
        }
    }

    public boolean func_183023_f(GameProfile a) {
        return false;
    }

    public int getViewDistance() {
        ServerConfigurationManager a;
        return a.maxPlayers;
    }

    public String allowUserToConnect(SocketAddress a, GameProfile a2) {
        ServerConfigurationManager a3;
        if (a3.bannedPlayers.isBanned(a2)) {
            UserListBansEntry a4 = (UserListBansEntry)a3.bannedPlayers.getEntry(a2);
            String a5 = new StringBuilder().insert(0, "You are banned from this server!\nReason: ").append(a4.getBanReason()).toString();
            if (a4.getBanEndDate() != null) {
                a5 = new StringBuilder().insert(0, a5).append("\nYour ban will be removed on ").append(dateFormat.format(a4.getBanEndDate())).toString();
            }
            return a5;
        }
        if (!a3.canJoin(a2)) {
            return "You are not white-listed on this server!";
        }
        if (a3.bannedIPs.isBanned(a)) {
            IPBanEntry a6 = a3.bannedIPs.getBanEntry(a);
            String a7 = new StringBuilder().insert(0, "Your IP address is banned from this server!\nReason: ").append(a6.getBanReason()).toString();
            if (a6.getBanEndDate() != null) {
                a7 = new StringBuilder().insert(0, a7).append("\nYour ban will be removed on ").append(dateFormat.format(a6.getBanEndDate())).toString();
            }
            return a7;
        }
        if (a3.playerEntityList.size() >= a3.maxPlayers && !a3.func_183023_f(a2)) {
            return "The server is full!";
        }
        return null;
    }

    public NBTTagCompound readPlayerDataFromFile(EntityPlayerMP a) {
        ServerConfigurationManager a2;
        NBTTagCompound a3 = a2.mcServer.d[0].getWorldInfo().getNBTTagCompound();
        if (a.getName().equals(a2.mcServer.j()) && a3 != null) {
            NBTTagCompound nBTTagCompound = a3;
            a.writeEntityToNBT(nBTTagCompound);
            NBTTagCompound a4 = nBTTagCompound;
            logger.debug("loading single player");
            return a4;
        }
        NBTTagCompound a5 = a2.playerNBTManagerObj.readPlayerData(a);
        return a5;
    }

    /*
     * WARNING - void declaration
     */
    public ServerConfigurationManager(MinecraftServer minecraftServer) {
        void a;
        ServerConfigurationManager a2;
        ServerConfigurationManager serverConfigurationManager = a2;
        ServerConfigurationManager serverConfigurationManager2 = a2;
        a2.playerEntityList = Lists.newArrayList();
        a2.uuidToPlayerMap = Maps.newHashMap();
        ServerConfigurationManager serverConfigurationManager3 = a2;
        a2.bannedPlayers = new UserListBans(FILE_WHITELIST);
        ServerConfigurationManager serverConfigurationManager4 = a2;
        a2.bannedIPs = new BanList(FILE_OPS);
        ServerConfigurationManager serverConfigurationManager5 = a2;
        a2.ops = new UserListOps(FILE_PLAYERBANS);
        ServerConfigurationManager serverConfigurationManager6 = a2;
        serverConfigurationManager2.whiteListedPlayers = new UserListWhitelist(FILE_IPBANS);
        serverConfigurationManager2.playerStatFiles = Maps.newHashMap();
        serverConfigurationManager2.mcServer = a;
        serverConfigurationManager.bannedPlayers.setLanServer(false);
        serverConfigurationManager.bannedIPs.setLanServer(false);
        serverConfigurationManager.maxPlayers = 8;
    }

    public void removePlayerFromWhitelist(GameProfile a) {
        ServerConfigurationManager a2;
        GameProfile gameProfile = a;
        a2.ops.addEntry(new UserListOpsEntry(gameProfile, a2.mcServer.an(), a2.ops.func_183026_b(gameProfile)));
    }

    public UserListOps getOppedPlayers() {
        ServerConfigurationManager a;
        return a.ops;
    }

    public List getPlayerList() {
        ServerConfigurationManager a;
        return a.playerEntityList;
    }

    public static void removeAllPlayers() {
        FILE_WHITELIST = new File("banned-players.json");
        FILE_OPS = new File("banned-ips.json");
        FILE_PLAYERBANS = new File("ops.json");
        FILE_IPBANS = new File("whitelist.json");
        logger = LogManager.getLogger();
        dateFormat = new SimpleDateFormat("yyyy-MM-dd 'at' HH:mm:ss z");
    }

    private void setPlayerGameTypeBasedOnOther(EntityPlayerMP a, EntityPlayerMP a2, World a3) {
        EntityPlayerMP entityPlayerMP;
        if (a2 != null) {
            EntityPlayerMP entityPlayerMP2 = a;
            entityPlayerMP = entityPlayerMP2;
            entityPlayerMP2.theItemInWorldManager.initializeGameType(a2.theItemInWorldManager.getGameType());
        } else {
            ServerConfigurationManager a4;
            if (a4.gameType != null) {
                a.theItemInWorldManager.initializeGameType(a4.gameType);
            }
            entityPlayerMP = a;
        }
        entityPlayerMP.theItemInWorldManager.setGameType(a3.getWorldInfo().getGameType());
    }

    /*
     * WARNING - void declaration
     */
    public void transferEntityToWorld(Entity entity, int n, WorldServer worldServer, WorldServer worldServer2) {
        void a;
        void v4;
        void a2;
        void a3;
        float a4;
        double a5;
        double a6;
        void a7;
        block5: {
            block4: {
                BlockPos a8;
                block6: {
                    double a9;
                    block3: {
                        void v0 = a7;
                        a6 = a7.lastTickPosX;
                        a5 = v0.posZ;
                        a9 = 8.0;
                        a4 = v0.prevDistanceWalkedModified;
                        worldServer.theProfiler.endStartSection("moving");
                        if (v0.dimension != -1) break block3;
                        a6 = MathHelper.func_181160_c(a6 / a9, a3.getWorldBorder().getTargetSize() + 16.0, a3.getWorldBorder().getCenterZ() - 16.0);
                        a5 = MathHelper.func_181160_c(a5 / a9, a3.getWorldBorder().minX() + 16.0, a3.getWorldBorder().minZ() - 16.0);
                        void v1 = a7;
                        void v2 = a7;
                        v1.setLocationAndAngles(a6, v1.motionY, a5, v2.prevDistanceWalkedModified, v2.stepHeight);
                        if (!v1.doesEntityNotTriggerPressurePlate()) break block4;
                        void v3 = a2;
                        v4 = v3;
                        v3.updateEntityWithOptionalForce((Entity)a7, false);
                        break block5;
                    }
                    if (a7.dimension != 0) break block6;
                    a6 = MathHelper.func_181160_c(a6 * a9, a3.getWorldBorder().getTargetSize() + 16.0, a3.getWorldBorder().getCenterZ() - 16.0);
                    a5 = MathHelper.func_181160_c(a5 * a9, a3.getWorldBorder().minX() + 16.0, a3.getWorldBorder().minZ() - 16.0);
                    void v5 = a7;
                    void v6 = a7;
                    v5.setLocationAndAngles(a6, v5.motionY, a5, v6.prevDistanceWalkedModified, v6.stepHeight);
                    if (!v5.doesEntityNotTriggerPressurePlate()) break block4;
                    void v7 = a2;
                    v4 = v7;
                    v7.updateEntityWithOptionalForce((Entity)a7, false);
                    break block5;
                }
                a6 = (a == true ? (a8 = a3.getSpawnPoint()) : (a8 = a3.getSpawnCoordinate())).getY();
                void v8 = a7;
                v8.motionY = a8.getX();
                a5 = a8.getZ();
                v8.setLocationAndAngles(a6, a7.motionY, a5, 90.0f, 0.0f);
                if (v8.doesEntityNotTriggerPressurePlate()) {
                    a2.updateEntityWithOptionalForce((Entity)a7, false);
                }
            }
            v4 = a2;
        }
        v4.theProfiler.<clinit>();
        if (a != true) {
            a2.theProfiler.endStartSection("placing");
            a6 = MathHelper.clamp_int((int)a6, -29999872, 29999872);
            a5 = MathHelper.clamp_int((int)a5, -29999872, 29999872);
            if (a7.doesEntityNotTriggerPressurePlate()) {
                void v9 = a7;
                void v10 = a7;
                v9.setLocationAndAngles(a6, v9.motionY, a5, v10.prevDistanceWalkedModified, v10.stepHeight);
                void v11 = a3;
                v11.getDefaultTeleporter().placeInPortal((Entity)a7, a4);
                v11.spawnEntityInWorld((Entity)v9);
                a3.updateEntityWithOptionalForce((Entity)a7, false);
            }
            a2.theProfiler.<clinit>();
        }
        a7((World)a3);
    }

    public UserListBans getBannedPlayers() {
        ServerConfigurationManager a;
        return a.bannedPlayers;
    }

    public EntityPlayerMP createPlayerForUser(GameProfile a) {
        Object a2;
        ServerConfigurationManager a3;
        int a4;
        UUID a5 = EntityPlayer.getUUID(a);
        ArrayList a6 = Lists.newArrayList();
        int n = a4 = 0;
        while (n < a3.playerEntityList.size()) {
            a2 = (EntityPlayerMP)a3.playerEntityList.get(a4);
            if (((Entity)a2).getUniqueID().equals(a5)) {
                a6.add(a2);
            }
            n = ++a4;
        }
        EntityPlayerMP a22 = (EntityPlayerMP)a3.uuidToPlayerMap.get(a.getId());
        if (a22 != null && !a6.contains(a22)) {
            a6.add(a22);
        }
        Object object = a2 = a6.iterator();
        while (object.hasNext()) {
            ((EntityPlayerMP)a2.next()).playerNetServerHandler.handleSlashCommand("You logged in from another location");
            object = a2;
        }
        a2 = a3.mcServer.aj() ? new DemoWorldManager(a3.mcServer.a(0)) : new ItemInWorldManager(a3.mcServer.a(0));
        ServerConfigurationManager serverConfigurationManager = a3;
        return new EntityPlayerMP(serverConfigurationManager.mcServer, serverConfigurationManager.mcServer.a(0), a, (ItemInWorldManager)a2);
    }

    /*
     * WARNING - void declaration
     */
    public void sendChatMsgImpl(IChatComponent iChatComponent, boolean bl) {
        void a;
        void a2;
        ServerConfigurationManager a3;
        a3.mcServer.a((IChatComponent)a2);
        byte by = (byte)(bl ? 1 : 0);
        a3.sendPacketToAllPlayers(new S02PacketChat((IChatComponent)a2, (byte)a));
    }

    public StatisticsFile getPlayerStatsFile(EntityPlayer a) {
        ServerConfigurationManager a2;
        StatisticsFile a3;
        UUID a4 = a.getUniqueID();
        StatisticsFile statisticsFile = a3 = a4 == null ? null : (StatisticsFile)a2.playerStatFiles.get(a4);
        if (a3 == null) {
            File a5 = new File(a2.mcServer.a(0).getSaveHandler().getWorldDirectory(), "stats");
            File a6 = new File(a5, a4.toString() + ".json");
            if (!a6.exists()) {
                File a7 = new File(a5, a.getName() + ".json");
                if (a7.exists() && a7.isFile()) {
                    a7.renameTo(a6);
                }
            }
            a3 = new StatisticsFile(a2.mcServer, a6);
            a3.readStatFile();
            a2.playerStatFiles.put(a4, a3);
        }
        return a3;
    }

    public void sendMessageToTeamOrEvryPlayer(EntityPlayer a, IChatComponent a2) {
        int a3;
        ServerConfigurationManager a4;
        Team a5 = a.getTeam();
        if (a5 == null) {
            a4.sendChatMsg(a2);
            return;
        }
        int n = a3 = 0;
        while (n < a4.playerEntityList.size()) {
            EntityPlayerMP a6 = (EntityPlayerMP)a4.playerEntityList.get(a3);
            if (a6.getTeam() != a5) {
                a6.addChatComponentMessage(a2);
            }
            n = ++a3;
        }
    }

    /*
     * WARNING - void declaration
     */
    public void serverUpdateMountedMovingPlayer(EntityPlayerMP entityPlayerMP) {
        int a;
        ServerConfigurationManager a2;
        void a3;
        this.playerEntityList.add(entityPlayerMP);
        this.uuidToPlayerMap.put(entityPlayerMP.getUniqueID(), entityPlayerMP);
        EntityPlayerMP[] entityPlayerMPArray = new EntityPlayerMP[1];
        entityPlayerMPArray[0] = a3;
        a2.sendPacketToAllPlayers(new S38PacketPlayerListItem(S38PacketPlayerListItem$Action.ADD_PLAYER, entityPlayerMPArray));
        ServerConfigurationManager serverConfigurationManager = a2;
        serverConfigurationManager.mcServer.a(a3.experience).spawnEntityInWorld((Entity)a3);
        serverConfigurationManager.updateTimeAndWeatherForPlayer((EntityPlayerMP)a3, null);
        int n = a = 0;
        while (n < a2.playerEntityList.size()) {
            EntityPlayerMP a4 = (EntityPlayerMP)a2.playerEntityList.get(a);
            EntityPlayerMP[] entityPlayerMPArray2 = new EntityPlayerMP[1];
            entityPlayerMPArray2[0] = a4;
            a3.playerNetServerHandler.sendPacket(new S38PacketPlayerListItem(S38PacketPlayerListItem$Action.ADD_PLAYER, entityPlayerMPArray2));
            n = ++a;
        }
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

    /*
     * WARNING - void declaration
     */
    public void setPlayerManager(WorldServer[] worldServerArray) {
        ServerConfigurationManager a;
        void a2;
        void v0 = a2;
        a.playerNBTManagerObj = v0[0].getSaveHandler().getPlayerNBTManager();
        v0[0].getWorldBorder().addListener(new ServerConfigurationManager$1(a));
    }

    public void setCommandsAllowedForAll(boolean a) {
        a.commandsAllowedForAll = a;
    }

    /*
     * WARNING - void declaration
     */
    public void playerLoggedOut(EntityPlayerMP entityPlayerMP) {
        ServerConfigurationManager a;
        void a2;
        void v0 = a2;
        a2.triggerAchievement(StatList.jumpStat);
        this.syncPlayerInventory((EntityPlayerMP)v0);
        WorldServer a3 = v0.getServerForPlayer();
        if (v0.arrowHitTimer != null) {
            a3.joinEntityInSurroundings(a2.arrowHitTimer);
            logger.debug("removing player mount");
        }
        WorldServer worldServer = a3;
        worldServer.removeEntity((Entity)a2);
        worldServer.getPlayerManager().updateMountedMovingPlayer((EntityPlayerMP)a2);
        ServerConfigurationManager serverConfigurationManager = a;
        serverConfigurationManager.playerEntityList.remove(a2);
        UUID a4 = a2.getUniqueID();
        if ((EntityPlayerMP)serverConfigurationManager.uuidToPlayerMap.get(a4) == a2) {
            a.uuidToPlayerMap.remove(a4);
            a.playerStatFiles.remove(a4);
        }
        EntityPlayerMP[] entityPlayerMPArray = new EntityPlayerMP[1];
        entityPlayerMPArray[0] = a2;
        a.sendPacketToAllPlayers(new S38PacketPlayerListItem(S38PacketPlayerListItem$Action.UPDATE_GAME_MODE, entityPlayerMPArray));
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public EntityPlayerMP recreatePlayerEntity(EntityPlayerMP var1_1, int var2_2, boolean var3_3) {
        v0 = this;
        v1 = var1_1;
        v2 = a;
        v1.getServerForPlayer().getEntityTracker().func_180245_a((EntityPlayerMP)v2);
        v1.getServerForPlayer().getEntityTracker().untrackEntity((Entity)a);
        v2.getServerForPlayer().getPlayerManager().updateMountedMovingPlayer((EntityPlayerMP)a);
        v0.playerEntityList.remove(a);
        v3 = a;
        a.mcServer.a(v3.experience).joinEntityInSurroundings((Entity)a);
        a = a.getBedLocation();
        a = v3.isInBed();
        v3.experience = a;
        a /* !! */  = v0.mcServer.aj() != false ? new DemoWorldManager(a.mcServer.a(a.experience)) : new ItemInWorldManager(a.mcServer.a(a.experience));
        v4 = a;
        var7_7 = new EntityPlayerMP(v4.mcServer, v4.mcServer.a(a.experience), a.getGameProfile(), a /* !! */ );
        v5 = a;
        v6 = a;
        v7 = a;
        a.playerNetServerHandler = a.playerNetServerHandler;
        a.clonePlayer((EntityPlayer)v7, (boolean)a);
        v6.setEntityId(v7.getPortalCooldown());
        v6.func_174817_o((Entity)a);
        a = v5.mcServer.a(a.experience);
        v5.setPlayerGameTypeBasedOnOther((EntityPlayerMP)a, (EntityPlayerMP)a, a);
        if (a == null) ** GOTO lbl35
        a = EntityPlayer.getBedSpawnLocation(a.mcServer.a(a.experience), a, a);
        if (a != null) {
            v8 = a;
            v9 = a;
            v9.setLocationAndAngles((float)a.getY() + 0.5f, (float)a.getX() + 0.1f, (float)a.getZ() + 0.5f, 0.0f, 0.0f);
            v9.setSpawnPoint(a, a);
        } else {
            a.playerNetServerHandler.sendPacket(new S2BPacketChangeGameState(0, 0.0f));
lbl35:
            // 2 sources

            v8 = a;
        }
        v8.theChunkProviderServer.provideChunk((int)a.mcServer >> 4, (int)a.loadedChunks >> 4);
        v10 = a;
        while (true) {
            v11 = a;
            if (v10.getEntitiesWithinAABBExcludingEntity((Entity)v11, v11.getEntityBoundingBox()).isEmpty() || !(a.chatVisibility < 256.0)) break;
            v10 = a;
            v12 = a;
            v12.setPosition((double)a.mcServer, (double)(v12.chatVisibility + 1.0), (double)a.loadedChunks);
        }
        v13 = a;
        v14 = a;
        v15 = a;
        v14.playerNetServerHandler.sendPacket(new S07PacketRespawn(v15.experience, v15.worldObj.getDifficulty(), a.worldObj.getWorldInfo().getTerrainType(), a.theItemInWorldManager.getGameType()));
        a = a.getSpawnPoint();
        v16 = a;
        v17 = a;
        v14.playerNetServerHandler.setPlayerLocation((double)v16.mcServer, (double)a.chatVisibility, (double)a.loadedChunks, v17.experienceTotal, v17.isJumping);
        v13.playerNetServerHandler.sendPacket(new S36PacketSignEditorOpen(a));
        v18 = a;
        v16.playerNetServerHandler.sendPacket(new S1FPacketSetExperience(v18.renderOffsetZ, v18.experienceTotal, a.flyToggleTimer));
        v19 = a;
        a.preparePlayer((EntityPlayerMP)v19, a);
        v20 = a;
        v20.getPlayerManager().filterChunkLoadQueue((EntityPlayerMP)a);
        v20.spawnEntityInWorld((Entity)v19);
        a.playerEntityList.add(a);
        a.uuidToPlayerMap.put(a.getUniqueID(), a);
        v21 = a;
        v21.onItemUseFinish();
        v21.setAbsorptionAmount(v21.getSoundPitch());
        return v13;
    }

    public void syncPlayerInventory(EntityPlayerMP a) {
        ServerConfigurationManager a2;
        ServerConfigurationManager serverConfigurationManager = a2;
        serverConfigurationManager.playerNBTManagerObj.writePlayerData(a);
        StatisticsFile a3 = (StatisticsFile)serverConfigurationManager.playerStatFiles.get(a.getUniqueID());
        if (a3 != null) {
            a3.<clinit>();
        }
    }

    public MinecraftServer getServerInstance() {
        ServerConfigurationManager a;
        return a.mcServer;
    }

    public void updateTimeAndWeatherForPlayer(EntityPlayerMP a, WorldServer a2) {
        WorldServer a3 = a.getServerForPlayer();
        if (a2 != null) {
            a2.getPlayerManager().updateMountedMovingPlayer(a);
        }
        WorldServer worldServer = a3;
        worldServer.getPlayerManager().filterChunkLoadQueue(a);
        worldServer.theChunkProviderServer.provideChunk((int)a.mcServer >> 4, (int)a.loadedChunks >> 4);
    }
}

