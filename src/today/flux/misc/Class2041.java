/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.Gson
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 */
package today.flux.misc;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import net.minecraft.util.Session;
import org.yaml.snakeyaml.emitter.Emitable;
import today.flux.misc.Class96;
import today.flux.utility.Wrapper;

public class Class2041 {
    private static final Gson gson;
    private static final String text;

    /*
     * WARNING - void declaration
     */
    public static void method2681(String a, Emitable a2) {
        String a3 = "http://auth.mcleaks.net/v1/redeem";
        URLConnection a4 = Class2041.method2683("http://auth.mcleaks.net/v1/redeem", new StringBuilder().insert(0, "{\"token\":\"").append(a).append("\"}").toString());
        if (a4 == null) {
            a2.method2179("An error occured! [R1]");
            return;
        }
        Object a5 = Class2041.method2684(a4);
        if (a5 instanceof String) {
            a2.method2179(a5);
            return;
        }
        JsonObject a6 = (JsonObject)a5;
        if (a6.has("mcname") && a6.has("session")) {
            void a7;
            Class96 class96 = new Class96();
            void v0 = a7;
            v0.setText2(a6.get("mcname").getAsString());
            v0.setText(a6.get("session").getAsString());
            a2.method2179(v0);
            return;
        }
        a2.method2179("An error occured! [R2]");
    }

    public static String method2682(String a) {
        Wrapper.mc.setSession(new Session(a, "", "", "mojang"));
        return "\u00a72Logged in.";
    }

    public Class2041() {
        Class2041 a;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static URLConnection method2683(String a, String a2) {
        try {
            DataOutputStream a3;
            URLConnection a4;
            ((HttpURLConnection)(a.toLowerCase().startsWith("https://") ? (a4 = new URL(a).openConnection()) : (a4 = new URL(a).openConnection()))).setConnectTimeout(10000);
            ((HttpURLConnection)a4).setReadTimeout(10000);
            ((HttpURLConnection)a4).setRequestMethod("POST");
            ((HttpURLConnection)a4).setDoOutput(true);
            DataOutputStream dataOutputStream = a3 = new DataOutputStream(((HttpURLConnection)a4).getOutputStream());
            dataOutputStream.write(a2.getBytes("UTF-8"));
            dataOutputStream.flush();
            dataOutputStream.close();
            return a4;
        }
        catch (Exception a5) {
            a5.printStackTrace();
            return null;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static Object method2684(URLConnection a) {
        try {
            String a2;
            BufferedReader a3 = new BufferedReader(new InputStreamReader(a.getInputStream()));
            StringBuilder a4 = new StringBuilder();
            BufferedReader bufferedReader = a3;
            while ((a2 = bufferedReader.readLine()) != null) {
                bufferedReader = a3;
                a4.append(a2);
            }
            a3.close();
            JsonElement a5 = (JsonElement)gson.fromJson(a4.toString(), JsonElement.class);
            System.out.println(a4.toString());
            if (a5.isJsonObject() && a5.getAsJsonObject().has("success")) {
                if (!a5.getAsJsonObject().get("success").getAsBoolean()) {
                    if (a5.getAsJsonObject().has("errorMessage")) {
                        return a5.getAsJsonObject().get("errorMessage").getAsString();
                    }
                    return "An error occured! [G4]";
                }
                if (!a5.getAsJsonObject().has("result")) {
                    return "An error occured! [G3]";
                }
                if (a5.getAsJsonObject().get("result").isJsonObject()) {
                    return a5.getAsJsonObject().get("result").getAsJsonObject();
                }
                return null;
            }
            return "An error occured! [G1]";
        }
        catch (Exception a3) {
            a3.printStackTrace();
            return "An error occured! [G2]";
        }
    }

    static {
        text = "http://auth.mcleaks.net/v1/";
        gson = new Gson();
    }
}

