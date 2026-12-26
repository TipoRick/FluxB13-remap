/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.HashMultiset
 *  com.google.common.collect.Iterables
 *  com.google.common.collect.Multiset
 *  com.google.common.collect.Multisets
 */
package net.minecraft.item;

import com.google.common.collect.HashMultiset;
import com.google.common.collect.Iterables;
import com.google.common.collect.Multiset;
import com.google.common.collect.Multisets;
import java.util.List;
import net.minecraft.block.BlockDirt;
import net.minecraft.block.BlockDirt$DirtType;
import net.minecraft.block.BlockStone;
import net.minecraft.block.BlockStone$EnumType;
import net.minecraft.block.material.MapColor;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.ItemMapBase;
import net.minecraft.item.ItemStack;
import net.minecraft.network.Packet;
import net.minecraft.util.BlockPos;
import net.minecraft.util.BlockPos$MutableBlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;
import net.minecraft.world.storage.MapData;

public class ItemMap
extends ItemMapBase {
    public ItemMap() {
        ItemMap a;
        ItemMap itemMap = a;
        itemMap.setHasSubtypes(true);
    }

    public MapData getMapData(ItemStack a, World a2) {
        String a3 = new StringBuilder().insert(0, "map_").append(a.getMetadata()).toString();
        MapData a4 = (MapData)a2.loadItemData(MapData.class, a3);
        if (a4 == null && !a2.scheduledUpdatesAreImmediate) {
            a.setItemDamage(a2.getUniqueDataId("map"));
            a3 = new StringBuilder().insert(0, "map_").append(a.getMetadata()).toString();
            a4 = new MapData(a3);
            World world = a2;
            MapData mapData = a4;
            a4.scale = (byte)3;
            mapData.calculateMapCenter(a2.getWorldInfo().getSaveVersion(), a2.getWorldInfo().getSpawnX(), a4.scale);
            a4.dimension = (byte)world.provider.getAverageGroundLevel();
            mapData.markDirty();
            world.setItemData(a3, a4);
        }
        return a4;
    }

    @Override
    public void addInformation(ItemStack a, EntityPlayer a2, List a3, boolean a4) {
        ItemMap a5;
        MapData a6 = a5.getMapData(a, a2.worldObj);
        if (a4) {
            if (a6 == null) {
                a3.add("Unknown map");
                return;
            }
            a3.add(new StringBuilder().insert(0, "Scaling at 1:").append(1 << a6.scale).toString());
            a3.add("(Level " + a6.scale + "/" + 4 + ")");
        }
    }

    @Override
    public void onCreated(ItemStack a, World a2, EntityPlayer a3) {
        if (a.isItemEnchantable() && a.getTagCompound().getBoolean("map_is_scaling")) {
            MapData a4 = Items.filled_map.getMapData(a, a2);
            a.setItemDamage(a2.getUniqueDataId("map"));
            MapData a5 = new MapData(new StringBuilder().insert(0, "map_").append(a.getMetadata()).toString());
            a5.scale = (byte)(a4.scale + 1);
            if (a5.scale > 4) {
                a5.scale = (byte)4;
            }
            a5.calculateMapCenter(a4.zCenter, a4.xCenter, a5.scale);
            a5.dimension = a4.dimension;
            a5.markDirty();
            a2.setItemData("map_" + a.getMetadata(), a5);
        }
    }

    public static MapData loadMapData(int a, World a2) {
        String a3 = new StringBuilder().insert(0, "map_").append(a).toString();
        MapData a4 = (MapData)a2.loadItemData(MapData.class, a3);
        if (a4 == null) {
            a4 = new MapData(a3);
            a2.setItemData(a3, a4);
        }
        return a4;
    }

    /*
     * Unable to fully structure code
     */
    public void updateMapData(World a, Entity a, MapData a) {
        block23: {
            if (a.provider.getAverageGroundLevel() != a.dimension || !(a instanceof EntityPlayer)) break block23;
            var4_4 = 1 << a.scale;
            v0 = a;
            a = v0.zCenter;
            a = v0.xCenter;
            a = MathHelper.floor_double(a.lastTickPosX - (double)a) / a + 64;
            a = MathHelper.floor_double(a.posZ - (double)a) / a + 64;
            a = 128 / a;
            if (a.provider.doesWaterVaporize()) {
                a /= 2;
            }
            var10_10 = a.getMapInfo((EntityPlayer)a);
            ++a.minX;
            a = false;
            v1 = a = a - a + 1;
            while (v1 < a + a) {
                block24: {
                    if ((a & 15) != (a.minX & 15) && !a) break block24;
                    a = false;
                    a = 0.0;
                    v2 = a - a - 1;
                    while (v2 < a + a) {
                        block25: {
                            block28: {
                                block27: {
                                    block26: {
                                        if (a < 0) break block25;
                                        if (a < -1) break block25;
                                        if (a >= 128) break block25;
                                        if (a >= 128) break block25;
                                        a = a - a;
                                        a = a - a;
                                        v3 = a;
                                        v4 = a;
                                        a = v3 * v3 + v4 * v4 > (a - 2) * (a - 2);
                                        a = (a / a + a - 64) * a;
                                        a = (a / a + a - 64) * a;
                                        var21_20 = HashMultiset.create();
                                        a = a.getChunkFromBlockCoords(new BlockPos(a, 0, a));
                                        if (a.isEmpty()) break block25;
                                        a = a & 15;
                                        a = a & 15;
                                        a = 0;
                                        a = 0.0;
                                        if (!a.provider.doesWaterVaporize()) break block26;
                                        a = a + a * 231871;
                                        a = a * a * 31287121 + a * 11;
                                        if ((a >> 20 & 1) == 0) {
                                            a.add((Object)Blocks.hardened_clay.getMapColor(Blocks.hardened_clay.getDefaultState().withProperty(BlockDirt.VARIANT, (Comparable)BlockDirt$DirtType.PODZOL)), 10);
                                        } else {
                                            a.add((Object)Blocks.torch.getMapColor(Blocks.torch.getDefaultState().withProperty(BlockStone.VARIANT, (Comparable)BlockStone$EnumType.STONE)), 100);
                                        }
                                        a = 100.0;
                                        v5 = a;
                                        break block27;
                                    }
                                    a = new BlockPos$MutableBlockPos();
                                    v6 = a = 0;
                                    while (v6 < a) {
                                        v7 = a = 0;
                                        while (v7 < a) {
                                            block21: {
                                                a = a.getHeightValue(a + a, a + a) + 1;
                                                a = Blocks.obsidian.getDefaultState();
                                                if (a <= 1) ** GOTO lbl-1000
                                                while ((a = a.getBlockState(a.set(a + a, --a, a + a))).getBlock().getMapColor(a) == MapColor.blueColor) {
                                                    if (a > 0) continue;
                                                    v8 = a;
                                                    break block21;
                                                }
                                                v8 = a;
                                            }
                                            if (v8 > 0 && a.getBlock().getMaterial().blocksLight()) {
                                                a = a - 1;
                                                do {
                                                    ++a;
                                                    a = a.getBlock0(a + a, a--, a + a);
                                                    if (a <= 0) ** break block22
                                                } while (a.getMaterial().blocksLight());
                                                v9 = a;
                                            } else lbl-1000:
                                            // 3 sources

                                            {
                                                v9 = a;
                                            }
                                            v10 = a;
                                            a = v9 + (double)a / (double)(v10 * v10);
                                            a.add((Object)a.getBlock().getMapColor(a));
                                            v7 = ++a;
                                        }
                                        v6 = ++a;
                                    }
                                    v5 = a;
                                }
                                v11 = a;
                                a = v5 / (v11 * v11);
                                a = (a - a) * 4.0 / (double)(a + 4) + ((double)(a + a & 1) - 0.5) * 0.4;
                                a = 1;
                                if (a > 0.6) {
                                    a = 2;
                                }
                                if (a < -0.6) {
                                    a = 0;
                                }
                                if ((a = (MapColor)Iterables.getFirst((Iterable)Multisets.copyHighestCountFirst((Multiset)a), (Object)MapColor.blueColor)) == MapColor.dirtColor) {
                                    a = (double)a * 0.1 + (double)(a + a & 1) * 0.2;
                                    a = 1;
                                    if (a < 0.5) {
                                        a = 2;
                                    }
                                    if (a > 0.9) {
                                        a = 0;
                                    }
                                }
                                a = a;
                                if (a < 0) break block25;
                                v12 = a;
                                v13 = a;
                                v14 = a;
                                if (v12 * v12 + v13 * v13 >= v14 * v14) break block25;
                                if (!a) break block28;
                                if ((a + a & 1) == 0) break block25;
                            }
                            a = a.colors[a + a * 128];
                            a = (byte)(a.colorIndex * 4 + a);
                            if (a != a) {
                                v15 = a;
                                v15.colors[a + a * 128] = a;
                                v15.updateMapData(a, a);
                                a = true;
                            }
                        }
                        v2 = ++a;
                    }
                }
                v1 = ++a;
            }
        }
    }

    @Override
    public Packet createMapDataPacket(ItemStack a, World a2, EntityPlayer a3) {
        ItemMap a4;
        return a4.getMapData(a, a2).getMapPacket(a, a2, a3);
    }

    @Override
    public void onUpdate(ItemStack a, World a2, Entity a3, int a4, boolean a5) {
        if (!a2.scheduledUpdatesAreImmediate) {
            ItemMap a6;
            MapData a7 = a6.getMapData(a, a2);
            if (a3 instanceof EntityPlayer) {
                EntityPlayer a8 = (EntityPlayer)a3;
                a7.updateVisiblePlayers(a8, a);
            }
            if (a5) {
                a6.updateMapData(a2, a3, a7);
            }
        }
    }
}

