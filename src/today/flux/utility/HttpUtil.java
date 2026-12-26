/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.http.HttpEntity
 *  org.apache.http.HttpResponse
 *  org.apache.http.client.CookieStore
 *  org.apache.http.client.config.RequestConfig
 *  org.apache.http.client.methods.HttpGet
 *  org.apache.http.client.methods.HttpUriRequest
 *  org.apache.http.impl.client.CloseableHttpClient
 *  org.apache.http.impl.client.HttpClientBuilder
 *  org.apache.http.message.BasicHeader
 *  org.apache.http.util.EntityUtils
 */
package today.flux.utility;

import java.util.ArrayList;
import java.util.Collection;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.client.CookieStore;
import org.apache.http.client.config.RequestConfig;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClientBuilder;
import org.apache.http.message.BasicHeader;
import org.apache.http.util.EntityUtils;

public class HttpUtil {
    private static CookieStore cookieStore;

    public HttpUtil() {
        HttpUtil a;
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static String[] method3239(String[] a) {
        try {
            int n;
            void a2;
            RequestConfig a3 = RequestConfig.custom().setConnectTimeout(10000).setSocketTimeout(10000).build();
            ArrayList arrayList = new ArrayList();
            a2.add(new BasicHeader("Accept", "text/html,application/xhtml+xml,application/xml;q=0.9,image/webp,*/*;q=0.8"));
            a2.add(new BasicHeader("Accept-Charset", "utf-8"));
            a2.add(new BasicHeader("Accept-Language", "en;q=0.8"));
            a2.add(new BasicHeader("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/56.0.2924.87 Safari/537.36 (FLUX AUTO GENERATION)"));
            a2.add(new BasicHeader("Referer", "https://zargen.host/"));
            CloseableHttpClient a4 = HttpClientBuilder.create().setDefaultRequestConfig(a3).setDefaultHeaders((Collection)a2).setDefaultCookieStore(cookieStore).build();
            HttpGet a5 = new HttpGet(new StringBuilder().insert(0, "http://zargen.host/dashboard/generator.php?token=").append(a[0]).toString());
            HttpResponse httpResponse = a4.execute((HttpUriRequest)a5);
            int a6 = httpResponse.getStatusLine().getStatusCode();
            String[] stringArray = EntityUtils.toString((HttpEntity)httpResponse.getEntity(), (String)"UTF-8").split("\n");
            int n2 = stringArray.length;
            int n3 = n = 0;
            while (n3 < n2) {
                String a7 = stringArray[n];
                if (a7.contains("@") && a7.contains(":")) {
                    a7 = a7.replace(" ", "");
                    a7 = a7.replace("\n", "");
                    a7 = a7.replace("\r", "");
                    a7 = a7.replace("\t", "");
                    String[] stringArray2 = new String[2];
                    stringArray2[0] = a7.split(":")[0];
                    stringArray2[1] = a7.split(":")[1];
                    return stringArray2;
                }
                n3 = ++n;
            }
            return null;
        }
        catch (Exception a8) {
            a8.printStackTrace();
            return null;
        }
    }

    public static String method3240(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getClassName()).append(stackTraceElement.getMethodName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = (2 ^ 5) << 4 ^ (3 << 2 ^ 1);
        int cfr_ignored_0 = (3 ^ 5) << 3 ^ (2 ^ 5);
        int n5 = 5 << 4 ^ (3 << 2 ^ 1);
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

    public static String[] method3241(String[] a) {
        System.out.println("Using ZarGen..");
        System.out.println("Generating Alt...");
        String[] a2 = HttpUtil.method3239(a);
        System.out.println("Generated");
        return a2;
    }
}

