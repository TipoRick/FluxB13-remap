/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.codec.digest.DigestUtils
 */
package today.flux.misc;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import net.minecraft.client.shader.ShaderGroup;
import net.minecraft.client.stream.IngestServerTester;
import org.apache.commons.codec.digest.DigestUtils;

public class Class1098 {
    public static String method2316(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getMethodName()).append(stackTraceElement.getClassName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = 2 << 3 ^ 3;
        int cfr_ignored_0 = (3 ^ 5) << 3 ^ 5;
        int n5 = 3 << 3 ^ 1;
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
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static String method2317() {
        try {
            StringBuilder a = new StringBuilder();
            a.append(System.getProperty(ShaderGroup.method3217("\ue6a5\ue686\ue6e1\ue69c\ue6a9\ue660\ue652")));
            a.append(System.getProperty(IngestServerTester.method2816("\ue698\ue6af\ue6dc\ue6af\ue690\ue6ac\ue679\ue648\ue698\ue6b2")));
            String a2 = System.getProperty(ShaderGroup.method3217("\ue6a5\ue686\ue6e1\ue69c\ue6a9\ue660\ue652")).toLowerCase();
            if (a2.contains(IngestServerTester.method2816("\ue656\ue69e\ue6b2"))) {
                a.append(System.getenv(ShaderGroup.method3217("\ue6b1\ue687\ue640\ue667\ue6a5\ue69e\ue6b0\ue69d\ue6bc\ue689\ue640\ue672")));
                a.append(System.getenv(IngestServerTester.method2816("\ue65a\ue673\ue6b8\ue69f\ue6b7\ue68a\ue6a6\ue691\ue658\ue67e\ue6be\ue698\ue6b7\ue697\ue6a1\ue697\ue64c\ue668\ue6b2\ue68e")));
                a.append(System.getenv(ShaderGroup.method3217("\ue69b\ue674\ue644\ue684\ue6af\ue698\ue68b\ue680\ue6a1\ue67b\ue652")));
                a.append(System.getenv(IngestServerTester.method2816("\ue6a4\ue6a5\ue681\ue6ad\ue690\ue6b3\ue658\ue64e\ue698\ue6a8")));
                a.append(Class1098.method2319());
            } else if (a2.contains(ShaderGroup.method3217("\ue6a3\ue69b\ue6a6\ue678\ue64f"))) {
                a.append(System.getenv(IngestServerTester.method2816("\ue642\ue66e\ue6ba\ue699")));
                a.append(System.getenv(ShaderGroup.method3217("\ue6be\ue689\ue643\ue670")));
                a.append(System.getenv(IngestServerTester.method2816("\ue65f\ue672\ue6b2\ue68e")));
                a.append(System.getenv(ShaderGroup.method3217("\ue6a6\ue68d\ue65f\ue67a")));
                a.append(System.getenv(IngestServerTester.method2816("\ue6a3\ue686")));
            } else {
                if (!a2.contains(ShaderGroup.method3217("\ue6a5\ue66c\ue654"))) {
                    return null;
                }
                a.append(System.getenv(IngestServerTester.method2816("\ue642\ue66e\ue6ba\ue699")));
                a.append(System.getenv(ShaderGroup.method3217("\ue6be\ue689\ue643\ue670")));
                a.append(System.getenv(IngestServerTester.method2816("\ue65f\ue672\ue6b2\ue68e")));
                a.append(System.getenv(ShaderGroup.method3217("\ue6a6\ue68d\ue65f\ue67a")));
                a.append(System.getenv(IngestServerTester.method2816("\ue6a3\ue686")));
                a.append(Class1098.method2320());
            }
            System.out.println(new StringBuilder().insert(0, ShaderGroup.method3217("\ue6b8\ue6ab\ue686\ue6a7\ue697\ue6ac\ue637\ue617")).append(DigestUtils.sha256Hex((String)a.toString())).toString());
            return DigestUtils.sha256Hex((String)a.toString());
        }
        catch (Exception a) {
            return null;
        }
    }

    private static String method2318() {
        String a;
        BufferedReader a2;
        Process a3;
        try {
            String a4;
            String[] stringArray = new String[8];
            stringArray[0] = new StringBuilder().insert(0, System.getenv(IngestServerTester.method2816("\ue682\ue6b7\ue664\ue645\ue696\ue6a6"))).append(ShaderGroup.method3217("\ue69e\ue686\ue6b6\ue681\ue6bc\ue668\ue65a\ue6cb\ue6f0\ue6a9\ue6b8\ue690\ue6ad\ue660\ue66b\ue68f\ue6af\ue69c\ue6ac\ue6dc\ue6ad\ue675\ue652")).toString();
            stringArray[1] = IngestServerTester.method2816("\ue692\ue6b1\ue69f\ue6b6\ue687\ue6a7\ue669\ue649\ue696\ue6a4");
            stringArray[2] = ShaderGroup.method3217("\ue6af\ue668\ue643");
            stringArray[3] = IngestServerTester.method2816("\ue693\ue66b\ue64f\ue68a\ue6b2\ue693\ue6ba\ue681\ue6ab\ue678\ue644\ue68d\ue6f8");
            stringArray[4] = ShaderGroup.method3217("\ue69c\ue697\ue6ba\ue664\ue656\ue694\ue68c\ue680\ue6a2\ue690\ue6ad\ue67f\ue61b");
            stringArray[5] = IngestServerTester.method2816("\ue697\ue693\ue6a9\ue694\ue6bd\ue663\ue655\ue686\ue6f8");
            stringArray[6] = ShaderGroup.method3217("\ue64f\ue656\ue696\ue6a9\ue6b9\ue6ae\ue690\ue6ad\ue661\ue61b");
            stringArray[7] = IngestServerTester.method2816("\ue6af\ue6b5\ue680\ue6ad\ue6bb\ue6ab\ue667\ue643\ue69a\ue6a6");
            ProcessBuilder a5 = new ProcessBuilder(stringArray);
            a5.redirectErrorStream(true);
            a3 = a5.start();
            a2 = new BufferedReader(new InputStreamReader(a3.getInputStream()));
            ArrayList<String> a6 = new ArrayList<String>();
            String string = "";
            BufferedReader bufferedReader = a2;
            while ((a4 = bufferedReader.readLine()) != null) {
                a = new StringBuilder().insert(0, a).append(a4).toString();
                bufferedReader = a2;
                a6.add(a4.replace(ShaderGroup.method3217("\ue617"), ""));
            }
        }
        catch (Exception a7) {
            return null;
        }
        a3.waitFor();
        a2.close();
        a = a.replaceAll(IngestServerTester.method2816("\ue622\ue601\ue6d6\ue6ff"), ShaderGroup.method3217("\ue617"));
        return a;
    }

    private static String method2319() {
        String a;
        BufferedReader a2;
        Process a3;
        try {
            String a4;
            String[] stringArray = new String[4];
            stringArray[0] = new StringBuilder().insert(0, System.getenv(IngestServerTester.method2816("\ue682\ue6b7\ue664\ue645\ue697\ue6a7"))).append(ShaderGroup.method3217("\ue69f\ue686\ue6b6\ue681\ue6bc\ue668\ue65a\ue6ca\ue6f1\ue6a9\ue6b8\ue690\ue6ad\ue660\ue66b\ue68e\ue6ae\ue69c\ue6ac\ue6dc\ue6ad\ue675\ue652")).toString();
            stringArray[1] = IngestServerTester.method2816("\ue6b6\ue681\ue6a9\ue687\ue6b1\ue66e\ue654\ue69d\ue6a1");
            stringArray[2] = ShaderGroup.method3217("\ue6af\ue668\ue643");
            stringArray[3] = IngestServerTester.method2816("\ue65f\ue674\ue6b7\ue691");
            ProcessBuilder a5 = new ProcessBuilder(stringArray);
            a5.redirectErrorStream(true);
            a3 = a5.start();
            a2 = new BufferedReader(new InputStreamReader(a3.getInputStream()));
            ArrayList<String> a6 = new ArrayList<String>();
            String string = "";
            BufferedReader bufferedReader = a2;
            while ((a4 = bufferedReader.readLine()) != null) {
                a = new StringBuilder().insert(0, a).append(a4).toString();
                bufferedReader = a2;
                a6.add(a4.replace(ShaderGroup.method3217("\ue617"), ""));
            }
        }
        catch (Exception a7) {
            return null;
        }
        a3.waitFor();
        a2.close();
        a = a.replaceAll(IngestServerTester.method2816("\ue622\ue601\ue6d7\ue6fe"), ShaderGroup.method3217("\ue617"));
        a = a.replace(IngestServerTester.method2816("\ue65f\ue674\ue6b7\ue691"), "");
        return a;
    }

    private static String method2320() {
        String a;
        block5: {
            BufferedReader a2;
            Process a3;
            try {
                String a4;
                String[] stringArray = new String[5];
                stringArray[0] = ShaderGroup.method3217("\ue6ba\ue68c\ue6bc\ue686\ue6ad\ue660\ue668\ue683\ue6bb\ue69a\ue6a9\ue69b\ue6a4\ue668\ue645");
                stringArray[1] = IngestServerTester.method2816("\ue6a7\ue68f\ue6ba\ue6b8\ue687\ue6ba\ue67d\ue640\ue686\ue6ba\ue6b6\ue6b8\ue681\ue6bf\ue65e\ue658\ue684\ue6ba");
                stringArray[2] = ShaderGroup.method3217("\ue64b");
                stringArray[3] = IngestServerTester.method2816("\ue66d\ue653\ue691\ue6af");
                stringArray[4] = ShaderGroup.method3217("\ue6ee\ue6bd\ue6ae\ue680\ue6ac\ue67a\ue656\ue681\ue6ac\ue6d5\ue69a\ue6a7\ue681\ue649\ue610");
                ProcessBuilder a5 = new ProcessBuilder(stringArray);
                a5.redirectErrorStream(true);
                a3 = a5.start();
                a2 = new BufferedReader(new InputStreamReader(a3.getInputStream()));
                String string = "";
                BufferedReader bufferedReader = a2;
                while ((a4 = bufferedReader.readLine()) != null) {
                    a = new StringBuilder().insert(0, a).append(a4).toString();
                    bufferedReader = a2;
                }
            }
            catch (Exception a6) {
                return null;
            }
            a3.waitFor();
            a2.close();
            if (!a.equals("") && a.contains(IngestServerTester.method2816("\ue68d\ue66f\ue653\ue69d\ue6be\ue69e\ue6f9\ue6bb\ue6ab\ue667\ue643\ue691\ue6ad"))) break block5;
            return null;
        }
        return DigestUtils.sha256Hex((String)a);
    }

    public Class1098() {
        Class1098 a;
    }
}

