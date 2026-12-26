/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.util.concurrent.ListenableFuture
 *  com.google.common.util.concurrent.ListeningExecutorService
 *  com.google.common.util.concurrent.MoreExecutors
 *  com.google.common.util.concurrent.ThreadFactoryBuilder
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.minecraft.util;

import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.ListeningExecutorService;
import com.google.common.util.concurrent.MoreExecutors;
import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.Proxy;
import java.net.ServerSocket;
import java.net.URL;
import java.net.URLEncoder;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.HttpUtil$1;
import net.minecraft.util.IProgressUpdate;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class HttpUtil {
    public static final ListeningExecutorService field_180193_a = MoreExecutors.listeningDecorator((ExecutorService)Executors.newCachedThreadPool(new ThreadFactoryBuilder().setDaemon(true).setNameFormat("Downloader %d").build()));
    private static final Logger logger;
    private static final AtomicInteger downloadThreadsStarted;

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static int getSuitableLanPort() throws IOException {
        ServerSocket a = null;
        int a2 = -1;
        try {
            a = new ServerSocket(0);
            a2 = a.getLocalPort();
        }
        catch (Throwable throwable) {
            try {
                if (a == null) throw throwable;
                a.close();
                throw throwable;
            }
            catch (IOException iOException) {
                // empty catch block
            }
            throw throwable;
        }
        try {
            if (a == null) return a2;
            a.close();
            return a2;
        }
        catch (IOException iOException) {
            return a2;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * WARNING - void declaration
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static String post(URL a, String a2, boolean a3) {
        StringBuffer a4;
        BufferedReader a5;
        Proxy a6;
        try {
            Proxy proxy = a6 = MinecraftServer.N() == null ? null : MinecraftServer.N().ay();
        }
        catch (Exception a7) {
            if (!a3) {
                logger.error(new StringBuilder().insert(0, "Could not post to ").append(a).toString(), (Throwable)a7);
            }
            return "";
        }
        {
            String a8;
            void a9;
            if (a6 == null) {
                a6 = Proxy.NO_PROXY;
            }
            HttpURLConnection httpURLConnection = (HttpURLConnection)a.openConnection(a6);
            void v1 = a9;
            a9.setRequestMethod("POST");
            v1.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
            v1.setRequestProperty("Content-Length", new StringBuilder().insert(0, "").append(a2.getBytes().length).toString());
            void v2 = a9;
            void v3 = a9;
            v3.setRequestProperty("Content-Language", "en-US");
            v3.setUseCaches(false);
            v2.setDoInput(true);
            v2.setDoOutput(true);
            DataOutputStream dataOutputStream = new DataOutputStream(a9.getOutputStream());
            dataOutputStream.writeBytes(a2);
            dataOutputStream.flush();
            dataOutputStream.close();
            a5 = new BufferedReader(new InputStreamReader(a9.getInputStream()));
            a4 = new StringBuffer();
            BufferedReader bufferedReader = a5;
            while ((a8 = bufferedReader.readLine()) != null) {
                bufferedReader = a5;
                a4.append(a8);
                a4.append('\r');
            }
        }
        {
            a5.close();
            return a4.toString();
        }
    }

    public static Logger access$000() {
        return logger;
    }

    /*
     * WARNING - void declaration
     */
    public static String buildPostString(Map a) {
        StringBuilder a2 = new StringBuilder();
        for (Map.Entry a3 : a.entrySet()) {
            Map.Entry entry;
            if (a2.length() > 0) {
                a2.append('&');
            }
            try {
                a2.append(URLEncoder.encode((String)a3.getKey(), "UTF-8"));
                entry = a3;
            }
            catch (UnsupportedEncodingException unsupportedEncodingException) {
                void a4;
                entry = a3;
                a4.printStackTrace();
            }
            if (entry.getValue() == null) continue;
            a2.append('=');
            try {
                a2.append(URLEncoder.encode(a3.getValue().toString(), "UTF-8"));
            }
            catch (UnsupportedEncodingException a5) {
                a5.printStackTrace();
            }
        }
        return a2.toString();
    }

    public static ListenableFuture downloadResourcePack(File a, String a2, Map a3, int a4, IProgressUpdate a5, Proxy a6) {
        return field_180193_a.submit((Runnable)new HttpUtil$1(a5, a2, a6, a3, a, a4));
    }

    static {
        downloadThreadsStarted = new AtomicInteger(0);
        logger = LogManager.getLogger();
    }

    public static String get(URL a) throws IOException {
        String a2;
        HttpURLConnection a3 = (HttpURLConnection)a.openConnection();
        a3.setRequestMethod("GET");
        BufferedReader a4 = new BufferedReader(new InputStreamReader(a3.getInputStream()));
        StringBuilder a5 = new StringBuilder();
        BufferedReader bufferedReader = a4;
        while ((a2 = bufferedReader.readLine()) != null) {
            bufferedReader = a4;
            a5.append(a2);
            a5.append('\r');
        }
        a4.close();
        return a5.toString();
    }

    public static String postMap(URL a, Map a2, boolean a3) {
        return HttpUtil.post(a, HttpUtil.buildPostString(a2), a3);
    }

    public HttpUtil() {
        HttpUtil a;
    }
}

