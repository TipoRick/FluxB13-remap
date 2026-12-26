/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

import net.minecraft.network.play.server.S2BPacketChangeGameState;
import net.minecraft.profiler.Profiler;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.WorldServer;
import net.minecraft.world.storage.ISaveHandler;
import net.minecraft.world.storage.WorldInfo;
import today.flux.misc.Class2283;
import today.flux.utility.SystemInfo;

public class Class2379
extends WorldServer {
    private MinecraftServer minecraftServer;

    public void method2893() {
        Class2379 a;
        if (!SystemInfo.method2607()) {
            a.method2895();
        }
        super.setInitialSpawnLocation();
    }

    /*
     * WARNING - void declaration
     */
    public Class2379(MinecraftServer minecraftServer, ISaveHandler iSaveHandler, WorldInfo worldInfo, int n, Profiler profiler) {
        super((MinecraftServer)a5, (ISaveHandler)a4, (WorldInfo)a3, (int)a2, (Profiler)a);
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        Class2379 a6;
        a6.minecraftServer = minecraftServer;
    }

    public void method2894() {
        Class2379 a;
        super.flush();
        if (!SystemInfo.method2614()) {
            a.method2896();
        }
        if (SystemInfo.flag5) {
            SystemInfo.flag5 = false;
            Class2283.method2797(SystemInfo.method2585(), a);
        }
    }

    private void method2895() {
        Class2379 a;
        if (a.worldInfo.isThundering() || a.worldInfo.isRaining()) {
            Class2379 class2379 = a;
            Class2379 class23792 = a;
            Class2379 class23793 = a;
            a.worldInfo.setSpawnY(0);
            class23793.worldInfo.setDifficultyLocked(false);
            class23793.setThunderStrength(0.0f);
            class23793.worldInfo.setBorderWarningTime(0);
            class23792.worldInfo.setThundering(false);
            class2379.setRainStrength(0.0f);
            class23792.minecraftServer.ap().sendPacketToAllPlayers(new S2BPacketChangeGameState(2, 0.0f));
            class2379.minecraftServer.ap().sendPacketToAllPlayers(new S2BPacketChangeGameState(7, 0.0f));
            class2379.minecraftServer.ap().sendPacketToAllPlayers(new S2BPacketChangeGameState(8, 0.0f));
        }
    }

    private void method2896() {
        Class2379 a;
        if (a.worldInfo.getGameType().getID() == 1) {
            long a2 = a.getWorldTime();
            long a3 = a2 % 24000L;
            if (SystemInfo.method2499()) {
                if (a3 <= 1000L) {
                    a.setWorldTime(a2 - a3 + 1001L);
                }
                if (a3 >= 11000L) {
                    a.setWorldTime(a2 - a3 + 24001L);
                }
            }
            if (SystemInfo.method2558()) {
                if (a3 <= 14000L) {
                    a.setWorldTime(a2 - a3 + 14001L);
                }
                if (a3 >= 22000L) {
                    a.setWorldTime(a2 - a3 + 24000L + 14001L);
                }
            }
        }
    }
}

