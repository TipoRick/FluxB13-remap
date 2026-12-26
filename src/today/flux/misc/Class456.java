/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

import net.minecraft.block.state.BlockStateBase;

public class Class456 {
    private int[] array;
    private int intValue;

    /*
     * WARNING - void declaration
     */
    public Class456(int n, int[] nArray) {
        void a;
        Class456 a2;
        Class456 class456 = a2;
        Class456 class4562 = a2;
        class4562.intValue = -1;
        class4562.array = null;
        class456.intValue = a;
        class456.array = nArray;
    }

    public int getIntValue() {
        Class456 a;
        return a.intValue;
    }

    public int[] getArray() {
        Class456 a;
        return a.array;
    }

    public boolean method229(BlockStateBase a) {
        Class456 a2;
        if (a.method1948() != a2.intValue) {
            return false;
        }
        if (a2.array != null) {
            boolean bl;
            block5: {
                int a3;
                boolean a4 = false;
                int a5 = a.method1945();
                int n = a3 = 0;
                while (n < a2.array.length) {
                    if (a2.array[a3] == a5) {
                        bl = a4 = true;
                        break block5;
                    }
                    n = ++a3;
                }
                bl = a4;
            }
            if (!bl) {
                return false;
            }
        }
        return true;
    }

    public Class456(int n) {
        Class456 a;
        Class456 class456 = a;
        a.intValue = -1;
        class456.array = null;
        class456.intValue = n;
    }

    public static String method230(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = 4 << 4 ^ 5;
        int cfr_ignored_0 = 5 << 3 ^ (3 ^ 5);
        int n4 = n2;
        int n5 = 4 << 4 ^ 3;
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
}

