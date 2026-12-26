/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 */
package net.minecraft.world.gen;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.util.MathHelper;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.gen.FlatLayerInfo;

public class FlatGeneratorInfo {
    private final Map worldFeatures;
    private int biomeToUse;
    private final List flatLayers = Lists.newArrayList();

    public FlatGeneratorInfo() {
        FlatGeneratorInfo a;
        a.worldFeatures = Maps.newHashMap();
    }

    public void setBiome(int a) {
        a.biomeToUse = a;
    }

    public Map getWorldFeatures() {
        FlatGeneratorInfo a;
        return a.worldFeatures;
    }

    private static List func_180716_a(int a, String a2) {
        if (a2 != null) {
            if (a2.length() >= 1) {
                int n;
                ArrayList a3 = Lists.newArrayList();
                String[] a4 = a2.split(",");
                int a5 = 0;
                String[] stringArray = a4;
                int n2 = a4.length;
                int n3 = n = 0;
                while (n3 < n2) {
                    String a6 = stringArray[n];
                    FlatLayerInfo a7 = FlatGeneratorInfo.func_180715_a(a, a6, a5);
                    if (a7 == null) {
                        return null;
                    }
                    a3.add(a7);
                    a5 += a7.getMinY();
                    n3 = ++n;
                }
                return a3;
            }
        }
        return null;
    }

    private static FlatLayerInfo func_180715_a(int a, String a2, int a3) {
        Object a4;
        Block a5;
        int a6;
        int a7;
        block17: {
            String[] a8 = a >= 3 ? a2.split("\\*", 2) : a2.split("x", 2);
            a7 = 1;
            a6 = 0;
            if (a8.length == 2) {
                try {
                    a7 = Integer.parseInt(a8[0]);
                    if (a3 + a7 >= 256) {
                        a7 = 256 - a3;
                    }
                    if (a7 < 0) {
                        a7 = 0;
                    }
                }
                catch (Throwable a9) {
                    return null;
                }
            }
            a5 = null;
            try {
                Block block;
                a4 = a8[a8.length - 1];
                if (a < 3) {
                    a8 = ((String)a4).split(":", 2);
                    if (a8.length > 1) {
                        a6 = Integer.parseInt(a8[1]);
                    }
                    block = a5 = Block.getBlockById(Integer.parseInt(a8[0]));
                } else {
                    Block block2;
                    a8 = ((String)a4).split(":", 3);
                    Block block3 = a8.length > 1 ? Block.getBlockFromName(new StringBuilder().insert(0, a8[0]).append(":").append(a8[1]).toString()) : (a5 = null);
                    if (a5 != null) {
                        a6 = a8.length > 2 ? Integer.parseInt(a8[2]) : 0;
                        block2 = a5;
                    } else {
                        a5 = Block.getBlockFromName(a8[0]);
                        if (a5 != null) {
                            a6 = a8.length > 1 ? Integer.parseInt(a8[1]) : 0;
                        }
                        block2 = a5;
                    }
                    if (block2 == null) {
                        return null;
                    }
                    block = a5;
                }
                if (block == Blocks.obsidian) {
                    a6 = 0;
                }
                if (a6 >= 0) {
                    if (a6 <= 15) break block17;
                }
                a6 = 0;
            }
            catch (Throwable a10) {
                return null;
            }
        }
        a4 = new FlatLayerInfo(a, a7, a5, a6);
        ((FlatLayerInfo)a4).setMinY(a3);
        return a4;
    }

    public void func_82645_d() {
        FlatGeneratorInfo a;
        Iterator iterator;
        int a2 = 0;
        Iterator iterator2 = iterator = a.flatLayers.iterator();
        while (iterator2.hasNext()) {
            FlatLayerInfo a3 = (FlatLayerInfo)iterator.next();
            iterator2 = iterator;
            int n = a2;
            a3.setMinY(n);
            a2 = n + a3.getMinY();
        }
    }

    public static FlatGeneratorInfo createFlatGeneratorFromString(String a) {
        int a2;
        if (a == null) {
            return FlatGeneratorInfo.getDefaultFlatGenerator();
        }
        String[] a3 = a.split(";", -1);
        int n = a3.length == 1 ? 0 : (a2 = MathHelper.parseIntWithDefault(a3[0], 0));
        if (a2 >= 0) {
            if (a2 <= 3) {
                FlatGeneratorInfo a4 = new FlatGeneratorInfo();
                int a5 = a3.length == 1 ? 0 : 1;
                List list = FlatGeneratorInfo.func_180716_a(a2, a3[a5]);
                ++a5;
                List a6 = list;
                if (list != null && !a6.isEmpty()) {
                    int a7;
                    a4.getFlatLayers().addAll(a6);
                    a4.func_82645_d();
                    int n2 = BiomeGenBase.mushroomIsland.fillerBlockMetadata;
                    if (a2 > 0 && a3.length > a5) {
                        int n3 = MathHelper.parseIntWithDefault(a3[a5], a7);
                        ++a5;
                        a7 = n3;
                    }
                    a4.setBiome(a7);
                    if (a2 > 0 && a3.length > a5) {
                        int n4;
                        String string = a3[a5].toLowerCase();
                        ++a5;
                        String[] stringArray = string.split(",");
                        int n5 = stringArray.length;
                        int n6 = n4 = 0;
                        while (n6 < n5) {
                            String[] a8 = stringArray[n4].split("\\(", 2);
                            HashMap a9 = Maps.newHashMap();
                            if (a8[0].length() > 0) {
                                a4.getWorldFeatures().put(a8[0], a9);
                                if (a8.length > 1) {
                                    if (a8[1].endsWith(")")) {
                                        if (a8[1].length() > 1) {
                                            int a10;
                                            String[] a11 = a8[1].substring(0, a8[1].length() - 1).split(" ");
                                            int n7 = a10 = 0;
                                            while (n7 < a11.length) {
                                                String[] a12 = a11[a10].split("=", 2);
                                                if (a12.length == 2) {
                                                    a9.put(a12[0], a12[1]);
                                                }
                                                n7 = ++a10;
                                            }
                                        }
                                    }
                                }
                            }
                            n6 = ++n4;
                        }
                    } else {
                        a4.getWorldFeatures().put("village", Maps.newHashMap());
                    }
                    return a4;
                }
                return FlatGeneratorInfo.getDefaultFlatGenerator();
            }
        }
        return FlatGeneratorInfo.getDefaultFlatGenerator();
    }

    public String toString() {
        FlatGeneratorInfo a;
        StringBuilder a2 = new StringBuilder();
        a2.append(3);
        a2.append(";");
        int a3 = 0;
        int n = a3;
        while (n < a.flatLayers.size()) {
            if (a3 > 0) {
                a2.append(",");
            }
            Object e = a.flatLayers.get(a3);
            a2.append(((FlatLayerInfo)e).toString());
            n = ++a3;
        }
        a2.append(";");
        a2.append(a.biomeToUse);
        if (!a.worldFeatures.isEmpty()) {
            a2.append(";");
            a3 = 0;
            Iterator iterator = a.worldFeatures.entrySet().iterator();
            while (iterator.hasNext()) {
                Map.Entry a4 = iterator.next();
                if (a3++ > 0) {
                    a2.append(",");
                }
                a2.append(((String)a4.getKey()).toLowerCase());
                Map a5 = (Map)a4.getValue();
                if (a5.isEmpty()) continue;
                a2.append("(");
                int a6 = 0;
                Iterator iterator2 = a5.entrySet().iterator();
                Iterator iterator3 = iterator2;
                while (iterator3.hasNext()) {
                    Map.Entry a7 = iterator2.next();
                    if (a6++ > 0) {
                        a2.append(" ");
                    }
                    a2.append((String)a7.getKey());
                    a2.append("=");
                    a2.append((String)a7.getValue());
                    iterator3 = iterator2;
                }
                a2.append(")");
            }
        } else {
            a2.append(";");
        }
        return a2.toString();
    }

    public int getBiome() {
        FlatGeneratorInfo a;
        return a.biomeToUse;
    }

    public static String method2438(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = 4 << 3 ^ 4;
        int cfr_ignored_0 = 5 << 4 ^ (2 << 2 ^ 1);
        int n4 = n2;
        int n5 = 5 << 4 ^ (2 ^ 5);
        while (n4 >= 0) {
            int n6 = n2--;
            cArray[n6] = (char)(a.charAt(n6) ^ n5);
            if (n2 < 0) break;
            int n7 = n2--;
            cArray[n7] = (char)(a.charAt(n7) ^ n3);
            n4 = n2;
        }
        return new String(cArray);
    }

    public List getFlatLayers() {
        FlatGeneratorInfo a;
        return a.flatLayers;
    }

    /*
     * WARNING - void declaration
     */
    public static FlatGeneratorInfo getDefaultFlatGenerator() {
        void a;
        FlatGeneratorInfo flatGeneratorInfo = new FlatGeneratorInfo();
        flatGeneratorInfo.setBiome(BiomeGenBase.mushroomIsland.fillerBlockMetadata);
        boolean bl = flatGeneratorInfo.getFlatLayers().add(new FlatLayerInfo(1, Blocks.wooden_button));
        void v1 = a;
        flatGeneratorInfo.getFlatLayers().add(new FlatLayerInfo(2, Blocks.hardened_clay));
        v1.getFlatLayers().add(new FlatLayerInfo(1, Blocks.grass));
        void v2 = a;
        v2.func_82645_d();
        v2.getWorldFeatures().put("village", Maps.newHashMap());
        return v1;
    }
}

