/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 */
package net.minecraft.network.login.client;

import com.mojang.authlib.GameProfile;
import java.io.IOException;
import java.util.UUID;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.login.INetHandlerLoginServer;

public class C00PacketLoginStart
implements Packet {
    private GameProfile profile;

    public GameProfile getProfile() {
        C00PacketLoginStart a;
        return a.profile;
    }

    public void processPacket(INetHandlerLoginServer a) {
        C00PacketLoginStart a2;
        a.processLoginStart(a2);
    }

    public C00PacketLoginStart(GameProfile gameProfile) {
        C00PacketLoginStart a;
        a.profile = gameProfile;
    }

    public C00PacketLoginStart() {
        C00PacketLoginStart a;
    }

    @Override
    public void readPacketData(PacketBuffer a) throws IOException {
        C00PacketLoginStart a2;
        a.writeString(a2.profile.getName());
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writePacketData(PacketBuffer packetBuffer) throws IOException {
        void a;
        C00PacketLoginStart a2;
        C00PacketLoginStart c00PacketLoginStart = a2;
        c00PacketLoginStart.profile = new GameProfile((UUID)null, a.readStringFromBuffer(16));
    }
}

