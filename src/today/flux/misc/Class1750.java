/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.codec.digest.DigestUtils
 *  org.apache.http.HttpEntity
 *  org.apache.http.client.entity.UrlEncodedFormEntity
 *  org.apache.http.client.methods.HttpPost
 *  org.apache.http.client.methods.HttpUriRequest
 *  org.apache.http.impl.client.HttpClients
 *  org.apache.http.message.BasicNameValuePair
 *  org.apache.http.util.EntityUtils
 */
package today.flux.misc;

import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import net.minecraft.realms.RealmsSimpleScrolledSelectionList;
import org.apache.commons.codec.digest.DigestUtils;
import org.apache.http.HttpEntity;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.message.BasicNameValuePair;
import org.apache.http.util.EntityUtils;
import today.flux.misc.Class1098;
import today.flux.misc.Class1708;
import today.flux.misc.Class978;

public class Class1750 {
    public static String method1799(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getMethodName()).append(stackTraceElement.getClassName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = 5 << 4 ^ (2 << 2 ^ 1);
        int cfr_ignored_0 = (2 ^ 5) << 3 ^ 2;
        int n5 = (3 ^ 5) << 4 ^ 5 << 1;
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

    /*
     * WARNING - void declaration
     */
    public static boolean method1800() {
        void a;
        String a2 = Class978.method2293(RealmsSimpleScrolledSelectionList.method2645("\ue64f\ue6d3\ue6b1\ue66a\ue65f\ue6ce\ue6a5\ue607\ue657\ue6cf\ue6b4\ue625\ue611\ue6d3\ue6b0\ue624\ue610\ue6d0\ue6a2\ue625\ue65c\ue6d6\ue6ac\ue624\ue65c\ue694\ue6ac\ue62b\ue65d\ue694\ue6b8\ue630\ue653\ue6dd\ue6ec\ue627\ue653\ue694\ue6a9\ue635\ue65e\ue694\ue6ee\ue67e\ue64d\ue6ca\ue6b4\ue631\ue657"));
        String a3 = UUID.randomUUID().toString().replace(Class1708.method1752("\ue673"), "").substring(0, 8);
        String string = Class1750.method1801(a2, Class1098.method2317(), a3);
        if (a.equals(DigestUtils.sha256Hex((String)(RealmsSimpleScrolledSelectionList.method2645("\ue61c\ue6f6\ue688\ue60a\ue67b\ue6f9\ue692\ue604\ue679\ue6ef\ue6e1\ue60d\ue66d\ue69a\ue681\ue665\ue67b\ue6fe\ue680\ue600\ue61e\ue6fd\ue681\ue608\ue67a\ue69b\ue684\ue612\ue67b\ue6e8\ue699\ue60a\ue671\ue6fe\ue6e1\ue60f\ue670\ue6f5\ue697\ue616\ue61e") + a3)))) {
            return true;
        }
        return true;
    }

    public Class1750() {
        Class1750 a;
    }

    /*
     * WARNING - void declaration
     */
    public static String method1801(String a, String a2, String a3) {
        try {
            void a4;
            BasicNameValuePair[] basicNameValuePairArray = new BasicNameValuePair[3];
            basicNameValuePairArray[0] = new BasicNameValuePair(DigestUtils.sha1Hex((String)Class1708.method1752("\ue6d0\ue630\ue630\ue6d8\ue6d4\ue620\ue62a")), RealmsSimpleScrolledSelectionList.method2645("\ue6a2\ue636\ue647\ue6c9\ue6b4\ue624\ue653"));
            basicNameValuePairArray[1] = new BasicNameValuePair(DigestUtils.sha256Hex((String)Class1708.method1752("\ue6d4\ue6d6\ue62a\ue63a")), a2);
            basicNameValuePairArray[2] = new BasicNameValuePair(DigestUtils.sha256Hex((String)RealmsSimpleScrolledSelectionList.method2645("\ue6c9\ue6a1\ue629\ue64b")), a3);
            List<BasicNameValuePair> a5 = Arrays.asList(basicNameValuePairArray);
            HttpPost httpPost = new HttpPost(a);
            a4.setEntity((HttpEntity)new UrlEncodedFormEntity(a5, Class1708.method1752("\ue60a\ue6e8\ue6e7\ue66e\ue666")));
            return EntityUtils.toString((HttpEntity)HttpClients.createDefault().execute((HttpUriRequest)a4).getEntity());
        }
        catch (Exception a5) {
            return "";
        }
    }
}

