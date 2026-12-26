/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.network.play.server.S45PacketTitle$Type;
import net.minecraft.util.IChatComponent;

public class S45PacketTitle
implements Packet {
    private S45PacketTitle$Type type;
    private int fadeInTime;
    private int displayTime;
    private int fadeOutTime;
    private IChatComponent message;

    public S45PacketTitle(int a, int a2, int a3) {
        a4(S45PacketTitle$Type.SUBTITLE, null, a, a2, a3);
        S45PacketTitle a4;
    }

    @Override
    public void readPacketData(PacketBuffer a) throws IOException {
        S45PacketTitle a2;
        a2.type = (S45PacketTitle$Type)a.readEnumValue(S45PacketTitle$Type.class);
        if (a2.type == S45PacketTitle$Type.RESET || a2.type == S45PacketTitle$Type.TITLE) {
            a2.message = a.readChatComponent();
        }
        if (a2.type == S45PacketTitle$Type.SUBTITLE) {
            S45PacketTitle s45PacketTitle = a2;
            PacketBuffer packetBuffer = a;
            a2.displayTime = packetBuffer.readInt();
            s45PacketTitle.fadeInTime = packetBuffer.readInt();
            s45PacketTitle.fadeOutTime = a.readInt();
        }
    }

    public S45PacketTitle$Type getType() {
        S45PacketTitle a;
        return a.type;
    }

    /*
     * WARNING - void declaration
     */
    public S45PacketTitle(S45PacketTitle$Type s45PacketTitle$Type, IChatComponent iChatComponent, int n, int n2, int n3) {
        void a;
        void a2;
        void a3;
        void a4;
        S45PacketTitle a5;
        S45PacketTitle s45PacketTitle = a5;
        S45PacketTitle s45PacketTitle2 = a5;
        a5.type = a4;
        s45PacketTitle2.message = a3;
        s45PacketTitle2.displayTime = a2;
        s45PacketTitle.fadeInTime = a;
        s45PacketTitle.fadeOutTime = n3;
    }

    public S45PacketTitle() {
        S45PacketTitle a;
    }

    public int getFadeInTime() {
        S45PacketTitle a;
        return a.displayTime;
    }

    public void processPacket(INetHandlerPlayClient a) {
        S45PacketTitle a2;
        a.handleTitle(a2);
    }

    public S45PacketTitle(S45PacketTitle$Type a, IChatComponent a2) {
        a3(a, a2, -1, -1, -1);
        S45PacketTitle a3;
    }

    @Override
    public void writePacketData(PacketBuffer a) throws IOException {
        S45PacketTitle a2;
        S45PacketTitle s45PacketTitle = a2;
        a.writeEnumValue(s45PacketTitle.type);
        if (s45PacketTitle.type == S45PacketTitle$Type.RESET || a2.type == S45PacketTitle$Type.TITLE) {
            a.writeChatComponent(a2.message);
        }
        if (a2.type == S45PacketTitle$Type.SUBTITLE) {
            a.writeInt(a2.displayTime);
            a.writeInt(a2.fadeInTime);
            a.writeInt(a2.fadeOutTime);
        }
    }

    public int getDisplayTime() {
        S45PacketTitle a;
        return a.fadeInTime;
    }

    public int getFadeOutTime() {
        S45PacketTitle a;
        return a.fadeOutTime;
    }

    public IChatComponent getMessage() {
        S45PacketTitle a;
        return a.message;
    }
}

