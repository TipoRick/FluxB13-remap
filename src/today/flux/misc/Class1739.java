/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

import java.util.HashMap;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.crash.CrashReport;
import today.flux.misc.Class1359;
import today.flux.misc.Class2476;
import today.flux.utility.SystemInfo;

public class Class1739 {
    /*
     * WARNING - void declaration
     */
    private static String method1782(CrashReport a) {
        void a2;
        StringBuffer stringBuffer = new StringBuffer();
        void v0 = a2;
        v0.append("OptiFineVersion: " + SystemInfo.method2543() + "\n");
        a2.append("Summary: " + Class1739.method1784(a) + "\n");
        a2.append("\n");
        a2.append(a.getDescription());
        a2.append("\n");
        a2.append("OpenGlVersion: " + SystemInfo.text3 + "\n");
        a2.append("OpenGlRenderer: " + SystemInfo.text9 + "\n");
        a2.append("OpenGlVendor: " + SystemInfo.text7 + "\n");
        a2.append("CpuCount: " + SystemInfo.method2565() + "\n");
        return v0.toString();
    }

    public Class1739() {
        Class1739 a;
    }

    public static String method1783(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getClassName()).insert(0, stackTraceElement.getMethodName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = 5 << 3 ^ 5;
        int cfr_ignored_0 = 5 << 3 ^ 4;
        int n5 = 4 << 4 ^ 4 << 1;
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

    private static String method1784(CrashReport a) {
        Throwable a2 = a.getCrashCause();
        if (a2 == null) {
            return "Unknown";
        }
        StackTraceElement[] a3 = a2.getStackTrace();
        String a4 = "unknown";
        if (a3.length > 0) {
            a4 = a3[0].toString().trim();
        }
        return new StringBuilder().insert(0, a2.getClass().getName()).append(": ").append(a2.getMessage()).append(" (").append(a.getWittyComment()).append(") [").append(a4).append("]").toString();
    }

    public static void method1785(CrashReport a) {
        block5: {
            GameSettings a2;
            block4: {
                try {
                    a2 = SystemInfo.method2585();
                    if (a2 != null) break block4;
                    return;
                }
                catch (Exception a3) {
                    SystemInfo.method2513(new StringBuilder().insert(0, a3.getClass().getName()).append(": ").append(a3.getMessage()).toString());
                    return;
                }
            }
            if (a2.flag15) break block5;
            return;
        }
        String a4 = "http://optifine.net/crashReport";
        byte[] a5 = Class1739.method1782(a).getBytes("ASCII");
        Class2476 a6 = new Class2476();
        HashMap<String, String> a7 = new HashMap<String, String>();
        a7.put("OF-Version", SystemInfo.method2543());
        a7.put("OF-Summary", Class1739.method1784(a));
        Class1359 class1359 = new Class1359(a4, a7, a5, a6);
        class1359.setPriority(10);
        class1359.start();
        Thread.sleep(1000L);
    }
}

