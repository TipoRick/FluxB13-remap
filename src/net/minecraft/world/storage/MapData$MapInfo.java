/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.storage;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S34PacketMaps;
import net.minecraft.world.storage.MapData;

public class MapData$MapInfo {
    public int minX;
    public final EntityPlayer entityplayerObj;
    public final MapData field_176107_c;
    private int minY;
    private int maxX;
    private int maxY;
    private boolean field_176105_d;
    private int field_176109_i;
    private int field_82569_d;

    /*
     * WARNING - void declaration
     */
    public MapData$MapInfo(MapData mapData, EntityPlayer entityPlayer) {
        void a;
        MapData$MapInfo a2;
        MapData$MapInfo mapData$MapInfo = a2;
        MapData$MapInfo mapData$MapInfo2 = a2;
        MapData$MapInfo mapData$MapInfo3 = a2;
        a2.field_176107_c = a;
        mapData$MapInfo3.field_176105_d = true;
        mapData$MapInfo3.maxY = 0;
        mapData$MapInfo2.minY = 0;
        mapData$MapInfo2.field_82569_d = 127;
        mapData$MapInfo.maxX = 127;
        mapData$MapInfo.entityplayerObj = entityPlayer;
    }

    public Packet getPacket(ItemStack a) {
        MapData$MapInfo a2;
        if (a2.field_176105_d) {
            a2.field_176105_d = false;
            MapData$MapInfo mapData$MapInfo = a2;
            return new S34PacketMaps(a.getMetadata(), a2.field_176107_c.scale, a2.field_176107_c.mapDecorations.values(), a2.field_176107_c.colors, mapData$MapInfo.maxY, mapData$MapInfo.minY, a2.field_82569_d + 1 - a2.maxY, a2.maxX + 1 - a2.minY);
        }
        int n = a2.field_176109_i;
        a2.field_176109_i = n + 1;
        if (n % 5 == 0) {
            return new S34PacketMaps(a.getMetadata(), a2.field_176107_c.scale, a2.field_176107_c.mapDecorations.values(), a2.field_176107_c.colors, 0, 0, 0, 0);
        }
        return null;
    }

    public void update(int a, int a2) {
        MapData$MapInfo a3;
        if (a3.field_176105_d) {
            MapData$MapInfo mapData$MapInfo = a3;
            mapData$MapInfo.maxY = Math.min(mapData$MapInfo.maxY, a);
            mapData$MapInfo.minY = Math.min(mapData$MapInfo.minY, a2);
            mapData$MapInfo.field_82569_d = Math.max(mapData$MapInfo.field_82569_d, a);
            mapData$MapInfo.maxX = Math.max(mapData$MapInfo.maxX, a2);
            return;
        }
        MapData$MapInfo mapData$MapInfo = a3;
        MapData$MapInfo mapData$MapInfo2 = a3;
        mapData$MapInfo2.field_176105_d = true;
        mapData$MapInfo2.maxY = a;
        mapData$MapInfo.minY = a2;
        mapData$MapInfo.field_82569_d = a;
        a3.maxX = a2;
    }
}

