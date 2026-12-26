/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 */
package net.minecraft.world.storage;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.minecraft.entity.item.EntityItemFrame;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.network.Packet;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3i;
import net.minecraft.util.Vec4b;
import net.minecraft.world.World;
import net.minecraft.world.WorldSavedData;
import net.minecraft.world.storage.MapData$MapInfo;

public class MapData
extends WorldSavedData {
    public int xCenter;
    public List playersArrayList;
    public int zCenter;
    public byte dimension;
    public byte[] colors;
    public byte scale;
    private Map playersHashMap;
    public Map mapDecorations;

    /*
     * WARNING - void declaration
     */
    @Override
    public void readFromNBT(NBTTagCompound nBTTagCompound) {
        MapData a;
        void a2;
        void v0 = a2;
        void v1 = a2;
        void v2 = a2;
        a2.setByte("dimension", a.dimension);
        v2.setInteger("xCenter", a.zCenter);
        v2.setInteger("zCenter", a.xCenter);
        v1.setByte("scale", a.scale);
        v1.setShort("width", (short)128);
        v0.setShort("height", (short)128);
        v0.setByteArray("colors", a.colors);
    }

    private void updateDecorations(int a, World a2, String a3, double a4, double a5, double a6) {
        MapData mapData;
        byte a7;
        byte a8;
        byte a9;
        block7: {
            MapData a10;
            block6: {
                int a11;
                float a12;
                float a13;
                block5: {
                    int a14 = 1 << a10.scale;
                    a13 = (float)(a4 - (double)a10.zCenter) / (float)a14;
                    a12 = (float)(a5 - (double)a10.xCenter) / (float)a14;
                    a9 = (byte)((double)(a13 * 2.0f) + 0.5);
                    a8 = (byte)((double)(a12 * 2.0f) + 0.5);
                    a11 = 63;
                    if (!(a13 >= (float)(-a11)) || !(a12 >= (float)(-a11)) || !(a13 <= (float)a11) || !(a12 <= (float)a11)) break block5;
                    double d = a6;
                    a6 = d + (d < 0.0 ? -8.0 : 8.0);
                    a7 = (byte)(a6 * 16.0 / 360.0);
                    if (a10.dimension >= 0) break block6;
                    mapData = a10;
                    int a15 = (int)(a2.getWorldInfo().getLastTimePlayed() / 10L);
                    a7 = (byte)(a15 * a15 * 34187121 + a15 * 121 >> 15 & 0xF);
                    break block7;
                }
                if (Math.abs(a13) >= 320.0f || Math.abs(a12) >= 320.0f) {
                    a10.mapDecorations.remove(a3);
                    return;
                }
                a = 6;
                a7 = 0;
                if (a13 <= (float)(-a11)) {
                    a9 = (byte)((double)(a11 * 2) + 2.5);
                }
                if (a12 <= (float)(-a11)) {
                    a8 = (byte)((double)(a11 * 2) + 2.5);
                }
                if (a13 >= (float)a11) {
                    a9 = (byte)(a11 * 2 + 1);
                }
                if (a12 >= (float)a11) {
                    a8 = (byte)(a11 * 2 + 1);
                }
            }
            mapData = a10;
        }
        mapData.mapDecorations.put(a3, new Vec4b((byte)a, a9, a8, a7));
    }

    public void updateVisiblePlayers(EntityPlayer a, ItemStack a2) {
        Object a3;
        int a4;
        MapData a5;
        if (!a5.playersHashMap.containsKey(a)) {
            MapData$MapInfo a6 = new MapData$MapInfo(a5, a);
            a5.playersHashMap.put(a, a6);
            a5.playersArrayList.add(a6);
        }
        if (!a.inventory.hasItemStack(a2)) {
            a5.mapDecorations.remove(a.getName());
        }
        int n = a4 = 0;
        while (n < a5.playersArrayList.size()) {
            a3 = (MapData$MapInfo)a5.playersArrayList.get(a4);
            if (((MapData$MapInfo)a3).entityplayerObj.startMinecartRidingCoordinate == false && (((MapData$MapInfo)a3).entityplayerObj.inventory.hasItemStack(a2) || a2.hasTagCompound())) {
                if (!a2.hasTagCompound() && ((MapData$MapInfo)a3).entityplayerObj.experience == a5.dimension) {
                    a5.updateDecorations(0, ((MapData$MapInfo)a3).entityplayerObj.worldObj, ((MapData$MapInfo)a3).entityplayerObj.getName(), ((MapData$MapInfo)a3).entityplayerObj.movedDistance, ((MapData$MapInfo)a3).entityplayerObj.limbSwingAmount, ((MapData$MapInfo)a3).entityplayerObj.experienceTotal);
                }
            } else {
                a5.playersHashMap.remove(((MapData$MapInfo)a3).entityplayerObj);
                a5.playersArrayList.remove(a3);
            }
            n = ++a4;
        }
        if (a2.hasTagCompound()) {
            EntityItemFrame a7 = a2.getItemFrame();
            a3 = a7.getHangingPosition();
            a5.updateDecorations(1, a.worldObj, new StringBuilder().insert(0, "frame-").append(a7.getPortalCooldown()).toString(), ((Vec3i)a3).getY(), ((Vec3i)a3).getZ(), a7.facingDirection.getIndex() * 90);
        }
        if (a2.isItemEnchantable()) {
            if (a2.getTagCompound().hasKey("Decorations", 9)) {
                int a8;
                NBTTagList a9 = a2.getTagCompound().getTagList("Decorations", 10);
                int n2 = a8 = 0;
                while (n2 < a9.getTagType()) {
                    NBTTagCompound a10 = a9.getCompoundTagAt(a8);
                    if (!a5.mapDecorations.containsKey(a10.getString("id"))) {
                        a5.updateDecorations(a10.getByte("type"), a.worldObj, a10.getString("id"), a10.getDouble("x"), a10.getDouble("z"), a10.getDouble("rot"));
                    }
                    n2 = ++a8;
                }
            }
        }
    }

    public void calculateMapCenter(double a, double a2, int a3) {
        MapData a4;
        int a5 = 128 * (1 << a3);
        int a6 = MathHelper.floor_double((a + 64.0) / (double)a5);
        MapData mapData = a4;
        mapData.zCenter = a6 * a5 + a5 / 2 - 64;
        mapData.xCenter = MathHelper.floor_double((a2 + 64.0) / (double)a5) * a5 + a5 / 2 - 64;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writeToNBT(NBTTagCompound nBTTagCompound) {
        int a;
        void a2;
        MapData a3;
        NBTTagCompound nBTTagCompound2 = nBTTagCompound;
        MapData mapData = a3;
        void v2 = a2;
        a3.dimension = a2.getByte("dimension");
        a3.zCenter = v2.getInteger("xCenter");
        mapData.xCenter = v2.getInteger("zCenter");
        mapData.scale = a2.getByte("scale");
        a3.scale = (byte)MathHelper.clamp_int(a3.scale, 0, 4);
        int a4 = nBTTagCompound2.getShort("width");
        int a5 = nBTTagCompound2.getShort("height");
        if (a4 == 128) {
            if (a5 == 128) {
                a3.colors = a2.getByteArray("colors");
                return;
            }
        }
        byte[] byArray = a2.getByteArray("colors");
        a3.colors = new byte[16384];
        int a6 = (128 - a4) / 2;
        int a7 = (128 - a5) / 2;
        int n = a = 0;
        while (n < a5) {
            block8: {
                int a8;
                block7: {
                    int a9 = a + a7;
                    if (a9 >= 0) break block7;
                    if (a9 >= 128) break block8;
                }
                int n2 = a8 = 0;
                while (n2 < a4) {
                    block10: {
                        void a10;
                        block9: {
                            int a11 = a8 + a6;
                            if (a11 >= 0) break block9;
                            if (a11 >= 128) break block10;
                        }
                        a3.colors[a11 + a9 * 128] = a10[a8 + a * a4];
                    }
                    n2 = ++a8;
                }
            }
            n = ++a;
        }
    }

    public MapData$MapInfo getMapInfo(EntityPlayer a) {
        MapData a2;
        MapData$MapInfo a3 = (MapData$MapInfo)a2.playersHashMap.get(a);
        if (a3 == null) {
            a3 = new MapData$MapInfo(a2, a);
            a2.playersHashMap.put(a, a3);
            a2.playersArrayList.add(a3);
        }
        return a3;
    }

    public void updateMapData(int a, int a2) {
        Iterator iterator;
        MapData a3;
        MapData mapData = a3;
        super.markDirty();
        Iterator iterator2 = iterator = mapData.playersArrayList.iterator();
        while (iterator2.hasNext()) {
            ((MapData$MapInfo)iterator.next()).update(a, a2);
            iterator2 = iterator;
        }
    }

    public MapData(String a) {
        MapData a2;
        MapData mapData = a2;
        super(a);
        mapData.colors = new byte[16384];
        a2.playersArrayList = Lists.newArrayList();
        mapData.playersHashMap = Maps.newHashMap();
        mapData.mapDecorations = Maps.newLinkedHashMap();
    }

    public Packet getMapPacket(ItemStack a, World a2, EntityPlayer a3) {
        MapData a4;
        MapData$MapInfo a5 = (MapData$MapInfo)a4.playersHashMap.get(a3);
        if (a5 == null) {
            return null;
        }
        return a5.getPacket(a);
    }
}

