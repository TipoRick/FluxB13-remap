/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Properties;
import net.minecraft.block.Block;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.biome.BiomeGenBase;
import today.flux.misc.Class2710;
import today.flux.misc.Class387;
import today.flux.misc.Class655;
import today.flux.utility.SystemInfo;

public class Class2784 {
    public static final int intValue = 128;
    public static final int intValue2 = 6;
    public String text;
    public int intValue3;
    public static final int intValue4 = 63;
    public static final int intValue5 = 6;
    public static final int intValue6 = 2;
    public int intValue7;
    public TextureAtlasSprite[] array;
    public TextureAtlasSprite[] array2;
    public static final int intValue8 = 8;
    public int intValue9;
    public String[] array3;
    public static final int intValue10 = 3;
    public int[] array4;
    public static final int intValue11 = 9;
    public BiomeGenBase[] array5;
    public static final int intValue12 = 128;
    public static final int intValue13 = 60;
    public static final int intValue14 = 16;
    public static final int intValue15 = 32;
    public int intValue16;
    public static final int intValue17 = 1;
    public static final int intValue18 = 2;
    public static final int intValue19 = 2;
    public int intValue20;
    public static final int intValue21 = 5;
    public int[] array6;
    public static final int intValue22 = 1;
    public static final int intValue23 = 4;
    public int[] array7;
    public static final int intValue24 = 4;
    public int[] array8;
    public static final int intValue25 = 7;
    public boolean flag;
    public int intValue26;
    public String[] array9;
    public int intValue27;
    public static final int intValue28 = 0;
    public static final int intValue29 = 0;
    public int intValue30;
    public String text2;
    public static final int intValue31 = 1;
    public int intValue32;
    public static final int intValue33 = 8;
    public static final int intValue34 = 2;
    public static final int intValue35 = 1;
    public static final int intValue36 = 3;
    public static final int intValue37 = 128;
    public int intValue38;

    private boolean method3132(String a) {
        Class2784 a2;
        if (a2.array3 == null) {
            a2.array3 = a2.method3140("66");
        }
        if (a2.array3.length != 1) {
            SystemInfo.method2481(new StringBuilder().insert(0, "Invalid tiles, must be exactly 1: ").append(a).toString());
            return false;
        }
        return true;
    }

    private static int method3133(String a) {
        int a2;
        if (a == null) {
            return 63;
        }
        String[] a3 = SystemInfo.method2589(a, " ,");
        int a4 = 0;
        int n = a2 = 0;
        while (n < a3.length) {
            int a5 = Class2784.method3167(a3[a2]);
            a4 |= a5;
            n = ++a2;
        }
        return a4;
    }

    public boolean method3134(TextureAtlasSprite a) {
        Class2784 a2;
        if (a2.array2 != null && a2.array2.length > 0) {
            int a3;
            int n = a3 = 0;
            while (n < a2.array2.length) {
                if (a2.array2[a3] == a) {
                    return true;
                }
                n = ++a3;
            }
            return false;
        }
        return true;
    }

    private static String method3135(String a) {
        int a2 = a.lastIndexOf(47);
        if (a2 < 0) {
            return "";
        }
        return a.substring(0, a2);
    }

    private boolean method3136(String a) {
        Class2784 a2;
        if (a2.array3 == null) {
            SystemInfo.method2481(new StringBuilder().insert(0, "Tiles not defined: ").append(a).toString());
            return false;
        }
        if (a2.intValue16 > 0) {
            if (a2.intValue16 <= 16) {
                if (a2.intValue9 > 0) {
                    if (a2.intValue9 <= 16) {
                        Class2784 class2784 = a2;
                        if (a2.array3.length != class2784.intValue16 * class2784.intValue9) {
                            SystemInfo.method2481(new StringBuilder().insert(0, "Number of tiles does not equal width x height: ").append(a).toString());
                            return false;
                        }
                        return true;
                    }
                }
                SystemInfo.method2481(new StringBuilder().insert(0, "Invalid height: ").append(a).toString());
                return false;
            }
        }
        SystemInfo.method2481(new StringBuilder().insert(0, "Invalid width: ").append(a).toString());
        return false;
    }

    public String method3137() {
        Class2784 a;
        return new StringBuilder().insert(0, "CTM name: ").append(a.text2).append(", basePath: ").append(a.text).append(", matchBlocks: ").append(SystemInfo.method2479(a.array6)).append(", matchTiles: ").append(SystemInfo.method2546(a.array9)).toString();
    }

    private static BiomeGenBase[] method3138(String a) {
        int a2;
        if (a == null) {
            return null;
        }
        String[] a3 = SystemInfo.method2589(a, " ");
        ArrayList<BiomeGenBase> a4 = new ArrayList<BiomeGenBase>();
        int n = a2 = 0;
        while (n < a3.length) {
            String a5 = a3[a2];
            BiomeGenBase a6 = Class2784.method3157(a5);
            if (a6 == null) {
                SystemInfo.method2481(new StringBuilder().insert(0, "Biome not found: ").append(a5).toString());
            } else {
                a4.add(a6);
            }
            n = ++a2;
        }
        ArrayList<BiomeGenBase> arrayList = a4;
        BiomeGenBase[] a22 = arrayList.toArray(new BiomeGenBase[arrayList.size()]);
        return a22;
    }

    private boolean method3139(String a) {
        Class2784 a2;
        if (a2.array3 != null && a2.array3.length > 0) {
            if (a2.array4 != null) {
                int a3;
                int[] a4;
                if (a2.array4.length > a2.array3.length) {
                    SystemInfo.method2481(new StringBuilder().insert(0, "More weights defined than tiles, trimming weights: ").append(a).toString());
                    a4 = new int[a2.array3.length];
                    System.arraycopy(a2.array4, 0, a4, 0, a4.length);
                    a2.array4 = a4;
                }
                if (a2.array4.length < a2.array3.length) {
                    int a5;
                    SystemInfo.method2481(new StringBuilder().insert(0, "Less weights defined than tiles, expanding weights: ").append(a).toString());
                    a4 = new int[a2.array3.length];
                    System.arraycopy(a2.array4, 0, a4, 0, a2.array4.length);
                    Class2784 class2784 = a2;
                    a3 = Class387.method211(class2784.array4);
                    int n = a5 = class2784.array4.length;
                    while (n < a4.length) {
                        a4[a5++] = a3;
                        n = a5;
                    }
                    a2.array4 = a4;
                }
                a2.array8 = new int[a2.array4.length];
                int a6 = 0;
                int n = a3 = 0;
                while (n < a2.array4.length) {
                    a2.array8[a3++] = a6 += a2.array4[a3];
                    n = a3;
                }
                a2.intValue26 = a6;
                if (a2.intValue26 <= 0) {
                    SystemInfo.method2481(new StringBuilder().insert(0, "Invalid sum of all weights: ").append(a6).toString());
                    a2.intValue26 = 1;
                }
            }
            return true;
        }
        SystemInfo.method2481(new StringBuilder().insert(0, "Tiles not defined: ").append(a).toString());
        return false;
    }

    /*
     * Enabled aggressive block sorting
     */
    private String[] method3140(String a) {
        int a2;
        if (a == null) {
            return null;
        }
        ArrayList<String> a3 = new ArrayList<String>();
        String[] a4 = SystemInfo.method2589(a, " ,");
        int n = a2 = 0;
        while (true) {
            block12: {
                int n2;
                int a5;
                block13: {
                    int a6;
                    Object a7;
                    block9: {
                        String a8;
                        block10: {
                            int a9;
                            block11: {
                                if (n >= a4.length) break block9;
                                a8 = a4[a2];
                                if (!a8.contains("-")) break block10;
                                a7 = SystemInfo.method2589(a8, "-");
                                if (((String[])a7).length != 2) break block10;
                                a9 = SystemInfo.method2578(a7[0], -1);
                                a5 = SystemInfo.method2578(a7[1], -1);
                                if (a9 < 0 || a5 < 0) break block10;
                                if (a9 <= a5) break block11;
                                SystemInfo.method2481(new StringBuilder().insert(0, "Invalid interval: ").append(a8).append(", when parsing: ").append(a).toString());
                                break block12;
                            }
                            n2 = a9;
                            break block13;
                        }
                        a3.add(a8);
                        break block12;
                    }
                    ArrayList<String> arrayList = a3;
                    String[] a10 = arrayList.toArray(new String[arrayList.size()]);
                    int n3 = a6 = 0;
                    while (true) {
                        String a11;
                        Class2784 a12;
                        if (n3 >= a10.length) {
                            return a10;
                        }
                        a7 = a10[a6];
                        if (!(((String)(a7 = Class655.method267((String)a7, a12.text))).startsWith(a12.text) || ((String)a7).startsWith("textures/") || ((String)a7).startsWith("mcpatcher/"))) {
                            a7 = new StringBuilder().insert(0, a12.text).append("/").append((String)a7).toString();
                        }
                        if (((String)a7).endsWith(".png")) {
                            Object object = a7;
                            a7 = ((String)object).substring(0, ((String)object).length() - 4);
                        }
                        if (((String)a7).startsWith(a11 = "textures/blocks/")) {
                            a7 = ((String)a7).substring(a11.length());
                        }
                        if (((String)a7).startsWith("/")) {
                            a7 = ((String)a7).substring(1);
                        }
                        a10[a6++] = a7;
                        n3 = a6;
                    }
                }
                while (n2 <= a5) {
                    int a13;
                    a3.add(String.valueOf(a13++));
                    n2 = a13;
                }
            }
            n = ++a2;
        }
    }

    private boolean method3141(String a) {
        Class2784 a2;
        if (a2.array3 == null) {
            SystemInfo.method2481(new StringBuilder().insert(0, "No tiles defined for horizontal+vertical: ").append(a).toString());
            return false;
        }
        if (a2.array3.length != 7) {
            SystemInfo.method2481(new StringBuilder().insert(0, "Invalid tiles, must be exactly 7: ").append(a).toString());
            return false;
        }
        return true;
    }

    private static int method3142(String a, int a2) {
        if (a == null) {
            return a2;
        }
        int a3 = SystemInfo.method2578(a, -1);
        if (a3 < 0) {
            SystemInfo.method2481(new StringBuilder().insert(0, "Invalid number: ").append(a).toString());
            return a2;
        }
        return a3;
    }

    private boolean method3143(String a) {
        Class2784 a2;
        if (a2.array3 == null) {
            a2.array3 = a2.method3140("12-15");
        }
        if (a2.array3.length != 4) {
            SystemInfo.method2481(new StringBuilder().insert(0, "Invalid tiles, must be exactly 4: ").append(a).toString());
            return false;
        }
        return true;
    }

    private static int[] method3144(String a) {
        int a2;
        int a3;
        if (a == null) {
            return null;
        }
        ArrayList<Integer> a4 = new ArrayList<Integer>();
        String[] a5 = SystemInfo.method2589(a, " ,");
        int n = a3 = 0;
        while (n < a5.length) {
            String a6 = a5[a3];
            if (a6.contains("-")) {
                String[] a7 = SystemInfo.method2589(a6, "-");
                if (a7.length != 2) {
                    SystemInfo.method2481(new StringBuilder().insert(0, "Invalid interval: ").append(a6).append(", when parsing: ").append(a).toString());
                } else {
                    int a8 = Class2784.method3147(a7[0]);
                    int a9 = Class2784.method3147(a7[1]);
                    if (a8 >= 0 && a9 >= 0 && a8 <= a9) {
                        int n2 = a8;
                        while (n2 <= a9) {
                            int a10;
                            a4.add(a10++);
                            n2 = a10;
                        }
                    } else {
                        SystemInfo.method2481(new StringBuilder().insert(0, "Invalid interval: ").append(a6).append(", when parsing: ").append(a).toString());
                    }
                }
            } else {
                int a11 = Class2784.method3147(a6);
                if (a11 < 0) {
                    SystemInfo.method2481(new StringBuilder().insert(0, "Invalid block ID: ").append(a6).append(", when parsing: ").append(a).toString());
                } else {
                    a4.add(a11);
                }
            }
            n = ++a3;
        }
        int[] a22 = new int[a4.size()];
        int n3 = a2 = 0;
        while (n3 < a22.length) {
            int n4 = a2++;
            a22[n4] = (Integer)a4.get(n4);
            n3 = a2;
        }
        return a22;
    }

    private static int method3145(String a) {
        if (a == null) {
            return 1;
        }
        if (a.equals("opposite")) {
            return 2;
        }
        if (a.equals("all")) {
            return 6;
        }
        SystemInfo.method2481(new StringBuilder().insert(0, "Unknown symmetry: ").append(a).toString());
        return 1;
    }

    private static int[] method3146(String a) {
        int a2;
        int a3;
        if (a == null) {
            return null;
        }
        ArrayList<Integer> a4 = new ArrayList<Integer>();
        String[] a5 = SystemInfo.method2589(a, " ,");
        int n = a3 = 0;
        while (n < a5.length) {
            String a6 = a5[a3];
            if (a6.contains("-")) {
                String[] a7 = SystemInfo.method2589(a6, "-");
                if (a7.length != 2) {
                    SystemInfo.method2481(new StringBuilder().insert(0, "Invalid interval: ").append(a6).append(", when parsing: ").append(a).toString());
                } else {
                    int a8 = SystemInfo.method2578(a7[0], -1);
                    int a9 = SystemInfo.method2578(a7[1], -1);
                    if (a8 >= 0 && a9 >= 0 && a8 <= a9) {
                        int n2 = a8;
                        while (n2 <= a9) {
                            int a10;
                            a4.add(a10++);
                            n2 = a10;
                        }
                    } else {
                        SystemInfo.method2481(new StringBuilder().insert(0, "Invalid interval: ").append(a6).append(", when parsing: ").append(a).toString());
                    }
                }
            } else {
                int a11 = SystemInfo.method2578(a6, -1);
                if (a11 < 0) {
                    SystemInfo.method2481(new StringBuilder().insert(0, "Invalid number: ").append(a6).append(", when parsing: ").append(a).toString());
                } else {
                    a4.add(a11);
                }
            }
            n = ++a3;
        }
        int[] a22 = new int[a4.size()];
        int n3 = a2 = 0;
        while (n3 < a22.length) {
            int n4 = a2++;
            a22[n4] = (Integer)a4.get(n4);
            n3 = a2;
        }
        return a22;
    }

    private static int method3147(String a) {
        int a2 = SystemInfo.method2578(a, -1);
        if (a2 >= 0) {
            return a2;
        }
        Block a3 = Block.getBlockFromName(a);
        if (a3 != null) {
            return Block.getIdFromBlock(a3);
        }
        return -1;
    }

    private int method3148() {
        Class2784 a;
        if (a.array6 != null) {
            return 1;
        }
        if (a.array9 != null) {
            return 2;
        }
        return 128;
    }

    public void method3149(TextureMap a) {
        Class2784 a2;
        if (a2.array9 != null) {
            a2.array2 = Class2784.method3159(a2.array9, a);
        }
        if (a2.array3 != null) {
            a2.array = Class2784.method3159(a2.array3, a);
        }
    }

    private boolean method3150(String a) {
        Class2784 a2;
        if (a2.array3 == null) {
            SystemInfo.method2481(new StringBuilder().insert(0, "No tiles defined for vertical+horizontal: ").append(a).toString());
            return false;
        }
        if (a2.array3.length != 7) {
            SystemInfo.method2481(new StringBuilder().insert(0, "Invalid tiles, must be exactly 7: ").append(a).toString());
            return false;
        }
        return true;
    }

    private IBlockState method3151(String a) {
        int a2;
        if (a == null) {
            return null;
        }
        String[] a3 = SystemInfo.method2589(a, ":");
        if (a3.length < 2) {
            return null;
        }
        String a4 = a3[0];
        String a5 = a3[1];
        String a6 = new StringBuilder().insert(0, a4).append(":").append(a5).toString();
        Block a7 = Block.getBlockFromName(a6);
        if (a7 == null) {
            return null;
        }
        int a8 = -1;
        IBlockState a9 = null;
        int n = a2 = 2;
        while (n < a3.length) {
            String a10 = a3[a2];
            if (a10.length() >= 1) {
                if (Character.isDigit(a10.charAt(0))) {
                    if (a10.indexOf(45) < 0) {
                        if (a10.indexOf(44) < 0) {
                            int a11 = SystemInfo.method2578(a10, -1);
                            if (a11 >= 0) {
                                a8 = a11;
                            }
                        }
                    }
                } else {
                    String[] a12 = SystemInfo.method2589(a10, "=");
                    if (a12.length >= 2) {
                        String a13 = a12[0];
                        String a14 = a12[1];
                        if (a14.indexOf(44) < 0) {
                            Object a15;
                            Collection a16;
                            IProperty a17;
                            if (a9 == null) {
                                a9 = a7.getDefaultState();
                            }
                            if ((a17 = Class2784.method3168(a13, a16 = a9.getPropertyNames())) == null) {
                                a15 = "\"";
                                SystemInfo.method2481(new StringBuilder().insert(0, "Block ").append((String)a15).append(a6).append((String)a15).append(" has no property ").append((String)a15).append(a13).append((String)a15).toString());
                            } else {
                                Object a18;
                                a15 = a17.getValueClass();
                                Comparable a19 = Class2710.method3044(a14, (Class)a15);
                                if (a19 == null) {
                                    a18 = a17.getAllowedValues();
                                    a19 = Class2710.method3049(a14, (Collection)a18);
                                }
                                if (a19 == null) {
                                    SystemInfo.method2481(new StringBuilder().insert(0, "Invalid value: ").append(a14).append(", for property: ").append(a17).toString());
                                } else if (!(a19 instanceof Comparable)) {
                                    SystemInfo.method2481(new StringBuilder().insert(0, "Value is not Comparable: ").append(a14).append(", for property: ").append(a17).toString());
                                } else {
                                    a18 = a19;
                                    a9 = a9.withProperty(a17, (Comparable)a18);
                                }
                            }
                        }
                    }
                }
            }
            n = ++a2;
        }
        if (a9 == null) {
            if (a8 < 0) {
                return null;
            }
            return a7.getStateById(a8);
        }
        return a9;
    }

    private String[] method3152() {
        Class2784 a;
        if (Class2784.method3164(a.text2) == null) {
            return null;
        }
        String[] stringArray = new String[1];
        stringArray[0] = a.text2;
        return stringArray;
    }

    /*
     * Enabled aggressive block sorting
     */
    public boolean method3153(String a) {
        Class2784 a2;
        if (a2.text2 != null && a2.text2.length() > 0) {
            if (a2.text == null) {
                SystemInfo.method2481(new StringBuilder().insert(0, "No base path found: ").append(a).toString());
                return false;
            }
            if (a2.array6 == null) {
                a2.array6 = a2.method3161();
            }
            if (a2.array9 == null && a2.array6 == null) {
                a2.array9 = a2.method3152();
            }
            if (a2.array6 == null && a2.array9 == null) {
                SystemInfo.method2481(new StringBuilder().insert(0, "No matchBlocks or matchTiles specified: ").append(a).toString());
                return false;
            }
            if (a2.intValue3 == 0) {
                SystemInfo.method2481(new StringBuilder().insert(0, "No method: ").append(a).toString());
                return false;
            }
            if (a2.array3 != null && a2.array3.length > 0) {
                if (a2.intValue27 == 0) {
                    a2.intValue27 = a2.method3148();
                }
                if (a2.intValue27 == 128) {
                    SystemInfo.method2481(new StringBuilder().insert(0, "Invalid connect in: ").append(a).toString());
                    return false;
                }
                if (a2.intValue7 > 0) {
                    SystemInfo.method2481(new StringBuilder().insert(0, "Render pass not supported: ").append(a2.intValue7).toString());
                    return false;
                }
                if ((a2.intValue30 & 0x80) != 0) {
                    SystemInfo.method2481(new StringBuilder().insert(0, "Invalid faces in: ").append(a).toString());
                    return false;
                }
                if ((a2.intValue20 & 0x80) != 0) {
                    SystemInfo.method2481(new StringBuilder().insert(0, "Invalid symmetry in: ").append(a).toString());
                    return false;
                }
                switch (a2.intValue3) {
                    case 1: {
                        return a2.method3169(a);
                    }
                    case 2: {
                        return a2.method3143(a);
                    }
                    case 3: {
                        return a2.method3132(a);
                    }
                    case 4: {
                        return a2.method3139(a);
                    }
                    case 5: {
                        return a2.method3136(a);
                    }
                    case 6: {
                        return a2.method3160(a);
                    }
                    case 7: {
                        return a2.method3166(a);
                    }
                    case 8: {
                        return a2.method3141(a);
                    }
                    case 9: {
                        return a2.method3150(a);
                    }
                }
                SystemInfo.method2481(new StringBuilder().insert(0, "Unknown method: ").append(a).toString());
                return false;
            }
            SystemInfo.method2481(new StringBuilder().insert(0, "No tiles specified: ").append(a).toString());
            return false;
        }
        SystemInfo.method2481(new StringBuilder().insert(0, "No name found: ").append(a).toString());
        return false;
    }

    private static int method3154(String a) {
        if (a == null) {
            return 0;
        }
        if (a.equals("block")) {
            return 1;
        }
        if (a.equals("tile")) {
            return 2;
        }
        if (a.equals("material")) {
            return 3;
        }
        SystemInfo.method2481(new StringBuilder().insert(0, "Unknown connect: ").append(a).toString());
        return 128;
    }

    public static String method3155(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getMethodName()).insert(0, stackTraceElement.getClassName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = (2 ^ 5) << 3 ^ 5;
        int cfr_ignored_0 = 4 << 4 ^ 3 << 1;
        int n5 = (2 ^ 5) << 3 ^ (3 ^ 5);
        int n6 = n = string.length() - 1;
        int n7 = n3;
        String string2 = string;
        while (n7 >= 0) {
            int n8 = n3--;
            cArray[n8] = (char)(n5 ^ (a.charAt(n8) ^ string2.charAt(n)));
            if (n3 < 0) break;
            int n9 = n3--;
            char c = cArray[n9] = (char)(n4 ^ (a.charAt(n9) ^ string2.charAt(n)));
            if (--n < 0) {
                n = n6;
            }
            n7 = n3;
        }
        return new String(cArray);
    }

    private static int method3156(String a) {
        if (a == null) {
            return 1;
        }
        if (!a.equals("ctm") && !a.equals("glass")) {
            if (!a.equals("horizontal") && !a.equals("bookshelf")) {
                if (a.equals("vertical")) {
                    return 6;
                }
                if (a.equals("top")) {
                    return 3;
                }
                if (a.equals("random")) {
                    return 4;
                }
                if (a.equals("repeat")) {
                    return 5;
                }
                if (a.equals("fixed")) {
                    return 7;
                }
                if (!a.equals("horizontal+vertical") && !a.equals("h+v")) {
                    if (!a.equals("vertical+horizontal") && !a.equals("v+h")) {
                        SystemInfo.method2481(new StringBuilder().insert(0, "Unknown method: ").append(a).toString());
                        return 0;
                    }
                    return 9;
                }
                return 8;
            }
            return 2;
        }
        return 1;
    }

    private static BiomeGenBase method3157(String a) {
        int a2;
        a = a.toLowerCase();
        BiomeGenBase[] a3 = BiomeGenBase.getBiomeGenArray();
        int n = a2 = 0;
        while (n < a3.length) {
            BiomeGenBase a4 = a3[a2];
            if (a4 != null && a4.biomeName.replace(" ", "").toLowerCase().equals(a)) {
                return a4;
            }
            n = ++a2;
        }
        return null;
    }

    private String[] method3158(String a) {
        int a2;
        if (a == null) {
            return null;
        }
        String[] a3 = SystemInfo.method2589(a, " ");
        int n = a2 = 0;
        while (n < a3.length) {
            Class2784 a4;
            String a5 = a3[a2];
            if (a5.endsWith(".png")) {
                String string = a5;
                a5 = string.substring(0, string.length() - 4);
            }
            a5 = Class655.method267(a5, a4.text);
            a3[a2++] = a5;
            n = a2;
        }
        return a3;
    }

    /*
     * WARNING - void declaration
     */
    private static TextureAtlasSprite[] method3159(String[] a, TextureMap a2) {
        int a3;
        if (a == null) {
            return null;
        }
        ArrayList<void> a4 = new ArrayList<void>();
        int n = a3 = 0;
        while (n < a.length) {
            void a5;
            String a6;
            String a7;
            String a8;
            String a9 = a[a3];
            ResourceLocation resourceLocation = new ResourceLocation(a9);
            String a10 = resourceLocation.toString();
            String a11 = resourceLocation.getResourceDomain();
            if (!a11.contains("/")) {
                a11 = new StringBuilder().insert(0, "textures/blocks/").append(a11).toString();
            }
            if (!SystemInfo.method2521(new ResourceLocation(a10, a8 = new StringBuilder().insert(0, a11).append(".png").toString()))) {
                SystemInfo.method2481(new StringBuilder().insert(0, "File not found: ").append(a8).toString());
            }
            if ((a7 = a11).startsWith(a6 = "textures/")) {
                a7 = a11.substring(a6.length());
            }
            ResourceLocation a12 = new ResourceLocation(a10, a7);
            TextureAtlasSprite textureAtlasSprite = a2.registerSprite(a12);
            a4.add(a5);
            n = ++a3;
        }
        ArrayList<void> arrayList = a4;
        TextureAtlasSprite[] a22 = arrayList.toArray(new TextureAtlasSprite[arrayList.size()]);
        return a22;
    }

    private boolean method3160(String a) {
        Class2784 a2;
        if (a2.array3 == null) {
            SystemInfo.method2481(new StringBuilder().insert(0, "No tiles defined for vertical: ").append(a).toString());
            return false;
        }
        if (a2.array3.length != 4) {
            SystemInfo.method2481(new StringBuilder().insert(0, "Invalid tiles, must be exactly 4: ").append(a).toString());
            return false;
        }
        return true;
    }

    private int[] method3161() {
        int n;
        int a;
        int a2;
        Class2784 a3;
        block5: {
            if (!a3.text2.startsWith("block")) {
                return null;
            }
            int n2 = a2 = (a = "block".length());
            while (n2 < a3.text2.length()) {
                char a4 = a3.text2.charAt(a2);
                if (a4 < '0') break;
                if (a4 > '9') {
                    n = a2;
                    break block5;
                }
                n2 = ++a2;
            }
            n = a2;
        }
        if (n == a) {
            return null;
        }
        String a5 = a3.text2.substring(a, a2);
        int a6 = SystemInfo.method2578(a5, -1);
        if (a6 < 0) {
            return null;
        }
        int[] nArray = new int[1];
        nArray[0] = a6;
        return nArray;
    }

    private static String method3162(String a) {
        int a2;
        String a3 = a;
        int a4 = a3.lastIndexOf(47);
        if (a4 >= 0) {
            a3 = a.substring(a4 + 1);
        }
        if ((a2 = a3.lastIndexOf(46)) >= 0) {
            a3 = a3.substring(0, a2);
        }
        return a3;
    }

    public boolean method3163(int a) {
        Class2784 a2;
        if (a2.array6 != null && a2.array6.length > 0) {
            int a3;
            int n = a3 = 0;
            while (n < a2.array6.length) {
                if (a2.array6[a3] == a) {
                    return true;
                }
                n = ++a3;
            }
            return false;
        }
        return true;
    }

    private static TextureAtlasSprite method3164(String a) {
        TextureMap a2 = Minecraft.getMinecraft().getTextureMapBlocks();
        TextureAtlasSprite a3 = a2.method1979(a);
        if (a3 != null) {
            return a3;
        }
        a3 = a2.method1979(new StringBuilder().insert(0, "blocks/").append(a).toString());
        return a3;
    }

    private static int method3165(String a) {
        if (a == null) {
            return -1;
        }
        int a2 = SystemInfo.method2578(a, -1);
        if (a2 < 0) {
            SystemInfo.method2481(new StringBuilder().insert(0, "Invalid number: ").append(a).toString());
        }
        return a2;
    }

    private boolean method3166(String a) {
        Class2784 a2;
        if (a2.array3 == null) {
            SystemInfo.method2481(new StringBuilder().insert(0, "Tiles not defined: ").append(a).toString());
            return false;
        }
        if (a2.array3.length != 1) {
            SystemInfo.method2481("Number of tiles should be 1 for method: fixed.");
            return false;
        }
        return true;
    }

    private static int method3167(String a) {
        if (!(a = a.toLowerCase()).equals("bottom") && !a.equals("down")) {
            if (!a.equals("top") && !a.equals("up")) {
                if (a.equals("north")) {
                    return 4;
                }
                if (a.equals("south")) {
                    return 8;
                }
                if (a.equals("east")) {
                    return 32;
                }
                if (a.equals("west")) {
                    return 16;
                }
                if (a.equals("sides")) {
                    return 60;
                }
                if (a.equals("all")) {
                    return 63;
                }
                SystemInfo.method2481(new StringBuilder().insert(0, "Unknown face: ").append(a).toString());
                return 128;
            }
            return 2;
        }
        return 1;
    }

    public static IProperty method3168(String a, Collection a2) {
        for (Object a3 : a2) {
            if (!a.equals(((IProperty)a3).getName())) continue;
            return (IProperty)a3;
        }
        return null;
    }

    /*
     * WARNING - void declaration
     */
    public Class2784(Properties properties, String string) {
        void a;
        Class2784 a2;
        void a3;
        void v0 = a3;
        Class2784 class2784 = a2;
        Class2784 class27842 = a2;
        Class2784 class27843 = a2;
        Class2784 class27844 = a2;
        Class2784 class27845 = a2;
        Class2784 class27846 = a2;
        Class2784 class27847 = a2;
        Class2784 class27848 = a2;
        Class2784 class27849 = a2;
        Class2784 class278410 = a2;
        Class2784 class278411 = a2;
        class278411.text2 = null;
        class278411.text = null;
        class278410.array6 = null;
        class278410.array9 = null;
        class27849.intValue3 = 0;
        class27849.array3 = null;
        class27848.intValue27 = 0;
        class27848.intValue30 = 63;
        class27847.array7 = null;
        class27847.array5 = null;
        class27846.intValue32 = 0;
        class27846.intValue38 = 1024;
        class27845.intValue7 = 0;
        class27845.flag = false;
        class27844.intValue16 = 0;
        class27844.intValue9 = 0;
        class27843.array4 = null;
        class27843.intValue20 = 1;
        class27842.array8 = null;
        class27842.intValue26 = 1;
        class2784.array2 = null;
        class2784.array = null;
        a2.text2 = Class2784.method3162((String)v0);
        a2.text = Class2784.method3135((String)v0);
        String a4 = properties.getProperty("matchBlocks");
        IBlockState a5 = a2.method3151(a4);
        if (a5 != null) {
            Class2784 class278412 = a2;
            int[] nArray = new int[1];
            nArray[0] = Block.getIdFromBlock(a5.getBlock());
            class278412.array6 = nArray;
            int[] nArray2 = new int[1];
            nArray2[0] = a5.getBlock().getStateId(a5);
            class278412.array7 = nArray2;
        }
        if (a2.array6 == null) {
            a2.array6 = Class2784.method3144(a4);
        }
        if (a2.array7 == null) {
            a2.array7 = Class2784.method3146(a.getProperty("metadata"));
        }
        void v15 = a;
        Class2784 class278413 = a2;
        void v17 = a;
        Class2784 class278414 = a2;
        void v19 = a;
        Class2784 class278415 = a2;
        void v21 = a;
        a2.array9 = a2.method3158(a.getProperty("matchTiles"));
        a2.intValue3 = Class2784.method3156(a.getProperty("method"));
        a2.array3 = a2.method3140(a.getProperty("tiles"));
        a2.intValue27 = Class2784.method3154(v21.getProperty("connect"));
        class278415.intValue30 = Class2784.method3133(v21.getProperty("faces"));
        class278415.array5 = Class2784.method3138(a.getProperty("biomes"));
        a2.intValue32 = Class2784.method3142(v19.getProperty("minHeight"), -1);
        class278414.intValue38 = Class2784.method3142(v19.getProperty("maxHeight"), 1024);
        class278414.intValue7 = Class2784.method3165(a.getProperty("renderPass"));
        a2.flag = Class2784.method3170(v17.getProperty("innerSeams"));
        class278413.intValue16 = Class2784.method3165(v17.getProperty("width"));
        class278413.intValue9 = Class2784.method3165(a.getProperty("height"));
        a2.array4 = Class2784.method3146(v15.getProperty("weights"));
        a2.intValue20 = Class2784.method3145(v15.getProperty("symmetry"));
    }

    private boolean method3169(String a) {
        Class2784 a2;
        if (a2.array3 == null) {
            a2.array3 = a2.method3140("0-11 16-27 32-43 48-58");
        }
        if (a2.array3.length < 47) {
            SystemInfo.method2481(new StringBuilder().insert(0, "Invalid tiles, must be at least 47: ").append(a).toString());
            return false;
        }
        return true;
    }

    private static boolean method3170(String a) {
        if (a == null) {
            return false;
        }
        return a.toLowerCase().equals("true");
    }
}

