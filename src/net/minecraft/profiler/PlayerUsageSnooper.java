/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 */
package net.minecraft.profiler;

import com.google.common.collect.Maps;
import java.lang.management.ManagementFactory;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import java.util.UUID;
import net.minecraft.profiler.IPlayerUsage;
import net.minecraft.profiler.PlayerUsageSnooper$1;

public class PlayerUsageSnooper {
    private final Timer threadTrigger;
    private final Object syncLock;
    private final Map field_152773_a;
    private final URL serverUrl;
    private boolean isRunning;
    private final Map field_152774_b = Maps.newHashMap();
    private final String uniqueID;
    private final long minecraftStartTimeMilis;
    private int selfCounter;
    private final IPlayerUsage playerStatsCollector;

    public void startSnooper() {
        PlayerUsageSnooper a;
        if (!a.isRunning) {
            PlayerUsageSnooper playerUsageSnooper = a;
            playerUsageSnooper.isRunning = true;
            playerUsageSnooper.stopSnooper();
            playerUsageSnooper.threadTrigger.schedule((TimerTask)new PlayerUsageSnooper$1(a), 0L, 900000L);
        }
    }

    public static Object access$100(PlayerUsageSnooper a) {
        return a.syncLock;
    }

    public void func_152766_h() {
        PlayerUsageSnooper a;
        PlayerUsageSnooper playerUsageSnooper = a;
        PlayerUsageSnooper playerUsageSnooper2 = a;
        playerUsageSnooper2.addClientStat("memory_total", Runtime.getRuntime().totalMemory());
        playerUsageSnooper2.addClientStat("memory_max", Runtime.getRuntime().maxMemory());
        playerUsageSnooper.addClientStat("memory_free", Runtime.getRuntime().freeMemory());
        playerUsageSnooper.addClientStat("cpu_cores", Runtime.getRuntime().availableProcessors());
        playerUsageSnooper.playerStatsCollector.addServerTypeToSnooper(a);
    }

    public long getMinecraftStartTimeMillis() {
        PlayerUsageSnooper a;
        return a.minecraftStartTimeMilis;
    }

    public PlayerUsageSnooper(String a, IPlayerUsage a2, long a3) {
        PlayerUsageSnooper a4;
        a4.field_152773_a = Maps.newHashMap();
        a4.uniqueID = UUID.randomUUID().toString();
        PlayerUsageSnooper playerUsageSnooper = a4;
        a4.threadTrigger = new Timer("Snooper Timer", true);
        PlayerUsageSnooper playerUsageSnooper2 = a4;
        a4.syncLock = new Object();
        try {
            a4.serverUrl = new URL(new StringBuilder().insert(0, "http://snoop.minecraft.net/").append(a).append("?version=").append(2).toString());
        }
        catch (MalformedURLException a5) {
            throw new IllegalArgumentException();
        }
        a4.playerStatsCollector = a2;
        a4.minecraftStartTimeMilis = a3;
    }

    public void addJvmArgsToSnooper() {
        PlayerUsageSnooper a;
        a.threadTrigger.cancel();
    }

    public static String access$500(PlayerUsageSnooper a) {
        return a.uniqueID;
    }

    public static Map access$200(PlayerUsageSnooper a) {
        return a.field_152774_b;
    }

    public static URL access$600(PlayerUsageSnooper a) {
        return a.serverUrl;
    }

    public static int access$300(PlayerUsageSnooper a) {
        int n = a.selfCounter;
        a.selfCounter = n + 1;
        return n;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void addClientStat(String a, Object a2) {
        PlayerUsageSnooper a3;
        Object object = a3.syncLock;
        synchronized (object) {
            a3.field_152774_b.put(a, a2);
            return;
        }
    }

    public static IPlayerUsage access$000(PlayerUsageSnooper a) {
        return a.playerStatsCollector;
    }

    private void addMemoryStatsToSnooper() {
        PlayerUsageSnooper a;
        List<String> a2 = ManagementFactory.getRuntimeMXBean().getInputArguments();
        int a3 = 0;
        for (String a4 : a2) {
            if (!a4.startsWith("-X")) continue;
            StringBuilder stringBuilder = new StringBuilder().append("jvm_arg[").append(a3);
            ++a3;
            a.addStatToSnooper(stringBuilder.append("]").toString(), a4);
        }
        a.addStatToSnooper("jvm_args", a3);
    }

    public static Map access$400(PlayerUsageSnooper a) {
        return a.field_152773_a;
    }

    public static String method2132(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = (3 ^ 5) << 3 ^ 3;
        int cfr_ignored_0 = 5 << 4 ^ 3 << 1;
        int n4 = n2;
        int n5 = (3 ^ 5) << 4 ^ 5;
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

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void addStatToSnooper(String a, Object a2) {
        PlayerUsageSnooper a3;
        Object object = a3.syncLock;
        synchronized (object) {
            a3.field_152773_a.put(a, a2);
            return;
        }
    }

    public boolean isSnooperRunning() {
        PlayerUsageSnooper a;
        return a.isRunning;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public Map getCurrentStats() {
        PlayerUsageSnooper a;
        LinkedHashMap a2 = Maps.newLinkedHashMap();
        Object object = a.syncLock;
        synchronized (object) {
            Map.Entry a3;
            Iterator iterator;
            PlayerUsageSnooper playerUsageSnooper = a;
            playerUsageSnooper.func_152766_h();
            Iterator iterator2 = iterator = playerUsageSnooper.field_152774_b.entrySet().iterator();
            while (iterator2.hasNext()) {
                Map.Entry entry = iterator.next();
                iterator2 = iterator;
                a2.put(a3.getKey(), a3.getValue().toString());
            }
            iterator = a.field_152773_a.entrySet().iterator();
            Iterator iterator3 = iterator;
            while (iterator3.hasNext()) {
                a3 = iterator.next();
                iterator3 = iterator;
                a2.put(a3.getKey(), a3.getValue().toString());
            }
            return a2;
        }
    }

    public static int access$308(PlayerUsageSnooper a) {
        return a.selfCounter;
    }

    public String getUniqueID() {
        PlayerUsageSnooper a;
        return a.uniqueID;
    }

    private void stopSnooper() {
        PlayerUsageSnooper a;
        PlayerUsageSnooper playerUsageSnooper = a;
        PlayerUsageSnooper playerUsageSnooper2 = a;
        PlayerUsageSnooper playerUsageSnooper3 = a;
        a.addMemoryStatsToSnooper();
        PlayerUsageSnooper playerUsageSnooper4 = a;
        playerUsageSnooper4.addStatToSnooper("snooper_token", playerUsageSnooper4.uniqueID);
        playerUsageSnooper3.addClientStat("snooper_token", a.uniqueID);
        playerUsageSnooper3.addClientStat("os_name", System.getProperty("os.name"));
        playerUsageSnooper2.addClientStat("os_version", System.getProperty("os.version"));
        playerUsageSnooper2.addClientStat("os_architecture", System.getProperty("os.arch"));
        playerUsageSnooper.addClientStat("java_version", System.getProperty("java.version"));
        playerUsageSnooper.addStatToSnooper("version", "1.8.8");
        playerUsageSnooper.playerStatsCollector.addServerStatsToSnooper(a);
    }
}

