/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.model.ModelBiped;
import today.flux.misc.Class202;
import today.flux.utility.SystemInfo;

public class Class3089 {
    private Class202[] array = new Class202[0];
    private boolean flag = false;

    public void method3290(ModelBiped a, AbstractClientPlayer a2, float a3, float a4) {
        Class3089 a5;
        if (a5.flag) {
            int a6;
            int n = a6 = 0;
            while (n < a5.array.length) {
                Class202 class202 = a5.array[a6];
                class202.method2109(a, a2, a3, a4);
                n = ++a6;
            }
        }
    }

    public Class3089() {
        Class3089 a;
    }

    public Class202[] getArray() {
        Class3089 a;
        return a.array;
    }

    public void method3292(Class202 a) {
        Class3089 a2;
        a2.array = (Class202[])SystemInfo.method2592(a2.array, a);
    }

    public static String method3293(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = 2;
        int cfr_ignored_0 = 4 << 4 ^ 3;
        int n4 = n2;
        int n5 = 2 << 3 ^ 2;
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

    public void setFlag(boolean a) {
        a.flag = a;
    }

    public boolean isFlag() {
        Class3089 a;
        return a.flag;
    }
}

