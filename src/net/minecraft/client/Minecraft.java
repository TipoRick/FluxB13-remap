/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Iterables
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 *  com.google.common.collect.Multimap
 *  com.google.common.collect.Queues
 *  com.google.common.collect.Sets
 *  com.google.common.util.concurrent.Futures
 *  com.google.common.util.concurrent.ListenableFuture
 *  com.google.common.util.concurrent.ListenableFutureTask
 *  com.mojang.authlib.GameProfile
 *  com.mojang.authlib.minecraft.MinecraftSessionService
 *  com.mojang.authlib.properties.Property
 *  com.mojang.authlib.properties.PropertyMap
 *  com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService
 *  org.apache.commons.io.IOUtils
 *  org.apache.commons.lang3.Validate
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.lwjgl.LWJGLException
 *  org.lwjgl.Sys
 *  org.lwjgl.input.Keyboard
 *  org.lwjgl.opengl.ContextCapabilities
 *  org.lwjgl.opengl.Display
 *  org.lwjgl.opengl.DisplayMode
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.opengl.GLContext
 *  org.lwjgl.opengl.OpenGLException
 *  org.lwjgl.opengl.PixelFormat
 *  org.lwjgl.util.glu.GLU
 */
package net.minecraft.client;

import com.google.common.collect.Iterables;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Multimap;
import com.google.common.collect.Queues;
import com.google.common.collect.Sets;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.ListenableFutureTask;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.minecraft.MinecraftSessionService;
import com.mojang.authlib.properties.Property;
import com.mojang.authlib.properties.PropertyMap;
import com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.Proxy;
import java.net.SocketAddress;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;
import javax.imageio.ImageIO;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.client.ClientBrandRetriever;
import net.minecraft.client.LoadingScreenRenderer;
import net.minecraft.client.Minecraft$1;
import net.minecraft.client.Minecraft$11;
import net.minecraft.client.Minecraft$14;
import net.minecraft.client.Minecraft$15;
import net.minecraft.client.Minecraft$16;
import net.minecraft.client.Minecraft$17;
import net.minecraft.client.Minecraft$18;
import net.minecraft.client.Minecraft$2;
import net.minecraft.client.Minecraft$3;
import net.minecraft.client.Minecraft$4;
import net.minecraft.client.Minecraft$5;
import net.minecraft.client.Minecraft$6;
import net.minecraft.client.Minecraft$8;
import net.minecraft.client.Minecraft$9;
import net.minecraft.client.audio.MusicTicker;
import net.minecraft.client.audio.MusicTicker$MusicType;
import net.minecraft.client.audio.SoundHandler;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.GuiControls;
import net.minecraft.client.gui.GuiGameOver;
import net.minecraft.client.gui.GuiIngame;
import net.minecraft.client.gui.GuiIngameMenu;
import net.minecraft.client.gui.GuiMainMenu;
import net.minecraft.client.gui.GuiMemoryErrorScreen;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiYesNo;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.gui.achievement.GuiAchievement;
import net.minecraft.client.gui.stream.GuiStreamUnavailable;
import net.minecraft.client.main.GameConfiguration;
import net.minecraft.client.multiplayer.GuiConnecting;
import net.minecraft.client.multiplayer.PlayerControllerMP;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.network.NetHandlerLoginClient;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.client.particle.EffectRenderer;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import net.minecraft.client.renderer.EntityRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.ItemRenderer;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.chunk.RenderChunk;
import net.minecraft.client.renderer.entity.RenderItem;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.resources.DefaultResourcePack;
import net.minecraft.client.resources.FoliageColorReloadListener;
import net.minecraft.client.resources.GrassColorReloadListener;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.resources.IReloadableResourceManager;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.resources.LanguageManager;
import net.minecraft.client.resources.ResourceIndex;
import net.minecraft.client.resources.ResourcePackRepository;
import net.minecraft.client.resources.ResourcePackRepository$Entry;
import net.minecraft.client.resources.SimpleReloadableResourceManager;
import net.minecraft.client.resources.SkinManager;
import net.minecraft.client.resources.data.AnimationMetadataSection;
import net.minecraft.client.resources.data.AnimationMetadataSectionSerializer;
import net.minecraft.client.resources.data.FontMetadataSection;
import net.minecraft.client.resources.data.FontMetadataSectionSerializer;
import net.minecraft.client.resources.data.IMetadataSerializer;
import net.minecraft.client.resources.data.LanguageMetadataSectionSerializer;
import net.minecraft.client.resources.data.PackMetadataSection;
import net.minecraft.client.resources.data.PackMetadataSectionSerializer;
import net.minecraft.client.resources.data.TextureMetadataSection;
import net.minecraft.client.resources.data.TextureMetadataSectionSerializer;
import net.minecraft.client.resources.model.ModelManager;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.client.settings.GameSettings$Options;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.client.shader.Framebuffer;
import net.minecraft.client.stream.IStream;
import net.minecraft.client.stream.NullStream;
import net.minecraft.client.stream.TwitchStream;
import net.minecraft.crash.CrashReport;
import net.minecraft.crash.CrashReport$7;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLeashKnot;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.boss.BossStatus;
import net.minecraft.entity.item.EntityArmorStand;
import net.minecraft.entity.item.EntityBoat;
import net.minecraft.entity.item.EntityItemFrame;
import net.minecraft.entity.item.EntityMinecart;
import net.minecraft.entity.item.EntityPainting;
import net.minecraft.init.Bootstrap;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.network.EnumConnectionState;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.handshake.client.C00Handshake;
import net.minecraft.network.login.client.C00PacketLoginStart;
import net.minecraft.profiler.IPlayerUsage;
import net.minecraft.profiler.PlayerUsageSnooper;
import net.minecraft.profiler.Profiler;
import net.minecraft.profiler.Profiler$Result;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.integrated.IntegratedServer;
import net.minecraft.stats.AchievementList;
import net.minecraft.stats.StatFileWriter;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.FrameTimer;
import net.minecraft.util.IThreadListener;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MouseHelper;
import net.minecraft.util.MovementInputFromOptions;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.MovingObjectPosition$MovingObjectType;
import net.minecraft.util.ReportedException;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.ScreenShotHelper;
import net.minecraft.util.Session;
import net.minecraft.util.Timer;
import net.minecraft.util.Util;
import net.minecraft.util.Util$EnumOS;
import net.minecraft.world.WorldProviderEnd;
import net.minecraft.world.WorldProviderHell;
import net.minecraft.world.WorldSettings;
import net.minecraft.world.chunk.storage.AnvilSaveConverter;
import net.minecraft.world.gen.structure.StructureStrongholdPieces$3;
import net.minecraft.world.storage.ISaveFormat;
import net.minecraft.world.storage.ISaveHandler;
import net.minecraft.world.storage.WorldInfo;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.Validate;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.LWJGLException;
import org.lwjgl.Sys;
import org.lwjgl.input.Keyboard;
import org.lwjgl.opengl.ContextCapabilities;
import org.lwjgl.opengl.Display;
import org.lwjgl.opengl.DisplayMode;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GLContext;
import org.lwjgl.opengl.OpenGLException;
import org.lwjgl.opengl.PixelFormat;
import org.lwjgl.util.glu.GLU;
import org.yaml.snakeyaml.representer.SafeRepresenter$RepresentEnum;
import today.flux.Flux;
import today.flux.event.LoopEvent;
import today.flux.event.MiddleClickEvent;
import today.flux.misc.Class2557;
import today.flux.misc.Class969;

public class Minecraft
implements IThreadListener,
IPlayerUsage {
    public GuiIngame ingameGUI;
    private final PropertyMap twitchDetails;
    public boolean isRunningOnMac;
    private RenderItem renderItem;
    private ResourcePackRepository mcResourcePackRepository;
    private int displayWidth;
    public PlayerControllerMP playerController;
    private Entity renderViewEntity;
    private final Queue scheduledTasks;
    public boolean fullscreen;
    private NetworkManager myNetworkManager;
    private ResourceLocation locationMojangPng;
    public final File fileResourcepacks;
    public EntityPlayerSP thePlayer;
    private String launchedVersion;
    public volatile boolean enableGLErrorChecking;
    private Timer timer;
    private IntegratedServer theIntegratedServer;
    public boolean hasCrashed;
    private SoundHandler mcSoundHandler;
    private final String serverName;
    private int displayHeight;
    private final boolean field_181541_X;
    private final Proxy proxy;
    public long systemTime;
    private final MinecraftSessionService sessionService;
    public BlockRendererDispatcher blockRenderDispatcher;
    private ServerData currentServerData;
    private String debug;
    private boolean isGamePaused;
    private final IMetadataSerializer metadataSerializer_;
    public int leftClickCounter;
    private ModelManager modelManager;
    public boolean skipRenderWorld;
    public RenderGlobal renderGlobal;
    private TextureMap textureMapBlocks;
    private CrashReport crashReporter;
    private final DefaultResourcePack mcDefaultResourcePack;
    public static final boolean inGameHasFocus;
    public GuiScreen currentScreen;
    private static final List macDisplayModes;
    public long field_181543_z;
    private final File mcDataDir;
    private static int tempDisplayWidth;
    private boolean jvm64bit;
    private PlayerUsageSnooper usageSnooper;
    public long debugCrashKeyPressTime;
    public GuiAchievement guiAchievement;
    public LoadingScreenRenderer loadingScreen;
    private ISaveFormat saveLoader;
    private boolean isDemo;
    private final File fileAssets;
    private long field_175615_aJ;
    public boolean integratedServerIsRunning;
    private static final Logger logger;
    public String debugProfilerName;
    public MovingObjectPosition objectMouseOver;
    public final FrameTimer field_181542_y;
    private boolean running;
    private final boolean field_175613_B;
    public int tempDisplayHeight;
    private ItemRenderer itemRenderer;
    private long debugUpdateTime;
    private TextureManager renderEngine;
    public FontRenderer fontRendererObj;
    private RenderManager renderManager;
    private final PropertyMap field_181038_N;
    private MusicTicker mcMusicTicker;
    private LanguageManager mcLanguageManager;
    private int debugFPS;
    public Entity pointedEntity;
    private final List defaultResourcePacks;
    public EntityRenderer entityRenderer;
    public WorldClient theWorld;
    public MouseHelper mouseHelper;
    public boolean field_175614_C;
    private Session session;
    private Framebuffer framebufferMc;
    public static byte[] memoryReserve;
    public IReloadableResourceManager mcResourceManager;
    public EffectRenderer effectRenderer;
    public int rightClickDelayTimer;
    public long prevFrameTime;
    private SkinManager skinManager;
    private IStream stream;
    public final Profiler mcProfiler;
    private int serverPort;
    private final Thread mcThread;
    private static Minecraft theMinecraft;
    private int joinPlayerCounter;
    private boolean field_175611_D;
    private static final ResourceLocation mojangLogo;
    private boolean renderChunksMany;
    public FontRenderer standardGalacticFontRenderer;
    public GameSettings gameSettings;
    private int fpsCounter;

    /*
     * WARNING - void declaration
     */
    public void method2798(CrashReport crashReport, String string) {
        void a;
        Bootstrap.printToSYSOUT((String)a);
        System.exit(0);
    }

    /*
     * WARNING - void declaration
     */
    public Minecraft(GameConfiguration gameConfiguration) {
        void a;
        Minecraft a2;
        Minecraft minecraft = a2;
        void v1 = a;
        Minecraft minecraft2 = a2;
        void v3 = a;
        Minecraft minecraft3 = a2;
        Minecraft minecraft4 = a2;
        Minecraft minecraft5 = a2;
        Minecraft minecraft6 = a2;
        Minecraft minecraft7 = a2;
        Minecraft minecraft8 = a2;
        Minecraft minecraft9 = a2;
        Minecraft minecraft10 = a2;
        minecraft10.isDemo = true;
        minecraft10.renderChunksMany = false;
        Minecraft minecraft11 = a2;
        minecraft9.timer = new Timer(20.0f);
        Minecraft minecraft12 = a2;
        minecraft11.usageSnooper = new PlayerUsageSnooper("client", a2, MinecraftServer.az());
        minecraft9.field_181543_z = Minecraft.getSystemTime();
        Minecraft minecraft13 = a2;
        minecraft9.field_181542_y = new FrameTimer();
        minecraft9.debugCrashKeyPressTime = System.nanoTime();
        Minecraft minecraft14 = a2;
        minecraft8.mcProfiler = new Profiler();
        minecraft8.field_175615_aJ = -1L;
        Minecraft minecraft15 = a2;
        minecraft8.metadataSerializer_ = new IMetadataSerializer();
        minecraft15.defaultResourcePacks = Lists.newArrayList();
        minecraft7.scheduledTasks = Queues.newArrayDeque();
        minecraft7.debugUpdateTime = 0L;
        minecraft7.mcThread = Thread.currentThread();
        minecraft6.enableGLErrorChecking = true;
        minecraft6.debugProfilerName = "";
        minecraft5.field_175614_C = false;
        minecraft5.hasCrashed = false;
        minecraft4.fullscreen = false;
        minecraft4.isRunningOnMac = true;
        minecraft3.prevFrameTime = Minecraft.getSystemTime();
        minecraft3.systemTime = -1L;
        a2.debug = "root";
        theMinecraft = a2;
        a2.fileResourcepacks = a.folderInfo.assetsDir;
        a2.mcDataDir = v3.folderInfo.resourcePacksDir;
        minecraft2.fileAssets = v3.folderInfo.mcDataDir;
        minecraft2.serverName = a.gameInfo.version;
        a2.field_181038_N = v1.userInfo.field_181172_c;
        minecraft.twitchDetails = v1.userInfo.userProperties;
        Minecraft minecraft16 = a2;
        minecraft.mcDefaultResourcePack = new DefaultResourcePack(new ResourceIndex(a.folderInfo.resourcePacksDir, a.folderInfo.assetIndex).getResourceMap());
        minecraft.proxy = gameConfiguration.userInfo.proxy == null ? Proxy.NO_PROXY : a.userInfo.proxy;
        Minecraft minecraft17 = a2;
        void v19 = a;
        Minecraft minecraft18 = a2;
        minecraft18.sessionService = new YggdrasilAuthenticationService(a.userInfo.proxy, UUID.randomUUID().toString()).createMinecraftSessionService();
        a2.session = v19.userInfo.session;
        logger.info(new StringBuilder().insert(0, "Setting user: ").append(a2.session.getUsername()).toString());
        logger.info(new StringBuilder().insert(0, "(Session ID is ").append(a2.session.getSessionID()).append(")").toString());
        minecraft17.field_181541_X = v19.gameInfo.isDemo;
        minecraft17.leftClickCounter = a.displayInfo.width > 0 ? a.displayInfo.width : 1;
        a2.tempDisplayHeight = a.displayInfo.height > 0 ? a.displayInfo.height : 1;
        void v21 = a;
        Minecraft minecraft19 = a2;
        void v23 = a;
        a2.fpsCounter = v23.displayInfo.width;
        minecraft19.serverPort = v23.displayInfo.height;
        minecraft19.running = v21.displayInfo.fullscreen;
        a2.field_175613_B = Minecraft.isSnooperEnabled();
        Minecraft minecraft20 = a2;
        a2.theIntegratedServer = new IntegratedServer(a2);
        if (v21.serverInfo.serverName != null) {
            Minecraft minecraft21 = a2;
            minecraft21.launchedVersion = a.serverInfo.serverName;
            minecraft21.displayWidth = a.serverInfo.serverPort;
        }
        ImageIO.setUseCache(false);
        Bootstrap.registerDispenserBehaviors();
    }

    public final boolean isJvm64bit() {
        Minecraft a;
        return a.field_181541_X;
    }

    public ServerData getCurrentServerData() {
        Minecraft a;
        return a.currentServerData;
    }

    /*
     * WARNING - void declaration
     */
    private ItemStack func_181036_a(Item a, int a2, TileEntity a3) {
        void a4;
        ItemStack a5 = new ItemStack(a, 1, a2);
        NBTTagCompound nBTTagCompound = new NBTTagCompound();
        a3.readFromNBT((NBTTagCompound)a4);
        if (a == Items.record_strad && a4.hasKey("Owner")) {
            void a6;
            NBTTagCompound a7 = a4.getCompoundTag("Owner");
            NBTTagCompound nBTTagCompound2 = new NBTTagCompound();
            ItemStack itemStack = a5;
            a6.setTag("SkullOwner", a7);
            itemStack.readFromNBT((NBTTagCompound)a6);
            return itemStack;
        }
        ItemStack itemStack = a5;
        itemStack.setTagInfo("BlockEntityTag", (NBTBase)a4);
        NBTTagCompound a8 = new NBTTagCompound();
        NBTTagList a6 = new NBTTagList();
        a6.appendTag(new NBTTagString("(+NBT)"));
        a8.setTag("Lore", a6);
        itemStack.setTagInfo("display", a8);
        return itemStack;
    }

    private void run() throws LWJGLException {
        Display.setResizable((boolean)true);
        Display.setTitle((String)"Flux b13 | Cracked by ho3");
        try {
            Display.create((PixelFormat)new PixelFormat().withDepthBits(24));
            return;
        }
        catch (LWJGLException a) {
            Minecraft minecraft;
            Minecraft a2;
            logger.error("Couldn't set pixel format", (Throwable)a);
            try {
                Thread.sleep(1000L);
                minecraft = a2;
            }
            catch (InterruptedException interruptedException) {
                minecraft = a2;
            }
            if (minecraft.running) {
                a2.middleClickMouse();
            }
            Display.create();
            return;
        }
    }

    public boolean isUnicode() {
        Minecraft a;
        return a.running;
    }

    public void startGame() {
        Minecraft a;
        Minecraft minecraft = a;
        minecraft.mcProfiler.endStartSection("display_update");
        Display.update();
        minecraft.mcProfiler.<clinit>();
        minecraft.registerMetadataSerializers();
    }

    public void registerMetadataSerializers() {
        Minecraft a;
        if (!a.running && Display.wasResized()) {
            Minecraft minecraft = a;
            int a2 = minecraft.leftClickCounter;
            int a3 = minecraft.tempDisplayHeight;
            minecraft.leftClickCounter = Display.getWidth();
            minecraft.tempDisplayHeight = Display.getHeight();
            if (minecraft.leftClickCounter != a2 || a.tempDisplayHeight != a3) {
                if (a.leftClickCounter <= 0) {
                    a.leftClickCounter = 1;
                }
                if (a.tempDisplayHeight <= 0) {
                    a.tempDisplayHeight = 1;
                }
                Minecraft minecraft2 = a;
                minecraft2.resize(minecraft2.leftClickCounter, minecraft2.tempDisplayHeight);
            }
        }
    }

    /*
     * Unable to fully structure code
     */
    public void initStream() {
        try {
            a.stream.func_152935_j();
            Minecraft.logger.info("Stopping!");
            try {
                a.loadWorld(null);
                v0 = a;
                ** GOTO lbl11
            }
            catch (Throwable var1_1) {
                v0 = a;
lbl11:
                // 2 sources

                v0.mcSoundHandler.resumeSounds();
            }
        }
        finally {
            Display.destroy();
            if (!a.jvm64bit) {
                System.exit(0);
            }
        }
        System.gc();
    }

    public void loadWorld(WorldClient a) {
        Minecraft a2;
        a2.loadWorld(a, "");
    }

    public void setFramebufferMc(Framebuffer a) {
        a.framebufferMc = a;
    }

    /*
     * WARNING - void declaration
     */
    public void launchIntegratedServer(String a, String a2, WorldSettings a3) {
        NetworkManager a42;
        Object a5;
        Minecraft a6;
        a6.loadWorld(null);
        System.gc();
        ISaveHandler a7 = a6.saveLoader.getSaveLoader(a, false);
        WorldInfo a8 = a7.loadWorldInfo();
        if (a8 == null && a3 != null) {
            a8 = new WorldInfo(a3, a);
            a7.saveWorldInfo(a8);
        }
        if (a3 == null) {
            a3 = new WorldSettings(a8);
        }
        try {
            Minecraft minecraft = a6;
            minecraft.theIntegratedServer = new IntegratedServer(minecraft, a, a2, a3);
            minecraft.theIntegratedServer.<clinit>();
            a6.isGamePaused = true;
        }
        catch (Throwable a9) {
            void a10;
            CrashReport a42 = CrashReport.makeCrashReport(a9, "Starting integrated server");
            CrashReportCategory crashReportCategory = a42.makeCategory("Starting integrated server");
            void v1 = a10;
            v1.addCrashSection("Level ID", a);
            v1.addCrashSection("Level Name", a2);
            throw new ReportedException(a42);
        }
        a6.loadingScreen.resetProgressAndMessage(I18n.format("menu.loadingLevel", new Object[0]));
        while (!a6.theIntegratedServer.ag()) {
            a5 = a6.theIntegratedServer.ac();
            if (a5 != null) {
                a6.loadingScreen.displayLoadingString(I18n.format((String)a5, new Object[0]));
            } else {
                a6.loadingScreen.displayLoadingString("");
            }
            try {
                Thread.sleep(200L);
            }
            catch (InterruptedException a42) {}
        }
        a6.displayGuiScreen(null);
        a5 = a6.theIntegratedServer.aq().addLocalEndpoint();
        NetworkManager networkManager = a42 = NetworkManager.provideLocalClient((SocketAddress)a5);
        NetworkManager networkManager2 = a42;
        networkManager2.setNetHandler(new NetHandlerLoginClient(networkManager2, a6, null));
        NetworkManager networkManager3 = a42;
        networkManager3.sendPacket(new C00Handshake(47, a5.toString(), 0, EnumConnectionState.LOGIN));
        networkManager3.sendPacket(new C00PacketLoginStart(a6.getSession().getProfile()));
        a6.myNetworkManager = a42;
    }

    public ResourcePackRepository getResourcePackRepository() {
        Minecraft a;
        return a.mcResourcePackRepository;
    }

    public void crashed(CrashReport crashReport) {
        Minecraft a;
        Minecraft minecraft = a;
        minecraft.jvm64bit = true;
        minecraft.crashReporter = crashReport;
    }

    private void createDisplay() throws LWJGLException {
        Minecraft a;
        if (a.running) {
            Display.setFullscreen((boolean)true);
            DisplayMode a2 = Display.getDisplayMode();
            Minecraft minecraft = a;
            minecraft.leftClickCounter = Math.max(1, a2.getWidth());
            minecraft.tempDisplayHeight = Math.max(1, a2.getHeight());
            return;
        }
        Minecraft minecraft = a;
        Display.setDisplayMode((DisplayMode)new DisplayMode(minecraft.leftClickCounter, minecraft.tempDisplayHeight));
    }

    public boolean isFramerateLimitBelowMax() {
        Minecraft a;
        if (a.isGamePaused && a.theIntegratedServer != null) {
            return true;
        }
        return false;
    }

    private void sendClickBlockToController(boolean a) {
        Minecraft a2;
        if (!a) {
            a2.debugFPS = 0;
        }
        if (a2.debugFPS <= 0 && !a2.thePlayer.isPlayerFullyAsleep()) {
            if (a && a2.objectMouseOver != null && a2.objectMouseOver.typeOfHit == MovingObjectPosition$MovingObjectType.ENTITY) {
                Minecraft minecraft = a2;
                BlockPos a3 = minecraft.objectMouseOver.getBlockPos();
                if (minecraft.theWorld.getBlockState(a3).getBlock().getMaterial() != Material.clay && a2.playerController.clickBlock(a3, a2.objectMouseOver.sideHit)) {
                    Minecraft minecraft2 = a2;
                    a2.effectRenderer.addBlockHitEffects(a3, minecraft2.objectMouseOver.sideHit);
                    minecraft2.thePlayer.closeScreenAndDropStack();
                    return;
                }
            } else {
                a2.playerController.resetBlockRemoving();
            }
        }
    }

    public void setRenderViewEntity(Entity a) {
        Minecraft a2;
        a2.renderViewEntity = a;
        a2.entityRenderer.loadEntityShader(a);
    }

    /*
     * WARNING - void declaration
     */
    public CrashReport addGraphicsAndWorldToCrashReport(CrashReport crashReport) {
        Minecraft a;
        void a2;
        void v0 = a2;
        v0.getCategory().addCrashSectionCallable("Launched Version", new Minecraft$14(a));
        v0.getCategory().addCrashSectionCallable("LWJGL", new Minecraft$15(a));
        v0.getCategory().addCrashSectionCallable("OpenGL", new Minecraft$16(a));
        v0.getCategory().addCrashSectionCallable("GL Caps", new CrashReport$7(a));
        v0.getCategory().addCrashSectionCallable("Using VBOs", new Minecraft$18(a));
        v0.getCategory().addCrashSectionCallable("Is Modded", new Minecraft$2(a));
        v0.getCategory().addCrashSectionCallable("Type", new Minecraft$3(a));
        v0.getCategory().addCrashSectionCallable("Resource Packs", new Minecraft$4(a));
        v0.getCategory().addCrashSectionCallable("Current Language", new Minecraft$5(a));
        v0.getCategory().addCrashSectionCallable("Profiler Position", new Minecraft$6(a));
        v0.getCategory().addCrashSectionCallable("CPU", new Minecraft$17(a));
        if (this.theWorld != null) {
            a.theWorld.addWorldInfoToCrashReport((CrashReport)a2);
        }
        return a2;
    }

    private void setInitialDisplayMode() throws LWJGLException, IOException {
        Minecraft minecraft;
        Minecraft minecraft2;
        MouseHelper mouseHelper;
        FoliageColorReloadListener foliageColorReloadListener;
        Minecraft a;
        Minecraft minecraft3 = this;
        Minecraft minecraft4 = this;
        minecraft4.gameSettings = new GameSettings(minecraft4, this.fileResourcepacks);
        Minecraft minecraft5 = a;
        minecraft4.defaultResourcePacks.add(this.mcDefaultResourcePack);
        minecraft5.shutdown();
        if (minecraft5.gameSettings.intValue8 > 0 && a.gameSettings.streamChatEnabled > 0) {
            Minecraft minecraft6 = a;
            minecraft6.leftClickCounter = minecraft6.gameSettings.streamChatEnabled;
            minecraft6.tempDisplayHeight = minecraft6.gameSettings.intValue8;
        }
        logger.info(new StringBuilder().insert(0, "LWJGL Version: ").append(Sys.getVersion()).toString());
        Minecraft minecraft7 = a;
        minecraft7.runGameLoop();
        minecraft7.createDisplay();
        minecraft7.run();
        OpenGlHelper.<clinit>();
        Minecraft minecraft8 = a;
        Minecraft minecraft9 = a;
        minecraft7.framebufferMc = new Framebuffer(minecraft9.leftClickCounter, minecraft9.tempDisplayHeight, true);
        minecraft7.framebufferMc.setFramebufferColor(0.0f, 0.0f, 0.0f, 0.0f);
        minecraft7.updateDisplay();
        Minecraft minecraft10 = a;
        Minecraft minecraft11 = a;
        minecraft7.mcResourcePackRepository = new ResourcePackRepository(a.fileAssets, new File(a.fileResourcepacks, "server-resource-packs"), minecraft11.mcDefaultResourcePack, minecraft11.metadataSerializer_, a.gameSettings);
        Minecraft minecraft12 = a;
        minecraft7.mcResourceManager = new SimpleReloadableResourceManager(a.metadataSerializer_);
        Minecraft minecraft13 = a;
        Minecraft minecraft14 = a;
        minecraft7.mcLanguageManager = new LanguageManager(minecraft14.metadataSerializer_, minecraft14.gameSettings.lastServer);
        minecraft7.mcResourceManager.registerReloadListener(a.mcLanguageManager);
        minecraft7.updateDisplayMode();
        Minecraft minecraft15 = a;
        minecraft7.renderEngine = new TextureManager(a.mcResourceManager);
        minecraft7.mcResourceManager.registerReloadListener(a.renderEngine);
        minecraft7.drawSplashScreen(minecraft7.renderEngine);
        minecraft7.freeMemory();
        Minecraft minecraft16 = a;
        minecraft7.skinManager = new SkinManager(a.renderEngine, new File(a.mcDataDir, "skins"), a.sessionService);
        Minecraft minecraft17 = a;
        minecraft7.saveLoader = new AnvilSaveConverter(new File(a.fileResourcepacks, "saves"));
        Minecraft minecraft18 = a;
        Minecraft minecraft19 = a;
        minecraft7.mcSoundHandler = new SoundHandler(minecraft19.mcResourceManager, minecraft19.gameSettings);
        minecraft7.mcResourceManager.registerReloadListener(a.mcSoundHandler);
        Minecraft minecraft20 = a;
        minecraft7.mcMusicTicker = new MusicTicker(a);
        Minecraft minecraft21 = a;
        minecraft7.standardGalacticFontRenderer = new FontRenderer(a.gameSettings, new ResourceLocation("textures/font/ascii.png"), a.renderEngine, false);
        if (minecraft7.gameSettings.lastServer != null) {
            Minecraft minecraft22 = a;
            a.standardGalacticFontRenderer.setBidiFlag(minecraft22.isGamePaused());
            minecraft22.standardGalacticFontRenderer.setUnicodeFlag(a.mcLanguageManager.isCurrentLanguageBidirectional());
        }
        Minecraft minecraft23 = a;
        a.fontRendererObj = new FontRenderer(a.gameSettings, new ResourceLocation("textures/font/ascii_sga.png"), a.renderEngine, false);
        Minecraft minecraft24 = a;
        minecraft23.mcResourceManager.registerReloadListener(minecraft24.standardGalacticFontRenderer);
        minecraft24.mcResourceManager.registerReloadListener(a.fontRendererObj);
        minecraft23.mcResourceManager.registerReloadListener(new GrassColorReloadListener());
        IReloadableResourceManager iReloadableResourceManager = minecraft23.mcResourceManager;
        foliageColorReloadListener.<clinit>();
        iReloadableResourceManager.registerReloadListener(foliageColorReloadListener);
        AchievementList.openInventory.setStatStringFormatter(new Minecraft$1(a));
        Minecraft minecraft25 = a;
        Minecraft minecraft26 = a;
        mouseHelper.mouseXYChange();
        minecraft26.mouseHelper = mouseHelper;
        minecraft25.checkGLError("Pre startup");
        GlStateManager.disableNormalize();
        GlStateManager.colorLogicOp(7425);
        GlStateManager.clearDepth(1.0);
        GlStateManager.disableLighting();
        GlStateManager.bindTexture(515);
        GlStateManager.disableTexture2D();
        GlStateManager.alphaFunc(516, 0.1f);
        GlStateManager.callList(1029);
        GlStateManager.matrixMode(5889);
        GlStateManager.enablePolygonOffset();
        GlStateManager.matrixMode(5888);
        minecraft25.checkGLError("Startup");
        a.textureMapBlocks = new TextureMap("textures");
        a.textureMapBlocks.setMipmapLevels(a.gameSettings.intValue17);
        a.renderEngine.loadTickableTexture(TextureMap.locationBlocksTexture, a.textureMapBlocks);
        a.renderEngine.deleteTexture(TextureMap.locationBlocksTexture);
        minecraft23.textureMapBlocks.setBlurMipmapDirect(false, a.gameSettings.intValue17 > 0);
        Minecraft minecraft27 = a;
        Minecraft minecraft28 = a;
        a.modelManager = new ModelManager(a.textureMapBlocks);
        minecraft27.mcResourceManager.registerReloadListener(a.modelManager);
        Minecraft minecraft29 = a;
        a.renderItem = new RenderItem(a.renderEngine, a.modelManager);
        Minecraft minecraft30 = a;
        Minecraft minecraft31 = a;
        minecraft27.renderManager = new RenderManager(minecraft31.renderEngine, minecraft31.renderItem);
        Minecraft minecraft32 = a;
        minecraft27.itemRenderer = new ItemRenderer(a);
        minecraft27.mcResourceManager.registerReloadListener(a.renderItem);
        Minecraft minecraft33 = a;
        Minecraft minecraft34 = a;
        minecraft27.entityRenderer = new EntityRenderer(minecraft34, minecraft34.mcResourceManager);
        minecraft27.mcResourceManager.registerReloadListener(a.entityRenderer);
        Minecraft minecraft35 = a;
        minecraft27.blockRenderDispatcher = new BlockRendererDispatcher(a.modelManager.getBlockModelShapes(), a.gameSettings);
        minecraft27.mcResourceManager.registerReloadListener(a.blockRenderDispatcher);
        Minecraft minecraft36 = a;
        minecraft27.renderGlobal = new RenderGlobal(a);
        minecraft27.mcResourceManager.registerReloadListener(a.renderGlobal);
        Minecraft minecraft37 = a;
        minecraft27.guiAchievement = new GuiAchievement(a);
        Minecraft minecraft38 = a;
        GlStateManager.viewport(0, 0, minecraft38.leftClickCounter, minecraft38.tempDisplayHeight);
        Minecraft minecraft39 = a;
        Minecraft minecraft40 = a;
        a.effectRenderer = new EffectRenderer(minecraft40.theWorld, minecraft40.renderEngine);
        a.checkGLError("Post startup");
        a.ingameGUI = new Class969(Minecraft.getMinecraft());
        Flux.fluxClient.method2101();
        if (a.launchedVersion != null) {
            GuiMainMenu guiMainMenu;
            Minecraft minecraft41 = a;
            minecraft2 = minecraft41;
            guiMainMenu.<clinit>();
            Minecraft minecraft42 = a;
            minecraft41.displayGuiScreen(new GuiConnecting(guiMainMenu, minecraft42, a.launchedVersion, minecraft42.displayWidth));
        } else {
            GuiMainMenu guiMainMenu;
            Minecraft minecraft43 = a;
            minecraft2 = minecraft43;
            guiMainMenu.<clinit>();
            minecraft43.displayGuiScreen(guiMainMenu);
        }
        minecraft2.renderEngine.bindTexture(a.locationMojangPng);
        Minecraft minecraft44 = a;
        minecraft44.locationMojangPng = null;
        minecraft44.loadingScreen = new LoadingScreenRenderer(a);
        if (a.gameSettings.pauseOnLostFocus && !a.running) {
            a.stopIntegratedServer();
        }
        try {
            Display.setVSyncEnabled((boolean)a.gameSettings.flag8);
            minecraft = a;
        }
        catch (OpenGLException a2) {
            Minecraft minecraft45 = a;
            minecraft = minecraft45;
            minecraft45.gameSettings.flag8 = false;
            minecraft45.gameSettings.loadOptions();
        }
        minecraft.renderGlobal.generateSky();
    }

    public FrameTimer func_181539_aj() {
        Minecraft a;
        return a.field_181542_y;
    }

    public static int getLimitFramerate() {
        int a;
        int n = a = 16384;
        while (n > 0) {
            int n2 = a;
            GL11.glTexImage2D((int)32868, (int)0, (int)6408, (int)n2, (int)n2, (int)0, (int)6408, (int)5121, (ByteBuffer)null);
            if (GL11.glGetTexLevelParameteri((int)32868, (int)0, (int)4096) != 0) {
                return a;
            }
            n = a >> 1;
        }
        return -1;
    }

    public void setWindowIcon() {
        Minecraft a;
        try {
            memoryReserve = new byte[0];
            a.renderGlobal.makeEntityOutlineShader();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            System.gc();
            a.loadWorld(null);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        System.gc();
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public ListenableFuture addScheduledTask(Runnable runnable) {
        void a;
        void v0 = a;
        Validate.notNull((Object)v0);
        return this.addScheduledTask(Executors.callable((Runnable)v0));
    }

    public static boolean isDemo() {
        if (theMinecraft != null && Minecraft.theMinecraft.gameSettings.snooperEnabled) {
            return true;
        }
        return false;
    }

    public void startTimerHackThread() {
        Minecraft a;
        if (Display.isActive() && !a.skipRenderWorld) {
            Minecraft minecraft = a;
            minecraft.skipRenderWorld = true;
            minecraft.mouseHelper();
            minecraft.displayGuiScreen(null);
            a.debugFPS = 10000;
        }
    }

    public boolean isGuiEnabled() {
        Minecraft a;
        if (Thread.currentThread() == a.mcThread) {
            return true;
        }
        return false;
    }

    public int getGLMaximumTextureSize() {
        Minecraft a;
        return a.displayHeight;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void refreshResources() {
        Minecraft a;
        int a2;
        int n = a2 = Keyboard.getEventKey() == 0 ? Keyboard.getEventCharacter() : Keyboard.getEventKey();
        if (a2 == 0 || Keyboard.isRepeatEvent() || a.currentScreen instanceof GuiControls && ((GuiControls)a.currentScreen).time > Minecraft.getSystemTime() - 20L) return;
        if (Keyboard.getEventKeyState()) {
            if (a2 == a.gameSettings.keyBindBack.getKeyCode()) {
                if (a.getTwitchStream().isBroadcasting()) {
                    a.getTwitchStream().shutdownStream();
                    return;
                }
                Minecraft minecraft = a;
                if (a.getTwitchStream().func_152908_z()) {
                    Minecraft minecraft2 = a;
                    minecraft.displayGuiScreen(new GuiYesNo(new Minecraft$9(a), I18n.format("stream.confirm_start", new Object[0]), "", 0));
                    return;
                }
                if (minecraft.getTwitchStream().isReadyToBroadcast() && a.getTwitchStream().func_152913_F()) {
                    if (a.theWorld == null) return;
                    a.ingameGUI.getChatGUI().printChatMessage(new ChatComponentText("Not ready to start streaming yet!"));
                    return;
                }
                GuiStreamUnavailable.func_152321_a(a.currentScreen);
                return;
            }
            if (a2 == a.gameSettings.keyBindPickBlock.getKeyCode()) {
                if (!a.getTwitchStream().isBroadcasting()) return;
                Minecraft minecraft = a;
                if (a.getTwitchStream().isPaused()) {
                    minecraft.getTwitchStream().func_152909_x();
                    return;
                }
                minecraft.getTwitchStream().pause();
                return;
            }
            if (a2 == a.gameSettings.keyBindStreamPauseUnpause.getKeyCode()) {
                if (!a.getTwitchStream().isBroadcasting()) return;
                a.getTwitchStream().requestCommercial();
                return;
            }
            if (a2 == a.gameSettings.keyBinding.getKeyCode()) {
                a.stream.muteMicrophone(true);
                return;
            }
            if (a2 == a.gameSettings.keyBindCommand.getKeyCode()) {
                a.stopIntegratedServer();
                return;
            }
            if (a2 != a.gameSettings.keyBindStreamToggleMic.getKeyCode()) return;
            Minecraft minecraft = a;
            Minecraft minecraft3 = a;
            a.ingameGUI.getChatGUI().printChatMessage(ScreenShotHelper.saveScreenshot(minecraft.fileResourcepacks, minecraft.leftClickCounter, minecraft3.tempDisplayHeight, minecraft3.framebufferMc));
            return;
        }
        if (a2 != a.gameSettings.keyBinding.getKeyCode()) return;
        a.stream.muteMicrophone(false);
    }

    public void updateDisplayMode() {
        Minecraft minecraft;
        Iterator iterator;
        Minecraft a;
        Minecraft minecraft2 = a;
        ArrayList a2 = Lists.newArrayList((Iterable)minecraft2.defaultResourcePacks);
        Iterator iterator2 = iterator = minecraft2.mcResourcePackRepository.getRepositoryEntriesAll().iterator();
        while (iterator2.hasNext()) {
            ResourcePackRepository$Entry a3 = (ResourcePackRepository$Entry)iterator.next();
            iterator2 = iterator;
            a2.add(a3.getResourcePack());
        }
        if (a.mcResourcePackRepository.getResourcePackInstance() != null) {
            a2.add(a.mcResourcePackRepository.getResourcePackInstance());
        }
        try {
            a.mcResourceManager.reloadResources(a2);
            minecraft = a;
        }
        catch (RuntimeException a4) {
            logger.info("Caught error stitching, removing all assigned resourcepacks", (Throwable)a4);
            ArrayList arrayList = a2;
            arrayList.clear();
            Minecraft minecraft3 = a;
            arrayList.addAll(a.defaultResourcePacks);
            minecraft = minecraft3;
            Minecraft minecraft4 = a;
            minecraft4.mcResourcePackRepository.setRepositories(Collections.emptyList());
            minecraft4.mcResourceManager.reloadResources(a2);
            minecraft4.gameSettings.resourcePacks.clear();
            minecraft3.gameSettings.incompatibleResourcePacks.clear();
            minecraft3.gameSettings.loadOptions();
        }
        minecraft.mcLanguageManager.parseLanguageMetadata(a2);
        if (a.renderGlobal != null) {
            a.renderGlobal.updateDestroyBlockIcons();
        }
    }

    private void shutdownMinecraftApplet() {
        Minecraft a;
        Minecraft minecraft = this;
        Minecraft minecraft2 = a;
        minecraft.framebufferMc.createFramebuffer(minecraft.leftClickCounter, minecraft2.tempDisplayHeight);
        if (minecraft2.entityRenderer != null) {
            Minecraft minecraft3 = a;
            minecraft3.entityRenderer.updateShaderGroupSize(minecraft3.leftClickCounter, a.tempDisplayHeight);
        }
    }

    public PlayerUsageSnooper getPlayerUsageSnooper() {
        Minecraft a;
        return a.usageSnooper;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void runGameLoop() {
        if (Util.getOSType() != Util$EnumOS.OSX) {
            InputStream a;
            InputStream a2;
            block5: {
                a2 = null;
                a = null;
                try {
                    Minecraft a3;
                    Minecraft minecraft = a3;
                    a2 = minecraft.mcDefaultResourcePack.getInputStream(new ResourceLocation("icons/icon_16x16.png"));
                    a = minecraft.mcDefaultResourcePack.getInputStream(new ResourceLocation("icons/icon_32x32.png"));
                    if (a2 == null || a == null) break block5;
                    ByteBuffer[] byteBufferArray = new ByteBuffer[2];
                    byteBufferArray[0] = a3.readImageToBuffer(a2);
                    byteBufferArray[1] = a3.readImageToBuffer(a);
                    Display.setIcon((ByteBuffer[])byteBufferArray);
                }
                catch (IOException a4) {
                    try {
                        logger.error("Couldn't set icon", (Throwable)a4);
                    }
                    catch (Throwable throwable) {
                        IOUtils.closeQuietly(a2);
                        IOUtils.closeQuietly(a);
                        throw throwable;
                    }
                    IOUtils.closeQuietly((InputStream)a2);
                    IOUtils.closeQuietly(a);
                    return;
                }
            }
            IOUtils.closeQuietly((InputStream)a2);
            IOUtils.closeQuietly((InputStream)a);
            return;
        }
    }

    private void updateDisplay() {
        Minecraft a;
        Minecraft minecraft = a;
        minecraft.metadataSerializer_.registerMetadataSectionType(new TextureMetadataSectionSerializer(), TextureMetadataSection.class);
        minecraft.metadataSerializer_.registerMetadataSectionType(new FontMetadataSectionSerializer(), FontMetadataSection.class);
        minecraft.metadataSerializer_.registerMetadataSectionType(new AnimationMetadataSectionSerializer(), AnimationMetadataSection.class);
        minecraft.metadataSerializer_.registerMetadataSectionType(new PackMetadataSectionSerializer(), PackMetadataSection.class);
        minecraft.metadataSerializer_.registerMetadataSectionType(new LanguageMetadataSectionSerializer(), Class2557.class);
    }

    public void updateDebugProfilerName(int a) {
        a.debugFPS = a;
    }

    public Framebuffer getFramebuffer() {
        Minecraft a;
        return a.framebufferMc;
    }

    public TextureMap getTextureMapBlocks() {
        Minecraft a;
        return a.textureMapBlocks;
    }

    public MinecraftSessionService getSessionService() {
        Minecraft a;
        return a.sessionService;
    }

    public int getDebugFPS() {
        Minecraft a;
        return a.debugFPS;
    }

    public static long getSystemTime() {
        return Sys.getTime() * 1000L / Sys.getTimerResolution();
    }

    public boolean isFancyGraphicsEnabled() {
        Minecraft a;
        return a.field_175613_B;
    }

    public ItemRenderer getItemRenderer() {
        Minecraft a;
        return a.itemRenderer;
    }

    public IResourceManager getResourceManager() {
        Minecraft a;
        return a.mcResourceManager;
    }

    /*
     * WARNING - void declaration
     */
    private ByteBuffer readImageToBuffer(InputStream a) throws IOException {
        int n;
        void a2;
        BufferedImage bufferedImage = ImageIO.read(a);
        void v0 = a2;
        int[] a3 = v0.getRGB(0, 0, v0.getWidth(), a2.getHeight(), null, 0, a2.getWidth());
        ByteBuffer a4 = ByteBuffer.allocate(4 * a3.length);
        int[] nArray = a3;
        int n2 = a3.length;
        int n3 = n = 0;
        while (n3 < n2) {
            int a5 = nArray[n];
            a4.putInt(a5 << 8 | a5 >> 24 & 0xFF);
            n3 = ++n;
        }
        ByteBuffer byteBuffer = a4;
        byteBuffer.flip();
        return byteBuffer;
    }

    public static void checkWindowResize() {
        IntegratedServer a;
        if (theMinecraft != null && (a = theMinecraft.getIntegratedServer()) != null) {
            a.initiateShutdown();
        }
    }

    public PropertyMap getTwitchDetails() {
        Minecraft a;
        if (a.twitchDetails.isEmpty()) {
            Minecraft minecraft = a;
            GameProfile a2 = a.getSessionService().fillProfileProperties(minecraft.session.getProfile(), false);
            minecraft.twitchDetails.putAll((Multimap)a2.getProperties());
        }
        return a.twitchDetails;
    }

    public MusicTicker func_181535_r() {
        Minecraft a;
        return a.mcMusicTicker;
    }

    public static String access$000(Minecraft a) {
        return a.serverName;
    }

    public int method2800() {
        Minecraft a;
        if (a.theWorld == null && a.currentScreen != null) {
            return 30;
        }
        return a.gameSettings.intValue5;
    }

    /*
     * WARNING - void declaration
     */
    private void freeMemory() {
        Minecraft a;
        try {
            Minecraft minecraft = a;
            a.stream = new TwitchStream(minecraft, (Property)Iterables.getFirst((Iterable)minecraft.field_181038_N.get((Object)"twitch_access_token"), null));
            return;
        }
        catch (Throwable throwable) {
            void a2;
            Minecraft minecraft = a;
            minecraft.stream = new NullStream((Throwable)a2);
            logger.error("Couldn't initialize twitch stream");
            return;
        }
    }

    public Proxy getProxy() {
        Minecraft a;
        return a.proxy;
    }

    /*
     * WARNING - void declaration
     */
    public void func_181536_a(int a, int a2, int a3, int a4, int a5, int a6, int a7, int a8, int a9, int a10) {
        void a11;
        float a12 = 0.00390625f;
        float a13 = 0.00390625f;
        WorldRenderer worldRenderer = Tessellator.getInstance().getWorldRenderer();
        void v0 = a11;
        int n = a;
        void v2 = a11;
        v2.begin(7, DefaultVertexFormats.POSITION_NORMAL);
        v2.pos(a, a2 + a6, 0.0).tex((float)a3 * a12, (float)(a4 + a6) * a13).color(a7, a8, a9, a10).noColor();
        a11.pos(n + a5, a2 + a6, 0.0).tex((float)(a3 + a5) * a12, (float)(a4 + a6) * a13).color(a7, a8, a9, a10).noColor();
        v0.pos(n + a5, a2, 0.0).tex((float)(a3 + a5) * a12, (float)a4 * a13).color(a7, a8, a9, a10).noColor();
        v0.pos(a, a2, 0.0).tex((float)a3 * a12, (float)a4 * a13).color(a7, a8, a9, a10).noColor();
        Tessellator.getInstance().<clinit>();
    }

    private void shutdown() {
        Minecraft a;
        Minecraft$11 minecraft$11 = new Minecraft$11(a, "Timer hack thread");
        minecraft$11.setDaemon(true);
        minecraft$11.start();
    }

    public void loadWorld(WorldClient a, String a2) {
        Minecraft a3;
        if (a == null) {
            NetHandlerPlayClient a4 = a3.getNetHandler();
            if (a4 != null) {
                a4.cleanup();
            }
            if (a3.theIntegratedServer != null && a3.theIntegratedServer.as()) {
                Minecraft minecraft = a3;
                minecraft.theIntegratedServer.setStaticInstance();
                minecraft.theIntegratedServer.stopServer();
            }
            Minecraft minecraft = a3;
            minecraft.theIntegratedServer = null;
            minecraft.guiAchievement.updateAchievementWindow();
            minecraft.entityRenderer.getMapItemRenderer().clearLoadedMaps();
        }
        Minecraft minecraft = a3;
        minecraft.renderViewEntity = null;
        minecraft.myNetworkManager = null;
        if (a3.loadingScreen != null) {
            Minecraft minecraft2 = a3;
            minecraft2.loadingScreen.displaySavingString(a2);
            minecraft2.loadingScreen.displayLoadingString("");
        }
        if (a == null && a3.theWorld != null) {
            Minecraft minecraft3 = a3;
            minecraft3.mcResourcePackRepository.<clinit>();
            minecraft3.ingameGUI.renderBossHealth();
            minecraft3.setServerData(null);
            a3.isGamePaused = false;
        }
        a3.mcSoundHandler.stopSounds();
        a3.theWorld = a;
        if (a != null) {
            if (a3.renderGlobal != null) {
                a3.renderGlobal.setWorldAndLoadRenderers(a);
            }
            if (a3.effectRenderer != null) {
                a3.effectRenderer.clearEffects(a);
            }
            if (a3.thePlayer == null) {
                Minecraft minecraft4 = a3;
                minecraft4.thePlayer = minecraft4.playerController.func_178892_a(a, new StatFileWriter());
                minecraft4.playerController.flipPlayer(a3.thePlayer);
            }
            a3.thePlayer.setDead();
            a.spawnEntityInWorld(a3.thePlayer);
            a3.thePlayer.movementInput = new MovementInputFromOptions(a3.gameSettings);
            Minecraft minecraft5 = a3;
            a3.playerController.setPlayerCapabilities(minecraft5.thePlayer);
            a3.renderViewEntity = minecraft5.thePlayer;
        } else {
            a3.saveLoader.flushCache();
            a3.thePlayer = null;
        }
        System.gc();
        a3.field_181543_z = 0L;
    }

    public boolean isAmbientOcclusionEnabled() {
        Minecraft a;
        return a.field_175611_D;
    }

    private static boolean isSnooperEnabled() {
        int n;
        String[] stringArray = new String[3];
        stringArray[0] = "sun.arch.data.model";
        stringArray[1] = "com.ibm.vm.bitmode";
        stringArray[2] = "os.arch";
        String[] stringArray2 = stringArray;
        int n2 = stringArray.length;
        int n3 = n = 0;
        while (n3 < n2) {
            String a = System.getProperty(stringArray2[n]);
            if (a != null && a.contains("64")) {
                return true;
            }
            n3 = ++n;
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    public void setDimensionAndSpawnPlayer(int n) {
        void a;
        Minecraft a2;
        Minecraft minecraft = a2;
        minecraft.theWorld.updateBlocks();
        minecraft.theWorld.updateWeather();
        int a3 = 0;
        String a4 = null;
        if (minecraft.thePlayer != null) {
            Minecraft minecraft2 = a2;
            a3 = minecraft2.thePlayer.getPortalCooldown();
            Minecraft minecraft3 = a2;
            minecraft2.theWorld.onEntityRemoved(minecraft3.thePlayer);
            a4 = minecraft3.thePlayer.getClientBrand();
        }
        Minecraft minecraft4 = a2;
        minecraft4.renderViewEntity = null;
        EntityPlayerSP a5 = minecraft4.thePlayer;
        Minecraft minecraft5 = a2;
        minecraft4.thePlayer = minecraft4.playerController.func_178892_a(minecraft5.theWorld, minecraft5.thePlayer == null ? new StatFileWriter() : a2.thePlayer.getStatFileWriter());
        Minecraft minecraft6 = a2;
        minecraft6.thePlayer.getDataWatcher().updateWatchedObjectsFromList(a5.getDataWatcher().getChanged());
        minecraft6.thePlayer.experience = a;
        minecraft6.renderViewEntity = minecraft6.thePlayer;
        minecraft6.thePlayer.setDead();
        minecraft6.thePlayer.setClientBrand(a4);
        minecraft6.theWorld.spawnEntityInWorld(a2.thePlayer);
        Minecraft minecraft7 = a2;
        Minecraft minecraft8 = a2;
        minecraft7.playerController.flipPlayer(minecraft8.thePlayer);
        minecraft7.thePlayer.movementInput = new MovementInputFromOptions(a2.gameSettings);
        minecraft8.thePlayer.setEntityId(a3);
        minecraft7.playerController.setPlayerCapabilities(a2.thePlayer);
        minecraft7.thePlayer.setReducedDebug(a5.isAllowEdit());
        if (minecraft6.currentScreen instanceof GuiGameOver) {
            a2.displayGuiScreen(null);
        }
    }

    public SkinManager getSkinManager() {
        Minecraft a;
        return a.skinManager;
    }

    private String getVersion() {
        Minecraft a;
        if (a.theIntegratedServer != null) {
            if (a.theIntegratedServer.getPublic()) {
                return "hosting_lan";
            }
            return "singleplayer";
        }
        if (a.currentServerData != null) {
            if (a.currentServerData.func_181041_d()) {
                return "playing_lan";
            }
            return "multiplayer";
        }
        return "out_of_game";
    }

    private void method2801(int a) {
        Minecraft a2;
        Minecraft minecraft = a2;
        List a3 = minecraft.mcProfiler.getProfilingData(minecraft.debug);
        if (a3 != null && !a3.isEmpty()) {
            Profiler$Result a4 = (Profiler$Result)a3.remove(0);
            if (a == 0) {
                int a5;
                if (a4.field_76331_c.length() > 0 && (a5 = a2.debug.lastIndexOf(".")) >= 0) {
                    a2.debug = a2.debug.substring(0, a5);
                    return;
                }
            } else if (--a < a3.size() && !((Profiler$Result)a3.get((int)a)).field_76331_c.equals("unspecified")) {
                if (a2.debug.length() > 0) {
                    Minecraft minecraft2 = a2;
                    a2.debug = a2.debug + ".";
                }
                a2.debug = new StringBuilder().insert(0, a2.debug).append(((Profiler$Result)a3.get((int)a)).field_76331_c).toString();
            }
        }
    }

    public IntegratedServer getIntegratedServer() {
        Minecraft a;
        return a.theIntegratedServer;
    }

    public boolean isIntegratedServerRunning() {
        Minecraft a;
        return a.gameSettings.flag15;
    }

    public String func_181538_aA() {
        Minecraft a;
        return a.serverName;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * WARNING - void declaration
     */
    public ListenableFuture addScheduledTask(Callable callable) {
        void a;
        Validate.notNull((Object)a);
        if (!this.isGuiEnabled()) {
            Minecraft a2;
            ListenableFutureTask a3 = ListenableFutureTask.create((Callable)a);
            Queue queue = a2.scheduledTasks;
            synchronized (queue) {
                a2.scheduledTasks.add(a3);
                return a3;
            }
        }
        try {
            return Futures.immediateFuture(a.call());
        }
        catch (Exception a4) {
            return Futures.immediateFailedCheckedFuture((Exception)a4);
        }
    }

    public static LanguageManager access$100(Minecraft a) {
        return a.mcLanguageManager;
    }

    public void setIngameFocus() {
        Minecraft a;
        if (a.currentScreen == null) {
            GuiIngameMenu guiIngameMenu;
            Minecraft minecraft = a;
            guiIngameMenu.handleMouseInput();
            minecraft.displayGuiScreen(guiIngameMenu);
            if (minecraft.isFramerateLimitBelowMax() && !a.theIntegratedServer.getPublic()) {
                a.mcSoundHandler.unloadSounds();
            }
        }
    }

    public PropertyMap func_181037_M() {
        Minecraft a;
        return a.field_181038_N;
    }

    public void setIngameNotInFocus() {
        block11: {
            Minecraft a;
            block12: {
                if (a.debugFPS > 0) break block11;
                Minecraft minecraft = a;
                minecraft.thePlayer.closeScreenAndDropStack();
                if (minecraft.objectMouseOver != null) break block12;
                logger.error("Null returned as 'hitResult', this shouldn't happen!");
                if (a.playerController.gameIsSurvivalOrAdventure()) {
                    a.debugFPS = 10;
                    return;
                }
                break block11;
            }
            switch (a.objectMouseOver.typeOfHit) {
                case MISS: {
                    Minecraft minecraft = a;
                    while (false) {
                    }
                    minecraft.playerController.attackEntity(minecraft.thePlayer, a.objectMouseOver.entityHit);
                    return;
                }
                case ENTITY: {
                    Minecraft minecraft = a;
                    BlockPos a2 = minecraft.objectMouseOver.getBlockPos();
                    if (minecraft.theWorld.getBlockState(a2).getBlock().getMaterial() != Material.clay) {
                        a.playerController.onPlayerDamageBlock(a2, a.objectMouseOver.sideHit);
                        return;
                    }
                    break;
                }
                default: {
                    if (!a.playerController.gameIsSurvivalOrAdventure()) break block11;
                }
            }
            if (!a.playerController.gameIsSurvivalOrAdventure()) break block11;
            a.debugFPS = 10;
        }
    }

    /*
     * Unable to fully structure code
     */
    private void displayInGameMenu() {
        block22: {
            block24: {
                block28: {
                    block27: {
                        block26: {
                            block25: {
                                block23: {
                                    if (a.objectMouseOver == null) break block22;
                                    SafeRepresenter$RepresentEnum.method238(new MiddleClickEvent());
                                    a = a.thePlayer.prevRenderArmPitch.isCreativeMode;
                                    a = 0;
                                    a = false;
                                    var5_4 = null;
                                    if (a.objectMouseOver.typeOfHit != MovingObjectPosition$MovingObjectType.ENTITY) break block23;
                                    v0 = a;
                                    a = v0.objectMouseOver.getBlockPos();
                                    a = v0.theWorld.getBlockState((BlockPos)a).getBlock();
                                    if (a.getMaterial() == Material.clay) {
                                        return;
                                    }
                                    a = a.getItem(a.theWorld, (BlockPos)a);
                                    if (a == null) {
                                        return;
                                    }
                                    if (a && GuiScreen.isAltKeyDown()) {
                                        a = a.theWorld.getTileEntity((BlockPos)a);
                                    }
                                    var9_9 = a instanceof ItemBlock != false && a.isVisuallyOpaque() == false ? Block.getBlockFromItem(a) : a;
                                    v1 = a;
                                    v2 = v1;
                                    a = a.getComparatorInputOverride(v1.theWorld, (BlockPos)a);
                                    a = a.getShareTag();
                                    break block24;
                                }
                                if (a.objectMouseOver.typeOfHit != MovingObjectPosition$MovingObjectType.MISS || a.objectMouseOver.entityHit == null || !a) {
                                    return;
                                }
                                if (!(a.objectMouseOver.entityHit instanceof EntityPainting)) break block25;
                                a = Items.brewing_stand;
                                v2 = a;
                                break block24;
                            }
                            if (!(a.objectMouseOver.entityHit instanceof EntityLeashKnot)) break block26;
                            a = Items.dye;
                            v2 = a;
                            break block24;
                        }
                        if (!(a.objectMouseOver.entityHit instanceof EntityItemFrame)) break block27;
                        a = (EntityItemFrame)a.objectMouseOver.entityHit;
                        a = a.getDisplayedItem();
                        if (a == null) {
                            a = Items.tnt_minecart;
                        } else {
                            v3 = a;
                            a = v3.getItem();
                            a = v3.getMetadata();
                            a = true;
                        }
                        ** GOTO lbl95
                    }
                    if (!(a.objectMouseOver.entityHit instanceof EntityMinecart)) break block28;
                    a = (EntityMinecart)a.objectMouseOver.entityHit;
                    switch (StructureStrongholdPieces$3.field_75245_a[a.getMinecartType().ordinal()]) lbl-1000:
                    // 2 sources

                    {
                        case 1: {
                            if (false) ** GOTO lbl-1000
                            a = Items.porkchop;
                            break;
                        }
                        case 2: {
                            a = Items.book;
                            break;
                        }
                        case 3: {
                            a = Items.record_cat;
                            break;
                        }
                        case 4: {
                            a = Items.record_far;
                            break;
                        }
                        case 5: {
                            a = Items.iron_pickaxe;
                            break;
                        }
                        default: {
                            a = Items.rabbit_hide;
                            break;
                        }
                    }
                    ** GOTO lbl95
                }
                if (a.objectMouseOver.entityHit instanceof EntityBoat) {
                    a = Items.wooden_shovel;
                    v2 = a;
                } else if (a.objectMouseOver.entityHit instanceof EntityArmorStand) {
                    a = Items.armor_stand;
                    v2 = a;
                } else {
                    a = Items.saddle;
                    a = EntityList.getEntityID(a.objectMouseOver.entityHit);
                    a = true;
                    if (!EntityList.classToIDMapping.containsKey(a)) {
                        return;
                    }
lbl95:
                    // 5 sources

                    v2 = a;
                }
            }
            a = v2.thePlayer.inventory;
            if (a == null) {
                v4 = a;
                a.setCurrentItem(a, a, a, a);
            } else {
                a = a.func_181036_a(a, a, a);
                v4 = a;
                v5 = a;
                v5.setInventorySlotContents(v5.currentItem, (ItemStack)a);
            }
            if (v4) {
                v6 = a;
                a = v6.thePlayer.openContainer.crafters.size() - 9 + a.currentItem;
                v7 = a;
                v6.playerController.sendSlotPacket(v7.removeStackFromSlot(v7.currentItem), a);
            }
        }
    }

    public void displayGuiScreen(GuiScreen a) {
        GuiScreen guiScreen;
        Minecraft a2;
        if (a2.currentScreen != null) {
            a2.currentScreen.onGuiClosed();
        }
        if (a == null && a2.theWorld == null) {
            GuiMainMenu guiMainMenu;
            guiMainMenu.<clinit>();
            guiScreen = a = guiMainMenu;
        } else {
            if (a == null && a2.thePlayer.getSoundPitch() <= 0.0f) {
                GuiGameOver guiGameOver;
                guiGameOver.initGui();
                a = guiGameOver;
            }
            guiScreen = a;
        }
        if (guiScreen instanceof GuiMainMenu) {
            a2.gameSettings.flag10 = false;
            a2.ingameGUI.getChatGUI().<clinit>();
        }
        a2.currentScreen = a;
        if (a != null) {
            ScaledResolution a3;
            a2.clickMouse();
            ScaledResolution scaledResolution = a3 = new ScaledResolution(a2);
            int a4 = scaledResolution.getScaledWidth();
            int a5 = scaledResolution.getScaleFactor();
            a.onResize(a2, a4, a5);
            a2.integratedServerIsRunning = false;
            return;
        }
        Minecraft minecraft = a2;
        minecraft.mcSoundHandler.<clinit>();
        minecraft.startTimerHackThread();
    }

    public void displayCrashReport(CrashReport a) {
        File a2 = new File(Minecraft.getMinecraft().fileResourcepacks, "crash-reports");
        File a3 = new File(a2, "crash-" + new SimpleDateFormat("yyyy-MM-dd_HH.mm.ss").format(new Date()) + "-client.txt");
        CrashReport crashReport = a;
        Bootstrap.printToSYSOUT(crashReport.getDescription());
        if (crashReport.getFile() != null) {
            Bootstrap.printToSYSOUT(new StringBuilder().insert(0, "#@!@# Game crashed! Crash report saved to: #@!@# ").append(a.getFile()).toString());
            System.exit(-1);
            return;
        }
        if (a.saveToFile(a3)) {
            Bootstrap.printToSYSOUT(new StringBuilder().insert(0, "#@!@# Game crashed! Crash report saved to: #@!@# ").append(a3.getAbsolutePath()).toString());
            System.exit(-1);
            return;
        }
        Bootstrap.printToSYSOUT("#@?@# Game crashed! Crash report could not be saved. #@?@#");
        System.exit(-2);
    }

    public void clickMouse() {
        Minecraft a;
        if (a.skipRenderWorld) {
            KeyBinding.unPressAllKeys();
            a.skipRenderWorld = false;
            a.mouseHelper.ungrabMouseCursor();
        }
    }

    public static void rightClickMouse() {
        logger = LogManager.getLogger();
        mojangLogo = new ResourceLocation("textures/gui/title/mojang.png");
        inGameHasFocus = Util.getOSType() == Util$EnumOS.OSX;
        memoryReserve = new byte[0xA00000];
        Object[] objectArray = new DisplayMode[2];
        objectArray[0] = new DisplayMode(2560, 1600);
        objectArray[1] = new DisplayMode(2880, 1800);
        macDisplayModes = Lists.newArrayList((Object[])objectArray);
    }

    public static boolean isSingleplayer() {
        if (theMinecraft != null && Minecraft.theMinecraft.gameSettings.intValue18 != 0) {
            return true;
        }
        return false;
    }

    public void setDisplayHeight(int a) {
        a.displayHeight = a;
    }

    /*
     * Unable to fully structure code
     */
    private void toggleFullscreen() {
        block14: {
            block16: {
                block15: {
                    if (a.playerController.shouldDrawHUD()) break block14;
                    v0 = a;
                    v0.displayHeight = 4;
                    a = true;
                    a = v0.thePlayer.inventory.getItemStack();
                    if (v0.objectMouseOver != null) break block15;
                    Minecraft.logger.warn("Null returned as 'hitResult', this shouldn't happen!");
                    v1 = a;
                    break block16;
                }
                switch (StructureStrongholdPieces$3.field_175951_b[a.objectMouseOver.typeOfHit.ordinal()]) {
                    case 1: {
                        v2 = a;
                        while (false) {
                        }
                        if (v2.playerController.func_178894_a(v2.thePlayer, a.objectMouseOver.entityHit, a.objectMouseOver)) {
                            v1 = a = false;
                            break;
                        }
                        v3 = a;
                        if (v3.playerController.interactWithEntitySendPacket(v3.thePlayer, a.objectMouseOver.entityHit)) {
                            v1 = a = false;
                            break;
                        }
                        ** GOTO lbl51
                    }
                    case 2: {
                        v4 = a;
                        a = v4.objectMouseOver.getBlockPos();
                        if (v4.theWorld.getBlockState((BlockPos)a).getBlock().getMaterial() != Material.clay) {
                            a = a != null ? a.itemDamage : 0;
                            v5 = a;
                            if (v5.playerController.onPlayerRightClick(v5.thePlayer, a.theWorld, a, (BlockPos)a, a.objectMouseOver.sideHit, a.objectMouseOver.hitVec)) {
                                a = false;
                                a.thePlayer.closeScreenAndDropStack();
                            }
                            if (a == null) {
                                return;
                            }
                            if (a.itemDamage == 0) {
                                v1 = a;
                                a.thePlayer.inventory.mainInventory[a.thePlayer.inventory.currentItem] = null;
                                break;
                            }
                            if (a.itemDamage != a || a.playerController.func_181040_m()) {
                                a.entityRenderer.itemRenderer.resetEquippedProgress2();
                            }
                        }
                    }
lbl51:
                    // 7 sources

                    default: {
                        v1 = a;
                    }
                }
            }
            if (v1 && (a = a.thePlayer.inventory.getItemStack()) != null) {
                v6 = a;
                if (v6.playerController.sendUseItem(v6.thePlayer, a.theWorld, (ItemStack)a)) {
                    a.entityRenderer.itemRenderer.<clinit>();
                }
            }
        }
    }

    public boolean isFullScreen() {
        Minecraft a;
        if ((float)a.method2800() < GameSettings$Options.gameSettings$Options18.getValueMax()) {
            return true;
        }
        return false;
    }

    public DefaultResourcePack getMcDefaultResourcePack() {
        Minecraft a;
        return a.mcDefaultResourcePack;
    }

    public NetHandlerPlayClient getNetHandler() {
        Minecraft a;
        if (a.thePlayer != null) {
            return a.thePlayer.sendQueue;
        }
        return null;
    }

    public void updateFramebufferSize() {
        a.enableGLErrorChecking = false;
    }

    public LanguageManager getLanguageManager() {
        Minecraft a;
        return a.mcLanguageManager;
    }

    public static boolean isJava64bit() {
        if (theMinecraft == null || !Minecraft.theMinecraft.gameSettings.fullScreen) {
            return true;
        }
        return false;
    }

    public static int method2804() {
        return tempDisplayWidth;
    }

    /*
     * WARNING - void declaration
     */
    public static Map getSessionInfo() {
        void a;
        HashMap hashMap = Maps.newHashMap();
        String string = hashMap.put("X-Minecraft-Username", Minecraft.getMinecraft().getSession().getUsername());
        void v1 = a;
        hashMap.put("X-Minecraft-UUID", Minecraft.getMinecraft().getSession().getPlayerID());
        v1.put("X-Minecraft-Version", "1.8.8");
        return v1;
    }

    public ISaveFormat getSaveLoader() {
        Minecraft a;
        return a.saveLoader;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void runTick() throws IOException {
        Minecraft minecraft;
        int a;
        Minecraft minecraft2;
        Minecraft a2;
        SafeRepresenter$RepresentEnum.method238(new LoopEvent());
        long a3 = System.nanoTime();
        a2.mcProfiler.endStartSection("root");
        if (Display.isCreated() && Display.isCloseRequested()) {
            a2.updateFramebufferSize();
        }
        if (a2.field_175611_D && a2.theWorld != null) {
            Minecraft minecraft3 = a2;
            minecraft2 = minecraft3;
            float a4 = minecraft3.timer.elapsedPartialTicks;
            minecraft3.timer.updateTimer();
            minecraft3.timer.elapsedPartialTicks = a4;
        } else {
            Minecraft minecraft4 = a2;
            minecraft2 = minecraft4;
            minecraft4.timer.updateTimer();
        }
        minecraft2.mcProfiler.endStartSection("scheduledExecutables");
        Queue a4 = a2.scheduledTasks;
        synchronized (a4) {
            Minecraft minecraft5 = a2;
            while (!minecraft5.scheduledTasks.isEmpty()) {
                Util.runTask((FutureTask)a2.scheduledTasks.poll(), logger);
                minecraft5 = a2;
            }
        }
        a2.mcProfiler.<clinit>();
        long a22 = System.nanoTime();
        a2.mcProfiler.endStartSection("tick");
        int n = a = 0;
        while (n < a2.timer.elapsedTicks) {
            a2.<clinit>();
            n = ++a;
        }
        Minecraft minecraft6 = a2;
        minecraft6.mcProfiler.startSection("preRenderErrors");
        long a32 = System.nanoTime() - a22;
        minecraft6.checkGLError("Pre render");
        minecraft6.mcProfiler.startSection("sound");
        Minecraft minecraft7 = a2;
        minecraft6.mcSoundHandler.setListener(minecraft7.thePlayer, minecraft7.timer.elapsedPartialTicks);
        minecraft6.mcProfiler.<clinit>();
        minecraft6.mcProfiler.endStartSection("render");
        GlStateManager.disableRescaleNormal();
        GlStateManager.deleteTexture(16640);
        minecraft6.framebufferMc.bindFramebuffer(true);
        minecraft6.mcProfiler.endStartSection("display");
        GlStateManager.disableNormalize();
        if (minecraft6.thePlayer != null && a2.thePlayer.isSpectator()) {
            a2.gameSettings.intValue23 = 0;
        }
        Minecraft minecraft8 = a2;
        minecraft8.mcProfiler.<clinit>();
        if (!minecraft8.integratedServerIsRunning) {
            Minecraft minecraft9 = a2;
            minecraft9.mcProfiler.startSection("gameRenderer");
            Minecraft minecraft10 = a2;
            minecraft9.entityRenderer.renderWorld(minecraft10.timer.elapsedPartialTicks, a3);
            minecraft10.mcProfiler.<clinit>();
        }
        Minecraft minecraft11 = a2;
        minecraft11.mcProfiler.<clinit>();
        if (minecraft11.gameSettings.flag10 && a2.gameSettings.useNativeTransport && !a2.gameSettings.fullScreen) {
            if (!a2.mcProfiler.profilingEnabled) {
                a2.mcProfiler.endSection();
            }
            minecraft = a2;
            a2.mcProfiler.profilingEnabled = true;
            a2.displayDebugInfo(a32);
        } else {
            minecraft = a2;
            a2.mcProfiler.profilingEnabled = false;
            a2.systemTime = System.nanoTime();
        }
        minecraft.guiAchievement.<clinit>();
        Minecraft minecraft12 = a2;
        Minecraft minecraft13 = a2;
        Minecraft minecraft14 = a2;
        minecraft14.framebufferMc.checkFramebufferComplete();
        GlStateManager.pushMatrix();
        GlStateManager.disableRescaleNormal();
        Minecraft minecraft15 = a2;
        minecraft14.framebufferMc.framebufferRender(a2.leftClickCounter, minecraft15.tempDisplayHeight);
        GlStateManager.pushMatrix();
        GlStateManager.disableRescaleNormal();
        minecraft15.entityRenderer.getMouseOver(a2.timer.elapsedPartialTicks);
        GlStateManager.pushMatrix();
        minecraft14.mcProfiler.endStartSection("root");
        minecraft14.startGame();
        Thread.yield();
        minecraft14.mcProfiler.endStartSection("stream");
        minecraft14.mcProfiler.endStartSection("update");
        minecraft14.stream.updateStreamVolume();
        minecraft14.mcProfiler.startSection("submit");
        minecraft14.stream.stopBroadcasting();
        minecraft14.mcProfiler.<clinit>();
        minecraft13.mcProfiler.<clinit>();
        minecraft12.checkGLError("Post render");
        ++minecraft13.rightClickDelayTimer;
        minecraft12.field_175611_D = minecraft12.isFramerateLimitBelowMax() && a2.currentScreen != null && a2.currentScreen.isCtrlKeyDown() && !a2.theIntegratedServer.getPublic();
        long a5 = System.nanoTime();
        a2.field_181542_y.func_181747_a(a5 - a2.debugCrashKeyPressTime);
        a2.debugCrashKeyPressTime = a5;
        while (Minecraft.getSystemTime() >= a2.prevFrameTime + 1000L) {
            tempDisplayWidth = a2.rightClickDelayTimer;
            Object[] objectArray = new Object[8];
            objectArray[0] = tempDisplayWidth;
            objectArray[1] = RenderChunk.renderChunksUpdated;
            objectArray[2] = RenderChunk.renderChunksUpdated != 1 ? "s" : "";
            objectArray[3] = (float)a2.gameSettings.intValue5 == GameSettings$Options.gameSettings$Options18.getValueMax() ? "inf" : Integer.valueOf(a2.gameSettings.intValue5);
            objectArray[4] = a2.gameSettings.flag8 ? " vsync" : "";
            objectArray[5] = a2.gameSettings.snooperEnabled ? "" : " fast";
            objectArray[6] = a2.gameSettings.intValue16 == 0 ? "" : (a2.gameSettings.intValue16 == 1 ? " fast-clouds" : " fancy-clouds");
            objectArray[7] = OpenGlHelper.areShadersSupported() ? " vbo" : "";
            a2.debugProfilerName = String.format("%d fps (%d chunk update%s) T: %s%s%s%s%s", objectArray);
            RenderChunk.renderChunksUpdated = 0;
            Minecraft minecraft16 = a2;
            minecraft16.prevFrameTime += 1000L;
            a2.rightClickDelayTimer = 0;
            minecraft16.usageSnooper.func_152766_h();
            if (a2.usageSnooper.isSnooperRunning()) continue;
            a2.usageSnooper.startSnooper();
        }
        if (a2.isFullScreen()) {
            Minecraft minecraft17 = a2;
            minecraft17.mcProfiler.endStartSection("fpslimit_wait");
            Display.sync((int)minecraft17.method2800());
            minecraft17.mcProfiler.<clinit>();
        }
        a2.mcProfiler.<clinit>();
    }

    public SoundHandler getSoundHandler() {
        Minecraft a;
        return a.mcSoundHandler;
    }

    public void setSession(Session a) {
        a.session = a;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void addServerStatsToSnooper(PlayerUsageSnooper playerUsageSnooper) {
        Iterator iterator;
        void a;
        Minecraft a2;
        void a3;
        void v0 = a3;
        void v1 = a3;
        v1.addStatToSnooper("fps", tempDisplayWidth);
        v1.addStatToSnooper("vsync_enabled", a2.gameSettings.flag8);
        v0.addStatToSnooper("display_frequency", Display.getDisplayMode().getFrequency());
        v0.addStatToSnooper("display_type", a2.running ? "fullscreen" : "windowed");
        void v2 = a3;
        v2.addStatToSnooper("run_time", (MinecraftServer.az() - a3.getMinecraftStartTimeMillis()) / 60L * 1000L);
        v2.addStatToSnooper("current_action", a2.getVersion());
        String string = ByteOrder.nativeOrder() == ByteOrder.LITTLE_ENDIAN ? "little" : "big";
        void v3 = a3;
        v3.addStatToSnooper("endianness", a);
        v3.addStatToSnooper("resource_packs", a2.mcResourcePackRepository.getRepositoryEntriesAll().size());
        int a4 = 0;
        Iterator iterator2 = iterator = a2.mcResourcePackRepository.getRepositoryEntriesAll().iterator();
        while (iterator2.hasNext()) {
            void a5;
            ResourcePackRepository$Entry resourcePackRepository$Entry = (ResourcePackRepository$Entry)iterator.next();
            iterator2 = iterator;
            StringBuilder stringBuilder = new StringBuilder().append("resource_pack[").append(a4);
            ++a4;
            a3.addStatToSnooper(stringBuilder.append("]").toString(), a5.getTexturePackDescription());
        }
        if (a2.theIntegratedServer != null && a2.theIntegratedServer.av() != null) {
            a3.addStatToSnooper("snooper_partner", a2.theIntegratedServer.av().getUniqueID());
        }
    }

    public boolean isGamePaused() {
        Minecraft a;
        if (a.mcLanguageManager.isCurrentLocaleUnicode() || a.gameSettings.flag17) {
            return true;
        }
        return false;
    }

    private void checkGLError(String a) {
        int a2;
        Minecraft a3;
        if (a3.isDemo && (a2 = GL11.glGetError()) != 0) {
            String a4 = GLU.gluErrorString((int)a2);
            logger.error("########## GL ERROR ##########");
            logger.error(new StringBuilder().insert(0, "@ ").append(a).toString());
            logger.error(a2 + ": " + a4);
        }
    }

    private void middleClickMouse() throws LWJGLException {
        Minecraft a;
        HashSet a2 = Sets.newHashSet();
        Collections.addAll(a2, Display.getAvailableDisplayModes());
        DisplayMode a3 = Display.getDesktopDisplayMode();
        if (!a2.contains(a3) && Util.getOSType() == Util$EnumOS.OSX) {
            Iterator iterator = macDisplayModes.iterator();
            block0: while (true) {
                Iterator iterator2 = iterator;
                block1: while (iterator2.hasNext()) {
                    boolean bl;
                    DisplayMode a42;
                    DisplayMode a5;
                    block6: {
                        a5 = (DisplayMode)iterator.next();
                        boolean a6 = true;
                        for (DisplayMode a42 : a2) {
                            if (a42.getBitsPerPixel() != 32 || a42.getWidth() != a5.getWidth() || a42.getHeight() != a5.getHeight()) continue;
                            bl = a6 = false;
                            break block6;
                        }
                        bl = a6;
                    }
                    if (bl) continue block0;
                    Iterator a7 = a2.iterator();
                    while (true) {
                        if (!a7.hasNext()) {
                            iterator2 = iterator;
                            continue block1;
                        }
                        a42 = (DisplayMode)a7.next();
                        if (a42.getBitsPerPixel() != 32) continue;
                        if (a42.getWidth() != a5.getWidth() / 2) continue;
                        if (a42.getHeight() == a5.getHeight() / 2) break;
                    }
                    a3 = a42;
                    continue block0;
                }
                break;
            }
        }
        Display.setDisplayMode((DisplayMode)a3);
        Minecraft minecraft = a;
        minecraft.leftClickCounter = a3.getWidth();
        minecraft.tempDisplayHeight = a3.getHeight();
    }

    @Override
    public boolean isCallingFromMinecraftThread() {
        Minecraft a;
        return a.isGamePaused;
    }

    public boolean func_181540_al() {
        Minecraft a;
        return a.renderChunksMany;
    }

    public MusicTicker$MusicType getAmbientMusicType() {
        Minecraft a;
        if (a.thePlayer != null) {
            if (a.thePlayer.worldObj.provider instanceof WorldProviderHell) {
                return MusicTicker$MusicType.END;
            }
            if (a.thePlayer.worldObj.provider instanceof WorldProviderEnd) {
                if (BossStatus.bossName != null && BossStatus.statusBarTime > 0) {
                    return MusicTicker$MusicType.MENU;
                }
                return MusicTicker$MusicType.CREDITS;
            }
            if (a.thePlayer.prevRenderArmPitch.isCreativeMode && a.thePlayer.prevRenderArmPitch.isFlying) {
                return MusicTicker$MusicType.GAME;
            }
            return MusicTicker$MusicType.END_BOSS;
        }
        return MusicTicker$MusicType.NETHER;
    }

    public Timer getTimer() {
        Minecraft a;
        return a.timer;
    }

    public RenderManager getRenderManager() {
        Minecraft a;
        return a.renderManager;
    }

    private void displayDebugInfo(long a) {
        Minecraft a2;
        if (a2.mcProfiler.profilingEnabled) {
            StringBuilder stringBuilder;
            int a3;
            int a4;
            Object a5;
            int a6;
            Minecraft minecraft = a2;
            List a7 = minecraft.mcProfiler.getProfilingData(minecraft.debug);
            Profiler$Result a8 = (Profiler$Result)a7.remove(0);
            GlStateManager.deleteTexture(256);
            GlStateManager.matrixMode(5889);
            GlStateManager.disableColorLogic();
            GlStateManager.enablePolygonOffset();
            GlStateManager.ortho(0.0, a2.leftClickCounter, a2.tempDisplayHeight, 0.0, 1000.0, 3000.0);
            GlStateManager.matrixMode(5888);
            GlStateManager.enablePolygonOffset();
            GlStateManager.translate(0.0f, 0.0f, -2000.0f);
            GL11.glLineWidth((float)1.0f);
            GlStateManager.enableRescaleNormal();
            Tessellator a9 = Tessellator.getInstance();
            WorldRenderer a10 = a9.getWorldRenderer();
            int a11 = 160;
            Minecraft minecraft2 = a2;
            int a12 = minecraft2.leftClickCounter - a11 - 10;
            int a13 = minecraft2.tempDisplayHeight - a11 * 2;
            GlStateManager.enableFog();
            WorldRenderer worldRenderer = a10;
            int n = a12;
            WorldRenderer worldRenderer2 = a10;
            worldRenderer2.begin(7, DefaultVertexFormats.BLOCK);
            worldRenderer2.pos((float)a12 - (float)a11 * 1.1f, (float)a13 - (float)a11 * 0.6f - 16.0f, 0.0).color(200, 0, 0, 0).noColor();
            a10.pos((float)n - (float)a11 * 1.1f, a13 + a11 * 2, 0.0).color(200, 0, 0, 0).noColor();
            worldRenderer.pos((float)n + (float)a11 * 1.1f, a13 + a11 * 2, 0.0).color(200, 0, 0, 0).noColor();
            worldRenderer.pos((float)a12 + (float)a11 * 1.1f, (float)a13 - (float)a11 * 0.6f - 16.0f, 0.0).color(200, 0, 0, 0).noColor();
            a9.<clinit>();
            GlStateManager.<clinit>();
            double a14 = 0.0;
            int n2 = a6 = 0;
            while (n2 < a7.size()) {
                float a15;
                float a16;
                float a17;
                int a18;
                a5 = (Profiler$Result)a7.get(a6);
                WorldRenderer worldRenderer3 = a10;
                a4 = MathHelper.floor_double(((Profiler$Result)a5).field_76330_b / 4.0) + 1;
                worldRenderer3.begin(6, DefaultVertexFormats.BLOCK);
                a3 = ((Profiler$Result)a5).func_76329_a();
                int a19 = a3 >> 16 & 0xFF;
                int a20 = a3 >> 8 & 0xFF;
                int a21 = a3 & 0xFF;
                worldRenderer3.pos(a12, a13, 0.0).color(a19, a20, a21, 255).noColor();
                int n3 = a18 = a4;
                while (n3 >= 0) {
                    a17 = (float)((a14 + ((Profiler$Result)a5).field_76330_b * (double)a18 / (double)a4) * Math.PI * 2.0 / 100.0);
                    a16 = MathHelper.cos(a17) * (float)a11;
                    a15 = MathHelper.sqrt_float(a17) * (float)a11 * 0.5f;
                    a10.pos((float)a12 + a16, (float)a13 - a15, 0.0).color(a19, a20, a21, 255).noColor();
                    n3 = --a18;
                }
                a9.<clinit>();
                a10.begin(5, DefaultVertexFormats.BLOCK);
                int n4 = a18 = a4;
                while (n4 >= 0) {
                    a17 = (float)((a14 + ((Profiler$Result)a5).field_76330_b * (double)a18 / (double)a4) * Math.PI * 2.0 / 100.0);
                    a16 = MathHelper.cos(a17) * (float)a11;
                    a15 = MathHelper.sqrt_float(a17) * (float)a11 * 0.5f;
                    WorldRenderer worldRenderer4 = a10;
                    worldRenderer4.pos((float)a12 + a16, (float)a13 - a15, 0.0).color(a19 >> 1, a20 >> 1, a21 >> 1, 255).noColor();
                    worldRenderer4.pos((float)a12 + a16, (float)a13 - a15 + 10.0f, 0.0).color(a19 >> 1, a20 >> 1, a21 >> 1, 255).noColor();
                    n4 = --a18;
                }
                a9.<clinit>();
                a14 += ((Profiler$Result)a5).field_76330_b;
                n2 = ++a6;
            }
            DecimalFormat a22 = new DecimalFormat("##0.00");
            GlStateManager.disableNormalize();
            a5 = "";
            if (!a8.field_76331_c.equals("unspecified")) {
                a5 = new StringBuilder().insert(0, (String)a5).append("[0] ").toString();
            }
            if (a8.field_76331_c.length() == 0) {
                stringBuilder = new StringBuilder();
                a5 = stringBuilder.insert(0, (String)a5).append("ROOT ").toString();
            } else {
                stringBuilder = new StringBuilder();
                a5 = stringBuilder.insert(0, (String)a5).append(a8.field_76331_c).append(" ").toString();
            }
            a4 = 0xFFFFFF;
            a2.standardGalacticFontRenderer.drawStringWithShadow((String)a5, a12 - a11, a13 - a11 / 2 - 16, a4);
            a5 = new StringBuilder().insert(0, a22.format(a8.field_76332_a)).append("%").toString();
            a2.standardGalacticFontRenderer.drawStringWithShadow((String)a5, a12 + a11 - a2.standardGalacticFontRenderer.getStringWidth((String)a5), a13 - a11 / 2 - 16, a4);
            a3 = 0;
            int n5 = a3;
            while (n5 < a7.size()) {
                StringBuilder stringBuilder2;
                Profiler$Result a23 = (Profiler$Result)a7.get(a3);
                String a24 = "";
                if (a23.field_76331_c.equals("unspecified")) {
                    stringBuilder2 = new StringBuilder();
                    a24 = stringBuilder2.insert(0, a24).append("[?] ").toString();
                } else {
                    stringBuilder2 = new StringBuilder();
                    a24 = stringBuilder2.insert(0, a24).append("[").append(a3 + 1).append("] ").toString();
                }
                a24 = new StringBuilder().insert(0, a24).append(a23.field_76331_c).toString();
                a2.standardGalacticFontRenderer.drawStringWithShadow(a24, a12 - a11, a13 + a11 / 2 + a3 * 8 + 20, a23.func_76329_a());
                a24 = new StringBuilder().insert(0, a22.format(a23.field_76330_b)).append("%").toString();
                a2.standardGalacticFontRenderer.drawStringWithShadow(a24, a12 + a11 - 50 - a2.standardGalacticFontRenderer.getStringWidth(a24), a13 + a11 / 2 + a3 * 8 + 20, a23.func_76329_a());
                a24 = new StringBuilder().insert(0, a22.format(a23.field_76332_a)).append("%").toString();
                float f = a13 + a11 / 2 + a3 * 8 + 20;
                a2.standardGalacticFontRenderer.drawStringWithShadow(a24, a12 + a11 - a2.standardGalacticFontRenderer.getStringWidth(a24), f, a23.func_76329_a());
                n5 = ++a3;
            }
        }
    }

    public Entity getRenderViewEntity() {
        Minecraft a;
        return a.renderViewEntity;
    }

    public IStream getTwitchStream() {
        Minecraft a;
        return a.stream;
    }

    public static Minecraft getMinecraft() {
        return theMinecraft;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void stopIntegratedServer() {
        try {
            Minecraft minecraft;
            Minecraft minecraft2;
            Minecraft a;
            block11: {
                block10: {
                    block9: {
                        Minecraft minecraft3;
                        minecraft3.running = !(minecraft3 = a).running;
                        Minecraft minecraft4 = a;
                        a.gameSettings.pauseOnLostFocus = minecraft4.running;
                        if (!minecraft4.running) break block9;
                        Minecraft minecraft5 = a;
                        minecraft5.middleClickMouse();
                        minecraft5.leftClickCounter = Display.getDisplayMode().getWidth();
                        minecraft5.tempDisplayHeight = Display.getDisplayMode().getHeight();
                        if (minecraft5.leftClickCounter <= 0) {
                            a.leftClickCounter = 1;
                        }
                        if (a.tempDisplayHeight > 0) break block10;
                        minecraft2 = a;
                        a.tempDisplayHeight = 1;
                        break block11;
                    }
                    Minecraft minecraft6 = a;
                    Display.setDisplayMode((DisplayMode)new DisplayMode(minecraft6.fpsCounter, minecraft6.serverPort));
                    Minecraft minecraft7 = a;
                    minecraft7.leftClickCounter = minecraft7.fpsCounter;
                    minecraft7.tempDisplayHeight = minecraft7.serverPort;
                    if (minecraft7.leftClickCounter <= 0) {
                        a.leftClickCounter = 1;
                    }
                    if (a.tempDisplayHeight <= 0) {
                        a.tempDisplayHeight = 1;
                    }
                }
                minecraft2 = a;
            }
            Minecraft minecraft8 = a;
            if (minecraft2.currentScreen != null) {
                Minecraft minecraft9 = a;
                minecraft8.resize(minecraft9.leftClickCounter, minecraft9.tempDisplayHeight);
                minecraft = a;
            } else {
                minecraft8.shutdownMinecraftApplet();
                minecraft = a;
            }
            Display.setFullscreen((boolean)minecraft.running);
            Minecraft minecraft10 = a;
            Display.setVSyncEnabled((boolean)minecraft10.gameSettings.flag8);
            minecraft10.startGame();
            return;
        }
        catch (Exception a) {
            logger.error("Couldn't toggle fullscreen", (Throwable)a);
            return;
        }
    }

    public RenderItem getRenderItem() {
        Minecraft a;
        return a.renderItem;
    }

    public BlockRendererDispatcher getBlockRendererDispatcher() {
        Minecraft a;
        return a.blockRenderDispatcher;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * WARNING - void declaration
     */
    private void drawSplashScreen(TextureManager a) throws LWJGLException {
        void a2;
        void a3;
        void a4;
        Minecraft a5;
        ScaledResolution a6 = new ScaledResolution(a5);
        int a7 = a6.getScaledHeight();
        Framebuffer framebuffer = new Framebuffer(a6.getScaledWidth() * a7, a6.getScaleFactor() * a7, true);
        a4.bindFramebuffer(false);
        GlStateManager.matrixMode(5889);
        GlStateManager.enablePolygonOffset();
        GlStateManager.ortho(0.0, a6.getScaledWidth(), a6.getScaleFactor(), 0.0, 1000.0, 3000.0);
        GlStateManager.matrixMode(5888);
        GlStateManager.enablePolygonOffset();
        GlStateManager.translate(0.0f, 0.0f, -2000.0f);
        GlStateManager.disableAlpha();
        GlStateManager.disableCull();
        GlStateManager.enableColorMaterial();
        GlStateManager.disableNormalize();
        InputStream a8 = null;
        try {
            a8 = a5.mcDefaultResourcePack.getInputStreamAssets(mojangLogo);
            a5.locationMojangPng = a.getDynamicTextureLocation("logo", new DynamicTexture(ImageIO.read(a8)));
            a.deleteTexture(a5.locationMojangPng);
        }
        catch (IOException a9) {
            try {
                logger.error(new StringBuilder().insert(0, "Unable to load logo: ").append(mojangLogo).toString(), (Throwable)a9);
            }
            catch (Throwable throwable) {
                IOUtils.closeQuietly(a8);
                throw throwable;
            }
            IOUtils.closeQuietly((InputStream)a8);
        }
        IOUtils.closeQuietly((InputStream)a8);
        Tessellator a10 = Tessellator.getInstance();
        WorldRenderer worldRenderer = a10.getWorldRenderer();
        void v0 = a3;
        Minecraft minecraft = a5;
        void v2 = a3;
        v2.begin(7, DefaultVertexFormats.POSITION_NORMAL);
        v2.pos(0.0, a5.tempDisplayHeight, 0.0).tex(0.0, 0.0).color(255, 255, 255, 255).noColor();
        a3.pos(minecraft.leftClickCounter, a5.tempDisplayHeight, 0.0).tex(0.0, 0.0).color(255, 255, 255, 255).noColor();
        v0.pos(minecraft.leftClickCounter, 0.0, 0.0).tex(0.0, 0.0).color(255, 255, 255, 255).noColor();
        v0.pos(0.0, 0.0, 0.0).tex(0.0, 0.0).color(255, 255, 255, 255).noColor();
        a10.<clinit>();
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
        int a11 = 256;
        int n = 256;
        Minecraft minecraft2 = a5;
        minecraft2.func_181536_a((a6.getScaledWidth() - a11) / 2, (a6.getScaleFactor() - a2) / 2, 0, 0, a11, (int)a2, 255, 255, 255, 255);
        GlStateManager.disableAlpha();
        GlStateManager.disableCull();
        void v4 = a4;
        v4.checkFramebufferComplete();
        v4.framebufferRender(a6.getScaledWidth() * a7, a6.getScaleFactor() * a7);
        GlStateManager.disableTexture2D();
        GlStateManager.alphaFunc(516, 0.1f);
        minecraft2.startGame();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void dispatchKeypresses() {
        Minecraft minecraft;
        Minecraft a;
        a.enableGLErrorChecking = true;
        try {
            a.setInitialDisplayMode();
            minecraft = a;
        }
        catch (Throwable a2) {
            CrashReport a3 = CrashReport.makeCrashReport(a2, "Initializing game");
            a3.makeCategory("Initialization");
            Minecraft minecraft2 = a;
            minecraft2.displayCrashReport(minecraft2.addGraphicsAndWorldToCrashReport(a3));
            return;
        }
        {
            while (minecraft.enableGLErrorChecking) {
                if (!a.jvm64bit || a.crashReporter == null) {
                    try {
                        a.runTick();
                        minecraft = a;
                    }
                    catch (OutOfMemoryError a2) {
                        Minecraft minecraft3 = a;
                        minecraft3.setWindowIcon();
                        minecraft = a;
                        minecraft3.displayGuiScreen(new GuiMemoryErrorScreen());
                        System.gc();
                    }
                    continue;
                }
                Minecraft minecraft4 = a;
                minecraft4.displayCrashReport(minecraft4.crashReporter);
                minecraft = a;
            }
        }
        a.initStream();
    }

    public Session getSession() {
        Minecraft a;
        return a.session;
    }

    public void setServerData(ServerData a) {
        a.currentServerData = a;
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

    @Override
    public void addServerTypeToSnooper(PlayerUsageSnooper a) {
        Minecraft a2;
        PlayerUsageSnooper playerUsageSnooper = a;
        PlayerUsageSnooper playerUsageSnooper2 = a;
        PlayerUsageSnooper playerUsageSnooper3 = a;
        playerUsageSnooper3.addClientStat("opengl_version", GL11.glGetString((int)7938));
        playerUsageSnooper3.addClientStat("opengl_vendor", GL11.glGetString((int)7936));
        playerUsageSnooper2.addClientStat("client_brand", ClientBrandRetriever.getClientModName());
        playerUsageSnooper.addClientStat("launched_version", a2.serverName);
        ContextCapabilities a3 = GLContext.getCapabilities();
        playerUsageSnooper2.addClientStat("gl_caps[ARB_arrays_of_arrays]", a3.GL_ARB_arrays_of_arrays);
        playerUsageSnooper.addClientStat("gl_caps[ARB_base_instance]", a3.GL_ARB_base_instance);
        playerUsageSnooper.addClientStat("gl_caps[ARB_blend_func_extended]", a3.GL_ARB_blend_func_extended);
        playerUsageSnooper.addClientStat("gl_caps[ARB_clear_buffer_object]", a3.GL_ARB_clear_buffer_object);
        playerUsageSnooper.addClientStat("gl_caps[ARB_color_buffer_float]", a3.GL_ARB_color_buffer_float);
        playerUsageSnooper.addClientStat("gl_caps[ARB_compatibility]", a3.GL_ARB_compatibility);
        playerUsageSnooper.addClientStat("gl_caps[ARB_compressed_texture_pixel_storage]", a3.GL_ARB_compressed_texture_pixel_storage);
        playerUsageSnooper.addClientStat("gl_caps[ARB_compute_shader]", a3.GL_ARB_compute_shader);
        playerUsageSnooper.addClientStat("gl_caps[ARB_copy_buffer]", a3.GL_ARB_copy_buffer);
        playerUsageSnooper.addClientStat("gl_caps[ARB_copy_image]", a3.GL_ARB_copy_image);
        playerUsageSnooper.addClientStat("gl_caps[ARB_depth_buffer_float]", a3.GL_ARB_depth_buffer_float);
        playerUsageSnooper.addClientStat("gl_caps[ARB_compute_shader]", a3.GL_ARB_compute_shader);
        playerUsageSnooper.addClientStat("gl_caps[ARB_copy_buffer]", a3.GL_ARB_copy_buffer);
        playerUsageSnooper.addClientStat("gl_caps[ARB_copy_image]", a3.GL_ARB_copy_image);
        playerUsageSnooper.addClientStat("gl_caps[ARB_depth_buffer_float]", a3.GL_ARB_depth_buffer_float);
        playerUsageSnooper.addClientStat("gl_caps[ARB_depth_clamp]", a3.GL_ARB_depth_clamp);
        playerUsageSnooper.addClientStat("gl_caps[ARB_depth_texture]", a3.GL_ARB_depth_texture);
        playerUsageSnooper.addClientStat("gl_caps[ARB_draw_buffers]", a3.GL_ARB_draw_buffers);
        playerUsageSnooper.addClientStat("gl_caps[ARB_draw_buffers_blend]", a3.GL_ARB_draw_buffers_blend);
        playerUsageSnooper.addClientStat("gl_caps[ARB_draw_elements_base_vertex]", a3.GL_ARB_draw_elements_base_vertex);
        playerUsageSnooper.addClientStat("gl_caps[ARB_draw_indirect]", a3.GL_ARB_draw_indirect);
        playerUsageSnooper.addClientStat("gl_caps[ARB_draw_instanced]", a3.GL_ARB_draw_instanced);
        playerUsageSnooper.addClientStat("gl_caps[ARB_explicit_attrib_location]", a3.GL_ARB_explicit_attrib_location);
        playerUsageSnooper.addClientStat("gl_caps[ARB_explicit_uniform_location]", a3.GL_ARB_explicit_uniform_location);
        playerUsageSnooper.addClientStat("gl_caps[ARB_fragment_layer_viewport]", a3.GL_ARB_fragment_layer_viewport);
        playerUsageSnooper.addClientStat("gl_caps[ARB_fragment_program]", a3.GL_ARB_fragment_program);
        playerUsageSnooper.addClientStat("gl_caps[ARB_fragment_shader]", a3.GL_ARB_fragment_shader);
        playerUsageSnooper.addClientStat("gl_caps[ARB_fragment_program_shadow]", a3.GL_ARB_fragment_program_shadow);
        playerUsageSnooper.addClientStat("gl_caps[ARB_framebuffer_object]", a3.GL_ARB_framebuffer_object);
        playerUsageSnooper.addClientStat("gl_caps[ARB_framebuffer_sRGB]", a3.GL_ARB_framebuffer_sRGB);
        playerUsageSnooper.addClientStat("gl_caps[ARB_geometry_shader4]", a3.GL_ARB_geometry_shader4);
        playerUsageSnooper.addClientStat("gl_caps[ARB_gpu_shader5]", a3.GL_ARB_gpu_shader5);
        playerUsageSnooper.addClientStat("gl_caps[ARB_half_float_pixel]", a3.GL_ARB_half_float_pixel);
        playerUsageSnooper.addClientStat("gl_caps[ARB_half_float_vertex]", a3.GL_ARB_half_float_vertex);
        playerUsageSnooper.addClientStat("gl_caps[ARB_instanced_arrays]", a3.GL_ARB_instanced_arrays);
        playerUsageSnooper.addClientStat("gl_caps[ARB_map_buffer_alignment]", a3.GL_ARB_map_buffer_alignment);
        playerUsageSnooper.addClientStat("gl_caps[ARB_map_buffer_range]", a3.GL_ARB_map_buffer_range);
        playerUsageSnooper.addClientStat("gl_caps[ARB_multisample]", a3.GL_ARB_multisample);
        playerUsageSnooper.addClientStat("gl_caps[ARB_multitexture]", a3.GL_ARB_multitexture);
        playerUsageSnooper.addClientStat("gl_caps[ARB_occlusion_query2]", a3.GL_ARB_occlusion_query2);
        playerUsageSnooper.addClientStat("gl_caps[ARB_pixel_buffer_object]", a3.GL_ARB_pixel_buffer_object);
        playerUsageSnooper.addClientStat("gl_caps[ARB_seamless_cube_map]", a3.GL_ARB_seamless_cube_map);
        playerUsageSnooper.addClientStat("gl_caps[ARB_shader_objects]", a3.GL_ARB_shader_objects);
        playerUsageSnooper.addClientStat("gl_caps[ARB_shader_stencil_export]", a3.GL_ARB_shader_stencil_export);
        playerUsageSnooper.addClientStat("gl_caps[ARB_shader_texture_lod]", a3.GL_ARB_shader_texture_lod);
        playerUsageSnooper.addClientStat("gl_caps[ARB_shadow]", a3.GL_ARB_shadow);
        playerUsageSnooper.addClientStat("gl_caps[ARB_shadow_ambient]", a3.GL_ARB_shadow_ambient);
        playerUsageSnooper.addClientStat("gl_caps[ARB_stencil_texturing]", a3.GL_ARB_stencil_texturing);
        playerUsageSnooper.addClientStat("gl_caps[ARB_sync]", a3.GL_ARB_sync);
        playerUsageSnooper.addClientStat("gl_caps[ARB_tessellation_shader]", a3.GL_ARB_tessellation_shader);
        playerUsageSnooper.addClientStat("gl_caps[ARB_texture_border_clamp]", a3.GL_ARB_texture_border_clamp);
        playerUsageSnooper.addClientStat("gl_caps[ARB_texture_buffer_object]", a3.GL_ARB_texture_buffer_object);
        playerUsageSnooper.addClientStat("gl_caps[ARB_texture_cube_map]", a3.GL_ARB_texture_cube_map);
        playerUsageSnooper.addClientStat("gl_caps[ARB_texture_cube_map_array]", a3.GL_ARB_texture_cube_map_array);
        playerUsageSnooper.addClientStat("gl_caps[ARB_texture_non_power_of_two]", a3.GL_ARB_texture_non_power_of_two);
        playerUsageSnooper.addClientStat("gl_caps[ARB_uniform_buffer_object]", a3.GL_ARB_uniform_buffer_object);
        playerUsageSnooper.addClientStat("gl_caps[ARB_vertex_blend]", a3.GL_ARB_vertex_blend);
        playerUsageSnooper.addClientStat("gl_caps[ARB_vertex_buffer_object]", a3.GL_ARB_vertex_buffer_object);
        playerUsageSnooper.addClientStat("gl_caps[ARB_vertex_program]", a3.GL_ARB_vertex_program);
        playerUsageSnooper.addClientStat("gl_caps[ARB_vertex_shader]", a3.GL_ARB_vertex_shader);
        playerUsageSnooper.addClientStat("gl_caps[EXT_bindable_uniform]", a3.GL_EXT_bindable_uniform);
        playerUsageSnooper.addClientStat("gl_caps[EXT_blend_equation_separate]", a3.GL_EXT_blend_equation_separate);
        playerUsageSnooper.addClientStat("gl_caps[EXT_blend_func_separate]", a3.GL_EXT_blend_func_separate);
        playerUsageSnooper.addClientStat("gl_caps[EXT_blend_minmax]", a3.GL_EXT_blend_minmax);
        playerUsageSnooper.addClientStat("gl_caps[EXT_blend_subtract]", a3.GL_EXT_blend_subtract);
        playerUsageSnooper.addClientStat("gl_caps[EXT_draw_instanced]", a3.GL_EXT_draw_instanced);
        playerUsageSnooper.addClientStat("gl_caps[EXT_framebuffer_multisample]", a3.GL_EXT_framebuffer_multisample);
        playerUsageSnooper.addClientStat("gl_caps[EXT_framebuffer_object]", a3.GL_EXT_framebuffer_object);
        playerUsageSnooper.addClientStat("gl_caps[EXT_framebuffer_sRGB]", a3.GL_EXT_framebuffer_sRGB);
        playerUsageSnooper.addClientStat("gl_caps[EXT_geometry_shader4]", a3.GL_EXT_geometry_shader4);
        playerUsageSnooper.addClientStat("gl_caps[EXT_gpu_program_parameters]", a3.GL_EXT_gpu_program_parameters);
        playerUsageSnooper.addClientStat("gl_caps[EXT_gpu_shader4]", a3.GL_EXT_gpu_shader4);
        playerUsageSnooper.addClientStat("gl_caps[EXT_multi_draw_arrays]", a3.GL_EXT_multi_draw_arrays);
        playerUsageSnooper.addClientStat("gl_caps[EXT_packed_depth_stencil]", a3.GL_EXT_packed_depth_stencil);
        playerUsageSnooper.addClientStat("gl_caps[EXT_paletted_texture]", a3.GL_EXT_paletted_texture);
        playerUsageSnooper.addClientStat("gl_caps[EXT_rescale_normal]", a3.GL_EXT_rescale_normal);
        playerUsageSnooper.addClientStat("gl_caps[EXT_separate_shader_objects]", a3.GL_EXT_separate_shader_objects);
        playerUsageSnooper.addClientStat("gl_caps[EXT_shader_image_load_store]", a3.GL_EXT_shader_image_load_store);
        playerUsageSnooper.addClientStat("gl_caps[EXT_shadow_funcs]", a3.GL_EXT_shadow_funcs);
        playerUsageSnooper.addClientStat("gl_caps[EXT_shared_texture_palette]", a3.GL_EXT_shared_texture_palette);
        playerUsageSnooper.addClientStat("gl_caps[EXT_stencil_clear_tag]", a3.GL_EXT_stencil_clear_tag);
        playerUsageSnooper.addClientStat("gl_caps[EXT_stencil_two_side]", a3.GL_EXT_stencil_two_side);
        playerUsageSnooper.addClientStat("gl_caps[EXT_stencil_wrap]", a3.GL_EXT_stencil_wrap);
        playerUsageSnooper.addClientStat("gl_caps[EXT_texture_3d]", a3.GL_EXT_texture_3d);
        playerUsageSnooper.addClientStat("gl_caps[EXT_texture_array]", a3.GL_EXT_texture_array);
        playerUsageSnooper.addClientStat("gl_caps[EXT_texture_buffer_object]", a3.GL_EXT_texture_buffer_object);
        playerUsageSnooper.addClientStat("gl_caps[EXT_texture_integer]", a3.GL_EXT_texture_integer);
        playerUsageSnooper.addClientStat("gl_caps[EXT_texture_lod_bias]", a3.GL_EXT_texture_lod_bias);
        playerUsageSnooper.addClientStat("gl_caps[EXT_texture_sRGB]", a3.GL_EXT_texture_sRGB);
        playerUsageSnooper.addClientStat("gl_caps[EXT_vertex_shader]", a3.GL_EXT_vertex_shader);
        playerUsageSnooper.addClientStat("gl_caps[EXT_vertex_weighting]", a3.GL_EXT_vertex_weighting);
        playerUsageSnooper.addClientStat("gl_caps[gl_max_vertex_uniforms]", GL11.glGetInteger((int)35658));
        GL11.glGetError();
        a.addClientStat("gl_caps[gl_max_fragment_uniforms]", GL11.glGetInteger((int)35657));
        GL11.glGetError();
        a.addClientStat("gl_caps[gl_max_vertex_attribs]", GL11.glGetInteger((int)34921));
        GL11.glGetError();
        a.addClientStat("gl_caps[gl_max_vertex_texture_image_units]", GL11.glGetInteger((int)35660));
        GL11.glGetError();
        a.addClientStat("gl_caps[gl_max_texture_image_units]", GL11.glGetInteger((int)34930));
        GL11.glGetError();
        a.addClientStat("gl_caps[gl_max_texture_image_units]", GL11.glGetInteger((int)35071));
        GL11.glGetError();
        a.addClientStat("gl_max_texture_size", Minecraft.getLimitFramerate());
    }

    public ListenableFuture scheduleResourcesRefresh() {
        Minecraft a;
        Minecraft minecraft = this;
        Minecraft minecraft2 = a;
        return minecraft2.addScheduledTask(new Minecraft$8(minecraft2));
    }

    public TextureManager getTextureManager() {
        Minecraft a;
        return a.renderEngine;
    }

    public void setConnectedToRealms(boolean a) {
        a.renderChunksMany = a;
    }

    /*
     * WARNING - void declaration
     */
    private void resize(int n, int n2) {
        Minecraft a;
        void a2;
        void a3;
        a.leftClickCounter = Math.max(1, (int)a3);
        a.tempDisplayHeight = Math.max(1, (int)a2);
        if (a.currentScreen != null) {
            ScaledResolution a4 = new ScaledResolution(a);
            a.currentScreen.setWorldAndResolution(a, a4.getScaledWidth(), a4.getScaleFactor());
        }
        a.loadingScreen = new LoadingScreenRenderer(a);
        a.shutdownMinecraftApplet();
    }
}

