/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package net.minecraft.network.play.server;

import com.google.common.collect.Lists;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.util.BlockPos;
import net.minecraft.util.Vec3;

public class S27PacketExplosion
implements Packet {
    private float strength;
    private double posX;
    private float field_149152_f;
    private float field_149153_g;
    private List affectedBlockPositions;
    private double posY;
    private double posZ;
    private float field_149159_h;

    public float func_149149_c() {
        S27PacketExplosion a;
        return a.field_149153_g;
    }

    @Override
    public void readPacketData(PacketBuffer a) throws IOException {
        int a2;
        S27PacketExplosion a3;
        S27PacketExplosion s27PacketExplosion = a3;
        PacketBuffer packetBuffer = a;
        S27PacketExplosion s27PacketExplosion2 = a3;
        s27PacketExplosion2.posY = a.readFloat();
        s27PacketExplosion2.posZ = a.readFloat();
        a3.posX = packetBuffer.readFloat();
        a3.field_149153_g = packetBuffer.readFloat();
        int a4 = a.readInt();
        s27PacketExplosion.affectedBlockPositions = Lists.newArrayListWithCapacity((int)a4);
        int a5 = (int)a3.posY;
        int a6 = (int)s27PacketExplosion.posZ;
        int a7 = (int)s27PacketExplosion.posX;
        int n = a2 = 0;
        while (n < a4) {
            PacketBuffer packetBuffer2 = a;
            int a8 = packetBuffer2.readByte() + a5;
            int a9 = packetBuffer2.readByte() + a6;
            int a10 = packetBuffer2.readByte() + a7;
            a3.affectedBlockPositions.add(new BlockPos(a8, a9, a10));
            n = ++a2;
        }
        S27PacketExplosion s27PacketExplosion3 = a3;
        PacketBuffer packetBuffer3 = a;
        a3.field_149159_h = a.readFloat();
        s27PacketExplosion3.field_149152_f = packetBuffer3.readFloat();
        s27PacketExplosion3.strength = packetBuffer3.readFloat();
    }

    public float func_149144_d() {
        S27PacketExplosion a;
        return a.field_149159_h;
    }

    public float func_149147_e() {
        S27PacketExplosion a;
        return a.field_149152_f;
    }

    public double getX() {
        S27PacketExplosion a;
        return a.posX;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writePacketData(PacketBuffer a) throws IOException {
        S27PacketExplosion a2;
        a.writeFloat((float)a2.posY);
        a.writeFloat((float)a2.posZ);
        a.writeFloat((float)a2.posX);
        a.writeFloat(a2.field_149153_g);
        a.writeInt(a2.affectedBlockPositions.size());
        S27PacketExplosion s27PacketExplosion = a2;
        int a3 = (int)s27PacketExplosion.posY;
        int a4 = (int)s27PacketExplosion.posZ;
        int a5 = (int)s27PacketExplosion.posX;
        Iterator iterator = s27PacketExplosion.affectedBlockPositions.iterator();
        Iterator iterator2 = iterator;
        while (iterator2.hasNext()) {
            void a6;
            BlockPos blockPos = (BlockPos)iterator.next();
            iterator2 = iterator;
            void v2 = a6;
            int a7 = v2.getY() - a3;
            int a8 = v2.getX() - a4;
            int a9 = v2.getZ() - a5;
            a.writeByte(a7);
            a.writeByte(a8);
            a.writeByte(a9);
        }
        a.writeFloat(a2.field_149159_h);
        a.writeFloat(a2.field_149152_f);
        a.writeFloat(a2.strength);
    }

    /*
     * WARNING - void declaration
     */
    public S27PacketExplosion(double d, double d2, double d3, float f, List list, Vec3 vec3) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        S27PacketExplosion a6;
        S27PacketExplosion s27PacketExplosion = a6;
        S27PacketExplosion s27PacketExplosion2 = a6;
        a6.posY = a5;
        s27PacketExplosion2.posZ = a4;
        s27PacketExplosion2.posX = a3;
        s27PacketExplosion.field_149153_g = a2;
        s27PacketExplosion.affectedBlockPositions = Lists.newArrayList((Iterable)a);
        if (vec3 != null) {
            void a7;
            S27PacketExplosion s27PacketExplosion3 = a6;
            void v3 = a7;
            a6.field_149159_h = (float)v3.zCoord;
            s27PacketExplosion3.field_149152_f = (float)v3.yCoord;
            s27PacketExplosion3.strength = (float)a7.xCoord;
        }
    }

    public void setField_149152_f(float a) {
        a.field_149152_f = a;
    }

    public void setField_149159_h(float a) {
        a.field_149159_h = a;
    }

    public float getStrength() {
        S27PacketExplosion a;
        return a.strength;
    }

    public S27PacketExplosion() {
        S27PacketExplosion a;
    }

    public double getY() {
        S27PacketExplosion a;
        return a.posZ;
    }

    public void setStrength(float a) {
        a.strength = a;
    }

    public float getField_149159_h() {
        S27PacketExplosion a;
        return a.field_149159_h;
    }

    public void processPacket(INetHandlerPlayClient a) {
        S27PacketExplosion a2;
        a.handleExplosion(a2);
    }

    public float getField_149152_f() {
        S27PacketExplosion a;
        return a.field_149152_f;
    }

    public double getZ() {
        S27PacketExplosion a;
        return a.posY;
    }

    public List getAffectedBlockPositions() {
        S27PacketExplosion a;
        return a.affectedBlockPositions;
    }

    public float getStrength2() {
        S27PacketExplosion a;
        return a.strength;
    }
}

