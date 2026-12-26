/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.io.Charsets
 *  org.apache.commons.io.IOUtils
 *  org.apache.commons.lang3.Validate
 */
package today.flux.misc;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.PrintStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.Charset;
import org.apache.commons.io.Charsets;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.Validate;

public class Class1301 {
    public static String method715(String string) {
        String a;
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = (3 ^ 5) << 4;
        int n4 = n2;
        int n5 = 2 << 3 ^ 5;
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

    private static HttpURLConnection method716(URL a) throws IOException {
        HttpURLConnection a2;
        URL uRL = a;
        Validate.notNull((Object)uRL);
        HttpURLConnection httpURLConnection = a2 = (HttpURLConnection)uRL.openConnection();
        a2.setConnectTimeout(15000);
        httpURLConnection.setReadTimeout(15000);
        httpURLConnection.setUseCaches(false);
        return httpURLConnection;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * WARNING - void declaration
     */
    public static String method717(URL a) throws IOException {
        Validate.notNull((Object)a);
        HttpURLConnection a2 = Class1301.method716(a);
        InputStream a3 = null;
        try {
            a3 = a2.getInputStream();
            String string = IOUtils.toString((InputStream)a3, (Charset)Charsets.UTF_8);
            return string;
        }
        catch (IOException iOException) {
            IOUtils.closeQuietly((InputStream)a3);
            a3 = a2.getErrorStream();
            if (a3 == null) {
                void a4;
                throw a4;
            }
            String a5 = IOUtils.toString((InputStream)a3, (Charset)Charsets.UTF_8);
            return a5;
        }
        finally {
            IOUtils.closeQuietly((InputStream)a3);
        }
    }

    public static String method718(String a, String a2) throws IOException {
        String a3;
        String a4 = a;
        URLConnection uRLConnection = new URL(a4).openConnection();
        uRLConnection.setDoOutput(true);
        OutputStream a5 = uRLConnection.getOutputStream();
        PrintStream printStream = new PrintStream(a5);
        printStream.print(a2);
        printStream.close();
        InputStream a6 = uRLConnection.getInputStream();
        BufferedReader a7 = new BufferedReader(new InputStreamReader(a6));
        String a8 = "";
        BufferedReader bufferedReader = a7;
        while ((a3 = bufferedReader.readLine()) != null) {
            a8 = new StringBuilder().insert(0, a8).append(a3).toString();
            bufferedReader = a7;
        }
        a7.close();
        return a8;
    }

    public Class1301() {
        Class1301 a;
    }
}

