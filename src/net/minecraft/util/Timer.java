/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.util;

import net.minecraft.client.Minecraft;
import net.minecraft.util.MathHelper;

public class Timer {
    public float ticksPerSecond;
    private double lastHRTime;
    private long lastSyncSysClock;
    private long lastSyncHRClock;
    private long field_74285_i;
    public float renderPartialTicks;
    public float timerSpeed;
    public float elapsedPartialTicks;
    private double timeSyncAdjustment;
    public int elapsedTicks;

    public static String method3074(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = 2 << 3;
        int cfr_ignored_0 = 4 << 4 ^ (2 << 2 ^ 1);
        int n4 = n2;
        int n5 = 3;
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

    public Timer(float a) {
        Timer a2;
        Timer timer = a2;
        Timer timer2 = a2;
        a2.renderPartialTicks = 1.0f;
        timer2.lastHRTime = 1.0;
        timer.ticksPerSecond = a;
        timer2.lastSyncHRClock = Minecraft.getSystemTime();
        timer.field_74285_i = System.nanoTime() / 1000000L;
    }

    public void updateTimer() {
        double a;
        Timer a2;
        long a3;
        block4: {
            Timer timer;
            block3: {
                block2: {
                    a3 = Minecraft.getSystemTime();
                    long a4 = a3 - a2.lastSyncHRClock;
                    long a5 = System.nanoTime() / 1000000L;
                    a = (double)a5 / 1000.0;
                    if (a4 > 1000L || a4 < 0L) break block2;
                    Timer timer2 = a2;
                    timer2.lastSyncSysClock += a4;
                    if (timer2.lastSyncSysClock > 1000L) {
                        long a6 = a5 - a2.field_74285_i;
                        Timer timer3 = a2;
                        double a7 = (double)timer3.lastSyncSysClock / (double)a6;
                        timer3.lastHRTime += (a7 - a2.lastHRTime) * (double)0.2f;
                        timer3.field_74285_i = a5;
                        timer3.lastSyncSysClock = 0L;
                    }
                    if (a2.lastSyncSysClock >= 0L) break block3;
                    timer = a2;
                    a2.field_74285_i = a5;
                    break block4;
                }
                a2.timeSyncAdjustment = a;
            }
            timer = a2;
        }
        timer.lastSyncHRClock = a3;
        double a8 = (a - a2.timeSyncAdjustment) * a2.lastHRTime;
        Timer timer = a2;
        a2.timeSyncAdjustment = a;
        a8 = MathHelper.func_181160_c(a8, 0.0, 1.0);
        timer.timerSpeed = (float)((double)a2.timerSpeed + a8 * (double)a2.renderPartialTicks * (double)a2.ticksPerSecond);
        timer.elapsedTicks = (int)timer.timerSpeed;
        timer.timerSpeed -= (float)a2.elapsedTicks;
        if (timer.elapsedTicks > 10) {
            a2.elapsedTicks = 10;
        }
        a2.elapsedPartialTicks = a2.timerSpeed;
    }
}

