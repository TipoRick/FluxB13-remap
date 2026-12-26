/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.util.concurrent.Futures
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.minecraft.server.integrated;

import com.google.common.util.concurrent.Futures;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.Future;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ThreadLanServerPing;
import net.minecraft.command.ServerCommandManager;
import net.minecraft.crash.CrashReport;
import net.minecraft.profiler.PlayerUsageSnooper;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.integrated.IntegratedPlayerList;
import net.minecraft.server.integrated.IntegratedServer$1;
import net.minecraft.server.integrated.IntegratedServer$2;
import net.minecraft.server.integrated.IntegratedServer$3;
import net.minecraft.server.integrated.IntegratedServerCommandManager;
import net.minecraft.util.CryptManager;
import net.minecraft.util.HttpUtil;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.WorldManager;
import net.minecraft.world.WorldServer;
import net.minecraft.world.WorldServerMulti;
import net.minecraft.world.WorldSettings;
import net.minecraft.world.WorldSettings$GameType;
import net.minecraft.world.WorldType;
import net.minecraft.world.demo.DemoWorldServer;
import net.minecraft.world.storage.ISaveHandler;
import net.minecraft.world.storage.WorldInfo;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import today.flux.misc.Class2379;
import today.flux.utility.ReflectionUtil;

public class IntegratedServer
extends MinecraftServer {
    private static final Logger logger;
    private ThreadLanServerPing lanServerPing;
    private boolean isGamePaused;
    private boolean isPublic;
    private final Minecraft mc;
    private final WorldSettings theWorldSettings;

    public void setGameType(WorldSettings$GameType a) {
        IntegratedServer a2;
        a2.ap().setGameType(a);
    }

    public boolean startServer() {
        return true;
    }

    public WorldSettings$GameType getGameType() {
        IntegratedServer a;
        return a.theWorldSettings.getGameType();
    }

    public static void tick() {
        logger = LogManager.getLogger();
    }

    /*
     * WARNING - void declaration
     */
    public IntegratedServer(Minecraft minecraft) {
        void a;
        IntegratedServer a2;
        IntegratedServer integratedServer = a2;
        void v1 = a;
        super(v1.getProxy(), new File(a.fileResourcepacks, o.getName()));
        integratedServer.mc = v1;
        integratedServer.theWorldSettings = null;
    }

    public boolean canStructuresSpawn() {
        return false;
    }

    /*
     * Unable to fully structure code
     */
    public String shareToLAN(WorldSettings$GameType a, boolean a) {
        a = -1;
        try {
            v0 = a = HttpUtil.getSuitableLanPort();
            ** GOTO lbl11
        }
        catch (IOException var4_5) {
            try {
                v0 = a;
lbl11:
                // 2 sources

                if (v0 <= 0) {
                    a = 25564;
                }
                a.aq().addLanEndpoint(null, a);
                IntegratedServer.logger.info(new StringBuilder().insert(0, "Started on ").append(a).toString());
                v1 = a;
                v1.isPublic = true;
                v1.lanServerPing = new ThreadLanServerPing(a.U(), a + "");
                a.lanServerPing.start();
                v1.ap().setGameType(a);
                v1.ap().setWhiteListEnabled(a);
                return a + "";
            }
            catch (IOException a) {
                return null;
            }
        }
    }

    public boolean isHardcore() throws IOException {
        Object a;
        IntegratedServer a2;
        logger.info("Starting integrated minecraft server version 1.8.8");
        IntegratedServer integratedServer = a2;
        IntegratedServer integratedServer2 = a2;
        a2.e(true);
        integratedServer2.g(true);
        integratedServer2.f(true);
        integratedServer.d(true);
        integratedServer.a(true);
        logger.info("Generating keypair");
        integratedServer.a(CryptManager.generateKeyPair());
        if (ReflectionUtil.class70848.method311()) {
            a = ReflectionUtil.method2655(ReflectionUtil.class7088, new Object[0]);
            Object[] objectArray = new Object[1];
            objectArray[0] = a2;
            if (!ReflectionUtil.method2674(a, ReflectionUtil.class70848, objectArray)) {
                return false;
            }
        }
        IntegratedServer integratedServer3 = a2;
        IntegratedServer integratedServer4 = a2;
        integratedServer4.loadAllWorlds(integratedServer3.S(), a2.am(), integratedServer4.theWorldSettings.getSeed(), a2.theWorldSettings.getTerrainType(), a2.theWorldSettings.getWorldName());
        IntegratedServer integratedServer5 = a2;
        integratedServer3.a(a2.j() + " - " + a2.d[0].getWorldInfo().getGeneratorOptions());
        if (ReflectionUtil.class70862.method311()) {
            a = ReflectionUtil.method2655(ReflectionUtil.class7088, new Object[0]);
            if (ReflectionUtil.class70862.method310() == Boolean.TYPE) {
                Object[] objectArray = new Object[1];
                objectArray[0] = a2;
                return ReflectionUtil.method2674(a, ReflectionUtil.class70862, objectArray);
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = a2;
            ReflectionUtil.method2665(a, ReflectionUtil.class70862, objectArray);
        }
        return true;
    }

    public IntegratedServer(Minecraft a, String a2, String a3, WorldSettings a4) {
        IntegratedServer a5;
        IntegratedServer integratedServer = a5;
        IntegratedServer integratedServer2 = a5;
        IntegratedServer integratedServer3 = a5;
        IntegratedServer integratedServer4 = a5;
        IntegratedServer integratedServer5 = a5;
        Minecraft minecraft = a;
        super(new File(a.fileResourcepacks, "saves"), minecraft.getProxy(), new File(a.fileResourcepacks, o.getName()));
        integratedServer5.f(minecraft.getSession().getUsername());
        integratedServer5.i(a2);
        integratedServer4.k(a3);
        integratedServer4.h(a.isJvm64bit());
        integratedServer3.b(a4.isMapFeaturesEnabled());
        integratedServer3.c(256);
        IntegratedServer integratedServer6 = a5;
        integratedServer2.a(new IntegratedPlayerList(a5));
        integratedServer.mc = a;
        integratedServer.theWorldSettings = integratedServer2.aj() ? DemoWorldServer.demoWorldSettings : a4;
        Object[] objectArray = new Object[1];
        objectArray[0] = a5;
        ReflectionUtil.method2660(ReflectionUtil.class70825, objectArray);
    }

    public boolean shouldBroadcastRconToOps() {
        IntegratedServer a;
        return a.theWorldSettings.getHardcoreEnabled();
    }

    public boolean shouldBroadcastConsoleToOps() {
        return false;
    }

    public boolean isDedicatedServer() {
        return Minecraft.getMinecraft().isIntegratedServerRunning();
    }

    public boolean shouldUseNativeTransport() {
        return false;
    }

    @Override
    public boolean isSnooperEnabled() {
        return true;
    }

    public void finalTick(CrashReport a) {
        IntegratedServer a2;
        a2.mc.crashed(a);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void addServerStatsToSnooper(PlayerUsageSnooper playerUsageSnooper) {
        IntegratedServer a;
        void a2;
        void v0 = a2;
        super.a((PlayerUsageSnooper)v0);
        v0.addStatToSnooper("snooper_partner", a.mc.getPlayerUsageSnooper().getUniqueID());
    }

    public boolean getPublic() {
        IntegratedServer a;
        return a.isPublic;
    }

    public void stopServer() {
        IntegratedServer a;
        a.aa();
    }

    public File getDataDirectory() {
        IntegratedServer a;
        return a.mc.fileResourcepacks;
    }

    public ServerCommandManager createNewCommandManager() {
        return new IntegratedServerCommandManager();
    }

    /*
     * WARNING - void declaration
     */
    public void loadAllWorlds(String a, String a2, long a3, WorldType a4, String a5) {
        IntegratedServer a6;
        IntegratedServer integratedServer = a6;
        integratedServer.l(a);
        ISaveHandler a7 = integratedServer.Y().getSaveLoader(a, true);
        WorldInfo a8 = a7.loadWorldInfo();
        if (ReflectionUtil.class310415.method3302()) {
            int a9;
            Integer[] a10;
            WorldServer a11 = a6.aj() ? (WorldServer)new DemoWorldServer(a6, a7, a8, 0, a6.c).init() : (WorldServer)new Class2379(a6, a7, a8, 0, a6.c).init();
            a11.createSpawnPosition(a6.theWorldSettings);
            Integer[] a12 = a10 = (Integer[])ReflectionUtil.method2655(ReflectionUtil.class70846, new Object[0]);
            int a13 = a10.length;
            int n = a9 = 0;
            while (n < a13) {
                void a14;
                int a15 = a12[a9];
                WorldServer worldServer = a15 == 0 ? a11 : (WorldServer)new WorldServerMulti((MinecraftServer)a6, a7, a15, a11, a6.c).init();
                a14.removeWorldAccess(new WorldManager(a6, (WorldServer)a14));
                if (!a6.W()) {
                    a14.getWorldInfo().setGameType(a6.getGameType());
                }
                if (ReflectionUtil.class310430.method3302()) {
                    Object[] objectArray = new Object[1];
                    objectArray[0] = a14;
                    ReflectionUtil.method2671(ReflectionUtil.class21775, objectArray);
                }
                n = ++a9;
            }
            WorldServer[] worldServerArray = new WorldServer[1];
            worldServerArray[0] = a11;
            a6.ap().setPlayerManager(worldServerArray);
            if (a11.getWorldInfo().getDifficulty() == null) {
                IntegratedServer integratedServer2 = a6;
                integratedServer2.setDifficultyForAllWorlds(integratedServer2.mc.gameSettings.difficulty);
            }
        } else {
            int a16;
            a6.d = new WorldServer[3];
            a6.theWorldSettings = new long[a6.d.length][100];
            IntegratedServer integratedServer3 = a6;
            integratedServer3.a(integratedServer3.S(), a7);
            if (a8 == null) {
                a8 = new WorldInfo(a6.theWorldSettings, a2);
            } else {
                a8.setWorldName(a2);
            }
            int n = a16 = 0;
            while (n < a6.d.length) {
                IntegratedServer integratedServer4;
                int a17 = 0;
                if (a16 == 1) {
                    a17 = -1;
                }
                if (a16 == 2) {
                    a17 = 1;
                }
                if (a16 == 0) {
                    IntegratedServer integratedServer5;
                    IntegratedServer integratedServer6 = a6;
                    if (a6.aj()) {
                        integratedServer6.d[a16] = (WorldServer)new DemoWorldServer(a6, a7, a8, a17, a6.c).init();
                        integratedServer5 = a6;
                    } else {
                        integratedServer6.d[a16] = (WorldServer)new Class2379(a6, a7, a8, a17, a6.c).init();
                        integratedServer5 = a6;
                    }
                    integratedServer5.d[a16].createSpawnPosition(a6.theWorldSettings);
                    integratedServer4 = a6;
                } else {
                    IntegratedServer integratedServer7 = a6;
                    a6.d[a16] = (WorldServer)new WorldServerMulti((MinecraftServer)integratedServer7, a7, a17, integratedServer7.d[0], a6.c).init();
                    integratedServer4 = a6;
                }
                IntegratedServer integratedServer8 = a6;
                integratedServer4.d[a16].removeWorldAccess(new WorldManager(integratedServer8, integratedServer8.d[a16++]));
                n = a16;
            }
            IntegratedServer integratedServer9 = a6;
            integratedServer9.ap().setPlayerManager(a6.d);
            if (integratedServer9.d[0].getWorldInfo().getDifficulty() == null) {
                IntegratedServer integratedServer10 = a6;
                integratedServer10.setDifficultyForAllWorlds(integratedServer10.mc.gameSettings.difficulty);
            }
        }
        a6.B();
    }

    public EnumDifficulty getDifficulty() {
        IntegratedServer a;
        if (a.mc.theWorld == null) {
            return a.mc.gameSettings.difficulty;
        }
        return a.mc.theWorld.getWorldInfo().getDifficulty();
    }

    public void setDifficultyForAllWorlds(EnumDifficulty a) {
        IntegratedServer a2;
        IntegratedServer integratedServer = a2;
        super.a(a);
        if (integratedServer.mc.theWorld != null) {
            a2.mc.theWorld.getWorldInfo().setDifficulty(a);
        }
    }

    public void initiateShutdown() {
        IntegratedServer a;
        IntegratedServer integratedServer = a;
        super.D();
        if (integratedServer.lanServerPing != null) {
            a.lanServerPing.interrupt();
            a.lanServerPing = null;
        }
    }

    public void setStaticInstance() {
        IntegratedServer a;
        IntegratedServer integratedServer = a;
        Futures.getUnchecked((Future)integratedServer.a(new IntegratedServer$3(a)));
        super.run();
        if (integratedServer.lanServerPing != null) {
            a.lanServerPing.interrupt();
            a.lanServerPing = null;
        }
    }

    public boolean isCommandBlockEnabled() {
        return true;
    }

    /*
     * Exception decompiling
     */
    static {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * java.lang.IllegalStateException: Invisible function parameters on a non-constructor (or reads of uninitialised local variables).
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.assignSSAIdentifiers(Op02WithProcessedDataAndRefs.java:1631)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.discoverStorageLiveness(Op02WithProcessedDataAndRefs.java:1871)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:461)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    public int getOpPermissionLevel() {
        return 4;
    }

    public CrashReport addServerInfoToCrashReport(CrashReport a) {
        IntegratedServer a2;
        a = super.b(a);
        a.getCategory().addCrashSectionCallable("Type", new IntegratedServer$1(a2));
        a.getCategory().addCrashSectionCallable("Is Modded", new IntegratedServer$2(a2));
        return a;
    }
}

