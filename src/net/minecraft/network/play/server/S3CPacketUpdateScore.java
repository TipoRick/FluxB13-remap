/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.network.play.server.S3CPacketUpdateScore$Action;
import net.minecraft.scoreboard.Score;
import net.minecraft.scoreboard.ScoreObjective;

public class S3CPacketUpdateScore
implements Packet {
    private String name;
    private String objective;
    private int value;
    private S3CPacketUpdateScore$Action action;

    /*
     * WARNING - void declaration
     */
    public S3CPacketUpdateScore(String string, ScoreObjective scoreObjective) {
        void a;
        void a2;
        S3CPacketUpdateScore a3;
        S3CPacketUpdateScore s3CPacketUpdateScore = a3;
        S3CPacketUpdateScore s3CPacketUpdateScore2 = a3;
        a3.name = "";
        s3CPacketUpdateScore2.objective = "";
        s3CPacketUpdateScore2.name = a2;
        s3CPacketUpdateScore.objective = a.getDisplayName();
        s3CPacketUpdateScore.value = 0;
        s3CPacketUpdateScore.action = S3CPacketUpdateScore$Action.REMOVE;
    }

    /*
     * WARNING - void declaration
     */
    public S3CPacketUpdateScore(Score score) {
        void a;
        S3CPacketUpdateScore a2;
        S3CPacketUpdateScore s3CPacketUpdateScore = a2;
        void v1 = a;
        S3CPacketUpdateScore s3CPacketUpdateScore2 = a2;
        s3CPacketUpdateScore2.name = "";
        s3CPacketUpdateScore2.objective = "";
        a2.name = v1.getPlayerName();
        s3CPacketUpdateScore.objective = v1.getObjective().getDisplayName();
        s3CPacketUpdateScore.value = score.getScorePoints();
        s3CPacketUpdateScore.action = S3CPacketUpdateScore$Action.CHANGE;
    }

    public S3CPacketUpdateScore() {
        S3CPacketUpdateScore a;
        S3CPacketUpdateScore s3CPacketUpdateScore = a;
        s3CPacketUpdateScore.name = "";
        s3CPacketUpdateScore.objective = "";
    }

    public String getPlayerName() {
        S3CPacketUpdateScore a;
        return a.objective;
    }

    public void processPacket(INetHandlerPlayClient a) {
        S3CPacketUpdateScore a2;
        a.handleUpdateScore(a2);
    }

    public S3CPacketUpdateScore$Action getScoreAction() {
        S3CPacketUpdateScore a;
        return a.action;
    }

    @Override
    public void readPacketData(PacketBuffer a) throws IOException {
        S3CPacketUpdateScore a2;
        S3CPacketUpdateScore s3CPacketUpdateScore = a2;
        a.writeString(a2.name);
        a.writeEnumValue(a2.action);
        a.writeString(s3CPacketUpdateScore.objective);
        if (s3CPacketUpdateScore.action != S3CPacketUpdateScore$Action.REMOVE) {
            a.writeVarIntToBuffer(a2.value);
        }
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writePacketData(PacketBuffer packetBuffer) throws IOException {
        void a;
        S3CPacketUpdateScore a2;
        S3CPacketUpdateScore s3CPacketUpdateScore = a2;
        s3CPacketUpdateScore.name = a.readStringFromBuffer(40);
        s3CPacketUpdateScore.action = (S3CPacketUpdateScore$Action)packetBuffer.readEnumValue(S3CPacketUpdateScore$Action.class);
        a2.objective = a.readStringFromBuffer(16);
        if (a2.action != S3CPacketUpdateScore$Action.REMOVE) {
            a2.value = a.readVarIntFromBuffer();
        }
    }

    public String getObjectiveName() {
        S3CPacketUpdateScore a;
        return a.name;
    }

    /*
     * WARNING - void declaration
     */
    public S3CPacketUpdateScore(String string) {
        void a;
        S3CPacketUpdateScore a2;
        S3CPacketUpdateScore s3CPacketUpdateScore = a2;
        S3CPacketUpdateScore s3CPacketUpdateScore2 = a2;
        a2.name = "";
        s3CPacketUpdateScore2.objective = "";
        s3CPacketUpdateScore2.name = a;
        s3CPacketUpdateScore.objective = "";
        s3CPacketUpdateScore.value = 0;
        s3CPacketUpdateScore.action = S3CPacketUpdateScore$Action.REMOVE;
    }

    public int getScoreValue() {
        S3CPacketUpdateScore a;
        return a.value;
    }
}

