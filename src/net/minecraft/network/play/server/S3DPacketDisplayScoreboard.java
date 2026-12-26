/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.scoreboard.ScoreObjective;

public class S3DPacketDisplayScoreboard
implements Packet {
    private int position;
    private String scoreName;

    /*
     * WARNING - void declaration
     */
    @Override
    public void readPacketData(PacketBuffer packetBuffer) throws IOException {
        void a;
        S3DPacketDisplayScoreboard a2;
        S3DPacketDisplayScoreboard s3DPacketDisplayScoreboard = a2;
        s3DPacketDisplayScoreboard.position = a.readByte();
        s3DPacketDisplayScoreboard.scoreName = packetBuffer.readStringFromBuffer(16);
    }

    @Override
    public void writePacketData(PacketBuffer a) throws IOException {
        S3DPacketDisplayScoreboard a2;
        a.writeByte(a2.position);
        a.writeString(a2.scoreName);
    }

    public int func_149371_c() {
        S3DPacketDisplayScoreboard a;
        return a.position;
    }

    public void processPacket(INetHandlerPlayClient a) {
        S3DPacketDisplayScoreboard a2;
        a.handleDisplayScoreboard(a2);
    }

    public String func_149370_d() {
        S3DPacketDisplayScoreboard a;
        return a.scoreName;
    }

    /*
     * WARNING - void declaration
     */
    public S3DPacketDisplayScoreboard(int n, ScoreObjective scoreObjective) {
        void a;
        void a2;
        S3DPacketDisplayScoreboard a3;
        a3.position = a2;
        if (scoreObjective == null) {
            a3.scoreName = "";
            return;
        }
        a3.scoreName = a.getDisplayName();
    }

    public S3DPacketDisplayScoreboard() {
        S3DPacketDisplayScoreboard a;
    }
}

