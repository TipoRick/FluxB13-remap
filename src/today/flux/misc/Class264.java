/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import net.minecraft.client.ClientBrandRetriever;
import today.flux.utility.SystemInfo;

public class Class264
extends Thread {
    public Class264() {
        Class264 a;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void method138() {
        HttpURLConnection a = null;
        try {
            block10: {
                SystemInfo.method2513("Checking for new version");
                URL a2 = new URL("http://optifine.net/version/1.8.8/HD_U.txt");
                a = (HttpURLConnection)a2.openConnection();
                if (SystemInfo.method2585().flag15) {
                    HttpURLConnection httpURLConnection = a;
                    HttpURLConnection httpURLConnection2 = a;
                    HttpURLConnection httpURLConnection3 = a;
                    HttpURLConnection httpURLConnection4 = a;
                    httpURLConnection4.setRequestProperty("OF-MC-Version", "1.8.8");
                    httpURLConnection4.setRequestProperty("OF-MC-Brand", new StringBuilder().insert(0, "").append(ClientBrandRetriever.getClientModName()).toString());
                    httpURLConnection3.setRequestProperty("OF-Edition", "HD_U");
                    httpURLConnection3.setRequestProperty("OF-Release", "E1");
                    httpURLConnection2.setRequestProperty("OF-Java-Version", new StringBuilder().insert(0, "").append(System.getProperty("java.version")).toString());
                    httpURLConnection2.setRequestProperty("OF-CpuCount", new StringBuilder().insert(0, "").append(SystemInfo.method2565()).toString());
                    httpURLConnection.setRequestProperty("OF-OpenGL-Version", new StringBuilder().insert(0, "").append(SystemInfo.text3).toString());
                    httpURLConnection.setRequestProperty("OF-OpenGL-Vendor", new StringBuilder().insert(0, "").append(SystemInfo.text7).toString());
                }
                HttpURLConnection httpURLConnection = a;
                httpURLConnection.setDoInput(true);
                httpURLConnection.setDoOutput(false);
                a.connect();
                InputStream inputStream = a.getInputStream();
                String a3 = SystemInfo.method2485(inputStream);
                inputStream.close();
                String[] a4 = SystemInfo.method2589(a3, "\n\r");
                if (a4.length < 1) break block10;
                String a5 = a4[0];
                SystemInfo.method2513(new StringBuilder().insert(0, "Version found: ").append(a5).toString());
                if (SystemInfo.method2566(a5, "E1") <= 0) {
                    if (a == null) return;
                    a.disconnect();
                    return;
                }
                SystemInfo.method2547(a5);
                return;
                {
                    catch (Throwable throwable) {
                        throw throwable;
                    }
                }
            }
            if (a == null) return;
            a.disconnect();
            return;
        }
        catch (Exception a6) {
            SystemInfo.method2513(new StringBuilder().insert(0, a6.getClass().getName()).append(": ").append(a6.getMessage()).toString());
        }
    }

    public static String method139(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = 2 << 3 ^ 1;
        int cfr_ignored_0 = 4 << 4 ^ 3;
        int n4 = n2;
        int n5 = (2 ^ 5) << 4 ^ 3 << 1;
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

