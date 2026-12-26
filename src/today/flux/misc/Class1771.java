/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

import java.util.Arrays;
import net.minecraft.client.main.Main;
import net.minecraft.util.MovementInput;

public class Class1771 {
    public static String method1810(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = (3 ^ 5) << 3;
        int cfr_ignored_0 = (3 ^ 5) << 4 ^ (2 ^ 5);
        int n4 = n2;
        int n5 = (3 ^ 5) << 4 ^ 5;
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

    public static void method1811(String[] a) {
        Object[] objectArray = new String[14];
        objectArray[0] = "--version";
        objectArray[1] = MovementInput.method163("k\u0002v");
        objectArray[2] = "--accessToken";
        objectArray[3] = MovementInput.method163("6");
        objectArray[4] = "--assetsDir";
        objectArray[5] = MovementInput.method163("\u0000u\u0012c\u0015u");
        objectArray[6] = "--assetIndex";
        objectArray[7] = MovementInput.method163("7O>");
        objectArray[8] = "--userProperties";
        objectArray[9] = MovementInput.method163("\u001a{");
        objectArray[10] = "--width";
        objectArray[11] = MovementInput.method163("P4Y6");
        objectArray[12] = "--height";
        objectArray[13] = MovementInput.method163("1S6");
        Main.main((String[])Class1771.method1812(objectArray, a));
    }

    public static Object[] method1812(Object[] a, Object[] a2) {
        Object[] a3 = Arrays.copyOf(a, a.length + a2.length);
        System.arraycopy(a2, 0, a3, a.length, a2.length);
        return a3;
    }

    public Class1771() {
        Class1771 a;
    }
}

