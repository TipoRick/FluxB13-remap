/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.util.BlockPos;

public class S28PacketEffect
implements Packet {
    private int soundType;
    private int soundData;
    private BlockPos soundPos;
    private boolean serverWide;

    @Override
    public void readPacketData(PacketBuffer a) throws IOException {
        S28PacketEffect a2;
        a.writeInt(a2.soundType);
        PacketBuffer packetBuffer = a;
        packetBuffer.writeBlockPos(a2.soundPos);
        packetBuffer.writeInt(a2.soundData);
        a.writeBoolean(a2.serverWide);
    }

    public boolean isSoundServerwide() {
        S28PacketEffect a;
        return a.serverWide;
    }

    public int getSoundType() {
        S28PacketEffect a;
        return a.soundType;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writePacketData(PacketBuffer packetBuffer) throws IOException {
        void a;
        S28PacketEffect a2;
        S28PacketEffect s28PacketEffect = a2;
        void v1 = a;
        a2.soundType = a.readInt();
        a2.soundPos = v1.readBlockPos();
        s28PacketEffect.soundData = v1.readInt();
        s28PacketEffect.serverWide = packetBuffer.readBoolean();
    }

    public int getSoundData() {
        S28PacketEffect a;
        return a.soundData;
    }

    /*
     * WARNING - void declaration
     */
    public S28PacketEffect(int n, BlockPos blockPos, int n2, boolean bl) {
        void a;
        void a2;
        void a3;
        S28PacketEffect a4;
        S28PacketEffect s28PacketEffect = a4;
        S28PacketEffect s28PacketEffect2 = a4;
        s28PacketEffect2.soundType = a3;
        s28PacketEffect2.soundPos = a2;
        s28PacketEffect.soundData = a;
        s28PacketEffect.serverWide = bl;
    }

    public BlockPos getSoundPos() {
        S28PacketEffect a;
        return a.soundPos;
    }

    public S28PacketEffect() {
        S28PacketEffect a;
    }

    public void processPacket(INetHandlerPlayClient a) {
        S28PacketEffect a2;
        a.handleEffect(a2);
    }
}

