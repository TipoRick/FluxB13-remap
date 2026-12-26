/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Reader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Iterator;
import java.util.Map;
import net.minecraft.client.Minecraft;

public class Class1601 {
    public static final String text;
    public static final String text2;

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static byte[] method1513(String a) throws IOException {
        byte[] byArray;
        HttpURLConnection a2 = null;
        try {
            int a3;
            HttpURLConnection httpURLConnection = a2 = (HttpURLConnection)new URL(a).openConnection(Minecraft.getMinecraft().getProxy());
            httpURLConnection.setDoInput(true);
            a2.setDoOutput(false);
            httpURLConnection.connect();
            if (a2.getResponseCode() / 100 != 2) {
                throw new IOException(new StringBuilder().insert(0, "HTTP response: ").append(a2.getResponseCode()).toString());
            }
            HttpURLConnection httpURLConnection2 = a2;
            InputStream a4 = httpURLConnection2.getInputStream();
            byte[] a5 = new byte[httpURLConnection2.getContentLength()];
            int a6 = 0;
            do {
                if ((a3 = a4.read(a5, a6, a5.length - a6)) >= 0) continue;
                throw new IOException(new StringBuilder().insert(0, "Input stream closed: ").append(a).toString());
            } while ((a6 += a3) < a5.length);
            byArray = a5;
        }
        catch (Throwable throwable) {
            if (a2 != null) {
                a2.disconnect();
            }
            throw throwable;
        }
        byte[] a7 = byArray;
        if (a2 != null) {
            a2.disconnect();
            return a7;
        }
        return a7;
    }

    public Class1601() {
        Class1601 a;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static String method1514(String a, Map a2, byte[] a3) throws IOException {
        StringBuffer a4;
        BufferedReader a5;
        Object a6;
        Object a7;
        HttpURLConnection a8;
        block8: {
            Iterator iterator;
            a8 = null;
            a8 = (HttpURLConnection)new URL(a).openConnection(Minecraft.getMinecraft().getProxy());
            a8.setRequestMethod("POST");
            if (a2 == null) break block8;
            Iterator iterator2 = iterator = a2.keySet().iterator();
            while (iterator2.hasNext()) {
                a7 = iterator.next();
                a6 = new StringBuilder().insert(0, "").append(a2.get(a7)).toString();
                a8.setRequestProperty((String)a7, (String)a6);
                iterator2 = iterator;
            }
        }
        try {
            String a9;
            a8.setRequestProperty("Content-Type", "text/plain");
            a8.setRequestProperty("Content-Length", new StringBuilder().insert(0, "").append(a3.length).toString());
            HttpURLConnection httpURLConnection = a8;
            HttpURLConnection httpURLConnection2 = a8;
            HttpURLConnection httpURLConnection3 = a8;
            httpURLConnection3.setRequestProperty("Content-Language", "en-US");
            httpURLConnection3.setUseCaches(false);
            httpURLConnection2.setDoInput(true);
            httpURLConnection.setDoOutput(true);
            OutputStream a10 = httpURLConnection2.getOutputStream();
            a10.write(a3);
            a10.flush();
            a10.close();
            a7 = httpURLConnection.getInputStream();
            a6 = new InputStreamReader((InputStream)a7, "ASCII");
            a5 = new BufferedReader((Reader)a6);
            a4 = new StringBuffer();
            BufferedReader bufferedReader = a5;
            while ((a9 = bufferedReader.readLine()) != null) {
                bufferedReader = a5;
                a4.append(a9);
                a4.append('\r');
            }
        }
        catch (Throwable throwable) {
            if (a8 != null) {
                a8.disconnect();
            }
            throw throwable;
        }
        a5.close();
        String a11 = a4.toString();
        if (a8 != null) {
            a8.disconnect();
            return a11;
        }
        return a11;
    }

    static {
        text2 = "http://s.optifine.net";
        text = "http://optifine.net";
    }
}

