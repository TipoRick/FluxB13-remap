/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.block.Block;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.biome.BiomeGenBase;
import today.flux.misc.Class1496;
import today.flux.misc.Class2784;
import today.flux.misc.Class393;
import today.flux.misc.Class456;
import today.flux.utility.SystemInfo;

public class Class2710 {
    private String text;

    public EnumFacing method3037(String a) {
        if (!(a = a.toLowerCase()).equals("bottom") && !a.equals("down")) {
            if (!a.equals("top") && !a.equals("up")) {
                if (a.equals("north")) {
                    return EnumFacing.WEST;
                }
                if (a.equals("south")) {
                    return EnumFacing.NORTH;
                }
                if (a.equals("east")) {
                    return EnumFacing.EAST;
                }
                if (a.equals("west")) {
                    return EnumFacing.UP;
                }
                SystemInfo.method2481(new StringBuilder().insert(0, "Unknown face: ").append(a).toString());
                return null;
            }
            return EnumFacing.DOWN;
        }
        return EnumFacing.SOUTH;
    }

    public static Comparable method3038(IProperty a, String a2) {
        Class a3 = a.getValueClass();
        Comparable a4 = Class2710.method3044(a2, a3);
        if (a4 == null) {
            Collection a5 = a.getAllowedValues();
            a4 = Class2710.method3049(a2, a5);
        }
        return a4;
    }

    public boolean method3039(String a) {
        if (a == null) {
            return false;
        }
        if (a.length() < 1) {
            return false;
        }
        return Character.isDigit(a.charAt(0));
    }

    public BiomeGenBase method3040(String a) {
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

    public int[] method3041(Block a, String[] a2) {
        int a3;
        int a4;
        Object a5;
        int a6;
        Class2710 a7;
        if (a2.length <= 0) {
            return null;
        }
        String a8 = a2[0];
        if (a7.method3039(a8)) {
            int[] a9 = a7.method3045(a8);
            return a9;
        }
        IBlockState a10 = a.getDefaultState();
        Collection a11 = a10.getPropertyNames();
        HashMap a12 = new HashMap();
        int n = a6 = 0;
        while (n < a2.length) {
            String a13 = a2[a6];
            if (a13.length() > 0) {
                int a14;
                a5 = SystemInfo.method2589(a13, "=");
                if (((String[])a5).length != 2) {
                    a7.method3056("Invalid block property: " + a13);
                    return null;
                }
                String a15 = a5[0];
                String a16 = a5[1];
                IProperty a17 = Class2784.method3168(a15, a11);
                if (a17 == null) {
                    a7.method3056("Property not found: " + a15 + ", block: " + a);
                    return null;
                }
                ArrayList<Comparable> a18 = (ArrayList<Comparable>)a12.get(a15);
                if (a18 == null) {
                    a18 = new ArrayList<Comparable>();
                    a12.put(a17, a18);
                }
                String[] a19 = SystemInfo.method2589(a16, ",");
                int n2 = a14 = 0;
                while (n2 < a19.length) {
                    String a20 = a19[a14];
                    Comparable a21 = Class2710.method3038(a17, a20);
                    if (a21 == null) {
                        a7.method3056("Property value not found: " + a20 + ", property: " + a15 + ", block: " + a);
                        return null;
                    }
                    a18.add(a21);
                    n2 = ++a14;
                }
            }
            n = ++a6;
        }
        if (a12.isEmpty()) {
            return null;
        }
        ArrayList<Integer> a22 = new ArrayList<Integer>();
        int n3 = a4 = 0;
        while (true) {
            if (n3 >= 16) break;
            a5 = a.getStateById(a4);
            if (a7.method3047((IBlockState)a5, a12)) {
                a22.add(a4);
            }
            n3 = ++a4;
        }
        if (a22.size() == 16) {
            return null;
        }
        int[] a32 = new int[a22.size()];
        int n4 = a3 = 0;
        while (n4 < a32.length) {
            int n5 = a3++;
            a32[n5] = (Integer)a22.get(n5);
            n4 = a3;
        }
        return a32;
    }

    public Class1496 method3042(String a) {
        int a2;
        if (a == null) {
            return null;
        }
        Class1496 a3 = new Class1496();
        String[] a4 = SystemInfo.method2589(a, " ,");
        int n = a2 = 0;
        while (n < a4.length) {
            Class2710 a5;
            String a6 = a4[a2];
            Class393 a7 = a5.method3059(a6);
            if (a7 == null) {
                return null;
            }
            a3.method1284(a7);
            n = ++a2;
        }
        return a3;
    }

    public boolean[] method3043(String a, boolean[] a2) {
        int a3;
        int a4;
        if (a == null) {
            return a2;
        }
        EnumSet<EnumFacing> a5 = EnumSet.allOf(EnumFacing.class);
        String[] a6 = SystemInfo.method2589(a, " ,");
        int n = a4 = 0;
        while (n < a6.length) {
            String a7 = a6[a4];
            if (a7.equals("sides")) {
                a5.add(EnumFacing.WEST);
                a5.add(EnumFacing.NORTH);
                a5.add(EnumFacing.UP);
                a5.add(EnumFacing.EAST);
            } else if (a7.equals("all")) {
                a5.addAll(Arrays.asList(EnumFacing.array));
            } else {
                Class2710 a8;
                EnumFacing a9 = a8.method3037(a7);
                if (a9 != null) {
                    a5.add(a9);
                }
            }
            n = ++a4;
        }
        boolean[] a22 = new boolean[EnumFacing.array.length];
        int n2 = a3 = 0;
        while (n2 < a22.length) {
            int n3 = a3++;
            a22[n3] = a5.contains(EnumFacing.array[n3]);
            n2 = a3;
        }
        return a22;
    }

    public static Comparable method3044(String a, Class a2) {
        return (Comparable)(a2 == String.class ? a : (a2 == Boolean.class ? (Comparable<Boolean>)Boolean.valueOf(a) : (Comparable<Boolean>)Double.valueOf(a2 == Float.class ? (double)Float.valueOf(a).floatValue() : (a2 == Double.class ? Double.valueOf(a) : (double)(a2 == Integer.class ? (long)Integer.valueOf(a).intValue() : (a2 == Long.class ? Long.valueOf(a) : null))))));
    }

    public int[] method3045(String a) {
        int a2;
        int a3;
        if (a == null) {
            return null;
        }
        ArrayList<Integer> a4 = new ArrayList<Integer>();
        String[] a5 = SystemInfo.method2589(a, " ,");
        int n = a3 = 0;
        while (n < a5.length) {
            Class2710 a6;
            String a7 = a5[a3];
            if (a7.contains("-")) {
                String[] a8 = SystemInfo.method2589(a7, "-");
                if (a8.length != 2) {
                    a6.method3056("Invalid interval: " + a7 + ", when parsing: " + a);
                } else {
                    int a9 = SystemInfo.method2578(a8[0], -1);
                    int a10 = SystemInfo.method2578(a8[1], -1);
                    if (a9 >= 0 && a10 >= 0 && a9 <= a10) {
                        int n2 = a9;
                        while (n2 <= a10) {
                            int a11;
                            a4.add(a11++);
                            n2 = a11;
                        }
                    } else {
                        a6.method3056(new StringBuilder().insert(0, "Invalid interval: ").append(a7).append(", when parsing: ").append(a).toString());
                    }
                }
            } else {
                int a12 = SystemInfo.method2578(a7, -1);
                if (a12 < 0) {
                    a6.method3056("Invalid number: " + a7 + ", when parsing: " + a);
                } else {
                    a4.add(a12);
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

    public Class456[] method3046(String a) {
        int a2;
        if (a == null) {
            return null;
        }
        ArrayList<Class456> a3 = new ArrayList<Class456>();
        String[] a4 = SystemInfo.method2589(a, " ");
        int n = a2 = 0;
        while (n < a4.length) {
            Class2710 a5;
            String a6 = a4[a2];
            Class456[] a7 = a5.method3050(a6);
            if (a7 == null) {
                return null;
            }
            a3.addAll(Arrays.asList(a7));
            n = ++a2;
        }
        ArrayList<Class456> arrayList = a3;
        Class456[] a22 = arrayList.toArray(new Class456[arrayList.size()]);
        return a22;
    }

    public boolean method3047(IBlockState a, Map a2) {
        for (Map.Entry a3 : a2.entrySet()) {
            IProperty a4 = (IProperty)a3.getKey();
            List a5 = (List)a3.getValue();
            Comparable a6 = a.getValue(a4);
            if (a6 == null) {
                return false;
            }
            if (a5.contains(a6)) continue;
            return false;
        }
        return true;
    }

    public Block[] method3048(String a, String a2) {
        Class2710 a3;
        if (a3.method3039(a2)) {
            int a4;
            int[] a5 = a3.method3045(a2);
            if (a5 == null) {
                return null;
            }
            Block[] a6 = new Block[a5.length];
            int n = a4 = 0;
            while (n < a5.length) {
                int a7 = a5[a4];
                Block a8 = Block.getBlockById(a7);
                if (a8 == null) {
                    a3.method3056("Block not found for id: " + a7);
                    return null;
                }
                a6[a4++] = a8;
                n = a4;
            }
            return a6;
        }
        String a9 = new StringBuilder().insert(0, a).append(":").append(a2).toString();
        Block a10 = Block.getBlockFromName(a9);
        if (a10 == null) {
            a3.method3056("Block not found for name: " + a9);
            return null;
        }
        Block[] blockArray = new Block[1];
        blockArray[0] = a10;
        Block[] a11 = blockArray;
        return blockArray;
    }

    public static Comparable method3049(String a, Collection a2) {
        for (Object a3 : a2) {
            if (!String.valueOf(a3).equals(a)) continue;
            return (Comparable)a3;
        }
        return null;
    }

    /*
     * WARNING - void declaration
     */
    public Class456[] method3050(String a) {
        int a2;
        void a3;
        String[] stringArray;
        Class2710 a4;
        if (a == null) {
            return null;
        }
        if ((a = a.trim()).length() <= 0) {
            return null;
        }
        String[] a5 = SystemInfo.method2589(a, ":");
        String a6 = "minecraft";
        int a7 = 0;
        if (a5.length > 1 && a4.method3057(a5)) {
            stringArray = a5;
            a6 = a5[0];
            a7 = 1;
        } else {
            a6 = "minecraft";
            a7 = 0;
            stringArray = a5;
        }
        String string = stringArray[a7];
        String[] a8 = Arrays.copyOfRange(a5, a7 + 1, a5.length);
        Block[] a9 = a4.method3048(a6, (String)a3);
        Class456[] a10 = new Class456[a9.length];
        int n = a2 = 0;
        while (n < a9.length) {
            void a11;
            Block block = a9[a2];
            int a12 = Block.getIdFromBlock((Block)a11);
            int[] a13 = a4.method3041((Block)a11, a8);
            Class456 a14 = new Class456(a12, a13);
            a10[a2++] = a14;
            n = a2;
        }
        return a10;
    }

    public Class2710(String string) {
        Class2710 a;
        Class2710 class2710 = a;
        class2710.text = null;
        class2710.text = string;
    }

    public String method3051(String a) {
        int a2 = a.lastIndexOf(47);
        if (a2 < 0) {
            return "";
        }
        return a.substring(0, a2);
    }

    public int method3052(String a, int a2) {
        if (a == null) {
            return a2;
        }
        int a3 = SystemInfo.method2578(a, -1);
        if (a3 < 0) {
            Class2710 a4;
            a4.method3056("Invalid number: " + a);
            return a2;
        }
        return a3;
    }

    public void method3053(String a) {
        Class2710 a2;
        SystemInfo.method2513(new StringBuilder().insert(0, "").append(a2.text).append(": ").append(a).toString());
    }

    public BiomeGenBase[] method3054(String a) {
        int a2;
        if (a == null) {
            return null;
        }
        String[] a3 = SystemInfo.method2589(a, " ");
        ArrayList<BiomeGenBase> a4 = new ArrayList<BiomeGenBase>();
        int n = a2 = 0;
        while (n < a3.length) {
            Class2710 a5;
            String a6 = a3[a2];
            BiomeGenBase a7 = a5.method3040(a6);
            if (a7 == null) {
                a5.method3056("Biome not found: " + a6);
            } else {
                a4.add(a7);
            }
            n = ++a2;
        }
        ArrayList<BiomeGenBase> arrayList = a4;
        BiomeGenBase[] a22 = arrayList.toArray(new BiomeGenBase[arrayList.size()]);
        return a22;
    }

    public int method3055(String a) {
        if (a == null) {
            return -1;
        }
        int a2 = SystemInfo.method2578(a, -1);
        if (a2 < 0) {
            Class2710 a3;
            a3.method3056("Invalid number: " + a);
        }
        return a2;
    }

    public void method3056(String a) {
        Class2710 a2;
        SystemInfo.method2481(new StringBuilder().insert(0, "").append(a2.text).append(": ").append(a).toString());
    }

    public boolean method3057(String[] a) {
        Class2710 a2;
        if (a.length < 2) {
            return false;
        }
        String a3 = a[1];
        if (a3.length() < 1) {
            return false;
        }
        if (a2.method3039(a3)) {
            return false;
        }
        if (!a3.contains("=")) {
            return true;
        }
        return false;
    }

    public static String method3058(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getMethodName()).append(stackTraceElement.getClassName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = (3 ^ 5) << 4 ^ 1;
        int cfr_ignored_0 = (3 ^ 5) << 4 ^ 5;
        int n5 = 1 << 3;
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

    private Class393 method3059(String a) {
        Class2710 a2;
        if (a == null) {
            return null;
        }
        if (a.indexOf(45) >= 0) {
            String[] a3 = SystemInfo.method2589(a, "-");
            if (a3.length != 2) {
                a2.method3056("Invalid range: " + a);
                return null;
            }
            int a4 = SystemInfo.method2578(a3[0], -1);
            int a5 = SystemInfo.method2578(a3[1], -1);
            if (a4 >= 0 && a5 >= 0) {
                return new Class393(a4, a5);
            }
            a2.method3056(new StringBuilder().insert(0, "Invalid range: ").append(a).toString());
            return null;
        }
        int a6 = SystemInfo.method2578(a, -1);
        if (a6 < 0) {
            a2.method3056("Invalid integer: " + a);
            return null;
        }
        int n = a6;
        return new Class393(n, n);
    }

    public String method3060(String a) {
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
}

