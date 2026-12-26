/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

import java.awt.image.BufferedImage;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Properties;
import java.util.Random;
import javax.imageio.ImageIO;
import net.minecraft.block.Block;
import net.minecraft.block.BlockRedstoneWire;
import net.minecraft.block.BlockStem;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.particle.EntityFX;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Vec3;
import net.minecraft.world.ColorizerFoliage;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.world.biome.BiomeGenBase;
import org.yaml.snakeyaml.Yaml$2;
import today.flux.misc.Class2573;
import today.flux.misc.Class655;
import today.flux.utility.SystemInfo;

public class Class122 {
    private static int[] array;
    private static float[][] array2;
    private static int[] array3;
    private static int[] array4;
    private static int[] array5;
    private static Vec3 vec3;
    private static int[] array6;
    private static final int intValue = 1;
    private static int intValue2;
    private static int intValue3;
    private static int[] array7;
    private static boolean flag;
    private static final int intValue4 = 0;
    private static int[][] array8;
    private static int[] array9;
    private static int[] array10;
    private static final int intValue5 = 2;
    private static int[] array11;
    private static Vec3 vec32;
    private static int[] array12;
    private static float[][] array13;
    private static float[][][] array14;
    private static int[] array15;
    private static Vec3 vec33;
    private static int[] array16;
    private static int intValue6;
    private static Random random;
    private static int[][] array17;
    private static int[] array18;
    private static int[] array19;

    public static int method67(int[] a, IBlockAccess a2, double a3, double a4, double a5, int a6, int a7) {
        int a8;
        int a9;
        int a10;
        if (a == null) {
            return -1;
        }
        int a11 = MathHelper.floor_double(a3);
        int a12 = MathHelper.floor_double(a4);
        int a13 = MathHelper.floor_double(a5);
        int a14 = a6 * a7 / 2;
        int a15 = 0;
        int a16 = 0;
        int a17 = 0;
        int a18 = 0;
        Class2573 a19 = new Class2573(0, 0, 0);
        int n = a10 = a11 - a14;
        while (n <= a11 + a14) {
            int n2 = a13 - a14;
            while (n2 <= a13 + a14) {
                a19.method2947(a10, a12, a9);
                a8 = Class122.method93(a, a2, a19);
                a15 += a8 >> 16 & 0xFF;
                a16 += a8 >> 8 & 0xFF;
                ++a18;
                a17 += a8 & 0xFF;
                n2 = a9 + a7;
            }
            n = a10 + a7;
        }
        a10 = a15 / a18;
        a9 = a16 / a18;
        a8 = a17 / a18;
        return a10 << 16 | a9 << 8 | a8;
    }

    /*
     * WARNING - void declaration
     */
    public static boolean method68(World a, float a2, int[] a3, boolean a4) {
        if (a == null) {
            return false;
        }
        if (array14 == null) {
            return false;
        }
        if (!SystemInfo.method2518()) {
            return false;
        }
        int a5 = a.provider.getAverageGroundLevel();
        if (a5 >= -1) {
            if (a5 <= 1) {
                int a6;
                float f;
                int a7 = a5 + 1;
                float[][] a8 = array14[a7];
                if (a8 == null) {
                    return false;
                }
                int a9 = array12[a7];
                if (a4) {
                    if (a9 < 64) {
                        return false;
                    }
                }
                int a10 = a8.length / a9;
                if (a10 < 16) {
                    SystemInfo.method2481(new StringBuilder().insert(0, "Invalid lightmap width: ").append(a10).append(" for: /environment/lightmap").append(a5).append(".png").toString());
                    Class122.array14[a7] = null;
                    return false;
                }
                int a11 = 0;
                if (a4) {
                    a11 = a10 * 16 * 2;
                }
                float a12 = 1.1666666f * (a.getRainStrength(1.0f) - 0.2f);
                if (a.getHeight() > 0) {
                    a12 = 1.0f;
                }
                a12 = SystemInfo.method2597(a12);
                float a13 = a12 * (float)(a10 - 1);
                float a14 = SystemInfo.method2597(a2 + 0.5f) * (float)(a10 - 1);
                float a15 = SystemInfo.method2597(SystemInfo.method2585().mouseSensitivity);
                boolean bl = f > 1.0E-4f;
                Class122.method91(a8, a13, a11, a10, array2);
                Class122.method91(a8, a14, a11 + 16 * a10, a10, array13);
                float[] a16 = new float[3];
                int n = a6 = 0;
                while (true) {
                    int a17;
                    if (n >= 16) break;
                    int n2 = a17 = 0;
                    while (true) {
                        int a18;
                        if (n2 >= 16) break;
                        int n3 = a18 = 0;
                        while (true) {
                            void a19;
                            if (n3 >= 3) break;
                            float a20 = SystemInfo.method2597(array2[a6][a18] + array13[a17][a18]);
                            if (a19 != false) {
                                float a21;
                                float f2 = a21 = 1.0f - a20;
                                a21 = 1.0f - f2 * f2 * a21 * a21;
                                a20 = a15 * a21 + (1.0f - a15) * a20;
                            }
                            a16[a18++] = a20;
                            n3 = a18;
                        }
                        a18 = (int)(a16[0] * 255.0f);
                        int a22 = (int)(a16[1] * 255.0f);
                        int a23 = (int)(a16[2] * 255.0f);
                        int n4 = a6 * 16 + a17;
                        a3[n4] = 0xFF000000 | a18 << 16 | a22 << 8 | a23;
                        n2 = ++a17;
                    }
                    n = ++a6;
                }
                return true;
            }
        }
        return false;
    }

    private static int method69(Properties a, String a2) {
        String a3 = a.getProperty(a2);
        if (a3 == null) {
            return -1;
        }
        try {
            int a4 = Integer.parseInt(a3, 16) & 0xFFFFFF;
            SystemInfo.method2536(new StringBuilder().insert(0, "Custom color: ").append(a2).append(" = ").append(a3).toString());
            return a4;
        }
        catch (NumberFormatException a5) {
            SystemInfo.method2536(new StringBuilder().insert(0, "Invalid custom color: ").append(a2).append(" = ").append(a3).toString());
            return -1;
        }
    }

    private static int method70(int a, int a2) {
        int a3 = a >> 16 & 0xFF;
        int a4 = a >> 8 & 0xFF;
        int a5 = a & 0xFF;
        int a6 = a2 >> 16 & 0xFF;
        int a7 = a2 >> 8 & 0xFF;
        int a8 = a2 & 0xFF;
        int a9 = (a3 + a6) / 2;
        int a10 = (a4 + a7) / 2;
        int a11 = (a5 + a8) / 2;
        return a9 << 16 | a10 << 8 | a11;
    }

    public static Vec3 method71(Vec3 a, WorldClient a2, Entity a3, float a4) {
        switch (a2.provider.getAverageGroundLevel()) {
            case 0: {
                Minecraft minecraft = Minecraft.getMinecraft();
                while (false) {
                }
                Minecraft a5 = minecraft;
                a = Class122.method78(a, a5.theWorld, a3.lastTickPosX, a3.motionY + 1.0, a3.posZ);
                return a;
            }
            case 1: {
                a = Class122.method87(a);
            }
        }
        return a;
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     */
    private static int method72(Block a, IBlockAccess a2, BlockPos a3, int[] a4, int[] a5, int a6, int a7, Yaml$2 a8) {
        int a9;
        int a10 = 0;
        int a11 = 0;
        boolean bl = false;
        BlockPos blockPos = a3;
        int a12 = blockPos.getY();
        int a13 = blockPos.getX();
        int a14 = blockPos.getZ();
        Class2573 a15 = a8.method1872();
        int n = a9 = a12 - 1;
        while (true) {
            int a16;
            if (n > a12 + 1) {
                void a17;
                a9 = a10 / 9;
                a16 = a11 / 9;
                void a18 = a17 / 9;
                return a9 << 16 | a16 << 8 | a18;
            }
            int n2 = a14 - 1;
            while (n2 <= a14 + 1) {
                int n3;
                a15.method2947(a9, a13, a16);
                int[] a19 = a4;
                if (a5 != a4 && a2.getBiomeGenForCoords(a15) == BiomeGenBase.ocean) {
                    a19 = a5;
                }
                int a20 = 0;
                if (a19 == null) {
                    switch (a6) {
                        case 1: {
                            a20 = a2.getBiomeGenForCoords(a15).getFoliageColorAtPos(a15);
                            n3 = a10;
                            break;
                        }
                        case 2: {
                            if ((a7 & 3) == 1) {
                                a20 = ColorizerFoliage.getFoliageColorBasic();
                                n3 = a10;
                                break;
                            }
                        }
                        if ((a7 & 3) == 2) {
                            a20 = ColorizerFoliage.getFoliageColorBirch();
                            n3 = a10;
                            break;
                        }
                        a20 = a2.getBiomeGenForCoords(a15).getGrassColorAtPos(a15);
                        n3 = a10;
                        break;
                        default: {
                            a20 = a.getMixedBrightnessForBlock(a2, a15);
                            n3 = a10;
                            break;
                        }
                    }
                } else {
                    a20 = Class122.method93(a19, a2, a15);
                    n3 = a10;
                }
                a10 = n3 + (a20 >> 16 & 0xFF);
                a11 += a20 >> 8 & 0xFF;
                a17 += a20 & 0xFF;
                n2 = ++a16;
            }
            n = ++a9;
        }
    }

    public static Vec3 method73(Vec3 a) {
        if (vec32 == null) {
            return a;
        }
        return vec32;
    }

    public static int method74(IBlockAccess a, BlockPos a2) {
        if (intValue2 < 0) {
            return Blocks.sapling.getMixedBrightnessForBlock(a, a2);
        }
        return intValue2;
    }

    public static Vec3 method75(Vec3 a) {
        if (vec33 == null) {
            return a;
        }
        return vec33;
    }

    public static int method76(Block a, IBlockAccess a2, BlockPos a3, Yaml$2 a4) {
        if (array9 == null) {
            return a.getMixedBrightnessForBlock(a2, a3);
        }
        int a5 = a4.method1878();
        if (a5 < 0) {
            a5 = 0;
        }
        if (a5 >= array9.length) {
            a5 = array9.length - 1;
        }
        return array9[a5];
    }

    public static void method77(EntityFX a, IBlockAccess a2, double a3, double a4, double a5) {
        if (array15 != null) {
            int a6 = Class122.method86(Blocks.lava, a2, new BlockPos(a3, a4, a5));
            int a7 = a6 >> 16 & 0xFF;
            int a8 = a6 >> 8 & 0xFF;
            int a9 = a6 & 0xFF;
            float a10 = (float)a7 / 255.0f;
            float a11 = (float)a8 / 255.0f;
            float a12 = (float)a9 / 255.0f;
            if (intValue3 >= 0) {
                int a13 = intValue3 >> 16 & 0xFF;
                int a14 = intValue3 >> 8 & 0xFF;
                int a15 = intValue3 & 0xFF;
                a10 *= (float)a13 / 255.0f;
                a11 *= (float)a14 / 255.0f;
                a12 *= (float)a15 / 255.0f;
            }
            a.setRBGColorF(a10, a11, a12);
        }
    }

    public static Vec3 method78(Vec3 a, IBlockAccess a2, double a3, double a4, double a5) {
        if (array5 == null) {
            return a;
        }
        int a6 = Class122.method67(array5, a2, a3, a4, a5, 7, 1);
        int a7 = a6 >> 16 & 0xFF;
        int a8 = a6 >> 8 & 0xFF;
        int a9 = a6 & 0xFF;
        float a10 = (float)a7 / 255.0f;
        float a11 = (float)a8 / 255.0f;
        float a12 = (float)a9 / 255.0f;
        Vec3 vec3 = a;
        float a13 = (float)vec3.zCoord / 0.5f;
        float a14 = (float)vec3.yCoord / 0.66275f;
        float a15 = (float)vec3.xCoord;
        return new Vec3(a10 *= a13, a11 *= a14, a12 *= a15);
    }

    private static void method79(String a) {
        InputStream a2;
        block4: {
            ResourceLocation a3 = new ResourceLocation(a);
            a2 = SystemInfo.method2550(a3);
            if (a2 != null) break block4;
            return;
        }
        try {
            Properties a4;
            SystemInfo.method2536(new StringBuilder().insert(0, "Loading ").append(a).toString());
            Properties properties = a4 = new Properties();
            a4.load(a2);
            intValue2 = Class122.method69(properties, "lilypad");
            String[] stringArray = new String[2];
            stringArray[0] = "particle.water";
            stringArray[1] = "drop.water";
            intValue3 = Class122.method101(properties, stringArray);
            Properties properties2 = a4;
            Properties properties3 = a4;
            intValue6 = Class122.method69(a4, "particle.portal");
            vec33 = Class122.method82(properties3, "fog.nether");
            vec32 = Class122.method82(properties3, "fog.end");
            vec3 = Class122.method82(properties2, "sky.end");
            Class122.method90(properties2, a);
            return;
        }
        catch (FileNotFoundException a5) {
            return;
        }
        catch (IOException a6) {
            a6.printStackTrace();
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    private static float[][] method80(int[] a) {
        int a2;
        float[][] a3 = new float[a.length][3];
        int n = a2 = 0;
        while (n < a.length) {
            void a4;
            int a5 = a[a2];
            float a6 = (float)(a5 >> 16 & 0xFF) / 255.0f;
            float a7 = (float)(a5 >> 8 & 0xFF) / 255.0f;
            float a8 = (float)(a5 & 0xFF) / 255.0f;
            float[] fArray = a3[a2];
            void v1 = a4;
            a4[0] = a6;
            v1[1] = a7;
            v1[2] = a8;
            n = ++a2;
        }
        return a3;
    }

    /*
     * WARNING - void declaration
     */
    public static void method81() {
        array10 = null;
        array15 = null;
        array16 = null;
        array4 = null;
        array18 = null;
        array7 = null;
        array3 = null;
        array5 = null;
        array19 = null;
        array11 = null;
        array6 = null;
        array9 = null;
        array = null;
        array14 = null;
        array12 = null;
        intValue2 = -1;
        intValue3 = -1;
        intValue6 = -1;
        vec33 = null;
        vec32 = null;
        vec3 = null;
        array17 = null;
        array8 = null;
        flag = true;
        String a = "mcpatcher/colormap/";
        array10 = Class122.method89("textures/colormap/grass.png", 65536);
        array16 = Class122.method89("textures/colormap/foliage.png", 65536);
        String[] stringArray = new String[2];
        stringArray[0] = "water.png";
        stringArray[1] = "watercolorX.png";
        String[] a2 = stringArray;
        array15 = Class122.method97(a, a2, 65536);
        if (SystemInfo.method2518()) {
            int a3;
            void a4;
            void a5;
            void a6;
            void a7;
            void a8;
            void a9;
            void a10;
            void a11;
            String[] stringArray2 = new String[2];
            stringArray2[0] = "pine.png";
            stringArray2[1] = "pinecolor.png";
            String[] a12 = stringArray2;
            array18 = Class122.method97(a, a12, 65536);
            String[] stringArray3 = new String[2];
            stringArray3[0] = "birch.png";
            stringArray3[1] = "birchcolor.png";
            String[] a13 = stringArray3;
            array4 = Class122.method97(a, a13, 65536);
            String[] stringArray4 = new String[2];
            stringArray4[0] = "swampgrass.png";
            stringArray4[1] = "swampgrasscolor.png";
            String[] stringArray5 = stringArray4;
            array7 = Class122.method97(a, (String[])a11, 65536);
            String[] stringArray6 = new String[2];
            stringArray6[0] = "swampfoliage.png";
            stringArray6[1] = "swampfoliagecolor.png";
            String[] stringArray7 = stringArray6;
            array3 = Class122.method97(a, (String[])a10, 65536);
            String[] stringArray8 = new String[2];
            stringArray8[0] = "sky0.png";
            stringArray8[1] = "skycolor0.png";
            String[] stringArray9 = stringArray8;
            array5 = Class122.method97(a, (String[])a9, 65536);
            String[] stringArray10 = new String[2];
            stringArray10[0] = "fog0.png";
            stringArray10[1] = "fogcolor0.png";
            String[] stringArray11 = stringArray10;
            array19 = Class122.method97(a, (String[])a8, 65536);
            String[] stringArray12 = new String[2];
            stringArray12[0] = "underwater.png";
            stringArray12[1] = "underwatercolor.png";
            String[] stringArray13 = stringArray12;
            array11 = Class122.method97(a, (String[])a7, 65536);
            String[] stringArray14 = new String[2];
            stringArray14[0] = "redstone.png";
            stringArray14[1] = "redstonecolor.png";
            String[] stringArray15 = stringArray14;
            array6 = Class122.method97(a, (String[])a6, 16);
            String[] stringArray16 = new String[2];
            stringArray16[0] = "stem.png";
            stringArray16[1] = "stemcolor.png";
            String[] stringArray17 = stringArray16;
            array9 = Class122.method97(a, (String[])a5, 8);
            String[] stringArray18 = new String[2];
            stringArray18[0] = "myceliumparticle.png";
            stringArray18[1] = "myceliumparticlecolor.png";
            String[] stringArray19 = stringArray18;
            array = Class122.method97(a, (String[])a4, -1);
            int[][] a14 = new int[3][];
            array14 = new float[3][][];
            array12 = new int[3];
            int n = a3 = 0;
            while (n < a14.length) {
                void a15;
                String string = new StringBuilder().insert(0, "mcpatcher/lightmap/world").append(a3 - 1).append(".png").toString();
                a14[a3] = Class122.method89((String)a15, -1);
                if (a14[a3] != null) {
                    int n2 = a3;
                    Class122.array14[n2] = Class122.method80(a14[n2]);
                }
                Class122.array12[a3++] = Class122.method100((String)a15, 32);
                n = a3;
            }
            Class122.method79("mcpatcher/color.properties");
            Class122.method95();
        }
    }

    private static Vec3 method82(Properties a, String a2) {
        int a3 = Class122.method69(a, a2);
        if (a3 < 0) {
            return null;
        }
        int a4 = a3 >> 16 & 0xFF;
        int a5 = a3 >> 8 & 0xFF;
        int a6 = a3 & 0xFF;
        float a7 = (float)a4 / 255.0f;
        float a8 = (float)a5 / 255.0f;
        float a9 = (float)a6 / 255.0f;
        return new Vec3(a7, a8, a9);
    }

    public static void method83(EntityFX a) {
        if (array != null) {
            int a2 = array[random.nextInt(array.length)];
            int a3 = a2 >> 16 & 0xFF;
            int a4 = a2 >> 8 & 0xFF;
            int a5 = a2 & 0xFF;
            float a6 = (float)a3 / 255.0f;
            float a7 = (float)a4 / 255.0f;
            float a8 = (float)a5 / 255.0f;
            a.setRBGColorF(a6, a7, a8);
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    public static Vec3 method84(Vec3 a, WorldClient a2, Entity a3, float a4) {
        switch (a2.provider.getAverageGroundLevel()) {
            case -1: {
                return Class122.method75(a);
            }
            case 0: {
                Minecraft a5 = Minecraft.getMinecraft();
                return Class122.method85(a, a5.theWorld, a3.lastTickPosX, a3.motionY + 1.0, a3.posZ);
            }
            case 1: {
                return Class122.method73(a);
            }
        }
        return a;
    }

    public static Vec3 method85(Vec3 a, IBlockAccess a2, double a3, double a4, double a5) {
        if (array19 == null) {
            return a;
        }
        int a6 = Class122.method67(array19, a2, a3, a4, a5, 7, 1);
        int a7 = a6 >> 16 & 0xFF;
        int a8 = a6 >> 8 & 0xFF;
        int a9 = a6 & 0xFF;
        float a10 = (float)a7 / 255.0f;
        float a11 = (float)a8 / 255.0f;
        float a12 = (float)a9 / 255.0f;
        Vec3 vec3 = a;
        float a13 = (float)vec3.zCoord / 0.753f;
        float a14 = (float)vec3.yCoord / 0.8471f;
        float a15 = (float)vec3.xCoord;
        return new Vec3(a10 *= a13, a11 *= a14, a12 *= a15);
    }

    public static int method86(Block a, IBlockAccess a2, BlockPos a3) {
        if (a.getMaterial() != Material.coral) {
            return a.getMixedBrightnessForBlock(a2, a3);
        }
        if (array15 != null) {
            if (SystemInfo.method2596()) {
                return Class122.method67(array15, a2, a3.getY(), a3.getX(), a3.getZ(), 3, 1);
            }
            return Class122.method93(array15, a2, a3);
        }
        if (!SystemInfo.method2482()) {
            return 0xFFFFFF;
        }
        return a.getMixedBrightnessForBlock(a2, a3);
    }

    public static Vec3 method87(Vec3 a) {
        if (vec3 == null) {
            return a;
        }
        return vec3;
    }

    public static Vec3 method88(IBlockAccess a, double a2, double a3, double a4) {
        if (array11 == null) {
            return null;
        }
        int a5 = Class122.method67(array11, a, a2, a3, a4, 7, 1);
        int a6 = a5 >> 16 & 0xFF;
        int a7 = a5 >> 8 & 0xFF;
        int a8 = a5 & 0xFF;
        float a9 = (float)a6 / 255.0f;
        float a10 = (float)a7 / 255.0f;
        float a11 = (float)a8 / 255.0f;
        return new Vec3(a9, a10, a11);
    }

    private static int[] method89(String a, int a2) {
        int[] a3;
        block7: {
            ResourceLocation a4;
            block6: {
                a4 = new ResourceLocation(a);
                if (SystemInfo.method2550(a4) != null) break block6;
                return null;
            }
            a3 = TextureUtil.readImageData(SystemInfo.method2533(), a4);
            if (a3 != null) break block7;
            return null;
        }
        try {
            if (a2 > 0 && a3.length != a2) {
                SystemInfo.method2536(new StringBuilder().insert(0, "Invalid custom colors length: ").append(a3.length).append(", path: ").append(a).toString());
                return null;
            }
            SystemInfo.method2536(new StringBuilder().insert(0, "Loading custom colors: ").append(a).toString());
            return a3;
        }
        catch (FileNotFoundException a5) {
            return null;
        }
        catch (IOException a6) {
            a6.printStackTrace();
            return null;
        }
    }

    /*
     * Unable to fully structure code
     */
    private static void method90(Properties a, String a) {
        Class122.array17 = new int[256][1];
        v0 = a = 0;
        while (true) {
            if (v0 >= 256) break;
            v1 = Class122.array17[a];
            v1[0] = -1;
            v0 = ++a;
        }
        a = "palette.block.";
        a = new HashMap<Object, String>();
        for (Object a : a.keySet()) {
            a = a.getProperty((String)a);
            if (!((String)a).startsWith(a)) continue;
            a.put(a, a);
        }
        a = a.keySet().toArray(new String[a.size()]);
        Class122.array8 = new int[a.length][];
        v2 = a = 0;
        while (v2 < a.length) {
            a = a[a];
            a = a.getProperty(a);
            SystemInfo.method2536(new StringBuilder().insert(0, "Block palette: ").append(a).append(" = ").append(a).toString());
            a = a.substring(a.length());
            a = Class655.method258(a);
            a = Class655.method267(a, a);
            a = Class122.method89(a, 65536);
            Class122.array8[a] = a;
            a = SystemInfo.method2589(a, " ,;");
            v3 = a = 0;
            while (v3 < a.length) {
                block12: {
                    block10: {
                        block11: {
                            a = a[a];
                            a = -1;
                            if (!a.contains(":")) break block10;
                            a = SystemInfo.method2589(a, ":");
                            a = a[0];
                            a = SystemInfo.method2578(a[1], -1);
                            if (a < 0) break block11;
                            if (a <= 15) break block10;
                        }
                        SystemInfo.method2536(new StringBuilder().insert(0, "Invalid block metadata: ").append(a).append(" in palette: ").append(a).toString());
                        break block12;
                    }
                    if ((a = SystemInfo.method2578(a, -1)) < 0) ** GOTO lbl-1000
                    if (a <= 255) {
                        if (a != Block.getIdFromBlock(Blocks.grass) && a != Block.getIdFromBlock(Blocks.tallgrass) && a != Block.getIdFromBlock(Blocks.leaves2) && a != Block.getIdFromBlock(Blocks.stone_button)) {
                            if (a == -1) {
                                Class122.array17[a][0] = a;
                            } else {
                                if (Class122.array17[a].length < 16) {
                                    Class122.array17[a] = new int[16];
                                    Arrays.fill(Class122.array17[a], -1);
                                }
                                Class122.array17[a][a] = a;
                            }
                        }
                    } else lbl-1000:
                    // 2 sources

                    {
                        SystemInfo.method2536(new StringBuilder().insert(0, "Invalid block index: ").append(a).append(" in palette: ").append(a).toString());
                    }
                }
                v3 = ++a;
            }
            v2 = ++a;
        }
    }

    private static void method91(float[][] a, float a2, int a3, int a4, float[][] a5) {
        int a6;
        int a7 = (int)Math.floor(a2);
        if (a7 == (a6 = (int)Math.ceil(a2))) {
            int a8;
            int n = a8 = 0;
            while (true) {
                if (n < 16) {
                    int a9;
                    float[] a10 = a[a3 + a8 * a4 + a7];
                    float[] a11 = a5[a8];
                    int n2 = a9 = 0;
                    while (true) {
                        if (n2 >= 3) break;
                        int n3 = a9++;
                        a11[n3] = a10[n3];
                        n2 = a9;
                    }
                    n = ++a8;
                    continue;
                }
                break;
            }
        } else {
            int a12;
            float a13 = 1.0f - (a2 - (float)a7);
            float a14 = 1.0f - ((float)a6 - a2);
            int n = a12 = 0;
            while (true) {
                int a15;
                if (n >= 16) break;
                float[] a16 = a[a3 + a12 * a4 + a7];
                float[] a17 = a[a3 + a12 * a4 + a6];
                float[] a18 = a5[a12];
                int n4 = a15 = 0;
                while (true) {
                    if (n4 >= 3) break;
                    int n5 = a15;
                    float f = a16[a15] * a13 + a17[n5] * a14;
                    a18[n5] = f;
                    n4 = ++a15;
                }
                n = ++a12;
            }
        }
    }

    /*
     * Unable to fully structure code
     */
    public static int method92(BakedQuad a, Block a, IBlockAccess a, BlockPos a, Yaml$2 a) {
        block27: {
            block25: {
                block26: {
                    if (Class122.flag) {
                        return -1;
                    }
                    a = null;
                    a = null;
                    if (Class122.array17 != null) {
                        a = a.method1867();
                        if (a >= 0) {
                            if (a < 256) {
                                a = Class122.array17[a];
                                a = -1;
                                if (a.length > 1) {
                                    a = a.method1878();
                                    v0 = a = a[a];
                                } else {
                                    v0 = a = a[0];
                                }
                                if (v0 >= 0) {
                                    a = Class122.array8[a];
                                }
                            }
                        }
                        if (a != null) {
                            if (SystemInfo.method2596()) {
                                return Class122.method72(a, a, a, a, a, 0, 0, a);
                            }
                            return Class122.method93(a, a, a);
                        }
                    }
                    if (!a.hasTintIndex()) {
                        return -1;
                    }
                    if (a == Blocks.sapling) {
                        return Class122.method74(a, a);
                    }
                    if (a instanceof BlockStem) {
                        return Class122.method76(a, a, a, a);
                    }
                    a = (int)SystemInfo.method2482();
                    a = false;
                    a = 0;
                    a = 0;
                    if (a == Blocks.grass || a == Blocks.tallgrass) break block25;
                    if (a != Blocks.leaves2) break block26;
                    a = 2;
                    a = SystemInfo.method2596();
                    a = a.method1878();
                    if ((a & 3) == 1) {
                        a = Class122.array18;
                        v1 = a;
                    } else if ((a & 3) == 2) {
                        a = Class122.array4;
                        v1 = a;
                    } else {
                        a = Class122.array16;
                        if (a != 0) {
                            a = Class122.array3;
                            v1 = a;
                        } else {
                            a = a;
                            v1 = a;
                        }
                    }
                    break block27;
                }
                if (a != Blocks.stone_button) ** GOTO lbl102
                a = 2;
                a = SystemInfo.method2596();
                a = Class122.array16;
                if (a != 0) {
                    a = Class122.array3;
                    v1 = a;
                } else {
                    a = a;
                    v1 = a;
                }
                break block27;
            }
            a = 1;
            a = SystemInfo.method2596();
            a = Class122.array10;
            if (a != 0) {
                a = Class122.array7;
                v1 = a;
            } else {
                a = a;
lbl102:
                // 2 sources

                v1 = a;
            }
        }
        if (v1) {
            return Class122.method72(a, a, a, a, a, a, a, a);
        }
        if (a != a && a.getBiomeGenForCoords(a) == BiomeGenBase.ocean) {
            a = a;
        }
        if (a != null) {
            return Class122.method93(a, a, a);
        }
        return -1;
    }

    static {
        array10 = null;
        array15 = null;
        array16 = null;
        array18 = null;
        array4 = null;
        array3 = null;
        array7 = null;
        array17 = null;
        array8 = null;
        array5 = null;
        array19 = null;
        array11 = null;
        array14 = null;
        array12 = null;
        array2 = new float[16][3];
        array13 = new float[16][3];
        array6 = null;
        array9 = null;
        array = null;
        flag = true;
        intValue3 = -1;
        intValue6 = -1;
        intValue2 = -1;
        vec33 = null;
        vec32 = null;
        vec3 = null;
        random = new Random();
    }

    private static int method93(int[] a, IBlockAccess a2, BlockPos a3) {
        BiomeGenBase a4;
        BiomeGenBase biomeGenBase = a4 = a2.getBiomeGenForCoords(a3);
        double a5 = MathHelper.clamp_float(biomeGenBase.getFloatTemperature(a3), 0.0f, 1.0f);
        double a6 = MathHelper.clamp_float(biomeGenBase.getSpawningChance(), 0.0f, 1.0f);
        int a7 = (int)((1.0 - a5) * 255.0);
        return a[(int)((1.0 - (a6 *= a5)) * 255.0) << 8 | a7] & 0xFFFFFF;
    }

    public static void method94(EntityFX a, IBlockAccess a2, double a3, double a4, double a5) {
        if (array6 != null) {
            int a6 = Class122.method102(Class122.method96(a2.getBlockState(new BlockPos(a3, a4, a5)), 15));
            if (a6 != -1) {
                int a7 = a6 >> 16 & 0xFF;
                int a8 = a6 >> 8 & 0xFF;
                int a9 = a6 & 0xFF;
                float a10 = (float)a7 / 255.0f;
                float a11 = (float)a8 / 255.0f;
                float a12 = (float)a9 / 255.0f;
                a.setRBGColorF(a10, a11, a12);
            }
        }
    }

    public static void method95() {
        flag = array4 == null && array18 == null && array7 == null && array3 == null && array17 == null && SystemInfo.method2482() && SystemInfo.method2596();
    }

    private static int method96(IBlockState a, int a2) {
        if (!(a.getBlock() instanceof BlockRedstoneWire)) {
            return a2;
        }
        Comparable a3 = a.getValue(BlockRedstoneWire.POWER);
        if (!(a3 instanceof Integer)) {
            return a2;
        }
        return (Integer)a3;
    }

    private static int[] method97(String a, String[] a2, int a3) {
        int a4;
        int n = a4 = 0;
        while (n < a2.length) {
            String a5 = a2[a4];
            a5 = new StringBuilder().insert(0, a).append(a5).toString();
            int[] a6 = Class122.method89(a5, a3);
            if (a6 != null) {
                return a6;
            }
            n = ++a4;
        }
        return null;
    }

    public static int method98(int a, int a2, float a3) {
        if (a3 <= 0.0f) {
            return a2;
        }
        if (a3 >= 1.0f) {
            return a;
        }
        float a4 = 1.0f - a3;
        int a5 = a >> 16 & 0xFF;
        int a6 = a >> 8 & 0xFF;
        int a7 = a & 0xFF;
        int a8 = a2 >> 16 & 0xFF;
        int a9 = a2 >> 8 & 0xFF;
        int a10 = a2 & 0xFF;
        int a11 = (int)((float)a5 * a3 + (float)a8 * a4);
        int a12 = (int)((float)a6 * a3 + (float)a9 * a4);
        int a13 = (int)((float)a7 * a3 + (float)a10 * a4);
        return a11 << 16 | a12 << 8 | a13;
    }

    public static void method99(EntityFX a) {
        if (intValue6 >= 0) {
            int a2 = intValue6;
            int a3 = a2 >> 16 & 0xFF;
            int a4 = a2 >> 8 & 0xFF;
            int a5 = a2 & 0xFF;
            float a6 = (float)a3 / 255.0f;
            float a7 = (float)a4 / 255.0f;
            float a8 = (float)a5 / 255.0f;
            a.setRBGColorF(a6, a7, a8);
        }
    }

    private static int method100(String a, int a2) {
        BufferedImage a3;
        block5: {
            InputStream a4;
            block4: {
                try {
                    a4 = SystemInfo.method2550(new ResourceLocation(a));
                    if (a4 != null) break block4;
                    return a2;
                }
                catch (IOException a5) {
                    return a2;
                }
            }
            a3 = ImageIO.read(a4);
            if (a3 != null) break block5;
            return a2;
        }
        return a3.getHeight();
    }

    private static int method101(Properties a, String[] a2) {
        int a3;
        int n = a3 = 0;
        while (n < a2.length) {
            String a4 = a2[a3];
            int a5 = Class122.method69(a, a4);
            if (a5 >= 0) {
                return a5;
            }
            n = ++a3;
        }
        return -1;
    }

    public static int method102(int a) {
        if (array6 == null) {
            return -1;
        }
        if (a >= 0) {
            if (a <= 15) {
                return array6[a] & 0xFFFFFF;
            }
        }
        return -1;
    }

    public Class122() {
        Class122 a;
    }
}

