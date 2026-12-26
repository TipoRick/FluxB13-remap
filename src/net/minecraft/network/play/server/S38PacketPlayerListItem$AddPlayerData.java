/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Objects
 *  com.mojang.authlib.GameProfile
 */
package net.minecraft.network.play.server;

import com.google.common.base.Objects;
import com.mojang.authlib.GameProfile;
import net.minecraft.network.play.server.S38PacketPlayerListItem;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.IChatComponent$Serializer;
import net.minecraft.world.WorldSettings$GameType;

public class S38PacketPlayerListItem$AddPlayerData {
    public final S38PacketPlayerListItem field_179968_a;
    private final GameProfile profile;
    private final WorldSettings$GameType gamemode;
    private final IChatComponent displayName;
    private final int ping;

    public WorldSettings$GameType getGameMode() {
        S38PacketPlayerListItem$AddPlayerData a;
        return a.gamemode;
    }

    /*
     * WARNING - void declaration
     */
    public S38PacketPlayerListItem$AddPlayerData(S38PacketPlayerListItem s38PacketPlayerListItem, GameProfile gameProfile, int n, WorldSettings$GameType worldSettings$GameType, IChatComponent iChatComponent) {
        void a;
        void a2;
        void a3;
        void a4;
        S38PacketPlayerListItem$AddPlayerData a5;
        S38PacketPlayerListItem$AddPlayerData s38PacketPlayerListItem$AddPlayerData = a5;
        S38PacketPlayerListItem$AddPlayerData s38PacketPlayerListItem$AddPlayerData2 = a5;
        a5.field_179968_a = a4;
        s38PacketPlayerListItem$AddPlayerData2.profile = a3;
        s38PacketPlayerListItem$AddPlayerData2.ping = a2;
        s38PacketPlayerListItem$AddPlayerData.gamemode = a;
        s38PacketPlayerListItem$AddPlayerData.displayName = iChatComponent;
    }

    public IChatComponent getDisplayName() {
        S38PacketPlayerListItem$AddPlayerData a;
        return a.displayName;
    }

    public GameProfile getProfile() {
        S38PacketPlayerListItem$AddPlayerData a;
        return a.profile;
    }

    public String toString() {
        S38PacketPlayerListItem$AddPlayerData a;
        return Objects.toStringHelper((Object)a).add("latency", a.ping).add("gameMode", (Object)a.gamemode).add("profile", (Object)a.profile).add("displayName", a.displayName == null ? null : IChatComponent$Serializer.componentToJson(a.displayName)).toString();
    }

    public int getPing() {
        S38PacketPlayerListItem$AddPlayerData a;
        return a.ping;
    }
}

