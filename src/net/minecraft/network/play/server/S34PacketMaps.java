/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.server;

import java.io.IOException;
import java.util.Collection;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.util.Vec4b;
import net.minecraft.world.storage.MapData;

public class S34PacketMaps
implements Packet {
    private int mapId;
    private byte[] mapDataBytes;
    private Vec4b[] mapVisiblePlayersVec4b;
    private int mapMinX;
    private byte mapScale;
    private int mapMinY;
    private int mapMaxX;
    private int mapMaxY;

    /*
     * WARNING - void declaration
     */
    public void setMapdataTo(MapData mapData) {
        int a;
        void a2;
        S34PacketMaps a3;
        a2.scale = a3.mapScale;
        a2.mapDecorations.clear();
        int n = a = 0;
        while (n < a3.mapVisiblePlayersVec4b.length) {
            Vec4b a4 = a3.mapVisiblePlayersVec4b[a];
            StringBuilder stringBuilder = new StringBuilder().insert(0, "icon-").append(a);
            a2.mapDecorations.put(stringBuilder.toString(), a4);
            n = ++a;
        }
        int n2 = a = 0;
        while (n2 < a3.mapId) {
            int a5;
            int n3 = a5 = 0;
            while (n3 < a3.mapMinY) {
                int n4 = a3.mapMaxX + a + (a3.mapMinX + a5) * 128;
                byte by = a3.mapDataBytes[a + a5 * a3.mapId];
                a2.colors[n4] = by;
                n3 = ++a5;
            }
            n2 = ++a;
        }
    }

    public S34PacketMaps() {
        S34PacketMaps a;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void readPacketData(PacketBuffer packetBuffer) throws IOException {
        int a;
        void a2;
        S34PacketMaps a3;
        S34PacketMaps s34PacketMaps = a3;
        void v1 = a2;
        a3.mapMaxY = v1.readVarIntFromBuffer();
        s34PacketMaps.mapScale = v1.readByte();
        s34PacketMaps.mapVisiblePlayersVec4b = new Vec4b[packetBuffer.readVarIntFromBuffer()];
        int n = a = 0;
        while (n < a3.mapVisiblePlayersVec4b.length) {
            short a4 = a2.readByte();
            a3.mapVisiblePlayersVec4b[a++] = new Vec4b((byte)(a4 >> 4 & 0xF), a2.readByte(), a2.readByte(), (byte)(a4 & 0xF));
            n = a;
        }
        a3.mapId = a2.readUnsignedByte();
        if (a3.mapId > 0) {
            S34PacketMaps s34PacketMaps2 = a3;
            void v4 = a2;
            a3.mapMinY = a2.readUnsignedByte();
            a3.mapMaxX = v4.readUnsignedByte();
            s34PacketMaps2.mapMinX = v4.readUnsignedByte();
            s34PacketMaps2.mapDataBytes = a2.readByteArray();
        }
    }

    public void processPacket(INetHandlerPlayClient a) {
        S34PacketMaps a2;
        a.handleMaps(a2);
    }

    public int getMapId() {
        S34PacketMaps a;
        return a.mapMaxY;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writePacketData(PacketBuffer packetBuffer) throws IOException {
        int n;
        S34PacketMaps a;
        void a2;
        void v0 = a2;
        S34PacketMaps s34PacketMaps = a;
        a2.writeVarIntToBuffer(s34PacketMaps.mapMaxY);
        v0.writeByte(s34PacketMaps.mapScale);
        v0.writeVarIntToBuffer(this.mapVisiblePlayersVec4b.length);
        Vec4b[] vec4bArray = a.mapVisiblePlayersVec4b;
        int n2 = a.mapVisiblePlayersVec4b.length;
        int n3 = n = 0;
        while (n3 < n2) {
            Vec4b a3 = vec4bArray[n];
            a2.writeByte((a3.func_176113_c() & 0xF) << 4 | a3.func_176111_d() & 0xF);
            a2.writeByte(a3.func_176112_b());
            a2.writeByte(a3.func_176110_a());
            n3 = ++n;
        }
        a2.writeByte(a.mapId);
        if (a.mapId > 0) {
            a2.writeByte(a.mapMinY);
            a2.writeByte(a.mapMaxX);
            a2.writeByte(a.mapMinX);
            a2.writeByteArray(a.mapDataBytes);
        }
    }

    /*
     * WARNING - void declaration
     */
    public S34PacketMaps(int n, byte by, Collection collection, byte[] byArray, int n2, int n3, int n4, int n5) {
        int a;
        void a2;
        void a3;
        void a4;
        void a5;
        void a6;
        void a7;
        S34PacketMaps a8;
        Collection collection2 = collection;
        S34PacketMaps s34PacketMaps = a8;
        a8.mapMaxY = a7;
        s34PacketMaps.mapScale = a6;
        s34PacketMaps.mapVisiblePlayersVec4b = collection2.toArray(new Vec4b[collection2.size()]);
        S34PacketMaps s34PacketMaps2 = a8;
        S34PacketMaps s34PacketMaps3 = a8;
        a8.mapMaxX = a5;
        s34PacketMaps3.mapMinX = a4;
        s34PacketMaps3.mapId = a3;
        s34PacketMaps2.mapMinY = a2;
        s34PacketMaps2.mapDataBytes = new byte[a3 * a2];
        int n6 = a = 0;
        while (n6 < a3) {
            int a9;
            int n7 = a9 = 0;
            while (n7 < a2) {
                void a10;
                int n8 = a + a9 * a3;
                void v7 = a10[a5 + a + (a4 + a9) * 128];
                a8.mapDataBytes[n8] = v7;
                n7 = ++a9;
            }
            n6 = ++a;
        }
    }
}

