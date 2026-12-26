/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Objects
 *  com.mojang.authlib.GameProfile
 */
package net.minecraft.client.network;

import com.google.common.base.Objects;
import com.mojang.authlib.GameProfile;
import net.minecraft.client.Minecraft;
import net.minecraft.client.network.NetworkPlayerInfo$1;
import net.minecraft.client.resources.DefaultPlayerSkin;
import net.minecraft.network.play.server.S38PacketPlayerListItem$AddPlayerData;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.WorldSettings$GameType;

public class NetworkPlayerInfo {
    private long field_178871_k;
    private WorldSettings$GameType gameType;
    private long field_178868_l;
    private int responseTime;
    private int field_178873_i;
    private ResourceLocation locationSkin;
    private boolean playerTexturesLoaded;
    private final GameProfile gameProfile;
    private IChatComponent displayName;
    private int field_178870_j;
    private long field_178869_m;
    private ResourceLocation locationCape;
    private String skinType;

    public long func_178847_n() {
        NetworkPlayerInfo a;
        return a.field_178871_k;
    }

    public static ResourceLocation access$002(NetworkPlayerInfo a, ResourceLocation a2) {
        a.locationSkin = a2;
        return a.locationSkin;
    }

    public ResourceLocation getLocationSkin() {
        NetworkPlayerInfo a;
        if (a.locationSkin == null) {
            a.loadPlayerTextures();
        }
        return a.locationSkin;
    }

    public static String access$100(NetworkPlayerInfo a) {
        return a.skinType;
    }

    public void setResponseTime(int a) {
        a.field_178870_j = a;
    }

    public String getSkinType() {
        NetworkPlayerInfo a;
        if (a.skinType == null) {
            return DefaultPlayerSkin.getSkinType(a.gameProfile.getId());
        }
        return a.skinType;
    }

    public void func_178846_a(long a) {
        a.field_178868_l = a;
    }

    public ScorePlayerTeam getPlayerTeam() {
        NetworkPlayerInfo a;
        return Minecraft.getMinecraft().theWorld.getScoreboard().createTeam(a.getGameProfile().getName());
    }

    public long func_178858_o() {
        NetworkPlayerInfo a;
        return a.field_178869_m;
    }

    public void setGameType(WorldSettings$GameType a) {
        a.gameType = a;
    }

    public int getResponseTime() {
        NetworkPlayerInfo a;
        return a.field_178870_j;
    }

    public ResourceLocation getLocationCape() {
        NetworkPlayerInfo a;
        if (a.locationCape == null) {
            a.loadPlayerTextures();
        }
        NetworkPlayerInfo networkPlayerInfo = a;
        return (ResourceLocation)Objects.firstNonNull((Object)networkPlayerInfo.locationCape, (Object)DefaultPlayerSkin.getDefaultSkin(networkPlayerInfo.gameProfile.getId()));
    }

    public void func_178844_b(long a) {
        a.field_178871_k = a;
    }

    public static ResourceLocation access$202(NetworkPlayerInfo a, ResourceLocation a2) {
        a.locationCape = a2;
        return a.locationCape;
    }

    public WorldSettings$GameType getGameType() {
        NetworkPlayerInfo a;
        return a.gameType;
    }

    public NetworkPlayerInfo(GameProfile gameProfile) {
        NetworkPlayerInfo a;
        NetworkPlayerInfo networkPlayerInfo = a;
        NetworkPlayerInfo networkPlayerInfo2 = a;
        NetworkPlayerInfo networkPlayerInfo3 = a;
        a.playerTexturesLoaded = false;
        networkPlayerInfo3.field_178873_i = 0;
        networkPlayerInfo3.field_178870_j = 0;
        networkPlayerInfo2.field_178868_l = 0L;
        networkPlayerInfo2.field_178871_k = 0L;
        networkPlayerInfo.field_178869_m = 0L;
        networkPlayerInfo.gameProfile = gameProfile;
    }

    public int func_178835_l() {
        NetworkPlayerInfo a;
        return a.field_178873_i;
    }

    public void func_178836_b(int a) {
        a.field_178873_i = a;
    }

    public void func_178843_c(long a) {
        a.field_178869_m = a;
    }

    public int func_178860_m() {
        NetworkPlayerInfo a;
        return a.responseTime;
    }

    public boolean hasLocationSkin() {
        NetworkPlayerInfo a;
        if (a.locationCape != null) {
            return true;
        }
        return false;
    }

    public void func_178857_c(int a) {
        a.responseTime = a;
    }

    public IChatComponent getDisplayName() {
        NetworkPlayerInfo a;
        return a.displayName;
    }

    public long func_178855_p() {
        NetworkPlayerInfo a;
        return a.field_178868_l;
    }

    public static String access$102(NetworkPlayerInfo a, String a2) {
        a.skinType = a2;
        return a.skinType;
    }

    public GameProfile getGameProfile() {
        NetworkPlayerInfo a;
        return a.gameProfile;
    }

    public void setDisplayName(IChatComponent a) {
        a.displayName = a;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void loadPlayerTextures() {
        NetworkPlayerInfo a;
        NetworkPlayerInfo networkPlayerInfo = a;
        synchronized (networkPlayerInfo) {
            if (!a.playerTexturesLoaded) {
                a.playerTexturesLoaded = true;
                Minecraft.getMinecraft().getSkinManager().loadProfileTextures(a.gameProfile, new NetworkPlayerInfo$1(a), true);
            }
            return;
        }
    }

    public static String method320(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getClassName()).insert(0, stackTraceElement.getMethodName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = 1 << 3 ^ 4;
        int cfr_ignored_0 = 3 << 3 ^ 1;
        int n5 = (2 ^ 5) << 4 ^ 3 << 1;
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

    /*
     * WARNING - void declaration
     */
    public NetworkPlayerInfo(S38PacketPlayerListItem$AddPlayerData s38PacketPlayerListItem$AddPlayerData) {
        void a;
        NetworkPlayerInfo a2;
        NetworkPlayerInfo networkPlayerInfo = a2;
        void v1 = a;
        NetworkPlayerInfo networkPlayerInfo2 = a2;
        NetworkPlayerInfo networkPlayerInfo3 = a2;
        NetworkPlayerInfo networkPlayerInfo4 = a2;
        a2.playerTexturesLoaded = false;
        networkPlayerInfo4.field_178873_i = 0;
        networkPlayerInfo4.field_178870_j = 0;
        networkPlayerInfo3.field_178868_l = 0L;
        networkPlayerInfo3.field_178871_k = 0L;
        networkPlayerInfo2.field_178869_m = 0L;
        networkPlayerInfo2.gameProfile = a.getProfile();
        a2.gameType = v1.getGameMode();
        networkPlayerInfo.responseTime = v1.getPing();
        networkPlayerInfo.displayName = s38PacketPlayerListItem$AddPlayerData.getDisplayName();
    }
}

