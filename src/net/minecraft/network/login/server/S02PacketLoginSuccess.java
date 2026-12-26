/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 */
package net.minecraft.network.login.server;

import com.mojang.authlib.GameProfile;
import java.io.IOException;
import java.util.UUID;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.login.INetHandlerLoginClient;

public class S02PacketLoginSuccess
implements Packet {
    private GameProfile profile;

    /*
     * WARNING - void declaration
     */
    @Override
    public void readPacketData(PacketBuffer a) throws IOException {
        void a2;
        S02PacketLoginSuccess a3;
        PacketBuffer packetBuffer = a;
        String a4 = packetBuffer.readStringFromBuffer(36);
        String a5 = packetBuffer.readStringFromBuffer(16);
        UUID uUID = UUID.fromString(a4);
        S02PacketLoginSuccess s02PacketLoginSuccess = a3;
        s02PacketLoginSuccess.profile = new GameProfile((UUID)a2, a5);
    }

    public S02PacketLoginSuccess(GameProfile gameProfile) {
        S02PacketLoginSuccess a;
        a.profile = gameProfile;
    }

    public void processPacket(INetHandlerLoginClient a) {
        S02PacketLoginSuccess a2;
        a.handleLoginSuccess(a2);
    }

    public GameProfile getProfile() {
        S02PacketLoginSuccess a;
        return a.profile;
    }

    public S02PacketLoginSuccess() {
        S02PacketLoginSuccess a;
    }

    @Override
    public void writePacketData(PacketBuffer a) throws IOException {
        S02PacketLoginSuccess a2;
        UUID a3 = a2.profile.getId();
        a.writeString(a3 == null ? "" : a3.toString());
        a.writeString(a2.profile.getName());
    }
}

