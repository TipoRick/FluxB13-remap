/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import net.minecraft.block.Block;
import net.minecraft.block.BlockPane;
import net.minecraft.block.BlockQuartz;
import net.minecraft.block.BlockRotatedPillar;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.resources.AbstractResourcePack;
import net.minecraft.client.resources.DefaultResourcePack;
import net.minecraft.client.resources.IResourcePack;
import net.minecraft.client.resources.model.IBakedModel;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.biome.BiomeGenBase;
import org.yaml.snakeyaml.Yaml$2;
import today.flux.misc.Class2784;
import today.flux.misc.Class834;
import today.flux.utility.SystemInfo;

public class Class635 {
    private static final int[] array;
    private static Class2784[][] array2;
    private static Map[] array3;
    private static TextureAtlasSprite textureAtlasSprite;
    private static final int intValue = 0;
    private static final int intValue2 = 1;
    private static final int intValue3 = 2;
    private static Class2784[][] array4;
    private static final String[] array5;
    private static final int intValue4 = 5;
    private static final int intValue5 = 2;
    private static boolean flag;
    private static final int intValue6 = 3;
    public static final IBlockState iBlockState;
    private static final int intValue7 = 1;
    private static final int intValue8 = 4;
    private static final int intValue9 = 0;

    /*
     * Enabled aggressive block sorting
     */
    private static EnumFacing method2194(int a) {
        switch (a) {
            case 0: {
                return EnumFacing.SOUTH;
            }
            case 1: {
                return EnumFacing.DOWN;
            }
            case 2: {
                return EnumFacing.WEST;
            }
            case 3: {
                return EnumFacing.NORTH;
            }
            case 4: {
                return EnumFacing.UP;
            }
            case 5: {
                return EnumFacing.EAST;
            }
        }
        return EnumFacing.DOWN;
    }

    private static String[] method2195(File a, String a2, String a3) {
        String[] a4;
        ArrayList<String> a5 = new ArrayList<String>();
        String a6 = "assets/minecraft/";
        try {
            ZipFile a7 = new ZipFile(a);
            Enumeration<? extends ZipEntry> a8 = a7.entries();
            while (a8.hasMoreElements()) {
                a4 = a8.nextElement();
                String a9 = a4.getName();
                if (!a9.startsWith(a6) || !(a9 = a9.substring(a6.length())).startsWith(a2) || !a9.endsWith(a3)) continue;
                a5.add(a9);
            }
        }
        catch (IOException a7) {
            a7.printStackTrace();
            return new String[0];
        }
        a7.close();
        ArrayList<String> arrayList = a5;
        a4 = arrayList.toArray(new String[arrayList.size()]);
        return a4;
    }

    private static TextureAtlasSprite method2196(IBlockAccess a, IBlockState a2, BlockPos a3, EnumFacing a4, TextureAtlasSprite a5, Yaml$2 a6) {
        int a7;
        TextureAtlasSprite a8 = Class635.method2223(a, a2, a3, a4, a5, true, a6);
        if (!flag) {
            return a8;
        }
        if (a8 == a5) {
            return a8;
        }
        TextureAtlasSprite a9 = a8;
        int n = a7 = 0;
        while (true) {
            if (n >= 3) break;
            TextureAtlasSprite a10 = Class635.method2223(a, a2, a3, a4, a9, false, a6);
            if (a10 == a9) {
                return a9;
            }
            a9 = a10;
            n = ++a7;
        }
        return a9;
    }

    public static TextureAtlasSprite method2197(Class2784 a, int a2, TextureAtlasSprite a3) {
        if (a.intValue3 != 1) {
            return a3;
        }
        if (a2 >= 0 && a2 < array.length) {
            int a4 = array[a2];
            TextureAtlasSprite[] a5 = a.array;
            if (a4 >= 0 && a4 < a5.length) {
                return a5[a4];
            }
            return a3;
        }
        return a3;
    }

    /*
     * Enabled aggressive block sorting
     */
    private static TextureAtlasSprite method2198(Class2784 a, IBlockAccess a2, IBlockState a3, BlockPos a4, int a5, int a6, TextureAtlasSprite a7, int a8) {
        Class2784 class2784;
        boolean a9 = false;
        boolean a10 = false;
        switch (a5) {
            case 0: {
                switch (a6) {
                    case 0: 
                    case 1: {
                        return null;
                    }
                    case 2: {
                        Class2784 class27842 = a;
                        IBlockAccess iBlockAccess = a2;
                        a9 = Class635.method2200(class27842, iBlockAccess, a3, a4.west(), a6, a7, a8);
                        a10 = Class635.method2200(class27842, iBlockAccess, a3, a4.down(), a6, a7, a8);
                        break;
                    }
                    case 3: {
                        Class2784 class27843 = a;
                        IBlockAccess iBlockAccess = a2;
                        a9 = Class635.method2200(class27843, iBlockAccess, a3, a4.down(), a6, a7, a8);
                        a10 = Class635.method2200(class27843, iBlockAccess, a3, a4.west(), a6, a7, a8);
                        break;
                    }
                    case 4: {
                        Class2784 class27844 = a;
                        IBlockAccess iBlockAccess = a2;
                        a9 = Class635.method2200(class27844, iBlockAccess, a3, a4.north(), a6, a7, a8);
                        a10 = Class635.method2200(class27844, iBlockAccess, a3, a4.south(), a6, a7, a8);
                        break;
                    }
                    case 5: {
                        Class2784 class27845 = a;
                        IBlockAccess iBlockAccess = a2;
                        a9 = Class635.method2200(class27845, iBlockAccess, a3, a4.south(), a6, a7, a8);
                        a10 = Class635.method2200(class27845, iBlockAccess, a3, a4.north(), a6, a7, a8);
                        break;
                    }
                }
                break;
            }
            case 1: {
                switch (a6) {
                    case 0: {
                        Class2784 class27846 = a;
                        IBlockAccess iBlockAccess = a2;
                        a9 = Class635.method2200(class27846, iBlockAccess, a3, a4.down(), a6, a7, a8);
                        a10 = Class635.method2200(class27846, iBlockAccess, a3, a4.west(), a6, a7, a8);
                        break;
                    }
                    case 1: {
                        Class2784 class27847 = a;
                        IBlockAccess iBlockAccess = a2;
                        a9 = Class635.method2200(class27847, iBlockAccess, a3, a4.down(), a6, a7, a8);
                        a10 = Class635.method2200(class27847, iBlockAccess, a3, a4.west(), a6, a7, a8);
                        break;
                    }
                    case 2: 
                    case 3: {
                        return null;
                    }
                    case 4: {
                        Class2784 class27848 = a;
                        IBlockAccess iBlockAccess = a2;
                        a9 = Class635.method2200(class27848, iBlockAccess, a3, a4.up(), a6, a7, a8);
                        a10 = Class635.method2200(class27848, iBlockAccess, a3, a4.east(), a6, a7, a8);
                        break;
                    }
                    case 5: {
                        Class2784 class27849 = a;
                        IBlockAccess iBlockAccess = a2;
                        a9 = Class635.method2200(class27849, iBlockAccess, a3, a4.east(), a6, a7, a8);
                        a10 = Class635.method2200(class27849, iBlockAccess, a3, a4.up(), a6, a7, a8);
                        break;
                    }
                }
                break;
            }
            case 2: {
                switch (a6) {
                    case 0: {
                        Class2784 class278410 = a;
                        IBlockAccess iBlockAccess = a2;
                        a9 = Class635.method2200(class278410, iBlockAccess, a3, a4.north(), a6, a7, a8);
                        a10 = Class635.method2200(class278410, iBlockAccess, a3, a4.south(), a6, a7, a8);
                        break;
                    }
                    case 1: {
                        Class2784 class278411 = a;
                        IBlockAccess iBlockAccess = a2;
                        a9 = Class635.method2200(class278411, iBlockAccess, a3, a4.north(), a6, a7, a8);
                        a10 = Class635.method2200(class278411, iBlockAccess, a3, a4.south(), a6, a7, a8);
                        break;
                    }
                    case 2: {
                        Class2784 class278412 = a;
                        IBlockAccess iBlockAccess = a2;
                        a9 = Class635.method2200(class278412, iBlockAccess, a3, a4.up(), a6, a7, a8);
                        a10 = Class635.method2200(class278412, iBlockAccess, a3, a4.east(), a6, a7, a8);
                        break;
                    }
                    case 3: {
                        Class2784 class278413 = a;
                        IBlockAccess iBlockAccess = a2;
                        a9 = Class635.method2200(class278413, iBlockAccess, a3, a4.east(), a6, a7, a8);
                        a10 = Class635.method2200(class278413, iBlockAccess, a3, a4.up(), a6, a7, a8);
                        break;
                    }
                    case 4: 
                    case 5: {
                        return null;
                    }
                }
                break;
            }
            default: {
            }
        }
        int a11 = 3;
        if (a9) {
            if (a10) {
                a11 = 1;
                class2784 = a;
                return class2784.array[a11];
            }
            a11 = 2;
            class2784 = a;
            return class2784.array[a11];
        }
        if (a10) {
            a11 = 0;
            class2784 = a;
            return class2784.array[a11];
        }
        a11 = 3;
        class2784 = a;
        return class2784.array[a11];
    }

    private static TextureAtlasSprite method2199(Class2784 a, BlockPos a2, int a3) {
        Class2784 class2784;
        int a4;
        block5: {
            if (a.array.length == 1) {
                return a.array[0];
            }
            int a5 = a3 / a.intValue20 * a.intValue20;
            int a6 = SystemInfo.method2583(a2, a5) & Integer.MAX_VALUE;
            a4 = 0;
            if (a.array4 == null) {
                a4 = a6 % a.array.length;
                class2784 = a;
            } else {
                int a7;
                int a8 = a6 % a.intValue26;
                int[] a9 = a.array8;
                int n = a7 = 0;
                while (n < a9.length) {
                    if (a8 < a9[a7]) {
                        a4 = a7;
                        class2784 = a;
                        break block5;
                    }
                    n = ++a7;
                }
                class2784 = a;
            }
        }
        return class2784.array[a4];
    }

    private static boolean method2200(Class2784 a, IBlockAccess a2, IBlockState a3, BlockPos a4, int a5, TextureAtlasSprite a6, int a7) {
        IBlockState a8 = a2.getBlockState(a4);
        if (a3 == a8) {
            return true;
        }
        if (a.intValue27 == 2) {
            if (a8 == null) {
                return false;
            }
            if (a8 == iBlockState) {
                return false;
            }
            if (Class635.method2216(a2, a4, a8, a5) == a6) {
                return true;
            }
            return false;
        }
        if (a.intValue27 == 3) {
            if (a8 == null) {
                return false;
            }
            if (a8 == iBlockState) {
                return false;
            }
            if (a8.getBlock().getMaterial() == a3.getBlock().getMaterial()) {
                return true;
            }
            return false;
        }
        return false;
    }

    /*
     * Enabled aggressive block sorting
     */
    private static TextureAtlasSprite method2201(Class2784 a, IBlockAccess a2, IBlockState a3, BlockPos a4, int a5, int a6, TextureAtlasSprite a7, int a8) {
        Class2784 class2784;
        boolean a9 = false;
        boolean a10 = false;
        switch (a5) {
            case 0: {
                if (a6 == 1) return null;
                if (a6 == 0) {
                    return null;
                }
                Class2784 class27842 = a;
                IBlockAccess iBlockAccess = a2;
                a9 = Class635.method2200(class27842, iBlockAccess, a3, a4.up(), a6, a7, a8);
                a10 = Class635.method2200(class27842, iBlockAccess, a3, a4.east(), a6, a7, a8);
                break;
            }
            case 1: {
                if (a6 == 3) return null;
                if (a6 == 2) {
                    return null;
                }
                Class2784 class27843 = a;
                IBlockAccess iBlockAccess = a2;
                a9 = Class635.method2200(class27843, iBlockAccess, a3, a4.south(), a6, a7, a8);
                a10 = Class635.method2200(class27843, iBlockAccess, a3, a4.north(), a6, a7, a8);
                break;
            }
            case 2: {
                if (a6 == 5) return null;
                if (a6 == 4) {
                    return null;
                }
                Class2784 class27844 = a;
                IBlockAccess iBlockAccess = a2;
                a9 = Class635.method2200(class27844, iBlockAccess, a3, a4.down(), a6, a7, a8);
                a10 = Class635.method2200(class27844, iBlockAccess, a3, a4.west(), a6, a7, a8);
                break;
            }
        }
        int a11 = 3;
        if (a9) {
            if (a10) {
                a11 = 1;
                class2784 = a;
                return class2784.array[a11];
            }
            a11 = 2;
            class2784 = a;
            return class2784.array[a11];
        }
        if (a10) {
            a11 = 0;
            class2784 = a;
            return class2784.array[a11];
        }
        a11 = 3;
        class2784 = a;
        return class2784.array[a11];
    }

    private static BakedQuad method2202(BakedQuad a, TextureAtlasSprite a2) {
        int a3;
        int[] a4 = (int[])a.getVertexData().clone();
        TextureAtlasSprite a5 = a.getTextureAtlasSprite();
        int n = a3 = 0;
        while (true) {
            if (n >= 4) break;
            Class635.method2226(a4, a3++, a5, a2);
            n = a3;
        }
        BakedQuad a22 = new BakedQuad(a4, a.getTintIndex(), a.getFace(), a2);
        return a22;
    }

    private static void method2203(Class2784 a, List a2) {
        if (a.array6 != null) {
            int a3;
            int n = a3 = 0;
            while (n < a.array6.length) {
                int a4 = a.array6[a3];
                if (a4 < 0) {
                    SystemInfo.method2481(new StringBuilder().insert(0, "Invalid block ID: ").append(a4).toString());
                } else {
                    Class635.method2217(a, a2, a4);
                }
                n = ++a3;
            }
        }
    }

    private static TextureAtlasSprite method2204(Class2784 a, IBlockAccess a2, IBlockState a3, BlockPos a4, int a5, int a6, TextureAtlasSprite a7, int a8) {
        Class2784 class2784 = a;
        TextureAtlasSprite[] a9 = class2784.array;
        TextureAtlasSprite a10 = Class635.method2201(class2784, a2, a3, a4, a5, a6, a7, a8);
        if (a10 != null && a10 != a7) {
            if (a10 != a9[3]) {
                return a10;
            }
        }
        TextureAtlasSprite a11 = Class635.method2198(a, a2, a3, a4, a5, a6, a7, a8);
        if (a11 == a9[0]) {
            return a9[4];
        }
        if (a11 == a9[1]) {
            return a9[5];
        }
        if (a11 == a9[2]) {
            return a9[6];
        }
        return a11;
    }

    /*
     * Enabled aggressive block sorting
     */
    private static TextureAtlasSprite method2205(Class2784 a, BlockPos a2, int a3) {
        int n;
        if (a.array.length == 1) {
            return a.array[0];
        }
        BlockPos blockPos = a2;
        int a4 = blockPos.getY();
        int a5 = blockPos.getX();
        int a6 = blockPos.getZ();
        int a7 = 0;
        int a8 = 0;
        switch (a3) {
            case 0: {
                a7 = a4;
                a8 = a6;
                n = a7;
                break;
            }
            case 1: {
                a7 = a4;
                a8 = a6;
                n = a7;
                break;
            }
            case 2: {
                a7 = -a4 - 1;
                a8 = -a5;
                n = a7;
                break;
            }
            case 3: {
                a7 = a4;
                a8 = -a5;
                n = a7;
                break;
            }
            case 4: {
                a7 = a6;
                a8 = -a5;
                n = a7;
                break;
            }
            case 5: {
                a7 = -a6 - 1;
                a8 = -a5;
            }
            default: {
                n = a7;
            }
        }
        a7 = n % a.intValue16;
        a8 %= a.intValue9;
        if (a7 < 0) {
            a7 += a.intValue16;
        }
        if (a8 < 0) {
            a8 += a.intValue9;
        }
        int a9 = a8 * a.intValue16 + a7;
        return a.array[a9];
    }

    private static List method2206(Class2784[][] a) {
        ArrayList<ArrayList<Class2784>> a2 = new ArrayList<ArrayList<Class2784>>();
        if (a != null) {
            int a3;
            int n = a3 = 0;
            while (n < a.length) {
                Class2784[] a4 = a[a3];
                ArrayList<Class2784> a5 = null;
                if (a4 != null) {
                    a5 = new ArrayList<Class2784>(Arrays.asList(a4));
                }
                a2.add(a5);
                n = ++a3;
            }
        }
        return a2;
    }

    private static TextureAtlasSprite method2207(Class2784 a, IBlockAccess a2, IBlockState a3, BlockPos a4, int a5, int a6, TextureAtlasSprite a7, int a8) {
        Class2784 class2784 = a;
        TextureAtlasSprite[] a9 = class2784.array;
        TextureAtlasSprite a10 = Class635.method2198(class2784, a2, a3, a4, a5, a6, a7, a8);
        if (a10 != null && a10 != a7) {
            if (a10 != a9[3]) {
                return a10;
            }
        }
        TextureAtlasSprite a11 = Class635.method2201(a, a2, a3, a4, a5, a6, a7, a8);
        if (a11 == a9[0]) {
            return a9[4];
        }
        if (a11 == a9[1]) {
            return a9[5];
        }
        if (a11 == a9[2]) {
            return a9[6];
        }
        return a11;
    }

    private static void method2208(Class2784 a, List a2) {
        if (a.array2 != null) {
            int a3;
            int n = a3 = 0;
            while (n < a.array2.length) {
                TextureAtlasSprite a4 = a.array2[a3];
                if (!(a4 instanceof TextureAtlasSprite)) {
                    SystemInfo.method2481(new StringBuilder().insert(0, "TextureAtlasSprite is not TextureAtlasSprite: ").append(a4).append(", name: ").append(a4.getIconName()).toString());
                } else {
                    int a5 = a4.getOriginX();
                    if (a5 < 0) {
                        SystemInfo.method2481(new StringBuilder().insert(0, "Invalid tile ID: ").append(a5).append(", icon: ").append(a4.getIconName()).toString());
                    } else {
                        Class635.method2217(a, a2, a5);
                    }
                }
                n = ++a3;
            }
        }
    }

    private static String[] method2209(IResourcePack a) {
        int a2;
        ArrayList<String> a3 = new ArrayList<String>();
        String[] a4 = Class635.method2232();
        int n = a2 = 0;
        while (n < a4.length) {
            String a5 = a4[a2];
            ResourceLocation a6 = new ResourceLocation(a5);
            if (a.resourceExists(a6)) {
                a3.add(a5);
            }
            n = ++a2;
        }
        ArrayList<String> arrayList = a3;
        String[] a22 = arrayList.toArray(new String[arrayList.size()]);
        return a22;
    }

    /*
     * Enabled aggressive block sorting
     */
    private static int method2210(int a, int a2) {
        switch (a2) {
            case 3: {
                return 2;
            }
            case 4: {
                return 1;
            }
        }
        return 0;
    }

    public static int method2211(boolean a, boolean a2, boolean a3, boolean a4) {
        if (a2 && a) {
            if (a3) {
                if (a4) {
                    return 34;
                }
                return 50;
            }
            if (a4) {
                return 18;
            }
            return 2;
        }
        if (a2 && !a) {
            if (a3) {
                if (a4) {
                    return 35;
                }
                return 51;
            }
            if (a4) {
                return 19;
            }
            return 3;
        }
        if (!a2 && a) {
            if (a3) {
                if (a4) {
                    return 33;
                }
                return 49;
            }
            if (a4) {
                return 17;
            }
            return 1;
        }
        if (a3) {
            if (a4) {
                return 32;
            }
            return 48;
        }
        if (a4) {
            return 16;
        }
        return 0;
    }

    /*
     * Enabled aggressive block sorting
     */
    private static TextureAtlasSprite method2212(Class2784 a, IBlockAccess a2, IBlockState a3, BlockPos a4, int a5, TextureAtlasSprite a6, int a7, Yaml$2 a8) {
        Object a9;
        int a10;
        block28: {
            int n;
            block25: {
                int n2;
                int a11;
                BiomeGenBase a12;
                block29: {
                    block27: {
                        int a13 = a4.getX();
                        if (a13 < a.intValue32 || a13 > a.intValue38) break block27;
                        if (a.array5 == null) break block28;
                        a12 = a2.getBiomeGenForCoords(a4);
                        a10 = 0;
                        n2 = a11 = 0;
                        break block29;
                    }
                    return null;
                }
                while (n2 < a.array5.length) {
                    a9 = a.array5[a11];
                    if (a12 == a9) {
                        n = a10 = 1;
                        break block25;
                    }
                    n2 = ++a11;
                }
                n = a10;
            }
            if (n == 0) {
                return null;
            }
        }
        int a14 = 0;
        a10 = a7;
        Block a15 = a3.getBlock();
        if (a15 instanceof BlockRotatedPillar) {
            a14 = Class635.method2227(a5, a7);
            a10 = a7 & 3;
        }
        if (a15 instanceof BlockQuartz) {
            a14 = Class635.method2210(a5, a7);
            if (a10 > 2) {
                a10 = 2;
            }
        }
        if (a5 >= 0) {
            if (a.intValue30 != 63) {
                int a16 = a5;
                if (a14 != 0) {
                    a16 = Class635.method2229(a5, a14);
                }
                if ((1 << a16 & a.intValue30) == 0) {
                    return null;
                }
            }
        }
        if (a.array7 != null) {
            boolean bl;
            block26: {
                int a17;
                a9 = a.array7;
                boolean a18 = false;
                int n = a17 = 0;
                while (n < ((Object)a9).length) {
                    if (a9[a17] == a10) {
                        bl = a18 = true;
                        break block26;
                    }
                    n = ++a17;
                }
                bl = a18;
            }
            if (!bl) {
                return null;
            }
        }
        switch (a.intValue3) {
            case 1: {
                return Class635.method2218(a, a2, a3, a4, a5, a6, a7, a8);
            }
            case 2: {
                return Class635.method2198(a, a2, a3, a4, a14, a5, a6, a7);
            }
            case 3: {
                return Class635.method2228(a, a2, a3, a4, a14, a5, a6, a7);
            }
            case 4: {
                return Class635.method2199(a, a4, a5);
            }
            case 5: {
                return Class635.method2205(a, a4, a5);
            }
            case 6: {
                return Class635.method2201(a, a2, a3, a4, a14, a5, a6, a7);
            }
            case 7: {
                return Class635.method2230(a);
            }
            case 8: {
                return Class635.method2207(a, a2, a3, a4, a14, a5, a6, a7);
            }
            case 9: {
                return Class635.method2204(a, a2, a3, a4, a14, a5, a6, a7);
            }
        }
        return null;
    }

    public static int method2213(int a) {
        int a2 = a % 16;
        if (a2 == 1) {
            return a + 2;
        }
        if (a2 == 3) {
            return a - 2;
        }
        return a;
    }

    private static Class2784[][] method2214(List a) {
        int a2;
        Class2784[][] a3 = new Class2784[a.size()][];
        int n = a2 = 0;
        while (n < a.size()) {
            List a4 = (List)a.get(a2);
            if (a4 != null) {
                List list = a4;
                Class2784[] a5 = list.toArray(new Class2784[list.size()]);
                a3[a2] = a5;
            }
            n = ++a2;
        }
        return a3;
    }

    public Class635() {
        Class635 a;
    }

    static {
        array3 = null;
        array4 = null;
        array2 = null;
        flag = false;
        String[] stringArray = new String[27];
        stringArray[0] = "";
        stringArray[1] = "a";
        stringArray[2] = "b";
        stringArray[3] = "c";
        stringArray[4] = "d";
        stringArray[5] = "e";
        stringArray[6] = "f";
        stringArray[7] = "g";
        stringArray[8] = "h";
        stringArray[9] = "i";
        stringArray[10] = "j";
        stringArray[11] = "k";
        stringArray[12] = "l";
        stringArray[13] = "m";
        stringArray[14] = "n";
        stringArray[15] = "o";
        stringArray[16] = "p";
        stringArray[17] = "q";
        stringArray[18] = "r";
        stringArray[19] = "s";
        stringArray[20] = "t";
        stringArray[21] = "u";
        stringArray[22] = "v";
        stringArray[23] = "w";
        stringArray[24] = "x";
        stringArray[25] = "y";
        stringArray[26] = "z";
        array5 = stringArray;
        int[] nArray = new int[64];
        nArray[0] = 0;
        nArray[1] = 1;
        nArray[2] = 2;
        nArray[3] = 3;
        nArray[4] = 4;
        nArray[5] = 5;
        nArray[6] = 6;
        nArray[7] = 7;
        nArray[8] = 8;
        nArray[9] = 9;
        nArray[10] = 10;
        nArray[11] = 11;
        nArray[12] = 0;
        nArray[13] = 0;
        nArray[14] = 0;
        nArray[15] = 0;
        nArray[16] = 12;
        nArray[17] = 13;
        nArray[18] = 14;
        nArray[19] = 15;
        nArray[20] = 16;
        nArray[21] = 17;
        nArray[22] = 18;
        nArray[23] = 19;
        nArray[24] = 20;
        nArray[25] = 21;
        nArray[26] = 22;
        nArray[27] = 23;
        nArray[28] = 0;
        nArray[29] = 0;
        nArray[30] = 0;
        nArray[31] = 0;
        nArray[32] = 24;
        nArray[33] = 25;
        nArray[34] = 26;
        nArray[35] = 27;
        nArray[36] = 28;
        nArray[37] = 29;
        nArray[38] = 30;
        nArray[39] = 31;
        nArray[40] = 32;
        nArray[41] = 33;
        nArray[42] = 34;
        nArray[43] = 35;
        nArray[44] = 0;
        nArray[45] = 0;
        nArray[46] = 0;
        nArray[47] = 0;
        nArray[48] = 36;
        nArray[49] = 37;
        nArray[50] = 38;
        nArray[51] = 39;
        nArray[52] = 40;
        nArray[53] = 41;
        nArray[54] = 42;
        nArray[55] = 43;
        nArray[56] = 44;
        nArray[57] = 45;
        nArray[58] = 46;
        nArray[59] = 0;
        nArray[60] = 0;
        nArray[61] = 0;
        nArray[62] = 0;
        nArray[63] = 0;
        array = nArray;
        iBlockState = Blocks.obsidian.getDefaultState();
        textureAtlasSprite = null;
    }

    public static void method2215(TextureMap a, IResourcePack a2) {
        int a3;
        String[] a4 = Class635.method2219(a2, "mcpatcher/ctm/", ".properties");
        Arrays.sort(a4);
        List a5 = Class635.method2206(array2);
        List a6 = Class635.method2206(array4);
        int n = a3 = 0;
        while (n < a4.length) {
            InputStream a7;
            String a8;
            block6: {
                a8 = a4[a3];
                SystemInfo.method2513(new StringBuilder().insert(0, "ConnectedTextures: ").append(a8).toString());
                ResourceLocation a9 = new ResourceLocation(a8);
                a7 = a2.getInputStream(a9);
                if (a7 != null) break block6;
                SystemInfo.method2481(new StringBuilder().insert(0, "ConnectedTextures file not found: ").append(a8).toString());
            }
            try {
                Properties a10 = new Properties();
                a10.load(a7);
                Class2784 a11 = new Class2784(a10, a8);
                if (a11.method3153(a8)) {
                    Class2784 class2784 = a11;
                    a11.method3149(a);
                    Class635.method2208(class2784, a5);
                    Class635.method2203(class2784, a6);
                }
            }
            catch (FileNotFoundException a12) {
                SystemInfo.method2481(new StringBuilder().insert(0, "ConnectedTextures file not found: ").append(a8).toString());
            }
            catch (IOException a13) {
                a13.printStackTrace();
            }
            n = ++a3;
        }
        array4 = Class635.method2214(a6);
        array2 = Class635.method2214(a5);
        flag = Class635.method2222();
        SystemInfo.method2513(new StringBuilder().insert(0, "Multipass connected textures: ").append(flag).toString());
    }

    private static TextureAtlasSprite method2216(IBlockAccess a, BlockPos a2, IBlockState a3, int a4) {
        int a5;
        a3 = a3.getBlock().getActualState(a3, a, a2);
        IBakedModel a6 = Minecraft.getMinecraft().getBlockRendererDispatcher().getBlockModelShapes().getModelForState(a3);
        if (a6 == null) {
            return null;
        }
        EnumFacing a7 = Class635.method2194(a4);
        List a8 = a6.getFaceQuads(a7);
        if (a8.size() > 0) {
            BakedQuad a9 = (BakedQuad)a8.get(0);
            return a9.getTextureAtlasSprite();
        }
        List a10 = a6.getGeneralQuads();
        int n = a5 = 0;
        while (n < a10.size()) {
            BakedQuad a11 = (BakedQuad)a10.get(a5);
            if (a11.getFace() == a7) {
                return a11.getTextureAtlasSprite();
            }
            n = ++a5;
        }
        return null;
    }

    private static void method2217(Class2784 a, List a2, int a3) {
        int n = a3;
        while (n >= a2.size()) {
            n = a3;
            a2.add(null);
        }
        ArrayList<Class2784> a4 = (ArrayList<Class2784>)a2.get(a3);
        if (a4 == null) {
            a4 = new ArrayList<Class2784>();
            a2.set(a3, a4);
        }
        a4.add(a);
    }

    /*
     * Enabled aggressive block sorting
     */
    private static TextureAtlasSprite method2218(Class2784 a, IBlockAccess a2, IBlockState a3, BlockPos a4, int a5, TextureAtlasSprite a6, int a7, Yaml$2 a8) {
        Class2784 class2784;
        int n;
        int n2;
        int a9;
        boolean[] a10;
        block168: {
            block174: {
                block173: {
                    boolean[] blArray;
                    boolean bl;
                    block172: {
                        block171: {
                            boolean[] blArray2;
                            boolean bl2;
                            block170: {
                                boolean[] blArray3;
                                boolean bl3;
                                block169: {
                                    boolean[] blArray4;
                                    boolean bl4;
                                    block167: {
                                        a10 = a8.method1873();
                                        switch (a5) {
                                            case 0: {
                                                a10[0] = Class635.method2200(a, a2, a3, a4.down(), a5, a6, a7);
                                                a10[1] = Class635.method2200(a, a2, a3, a4.west(), a5, a6, a7);
                                                a10[2] = Class635.method2200(a, a2, a3, a4.north(), a5, a6, a7);
                                                a10[3] = Class635.method2200(a, a2, a3, a4.south(), a5, a6, a7);
                                                break;
                                            }
                                            case 1: {
                                                a10[0] = Class635.method2200(a, a2, a3, a4.down(), a5, a6, a7);
                                                a10[1] = Class635.method2200(a, a2, a3, a4.west(), a5, a6, a7);
                                                a10[2] = Class635.method2200(a, a2, a3, a4.south(), a5, a6, a7);
                                                a10[3] = Class635.method2200(a, a2, a3, a4.north(), a5, a6, a7);
                                                break;
                                            }
                                            case 2: {
                                                a10[0] = Class635.method2200(a, a2, a3, a4.west(), a5, a6, a7);
                                                a10[1] = Class635.method2200(a, a2, a3, a4.down(), a5, a6, a7);
                                                a10[2] = Class635.method2200(a, a2, a3, a4.up(), a5, a6, a7);
                                                a10[3] = Class635.method2200(a, a2, a3, a4.east(), a5, a6, a7);
                                                break;
                                            }
                                            case 3: {
                                                a10[0] = Class635.method2200(a, a2, a3, a4.down(), a5, a6, a7);
                                                a10[1] = Class635.method2200(a, a2, a3, a4.west(), a5, a6, a7);
                                                a10[2] = Class635.method2200(a, a2, a3, a4.up(), a5, a6, a7);
                                                a10[3] = Class635.method2200(a, a2, a3, a4.east(), a5, a6, a7);
                                                break;
                                            }
                                            case 4: {
                                                a10[0] = Class635.method2200(a, a2, a3, a4.north(), a5, a6, a7);
                                                a10[1] = Class635.method2200(a, a2, a3, a4.south(), a5, a6, a7);
                                                a10[2] = Class635.method2200(a, a2, a3, a4.up(), a5, a6, a7);
                                                a10[3] = Class635.method2200(a, a2, a3, a4.east(), a5, a6, a7);
                                                break;
                                            }
                                            case 5: {
                                                a10[0] = Class635.method2200(a, a2, a3, a4.south(), a5, a6, a7);
                                                a10[1] = Class635.method2200(a, a2, a3, a4.north(), a5, a6, a7);
                                                a10[2] = Class635.method2200(a, a2, a3, a4.up(), a5, a6, a7);
                                                a10[3] = Class635.method2200(a, a2, a3, a4.east(), a5, a6, a7);
                                                break;
                                            }
                                        }
                                        a9 = 0;
                                        boolean bl5 = a10[0] & !a10[1] & !a10[2];
                                        boolean bl6 = !a10[3];
                                        if (!(bl5 & bl6)) break block167;
                                        n2 = a9 = 3;
                                        break block168;
                                    }
                                    if (!a10[0]) {
                                        bl4 = true;
                                        blArray4 = a10;
                                    } else {
                                        bl4 = false;
                                        blArray4 = a10;
                                    }
                                    boolean bl7 = bl4 & blArray4[1] & !a10[2];
                                    boolean bl8 = !a10[3];
                                    if (!(bl7 & bl8)) break block169;
                                    n2 = a9 = 1;
                                    break block168;
                                }
                                if (!a10[0]) {
                                    bl3 = true;
                                    blArray3 = a10;
                                } else {
                                    bl3 = false;
                                    blArray3 = a10;
                                }
                                boolean bl9 = bl3 & !blArray3[1] & a10[2];
                                boolean bl10 = !a10[3];
                                if (!(bl9 & bl10)) break block170;
                                n2 = a9 = 12;
                                break block168;
                            }
                            if (!a10[0]) {
                                bl2 = true;
                                blArray2 = a10;
                            } else {
                                bl2 = false;
                                blArray2 = a10;
                            }
                            boolean bl11 = bl2 & !blArray2[1];
                            boolean bl12 = !a10[2];
                            if (!(bl11 & bl12 & a10[3])) break block171;
                            n2 = a9 = 36;
                            break block168;
                        }
                        boolean bl13 = a10[0] & a10[1] & !a10[2];
                        boolean bl14 = !a10[3];
                        if (!(bl13 & bl14)) break block172;
                        n2 = a9 = 2;
                        break block168;
                    }
                    if (!a10[0]) {
                        bl = true;
                        blArray = a10;
                    } else {
                        bl = false;
                        blArray = a10;
                    }
                    boolean bl15 = !blArray[1];
                    if (!(bl & bl15 & a10[2] & a10[3])) break block173;
                    n2 = a9 = 24;
                    break block168;
                }
                boolean bl = a10[0] & !a10[1] & a10[2];
                boolean bl16 = !a10[3];
                if (!(bl & bl16)) break block174;
                n2 = a9 = 15;
                break block168;
            }
            boolean bl = a10[0] & !a10[1];
            boolean bl17 = !a10[2];
            if (bl & bl17 & a10[3]) {
                n2 = a9 = 39;
            } else {
                boolean[] blArray;
                boolean bl18;
                if (!a10[0]) {
                    bl18 = true;
                    blArray = a10;
                } else {
                    bl18 = false;
                    blArray = a10;
                }
                boolean bl19 = bl18 & blArray[1] & a10[2];
                boolean bl20 = !a10[3];
                if (bl19 & bl20) {
                    n2 = a9 = 13;
                } else {
                    boolean[] blArray5;
                    boolean bl21;
                    if (!a10[0]) {
                        bl21 = true;
                        blArray5 = a10;
                    } else {
                        bl21 = false;
                        blArray5 = a10;
                    }
                    boolean bl22 = bl21 & blArray5[1];
                    boolean bl23 = !a10[2];
                    if (bl22 & bl23 & a10[3]) {
                        n2 = a9 = 37;
                    } else {
                        boolean[] blArray6;
                        boolean bl24;
                        if (!a10[0]) {
                            bl24 = true;
                            blArray6 = a10;
                        } else {
                            bl24 = false;
                            blArray6 = a10;
                        }
                        if (bl24 & blArray6[1] & a10[2] & a10[3]) {
                            n2 = a9 = 25;
                        } else {
                            boolean bl25 = a10[0];
                            boolean bl26 = !a10[1];
                            if (bl25 & bl26 & a10[2] & a10[3]) {
                                n2 = a9 = 27;
                            } else {
                                boolean bl27 = a10[0] & a10[1];
                                boolean bl28 = !a10[2];
                                if (bl27 & bl28 & a10[3]) {
                                    n2 = a9 = 38;
                                } else {
                                    boolean bl29 = a10[0] & a10[1] & a10[2];
                                    boolean bl30 = !a10[3];
                                    if (bl29 & bl30) {
                                        n2 = a9 = 14;
                                    } else {
                                        if (a10[0] & a10[1] & a10[2] & a10[3]) {
                                            a9 = 26;
                                        }
                                        n2 = a9;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        if (n2 == 0) {
            return a.array[a9];
        }
        if (!SystemInfo.method2559()) {
            return a.array[a9];
        }
        switch (a5) {
            case 0: {
                a10[0] = !Class635.method2200(a, a2, a3, a4.west().north(), a5, a6, a7);
                a10[1] = !Class635.method2200(a, a2, a3, a4.down().north(), a5, a6, a7);
                a10[2] = !Class635.method2200(a, a2, a3, a4.west().south(), a5, a6, a7);
                a10[3] = !Class635.method2200(a, a2, a3, a4.down().south(), a5, a6, a7);
                n = a9;
                break;
            }
            case 1: {
                a10[0] = !Class635.method2200(a, a2, a3, a4.west().south(), a5, a6, a7);
                a10[1] = !Class635.method2200(a, a2, a3, a4.down().south(), a5, a6, a7);
                a10[2] = !Class635.method2200(a, a2, a3, a4.west().north(), a5, a6, a7);
                a10[3] = !Class635.method2200(a, a2, a3, a4.down().north(), a5, a6, a7);
                n = a9;
                break;
            }
            case 2: {
                a10[0] = !Class635.method2200(a, a2, a3, a4.down().up(), a5, a6, a7);
                a10[1] = !Class635.method2200(a, a2, a3, a4.west().up(), a5, a6, a7);
                a10[2] = !Class635.method2200(a, a2, a3, a4.down().east(), a5, a6, a7);
                a10[3] = !Class635.method2200(a, a2, a3, a4.west().east(), a5, a6, a7);
                n = a9;
                break;
            }
            case 3: {
                a10[0] = !Class635.method2200(a, a2, a3, a4.west().up(), a5, a6, a7);
                a10[1] = !Class635.method2200(a, a2, a3, a4.down().up(), a5, a6, a7);
                a10[2] = !Class635.method2200(a, a2, a3, a4.west().east(), a5, a6, a7);
                a10[3] = !Class635.method2200(a, a2, a3, a4.down().east(), a5, a6, a7);
                n = a9;
                break;
            }
            case 4: {
                a10[0] = !Class635.method2200(a, a2, a3, a4.up().south(), a5, a6, a7);
                a10[1] = !Class635.method2200(a, a2, a3, a4.up().north(), a5, a6, a7);
                a10[2] = !Class635.method2200(a, a2, a3, a4.east().south(), a5, a6, a7);
                a10[3] = !Class635.method2200(a, a2, a3, a4.east().north(), a5, a6, a7);
                n = a9;
                break;
            }
            case 5: {
                a10[0] = !Class635.method2200(a, a2, a3, a4.up().north(), a5, a6, a7);
                a10[1] = !Class635.method2200(a, a2, a3, a4.up().south(), a5, a6, a7);
                a10[2] = !Class635.method2200(a, a2, a3, a4.east().north(), a5, a6, a7);
                a10[3] = !Class635.method2200(a, a2, a3, a4.east().south(), a5, a6, a7);
            }
            default: {
                n = a9;
            }
        }
        if (n == 13) {
            if (a10[0]) {
                a9 = 4;
                class2784 = a;
                return class2784.array[a9];
            }
        }
        if (a9 == 15) {
            if (a10[1]) {
                a9 = 5;
                class2784 = a;
                return class2784.array[a9];
            }
        }
        if (a9 == 37) {
            if (a10[2]) {
                a9 = 16;
                class2784 = a;
                return class2784.array[a9];
            }
        }
        if (a9 == 39) {
            if (a10[3]) {
                a9 = 17;
                class2784 = a;
                return class2784.array[a9];
            }
        }
        if (a9 == 14) {
            if (a10[0]) {
                if (a10[1]) {
                    a9 = 7;
                    class2784 = a;
                    return class2784.array[a9];
                }
            }
        }
        if (a9 == 25) {
            if (a10[0]) {
                if (a10[2]) {
                    a9 = 6;
                    class2784 = a;
                    return class2784.array[a9];
                }
            }
        }
        if (a9 == 27) {
            if (a10[3]) {
                if (a10[1]) {
                    a9 = 19;
                    class2784 = a;
                    return class2784.array[a9];
                }
            }
        }
        if (a9 == 38) {
            if (a10[3]) {
                if (a10[2]) {
                    a9 = 18;
                    class2784 = a;
                    return class2784.array[a9];
                }
            }
        }
        if (a9 == 14) {
            if (!a10[0]) {
                if (a10[1]) {
                    a9 = 31;
                    class2784 = a;
                    return class2784.array[a9];
                }
            }
        }
        if (a9 == 25) {
            if (a10[0]) {
                if (!a10[2]) {
                    a9 = 30;
                    class2784 = a;
                    return class2784.array[a9];
                }
            }
        }
        if (a9 == 27) {
            if (!a10[3]) {
                if (a10[1]) {
                    a9 = 41;
                    class2784 = a;
                    return class2784.array[a9];
                }
            }
        }
        if (a9 == 38) {
            if (a10[3]) {
                if (!a10[2]) {
                    a9 = 40;
                    class2784 = a;
                    return class2784.array[a9];
                }
            }
        }
        if (a9 == 14) {
            if (a10[0]) {
                if (!a10[1]) {
                    a9 = 29;
                    class2784 = a;
                    return class2784.array[a9];
                }
            }
        }
        if (a9 == 25) {
            if (!a10[0]) {
                if (a10[2]) {
                    a9 = 28;
                    class2784 = a;
                    return class2784.array[a9];
                }
            }
        }
        if (a9 == 27) {
            if (a10[3]) {
                if (!a10[1]) {
                    a9 = 43;
                    class2784 = a;
                    return class2784.array[a9];
                }
            }
        }
        if (a9 == 38) {
            if (!a10[3]) {
                if (a10[2]) {
                    a9 = 42;
                    class2784 = a;
                    return class2784.array[a9];
                }
            }
        }
        if (a9 == 26) {
            if (a10[0]) {
                if (a10[1]) {
                    if (a10[2]) {
                        if (a10[3]) {
                            a9 = 46;
                            class2784 = a;
                            return class2784.array[a9];
                        }
                    }
                }
            }
        }
        if (a9 == 26) {
            if (!a10[0]) {
                if (a10[1]) {
                    if (a10[2]) {
                        if (a10[3]) {
                            a9 = 9;
                            class2784 = a;
                            return class2784.array[a9];
                        }
                    }
                }
            }
        }
        if (a9 == 26) {
            if (a10[0]) {
                if (!a10[1]) {
                    if (a10[2]) {
                        if (a10[3]) {
                            a9 = 21;
                            class2784 = a;
                            return class2784.array[a9];
                        }
                    }
                }
            }
        }
        if (a9 == 26) {
            if (a10[0]) {
                if (a10[1]) {
                    if (!a10[2]) {
                        if (a10[3]) {
                            a9 = 8;
                            class2784 = a;
                            return class2784.array[a9];
                        }
                    }
                }
            }
        }
        if (a9 == 26) {
            if (a10[0]) {
                if (a10[1]) {
                    if (a10[2]) {
                        if (!a10[3]) {
                            a9 = 20;
                            class2784 = a;
                            return class2784.array[a9];
                        }
                    }
                }
            }
        }
        if (a9 == 26) {
            if (a10[0]) {
                if (a10[1]) {
                    if (!a10[2]) {
                        if (!a10[3]) {
                            a9 = 11;
                            class2784 = a;
                            return class2784.array[a9];
                        }
                    }
                }
            }
        }
        if (a9 == 26) {
            if (!a10[0]) {
                if (!a10[1]) {
                    if (a10[2]) {
                        if (a10[3]) {
                            a9 = 22;
                            class2784 = a;
                            return class2784.array[a9];
                        }
                    }
                }
            }
        }
        if (a9 == 26) {
            if (!a10[0]) {
                if (a10[1]) {
                    if (!a10[2]) {
                        if (a10[3]) {
                            a9 = 23;
                            class2784 = a;
                            return class2784.array[a9];
                        }
                    }
                }
            }
        }
        if (a9 == 26) {
            if (a10[0]) {
                if (!a10[1]) {
                    if (a10[2]) {
                        if (!a10[3]) {
                            a9 = 10;
                            class2784 = a;
                            return class2784.array[a9];
                        }
                    }
                }
            }
        }
        if (a9 == 26) {
            if (a10[0]) {
                if (!a10[1]) {
                    if (!a10[2]) {
                        if (a10[3]) {
                            a9 = 34;
                            class2784 = a;
                            return class2784.array[a9];
                        }
                    }
                }
            }
        }
        if (a9 == 26) {
            if (!a10[0]) {
                if (a10[1]) {
                    if (a10[2]) {
                        if (!a10[3]) {
                            a9 = 35;
                            class2784 = a;
                            return class2784.array[a9];
                        }
                    }
                }
            }
        }
        if (a9 == 26) {
            if (a10[0]) {
                if (!a10[1]) {
                    if (!a10[2]) {
                        if (!a10[3]) {
                            a9 = 32;
                            class2784 = a;
                            return class2784.array[a9];
                        }
                    }
                }
            }
        }
        if (a9 == 26) {
            if (!a10[0]) {
                if (a10[1]) {
                    if (!a10[2]) {
                        if (!a10[3]) {
                            a9 = 33;
                            class2784 = a;
                            return class2784.array[a9];
                        }
                    }
                }
            }
        }
        if (a9 == 26) {
            if (!a10[0]) {
                if (!a10[1]) {
                    if (a10[2]) {
                        if (!a10[3]) {
                            a9 = 44;
                            class2784 = a;
                            return class2784.array[a9];
                        }
                    }
                }
            }
        }
        if (a9 == 26) {
            if (!a10[0]) {
                if (!a10[1]) {
                    if (!a10[2]) {
                        if (a10[3]) {
                            a9 = 45;
                        }
                    }
                }
            }
        }
        class2784 = a;
        return class2784.array[a9];
    }

    private static String[] method2219(IResourcePack a, String a2, String a3) {
        if (a instanceof DefaultResourcePack) {
            return Class635.method2209(a);
        }
        if (!(a instanceof AbstractResourcePack)) {
            return new String[0];
        }
        File a4 = Class834.method2261((AbstractResourcePack)a);
        if (a4 == null) {
            return new String[0];
        }
        File file = a4;
        if (a4.isDirectory()) {
            return Class635.method2221(file, "", a2, a3);
        }
        if (file.isFile()) {
            return Class635.method2195(a4, a2, a3);
        }
        return new String[0];
    }

    private static BakedQuad method2220(TextureAtlasSprite a, Block a2, IBlockState a3, BakedQuad a4) {
        if (array3 == null) {
            return a4;
        }
        int a5 = a.getOriginX();
        if (a5 >= 0 && a5 < array3.length) {
            BakedQuad a6;
            IdentityHashMap<BakedQuad, BakedQuad> a7 = array3[a5];
            if (a7 == null) {
                Class635.array3[a5] = a7 = new IdentityHashMap<BakedQuad, BakedQuad>(1);
            }
            if ((a6 = (BakedQuad)a7.get(a4)) == null) {
                a6 = Class635.method2202(a4, a);
                a7.put(a4, a6);
            }
            return a6;
        }
        return a4;
    }

    /*
     * WARNING - void declaration
     */
    private static String[] method2221(File a, String a2, String a3, String a4) {
        int a5;
        ArrayList<Object> a6 = new ArrayList<Object>();
        String a7 = "assets/minecraft/";
        File[] a8 = a.listFiles();
        if (a8 == null) {
            return new String[0];
        }
        int n = a5 = 0;
        while (n < a8.length) {
            String a9;
            File a10 = a8[a5];
            if (a10.isFile()) {
                a9 = new StringBuilder().insert(0, a2).append(a10.getName()).toString();
                if (a9.startsWith(a7) && (a9 = a9.substring(a7.length())).startsWith(a3) && a9.endsWith(a4)) {
                    a6.add(a9);
                }
            } else if (a10.isDirectory()) {
                int a11;
                a9 = new StringBuilder().insert(0, a2).append(a10.getName()).append("/").toString();
                String[] a12 = Class635.method2221(a10, a9, a3, a4);
                int n2 = a11 = 0;
                while (n2 < a12.length) {
                    void a13;
                    String string = a12[a11];
                    a6.add(a13);
                    n2 = ++a11;
                }
            }
            n = ++a5;
        }
        ArrayList<Object> arrayList = a6;
        String[] a22 = arrayList.toArray(new String[arrayList.size()]);
        return a22;
    }

    private static boolean method2222() {
        int a;
        Object a2;
        int a3;
        ArrayList<Class2784> a4 = new ArrayList<Class2784>();
        int n = a3 = 0;
        while (n < array2.length) {
            a2 = array2[a3];
            if (a2 != null) {
                a4.addAll(Arrays.asList(a2));
            }
            n = ++a3;
        }
        int n2 = a3 = 0;
        while (n2 < array4.length) {
            a2 = array4[a3];
            if (a2 != null) {
                a4.addAll(Arrays.asList(a2));
            }
            n2 = ++a3;
        }
        ArrayList<Class2784> arrayList = a4;
        Class2784[] a22 = arrayList.toArray(new Class2784[arrayList.size()]);
        a2 = new HashSet();
        HashSet<TextureAtlasSprite> a5 = new HashSet<TextureAtlasSprite>();
        int n3 = a = 0;
        while (n3 < a22.length) {
            Class2784 a6 = a22[a];
            if (a6.array2 != null) {
                a2.addAll(Arrays.asList(a6.array2));
            }
            if (a6.array != null) {
                a5.addAll(Arrays.asList(a6.array));
            }
            n3 = ++a;
        }
        Object object = a2;
        object.retainAll(a5);
        if (!object.isEmpty()) {
            return true;
        }
        return false;
    }

    public static TextureAtlasSprite method2223(IBlockAccess a, IBlockState a2, BlockPos a3, EnumFacing a4, TextureAtlasSprite a5, boolean a6, Yaml$2 a7) {
        Class2784 a8;
        int a9;
        int a10;
        int a11;
        Class2784[] a12;
        int a13;
        Block a14 = a2.getBlock();
        if (array2 != null && (a13 = a5.getOriginX()) >= 0 && a13 < array2.length && (a12 = array2[a13]) != null) {
            a11 = a7.method1878();
            a10 = Class635.method2224(a4);
            int n = a9 = 0;
            while (n < a12.length) {
                TextureAtlasSprite a15;
                int a16;
                a8 = a12[a9];
                if (a8 != null && a8.method3163(a16 = a7.method1867()) && (a15 = Class635.method2212(a8, a, a2, a3, a10, a5, a11, a7)) != null) {
                    return a15;
                }
                n = ++a9;
            }
        }
        if (array4 != null && a6 && (a13 = a7.method1867()) >= 0 && a13 < array4.length && (a12 = array4[a13]) != null) {
            a11 = a7.method1878();
            a10 = Class635.method2224(a4);
            int n = a9 = 0;
            while (n < a12.length) {
                TextureAtlasSprite a17;
                a8 = a12[a9];
                if (a8 != null && a8.method3134(a5) && (a17 = Class635.method2212(a8, a, a2, a3, a10, a5, a11, a7)) != null) {
                    return a17;
                }
                n = ++a9;
            }
        }
        return a5;
    }

    /*
     * Enabled aggressive block sorting
     */
    public static int method2224(EnumFacing a) {
        if (a == null) {
            return -1;
        }
        switch (a) {
            case SOUTH: {
                return 0;
            }
            case DOWN: {
                return 1;
            }
            case EAST: {
                return 5;
            }
            case UP: {
                return 4;
            }
            case WEST: {
                return 2;
            }
            case NORTH: {
                return 3;
            }
        }
        return -1;
    }

    public static synchronized BakedQuad method2225(IBlockAccess a, IBlockState a2, BlockPos a3, BakedQuad a4, Yaml$2 a5) {
        Object a6;
        TextureAtlasSprite a7 = a4.getTextureAtlasSprite();
        if (a7 == null) {
            return a4;
        }
        Block a8 = a2.getBlock();
        EnumFacing a9 = a4.getFace();
        if (a8 instanceof BlockPane && a7.getIconName().startsWith("minecraft:blocks/glass_pane_top") && (a6 = a.getBlockState(a3.offset(a4.getFace()))) == a2) {
            return Class635.method2220(textureAtlasSprite, a8, a2, a4);
        }
        a6 = Class635.method2196(a, a2, a3, a9, a7, a5);
        if (a6 == a7) {
            return a4;
        }
        return Class635.method2220((TextureAtlasSprite)a6, a8, a2, a4);
    }

    /*
     * WARNING - void declaration
     */
    private static void method2226(int[] a, int a2, TextureAtlasSprite a3, TextureAtlasSprite a4) {
        void a5;
        int n = 7 * a2;
        int[] nArray = a;
        float a6 = Float.intBitsToFloat(a[a5 + 4]);
        float a7 = Float.intBitsToFloat(nArray[a5 + 4 + true]);
        double a8 = a3.method3197(a6);
        double a9 = a3.method3190(a7);
        a[a5 + 4] = Float.floatToRawIntBits(a4.getInterpolatedU(a8));
        nArray[a5 + 4 + true] = Float.floatToRawIntBits(a4.getInterpolatedV(a9));
    }

    /*
     * Enabled aggressive block sorting
     */
    private static int method2227(int a, int a2) {
        switch ((a2 & 0xC) >> 2) {
            case 1: {
                return 2;
            }
            case 2: {
                return 1;
            }
        }
        return 0;
    }

    /*
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    private static TextureAtlasSprite method2228(Class2784 a, IBlockAccess a2, IBlockState a3, BlockPos a4, int a5, int a6, TextureAtlasSprite a7, int a8) {
        boolean bl;
        boolean a9 = false;
        switch (a5) {
            case 0: {
                if (a6 == 1) return null;
                if (a6 == 0) {
                    return null;
                }
                bl = a9 = Class635.method2200(a, a2, a3, a4.east(), a6, a7, a8);
                break;
            }
            case 1: {
                if (a6 == 3) return null;
                if (a6 == 2) {
                    return null;
                }
                bl = a9 = Class635.method2200(a, a2, a3, a4.south(), a6, a7, a8);
                break;
            }
            case 2: {
                if (a6 == 5) return null;
                if (a6 == 4) {
                    return null;
                }
                a9 = Class635.method2200(a, a2, a3, a4.west(), a6, a7, a8);
            }
            default: {
                bl = a9;
            }
        }
        if (!bl) return null;
        return a.array[0];
    }

    /*
     * Enabled aggressive block sorting
     */
    private static int method2229(int a, int a2) {
        switch (a2) {
            case 0: {
                return a;
            }
            case 1: {
                switch (a) {
                    case 0: {
                        return 2;
                    }
                    case 1: {
                        return 3;
                    }
                    case 2: {
                        return 1;
                    }
                    case 3: {
                        return 0;
                    }
                }
                return a;
            }
            case 2: {
                switch (a) {
                    case 0: {
                        return 4;
                    }
                    case 1: {
                        return 5;
                    }
                    default: {
                        return a;
                    }
                    case 4: {
                        return 1;
                    }
                    case 5: 
                }
                return 0;
            }
        }
        return a;
    }

    private static TextureAtlasSprite method2230(Class2784 a) {
        return a.array[0];
    }

    private static void method2231(TextureMap a) {
    }

    private static String[] method2232() {
        int a;
        ArrayList<String> a2 = new ArrayList<String>();
        String a3 = "mcpatcher/ctm/default/";
        if (SystemInfo.method2527(new ResourceLocation("textures/blocks/glass.png"))) {
            a2.add(a3 + "glass.properties");
            a2.add(a3 + "glasspane.properties");
        }
        if (SystemInfo.method2527(new ResourceLocation("textures/blocks/bookshelf.png"))) {
            a2.add(a3 + "bookshelf.properties");
        }
        if (SystemInfo.method2527(new ResourceLocation("textures/blocks/sandstone_normal.png"))) {
            a2.add(a3 + "sandstone.properties");
        }
        String[] stringArray = new String[16];
        stringArray[0] = "white";
        stringArray[1] = "orange";
        stringArray[2] = "magenta";
        stringArray[3] = "light_blue";
        stringArray[4] = "yellow";
        stringArray[5] = "lime";
        stringArray[6] = "pink";
        stringArray[7] = "gray";
        stringArray[8] = "silver";
        stringArray[9] = "cyan";
        stringArray[10] = "purple";
        stringArray[11] = "blue";
        stringArray[12] = "brown";
        stringArray[13] = "green";
        stringArray[14] = "red";
        stringArray[15] = "black";
        String[] a4 = stringArray;
        int n = a = 0;
        while (n < a4.length) {
            String a5 = a4[a];
            if (SystemInfo.method2527(new ResourceLocation(new StringBuilder().insert(0, "textures/blocks/glass_").append(a5).append(".png").toString()))) {
                a2.add(a3 + a + "_glass_" + a5 + "/glass_" + a5 + ".properties");
                a2.add(a3 + a + "_glass_" + a5 + "/glass_pane_" + a5 + ".properties");
            }
            n = ++a;
        }
        ArrayList<String> arrayList = a2;
        String[] a22 = arrayList.toArray(new String[arrayList.size()]);
        return a22;
    }

    /*
     * WARNING - void declaration
     */
    public static void method2233(TextureMap a) {
        array4 = null;
        array2 = null;
        if (SystemInfo.method2573()) {
            int a2;
            IResourcePack[] a3 = SystemInfo.method2474();
            int n = a2 = a3.length - 1;
            while (n >= 0) {
                void a4;
                IResourcePack iResourcePack = a3[a2];
                Class635.method2215(a, (IResourcePack)a4);
                n = --a2;
            }
            TextureMap textureMap = a;
            Class635.method2215(textureMap, SystemInfo.method2595());
            ResourceLocation a22 = new ResourceLocation("mcpatcher/ctm/default/empty");
            textureAtlasSprite = textureMap.registerSprite(a22);
            array3 = new Map[textureMap.method1971() + 1];
        }
    }
}

