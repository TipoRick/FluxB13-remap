/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package net.minecraft.network.play.server;

import com.google.common.collect.Lists;
import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.scoreboard.Team$EnumVisible;

public class S3EPacketTeams
implements Packet {
    private String field_149320_a;
    private String field_149318_b;
    private int field_179815_f;
    private String field_149319_c;
    private Collection field_149317_e;
    private String field_149316_d;
    private int field_149314_f;
    private String field_179816_e;
    private int field_149315_g;

    public Collection func_149310_g() {
        S3EPacketTeams a;
        return a.field_149317_e;
    }

    public String func_149312_c() {
        S3EPacketTeams a;
        return a.field_179816_e;
    }

    public String func_149306_d() {
        S3EPacketTeams a;
        return a.field_149318_b;
    }

    public S3EPacketTeams() {
        S3EPacketTeams a;
        S3EPacketTeams s3EPacketTeams = a;
        S3EPacketTeams s3EPacketTeams2 = a;
        S3EPacketTeams s3EPacketTeams3 = a;
        s3EPacketTeams3.field_149316_d = "";
        s3EPacketTeams3.field_149320_a = "";
        s3EPacketTeams2.field_179816_e = "";
        s3EPacketTeams2.field_149319_c = "";
        s3EPacketTeams.field_149318_b = Team$EnumVisible.HIDE_FOR_OTHER_TEAMS.internalName;
        s3EPacketTeams.field_149315_g = -1;
        s3EPacketTeams.field_149317_e = Lists.newArrayList();
    }

    public String func_149311_e() {
        S3EPacketTeams a;
        return a.field_149319_c;
    }

    public void processPacket(INetHandlerPlayClient a) {
        S3EPacketTeams a2;
        a.handleTeams(a2);
    }

    public String func_149309_f() {
        S3EPacketTeams a;
        return a.field_149316_d;
    }

    public int func_149307_h() {
        S3EPacketTeams a;
        return a.field_149314_f;
    }

    public int func_149308_i() {
        S3EPacketTeams a;
        return a.field_179815_f;
    }

    /*
     * WARNING - void declaration
     */
    public S3EPacketTeams(ScorePlayerTeam scorePlayerTeam, Collection collection, int n) {
        void a;
        void a2;
        S3EPacketTeams a3;
        S3EPacketTeams s3EPacketTeams = a3;
        S3EPacketTeams s3EPacketTeams2 = a3;
        S3EPacketTeams s3EPacketTeams3 = a3;
        s3EPacketTeams3.field_149316_d = "";
        s3EPacketTeams3.field_149320_a = "";
        s3EPacketTeams2.field_179816_e = "";
        s3EPacketTeams2.field_149319_c = "";
        s3EPacketTeams.field_149318_b = Team$EnumVisible.HIDE_FOR_OTHER_TEAMS.internalName;
        s3EPacketTeams.field_149315_g = -1;
        s3EPacketTeams.field_149317_e = Lists.newArrayList();
        if (n != 3) {
            if (a2 != 4) {
                throw new IllegalArgumentException("Method must be join or leave for player constructor");
            }
        }
        if (a != null && !a.isEmpty()) {
            void a4;
            a3.field_149314_f = a2;
            a3.field_149316_d = a4.getTeamName();
            a3.field_149317_e.addAll(a);
            return;
        }
        throw new IllegalArgumentException("Players cannot be null/empty");
    }

    public S3EPacketTeams(ScorePlayerTeam a, int a2) {
        S3EPacketTeams a3;
        block5: {
            block4: {
                S3EPacketTeams s3EPacketTeams = a3;
                S3EPacketTeams s3EPacketTeams2 = a3;
                S3EPacketTeams s3EPacketTeams3 = a3;
                s3EPacketTeams3.field_149316_d = "";
                s3EPacketTeams3.field_149320_a = "";
                s3EPacketTeams2.field_179816_e = "";
                s3EPacketTeams2.field_149319_c = "";
                s3EPacketTeams2.field_149318_b = Team$EnumVisible.HIDE_FOR_OTHER_TEAMS.internalName;
                s3EPacketTeams.field_149315_g = -1;
                s3EPacketTeams.field_149317_e = Lists.newArrayList();
                s3EPacketTeams.field_149316_d = a.getTeamName();
                a3.field_149314_f = a2;
                if (a3.field_149314_f == 0) break block4;
                if (a2 != 2) break block5;
            }
            S3EPacketTeams s3EPacketTeams = a3;
            ScorePlayerTeam scorePlayerTeam = a;
            S3EPacketTeams s3EPacketTeams4 = a3;
            ScorePlayerTeam scorePlayerTeam2 = a;
            a3.field_149320_a = a.getColorSuffix();
            a3.field_179816_e = scorePlayerTeam2.getColorPrefix();
            s3EPacketTeams4.field_149319_c = scorePlayerTeam2.getRegisteredName();
            s3EPacketTeams4.field_179815_f = a.func_98299_i();
            s3EPacketTeams.field_149318_b = scorePlayerTeam.getNameTagVisibility().internalName;
            s3EPacketTeams.field_149315_g = scorePlayerTeam.getChatFormat().getColorIndex();
        }
        if (a2 == 0) {
            a3.field_149317_e.addAll(a.getMembershipCollection());
        }
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void readPacketData(PacketBuffer packetBuffer) throws IOException {
        block8: {
            int a;
            S3EPacketTeams a2;
            void a3;
            block7: {
                block6: {
                    block5: {
                        a2.field_149316_d = a3.readStringFromBuffer(16);
                        a2.field_149314_f = packetBuffer.readByte();
                        if (a2.field_149314_f == 0) break block5;
                        if (a2.field_149314_f != 2) break block6;
                    }
                    S3EPacketTeams s3EPacketTeams = a2;
                    void v1 = a3;
                    S3EPacketTeams s3EPacketTeams2 = a2;
                    void v3 = a3;
                    a2.field_149320_a = a3.readStringFromBuffer(32);
                    a2.field_179816_e = v3.readStringFromBuffer(16);
                    s3EPacketTeams2.field_149319_c = v3.readStringFromBuffer(16);
                    s3EPacketTeams2.field_179815_f = a3.readByte();
                    s3EPacketTeams.field_149318_b = v1.readStringFromBuffer(32);
                    s3EPacketTeams.field_149315_g = v1.readByte();
                }
                if (a2.field_149314_f == 0) break block7;
                if (a2.field_149314_f == 3) break block7;
                if (a2.field_149314_f != 4) break block8;
            }
            int a4 = a3.readVarIntFromBuffer();
            int n = a = 0;
            while (n < a4) {
                a2.field_149317_e.add(a3.readStringFromBuffer(40));
                n = ++a;
            }
        }
    }

    public int func_179813_h() {
        S3EPacketTeams a;
        return a.field_149315_g;
    }

    public String func_179814_i() {
        S3EPacketTeams a;
        return a.field_149320_a;
    }

    @Override
    public void writePacketData(PacketBuffer a) throws IOException {
        block8: {
            Iterator iterator;
            S3EPacketTeams a2;
            block7: {
                block6: {
                    block5: {
                        S3EPacketTeams s3EPacketTeams = a2;
                        a.writeString(a2.field_149316_d);
                        a.writeByte(s3EPacketTeams.field_149314_f);
                        if (s3EPacketTeams.field_149314_f == 0) break block5;
                        if (a2.field_149314_f != 2) break block6;
                    }
                    a.writeString(a2.field_149320_a);
                    a.writeString(a2.field_179816_e);
                    a.writeString(a2.field_149319_c);
                    a.writeByte(a2.field_179815_f);
                    a.writeString(a2.field_149318_b);
                    a.writeByte(a2.field_149315_g);
                }
                if (a2.field_149314_f == 0) break block7;
                if (a2.field_149314_f == 3) break block7;
                if (a2.field_149314_f != 4) break block8;
            }
            a.writeVarIntToBuffer(a2.field_149317_e.size());
            Iterator iterator2 = iterator = a2.field_149317_e.iterator();
            while (iterator2.hasNext()) {
                String a3 = (String)iterator.next();
                iterator2 = iterator;
                a.writeString(a3);
            }
        }
    }
}

