/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.client;

import java.io.IOException;
import net.minecraft.entity.player.EntityPlayer$EnumChatVisibility;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayServer;

public class C15PacketClientSettings
implements Packet {
    private String lang;
    private boolean enableColors;
    private int view;
    private int modelPartFlags;
    private EntityPlayer$EnumChatVisibility chatVisibility;

    public boolean isColorsEnabled() {
        C15PacketClientSettings a;
        return a.enableColors;
    }

    public int getModelPartFlags() {
        C15PacketClientSettings a;
        return a.view;
    }

    public C15PacketClientSettings() {
        C15PacketClientSettings a;
    }

    @Override
    public void readPacketData(PacketBuffer a) throws IOException {
        C15PacketClientSettings a2;
        a.writeString(a2.lang);
        a.writeByte(a2.modelPartFlags);
        a.writeByte(a2.chatVisibility.getChatVisibility());
        a.writeBoolean(a2.enableColors);
        a.writeByte(a2.view);
    }

    /*
     * WARNING - void declaration
     */
    public C15PacketClientSettings(String string, int n, EntityPlayer$EnumChatVisibility entityPlayer$EnumChatVisibility, boolean bl, int n2) {
        void a;
        void a2;
        void a3;
        void a4;
        C15PacketClientSettings a5;
        C15PacketClientSettings c15PacketClientSettings = a5;
        C15PacketClientSettings c15PacketClientSettings2 = a5;
        a5.lang = a4;
        c15PacketClientSettings2.modelPartFlags = a3;
        c15PacketClientSettings2.chatVisibility = a2;
        c15PacketClientSettings.enableColors = a;
        c15PacketClientSettings.view = n2;
    }

    public EntityPlayer$EnumChatVisibility getChatVisibility() {
        C15PacketClientSettings a;
        return a.chatVisibility;
    }

    public String getLang() {
        C15PacketClientSettings a;
        return a.lang;
    }

    public void processPacket(INetHandlerPlayServer a) {
        C15PacketClientSettings a2;
        a.processClientSettings(a2);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writePacketData(PacketBuffer packetBuffer) throws IOException {
        void a;
        C15PacketClientSettings a2;
        C15PacketClientSettings c15PacketClientSettings = a2;
        void v1 = a;
        C15PacketClientSettings c15PacketClientSettings2 = a2;
        c15PacketClientSettings2.lang = a.readStringFromBuffer(7);
        c15PacketClientSettings2.modelPartFlags = a.readByte();
        a2.chatVisibility = EntityPlayer$EnumChatVisibility.getEnumChatVisibility(v1.readByte());
        c15PacketClientSettings.enableColors = v1.readBoolean();
        c15PacketClientSettings.view = packetBuffer.readUnsignedByte();
    }
}

