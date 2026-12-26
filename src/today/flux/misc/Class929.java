/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Charsets
 *  org.apache.http.HttpEntity
 *  org.apache.http.HttpResponse
 *  org.apache.http.client.CookieStore
 *  org.apache.http.client.config.RequestConfig
 *  org.apache.http.client.methods.HttpGet
 *  org.apache.http.client.methods.HttpPost
 *  org.apache.http.client.methods.HttpUriRequest
 *  org.apache.http.entity.StringEntity
 *  org.apache.http.impl.client.BasicCookieStore
 *  org.apache.http.impl.client.CloseableHttpClient
 *  org.apache.http.impl.client.HttpClientBuilder
 *  org.apache.http.message.BasicHeader
 *  org.apache.http.util.EntityUtils
 */
package today.flux.misc;

import com.google.common.base.Charsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.client.CookieStore;
import org.apache.http.client.config.RequestConfig;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.BasicCookieStore;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClientBuilder;
import org.apache.http.message.BasicHeader;
import org.apache.http.util.EntityUtils;

public class Class929 {
    private static CookieStore cookieStore;
    private static String text;

    /*
     * WARNING - void declaration
     */
    private static String[] method2283(String a) {
        block3: {
            try {
                void a2;
                void a3;
                void a4;
                RequestConfig a5 = RequestConfig.custom().setConnectTimeout(10000).setSocketTimeout(10000).build();
                ArrayList arrayList = new ArrayList();
                a4.add(new BasicHeader("Accept", "text/html,application/xhtml+xml,application/xml;q=0.9,image/webp,*/*;q=0.8"));
                a4.add(new BasicHeader("Accept-Charset", "utf-8"));
                a4.add(new BasicHeader("Accept-Language", "en;q=0.8"));
                a4.add(new BasicHeader("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/56.0.2924.87 Safari/537.36"));
                a4.add(new BasicHeader("Referer", "https://panel.alt-gen.com/"));
                a4.add(new BasicHeader("X-Requested-With", "XMLHttpRequest"));
                CloseableHttpClient a6 = HttpClientBuilder.create().setDefaultRequestConfig(a5).setDefaultHeaders((Collection)a4).setDefaultCookieStore(cookieStore).build();
                HttpPost httpPost = new HttpPost("https://panel.alt-gen.com/assets/views/users/handler/generate");
                void v0 = a3;
                v0.setEntity((HttpEntity)new StringEntity(new StringBuilder().insert(0, "_token=").append(a).toString(), Charsets.UTF_8));
                HttpResponse httpResponse = a6.execute((HttpUriRequest)v0);
                int a7 = httpResponse.getStatusLine().getStatusCode();
                String a8 = EntityUtils.toString((HttpEntity)httpResponse.getEntity(), (String)"UTF-8");
                System.err.println(a8);
                Matcher matcher = Pattern.compile(".usr.:.(.+)\"..psw.:.(.+)...username.", 2).matcher(a8);
                if (!a2.find()) break block3;
                void v2 = a2;
                String a9 = v2.group(1);
                String a10 = v2.group(2);
                String[] stringArray = new String[2];
                stringArray[0] = a9;
                stringArray[1] = a10;
                return stringArray;
            }
            catch (Exception a11) {
                a11.printStackTrace();
                return null;
            }
        }
        return null;
    }

    /*
     * WARNING - void declaration
     */
    private static String method2284() {
        block4: {
            if (cookieStore == null) {
                cookieStore = new BasicCookieStore();
            }
            try {
                void a;
                void a2;
                RequestConfig a3 = RequestConfig.custom().setConnectTimeout(10000).setSocketTimeout(10000).build();
                ArrayList arrayList = new ArrayList();
                a2.add(new BasicHeader("Accept", "text/html,application/xhtml+xml,application/xml;q=0.9,image/webp,*/*;q=0.8"));
                a2.add(new BasicHeader("Accept-Charset", "utf-8"));
                a2.add(new BasicHeader("Accept-Language", "en;q=0.8"));
                a2.add(new BasicHeader("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/56.0.2924.87 Safari/537.36"));
                CloseableHttpClient a4 = HttpClientBuilder.create().setDefaultRequestConfig(a3).setDefaultHeaders((Collection)a2).setDefaultCookieStore(cookieStore).build();
                HttpGet a5 = new HttpGet("https://panel.alt-gen.com/#/login");
                HttpResponse httpResponse = a4.execute((HttpUriRequest)a5);
                int a6 = httpResponse.getStatusLine().getStatusCode();
                String a7 = EntityUtils.toString((HttpEntity)httpResponse.getEntity(), (String)"UTF-8");
                Matcher matcher = Pattern.compile("name=._token. content=.([^<]+)\"", 2).matcher(a7);
                if (!a.find()) break block4;
                return a.group(1);
            }
            catch (Exception a) {
                a.printStackTrace();
                return null;
            }
        }
        return null;
    }

    public Class929() {
        Class929 a;
    }

    public static String method2285(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getMethodName()).insert(0, stackTraceElement.getClassName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = 5 << 4 ^ (2 ^ 5) << 1;
        int cfr_ignored_0 = 4 << 3 ^ 2;
        int n5 = 2 << 3;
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

    public static String[] method2286(String[] a) {
        if (cookieStore == null) {
            text = Class929.method2284();
            System.out.println(new StringBuilder().insert(0, "Token Is ").append(text).toString());
            if (!Class929.method2288(text, a)) {
                System.out.println("Failed To Login");
                return null;
            }
            System.out.println("Logged In Successfully!");
        }
        System.out.println("Generating Alt...");
        String[] a2 = Class929.method2283(Class929.method2287());
        System.out.println("Generated");
        return a2;
    }

    /*
     * WARNING - void declaration
     */
    private static String method2287() {
        block4: {
            if (cookieStore == null) {
                cookieStore = new BasicCookieStore();
            }
            try {
                void a;
                void a2;
                RequestConfig a3 = RequestConfig.custom().setConnectTimeout(10000).setSocketTimeout(10000).build();
                ArrayList arrayList = new ArrayList();
                a2.add(new BasicHeader("Accept", "text/html,application/xhtml+xml,application/xml;q=0.9,image/webp,*/*;q=0.8"));
                a2.add(new BasicHeader("Accept-Charset", "utf-8"));
                a2.add(new BasicHeader("Accept-Language", "en;q=0.8"));
                a2.add(new BasicHeader("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/56.0.2924.87 Safari/537.36"));
                CloseableHttpClient a4 = HttpClientBuilder.create().setDefaultRequestConfig(a3).setDefaultHeaders((Collection)a2).setDefaultCookieStore(cookieStore).build();
                HttpGet a5 = new HttpGet("https://panel.alt-gen.com/#/generator");
                HttpResponse httpResponse = a4.execute((HttpUriRequest)a5);
                int a6 = httpResponse.getStatusLine().getStatusCode();
                String a7 = EntityUtils.toString((HttpEntity)httpResponse.getEntity(), (String)"UTF-8");
                Matcher matcher = Pattern.compile("name=._token. content=.([^<]+)\"", 2).matcher(a7);
                if (!a.find()) break block4;
                return a.group(1);
            }
            catch (Exception a) {
                a.printStackTrace();
                return null;
            }
        }
        return null;
    }

    /*
     * WARNING - void declaration
     */
    private static boolean method2288(String a, String[] a2) {
        block3: {
            boolean bl;
            try {
                void a3;
                void a4;
                RequestConfig a5 = RequestConfig.custom().setConnectTimeout(10000).setSocketTimeout(10000).build();
                ArrayList arrayList = new ArrayList();
                a4.add(new BasicHeader("Accept", "text/html,application/xhtml+xml,application/xml;q=0.9,image/webp,*/*;q=0.8"));
                a4.add(new BasicHeader("Accept-Charset", "utf-8"));
                a4.add(new BasicHeader("Accept-Language", "en;q=0.8"));
                a4.add(new BasicHeader("Referer", "https://panel.alt-gen.com/"));
                a4.add(new BasicHeader("Content-Type", "application/x-www-form-urlencoded"));
                a4.add(new BasicHeader("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/56.0.2924.87 Safari/537.36"));
                a4.add(new BasicHeader("X-Requested-With", "XMLHttpRequest"));
                CloseableHttpClient a6 = HttpClientBuilder.create().setDefaultRequestConfig(a5).setDefaultHeaders((Collection)a4).setDefaultCookieStore(cookieStore).build();
                HttpPost httpPost = new HttpPost("https://panel.alt-gen.com/assets/views/users/handler/login");
                a3.setEntity((HttpEntity)new StringEntity(new StringBuilder().insert(0, "_token=").append(a).append("&email=").append(a2[0]).append("&password=").append(a2[1]).append("&remember-me=on").toString(), Charsets.UTF_8));
                if (a6.execute((HttpUriRequest)a3).getStatusLine().getStatusCode() != 200) break block3;
                bl = true;
            }
            catch (Exception a7) {
                a7.printStackTrace();
                return false;
            }
            return bl;
        }
        boolean bl = false;
        return bl;
    }
}

