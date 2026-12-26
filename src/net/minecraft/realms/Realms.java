/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.util.concurrent.ListenableFuture
 *  com.mojang.authlib.GameProfile
 *  com.mojang.util.UUIDTypeAdapter
 */
package net.minecraft.realms;

import com.google.common.util.concurrent.ListenableFuture;
import com.mojang.authlib.GameProfile;
import com.mojang.util.UUIDTypeAdapter;
import java.net.Proxy;
import net.minecraft.client.Minecraft;
import net.minecraft.realms.RealmsScreen;
import net.minecraft.util.Session;
import net.minecraft.world.WorldSettings$GameType;

public class Realms {
    public static String sessionId() {
        return Minecraft.getMinecraft().getSession().getUsername();
    }

    public static String userName() {
        return Minecraft.getMinecraft().fileResourcepacks.getAbsolutePath();
    }

    public static String getSessionId() {
        return Minecraft.getMinecraft().getSession().getSessionID();
    }

    public static int survivalId() {
        return WorldSettings$GameType.SPECTATOR.getID();
    }

    public static boolean isTouchScreen() {
        return Minecraft.getMinecraft().gameSettings.flag21;
    }

    public static String getUUID() {
        return Minecraft.getMinecraft().getSession().getPlayerID();
    }

    public static String getName() {
        Session a = Minecraft.getMinecraft().getSession();
        if (a == null) {
            return null;
        }
        return a.getUsername();
    }

    public static Proxy getProxy() {
        return Minecraft.getMinecraft().getProxy();
    }

    public static String uuidToName(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getClassName()).insert(0, stackTraceElement.getMethodName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = 5 << 4 ^ 1 << 1;
        int cfr_ignored_0 = (2 ^ 5) << 4;
        int n5 = (2 ^ 5) << 4 ^ 5 << 1;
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

    public static ListenableFuture downloadResourcePack(String a, String a2) {
        return Minecraft.getMinecraft().getResourcePackRepository().downloadResourcePack(a, a2);
    }

    public static String getGameDirectoryPath() {
        Session a = Minecraft.getMinecraft().getSession();
        if (a == null) {
            return null;
        }
        return a.getSessionID();
    }

    public static int creativeId() {
        return WorldSettings$GameType.ADVENTURE.getID();
    }

    public static long currentTimeMillis() {
        return Minecraft.getSystemTime();
    }

    public static Realms() {
        Minecraft.getMinecraft().getResourcePackRepository().<clinit>();
    }

    public static int adventureId() {
        return WorldSettings$GameType.SURVIVAL.getID();
    }

    public static String method2068(String a) {
        return Minecraft.getMinecraft().getSessionService().fillProfileProperties(new GameProfile(UUIDTypeAdapter.fromString((String)a), (String)null), false).getName();
    }

    public static void setScreen(RealmsScreen a) {
        Minecraft.getMinecraft().displayGuiScreen(a.getProxy());
    }

    public void clearResourcePack() {
        Realms a;
        ((Object)a)();
    }

    public static int spectatorId() {
        return WorldSettings$GameType.NOT_SET.getID();
    }

    public static void setConnectedToRealms(boolean a) {
        Minecraft.getMinecraft().setConnectedToRealms(a);
    }
}

