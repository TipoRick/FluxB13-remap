/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ResourceLocation;
import today.flux.misc.Class497;
import today.flux.misc.Class635;
import today.flux.misc.Class655;
import today.flux.utility.SystemInfo;

public class Class2827 {
    private static Class497[] array = new Class497[0];

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void method1996() {
        array = new Class497[0];
        if (SystemInfo.method2563()) {
            String a = "optifine/natural.properties";
            try {
                int a2;
                ResourceLocation a3 = new ResourceLocation(a);
                if (!SystemInfo.method2521(a3)) {
                    SystemInfo.method2513(new StringBuilder().insert(0, "NaturalTextures: configuration \"").append(a).append("\" not found").toString());
                    array = Class2827.method2000();
                    return;
                }
                InputStream a4 = SystemInfo.method2550(a3);
                ArrayList<Class497> a5 = new ArrayList<Class497>(256);
                InputStream inputStream = a4;
                String a6 = SystemInfo.method2485(inputStream);
                inputStream.close();
                String[] a7 = SystemInfo.method2589(a6, "\n\r");
                SystemInfo.method2513(new StringBuilder().insert(0, "Natural Textures: Parsing configuration \"").append(a).append("\"").toString());
                TextureMap a8 = Class655.method262();
                int n = a2 = 0;
                while (n < a7.length) {
                    String a9 = a7[a2].trim();
                    if (!a9.startsWith("#")) {
                        String[] a10 = SystemInfo.method2589(a9, "=");
                        if (a10.length != 2) {
                            SystemInfo.method2481(new StringBuilder().insert(0, "Natural Textures: Invalid \"").append(a).append("\" line: ").append(a9).toString());
                        } else {
                            String a11 = a10[0].trim();
                            String string = a10[1].trim();
                            TextureAtlasSprite a12 = a8.method1979("minecraft:blocks/" + a11);
                            if (a12 == null) {
                                SystemInfo.method2481(new StringBuilder().insert(0, "Natural Textures: Texture not found: \"").append(a).append("\" line: ").append(a9).toString());
                            } else {
                                int a13 = a12.getOriginX();
                                if (a13 < 0) {
                                    SystemInfo.method2481(new StringBuilder().insert(0, "Natural Textures: Invalid \"").append(a).append("\" line: ").append(a9).toString());
                                } else {
                                    void a14;
                                    Class497 a15 = new Class497((String)a14);
                                    if (a15.method2148()) {
                                        ArrayList<Class497> arrayList = a5;
                                        while (arrayList.size() <= a13) {
                                            ArrayList<Class497> arrayList2 = a5;
                                            arrayList = arrayList2;
                                            arrayList2.add(null);
                                        }
                                        a5.set(a13, a15);
                                        SystemInfo.method2513(new StringBuilder().insert(0, "NaturalTextures: ").append(a11).append(" = ").append((String)a14).toString());
                                    }
                                }
                            }
                        }
                    }
                    n = ++a2;
                }
                ArrayList<Class497> arrayList = a5;
                array = arrayList.toArray(new Class497[arrayList.size()]);
                return;
            }
            catch (FileNotFoundException a16) {
                SystemInfo.method2481(new StringBuilder().insert(0, "NaturalTextures: configuration \"").append(a).append("\" not found").toString());
                array = Class2827.method2000();
                return;
            }
            catch (Exception a17) {
                a17.printStackTrace();
            }
        }
    }

    /*
     * WARNING - void declaration
     */
    private static void method1997(List a, String a2, String a3) {
        void a4;
        TextureMap textureMap = Class655.method262();
        TextureAtlasSprite a5 = a4.method1979("minecraft:blocks/" + a2);
        if (a5 == null) {
            SystemInfo.method2481(new StringBuilder().insert(0, "*** NaturalProperties: Icon not found: ").append(a2).append(" ***").toString());
            return;
        }
        if (!(a5 instanceof TextureAtlasSprite)) {
            SystemInfo.method2481(new StringBuilder().insert(0, "*** NaturalProperties: Icon is not IconStitched: ").append(a2).append(": ").append(a5.getClass().getName()).append(" ***").toString());
            return;
        }
        int a6 = a5.getOriginX();
        if (a6 < 0) {
            SystemInfo.method2481(new StringBuilder().insert(0, "*** NaturalProperties: Invalid index for icon: ").append(a2).append(": ").append(a6).append(" ***").toString());
            return;
        }
        if (SystemInfo.method2527(new ResourceLocation(new StringBuilder().insert(0, "textures/blocks/").append(a2).append(".png").toString()))) {
            int n = a6;
            while (n >= a.size()) {
                n = a6;
                a.add(null);
            }
            Class497 a7 = new Class497(a3);
            a.set(a6, a7);
            SystemInfo.method2513(new StringBuilder().insert(0, "NaturalTextures: ").append(a2).append(" = ").append(a3).toString());
        }
    }

    public static Class497 method1998(TextureAtlasSprite a) {
        if (!(a instanceof TextureAtlasSprite)) {
            return null;
        }
        int a2 = a.getOriginX();
        if (a2 >= 0 && a2 < array.length) {
            return array[a2];
        }
        return null;
    }

    /*
     * WARNING - void declaration
     */
    public static BakedQuad method1999(BlockPos a, BakedQuad a2) {
        void a3;
        TextureAtlasSprite a4 = a2.getTextureAtlasSprite();
        if (a4 == null) {
            return a2;
        }
        Class497 a5 = Class2827.method1998(a4);
        if (a5 == null) {
            return a2;
        }
        int n = Class635.method2224(a2.getFace());
        int a6 = SystemInfo.method2583(a, (int)a3);
        int a7 = 0;
        boolean a8 = false;
        if (a5.intValue > 1) {
            a7 = a6 & 3;
        }
        if (a5.intValue == 2) {
            a7 = a7 / 2 * 2;
        }
        if (a5.flag) {
            a8 = (a6 & 4) != 0;
        }
        return a5.method2151(a2, a7, a8);
    }

    public Class2827() {
        Class2827 a;
    }

    private static Class497[] method2000() {
        ArrayList a;
        SystemInfo.method2513("NaturalTextures: Creating default configuration.");
        ArrayList arrayList = a = new ArrayList();
        ArrayList arrayList2 = a;
        ArrayList arrayList3 = a;
        ArrayList arrayList4 = a;
        ArrayList arrayList5 = a;
        ArrayList arrayList6 = a;
        ArrayList arrayList7 = a;
        ArrayList arrayList8 = a;
        ArrayList arrayList9 = a;
        ArrayList arrayList10 = a;
        ArrayList arrayList11 = a;
        ArrayList arrayList12 = a;
        ArrayList arrayList13 = a;
        ArrayList arrayList14 = a;
        ArrayList arrayList15 = a;
        ArrayList arrayList16 = a;
        ArrayList arrayList17 = a;
        ArrayList arrayList18 = a;
        ArrayList arrayList19 = a;
        ArrayList arrayList20 = a;
        ArrayList arrayList21 = a;
        ArrayList arrayList22 = a;
        ArrayList arrayList23 = a;
        Class2827.method1997(arrayList23, "coarse_dirt", "4F");
        Class2827.method1997(arrayList23, "grass_side", "F");
        Class2827.method1997(arrayList22, "grass_side_overlay", "F");
        Class2827.method1997(arrayList22, "stone_slab_top", "F");
        Class2827.method1997(arrayList21, "gravel", "2");
        Class2827.method1997(arrayList21, "log_oak", "2F");
        Class2827.method1997(arrayList20, "log_spruce", "2F");
        Class2827.method1997(arrayList20, "log_birch", "F");
        Class2827.method1997(arrayList19, "log_jungle", "2F");
        Class2827.method1997(arrayList19, "log_acacia", "2F");
        Class2827.method1997(arrayList18, "log_big_oak", "2F");
        Class2827.method1997(arrayList18, "log_oak_top", "4F");
        Class2827.method1997(arrayList17, "log_spruce_top", "4F");
        Class2827.method1997(arrayList17, "log_birch_top", "4F");
        Class2827.method1997(arrayList16, "log_jungle_top", "4F");
        Class2827.method1997(arrayList16, "log_acacia_top", "4F");
        Class2827.method1997(arrayList15, "log_big_oak_top", "4F");
        Class2827.method1997(arrayList15, "leaves_oak", "2F");
        Class2827.method1997(arrayList14, "leaves_spruce", "2F");
        Class2827.method1997(arrayList14, "leaves_birch", "2F");
        Class2827.method1997(arrayList13, "leaves_jungle", "2");
        Class2827.method1997(arrayList13, "leaves_big_oak", "2F");
        Class2827.method1997(arrayList12, "leaves_acacia", "2F");
        Class2827.method1997(arrayList12, "gold_ore", "2F");
        Class2827.method1997(arrayList11, "iron_ore", "2F");
        Class2827.method1997(arrayList11, "coal_ore", "2F");
        Class2827.method1997(arrayList10, "diamond_ore", "2F");
        Class2827.method1997(arrayList10, "redstone_ore", "2F");
        Class2827.method1997(arrayList9, "lapis_ore", "2F");
        Class2827.method1997(arrayList9, "obsidian", "4F");
        Class2827.method1997(arrayList8, "snow", "4F");
        Class2827.method1997(arrayList8, "grass_side_snowed", "F");
        Class2827.method1997(arrayList7, "cactus_side", "2F");
        Class2827.method1997(arrayList7, "clay", "4F");
        Class2827.method1997(arrayList6, "mycelium_side", "F");
        Class2827.method1997(arrayList6, "mycelium_top", "4F");
        Class2827.method1997(arrayList5, "farmland_wet", "2F");
        Class2827.method1997(arrayList5, "farmland_dry", "2F");
        Class2827.method1997(arrayList4, "netherrack", "4F");
        Class2827.method1997(arrayList4, "soul_sand", "4F");
        Class2827.method1997(arrayList3, "glowstone", "4");
        Class2827.method1997(arrayList3, "end_stone", "4");
        Class2827.method1997(arrayList2, "sandstone_top", "4");
        Class2827.method1997(arrayList2, "sandstone_bottom", "4F");
        Class2827.method1997(arrayList, "redstone_lamp_on", "4F");
        Class2827.method1997(a, "redstone_lamp_off", "4F");
        return a.toArray(new Class497[arrayList.size()]);
    }
}

