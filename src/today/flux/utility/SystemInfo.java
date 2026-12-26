/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.LWJGLException
 *  org.lwjgl.Sys
 *  org.lwjgl.input.Mouse
 *  org.lwjgl.opengl.Display
 *  org.lwjgl.opengl.DisplayMode
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.opengl.GLContext
 *  org.lwjgl.opengl.PixelFormat
 *  org.lwjgl.util.glu.GLU
 */
package today.flux.utility;

import java.awt.Dimension;
import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Properties;
import java.util.StringTokenizer;
import javax.imageio.ImageIO;
import net.minecraft.client.LoadingScreenRenderer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.resources.IResource;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.resources.IResourcePack;
import net.minecraft.client.resources.ResourcePackRepository$Entry;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.server.integrated.IntegratedServer;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.WorldProvider;
import net.minecraft.world.WorldServer;
import org.lwjgl.LWJGLException;
import org.lwjgl.Sys;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.Display;
import org.lwjgl.opengl.DisplayMode;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GLContext;
import org.lwjgl.opengl.PixelFormat;
import org.lwjgl.util.glu.GLU;
import today.flux.misc.Class264;
import today.flux.misc.Class297;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class SystemInfo {
    public static final Integer integer;
    private static boolean flag;
    private static GameSettings gameSettings;
    public static final Boolean boolean;
    private static boolean flag2;
    public static boolean flag3;
    public static final String text;
    private static Minecraft mc;
    public static final String text2;
    public static String text3;
    private static int intValue;
    public static boolean flag4;
    private static PrintStream printStream;
    public static final String text4;
    public static final Integer integer2;
    public static boolean flag5;
    public static final Float float;
    public static final Integer integer3;
    public static final String text5;
    public static final Float float2;
    public static final Boolean boolean2;
    private static int intValue2;
    public static boolean flag6;
    private static DisplayMode displayMode;
    public static final String text6;
    public static String text7;
    private static long longValue;
    public static final Boolean boolean3;
    public static final Boolean boolean4;
    private static String text8;
    public static String text9;
    private static int intValue3;
    private static Thread thread;
    public static final Integer integer4;
    private static boolean flag7;
    public static final Boolean boolean5;
    public static final Integer integer5;
    private static boolean flag8;

    public static boolean method2470() {
        return SystemInfo.gameSettings.flag33;
    }

    public static WorldServer method2471() {
        if (mc == null) {
            return null;
        }
        WorldClient a = SystemInfo.mc.theWorld;
        if (a == null) {
            return null;
        }
        if (!mc.isCallingFromMinecraftThread()) {
            return null;
        }
        IntegratedServer a2 = mc.getIntegratedServer();
        if (a2 == null) {
            return null;
        }
        WorldProvider a3 = a.provider;
        if (a3 == null) {
            return null;
        }
        int a4 = a3.getAverageGroundLevel();
        try {
            WorldServer a5 = a2.a(a4);
            return a5;
        }
        catch (NullPointerException a6) {
            return null;
        }
    }

    public static int method2472() {
        int a;
        String[] stringArray = new String[3];
        stringArray[0] = "sun.arch.data.model";
        stringArray[1] = "com.ibm.vm.bitmode";
        stringArray[2] = "os.arch";
        String[] a2 = stringArray;
        int n = a = 0;
        while (n < a2.length) {
            String a3 = System.getProperty(a2[a]);
            if (a3 != null && a3.contains("64")) {
                return 64;
            }
            n = ++a;
        }
        return 32;
    }

    public static boolean method2473() {
        if (SystemInfo.gameSettings.intValue15 != 3) {
            return true;
        }
        return false;
    }

    public static IResourcePack[] method2474() {
        Iterator iterator;
        List a = mc.getResourcePackRepository().getRepositoryEntriesAll();
        ArrayList<IResourcePack> a2 = new ArrayList<IResourcePack>();
        Iterator iterator2 = iterator = a.iterator();
        while (iterator2.hasNext()) {
            Object a3 = iterator.next();
            a2.add(((ResourcePackRepository$Entry)a3).getResourcePack());
            iterator2 = iterator;
        }
        ArrayList<IResourcePack> arrayList = a2;
        IResourcePack[] a4 = arrayList.toArray(new IResourcePack[arrayList.size()]);
        return a4;
    }

    public static boolean method2475() {
        return SystemInfo.gameSettings.chatColours;
    }

    public static DisplayMode method2476() {
        return displayMode;
    }

    public static RenderGlobal method2477() {
        if (mc == null) {
            return null;
        }
        return SystemInfo.mc.renderGlobal;
    }

    public static void method2478() {
        if (!flag8 && Display.isCreated()) {
            flag8 = true;
            SystemInfo.method2493();
            SystemInfo.method2519();
        }
    }

    public static String method2479(int[] a) {
        int a2;
        if (a == null) {
            return "";
        }
        StringBuffer a3 = new StringBuffer(a.length * 5);
        int n = a2 = 0;
        while (n < a.length) {
            int a4 = a[a2];
            if (a2 > 0) {
                a3.append(", ");
            }
            a3.append(String.valueOf(a4));
            n = ++a2;
        }
        return a3.toString();
    }

    public static float method2480() {
        return SystemInfo.gameSettings.gammaSetting;
    }

    public static void method2481(String a) {
        printStream.print("[OptiFine] [WARN] ");
        printStream.println(a);
    }

    public static boolean method2482() {
        return SystemInfo.gameSettings.viewBobbing;
    }

    public static boolean method2483() {
        if (SystemInfo.method2565() <= 1) {
            return true;
        }
        return false;
    }

    public static boolean method2484() {
        if (SystemInfo.gameSettings.intValue6 == 0) {
            return SystemInfo.gameSettings.snooperEnabled;
        }
        if (SystemInfo.gameSettings.intValue6 == 2) {
            return true;
        }
        return false;
    }

    public static String method2485(InputStream a) throws IOException {
        return SystemInfo.method2506(a, "ASCII");
    }

    public static boolean method2486() {
        if (SystemInfo.gameSettings.streamCompression == 3) {
            return true;
        }
        return false;
    }

    public static boolean method2487() {
        if (SystemInfo.gameSettings.limitFramerate != 2) {
            return true;
        }
        return false;
    }

    public SystemInfo() {
        SystemInfo a;
    }

    public static float method2488() {
        return float2.floatValue();
    }

    public static String method2489() {
        int a;
        if (mc == null) {
            return "";
        }
        if (mc.getResourcePackRepository() == null) {
            return "";
        }
        IResourcePack[] a2 = SystemInfo.method2474();
        if (a2.length <= 0) {
            return SystemInfo.method2595().getPackName();
        }
        String[] a3 = new String[a2.length];
        int n = a = 0;
        while (n < a2.length) {
            int n2 = a++;
            a3[n2] = a2[n2].getPackName();
            n = a;
        }
        String a22 = SystemInfo.method2546(a3);
        return a22;
    }

    public static void method2490(boolean a) {
        flag = a;
    }

    public static boolean method2491() {
        return SystemInfo.gameSettings.heldItemTooltips;
    }

    public static boolean method2492() {
        if (Thread.currentThread() == thread) {
            return true;
        }
        return false;
    }

    private static void method2493() {
        SystemInfo.method2536("");
        SystemInfo.method2536(SystemInfo.method2543());
        SystemInfo.method2536(new StringBuilder().insert(0, "").append(new Date()).toString());
        SystemInfo.method2536(new StringBuilder().insert(0, "OS: ").append(System.getProperty("os.name")).append(" (").append(System.getProperty("os.arch")).append(") version ").append(System.getProperty("os.version")).toString());
        SystemInfo.method2536(new StringBuilder().insert(0, "Java: ").append(System.getProperty("java.version")).append(", ").append(System.getProperty("java.vendor")).toString());
        SystemInfo.method2536(new StringBuilder().insert(0, "VM: ").append(System.getProperty("java.vm.name")).append(" (").append(System.getProperty("java.vm.info")).append("), ").append(System.getProperty("java.vm.vendor")).toString());
        SystemInfo.method2536(new StringBuilder().insert(0, "LWJGL: ").append(Sys.getVersion()).toString());
        text3 = GL11.glGetString((int)7938);
        text9 = GL11.glGetString((int)7937);
        text7 = GL11.glGetString((int)7936);
        SystemInfo.method2536(new StringBuilder().insert(0, "OpenGL: ").append(text9).append(", version ").append(text3).append(", ").append(text7).toString());
        SystemInfo.method2536(new StringBuilder().insert(0, "OpenGL Version: ").append(SystemInfo.method2542()).toString());
        if (!GLContext.getCapabilities().OpenGL12) {
            SystemInfo.method2536("OpenGL Mipmap levels: Not available (GL12.GL_TEXTURE_MAX_LEVEL)");
        }
        if (!(flag3 = GLContext.getCapabilities().GL_NV_fog_distance)) {
            SystemInfo.method2536("OpenGL Fancy fog: Not available (GL_NV_fog_distance)");
        }
        if (!(flag4 = GLContext.getCapabilities().GL_ARB_occlusion_query)) {
            SystemInfo.method2536("OpenGL Occlussion culling: Not available (GL_ARB_occlusion_query)");
        }
        int a = Minecraft.getLimitFramerate();
        SystemInfo.method2513(new StringBuilder().insert(0, "Maximum texture size: ").append(a).append("x").append(a).toString());
    }

    public static boolean method2494() {
        return SystemInfo.gameSettings.flag4;
    }

    public static int method2495() {
        if (gameSettings == null) {
            return 10;
        }
        return SystemInfo.gameSettings.intValue10;
    }

    public static boolean method2496() {
        return SystemInfo.gameSettings.forceUnicodeFont;
    }

    public static boolean method2497() {
        return SystemInfo.gameSettings.flag27;
    }

    public static TextureManager method2498() {
        return mc.getTextureManager();
    }

    public static boolean method2499() {
        if (SystemInfo.gameSettings.intValue19 == 1) {
            return true;
        }
        return false;
    }

    public static boolean method2500() {
        return SystemInfo.gameSettings.flag32;
    }

    public static boolean method2501() {
        if (SystemInfo.gameSettings.intValue12 == 3) {
            return true;
        }
        return false;
    }

    public static boolean method2502() {
        return SystemInfo.gameSettings.flag30;
    }

    public static boolean method2503() {
        return SystemInfo.gameSettings.flag16;
    }

    public static boolean method2504() {
        if (SystemInfo.gameSettings.ambientOcclusion == 3) {
            return true;
        }
        return false;
    }

    public static boolean method2505() {
        return SystemInfo.gameSettings.flag34;
    }

    public static String method2506(InputStream a, String a2) throws IOException {
        InputStreamReader a3 = new InputStreamReader(a, a2);
        BufferedReader a4 = new BufferedReader(a3);
        StringBuffer a5 = new StringBuffer();
        BufferedReader bufferedReader = a4;
        String a6;
        while ((a6 = bufferedReader.readLine()) != null) {
            a5.append(a6);
            a5.append("\n");
            bufferedReader = a4;
        }
        return a5.toString();
    }

    private static String[] method2507(String a) {
        if (a != null && a.length() > 0) {
            int a2;
            String string = a;
            String a3 = string.substring(0, 1);
            if (string.length() <= 1) {
                String[] stringArray = new String[3];
                stringArray[0] = a3;
                stringArray[1] = "";
                stringArray[2] = "";
                return stringArray;
            }
            int n = a2 = 1;
            while (n < a.length() && Character.isDigit(a.charAt(a2))) {
                n = ++a2;
            }
            String a4 = a.substring(1, a2);
            if (a2 >= a.length()) {
                String[] stringArray = new String[3];
                stringArray[0] = a3;
                stringArray[1] = a4;
                stringArray[2] = "";
                return stringArray;
            }
            String a5 = a.substring(a2);
            String[] stringArray = new String[3];
            stringArray[0] = a3;
            stringArray[1] = a4;
            stringArray[2] = a5;
            return stringArray;
        }
        String[] stringArray = new String[3];
        stringArray[0] = "";
        stringArray[1] = "";
        stringArray[2] = "";
        return stringArray;
    }

    public static int method2508() {
        if (System.getenv("ProgramFiles(X86)") != null) {
            return 64;
        }
        return 32;
    }

    public static String[] method2509() {
        int a;
        DisplayMode[] a2 = SystemInfo.method2612();
        String[] a3 = new String[a2.length];
        int n = a = 0;
        while (n < a2.length) {
            DisplayMode a4 = a2[a];
            String a5 = new StringBuilder().insert(0, "").append(a4.getWidth()).append("x").append(a4.getHeight()).toString();
            a3[a++] = a5;
            n = a;
        }
        return a3;
    }

    public static boolean method2510() {
        if (SystemInfo.method2488() > float2.floatValue() + 1.0E-5f) {
            return true;
        }
        return false;
    }

    public static float method2511(float a, float a2, float a3) {
        if (a < a2) {
            return a2;
        }
        if (a > a3) {
            return a3;
        }
        return a;
    }

    public static boolean method2512() {
        if (SystemInfo.gameSettings.intValue21 != 2) {
            return true;
        }
        return false;
    }

    public static void method2513(String a) {
        printStream.print("[OptiFine] ");
        printStream.println(a);
    }

    public static void method2514(GameSettings a) {
        gameSettings = a;
        mc = Minecraft.getMinecraft();
        displayMode = Display.getDesktopDisplayMode();
        SystemInfo.method2532();
    }

    public static boolean method2515() {
        return false;
    }

    public static IResource method2516(ResourceLocation a) throws IOException {
        return mc.getResourceManager().getResource(a);
    }

    public static boolean method2517() {
        return SystemInfo.gameSettings.hideGUI;
    }

    public static boolean method2518() {
        return SystemInfo.gameSettings.flag31;
    }

    private static void method2519() {
        new Class264().start();
    }

    public static InputStream method2520(IResourceManager a, ResourceLocation a2) throws IOException {
        IResource a3 = a.getResource(a2);
        if (a3 == null) {
            return null;
        }
        return a3.getInputStream();
    }

    public static boolean method2521(ResourceLocation a) {
        block3: {
            try {
                IResource a2 = SystemInfo.method2516(a);
                if (a2 == null) break block3;
                return true;
            }
            catch (IOException a3) {
                return false;
            }
        }
        boolean bl = false;
        return bl;
    }

    public static int method2522(int a, int a2, int a3) {
        if (a < a2) {
            return a2;
        }
        if (a > a3) {
            return a3;
        }
        return a;
    }

    public static int method2523(int a) {
        a = a ^ 0x3D ^ a >> 16;
        a += a << 3;
        a ^= a >> 4;
        a *= 668265261;
        a ^= a >> 15;
        return a;
    }

    public static String method2524() {
        return text8;
    }

    public static boolean method2525() {
        return SystemInfo.gameSettings.smoothCamera;
    }

    public static boolean method2526() {
        return SystemInfo.gameSettings.flag6;
    }

    public static boolean method2527(ResourceLocation a) {
        if (SystemInfo.method2570(a) == SystemInfo.method2595()) {
            return true;
        }
        return false;
    }

    public static boolean method2528() {
        if (SystemInfo.gameSettings.intValue9 == 0) {
            return SystemInfo.gameSettings.snooperEnabled;
        }
        if (SystemInfo.gameSettings.intValue9 == 2) {
            return true;
        }
        return false;
    }

    public static boolean method2529() {
        if (SystemInfo.gameSettings.intValue22 == 0) {
            return SystemInfo.gameSettings.snooperEnabled;
        }
        if (SystemInfo.gameSettings.intValue22 == 2) {
            return true;
        }
        return false;
    }

    public static boolean method2530() {
        return false;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void method2531() {
        try {
            if (mc.isUnicode()) {
                if (flag7) {
                    return;
                }
                flag7 = true;
                flag2 = false;
                DisplayMode a = Display.getDisplayMode();
                Dimension a2 = SystemInfo.method2617();
                if (a2 == null) {
                    return;
                }
                if (a.getWidth() == a2.width && a.getHeight() == a2.height) {
                    return;
                }
                DisplayMode a3 = SystemInfo.method2545(a2);
                if (a3 == null) {
                    return;
                }
                Display.setDisplayMode((DisplayMode)a3);
                SystemInfo.mc.leftClickCounter = Display.getDisplayMode().getWidth();
                SystemInfo.mc.tempDisplayHeight = Display.getDisplayMode().getHeight();
                if (SystemInfo.mc.leftClickCounter <= 0) {
                    SystemInfo.mc.leftClickCounter = 1;
                }
                if (SystemInfo.mc.tempDisplayHeight <= 0) {
                    SystemInfo.mc.tempDisplayHeight = 1;
                }
                if (SystemInfo.mc.currentScreen != null) {
                    ScaledResolution scaledResolution = new ScaledResolution(mc);
                    int a4 = scaledResolution.getScaledWidth();
                    int a5 = scaledResolution.getScaleFactor();
                    SystemInfo.mc.currentScreen.onResize(mc, a4, a5);
                }
                SystemInfo.mc.loadingScreen = new LoadingScreenRenderer(mc);
                SystemInfo.method2580();
                Display.setFullscreen((boolean)true);
                SystemInfo.mc.gameSettings.method2906();
                GlStateManager.disableNormalize();
                return;
            }
            if (flag2) {
                return;
            }
            flag2 = true;
            flag7 = false;
            SystemInfo.mc.gameSettings.method2906();
            Display.update();
            GlStateManager.disableNormalize();
            Display.setResizable((boolean)false);
            Display.setResizable((boolean)true);
            return;
        }
        catch (Exception a) {
            a.printStackTrace();
            return;
        }
    }

    public static void method2532() {
        intValue = Runtime.getRuntime().availableProcessors();
    }

    public static IResourceManager method2533() {
        return mc.getResourceManager();
    }

    public static boolean method2534() {
        return SystemInfo.gameSettings.flag20;
    }

    public static String method2535(File a) throws IOException {
        return SystemInfo.method2506(new FileInputStream(a), "ASCII");
    }

    public static void method2536(String a) {
        SystemInfo.method2513(a);
    }

    private static int method2537() {
        if (!GLContext.getCapabilities().OpenGL11) {
            return 10;
        }
        if (!GLContext.getCapabilities().OpenGL12) {
            return 11;
        }
        if (!GLContext.getCapabilities().OpenGL13) {
            return 12;
        }
        if (!GLContext.getCapabilities().OpenGL14) {
            return 13;
        }
        if (!GLContext.getCapabilities().OpenGL15) {
            return 14;
        }
        if (!GLContext.getCapabilities().OpenGL20) {
            return 15;
        }
        if (!GLContext.getCapabilities().OpenGL21) {
            return 20;
        }
        if (!GLContext.getCapabilities().OpenGL30) {
            return 21;
        }
        if (!GLContext.getCapabilities().OpenGL31) {
            return 30;
        }
        if (!GLContext.getCapabilities().OpenGL32) {
            return 31;
        }
        if (!GLContext.getCapabilities().OpenGL33) {
            return 32;
        }
        if (!GLContext.getCapabilities().OpenGL40) {
            return 33;
        }
        return 40;
    }

    static {
        text5 = "OptiFine";
        text = "1.8.8";
        text2 = "HD_U";
        text4 = "E1";
        text6 = "OptiFine_1.8.8_HD_U_E1";
        text8 = null;
        flag = false;
        text3 = null;
        text9 = null;
        text7 = null;
        flag3 = false;
        flag4 = false;
        gameSettings = null;
        mc = null;
        flag8 = false;
        thread = null;
        displayMode = null;
        intValue2 = 0;
        intValue = 0;
        flag6 = false;
        intValue3 = 0;
        flag5 = false;
        flag7 = false;
        flag2 = false;
        printStream = new PrintStream(new FileOutputStream(FileDescriptor.out));
        boolean3 = true;
        float = Float.valueOf(0.2f);
        boolean2 = false;
        boolean = false;
        integer4 = 0;
        integer5 = 9984;
        float2 = Float.valueOf(0.1f);
        boolean4 = false;
        integer3 = 0;
        integer2 = 25;
        integer = 3;
        boolean5 = false;
        longValue = System.currentTimeMillis();
    }

    public static int method2538() {
        return 64;
    }

    public static boolean method2539() {
        if (SystemInfo.gameSettings.limitFramerate == 1) {
            return true;
        }
        return false;
    }

    public static boolean method2540() {
        if (SystemInfo.gameSettings.streamCompression == 0) {
            return SystemInfo.gameSettings.snooperEnabled;
        }
        if (SystemInfo.gameSettings.streamCompression == 2) {
            return true;
        }
        return false;
    }

    public static boolean method2541() {
        if (SystemInfo.gameSettings.intValue28 == 0) {
            return SystemInfo.gameSettings.snooperEnabled;
        }
        if (SystemInfo.gameSettings.intValue28 == 2) {
            return true;
        }
        return false;
    }

    public static String method2542() {
        int a = SystemInfo.method2537();
        return new StringBuilder().insert(0, "").append(a / 10).append(".").append(a % 10).toString();
    }

    public static String method2543() {
        return "OptiFine_1.8.8_HD_U_E1";
    }

    public static boolean method2544() {
        if (SystemInfo.gameSettings.intValue15 == 2) {
            return true;
        }
        return false;
    }

    public static DisplayMode method2545(Dimension a) throws LWJGLException {
        int a2;
        DisplayMode[] a3 = Display.getAvailableDisplayModes();
        int n = a2 = 0;
        while (n < a3.length) {
            DisplayMode a4 = a3[a2];
            if (a4.getWidth() == a.width && a4.getHeight() == a.height && (displayMode == null || a4.getBitsPerPixel() == displayMode.getBitsPerPixel() && a4.getFrequency() == displayMode.getFrequency())) {
                return a4;
            }
            n = ++a2;
        }
        return displayMode;
    }

    public static String method2546(Object[] a) {
        int a2;
        if (a == null) {
            return "";
        }
        StringBuffer a3 = new StringBuffer(a.length * 5);
        int n = a2 = 0;
        while (n < a.length) {
            Object a4 = a[a2];
            if (a2 > 0) {
                a3.append(", ");
            }
            a3.append(String.valueOf(a4));
            n = ++a2;
        }
        return a3.toString();
    }

    public static void method2547(String a) {
        text8 = a;
    }

    public static void method2548() {
        SystemInfo.method2532();
        int a = 8;
        if (SystemInfo.method2483()) {
            if (SystemInfo.method2577()) {
                thread.setPriority(10);
                SystemInfo.method2575("Server thread", 1);
                return;
            }
            thread.setPriority(5);
            SystemInfo.method2575("Server thread", 5);
            return;
        }
        thread.setPriority(10);
        SystemInfo.method2575("Server thread", 5);
    }

    public static int method2549() {
        return SystemInfo.gameSettings.streamMicToggleBehavior;
    }

    public static InputStream method2550(ResourceLocation a) throws IOException {
        return SystemInfo.method2520(mc.getResourceManager(), a);
    }

    public static String method2551(String a, int a2, char a3) {
        StringBuffer a4;
        if (a == null) {
            a = "";
        }
        if (a.length() >= a2) {
            return a;
        }
        StringBuffer stringBuffer = a4 = new StringBuffer(a);
        while (stringBuffer.length() < a2) {
            StringBuffer stringBuffer2 = a4;
            stringBuffer = stringBuffer2;
            stringBuffer2.append(a3);
        }
        return a4.toString();
    }

    /*
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    public static int method2552() {
        if (gameSettings == null) {
            return integer5;
        }
        switch (SystemInfo.gameSettings.intValue4) {
            case 0: {
                return 9986;
            }
            case 1: {
                return 9986;
            }
            case 2: {
                if (!SystemInfo.method2601()) return 9986;
                return 9985;
            }
            case 3: {
                if (!SystemInfo.method2601()) return 9986;
                return 9987;
            }
        }
        return 9986;
    }

    public static boolean method2553() {
        return SystemInfo.gameSettings.enableVsync;
    }

    public static boolean method2554() {
        return SystemInfo.gameSettings.flag19;
    }

    public static boolean method2555() {
        return SystemInfo.gameSettings.showInventoryAchievementHint;
    }

    public static void method2556(String a) {
        printStream.print("[OptiFine] [ERROR] ");
        printStream.println(a);
    }

    public static boolean method2557() {
        return SystemInfo.gameSettings.entityShadows;
    }

    public static boolean method2558() {
        if (SystemInfo.gameSettings.intValue19 == 3) {
            return true;
        }
        return false;
    }

    public static boolean method2559() {
        if (SystemInfo.gameSettings.overrideWidth == 2) {
            return true;
        }
        return false;
    }

    public static boolean method2560(int a, int a2, int a3) {
        if (a >= a2 && a <= a3) {
            return true;
        }
        return false;
    }

    public static float method2561(String a, float a2) {
        block3: {
            try {
                if (a != null) break block3;
                return a2;
            }
            catch (NumberFormatException a3) {
                return a2;
            }
        }
        return Float.parseFloat(a);
    }

    public static void method2562(String a) {
        int a2 = GL11.glGetError();
        if (a2 != 0) {
            String a3 = GLU.gluErrorString((int)a2);
            SystemInfo.method2556(new StringBuilder().insert(0, "OpenGlError: ").append(a2).append(" (").append(a3).append("), at: ").append(a).toString());
        }
    }

    public static boolean method2563() {
        return SystemInfo.gameSettings.flag5;
    }

    public static boolean method2564() {
        return flag3;
    }

    public static int method2565() {
        return intValue;
    }

    public static int method2566(String a, String a2) {
        String[] a3 = SystemInfo.method2507(a);
        String[] a4 = SystemInfo.method2507(a2);
        String a5 = a3[0];
        String a6 = a4[0];
        if (!a5.equals(a6)) {
            return a5.compareTo(a6);
        }
        int a7 = SystemInfo.method2578(a3[1], -1);
        int a8 = SystemInfo.method2578(a4[1], -1);
        if (a7 != a8) {
            return a7 - a8;
        }
        String a9 = a3[2];
        String a10 = a4[2];
        return a9.compareTo(a10);
    }

    public static void method2567(long a) {
        try {
            Thread.currentThread();
            Thread.sleep(a);
            return;
        }
        catch (InterruptedException a2) {
            a2.printStackTrace();
            return;
        }
    }

    public static boolean method2568() {
        return SystemInfo.gameSettings.flag;
    }

    public static boolean method2569() {
        if (SystemInfo.gameSettings.intValue12 != 0) {
            if (SystemInfo.gameSettings.intValue12 == 2) {
                return true;
            }
            return false;
        }
        if (intValue3 != 0) {
            if (intValue3 == 2) {
                return true;
            }
            return false;
        }
        return SystemInfo.gameSettings.snooperEnabled;
    }

    public static IResourcePack method2570(ResourceLocation a) {
        int a2;
        IResourcePack[] a3 = SystemInfo.method2474();
        int n = a2 = a3.length - 1;
        while (n >= 0) {
            IResourcePack a4 = a3[a2];
            if (a4.resourceExists(a)) {
                return a4;
            }
            n = --a2;
        }
        if (SystemInfo.method2595().resourceExists(a)) {
            return SystemInfo.method2595();
        }
        return null;
    }

    public static boolean method2571() {
        return flag;
    }

    public static boolean method2572() {
        return SystemInfo.gameSettings.flag3;
    }

    public static boolean method2573() {
        if (SystemInfo.gameSettings.overrideWidth != 3) {
            return true;
        }
        return false;
    }

    public static boolean method2574() {
        return flag4;
    }

    /*
     * WARNING - void declaration
     */
    private static void method2575(String a, int a2) {
        ThreadGroup a3;
        block5: {
            a3 = Thread.currentThread().getThreadGroup();
            if (a3 != null) break block5;
            return;
        }
        try {
            void a4;
            Thread[] a5 = new Thread[(a3.activeCount() + 10) * 2];
            a3.enumerate(a5, false);
            boolean bl = false;
            while (a4 < a5.length) {
                Thread a6 = a5[a4];
                if (a6 != null && a6.getName().startsWith(a)) {
                    a6.setPriority(a2);
                }
                ++a4;
            }
        }
        catch (Throwable a7) {
            SystemInfo.method2513(new StringBuilder().insert(0, a7.getClass().getName()).append(": ").append(a7.getMessage()).toString());
        }
    }

    private static boolean method2576() {
        if (Mouse.isButtonDown((int)0)) {
            return true;
        }
        return Mouse.isButtonDown((int)1);
    }

    public static boolean method2577() {
        return SystemInfo.gameSettings.flag24;
    }

    public static int method2578(String a, int a2) {
        block3: {
            try {
                if (a != null) break block3;
                return a2;
            }
            catch (NumberFormatException a3) {
                return a2;
            }
        }
        return Integer.parseInt(a);
    }

    public static boolean method2579(IResourceManager a, ResourceLocation a2) {
        block3: {
            try {
                IResource a3 = a.getResource(a2);
                if (a3 == null) break block3;
                return true;
            }
            catch (IOException a4) {
                return false;
            }
        }
        boolean bl = false;
        return bl;
    }

    public static void method2580() {
        mc.getFramebuffer().createFramebuffer(SystemInfo.mc.leftClickCounter, SystemInfo.mc.tempDisplayHeight);
        if (SystemInfo.mc.entityRenderer != null) {
            SystemInfo.mc.entityRenderer.updateShaderGroupSize(SystemInfo.mc.leftClickCounter, SystemInfo.mc.tempDisplayHeight);
        }
    }

    public static String method2581(String a, int a2, char a3) {
        StringBuffer a4;
        if (a == null) {
            a = "";
        }
        if (a.length() >= a2) {
            return a;
        }
        StringBuffer stringBuffer = a4 = new StringBuffer(a);
        while (stringBuffer.length() < a2 - a.length()) {
            StringBuffer stringBuffer2 = a4;
            stringBuffer = stringBuffer2;
            stringBuffer2.append(a3);
        }
        return new StringBuilder().insert(0, a4.toString()).append(a).toString();
    }

    public static void method2582() {
        SystemInfo.method2478();
        intValue2 = SystemInfo.gameSettings.overrideHeight;
        SystemInfo.method2618();
        SystemInfo.method2531();
        thread = Thread.currentThread();
        SystemInfo.method2548();
    }

    public static int method2583(BlockPos a, int a2) {
        int a3 = SystemInfo.method2523(a2 + 37);
        a3 = SystemInfo.method2523(a3 + a.getY());
        a3 = SystemInfo.method2523(a3 + a.getZ());
        a3 = SystemInfo.method2523(a3 + a.getX());
        return a3;
    }

    public static int method2584() {
        return intValue2;
    }

    public static GameSettings method2585() {
        return gameSettings;
    }

    public static String[] method2586(File a) throws IOException {
        BufferedReader a2;
        ArrayList<String> a3 = new ArrayList<String>();
        FileInputStream a4 = new FileInputStream(a);
        InputStreamReader a5 = new InputStreamReader((InputStream)a4, "ASCII");
        BufferedReader bufferedReader = a2 = new BufferedReader(a5);
        while (true) {
            String a6;
            if ((a6 = bufferedReader.readLine()) == null) {
                ArrayList<String> arrayList = a3;
                return arrayList.toArray(new String[arrayList.size()]);
            }
            a3.add(a6);
            bufferedReader = a2;
        }
    }

    public static boolean method2587() {
        return SystemInfo.gameSettings.flag23;
    }

    public static Minecraft method2588() {
        return mc;
    }

    public static String[] method2589(String a, String a2) {
        String[] a3;
        StringTokenizer a4 = new StringTokenizer(a, a2);
        ArrayList<String[]> a5 = new ArrayList<String[]>();
        StringTokenizer stringTokenizer = a4;
        while (stringTokenizer.hasMoreTokens()) {
            StringTokenizer stringTokenizer2 = a4;
            stringTokenizer = stringTokenizer2;
            a3 = stringTokenizer2.nextToken();
            a5.add(a3);
        }
        ArrayList<String[]> arrayList = a5;
        a3 = arrayList.toArray(new String[arrayList.size()]);
        return a3;
    }

    public static boolean method2590() {
        return SystemInfo.gameSettings.flag12;
    }

    public static boolean method2591() {
        if (SystemInfo.gameSettings.ambientOcclusion == 1) {
            return true;
        }
        return false;
    }

    public static Object[] method2592(Object[] a, Object a2) {
        if (a == null) {
            throw new NullPointerException("The given array is NULL");
        }
        int a3 = a.length;
        int a4 = a3 + 1;
        Object[] a5 = (Object[])Array.newInstance(a.getClass().getComponentType(), a4);
        Object[] objectArray = a5;
        System.arraycopy(a, 0, objectArray, 0, a3);
        objectArray[a3] = a2;
        return a5;
    }

    public static float method2593() {
        return SystemInfo.gameSettings.streamKbps;
    }

    public static boolean method2594() {
        return SystemInfo.gameSettings.showLagometer;
    }

    public static IResourcePack method2595() {
        return SystemInfo.mc.getResourcePackRepository().rprDefaultResourcePack;
    }

    public static boolean method2596() {
        return SystemInfo.gameSettings.flag13;
    }

    public static float method2597(float a) {
        if (a < 0.0f) {
            return 0.0f;
        }
        if (a > 1.0f) {
            return 1.0f;
        }
        return a;
    }

    public static boolean method2598(Object a, Object a2) {
        if (a == a2) {
            return true;
        }
        if (a == null) {
            return false;
        }
        return a.equals(a2);
    }

    public static boolean method2599() {
        return SystemInfo.gameSettings.flag36;
    }

    public static boolean method2600() {
        if (SystemInfo.gameSettings.intValue21 == 1) {
            return true;
        }
        return false;
    }

    public static boolean method2601() {
        if (SystemInfo.method2609() > 1) {
            return true;
        }
        if (SystemInfo.method2584() > 0) {
            return true;
        }
        return false;
    }

    public static void method2602() {
        Minecraft a = mc;
        int a2 = Minecraft.method2804();
        String a3 = SystemInfo.method2613(SystemInfo.mc.debugProfilerName);
        int a4 = SystemInfo.mc.renderGlobal.method3264();
        int a5 = SystemInfo.mc.renderGlobal.getFrustumUpdatePosChunkX();
        int a6 = SystemInfo.mc.renderGlobal.getGlSkyList2();
        String a7 = new StringBuilder().insert(0, "").append(a2).append(" fps, C: ").append(a4).append(", E: ").append(a5).append("+").append(a6).append(", U: ").append(a3).toString();
        SystemInfo.mc.standardGalacticFontRenderer.drawString(a7, 2, 2, -2039584);
    }

    /*
     * WARNING - void declaration
     */
    public static Object[] method2603(Object[] a, Object[] a2) {
        void a3;
        if (a == null) {
            throw new NullPointerException("The given array is NULL");
        }
        if (a2.length == 0) {
            return a;
        }
        int a4 = a.length;
        int a5 = a4 + a2.length;
        Object[] objectArray = (Object[])Array.newInstance(a.getClass().getComponentType(), a5);
        System.arraycopy(a, 0, a3, 0, a4);
        System.arraycopy(a2, 0, a3, a4, a2.length);
        return a3;
    }

    public static boolean method2604() {
        return false;
    }

    /*
     * WARNING - void declaration
     */
    public static void method2605() {
        intValue3 = 0;
        IResourceManager a = SystemInfo.method2533();
        if (a != null) {
            String a2;
            block8: {
                void a3;
                InputStream a4;
                block7: {
                    a4 = a.getResource(new ResourceLocation("mcpatcher/color.properties")).getInputStream();
                    if (a4 != null) break block7;
                    return;
                }
                Properties properties = new Properties();
                void v0 = a3;
                v0.load(a4);
                a4.close();
                a2 = v0.getProperty("clouds");
                if (a2 != null) break block8;
                return;
            }
            try {
                SystemInfo.method2513(new StringBuilder().insert(0, "Texture pack clouds: ").append(a2).toString());
                a2 = a2.toLowerCase();
                if (a2.equals("fast")) {
                    intValue3 = 1;
                }
                if (a2.equals("fancy")) {
                    intValue3 = 2;
                    return;
                }
            }
            catch (Exception a4) {
                // empty catch block
            }
        }
    }

    private static Method method2606(Class a, String a2, Object[] a3) {
        int a4;
        Method[] a5 = a.getMethods();
        int n = a4 = 0;
        while (n < a5.length) {
            Method a6 = a5[a4];
            if (a6.getName().equals(a2) && a6.getParameterTypes().length == a3.length) {
                return a6;
            }
            n = ++a4;
        }
        SystemInfo.method2481(new StringBuilder().insert(0, "No method found for: ").append(a.getName()).append(".").append(a2).append("(").append(SystemInfo.method2546(a3)).append(")").toString());
        return null;
    }

    public static boolean method2607() {
        return SystemInfo.gameSettings.chatLinks;
    }

    /*
     * WARNING - void declaration
     */
    private static ByteBuffer method2608(File a) throws IOException {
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

    public static int method2609() {
        return SystemInfo.gameSettings.intValue2;
    }

    public static boolean method2610() {
        if (!SystemInfo.method2483()) {
            return false;
        }
        return SystemInfo.gameSettings.allowBlockAlternatives;
    }

    public static boolean method2611() {
        return SystemInfo.gameSettings.flag28;
    }

    public static DisplayMode[] method2612() {
        Object a;
        ArrayList<DisplayMode> a2;
        try {
            int a3;
            DisplayMode[] a4 = Display.getAvailableDisplayModes();
            a2 = new ArrayList<DisplayMode>();
            int n = a3 = 0;
            while (n < a4.length) {
                a = a4[a3];
                if (displayMode == null || a.getBitsPerPixel() == displayMode.getBitsPerPixel() && a.getFrequency() == displayMode.getFrequency()) {
                    a2.add((DisplayMode)a);
                }
                n = ++a3;
            }
        }
        catch (Exception a5) {
            a5.printStackTrace();
            DisplayMode[] displayModeArray = new DisplayMode[1];
            displayModeArray[0] = displayMode;
            return displayModeArray;
        }
        ArrayList<DisplayMode> arrayList = a2;
        DisplayMode[] a6 = arrayList.toArray(new DisplayMode[arrayList.size()]);
        a = new Class297();
        Arrays.sort(a6, a);
        return a6;
    }

    private static String method2613(String a) {
        int a2 = a.indexOf(40);
        if (a2 < 0) {
            return "";
        }
        int a3 = a.indexOf(32, a2);
        if (a3 < 0) {
            return "";
        }
        return a.substring(a2 + 1, a3);
    }

    public static boolean method2614() {
        block3: {
            block2: {
                if (SystemInfo.gameSettings.intValue19 == 0) break block2;
                if (SystemInfo.gameSettings.intValue19 != 2) break block3;
            }
            return true;
        }
        return false;
    }

    public static boolean method2615() {
        boolean a = SystemInfo.method2576();
        long a2 = System.currentTimeMillis();
        if (a) {
            longValue = a2;
            return true;
        }
        if (a2 - longValue < 100L) {
            return true;
        }
        return false;
    }

    public static boolean method2616() {
        if (!SystemInfo.method2564()) {
            return false;
        }
        if (SystemInfo.gameSettings.ambientOcclusion == 2) {
            return true;
        }
        return false;
    }

    public static Dimension method2617() {
        if (displayMode == null) {
            return null;
        }
        if (gameSettings == null) {
            return new Dimension(displayMode.getWidth(), displayMode.getHeight());
        }
        String a = SystemInfo.gameSettings.language;
        if (a.equals("Default")) {
            return new Dimension(displayMode.getWidth(), displayMode.getHeight());
        }
        String[] a2 = SystemInfo.method2589(a, " x");
        if (a2.length < 2) {
            return new Dimension(displayMode.getWidth(), displayMode.getHeight());
        }
        return new Dimension(SystemInfo.method2578(a2[0], -1), SystemInfo.method2578(a2[1], -1));
    }

    public static void method2618() {
        if (SystemInfo.method2584() > 0) {
            int a = SystemInfo.method2584();
            DisplayMode a2 = Display.getDisplayMode();
            SystemInfo.method2513(new StringBuilder().insert(0, "FSAA Samples: ").append(a).toString());
            try {
                Display.destroy();
                Display.setDisplayMode((DisplayMode)a2);
                Display.create((PixelFormat)new PixelFormat().withDepthBits(24).withSamples(a));
                Display.setResizable((boolean)false);
                Display.setResizable((boolean)true);
                return;
            }
            catch (LWJGLException a3) {
                SystemInfo.method2481(new StringBuilder().insert(0, "Error setting FSAA: ").append(a).append("x").toString());
                a3.printStackTrace();
                try {
                    Display.setDisplayMode((DisplayMode)a2);
                    Display.create((PixelFormat)new PixelFormat().withDepthBits(24));
                    Display.setResizable((boolean)false);
                    Display.setResizable((boolean)true);
                    return;
                }
                catch (LWJGLException a4) {
                    a4.printStackTrace();
                    try {
                        Display.setDisplayMode((DisplayMode)a2);
                        Display.create();
                        Display.setResizable((boolean)false);
                        Display.setResizable((boolean)true);
                        return;
                    }
                    catch (LWJGLException a5) {
                        a5.printStackTrace();
                    }
                }
            }
        }
    }
}

