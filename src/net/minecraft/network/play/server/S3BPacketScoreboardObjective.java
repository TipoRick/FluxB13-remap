/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.scoreboard.IScoreObjectiveCriteria$EnumRenderType;
import net.minecraft.scoreboard.ScoreObjective;

public class S3BPacketScoreboardObjective
implements Packet {
    private IScoreObjectiveCriteria$EnumRenderType type;
    private int field_149342_c;
    private String objectiveName;
    private String objectiveValue;

    /*
     * WARNING - void declaration
     */
    public S3BPacketScoreboardObjective(ScoreObjective scoreObjective, int n) {
        void a;
        S3BPacketScoreboardObjective a2;
        S3BPacketScoreboardObjective s3BPacketScoreboardObjective = a2;
        void v1 = a;
        a2.objectiveName = a.getDisplayName();
        a2.objectiveValue = v1.getName();
        s3BPacketScoreboardObjective.type = v1.getCriteria().getRenderType();
        s3BPacketScoreboardObjective.field_149342_c = n;
    }

    public int func_149338_e() {
        S3BPacketScoreboardObjective a;
        return a.field_149342_c;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void readPacketData(PacketBuffer packetBuffer) throws IOException {
        block3: {
            void a;
            block2: {
                S3BPacketScoreboardObjective a2;
                a2.objectiveName = a.readStringFromBuffer(16);
                a2.field_149342_c = packetBuffer.readByte();
                if (a2.field_149342_c == 0) break block2;
                if (a2.field_149342_c != 2) break block3;
            }
            void v0 = a;
            a2.objectiveValue = v0.readStringFromBuffer(32);
            a2.type = IScoreObjectiveCriteria$EnumRenderType.func_178795_a(v0.readStringFromBuffer(16));
        }
    }

    @Override
    public void writePacketData(PacketBuffer a) throws IOException {
        block3: {
            S3BPacketScoreboardObjective a2;
            block2: {
                S3BPacketScoreboardObjective s3BPacketScoreboardObjective = a2;
                a.writeString(a2.objectiveName);
                a.writeByte(s3BPacketScoreboardObjective.field_149342_c);
                if (s3BPacketScoreboardObjective.field_149342_c == 0) break block2;
                if (a2.field_149342_c != 2) break block3;
            }
            a.writeString(a2.objectiveValue);
            a.writeString(a2.type.func_178796_a());
        }
    }

    public String func_149339_c() {
        S3BPacketScoreboardObjective a;
        return a.objectiveName;
    }

    public void processPacket(INetHandlerPlayClient a) {
        S3BPacketScoreboardObjective a2;
        a.handleScoreboardObjective(a2);
    }

    public S3BPacketScoreboardObjective() {
        S3BPacketScoreboardObjective a;
    }

    public IScoreObjectiveCriteria$EnumRenderType func_179817_d() {
        S3BPacketScoreboardObjective a;
        return a.type;
    }

    public String func_149337_d() {
        S3BPacketScoreboardObjective a;
        return a.objectiveValue;
    }
}

