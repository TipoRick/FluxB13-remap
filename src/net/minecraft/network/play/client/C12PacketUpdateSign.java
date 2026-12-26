/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.client;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayServer;
import net.minecraft.util.BlockPos;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.IChatComponent$Serializer;

public class C12PacketUpdateSign
implements Packet {
    private BlockPos pos;
    private IChatComponent[] lines;

    /*
     * WARNING - void declaration
     */
    public C12PacketUpdateSign(BlockPos blockPos, IChatComponent[] iChatComponentArray) {
        void a;
        void a2;
        C12PacketUpdateSign a3;
        C12PacketUpdateSign c12PacketUpdateSign = a3;
        c12PacketUpdateSign.pos = a2;
        IChatComponent[] iChatComponentArray2 = new IChatComponent[4];
        iChatComponentArray2[0] = a[0];
        iChatComponentArray2[1] = a[1];
        iChatComponentArray2[2] = a[2];
        iChatComponentArray2[3] = a[3];
        c12PacketUpdateSign.lines = iChatComponentArray2;
    }

    public IChatComponent[] getLines() {
        C12PacketUpdateSign a;
        return a.lines;
    }

    public BlockPos getPosition() {
        C12PacketUpdateSign a;
        return a.pos;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void readPacketData(PacketBuffer packetBuffer) throws IOException {
        int a;
        void a2;
        C12PacketUpdateSign a3;
        C12PacketUpdateSign c12PacketUpdateSign = a3;
        c12PacketUpdateSign.pos = a2.readBlockPos();
        c12PacketUpdateSign.lines = new IChatComponent[4];
        int n = a = 0;
        while (true) {
            if (n >= 4) break;
            IChatComponent a4 = IChatComponent$Serializer.jsonToComponent(a2.readStringFromBuffer(384));
            a3.lines[a++] = a4;
            n = a;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writePacketData(PacketBuffer packetBuffer) throws IOException {
        int a;
        C12PacketUpdateSign a2;
        void a3;
        a3.writeBlockPos(a2.pos);
        int n = a = 0;
        while (true) {
            void a4;
            if (n >= 4) break;
            String string = IChatComponent$Serializer.componentToJson(a2.lines[a]);
            a3.writeString((String)a4);
            n = ++a;
        }
    }

    public C12PacketUpdateSign() {
        C12PacketUpdateSign a;
    }

    public void processPacket(INetHandlerPlayServer a) {
        C12PacketUpdateSign a2;
        a.processUpdateSign(a2);
    }
}

