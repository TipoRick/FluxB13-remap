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
import org.yaml.snakeyaml.events.ImplicitTuple;

public class Class2456 {
    private static CookieStore cookieStore;

    /*
     * WARNING - void declaration
     */
    private static String method1950() {
        block4: {
            if (cookieStore == null) {
                cookieStore = new BasicCookieStore();
            }
            try {
                void a;
                void a2;
                RequestConfig a3 = RequestConfig.custom().setConnectTimeout(10000).setSocketTimeout(10000).build();
                ArrayList arrayList = new ArrayList();
                a2.add(new BasicHeader("Accept", ImplicitTuple.method711("r@~Q)MrHj\tgUvIoFgQoJh\n~MrHj\u000e~Hj\tgUvIoFgQoJh\n~Hj\u001ew\u00186\u000b?\toHgBc\nq@dU*\u000f)\u000f=T;\u0015(\u001d")));
                a2.add(new BasicHeader("Accept-Charset", ImplicitTuple.method711("PrC+\u001d")));
                a2.add(new BasicHeader("Accept-Language", ImplicitTuple.method711("cK=T;\u0015(\u001d")));
                a2.add(new BasicHeader("User-Agent", ImplicitTuple.method711("KJ|LjIg\n3\u000b6\u0005.roKbJqV&kR\u00057\u0015(\u0015=\u0005QLh\u00132\u001e&]0\u0011/\u0005GUvIcrcGMLr\n3\u00161\u000b5\u0013&\rMmRhJ\t&IoNc\u0005A@eNi\f&fnWiHc\n3\u0013(\u0015(\u0017?\u00172\u000b>\u0012&vgCgWo\n3\u00161\u000b5\u0013")));
                CloseableHttpClient a4 = HttpClientBuilder.create().setDefaultRequestConfig(a3).setDefaultHeaders((Collection)a2).setDefaultCookieStore(cookieStore).build();
                HttpGet a5 = new HttpGet("https://fastalts.com/v3/login");
                HttpResponse httpResponse = a4.execute((HttpUriRequest)a5);
                int a6 = httpResponse.getStatusLine().getStatusCode();
                String a7 = EntityUtils.toString((HttpEntity)httpResponse.getEntity(), (String)ImplicitTuple.method711("pRc+\u001d"));
                Matcher matcher = Pattern.compile("name=\\\"token\\\" value=\\\"([^\\\"]*)").matcher(a7);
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
    private static String[] method1951(String[] a) {
        try {
            void a2;
            RequestConfig a3 = RequestConfig.custom().setConnectTimeout(10000).setSocketTimeout(10000).build();
            ArrayList arrayList = new ArrayList();
            a2.add(new BasicHeader(ImplicitTuple.method711("GFe@vQ"), "text/html,application/xhtml+xml,application/xml;q=0.9,image/webp,*/*;q=0.8"));
            a2.add(new BasicHeader(ImplicitTuple.method711("GFe@vQ+fnDtVcQ"), "utf-8"));
            a2.add(new BasicHeader(ImplicitTuple.method711("deFcUr\bJDhBsDa@"), "en;q=0.8"));
            a2.add(new BasicHeader(ImplicitTuple.method711("SVcW+da@hQ"), "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/56.0.2924.87 Safari/537.36"));
            a2.add(new BasicHeader(ImplicitTuple.method711("wcCcWcW"), "https://fastalts.com/v3/minecraft-generator"));
            a2.add(new BasicHeader(ImplicitTuple.method711("^\bT@wPcVr@b\bQLrM"), "XMLHttpRequest"));
            CloseableHttpClient a4 = HttpClientBuilder.create().setDefaultRequestConfig(a3).setDefaultHeaders((Collection)a2).setDefaultCookieStore(cookieStore).build();
            HttpGet a5 = new HttpGet(new StringBuilder().insert(0, ImplicitTuple.method711("nQrUu\u001f)\n`DuQgIrV(FiH)S5\njLd\na@h@tDr@(UnU9BcKcWgQiW;\u0014 Pu@tKgHc\u0018")).append(a[0]).toString());
            HttpResponse httpResponse = a4.execute((HttpUriRequest)a5);
            int a6 = httpResponse.getStatusLine().getStatusCode();
            String a7 = EntityUtils.toString((HttpEntity)httpResponse.getEntity(), (String)"UTF-8");
            a7 = a7.replaceAll(ImplicitTuple.method711("/"), "");
            a7 = a7.replaceAll("\r", "");
            String[] stringArray = new String[2];
            stringArray[0] = a7.split(ImplicitTuple.method711("\u001f"))[0];
            stringArray[1] = a7.split(":")[1];
            return stringArray;
        }
        catch (Exception a8) {
            a8.printStackTrace();
            return null;
        }
    }

    public static String method1952(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getMethodName()).insert(0, stackTraceElement.getClassName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = 1 << 3 ^ 3;
        int cfr_ignored_0 = 2 << 3 ^ 5;
        int n5 = 4;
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

    public Class2456() {
        Class2456 a;
    }

    public static String[] method1953(String[] a) {
        String[] a2;
        if (cookieStore == null) {
            System.out.println(ImplicitTuple.method711("bcQrLhB&QiNcK"));
            a2 = Class2456.method1950();
            if (a2 == null) {
                System.out.println("Failed To get token");
                return null;
            }
            System.out.println(new StringBuilder().insert(0, ImplicitTuple.method711("qiNcK&Lu\u0005")).append((String)a2).toString());
            System.out.println("Logging into fastalts");
            if (!Class2456.method1954(a, (String)a2)) {
                System.out.println(ImplicitTuple.method711("cgLj@b\u0005RJ&iiBoK"));
                return null;
            }
            System.out.println("Logged In Successfully!");
        }
        System.out.println(ImplicitTuple.method711("bcKcWgQoKa\u0005GIr\u000b(\u000b"));
        a2 = Class2456.method1951(a);
        System.out.println("Generated");
        return a2;
    }

    /*
     * WARNING - void declaration
     */
    private static boolean method1954(String[] a, String a2) {
        block3: {
            boolean bl;
            try {
                void a3;
                void a4;
                RequestConfig a5 = RequestConfig.custom().setConnectTimeout(10000).setSocketTimeout(10000).build();
                ArrayList arrayList = new ArrayList();
                a4.add(new BasicHeader(ImplicitTuple.method711("GFe@vQ"), "text/html,application/xhtml+xml,application/xml;q=0.9,image/webp,*/*;q=0.8"));
                a4.add(new BasicHeader(ImplicitTuple.method711("deFcUr\bJDhBsDa@"), "en-US;q=0.8,en;q=0.6"));
                a4.add(new BasicHeader(ImplicitTuple.method711("wcCcWcW"), "https://fastalts.com/v3/login"));
                a4.add(new BasicHeader(ImplicitTuple.method711("EJhQcKr\bR\\v@"), "application/x-www-form-urlencoded"));
                a4.add(new BasicHeader(ImplicitTuple.method711("SVcW+da@hQ"), "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/56.0.2924.87 Safari/537.36"));
                a4.add(new BasicHeader(ImplicitTuple.method711("pvBtDb@+lhVcFsWc\bT@wPcVrV"), "1"));
                CloseableHttpClient a6 = HttpClientBuilder.create().setDefaultRequestConfig(a5).setDefaultHeaders((Collection)a4).setDefaultCookieStore(cookieStore).build();
                HttpPost httpPost = new HttpPost(ImplicitTuple.method711("MrQvV<\n)CgVrDjQu\u000beJk\np\u0016)IiBoK"));
                void v0 = a3;
                v0.setEntity((HttpEntity)new StringEntity(new StringBuilder().insert(0, "username=").append(a[0]).append(ImplicitTuple.method711(" UgVuRiWb\u0018")).append(a[1]).append("&remember=remember-me&token=").append(a2).append(ImplicitTuple.method711("\u0003jJaLh\u0018")).toString(), Charsets.UTF_8));
                HttpResponse httpResponse = a6.execute((HttpUriRequest)v0);
                int a7 = httpResponse.getStatusLine().getStatusCode();
                String string = EntityUtils.toString((HttpEntity)httpResponse.getEntity(), (String)"UTF-8");
                if (a7 != 302) break block3;
                bl = true;
            }
            catch (Exception a8) {
                a8.printStackTrace();
                return false;
            }
            return bl;
        }
        boolean bl = false;
        return bl;
    }
}

