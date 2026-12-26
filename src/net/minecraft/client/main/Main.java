/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.Gson
 *  com.google.gson.GsonBuilder
 *  com.mojang.authlib.properties.PropertyMap
 *  com.mojang.authlib.properties.PropertyMap$Serializer
 *  joptsimple.ArgumentAcceptingOptionSpec
 *  joptsimple.NonOptionArgumentSpec
 *  joptsimple.OptionParser
 *  joptsimple.OptionSet
 *  joptsimple.OptionSpec
 */
package net.minecraft.client.main;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.mojang.authlib.properties.PropertyMap;
import java.io.File;
import java.net.Authenticator;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.List;
import joptsimple.ArgumentAcceptingOptionSpec;
import joptsimple.NonOptionArgumentSpec;
import joptsimple.OptionParser;
import joptsimple.OptionSet;
import joptsimple.OptionSpec;
import net.minecraft.client.Minecraft;
import net.minecraft.client.main.GameConfiguration;
import net.minecraft.client.main.GameConfiguration$DisplayInformation;
import net.minecraft.client.main.GameConfiguration$FolderInformation;
import net.minecraft.client.main.GameConfiguration$GameInformation;
import net.minecraft.client.main.GameConfiguration$ServerInformation;
import net.minecraft.client.main.GameConfiguration$UserInformation;
import net.minecraft.client.main.Main$1;
import net.minecraft.client.main.Main$2;
import net.minecraft.util.Session;
import today.flux.misc.Class1156;

public class Main {
    /*
     * WARNING - void declaration
     */
    public static void main(String[] a) {
        void a2;
        Object a3;
        void a4;
        OptionSet optionSet;
        Proxy a5;
        OptionSet a6;
        ArgumentAcceptingOptionSpec a7;
        ArgumentAcceptingOptionSpec a8;
        ArgumentAcceptingOptionSpec a9;
        ArgumentAcceptingOptionSpec a10;
        ArgumentAcceptingOptionSpec a11;
        ArgumentAcceptingOptionSpec a12;
        ArgumentAcceptingOptionSpec a13;
        ArgumentAcceptingOptionSpec a14;
        ArgumentAcceptingOptionSpec a15;
        ArgumentAcceptingOptionSpec a16;
        ArgumentAcceptingOptionSpec a17;
        ArgumentAcceptingOptionSpec a18;
        ArgumentAcceptingOptionSpec a19;
        ArgumentAcceptingOptionSpec a20;
        ArgumentAcceptingOptionSpec a21;
        ArgumentAcceptingOptionSpec a22;
        ArgumentAcceptingOptionSpec a23;
        block7: {
            void a24;
            System.setProperty("java.net.preferIPv4Stack", "true");
            OptionParser optionParser = new OptionParser();
            void v0 = a24;
            v0.allowsUnrecognizedOptions();
            v0.accepts("demo");
            a24.accepts("fullscreen");
            a24.accepts("checkGlErrors");
            void v1 = a24;
            a23 = v1.accepts("server").withRequiredArg();
            ArgumentAcceptingOptionSpec argumentAcceptingOptionSpec = v1.accepts("alt").withRequiredArg();
            a22 = a24.accepts("port").withRequiredArg().ofType(Integer.class).defaultsTo((Object)25565, (Object[])new Integer[0]);
            a21 = a24.accepts("gameDir").withRequiredArg().ofType(File.class).defaultsTo((Object)new File("."), (Object[])new File[0]);
            void v2 = a24;
            a20 = v2.accepts("assetsDir").withRequiredArg().ofType(File.class);
            a19 = v2.accepts("resourcePackDir").withRequiredArg().ofType(File.class);
            ArgumentAcceptingOptionSpec a25 = v2.accepts("proxyHost").withRequiredArg();
            ArgumentAcceptingOptionSpec a26 = v2.accepts("proxyPort").withRequiredArg().defaultsTo((Object)"8080", (Object[])new String[0]).ofType(Integer.class);
            void v3 = a24;
            a18 = v3.accepts("proxyUser").withRequiredArg();
            a17 = v3.accepts("proxyPass").withRequiredArg();
            a16 = v3.accepts("username").withRequiredArg().defaultsTo((Object)new StringBuilder().insert(0, "Player").append(Minecraft.getSystemTime() % 1000L).toString(), (Object[])new String[0]);
            void v4 = a24;
            a15 = v4.accepts("uuid").withRequiredArg();
            a14 = v4.accepts("accessToken").withRequiredArg().required();
            a13 = v4.accepts("version").withRequiredArg().required();
            a12 = v4.accepts("width").withRequiredArg().ofType(Integer.class).defaultsTo((Object)854, (Object[])new Integer[0]);
            a11 = a24.accepts("height").withRequiredArg().ofType(Integer.class).defaultsTo((Object)480, (Object[])new Integer[0]);
            a10 = a24.accepts("userProperties").withRequiredArg().defaultsTo((Object)"{}", (Object[])new String[0]);
            a9 = a24.accepts("profileProperties").withRequiredArg().defaultsTo((Object)"{}", (Object[])new String[0]);
            void v5 = a24;
            a8 = v5.accepts("assetIndex").withRequiredArg();
            a7 = v5.accepts("userType").withRequiredArg().defaultsTo((Object)"legacy", (Object[])new String[0]);
            void v6 = a24;
            NonOptionArgumentSpec a27 = v6.nonOptions();
            a6 = v6.parse(a);
            List a28 = a6.valuesOf((OptionSpec)a27);
            if (!a28.isEmpty()) {
                System.out.println(new StringBuilder().insert(0, "Completely ignored arguments: ").append(a28).toString());
            }
            String a29 = (String)a6.valueOf((OptionSpec)a25);
            a5 = Proxy.NO_PROXY;
            if (a29 != null) {
                try {
                    a5 = new Proxy(Proxy.Type.SOCKS, new InetSocketAddress(a29, (int)((Integer)a6.valueOf((OptionSpec)a26))));
                    optionSet = a6;
                    break block7;
                }
                catch (Exception exception) {
                    // empty catch block
                }
            }
            optionSet = a6;
        }
        String a30 = (String)optionSet.valueOf((OptionSpec)a18);
        String a31 = (String)a6.valueOf((OptionSpec)a17);
        if (!a5.equals(Proxy.NO_PROXY) && Main.a(a30) && Main.a(a31)) {
            Authenticator.setDefault(new Main$1(a30, a31));
        }
        int a32 = (Integer)a6.valueOf((OptionSpec)a12);
        int n = (Integer)a6.valueOf((OptionSpec)a11);
        OptionSet optionSet2 = a6;
        boolean a33 = a6.has("fullscreen");
        boolean a34 = optionSet2.has("checkGlErrors");
        boolean a35 = optionSet2.has("demo");
        String a36 = (String)optionSet2.valueOf((OptionSpec)a13);
        Gson a37 = new GsonBuilder().registerTypeAdapter(PropertyMap.class, (Object)new PropertyMap.Serializer()).create();
        PropertyMap a38 = (PropertyMap)a37.fromJson((String)a6.valueOf((OptionSpec)a10), PropertyMap.class);
        PropertyMap a39 = (PropertyMap)a37.fromJson((String)a6.valueOf((OptionSpec)a9), PropertyMap.class);
        File a40 = (File)a6.valueOf((OptionSpec)a21);
        File a41 = a6.has((OptionSpec)a20) ? (File)a6.valueOf((OptionSpec)a20) : new File(a40, "assets/");
        File a42 = a6.has((OptionSpec)a19) ? (File)a6.valueOf((OptionSpec)a19) : new File(a40, "resourcepacks/");
        String a43 = a6.has((OptionSpec)a15) ? (String)a15.value(a6) : (String)a16.value(a6);
        String a44 = a6.has((OptionSpec)a8) ? (String)a8.value(a6) : null;
        String a45 = (String)a6.valueOf((OptionSpec)a23);
        Integer a46 = (Integer)a6.valueOf((OptionSpec)a22);
        Session a47 = new Session((String)a16.value(a6), a43, (String)a14.value(a6), (String)a7.value(a6));
        if (a4 != null && a4.value(a6) != null && ((String)a4.value(a6)).contains(":")) {
            a3 = (String)a4.value(a6);
            a47 = Class1156.method448(((String)a3).split(":")[0], ((String)a3).split(":")[1]);
            if (a47 == null) {
                a47 = new Session((String)a16.value(a6), a43, (String)a14.value(a6), (String)a7.value(a6));
            }
        }
        a3 = new GameConfiguration(new GameConfiguration$UserInformation(a47, a38, a39, a5), new GameConfiguration$DisplayInformation(a32, (int)a2, a33, a34), new GameConfiguration$FolderInformation(a40, a42, a41, a44), new GameConfiguration$GameInformation(a35, a36), new GameConfiguration$ServerInformation(a45, a46));
        Runtime.getRuntime().addShutdownHook(new Main$2("Client Shutdown Thread"));
        Thread.currentThread().setName("Client thread");
        new Minecraft((GameConfiguration)a3).dispatchKeypresses();
    }

    private static boolean a(String a) {
        if (a != null && !a.isEmpty()) {
            return true;
        }
        return false;
    }

    public static String method2001(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = (3 ^ 5) << 4 ^ (2 << 2 ^ 3);
        int cfr_ignored_0 = (3 ^ 5) << 4 ^ 5 << 1;
        int n4 = n2;
        int n5 = (3 ^ 5) << 3 ^ 3;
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

    public Main() {
        Main a;
    }
}

