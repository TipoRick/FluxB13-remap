/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Charsets
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Queues
 *  com.google.common.util.concurrent.Futures
 *  com.google.common.util.concurrent.ListenableFuture
 *  com.google.common.util.concurrent.ListenableFutureTask
 *  com.mojang.authlib.GameProfile
 *  com.mojang.authlib.GameProfileRepository
 *  com.mojang.authlib.minecraft.MinecraftSessionService
 *  com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService
 *  io.netty.buffer.ByteBuf
 *  io.netty.buffer.ByteBufOutputStream
 *  io.netty.buffer.Unpooled
 *  io.netty.handler.codec.base64.Base64
 *  org.apache.commons.lang3.Validate
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.minecraft.server;

import com.google.common.base.Charsets;
import com.google.common.collect.Lists;
import com.google.common.collect.Queues;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.ListenableFutureTask;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.GameProfileRepository;
import com.mojang.authlib.minecraft.MinecraftSessionService;
import com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufOutputStream;
import io.netty.buffer.Unpooled;
import io.netty.handler.codec.base64.Base64;
import java.awt.GraphicsEnvironment;
import java.awt.image.BufferedImage;
import java.awt.image.RenderedImage;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.net.Proxy;
import java.security.KeyPair;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Queue;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;
import javax.imageio.ImageIO;
import net.minecraft.client.AnvilConverterException;
import net.minecraft.client.renderer.texture.ITickable;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandResultStats$Type;
import net.minecraft.command.ICommandManager;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.ServerCommandManager;
import net.minecraft.crash.CrashReport;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.network.NetworkSystem;
import net.minecraft.network.ServerStatusResponse;
import net.minecraft.network.ServerStatusResponse$MinecraftProtocolVersionIdentifier;
import net.minecraft.network.ServerStatusResponse$PlayerCountData;
import net.minecraft.network.play.server.S03PacketTimeUpdate;
import net.minecraft.profiler.IPlayerUsage;
import net.minecraft.profiler.PlayerUsageSnooper;
import net.minecraft.profiler.Profiler;
import net.minecraft.server.MinecraftServer$1;
import net.minecraft.server.MinecraftServer$3;
import net.minecraft.server.MinecraftServer$4;
import net.minecraft.server.management.PlayerProfileCache;
import net.minecraft.server.management.ServerConfigurationManager;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.IThreadListener;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ReportedException;
import net.minecraft.util.Util;
import net.minecraft.util.Vec3;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.World;
import net.minecraft.world.WorldManager;
import net.minecraft.world.WorldServer;
import net.minecraft.world.WorldServerMulti;
import net.minecraft.world.WorldSettings;
import net.minecraft.world.WorldSettings$GameType;
import net.minecraft.world.WorldType;
import net.minecraft.world.chunk.storage.AnvilSaveConverter;
import net.minecraft.world.demo.DemoWorldServer;
import net.minecraft.world.storage.ISaveFormat;
import net.minecraft.world.storage.ISaveHandler;
import net.minecraft.world.storage.WorldInfo;
import org.apache.commons.lang3.Validate;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public abstract class MinecraftServer
implements Runnable,
ICommandSender,
IThreadListener,
IPlayerUsage {
    private final NetworkSystem q;
    private boolean w;
    private boolean x;
    private String f;
    private boolean z;
    private static final Logger k;
    private boolean A;
    private final PlayerProfileCache Z;
    private final ISaveFormat m;
    private int u;
    private final GameProfileRepository Y;
    public final Profiler c;
    private boolean B;
    public final Queue j;
    private String E;
    private final List p;
    public String I;
    private final File a;
    public int y;
    private boolean C;
    private boolean D;
    private int g;
    private String J;
    private Thread aa;
    private String K;
    private final PlayerUsageSnooper n;
    private boolean L;
    private boolean M;
    private boolean N;
    public final Proxy e;
    private final Random s;
    public static final File o;
    private final YggdrasilAuthenticationService V;
    private boolean Q;
    private boolean T;
    private static MinecraftServer l;
    public WorldServer[] d;
    private final ServerStatusResponse r;
    public final ICommandManager b;
    private ServerConfigurationManager v;
    private long R;
    private long X;
    private String O;
    private long ab;
    private String P;
    private String S;
    public final long[] h;
    private KeyPair H;
    private int F;
    private final MinecraftSessionService W;
    private boolean U;
    private int G;
    public long[][] i;

    public abstract boolean i();

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void k() {
        MinecraftServer a;
        block31: {
            if (!a.aB()) {
                a.a((CrashReport)null);
                break block31;
            }
            MinecraftServer minecraftServer = a;
            MinecraftServer minecraftServer2 = minecraftServer;
            a.ab = MinecraftServer.az();
            long a2 = 0L;
            a.r.setServerDescription(new ChatComponentText(a.J));
            minecraftServer.r.setProtocolVersionInfo(new ServerStatusResponse$MinecraftProtocolVersionIdentifier("1.8.8", 47));
            minecraftServer.a(minecraftServer.r);
            while (minecraftServer2.Q) {
                long a3 = MinecraftServer.az();
                long a4 = a3 - a.ab;
                if (a4 > 2000L && a.ab - a.R >= 15000L) {
                    Object[] objectArray = new Object[2];
                    objectArray[0] = a4;
                    objectArray[1] = a4 / 50L;
                    k.warn("Can't keep up! Did the system time change, or is the server overloaded? Running {}ms behind, skipping {} tick(s)", objectArray);
                    a4 = 2000L;
                    a.R = a.ab;
                }
                if (a4 < 0L) {
                    k.warn("Time ran backwards! Did the system time change?");
                    a4 = 0L;
                }
                a2 += a4;
                a.ab = a3;
                if (a.d[0].canSpawnNPCs()) {
                    a.x();
                    a2 = 0L;
                } else {
                    long l = a2;
                    while (l > 50L) {
                        l = a2 - 50L;
                        a.x();
                    }
                }
                Thread.sleep(Math.max(1L, 50L - a2));
                minecraftServer2 = a;
                a.x = true;
            }
        }
        try {
            a.N = true;
            a.D();
            return;
        }
        catch (Throwable a5) {
            k.error("Exception stopping the server", a5);
            return;
        }
        finally {
            a.t();
        }
        catch (Throwable a6) {
            try {
                MinecraftServer minecraftServer;
                k.error("Encountered an unexpected exception", a6);
                CrashReport a7 = null;
                MinecraftServer minecraftServer3 = a;
                a7 = a6 instanceof ReportedException ? minecraftServer3.b(((ReportedException)a6).getCrashReport()) : minecraftServer3.b(new CrashReport("Exception in server tick loop", a6));
                File a8 = new File(new File(a.y(), "crash-reports"), new StringBuilder().insert(0, "crash-").append(new SimpleDateFormat("yyyy-MM-dd_HH.mm.ss").format(new Date())).append("-server.txt").toString());
                if (a7.saveToFile(a8)) {
                    k.error(new StringBuilder().insert(0, "This crash report has been saved to: ").append(a8.getAbsolutePath()).toString());
                    minecraftServer = a;
                } else {
                    k.error("We were unable to save this crash report to disk.");
                    minecraftServer = a;
                }
                minecraftServer.a(a7);
            }
            catch (Throwable throwable) {
                Throwable throwable2;
                try {
                    a.N = true;
                    a.D();
                    throwable2 = throwable;
                    a.t();
                    throw throwable2;
                }
                catch (Throwable a9) {
                    k.error("Exception stopping the server", a9);
                    throwable2 = throwable;
                    throw throwable2;
                }
                finally {
                    a.t();
                }
            }
            try {
                a.N = true;
                a.D();
                return;
            }
            catch (Throwable a10) {
                k.error("Exception stopping the server", a10);
                return;
            }
            finally {
                a.t();
            }
        }
    }

    public void a(boolean a) {
        a.D = a;
    }

    public void b(boolean a) {
        a.C = a;
    }

    public void a(String a) {
        a.J = a;
    }

    public int p() {
        return 256;
    }

    public void c(int a) {
        a.g = a;
    }

    public void c(boolean a) {
        MinecraftServer a2;
        if (!a2.U) {
            int n;
            WorldServer[] worldServerArray = a2.d;
            int n2 = a2.d.length;
            int n3 = n = 0;
            while (n3 < n2) {
                WorldServer a3 = worldServerArray[n];
                if (a3 != null) {
                    if (!a) {
                        k.info(new StringBuilder().insert(0, "Saving chunks for level '").append(a3.getWorldInfo().getGeneratorOptions()).append("'/").append(a3.provider.getDimensionName()).toString());
                    }
                    try {
                        a3.saveAllChunks(true, null);
                    }
                    catch (AnvilConverterException a4) {
                        k.warn(a4.getMessage());
                    }
                }
                n3 = ++n;
            }
        }
    }

    public boolean l() {
        MinecraftServer a;
        if (Thread.currentThread() == a.aa) {
            return true;
        }
        return false;
    }

    public String j() {
        MinecraftServer a;
        return a.S;
    }

    public void s() {
        a.T = true;
    }

    public void a(IChatComponent a) {
        k.info(a.getFormattedText());
    }

    public abstract boolean o();

    public void a(String a, ISaveHandler a2) {
        File a3 = new File(a2.getWorldDirectory(), "resources.zip");
        if (a3.isFile()) {
            MinecraftServer a4;
            a4.a_("level://" + a + "/" + a3.getName(), "");
        }
    }

    public void a(CommandResultStats$Type a, int a2) {
    }

    public KeyPair Q() {
        MinecraftServer a;
        return a.H;
    }

    public void t() {
    }

    public int I() {
        MinecraftServer a;
        return a.g;
    }

    public void a(EnumDifficulty a) {
        MinecraftServer a2;
        int a3;
        int n = a3 = 0;
        while (n < a2.d.length) {
            WorldServer a4 = a2.d[a3];
            if (a4 != null) {
                if (a4.getWorldInfo().areCommandsAllowed()) {
                    WorldServer worldServer = a4;
                    worldServer.getWorldInfo().setDifficulty(EnumDifficulty.HARD);
                    worldServer.setAllowedSpawnTypes(true, true);
                } else if (a2.W()) {
                    WorldServer worldServer = a4;
                    worldServer.getWorldInfo().setDifficulty(a);
                    worldServer.setAllowedSpawnTypes(worldServer.getDifficulty() != EnumDifficulty.PEACEFUL, true);
                } else {
                    a4.getWorldInfo().setDifficulty(a);
                    a4.setAllowedSpawnTypes(a2.ah(), a2.z);
                }
            }
            n = ++a3;
        }
    }

    public int J() {
        MinecraftServer a;
        return a.v.getViewDistance();
    }

    public void d(boolean a) {
        a.B = a;
    }

    public void a(ServerConfigurationManager a) {
        a.v = a;
    }

    public abstract boolean q();

    public boolean r() {
        MinecraftServer a;
        return a.M;
    }

    public void w() {
        int a;
        MinecraftServer a2;
        a2.U = true;
        a2.Y().flushCache();
        int n = a = 0;
        while (n < a2.d.length) {
            WorldServer a3 = a2.d[a];
            if (a3 != null) {
                a3.resetUpdateEntityTick();
            }
            n = ++a;
        }
        a2.Y().canLoadWorld(a2.d[0].getSaveHandler().getWorldDirectoryName());
        a2.run();
    }

    public abstract boolean v();

    public abstract WorldSettings$GameType m();

    public boolean C() {
        return MinecraftServer.N().d[0].getGameRules().getBoolean("sendCommandFeedback");
    }

    public boolean O() {
        MinecraftServer a;
        return a.N;
    }

    /*
     * WARNING - void declaration
     */
    public CrashReport b(CrashReport crashReport) {
        MinecraftServer a;
        void a2;
        a2.getCategory().addCrashSectionCallable("Profiler Position", new MinecraftServer$3(a));
        if (this.v != null) {
            a2.getCategory().addCrashSectionCallable("Player Count", new MinecraftServer$4(a));
        }
        return a2;
    }

    public abstract String a(WorldSettings$GameType var1, boolean var2);

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * WARNING - void declaration
     */
    private void a(ServerStatusResponse a) {
        MinecraftServer a2;
        File a3 = a2.d("server-icon.png");
        if (a3.isFile()) {
            ByteBuf a4 = Unpooled.buffer();
            try {
                void a5;
                BufferedImage a6 = ImageIO.read(a3);
                Validate.validState((a6.getWidth() == 64 ? 1 : 0) != 0, (String)"Must be 64 pixels wide", (Object[])new Object[0]);
                Validate.validState((a6.getHeight() == 64 ? 1 : 0) != 0, (String)"Must be 64 pixels high", (Object[])new Object[0]);
                ImageIO.write((RenderedImage)a6, "PNG", (OutputStream)new ByteBufOutputStream(a4));
                ByteBuf byteBuf = Base64.encode((ByteBuf)a4);
                a.setFavicon("data:image/png;base64," + a5.toString(Charsets.UTF_8));
                return;
            }
            catch (Exception a7) {
                k.error("Couldn't load server icon", (Throwable)a7);
                return;
            }
            finally {
                a4.release();
            }
        }
    }

    public MinecraftServer(Proxy a, File a2) {
        MinecraftServer a3;
        MinecraftServer minecraftServer = a3;
        MinecraftServer minecraftServer2 = a3;
        MinecraftServer minecraftServer3 = a3;
        MinecraftServer minecraftServer4 = a3;
        MinecraftServer minecraftServer5 = a3;
        MinecraftServer minecraftServer6 = a3;
        MinecraftServer minecraftServer7 = a3;
        a3.n = new PlayerUsageSnooper("server", a3, MinecraftServer.az());
        minecraftServer7.p = Lists.newArrayList();
        MinecraftServer minecraftServer8 = a3;
        a3.c = new Profiler();
        MinecraftServer minecraftServer9 = a3;
        minecraftServer6.r = new ServerStatusResponse();
        MinecraftServer minecraftServer10 = a3;
        minecraftServer6.s = new Random();
        minecraftServer6.F = -1;
        minecraftServer5.Q = true;
        minecraftServer5.G = 0;
        minecraftServer4.h = new long[100];
        minecraftServer4.E = "";
        minecraftServer3.O = "";
        minecraftServer3.X = 0L;
        minecraftServer3.j = Queues.newArrayDeque();
        a3.ab = MinecraftServer.az();
        a3.e = a;
        l = a3;
        minecraftServer2.a = null;
        minecraftServer2.q = null;
        MinecraftServer minecraftServer11 = a3;
        minecraftServer2.Z = new PlayerProfileCache(a3, a2);
        minecraftServer.b = null;
        minecraftServer.m = null;
        a3.V = new YggdrasilAuthenticationService(a, UUID.randomUUID().toString());
        a3.W = a3.V.createMinecraftSessionService();
        a3.Y = a3.V.createProfileRepository();
    }

    public boolean T() {
        return false;
    }

    public void x() {
        MinecraftServer a;
        long a2 = System.nanoTime();
        MinecraftServer minecraftServer = a;
        ++minecraftServer.u;
        if (minecraftServer.T) {
            a.T = false;
            a.c.profilingEnabled = true;
            a.c.endSection();
        }
        MinecraftServer minecraftServer2 = a;
        minecraftServer2.c.endStartSection("root");
        minecraftServer2.z();
        if (a2 - a.X >= 5000000000L) {
            int a3;
            MinecraftServer minecraftServer3 = a;
            minecraftServer3.X = a2;
            minecraftServer3.r.setPlayerCountData(new ServerStatusResponse$PlayerCountData(a.J(), a.aK()));
            GameProfile[] a4 = new GameProfile[Math.min(minecraftServer3.aK(), 12)];
            int a5 = MathHelper.getRandomIntegerInRange(a.s, 0, a.aK() - a4.length);
            int n = a3 = 0;
            while (n < a4.length) {
                int n2 = a3++;
                a4[n2] = ((EntityPlayerMP)a.v.getPlayerList().get(a5 + n2)).getGameProfile();
                n = a3;
            }
            Collections.shuffle(Arrays.asList(a4));
            a.r.getPlayerCountData().setPlayers(a4);
        }
        if (a.u % 900 == 0) {
            MinecraftServer minecraftServer4 = a;
            a.c.endStartSection("save");
            minecraftServer4.v.<clinit>();
            minecraftServer4.c(true);
            minecraftServer4.c.<clinit>();
        }
        MinecraftServer minecraftServer5 = a;
        minecraftServer5.c.endStartSection("tallying");
        MinecraftServer minecraftServer6 = a;
        minecraftServer5.h[minecraftServer6.u % 100] = System.nanoTime() - a2;
        minecraftServer6.c.<clinit>();
        minecraftServer5.c.endStartSection("snooper");
        if (!minecraftServer5.n.isSnooperRunning()) {
            if (a.u > 100) {
                a.n.startSnooper();
            }
        }
        if (a.u % 6000 == 0) {
            a.n.func_152766_h();
        }
        MinecraftServer minecraftServer7 = a;
        minecraftServer7.c.<clinit>();
        minecraftServer7.c.<clinit>();
    }

    public PlayerProfileCache aF() {
        MinecraftServer a;
        return a.Z;
    }

    public void e(boolean a) {
        a.w = a;
    }

    public IChatComponent f_() {
        MinecraftServer a;
        return new ChatComponentText(a.e_());
    }

    public boolean W() {
        MinecraftServer a;
        if (a.S != null) {
            return true;
        }
        return false;
    }

    public void d(int a) {
        a.G = a;
    }

    public boolean a(int a, String a2) {
        return true;
    }

    @Override
    public void run() {
        a.Q = false;
    }

    public String H() {
        MinecraftServer a;
        return a.O;
    }

    /*
     * WARNING - void declaration
     */
    public void a(PlayerUsageSnooper playerUsageSnooper) {
        MinecraftServer a;
        void a2;
        void v0 = a2;
        v0.addStatToSnooper("whitelist_enabled", false);
        v0.addStatToSnooper("whitelist_count", 0);
        if (this.v != null) {
            void v1 = a2;
            a2.addStatToSnooper("players_current", a.aK());
            v1.addStatToSnooper("players_max", a.J());
            v1.addStatToSnooper("players_seen", a.v.getOppedPlayerNames().length);
        }
        a2.addStatToSnooper("uses_auth", a.w);
        a2.addStatToSnooper("gui_state", a.T() ? "enabled" : "disabled");
        void v2 = a2;
        v2.addStatToSnooper("run_time", (MinecraftServer.az() - a2.getMinecraftStartTimeMillis()) / 60L * 1000L);
        v2.addStatToSnooper("avg_tick_ms", (int)(MathHelper.average(a.h) * 1.0E-6));
        int a3 = 0;
        if (a.d != null) {
            int a4;
            int n = a4 = 0;
            while (n < a.d.length) {
                if (a.d[a4] != null) {
                    WorldServer a5 = a.d[a4];
                    WorldInfo a6 = a5.getWorldInfo();
                    void v4 = a2;
                    a2.addStatToSnooper("world[" + a3 + "][dimension]", a5.provider.getAverageGroundLevel());
                    v4.addStatToSnooper("world[" + a3 + "][mode]", (Object)a6.getGameType());
                    void v5 = a2;
                    a2.addStatToSnooper("world[" + a3 + "][difficulty]", (Object)a5.getDifficulty());
                    void v6 = a2;
                    v4.addStatToSnooper("world[" + a3 + "][hardcore]", a6.areCommandsAllowed());
                    void v7 = a2;
                    v4.addStatToSnooper("world[" + a3 + "][generator_name]", a6.getTerrainType().getWorldTypeName());
                    void v8 = a2;
                    v4.addStatToSnooper("world[" + a3 + "][generator_version]", a6.getTerrainType().getGeneratorVersion());
                    void v9 = a2;
                    v4.addStatToSnooper("world[" + a3 + "][height]", a.g);
                    void v10 = a2;
                    String string = "world[" + a3 + "][chunks_loaded]";
                    ++a3;
                    v4.addStatToSnooper(string, a5.createChunkProvider().getLoadedChunkCount());
                }
                n = ++a4;
            }
        }
        a2.addStatToSnooper("worlds", a3);
    }

    public PlayerUsageSnooper av() {
        MinecraftServer a;
        return a.n;
    }

    public String getServerModName() {
        return "1.8.8";
    }

    public abstract int an();

    public boolean X() {
        return true;
    }

    public boolean ad() {
        MinecraftServer a;
        return a.D;
    }

    public File d(String a) {
        MinecraftServer a2;
        return new File(a2.y(), a);
    }

    public boolean ae() {
        return true;
    }

    public void a(CrashReport a) {
    }

    public abstract boolean af();

    public boolean ag() {
        MinecraftServer a;
        return a.x;
    }

    public synchronized void b(String a) {
        a.f = a;
    }

    public static long az() {
        return System.currentTimeMillis();
    }

    public ISaveFormat Y() {
        MinecraftServer a;
        return a.m;
    }

    public boolean ah() {
        return true;
    }

    public abstract boolean ai();

    public String e_() {
        return "Server";
    }

    public boolean aj() {
        MinecraftServer a;
        return a.A;
    }

    public Proxy ay() {
        MinecraftServer a;
        return a.e;
    }

    public void a(KeyPair a) {
        a.H = a;
    }

    public boolean ak() {
        MinecraftServer a;
        return a.B;
    }

    public static ServerConfigurationManager a(MinecraftServer a) {
        return a.v;
    }

    public int at() {
        return 29999984;
    }

    public void f(String a) {
        a.S = a;
    }

    public BlockPos c() {
        return BlockPos.ORIGIN;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void z() {
        int a;
        MinecraftServer a2;
        MinecraftServer minecraftServer = a2;
        minecraftServer.c.endStartSection("jobs");
        Queue queue = minecraftServer.j;
        synchronized (queue) {
            MinecraftServer minecraftServer2 = a2;
            while (!minecraftServer2.j.isEmpty()) {
                Util.runTask((FutureTask)a2.j.poll(), k);
                minecraftServer2 = a2;
            }
        }
        a2.c.startSection("levels");
        int n = a = 0;
        while (n < a2.d.length) {
            long a3 = System.nanoTime();
            if (a == 0 || a2.al()) {
                MinecraftServer minecraftServer3 = a2;
                WorldServer a4 = minecraftServer3.d[a];
                minecraftServer3.c.endStartSection(a4.getWorldInfo().getGeneratorOptions());
                if (minecraftServer3.u % 20 == 0) {
                    MinecraftServer minecraftServer4 = a2;
                    minecraftServer4.c.endStartSection("timeSync");
                    minecraftServer4.v.sendPacketToAllPlayersInDimension(new S03PacketTimeUpdate(a4.getTotalWorldTime(), a4.getWorldTime(), a4.getGameRules().getBoolean("doDaylightCycle")), a4.provider.getAverageGroundLevel());
                    minecraftServer4.c.<clinit>();
                }
                a2.c.endStartSection("tick");
                try {
                    a4.flush();
                }
                catch (Throwable a5) {
                    CrashReport a6 = CrashReport.makeCrashReport(a5, "Exception ticking world");
                    a4.addWorldInfoToCrashReport(a6);
                    throw new ReportedException(a6);
                }
                try {
                    a4.setDebugWorldSettings();
                }
                catch (Throwable a7) {
                    CrashReport a8 = CrashReport.makeCrashReport(a7, "Exception ticking world entities");
                    a4.addWorldInfoToCrashReport(a8);
                    throw new ReportedException(a8);
                }
                a2.c.<clinit>();
                MinecraftServer minecraftServer5 = a2;
                minecraftServer5.c.endStartSection("tracker");
                a4.getEntityTracker().<clinit>();
                minecraftServer5.c.<clinit>();
                minecraftServer5.c.<clinit>();
            }
            long[] lArray = a2.i[a];
            lArray[a2.u % 100] = System.nanoTime() - a3;
            n = ++a;
        }
        MinecraftServer minecraftServer6 = a2;
        minecraftServer6.c.startSection("connection");
        minecraftServer6.aq().terminateEndpoints();
        minecraftServer6.c.startSection("players");
        minecraftServer6.v.onTick();
        minecraftServer6.c.startSection("tickables");
        int n2 = a = 0;
        while (true) {
            if (n2 >= a2.p.size()) {
                a2.c.<clinit>();
                return;
            }
            ((ITickable)a2.p.get(a++)).tick();
            n2 = a;
        }
    }

    public ServerStatusResponse aG() {
        MinecraftServer a;
        return a.r;
    }

    public MinecraftServer(File a, Proxy a2, File a3) {
        MinecraftServer a4;
        MinecraftServer minecraftServer = a4;
        MinecraftServer minecraftServer2 = a4;
        MinecraftServer minecraftServer3 = a4;
        MinecraftServer minecraftServer4 = a4;
        MinecraftServer minecraftServer5 = a4;
        MinecraftServer minecraftServer6 = a4;
        MinecraftServer minecraftServer7 = a4;
        a4.n = new PlayerUsageSnooper("server", a4, MinecraftServer.az());
        minecraftServer7.p = Lists.newArrayList();
        MinecraftServer minecraftServer8 = a4;
        a4.c = new Profiler();
        MinecraftServer minecraftServer9 = a4;
        minecraftServer6.r = new ServerStatusResponse();
        MinecraftServer minecraftServer10 = a4;
        minecraftServer6.s = new Random();
        minecraftServer6.F = -1;
        minecraftServer5.Q = true;
        minecraftServer5.G = 0;
        minecraftServer4.h = new long[100];
        minecraftServer4.E = "";
        minecraftServer3.O = "";
        minecraftServer3.X = 0L;
        minecraftServer2.j = Queues.newArrayDeque();
        minecraftServer2.ab = MinecraftServer.az();
        a4.e = a2;
        l = a4;
        a4.a = a;
        MinecraftServer minecraftServer11 = a4;
        minecraftServer.q = new NetworkSystem(a4);
        MinecraftServer minecraftServer12 = a4;
        minecraftServer11.Z = new PlayerProfileCache(a4, a3);
        minecraftServer.b = minecraftServer.h();
        MinecraftServer minecraftServer13 = a4;
        minecraftServer.m = new AnvilSaveConverter(a);
        MinecraftServer minecraftServer14 = a4;
        minecraftServer.V = new YggdrasilAuthenticationService(a2, UUID.randomUUID().toString());
        minecraftServer.W = minecraftServer.V.createMinecraftSessionService();
        minecraftServer.Y = minecraftServer.V.createProfileRepository();
    }

    public void A() {
        a.X = 0L;
    }

    public void i(String a) {
        a.P = a;
    }

    /*
     * WARNING - void declaration
     */
    public void b(PlayerUsageSnooper playerUsageSnooper) {
        MinecraftServer a;
        void a2;
        void v0 = a2;
        a2.addClientStat("singleplayer", a.W());
        v0.addClientStat("server_brand", a.V());
        v0.addClientStat("gui_supported", GraphicsEnvironment.isHeadless() ? "headless" : "supported");
        a2.addClientStat("dedicated", a.v());
    }

    /*
     * WARNING - void declaration
     */
    public void B() {
        int a;
        MinecraftServer a2;
        int a3 = 16;
        int a4 = 4;
        int a5 = 192;
        int a6 = 625;
        boolean bl = false;
        MinecraftServer minecraftServer = a2;
        minecraftServer.b("menu.generatingTerrain");
        int a7 = 0;
        k.info(new StringBuilder().insert(0, "Preparing start region for level ").append(a7).toString());
        WorldServer a8 = minecraftServer.d[a7];
        BlockPos a9 = a8.getSpawnPoint();
        long a10 = MinecraftServer.az();
        int n = a = -192;
        while (true) {
            int a11;
            if (n > 192 || !a2.ax()) break;
            int n2 = a11 = -192;
            while (true) {
                void a12;
                if (n2 > 192 || !a2.ax()) break;
                long a13 = MinecraftServer.az();
                if (a13 - a10 > 1000L) {
                    a2.a_("Preparing spawn area", (int)(a12 * 100 / 625));
                    a10 = a13;
                }
                ++a12;
                int n3 = a9.getZ() + a11;
                a8.theChunkProviderServer.provideChunk(a9.getY() + a >> 4, n3 >> 4);
                n2 = a11 += 16;
            }
            n = a += 16;
        }
        a2.au();
    }

    public List a(ICommandSender a, String a2, BlockPos a3) {
        int n;
        MinecraftServer a4;
        ArrayList a5 = Lists.newArrayList();
        if (a2.startsWith("/")) {
            boolean a6 = !(a2 = a2.substring(1)).contains(" ");
            List a7 = a4.b.getTabCompletionOptions(a, a2, a3);
            if (a7 != null) {
                for (String a8 : a7) {
                    if (a6) {
                        a5.add("/" + a8);
                        continue;
                    }
                    a5.add(a8);
                }
            }
            return a5;
        }
        String[] a9 = a2.split(" ", -1);
        String a10 = a9[a9.length - 1];
        String[] stringArray = a4.v.getAvailablePlayerDat();
        int n2 = stringArray.length;
        int n3 = n = 0;
        while (n3 < n2) {
            String a11 = stringArray[n];
            if (CommandBase.doesStringStartWith(a10, a11)) {
                a5.add(a11);
            }
            n3 = ++n;
        }
        return a5;
    }

    public ServerConfigurationManager ap() {
        MinecraftServer a;
        return a.v;
    }

    public ServerCommandManager h() {
        return new ServerCommandManager();
    }

    public GameProfile[] L() {
        MinecraftServer a;
        return a.v.getAllProfiles();
    }

    public boolean al() {
        return true;
    }

    /*
     * WARNING - void declaration
     */
    public void a(String string, String string2, long l, WorldType worldType, String string3) {
        int a;
        void a2;
        WorldSettings a3;
        void a4;
        MinecraftServer a5;
        a5.l((String)a4);
        a5.b("menu.loadingLevel");
        a5.d = new WorldServer[3];
        a5.i = new long[a5.d.length][100];
        MinecraftServer minecraftServer = a5;
        ISaveHandler a6 = minecraftServer.m.getSaveLoader((String)a4, true);
        minecraftServer.a(minecraftServer.S(), a6);
        WorldInfo a7 = a6.loadWorldInfo();
        if (a7 == null) {
            if (a5.aj()) {
                a3 = DemoWorldServer.demoWorldSettings;
            } else {
                void a8;
                void a9;
                void a10;
                a3 = new WorldSettings((long)a10, a5.m(), a5.q(), a5.af(), (WorldType)a9);
                a3.setWorldName((String)a8);
                if (a5.C) {
                    a3.enableBonusChest();
                }
            }
            a7 = new WorldInfo(a3, (String)a2);
        } else {
            a7.setWorldName((String)a2);
            a3 = new WorldSettings(a7);
        }
        int n = a = 0;
        while (n < a5.d.length) {
            MinecraftServer minecraftServer2;
            int a11 = 0;
            if (a == 1) {
                a11 = -1;
            }
            if (a == 2) {
                a11 = 1;
            }
            if (a == 0) {
                MinecraftServer minecraftServer3;
                MinecraftServer minecraftServer4 = a5;
                if (a5.aj()) {
                    minecraftServer4.d[a] = (WorldServer)new DemoWorldServer(a5, a6, a7, a11, a5.c).init();
                    minecraftServer3 = a5;
                } else {
                    minecraftServer4.d[a] = (WorldServer)new WorldServer(a5, a6, a7, a11, a5.c).init();
                    minecraftServer3 = a5;
                }
                minecraftServer3.d[a].createSpawnPosition(a3);
                minecraftServer2 = a5;
            } else {
                MinecraftServer minecraftServer5 = a5;
                a5.d[a] = (WorldServer)new WorldServerMulti(minecraftServer5, a6, a11, minecraftServer5.d[0], a5.c).init();
                minecraftServer2 = a5;
            }
            MinecraftServer minecraftServer6 = a5;
            minecraftServer2.d[a].removeWorldAccess(new WorldManager(minecraftServer6, minecraftServer6.d[a]));
            if (!a5.W()) {
                a5.d[a].getWorldInfo().setGameType(a5.m());
            }
            n = ++a;
        }
        MinecraftServer minecraftServer7 = a5;
        MinecraftServer minecraftServer8 = a5;
        minecraftServer7.v.setPlayerManager(minecraftServer8.d);
        minecraftServer8.a(minecraftServer7.n());
        minecraftServer7.B();
    }

    public void D() {
        MinecraftServer a;
        if (!a.U) {
            if (a.aq() != null) {
                a.aq().<clinit>();
            }
            if (a.v != null) {
                k.info("Saving players");
                MinecraftServer minecraftServer = a;
                minecraftServer.v.<clinit>();
                minecraftServer.v.loadWhiteList();
            }
            if (a.d != null) {
                int a2;
                k.info("Saving worlds");
                a.c(0 != 0);
                int n = a2 = 0;
                while (n < a.d.length) {
                    a.d[a2++].resetUpdateEntityTick();
                    n = a2;
                }
            }
            if (a.n.isSnooperRunning()) {
                a.n.addJvmArgsToSnooper();
            }
        }
    }

    public void aa() {
        MinecraftServer a;
        l = a;
    }

    public int aw() {
        return 16;
    }

    public void au() {
        MinecraftServer a;
        MinecraftServer minecraftServer = a;
        minecraftServer.I = null;
        minecraftServer.y = 0;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * WARNING - void declaration
     */
    public ListenableFuture a(Callable callable) {
        MinecraftServer a;
        void a2;
        Validate.notNull((Object)a2);
        if (!this.l() && !a.O()) {
            ListenableFutureTask a3 = ListenableFutureTask.create((Callable)a2);
            Queue queue = a.j;
            synchronized (queue) {
                a.j.add(a3);
                return a3;
            }
        }
        try {
            return Futures.immediateFuture(a2.call());
        }
        catch (Exception a4) {
            return Futures.immediateFailedCheckedFuture((Exception)a4);
        }
    }

    public void j(String a) {
        k.warn(a);
    }

    public String S() {
        MinecraftServer a;
        return a.P;
    }

    public String U() {
        MinecraftServer a;
        return a.J;
    }

    public void k(String a) {
        a.K = a;
    }

    public String[] K() {
        MinecraftServer a;
        return a.v.getAvailablePlayerDat();
    }

    public abstract EnumDifficulty n();

    public abstract boolean ao();

    public static void aH() {
        k = LogManager.getLogger();
        o = new File("usercache.json");
    }

    public Vec3 d() {
        return new Vec3(0.0, 0.0, 0.0);
    }

    public boolean ar() {
        MinecraftServer a;
        return a.z;
    }

    public void f(boolean a) {
        a.M = a;
    }

    public World e() {
        MinecraftServer a;
        return a.d[0];
    }

    public boolean as() {
        MinecraftServer a;
        if (a.a != null) {
            return true;
        }
        return false;
    }

    public int aA() {
        MinecraftServer a;
        return a.u;
    }

    public Entity a(UUID a) {
        int n;
        MinecraftServer a2;
        WorldServer[] worldServerArray = a2.d;
        int n2 = a2.d.length;
        int n3 = n = 0;
        while (n3 < n2) {
            Entity a3;
            WorldServer a4 = worldServerArray[n];
            if (a4 != null && (a3 = a4.getEntityFromUuid(a)) != null) {
                return a3;
            }
            n3 = ++n;
        }
        return null;
    }

    public void l(String a) {
        MinecraftServer a2;
        if (a2.Y().func_154335_d(a)) {
            k.info("Converting map!");
            MinecraftServer minecraftServer = a2;
            minecraftServer.b("menu.convertingLevel");
            minecraftServer.Y().convertMapFormat(a, new MinecraftServer$1(a2));
        }
    }

    /*
     * WARNING - void declaration
     */
    public void a_(String string, int n) {
        void a;
        void a2;
        MinecraftServer a3;
        MinecraftServer minecraftServer = a3;
        minecraftServer.I = a2;
        minecraftServer.y = n;
        k.info(new StringBuilder().insert(0, (String)a2).append(": ").append((int)a).append("%").toString());
    }

    public WorldServer a(int a) {
        MinecraftServer a2;
        if (a == -1) {
            return a2.d[1];
        }
        if (a == 1) {
            return a2.d[2];
        }
        return a2.d[0];
    }

    public int aI() {
        MinecraftServer a;
        return a.G;
    }

    public int aK() {
        MinecraftServer a;
        return a.v.getEntityViewDistance();
    }

    public String V() {
        return "vanilla";
    }

    public GameProfileRepository aE() {
        MinecraftServer a;
        return a.Y;
    }

    /*
     * WARNING - void declaration
     */
    public void a_(String string, String string2) {
        void a;
        MinecraftServer a2;
        MinecraftServer minecraftServer = a2;
        minecraftServer.E = a;
        minecraftServer.O = string2;
    }

    public static MinecraftServer N() {
        return l;
    }

    public String ab() {
        MinecraftServer a;
        return a.E;
    }

    public boolean ax() {
        MinecraftServer a;
        return a.Q;
    }

    public void g(boolean a) {
        a.z = a;
    }

    public File y() {
        return new File(".");
    }

    public abstract boolean aB() throws IOException;

    public void a(WorldSettings$GameType a) {
        MinecraftServer a2;
        int a3;
        int n = a3 = 0;
        while (n < a2.d.length) {
            WorldServer worldServer = MinecraftServer.N().d[a3];
            worldServer.getWorldInfo().setGameType(a);
            n = ++a3;
        }
    }

    public boolean u_() {
        MinecraftServer a;
        return a.L;
    }

    public void h(boolean a) {
        a.A = a;
    }

    public boolean a(World a, BlockPos a2, EntityPlayer a3) {
        return false;
    }

    public MinecraftSessionService aD() {
        MinecraftServer a;
        return a.W;
    }

    /*
     * WARNING - void declaration
     */
    public ListenableFuture a(Runnable runnable) {
        void a;
        void v0 = a;
        Validate.notNull((Object)v0);
        return this.a(Executors.callable((Runnable)v0));
    }

    public boolean aJ() {
        MinecraftServer a;
        return a.w;
    }

    public Entity f() {
        return null;
    }

    public NetworkSystem aq() {
        MinecraftServer a;
        return a.q;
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

    public synchronized String ac() {
        MinecraftServer a;
        return a.f;
    }

    public static Logger aN() {
        return k;
    }

    public String am() {
        MinecraftServer a;
        return a.K;
    }

    public ICommandManager P() {
        MinecraftServer a;
        return a.b;
    }
}

