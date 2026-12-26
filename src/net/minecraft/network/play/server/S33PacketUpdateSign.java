/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.util.BlockPos;
import net.minecraft.util.IChatComponent;
import net.minecraft.world.World;

public class S33PacketUpdateSign
implements Packet {
    private World world;
    private IChatComponent[] lines;
    private BlockPos blockPos;

    /*
     * WARNING - void declaration
     */
    @Override
    public void readPacketData(PacketBuffer packetBuffer) throws IOException {
        int a;
        S33PacketUpdateSign a2;
        void a3;
        a3.writeBlockPos(a2.blockPos);
        int n = a = 0;
        while (true) {
            if (n >= 4) break;
            a3.writeChatComponent(a2.lines[a++]);
            n = a;
        }
    }

    /*
     * WARNING - void declaration
     */
    public S33PacketUpdateSign(World world, BlockPos blockPos, IChatComponent[] iChatComponentArray) {
        void a;
        void a2;
        void a3;
        S33PacketUpdateSign a4;
        S33PacketUpdateSign s33PacketUpdateSign = a4;
        a4.world = a3;
        s33PacketUpdateSign.blockPos = a2;
        IChatComponent[] iChatComponentArray2 = new IChatComponent[4];
        iChatComponentArray2[0] = a[0];
        iChatComponentArray2[1] = a[1];
        iChatComponentArray2[2] = a[2];
        iChatComponentArray2[3] = a[3];
        s33PacketUpdateSign.lines = iChatComponentArray2;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writePacketData(PacketBuffer packetBuffer) throws IOException {
        int a;
        void a2;
        S33PacketUpdateSign a3;
        S33PacketUpdateSign s33PacketUpdateSign = a3;
        s33PacketUpdateSign.blockPos = a2.readBlockPos();
        s33PacketUpdateSign.lines = new IChatComponent[4];
        int n = a = 0;
        while (true) {
            if (n >= 4) break;
            a3.lines[a++] = a2.readChatComponent();
            n = a;
        }
    }

    public S33PacketUpdateSign() {
        S33PacketUpdateSign a;
    }

    public IChatComponent[] getLines() {
        S33PacketUpdateSign a;
        return a.lines;
    }

    public BlockPos getPos() {
        S33PacketUpdateSign a;
        return a.blockPos;
    }

    public void processPacket(INetHandlerPlayClient a) {
        S33PacketUpdateSign a2;
        a.handleUpdateSign(a2);
    }
}

