/*
 * Decompiled with CFR 0.152.
 */
package today.flux.utility;

import java.net.URL;
import org.yaml.snakeyaml.emitter.Emitter$ExpectBlockMappingValue;
import today.flux.Flux;
import today.flux.misc.Class1301;
import today.flux.misc.Class1576;

public class PresetApi {
    private void method3204() {
        PresetApi a;
        PresetApi presetApi = a;
        presetApi.method3205();
        Flux.intValue = presetApi.method3209();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void method3205() {
        try {
            String a = Class1301.method717(new URL("https://api.mc-flux.com/callback/api/preset/list.yml"));
            String[] stringArray = a.split(",");
            int n = stringArray.length;
            for (int i = 0; i < n; ++i) {
                PresetApi a2;
                String a3 = stringArray[i];
                if (a3.equals("") || a3.equals(" ")) continue;
                String a4 = Class1301.method717(new URL(new StringBuilder().insert(0, "https://api.mc-flux.com/callback/api/preset/").append(a3).append(".txt").toString()));
                a2.method3208(a3, a4);
            }
            return;
        }
        catch (Exception a) {
            // empty catch block
        }
    }

    public PresetApi() {
        PresetApi a;
    }

    public static String method3206(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getMethodName()).insert(0, stackTraceElement.getClassName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = 4 << 4 ^ 5 << 1;
        int cfr_ignored_0 = 2 << 3 ^ (3 ^ 5);
        int n5 = (3 ^ 5) << 3 ^ 4;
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

    public void method3207() {
        PresetApi a;
        new Thread(a::method3204).start();
    }

    private void method3208(String a, String a2) {
        int n;
        System.out.println(new StringBuilder().insert(0, "Loading Preset : ").append(a2).toString());
        Class1576 a3 = new Class1576(new StringBuilder().insert(0, "#").append(a).toString());
        String[] stringArray = a2.split("\\r?\\n");
        int n2 = stringArray.length;
        int n3 = n = 0;
        while (n3 < n2) {
            String a4 = stringArray[n];
            if (a4.contains("#")) {
                String string = a4;
                String a5 = string.split("#")[0];
                String string2 = a4;
                a4 = string.replace(a5 + "#", "");
                if (a5.equals("m")) {
                    a3.getList().add(a4);
                }
                if (a5.equals("l")) {
                    a3.getList3().add(a4);
                }
                if (a5.equals("b")) {
                    a3.getMap().put(a4.split(":")[0], Integer.parseInt(a4.split(":")[1]));
                }
                if (a5.equals("s")) {
                    a3.getList2().add(a4);
                }
            }
            n3 = ++n;
        }
        Emitter$ExpectBlockMappingValue.method1416().add(0, a3);
    }

    private int method3209() {
        try {
            String a = Class1301.method717(new URL("https://pastebin.com/raw/gm40ZcRG"));
            return Integer.parseInt(a);
        }
        catch (Exception a) {
            return -1;
        }
    }
}

