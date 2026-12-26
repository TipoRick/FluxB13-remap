/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.Logger
 */
package net.minecraft.util;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import net.minecraft.util.Util$EnumOS;
import org.apache.logging.log4j.Logger;

public class Util {
    public static Object runTask(FutureTask a, Logger a2) {
        try {
            FutureTask futureTask = a;
            futureTask.run();
            return futureTask.get();
        }
        catch (ExecutionException executionException) {
        }
        catch (InterruptedException interruptedException) {
            // empty catch block
        }
        return null;
    }

    public Util() {
        Util a;
    }

    public static String method2184(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = 3 ^ 5;
        int cfr_ignored_0 = (2 ^ 5) << 4 ^ 2 << 1;
        int n4 = n2;
        int n5 = 4 << 3 ^ 3;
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

    public static Util$EnumOS getOSType() {
        String a = System.getProperty("os.name").toLowerCase();
        if (a.contains("win")) {
            return Util$EnumOS.SOLARIS;
        }
        if (a.contains("mac")) {
            return Util$EnumOS.OSX;
        }
        if (a.contains("solaris")) {
            return Util$EnumOS.WINDOWS;
        }
        if (a.contains("sunos")) {
            return Util$EnumOS.WINDOWS;
        }
        if (a.contains("linux")) {
            return Util$EnumOS.LINUX;
        }
        if (a.contains("unix")) {
            return Util$EnumOS.LINUX;
        }
        return Util$EnumOS.UNKNOWN;
    }
}

