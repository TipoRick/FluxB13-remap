/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableSet
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 *  com.google.common.collect.Sets
 *  com.google.gson.Gson
 *  org.apache.commons.lang3.ArrayUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.lwjgl.input.Keyboard
 *  org.lwjgl.input.Mouse
 *  org.lwjgl.opengl.Display
 */
package net.minecraft.client.settings;

import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.google.gson.Gson;
import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.lang.reflect.ParameterizedType;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.SoundCategory;
import net.minecraft.client.gui.GuiNewChat;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.settings.GameSettings$1;
import net.minecraft.client.settings.GameSettings$2;
import net.minecraft.client.settings.GameSettings$Options;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.client.stream.TwitchStream;
import net.minecraft.entity.player.EntityPlayer$EnumChatVisibility;
import net.minecraft.entity.player.EnumPlayerModelParts;
import net.minecraft.network.play.client.C15PacketClientSettings;
import net.minecraft.util.MathHelper;
import net.minecraft.world.EnumDifficulty;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.Display;
import today.flux.misc.Class1103;
import today.flux.misc.Class122;
import today.flux.misc.Class1893;
import today.flux.misc.Class2283;
import today.flux.misc.Class2827;
import today.flux.utility.ReflectionUtil;
import today.flux.utility.SystemInfo;

public class GameSettings {
    public boolean invertMouse;
    public boolean viewBobbing;
    public static final int renderDistanceChunks = 2;
    public float mouseSensitivity;
    public boolean anaglyph;
    public KeyBinding keyBindForward;
    public boolean fboEnable;
    public int limitFramerate;
    public static final int clouds = 0;
    public boolean fancyGraphics;
    public boolean chatColours;
    public EntityPlayer$EnumChatVisibility chatVisibility;
    private Map mapSoundLevels;
    public KeyBinding keyBindLeft;
    public boolean chatLinks;
    public KeyBinding keyBindBack;
    public int ambientOcclusion;
    public boolean chatLinksPrompt;
    public KeyBinding keyBindRight;
    public int overrideWidth;
    public KeyBinding keyBindJump;
    public boolean snooperEnabled;
    public boolean fullScreen;
    private static final Logger logger;
    public float chatOpacity;
    private static final Gson gson;
    public int overrideHeight;
    public boolean enableVsync;
    public boolean useVbo;
    public boolean allowBlockAlternatives;
    public float chatScale;
    public boolean reducedDebugInfo;
    public int mipmapLevels;
    public static final String streamPreferredServer;
    public int streamCompression;
    public int streamChatEnabled;
    public boolean hideServerAddress;
    public int streamChatUserFilter;
    public KeyBinding keyBindSneak;
    public float chatWidth;
    public boolean advancedItemTooltips;
    public boolean pauseOnLostFocus;
    public boolean touchscreen;
    public int streamMicToggleBehavior;
    public KeyBinding keyBindSprint;
    private static final String[] GUISCALES;
    public float chatHeightUnfocused;
    public boolean heldItemTooltips;
    public static final int thirdPersonView = 1;
    public float chatHeightFocused;
    public KeyBinding keyBindInventory;
    public KeyBinding keyBindUseItem;
    public boolean showInventoryAchievementHint;
    private File optionsFile;
    private static final String[] PARTICLES;
    public boolean streamSendMetadata;
    public boolean useNativeTransport;
    public KeyBinding keyBindDrop;
    public static final int guiScale = 0;
    public static final int particleSetting = 2;
    public static final int intValue = 1;
    public int intValue2;
    public static final int intValue3 = 2;
    public KeyBinding[] keyBindsHotbar;
    public boolean entityShadows;
    public List resourcePacks;
    private final Set setModelParts;
    public int intValue4;
    public String lastServer;
    public int intValue5;
    public int intValue6;
    public boolean hideGUI;
    public int intValue7;
    public boolean showDebugInfo;
    public KeyBinding keyBindAttack;
    public KeyBinding keyBindPickBlock;
    public int intValue8;
    public boolean showDebugProfilerChart;
    public int intValue9;
    public KeyBinding keyBindChat;
    public KeyBinding keyBindPlayerList;
    public int intValue10;
    public static final int intValue11 = 0;
    public KeyBinding keyBindCommand;
    private static final String[] AMBIENT_OCCLUSIONS;
    public int intValue12;
    public KeyBinding keyBindScreenshot;
    public boolean showLagometer;
    public float streamBytesPerPixel;
    public KeyBinding keyBindTogglePerspective;
    public String language;
    public static final int intValue13 = 3;
    public int intValue14;
    public boolean smoothCamera;
    public boolean debugCamEnable;
    public boolean forceUnicodeFont;
    public float streamMicVolume;
    private static final String[] STREAM_COMPRESSIONS;
    public int intValue15;
    public boolean flag;
    public boolean flag2;
    public boolean flag3;
    public int intValue16;
    public int intValue17;
    private static final String[] STREAM_CHAT_MODES;
    public boolean flag4;
    public int intValue18;
    public boolean flag5;
    public boolean flag6;
    public String text;
    public KeyBinding keyBindSmoothCamera;
    public boolean flag7;
    public float streamGameVolume;
    public boolean flag8;
    public boolean flag9;
    public KeyBinding[] keyBindings;
    public int intValue19;
    public boolean flag10;
    private static final String[] STREAM_CHAT_FILTER_MODES;
    public KeyBinding keyBindFullscreen;
    public boolean flag11;
    public boolean flag12;
    public String text2;
    public boolean flag13;
    public boolean flag14;
    public int intValue20;
    public boolean flag15;
    public int intValue21;
    public int intValue22;
    public boolean flag16;
    public boolean flag17;
    public boolean flag18;
    public boolean flag19;
    public float streamKbps;
    public boolean flag20;
    public boolean flag21;
    public int intValue23;
    public float streamFps;
    public boolean flag22;
    public boolean flag23;
    public KeyBinding keyBindSpectatorOutlines;
    public boolean flag24;
    public int intValue24;
    public boolean flag25;
    public static final int intValue25 = 1;
    public boolean flag26;
    public boolean flag27;
    private File file;
    public KeyBinding keyBindStreamStartStop;
    public boolean flag28;
    public List incompatibleResourcePacks;
    public boolean flag29;
    public boolean flag30;
    public float fovSetting;
    public boolean flag31;
    public boolean flag32;
    public EnumDifficulty difficulty;
    public float gammaSetting;
    public float saturation;
    private static final String[] STREAM_MIC_MODES;
    public int intValue26;
    public boolean flag33;
    public Minecraft mc;
    private static final String[] CLOUDS_TYPES;
    public float floatValue;
    public KeyBinding keyBindStreamPauseUnpause;
    public KeyBinding keyBindStreamCommercials;
    public KeyBinding keyBindStreamToggleMic;
    public boolean flag34;
    public boolean flag35;
    public boolean flag36;
    public int intValue27;
    private static final ParameterizedType typeListString;
    public boolean flag37;
    public int intValue28;
    public float floatValue2;
    public float floatValue3;
    public boolean flag38;
    public boolean flag39;
    public KeyBinding keyBinding;

    private void setOptionFloatValue(GameSettings$Options a, float a2) {
        GameSettings a3;
        if (a == GameSettings$Options.gameSettings$Options58) {
            a3.streamMicVolume = a2;
            a3.mc.renderGlobal.updateClouds();
        }
        if (a == GameSettings$Options.CHAT_WIDTH) {
            a3.gammaSetting = a2;
            a3.mc.renderGlobal.updateDestroyBlockIcons();
        }
        if (a == GameSettings$Options.gameSettings$Options53) {
            int a4;
            int[] nArray = new int[7];
            nArray[0] = 0;
            nArray[1] = 2;
            nArray[2] = 4;
            nArray[3] = 6;
            nArray[4] = 8;
            nArray[5] = 12;
            nArray[6] = 16;
            int[] a5 = nArray;
            a3.overrideHeight = 0;
            int a6 = (int)a2;
            int n = a4 = 0;
            while (n < a5.length) {
                if (a6 >= a5[a4]) {
                    a3.overrideHeight = a5[a4];
                }
                n = ++a4;
            }
            a3.overrideHeight = SystemInfo.method2522(a3.overrideHeight, 0, 16);
        }
        if (a == GameSettings$Options.gameSettings$Options12) {
            int a7 = (int)a2;
            GameSettings gameSettings = a3;
            a3.intValue2 = 1;
            while (true) {
                if (gameSettings.intValue2 * 2 > a7) break;
                GameSettings gameSettings2 = a3;
                gameSettings = gameSettings2;
                gameSettings2.intValue2 *= 2;
            }
            GameSettings gameSettings3 = a3;
            gameSettings3.intValue2 = SystemInfo.method2522(gameSettings3.intValue2, 1, 16);
            gameSettings3.mc.updateDisplayMode();
        }
        if (a == GameSettings$Options.gameSettings$Options60) {
            int a8 = (int)a2;
            a3.intValue4 = SystemInfo.method2522(a8, 0, 3);
            a3.mc.updateDisplayMode();
        }
    }

    public GameSettings() {
        GameSettings a;
        if (a.mc.thePlayer != null) {
            Iterator iterator;
            int a2 = 0;
            Iterator iterator2 = iterator = a.setModelParts.iterator();
            while (iterator2.hasNext()) {
                Object a3 = iterator.next();
                a2 |= ((EnumPlayerModelParts)((Object)a3)).getPartId();
                iterator2 = iterator;
            }
            GameSettings gameSettings = a;
            GameSettings gameSettings2 = a;
            a.mc.thePlayer.sendQueue.addToSendQueue(new C15PacketClientSettings(gameSettings.lastServer, gameSettings.intValue10, gameSettings2.chatVisibility, gameSettings2.flag2, a2));
        }
    }

    /*
     * WARNING - void declaration
     */
    public void setOptionKeyBinding(KeyBinding keyBinding, int n) {
        void a;
        void a2;
        a2.onTick((int)a);
        this.loadOptions();
    }

    public String getKeyBinding(GameSettings$Options a) {
        GameSettings a2;
        String a3 = a2.method2910(a);
        if (a3 != null) {
            return a3;
        }
        String a4 = I18n.format(a.getEnumString(), new Object[0]) + ": ";
        if (a.getEnumFloat()) {
            StringBuilder stringBuilder;
            GameSettings$Options gameSettings$Options = a;
            float a5 = a2.getOptionFloatValue(gameSettings$Options);
            float a6 = a.denormalizeValue(a5);
            if (gameSettings$Options == GameSettings$Options.gameSettings$Options8) {
                StringBuilder stringBuilder2;
                if (a6 == 0.0f) {
                    return new StringBuilder().insert(0, a4).append(I18n.format("options.sensitivity.min", new Object[0])).toString();
                }
                if (a6 == 1.0f) {
                    stringBuilder2 = new StringBuilder();
                    return stringBuilder2.insert(0, a4).append(I18n.format("options.sensitivity.max", new Object[0])).toString();
                }
                stringBuilder2 = new StringBuilder();
                return stringBuilder2.insert(0, a4).append((int)(a6 * 200.0f)).append("%").toString();
            }
            if (a == GameSettings$Options.STREAM_FPS) {
                StringBuilder stringBuilder3;
                if (a5 == 70.0f) {
                    return new StringBuilder().insert(0, a4).append(I18n.format("options.fov.min", new Object[0])).toString();
                }
                if (a5 == 110.0f) {
                    stringBuilder3 = new StringBuilder();
                    return stringBuilder3.insert(0, a4).append(I18n.format("options.fov.max", new Object[0])).toString();
                }
                stringBuilder3 = new StringBuilder();
                return stringBuilder3.insert(0, a4).append((int)a5).toString();
            }
            if (a == GameSettings$Options.gameSettings$Options18) {
                StringBuilder stringBuilder4;
                if (a5 == GameSettings$Options.access$100(a)) {
                    stringBuilder4 = new StringBuilder();
                    return stringBuilder4.insert(0, a4).append(I18n.format("options.framerateLimit.max", new Object[0])).toString();
                }
                stringBuilder4 = new StringBuilder();
                return stringBuilder4.insert(0, a4).append((int)a5).append(" fps").toString();
            }
            if (a == GameSettings$Options.PARTICLES) {
                StringBuilder stringBuilder5;
                if (a5 == GameSettings$Options.access$000(a)) {
                    stringBuilder5 = new StringBuilder();
                    return stringBuilder5.insert(0, a4).append(I18n.format("options.cloudHeight.min", new Object[0])).toString();
                }
                stringBuilder5 = new StringBuilder();
                return stringBuilder5.insert(0, a4).append((int)a5 + 128).toString();
            }
            if (a == GameSettings$Options.RENDER_DISTANCE) {
                StringBuilder stringBuilder6;
                if (a6 == 0.0f) {
                    return new StringBuilder().insert(0, a4).append(I18n.format("options.gamma.min", new Object[0])).toString();
                }
                if (a6 == 1.0f) {
                    stringBuilder6 = new StringBuilder();
                    return stringBuilder6.insert(0, a4).append(I18n.format("options.gamma.max", new Object[0])).toString();
                }
                stringBuilder6 = new StringBuilder();
                return stringBuilder6.insert(0, a4).append("+").append((int)(a6 * 100.0f)).append("%").toString();
            }
            if (a == GameSettings$Options.gameSettings$Options41) {
                return new StringBuilder().insert(0, a4).append((int)(a6 * 400.0f)).append("%").toString();
            }
            if (a == GameSettings$Options.VIEW_BOBBING) {
                return new StringBuilder().insert(0, a4).append((int)(a6 * 90.0f + 10.0f)).append("%").toString();
            }
            if (a == GameSettings$Options.AMBIENT_OCCLUSION) {
                return new StringBuilder().insert(0, a4).append(GuiNewChat.calculateChatboxHeight(a6)).append("px").toString();
            }
            if (a == GameSettings$Options.CHAT_OPACITY) {
                return new StringBuilder().insert(0, a4).append(GuiNewChat.calculateChatboxHeight(a6)).append("px").toString();
            }
            if (a == GameSettings$Options.gameSettings$Options3) {
                return new StringBuilder().insert(0, a4).append(GuiNewChat.calculateChatboxWidth(a6)).append("px").toString();
            }
            if (a == GameSettings$Options.GAMMA) {
                return new StringBuilder().insert(0, a4).append((int)a5).append(" chunks").toString();
            }
            if (a == GameSettings$Options.BLOCK_ALTERNATIVES) {
                StringBuilder stringBuilder7;
                if (a5 == 0.0f) {
                    stringBuilder7 = new StringBuilder();
                    return stringBuilder7.insert(0, a4).append(I18n.format("options.off", new Object[0])).toString();
                }
                stringBuilder7 = new StringBuilder();
                return stringBuilder7.insert(0, a4).append((int)a5).toString();
            }
            if (a == GameSettings$Options.SATURATION) {
                return new StringBuilder().insert(0, a4).append(TwitchStream.formatStreamFps(a6)).append(" fps").toString();
            }
            if (a == GameSettings$Options.gameSettings$Options55) {
                return new StringBuilder().insert(0, a4).append(TwitchStream.formatStreamKbps(a6)).append(" Kbps").toString();
            }
            if (a == GameSettings$Options.STREAM_MIC_TOGGLE_BEHAVIOR) {
                Object[] objectArray = new Object[1];
                objectArray[0] = Float.valueOf(TwitchStream.formatStreamBps(a6));
                return new StringBuilder().insert(0, a4).append(String.format("%.3f bpp", objectArray)).toString();
            }
            if (a6 == 0.0f) {
                stringBuilder = new StringBuilder();
                return stringBuilder.insert(0, a4).append(I18n.format("options.off", new Object[0])).toString();
            }
            stringBuilder = new StringBuilder();
            return stringBuilder.insert(0, a4).append((int)(a6 * 100.0f)).append("%").toString();
        }
        if (a.getEnumBoolean()) {
            StringBuilder stringBuilder;
            boolean a7 = a2.getOptionOrdinalValue(a);
            if (a7) {
                stringBuilder = new StringBuilder();
                return stringBuilder.insert(0, a4).append(I18n.format("options.on", new Object[0])).toString();
            }
            stringBuilder = new StringBuilder();
            return stringBuilder.insert(0, a4).append(I18n.format("options.off", new Object[0])).toString();
        }
        if (a == GameSettings$Options.gameSettings$Options51) {
            return new StringBuilder().insert(0, a4).append(GameSettings.getTranslation(STREAM_MIC_MODES, a2.intValue27)).toString();
        }
        if (a == GameSettings$Options.STREAM_SEND_METADATA) {
            return new StringBuilder().insert(0, a4).append(I18n.format(a2.chatVisibility.getResourceKey(), new Object[0])).toString();
        }
        if (a == GameSettings$Options.STREAM_KBPS) {
            return new StringBuilder().insert(0, a4).append(GameSettings.getTranslation(GUISCALES, a2.streamChatUserFilter)).toString();
        }
        if (a == GameSettings$Options.gameSettings$Options35) {
            return new StringBuilder().insert(0, a4).append(GameSettings.getTranslation(STREAM_COMPRESSIONS, a2.intValue18)).toString();
        }
        if (a == GameSettings$Options.STREAM_CHAT_USER_FILTER) {
            return new StringBuilder().insert(0, a4).append(GameSettings.getTranslation(STREAM_CHAT_FILTER_MODES, a2.mipmapLevels)).toString();
        }
        if (a == GameSettings$Options.gameSettings$Options44) {
            return new StringBuilder().insert(0, a4).append(GameSettings.getTranslation(STREAM_CHAT_MODES, a2.intValue26)).toString();
        }
        if (a == GameSettings$Options.gameSettings$Options43) {
            return new StringBuilder().insert(0, a4).append(GameSettings.getTranslation(PARTICLES, a2.intValue7)).toString();
        }
        if (a == GameSettings$Options.gameSettings$Options61) {
            return new StringBuilder().insert(0, a4).append(GameSettings.getTranslation(AMBIENT_OCCLUSIONS, a2.intValue14)).toString();
        }
        if (a == GameSettings$Options.PARTICLES) {
            return new StringBuilder().insert(0, a4).append(GameSettings.getTranslation(CLOUDS_TYPES, a2.intValue16)).toString();
        }
        if (a == GameSettings$Options.MIPMAP_LEVELS) {
            if (a2.snooperEnabled) {
                return new StringBuilder().insert(0, a4).append(I18n.format("options.graphics.fancy", new Object[0])).toString();
            }
            String a8 = "options.graphics.fast";
            return new StringBuilder().insert(0, a4).append(I18n.format("options.graphics.fast", new Object[0])).toString();
        }
        return a4;
    }

    public void switchModelPartEnabled(EnumPlayerModelParts a) {
        GameSettings gameSettings;
        GameSettings a2;
        if (!a2.getModelParts().contains((Object)a)) {
            GameSettings gameSettings2 = a2;
            gameSettings = gameSettings2;
            gameSettings2.setModelParts.add(a);
        } else {
            GameSettings gameSettings3 = a2;
            gameSettings = gameSettings3;
            gameSettings3.setModelParts.remove((Object)a);
        }
        gameSettings();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void loadOptions() {
        GameSettings gameSettings;
        GameSettings a;
        Object a2;
        if (ReflectionUtil.class31045.method3302()) {
            a2 = ReflectionUtil.method2655(ReflectionUtil.class7085, new Object[0]);
            if (a2 != null) {
                if (ReflectionUtil.method2674(a2, ReflectionUtil.class70837, new Object[0])) {
                    return;
                }
            }
        }
        try {
            KeyBinding a3;
            int n;
            Object object;
            a2 = new PrintWriter(new FileWriter(a.file));
            ((PrintWriter)a2).println("invertYMouse:" + a.flag39);
            ((PrintWriter)a2).println("mouseSensitivity:" + a.chatOpacity);
            Object object2 = a2;
            ((PrintWriter)a2).println("fov:" + (a.floatValue3 - 70.0f) / 40.0f);
            Object object3 = a2;
            ((PrintWriter)a2).println("gamma:" + a.mouseSensitivity);
            Object object4 = a2;
            ((PrintWriter)a2).println("saturation:" + a.streamGameVolume);
            Object object5 = a2;
            ((PrintWriter)a2).println("renderDistance:" + a.intValue10);
            Object object6 = a2;
            ((PrintWriter)a2).println("guiScale:" + a.intValue27);
            Object object7 = a2;
            ((PrintWriter)a2).println("particles:" + a.streamChatUserFilter);
            Object object8 = a2;
            ((PrintWriter)a2).println("bobView:" + a.flag18);
            Object object9 = a2;
            ((PrintWriter)a2).println("anaglyph3d:" + a.flag9);
            Object object10 = a2;
            ((PrintWriter)a2).println("maxFps:" + a.intValue5);
            Object object11 = a2;
            ((PrintWriter)a2).println("fboEnable:" + a.flag14);
            Object object12 = a2;
            ((PrintWriter)a2).println("difficulty:" + a.difficulty.getDifficultyId());
            Object object13 = a2;
            ((PrintWriter)a2).println("fancyGraphics:" + a.snooperEnabled);
            Object object14 = a2;
            GameSettings gameSettings2 = a;
            ((PrintWriter)a2).println("ao:" + gameSettings2.intValue18);
            switch (gameSettings2.intValue16) {
                case 0: {
                    Object object15 = a2;
                    object = object15;
                    ((PrintWriter)object15).println("renderClouds:false");
                    break;
                }
                case 1: {
                    Object object16 = a2;
                    object = object16;
                    ((PrintWriter)object16).println("renderClouds:fast");
                    break;
                }
                case 2: {
                    ((PrintWriter)a2).println("renderClouds:true");
                }
                default: {
                    object = a2;
                }
            }
            ((PrintWriter)object).println(new StringBuilder().insert(0, "resourcePacks:").append(gson.toJson((Object)a.resourcePacks)).toString());
            Object object17 = a2;
            ((PrintWriter)a2).println("incompatibleResourcePacks:" + gson.toJson((Object)a.incompatibleResourcePacks));
            ((PrintWriter)object17).println("lastServer:" + a.text);
            Object object18 = a2;
            ((PrintWriter)a2).println("lang:" + a.lastServer);
            Object object19 = a2;
            ((PrintWriter)object17).println("chatVisibility:" + a.chatVisibility.getChatVisibility());
            Object object20 = a2;
            ((PrintWriter)object17).println("chatColors:" + a.flag2);
            Object object21 = a2;
            ((PrintWriter)object17).println("chatLinks:" + a.fancyGraphics);
            Object object22 = a2;
            ((PrintWriter)object17).println("chatLinksPrompt:" + a.reducedDebugInfo);
            Object object23 = a2;
            ((PrintWriter)object17).println("chatOpacity:" + a.fovSetting);
            Object object24 = a2;
            ((PrintWriter)object17).println("snooperEnabled:" + a.flag15);
            Object object25 = a2;
            ((PrintWriter)object17).println("fullscreen:" + a.pauseOnLostFocus);
            Object object26 = a2;
            ((PrintWriter)object17).println("enableVsync:" + a.flag8);
            Object object27 = a2;
            ((PrintWriter)object17).println("useVbo:" + a.anaglyph);
            Object object28 = a2;
            ((PrintWriter)object17).println("hideServerAddress:" + a.flag22);
            Object object29 = a2;
            ((PrintWriter)object17).println("advancedItemTooltips:" + a.hideServerAddress);
            Object object30 = a2;
            ((PrintWriter)object17).println("pauseOnLostFocus:" + a.showDebugProfilerChart);
            Object object31 = a2;
            ((PrintWriter)object17).println("touchscreen:" + a.flag21);
            Object object32 = a2;
            ((PrintWriter)object17).println("overrideWidth:" + a.streamChatEnabled);
            Object object33 = a2;
            ((PrintWriter)object17).println("overrideHeight:" + a.intValue8);
            Object object34 = a2;
            ((PrintWriter)object17).println("heldItemTooltips:" + a.flag35);
            Object object35 = a2;
            ((PrintWriter)object17).println("chatHeightFocused:" + a.chatHeightFocused);
            Object object36 = a2;
            ((PrintWriter)object17).println("chatHeightUnfocused:" + a.streamFps);
            Object object37 = a2;
            ((PrintWriter)object17).println("chatScale:" + a.chatWidth);
            Object object38 = a2;
            ((PrintWriter)object17).println("chatWidth:" + a.floatValue);
            Object object39 = a2;
            ((PrintWriter)object17).println("showInventoryAchievementHint:" + a.chatLinksPrompt);
            Object object40 = a2;
            ((PrintWriter)object17).println("mipmapLevels:" + a.intValue17);
            Object object41 = a2;
            ((PrintWriter)object17).println("streamBytesPerPixel:" + a.streamBytesPerPixel);
            Object object42 = a2;
            ((PrintWriter)object17).println("streamMicVolume:" + a.chatHeightUnfocused);
            Object object43 = a2;
            ((PrintWriter)object17).println("streamSystemVolume:" + a.saturation);
            Object object44 = a2;
            ((PrintWriter)object17).println("streamKbps:" + a.chatScale);
            Object object45 = a2;
            ((PrintWriter)object17).println("streamFps:" + a.floatValue2);
            Object object46 = a2;
            ((PrintWriter)object17).println("streamCompression:" + a.mipmapLevels);
            Object object47 = a2;
            ((PrintWriter)object17).println("streamSendMetadata:" + a.flag26);
            Object object48 = a2;
            ((PrintWriter)object17).println("streamPreferredServer:" + a.text2);
            Object object49 = a2;
            ((PrintWriter)object17).println("streamChatEnabled:" + a.intValue26);
            Object object50 = a2;
            ((PrintWriter)object17).println("streamChatUserFilter:" + a.intValue7);
            Object object51 = a2;
            ((PrintWriter)object17).println("streamMicToggleBehavior:" + a.intValue14);
            Object object52 = a2;
            ((PrintWriter)object17).println("forceUnicodeFont:" + a.flag17);
            Object object53 = a2;
            ((PrintWriter)object17).println("allowBlockAlternatives:" + a.showDebugInfo);
            Object object54 = a2;
            ((PrintWriter)object17).println("reducedDebugInfo:" + a.flag7);
            Object object55 = a2;
            ((PrintWriter)object17).println("useNativeTransport:" + a.advancedItemTooltips);
            Object object56 = a2;
            GameSettings gameSettings3 = a;
            ((PrintWriter)object17).println("entityShadows:" + gameSettings3.flag38);
            Object[] objectArray = gameSettings3.keyBindsHotbar;
            int n2 = gameSettings3.keyBindsHotbar.length;
            int n3 = n = 0;
            while (n3 < n2) {
                KeyBinding keyBinding = objectArray[n];
                ((PrintWriter)a2).println("key_" + a3.getKeyDescription() + ":" + a3.getKeyCode());
                n3 = ++n;
            }
            objectArray = SoundCategory.values();
            n2 = objectArray.length;
            int n4 = n = 0;
            while (n4 < n2) {
                a3 = objectArray[n];
                ((PrintWriter)a2).println("soundCategory_" + ((SoundCategory)((Object)a3)).getCategoryName() + ":" + a.getSoundLevel((SoundCategory)((Object)a3)));
                n4 = ++n;
            }
            objectArray = EnumPlayerModelParts.values();
            n2 = objectArray.length;
            int n5 = n = 0;
            while (n5 < n2) {
                a3 = objectArray[n];
                ((PrintWriter)a2).println("modelPart_" + ((EnumPlayerModelParts)((Object)a3)).getPartName() + ":" + a.setModelParts.contains(a3));
                n5 = ++n;
            }
            ((PrintWriter)a2).close();
            gameSettings = a;
        }
        catch (Exception a4) {
            logger.error("Failed to save options", (Throwable)a4);
            gameSettings = a;
        }
        gameSettings.method2904();
        a();
    }

    /*
     * Unable to fully structure code
     */
    private void setOptionValue(GameSettings$Options a, int a) {
        block89: {
            block88: {
                if (a != GameSettings$Options.gameSettings$Options2) break block88;
                switch (a.ambientOcclusion) lbl-1000:
                // 2 sources

                {
                    case 1: {
                        if (false) ** GOTO lbl-1000
                        a.ambientOcclusion = 2;
                        if (SystemInfo.method2564()) break;
                        v0 = a;
                        a.ambientOcclusion = 3;
                        break block89;
                    }
                    case 2: {
                        a.ambientOcclusion = 3;
                        v0 = a;
                        break block89;
                    }
                    case 3: {
                        a.ambientOcclusion = 1;
                        v0 = a;
                        break block89;
                    }
                    default: {
                        a.ambientOcclusion = 1;
                    }
                }
            }
            v0 = a;
        }
        if (v0 == GameSettings$Options.gameSettings$Options25) {
            v1 = a;
            v1.streamKbps += 0.2f;
            if (v1.streamKbps > 0.81f) {
                a.streamKbps = 0.2f;
            }
        }
        if (a == GameSettings$Options.STREAM_BYTES_PER_PIXEL) {
            a.streamSendMetadata = !a.streamSendMetadata;
        }
        if (a == GameSettings$Options.gameSettings$Options54) {
            a.flag24 = !a.flag24;
            SystemInfo.method2548();
        }
        if (a == GameSettings$Options.gameSettings$Options20) {
            v2 = a;
            ++v2.intValue12;
            if (v2.intValue12 > 3) {
                a.intValue12 = 0;
            }
            v3 = a;
            v3.method2908();
            v3.mc.renderGlobal.updateClouds();
        }
        if (a == GameSettings$Options.gameSettings$Options34) {
            v4 = a;
            ++v4.intValue6;
            if (v4.intValue6 > 2) {
                a.intValue6 = 0;
            }
            a.mc.renderGlobal.updateDestroyBlockIcons();
        }
        if (a == GameSettings$Options.STREAM_VOLUME_MIC) {
            v5 = a;
            ++v5.intValue9;
            if (v5.intValue9 > 2) {
                a.intValue9 = 0;
            }
        }
        if (a == GameSettings$Options.REDUCED_DEBUG_INFO) {
            v6 = a;
            ++v6.streamCompression;
            if (v6.streamCompression > 3) {
                a.streamCompression = 0;
            }
        }
        if (a == GameSettings$Options.gameSettings$Options15) {
            v7 = a;
            ++v7.limitFramerate;
            if (v7.limitFramerate > 2) {
                a.limitFramerate = 0;
            }
        }
        if (a == GameSettings$Options.FOV) {
            v8 = a;
            ++v8.intValue21;
            if (v8.intValue21 > 2) {
                a.intValue21 = 0;
            }
        }
        if (a == GameSettings$Options.gameSettings$Options36) {
            a.showLagometer = !a.showLagometer;
        }
        if (a == GameSettings$Options.gameSettings$Options33) {
            a.flag28 = !a.flag28;
        }
        if (a == GameSettings$Options.gameSettings$Options49) {
            a.flag32 = !a.flag32;
        }
        if (a == GameSettings$Options.GRAPHICS) {
            a.chatColours = !a.chatColours;
        }
        if (a == GameSettings$Options.gameSettings$Options42) {
            a.flag23 = !a.flag23;
        }
        if (a == GameSettings$Options.gameSettings$Options37) {
            a.showInventoryAchievementHint = !a.showInventoryAchievementHint;
        }
        if (a == GameSettings$Options.gameSettings$Options26) {
            a.flag27 = !a.flag27;
        }
        if (a == GameSettings$Options.GUI_SCALE) {
            a.flag34 = !a.flag34;
        }
        if (a == GameSettings$Options.STREAM_CHAT_ENABLED) {
            a.flag = !a.flag;
        }
        if (a == GameSettings$Options.gameSettings$Options52) {
            a.flag36 = !a.flag36;
        }
        if (a == GameSettings$Options.TOUCHSCREEN) {
            a.flag19 = !a.flag19;
        }
        if (a == GameSettings$Options.gameSettings$Options) {
            a.flag30 = !a.flag30;
        }
        if (a == GameSettings$Options.gameSettings$Options17) {
            a.entityShadows = !a.entityShadows;
        }
        if (a == GameSettings$Options.gameSettings$Options46) {
            a.smoothCamera = !a.smoothCamera;
        }
        if (a == GameSettings$Options.SNOOPER_ENABLED) {
            a.flag3 = !a.flag3;
        }
        if (a == GameSettings$Options.CHAT_HEIGHT_UNFOCUSED) {
            a.flag29 = !a.flag29;
        }
        if (a == GameSettings$Options.gameSettings$Options7) {
            a.fboEnable = !a.fboEnable;
        }
        if (a == GameSettings$Options.RENDER_CLOUDS) {
            v9 = a;
            v9.intValue20 *= 10;
            if (v9.intValue20 > 40000) {
                a.intValue20 = 40;
            }
        }
        if (a == GameSettings$Options.gameSettings$Options57) {
            v10 = a;
            ++v10.intValue15;
            if (v10.intValue15 > 3) {
                a.intValue15 = 1;
            }
            a.mc.renderGlobal.updateDestroyBlockIcons();
        }
        if (a == GameSettings$Options.USE_FULLSCREEN) {
            v11 = a;
            ++v11.overrideWidth;
            if (v11.overrideWidth > 3) {
                a.overrideWidth = 1;
            }
            if (a.overrideWidth != 2) {
                a.mc.updateDisplayMode();
            }
        }
        if (a == GameSettings$Options.gameSettings$Options23) {
            a.chatLinks = !a.chatLinks;
        }
        if (a == GameSettings$Options.gameSettings$Options56) {
            a.flag6 = !a.flag6;
        }
        if (a == GameSettings$Options.gameSettings$Options16) {
            a.forceUnicodeFont = !a.forceUnicodeFont;
        }
        if (a == GameSettings$Options.gameSettings$Options31) {
            a.flag20 = !a.flag20;
        }
        if (a == GameSettings$Options.ANAGLYPH) {
            v12 = a;
            ++v12.intValue22;
            if (v12.intValue22 > 2) {
                a.intValue22 = 0;
            }
        }
        if (a == GameSettings$Options.CHAT_HEIGHT_FOCUSED) {
            v13 = a;
            ++v13.streamMicToggleBehavior;
            if (v13.streamMicToggleBehavior > 5) {
                a.streamMicToggleBehavior = 1;
            }
        }
        if (a == GameSettings$Options.gameSettings$Options24) {
            v14 = a;
            ++v14.intValue24;
            if (v14.intValue24 > 2) {
                a.intValue24 = 0;
            }
            a.<clinit>();
        }
        if (a == GameSettings$Options.gameSettings$Options6) {
            a.heldItemTooltips = !a.heldItemTooltips;
        }
        if (a == GameSettings$Options.FRAMERATE_LIMIT) {
            v15 = a;
            ++v15.intValue19;
            if (v15.intValue19 > 3) {
                a.intValue19 = 0;
            }
        }
        if (a == GameSettings$Options.gameSettings$Options32) {
            a.flag4 = !a.flag4;
            a.method2912();
        }
        if (a == GameSettings$Options.INVERT_MOUSE) {
            a.invertMouse = !a.invertMouse;
        }
        if (a == GameSettings$Options.gameSettings$Options14) {
            a.hideGUI = !a.hideGUI;
            a.mc.renderGlobal.updateDestroyBlockIcons();
        }
        if (a == GameSettings$Options.gameSettings$Options48) {
            a.viewBobbing = !a.viewBobbing;
            Class122.method95();
            a.mc.renderGlobal.updateDestroyBlockIcons();
        }
        if (a == GameSettings$Options.ENABLE_VSYNC) {
            a.flag16 = !a.flag16;
            Class1893.method2451();
        }
        if (a == GameSettings$Options.gameSettings$Options30) {
            a.flag13 = !a.flag13;
            Class122.method95();
            a.mc.renderGlobal.updateDestroyBlockIcons();
        }
        if (a == GameSettings$Options.CHAT_COLOR) {
            a.flag12 = !a.flag12;
            v16 = a;
            v16.mc.standardGalacticFontRenderer.onResourceManagerReload(SystemInfo.method2533());
            v16.mc.fontRendererObj.onResourceManagerReload(SystemInfo.method2533());
        }
        if (a == GameSettings$Options.gameSettings$Options40) {
            a.flag31 = !a.flag31;
            Class122.method81();
            a.mc.renderGlobal.updateDestroyBlockIcons();
        }
        if (a == GameSettings$Options.gameSettings$Options39) {
            a.enableVsync = !a.enableVsync;
            Class1103.method2325();
        }
        if (a == GameSettings$Options.gameSettings$Options5) {
            a.flag33 = !a.flag33;
        }
        if (a == GameSettings$Options.CHAT_LINKS_PROMPT) {
            a.flag5 = !a.flag5;
            Class2827.method1996();
            a.mc.renderGlobal.updateDestroyBlockIcons();
        }
        if (a == GameSettings$Options.gameSettings$Options9) {
            MathHelper.flag = a.flag37 = !a.flag37;
        }
        if (a == GameSettings$Options.FBO_ENABLE) {
            a.flag11 = false;
            SystemInfo.method2580();
        }
        if (a == GameSettings$Options.gameSettings$Options4) {
            if (a.intValue28 == 0) {
                a.intValue28 = 1;
                v17 = a;
            } else if (a.intValue28 == 1) {
                v17 = a;
                a.intValue28 = 2;
            } else if (a.intValue28 == 2) {
                v17 = a;
                a.intValue28 = 0;
            } else {
                v17 = a;
                a.intValue28 = 0;
            }
            v17.mc.renderGlobal.updateDestroyBlockIcons();
        }
        if (a == GameSettings$Options.gameSettings$Options38) {
            a.allowBlockAlternatives = !a.allowBlockAlternatives;
            SystemInfo.method2532();
            if (!SystemInfo.method2483()) {
                a.allowBlockAlternatives = false;
            }
            a.mc.renderGlobal.updateDestroyBlockIcons();
        }
        if (a != GameSettings$Options.CHAT_SCALE) ** GOTO lbl332
        a = Arrays.asList(SystemInfo.method2509());
        if (a.language.equals("Default")) {
            a.language = a.get(0);
            v18 = a;
        } else {
            a = a.indexOf(a.language);
            if (a < 0) {
                v18 = a;
                a.language = "Default";
            } else if (++a >= a.size()) {
                v18 = a;
                a.language = "Default";
            } else {
                a.language = a.get(a);
lbl332:
                // 2 sources

                v18 = a;
            }
        }
        if (v18 == GameSettings$Options.ENTITY_SHADOWS) {
            a.flag35 = !a.flag35;
        }
    }

    public void saveOptions() {
        GameSettings a;
        GameSettings gameSettings = a;
        GameSettings gameSettings2 = a;
        GameSettings gameSettings3 = a;
        GameSettings gameSettings4 = a;
        GameSettings gameSettings5 = a;
        GameSettings gameSettings6 = a;
        GameSettings gameSettings7 = a;
        GameSettings gameSettings8 = a;
        GameSettings gameSettings9 = a;
        GameSettings gameSettings10 = a;
        GameSettings gameSettings11 = a;
        GameSettings gameSettings12 = a;
        GameSettings gameSettings13 = a;
        GameSettings gameSettings14 = a;
        GameSettings gameSettings15 = a;
        GameSettings gameSettings16 = a;
        GameSettings gameSettings17 = a;
        GameSettings gameSettings18 = a;
        GameSettings gameSettings19 = a;
        GameSettings gameSettings20 = a;
        GameSettings gameSettings21 = a;
        GameSettings gameSettings22 = a;
        GameSettings gameSettings23 = a;
        GameSettings gameSettings24 = a;
        GameSettings gameSettings25 = a;
        GameSettings gameSettings26 = a;
        GameSettings gameSettings27 = a;
        GameSettings gameSettings28 = a;
        GameSettings gameSettings29 = a;
        GameSettings gameSettings30 = a;
        GameSettings gameSettings31 = a;
        GameSettings gameSettings32 = a;
        GameSettings gameSettings33 = a;
        GameSettings gameSettings34 = a;
        GameSettings gameSettings35 = a;
        GameSettings gameSettings36 = a;
        a.intValue10 = 8;
        gameSettings36.flag18 = true;
        gameSettings36.flag9 = false;
        gameSettings36.intValue5 = (int)GameSettings$Options.gameSettings$Options18.getValueMax();
        a.flag8 = false;
        a.method2906();
        a.intValue17 = 4;
        gameSettings35.snooperEnabled = true;
        gameSettings35.intValue18 = 2;
        gameSettings34.intValue16 = 2;
        gameSettings34.floatValue3 = 70.0f;
        gameSettings33.mouseSensitivity = 0.0f;
        gameSettings33.intValue27 = 2;
        gameSettings32.streamChatUserFilter = 0;
        gameSettings32.flag35 = true;
        gameSettings31.anaglyph = false;
        gameSettings31.showDebugInfo = true;
        gameSettings30.flag17 = false;
        gameSettings30.ambientOcclusion = 1;
        gameSettings29.streamKbps = 0.8f;
        gameSettings29.intValue4 = 0;
        gameSettings28.touchscreen = 0;
        gameSettings28.streamSendMetadata = false;
        SystemInfo.method2532();
        gameSettings27.flag24 = SystemInfo.method2483();
        gameSettings27.allowBlockAlternatives = SystemInfo.method2483();
        gameSettings27.flag37 = false;
        gameSettings26.flag11 = false;
        gameSettings26.intValue28 = 0;
        gameSettings25.gammaSetting = 1.0f;
        gameSettings25.overrideHeight = 0;
        gameSettings24.intValue2 = 1;
        gameSettings24.intValue12 = 0;
        gameSettings23.streamMicVolume = 0.0f;
        gameSettings23.intValue6 = 0;
        gameSettings22.streamCompression = 0;
        gameSettings22.intValue15 = 3;
        gameSettings21.intValue20 = 4000;
        gameSettings21.flag29 = false;
        gameSettings20.fboEnable = false;
        gameSettings20.invertMouse = false;
        gameSettings19.chatLinks = true;
        gameSettings19.flag6 = true;
        gameSettings18.forceUnicodeFont = true;
        gameSettings18.flag20 = true;
        gameSettings17.intValue22 = 0;
        gameSettings17.streamMicToggleBehavior = 1;
        gameSettings16.intValue24 = 0;
        gameSettings16.heldItemTooltips = false;
        gameSettings15.intValue19 = 0;
        gameSettings15.flag4 = false;
        gameSettings14.hideGUI = false;
        gameSettings14.language = "Default";
        gameSettings13.viewBobbing = true;
        gameSettings13.flag16 = true;
        gameSettings12.flag13 = true;
        gameSettings12.flag12 = true;
        gameSettings11.flag31 = true;
        gameSettings11.enableVsync = true;
        gameSettings10.flag33 = true;
        gameSettings10.overrideWidth = 2;
        gameSettings9.flag5 = false;
        gameSettings9.limitFramerate = 0;
        gameSettings8.intValue21 = 0;
        gameSettings8.showLagometer = true;
        gameSettings7.flag28 = true;
        gameSettings7.flag32 = true;
        gameSettings6.chatColours = true;
        gameSettings6.flag23 = true;
        gameSettings5.showInventoryAchievementHint = true;
        gameSettings5.flag27 = true;
        gameSettings4.flag34 = true;
        gameSettings4.flag3 = true;
        gameSettings3.flag = true;
        gameSettings3.flag36 = true;
        gameSettings2.flag19 = true;
        gameSettings2.flag30 = true;
        a.entityShadows = true;
        gameSettings.smoothCamera = true;
        a.method2912();
        gameSettings.mc.updateDisplayMode();
        gameSettings.loadOptions();
    }

    public float getSoundLevel(SoundCategory a) {
        GameSettings a2;
        if (a2.mapSoundLevels.containsKey((Object)a)) {
            return ((Float)a2.mapSoundLevels.get((Object)a)).floatValue();
        }
        return 1.0f;
    }

    public void sendSettingsToServer() {
        GameSettings a;
        GameSettings gameSettings = a;
        GameSettings gameSettings2 = a;
        GameSettings gameSettings3 = a;
        GameSettings gameSettings4 = a;
        GameSettings gameSettings5 = a;
        GameSettings gameSettings6 = a;
        GameSettings gameSettings7 = a;
        GameSettings gameSettings8 = a;
        GameSettings gameSettings9 = a;
        GameSettings gameSettings10 = a;
        GameSettings gameSettings11 = a;
        GameSettings gameSettings12 = a;
        GameSettings gameSettings13 = a;
        GameSettings gameSettings14 = a;
        GameSettings gameSettings15 = a;
        GameSettings gameSettings16 = a;
        GameSettings gameSettings17 = a;
        GameSettings gameSettings18 = a;
        GameSettings gameSettings19 = a;
        GameSettings gameSettings20 = a;
        GameSettings gameSettings21 = a;
        GameSettings gameSettings22 = a;
        a();
        gameSettings22.chatOpacity = 0.5f;
        gameSettings22.intValue10 = -1;
        gameSettings21.flag18 = true;
        gameSettings21.flag14 = true;
        gameSettings20.intValue5 = 120;
        gameSettings20.intValue16 = 2;
        gameSettings19.snooperEnabled = true;
        gameSettings19.intValue18 = 2;
        gameSettings19.resourcePacks = Lists.newArrayList();
        gameSettings18.incompatibleResourcePacks = Lists.newArrayList();
        gameSettings18.chatVisibility = EntityPlayer$EnumChatVisibility.SYSTEM;
        gameSettings18.flag2 = true;
        gameSettings17.fancyGraphics = true;
        gameSettings17.reducedDebugInfo = true;
        gameSettings16.fovSetting = 1.0f;
        gameSettings16.flag15 = true;
        gameSettings15.flag8 = true;
        gameSettings15.anaglyph = false;
        gameSettings14.showDebugInfo = true;
        gameSettings14.flag7 = false;
        gameSettings13.showDebugProfilerChart = true;
        gameSettings13.setModelParts = Sets.newHashSet((Object[])EnumPlayerModelParts.values());
        gameSettings13.flag35 = true;
        gameSettings12.chatWidth = 1.0f;
        gameSettings12.floatValue = 1.0f;
        gameSettings11.streamFps = 0.44366196f;
        gameSettings11.chatHeightFocused = 1.0f;
        gameSettings10.chatLinksPrompt = true;
        gameSettings10.intValue17 = 4;
        gameSettings9.mapSoundLevels = Maps.newEnumMap(SoundCategory.class);
        gameSettings9.streamBytesPerPixel = 0.5f;
        gameSettings8.chatHeightUnfocused = 1.0f;
        gameSettings8.saturation = 1.0f;
        gameSettings7.chatScale = 0.5412844f;
        gameSettings7.floatValue2 = 0.31690142f;
        gameSettings6.mipmapLevels = 1;
        gameSettings6.flag26 = true;
        gameSettings5.text2 = "";
        gameSettings5.intValue26 = 0;
        gameSettings4.intValue7 = 0;
        gameSettings4.intValue14 = 0;
        gameSettings3.advancedItemTooltips = true;
        gameSettings3.flag38 = true;
        GameSettings gameSettings23 = a;
        gameSettings2.keyBindSneak = new KeyBinding("key.forward", 17, "key.categories.movement");
        GameSettings gameSettings24 = a;
        gameSettings23.keyBindDrop = new KeyBinding("key.left", 30, "key.categories.movement");
        GameSettings gameSettings25 = a;
        gameSettings2.keyBindJump = new KeyBinding("key.back", 31, "key.categories.movement");
        GameSettings gameSettings26 = a;
        gameSettings2.keyBindUseItem = new KeyBinding("key.right", 32, "key.categories.movement");
        GameSettings gameSettings27 = a;
        gameSettings2.keyBindLeft = new KeyBinding("key.jump", 57, "key.categories.movement");
        GameSettings gameSettings28 = a;
        gameSettings2.keyBindChat = new KeyBinding("key.sneak", 42, "key.categories.movement");
        GameSettings gameSettings29 = a;
        gameSettings2.keyBindStreamStartStop = new KeyBinding("key.sprint", 29, "key.categories.movement");
        GameSettings gameSettings30 = a;
        gameSettings2.keyBindStreamCommercials = new KeyBinding("key.inventory", 18, "key.categories.inventory");
        GameSettings gameSettings31 = a;
        gameSettings2.keyBindTogglePerspective = new KeyBinding("key.use", -99, "key.categories.gameplay");
        GameSettings gameSettings32 = a;
        gameSettings2.keyBindRight = new KeyBinding("key.drop", 16, "key.categories.gameplay");
        GameSettings gameSettings33 = a;
        gameSettings2.keyBindAttack = new KeyBinding("key.attack", -100, "key.categories.gameplay");
        GameSettings gameSettings34 = a;
        gameSettings2.keyBindSmoothCamera = new KeyBinding("key.pickItem", -98, "key.categories.gameplay");
        GameSettings gameSettings35 = a;
        gameSettings2.keyBindSpectatorOutlines = new KeyBinding("key.chat", 20, "key.categories.multiplayer");
        GameSettings gameSettings36 = a;
        gameSettings2.keyBindFullscreen = new KeyBinding("key.playerlist", 15, "key.categories.multiplayer");
        GameSettings gameSettings37 = a;
        gameSettings2.keyBindScreenshot = new KeyBinding("key.command", 53, "key.categories.multiplayer");
        GameSettings gameSettings38 = a;
        gameSettings2.keyBindStreamToggleMic = new KeyBinding("key.screenshot", 60, "key.categories.misc");
        GameSettings gameSettings39 = a;
        gameSettings2.keyBindSprint = new KeyBinding("key.togglePerspective", 63, "key.categories.misc");
        GameSettings gameSettings40 = a;
        gameSettings2.keyBindInventory = new KeyBinding("Backview", 0, "key.categories.misc");
        GameSettings gameSettings41 = a;
        gameSettings2.keyBindCommand = new KeyBinding("key.fullscreen", 87, "key.categories.misc");
        GameSettings gameSettings42 = a;
        gameSettings2.keyBindPlayerList = new KeyBinding("key.spectatorOutlines", 0, "key.categories.misc");
        GameSettings gameSettings43 = a;
        gameSettings2.keyBindBack = new KeyBinding("key.streamStartStop", 64, "key.categories.stream");
        GameSettings gameSettings44 = a;
        gameSettings2.keyBindPickBlock = new KeyBinding("key.streamPauseUnpause", 65, "key.categories.stream");
        GameSettings gameSettings45 = a;
        gameSettings.keyBindStreamPauseUnpause = new KeyBinding("key.streamCommercial", 0, "key.categories.stream");
        GameSettings gameSettings46 = a;
        gameSettings.keyBinding = new KeyBinding("key.streamToggleMic", 0, "key.categories.stream");
        KeyBinding[] keyBindingArray = new KeyBinding[9];
        keyBindingArray[0] = new KeyBinding("key.hotbar.1", 2, "key.categories.inventory");
        keyBindingArray[1] = new KeyBinding("key.hotbar.2", 3, "key.categories.inventory");
        keyBindingArray[2] = new KeyBinding("key.hotbar.3", 4, "key.categories.inventory");
        keyBindingArray[3] = new KeyBinding("key.hotbar.4", 5, "key.categories.inventory");
        keyBindingArray[4] = new KeyBinding("key.hotbar.5", 6, "key.categories.inventory");
        keyBindingArray[5] = new KeyBinding("key.hotbar.6", 7, "key.categories.inventory");
        keyBindingArray[6] = new KeyBinding("key.hotbar.7", 8, "key.categories.inventory");
        keyBindingArray[7] = new KeyBinding("key.hotbar.8", 9, "key.categories.inventory");
        keyBindingArray[8] = new KeyBinding("key.hotbar.9", 10, "key.categories.inventory");
        gameSettings.keyBindings = keyBindingArray;
        GameSettings gameSettings47 = a;
        GameSettings gameSettings48 = a;
        GameSettings gameSettings49 = a;
        GameSettings gameSettings50 = a;
        GameSettings gameSettings51 = a;
        GameSettings gameSettings52 = a;
        GameSettings gameSettings53 = a;
        GameSettings gameSettings54 = a;
        GameSettings gameSettings55 = a;
        GameSettings gameSettings56 = a;
        GameSettings gameSettings57 = a;
        GameSettings gameSettings58 = a;
        GameSettings gameSettings59 = a;
        GameSettings gameSettings60 = a;
        GameSettings gameSettings61 = a;
        GameSettings gameSettings62 = a;
        GameSettings gameSettings63 = a;
        GameSettings gameSettings64 = a;
        GameSettings gameSettings65 = a;
        GameSettings gameSettings66 = a;
        GameSettings gameSettings67 = a;
        GameSettings gameSettings68 = a;
        GameSettings gameSettings69 = a;
        GameSettings gameSettings70 = a;
        GameSettings gameSettings71 = a;
        GameSettings gameSettings72 = a;
        GameSettings gameSettings73 = a;
        GameSettings gameSettings74 = a;
        GameSettings gameSettings75 = a;
        GameSettings gameSettings76 = a;
        a.ambientOcclusion = 1;
        gameSettings76.streamKbps = 0.8f;
        gameSettings76.intValue4 = 0;
        gameSettings75.touchscreen = 0;
        gameSettings75.streamSendMetadata = false;
        gameSettings74.flag24 = SystemInfo.method2483();
        gameSettings74.allowBlockAlternatives = SystemInfo.method2483();
        gameSettings74.gammaSetting = 1.0f;
        gameSettings73.overrideHeight = 0;
        gameSettings73.intValue2 = 1;
        gameSettings72.intValue12 = 0;
        gameSettings72.streamMicVolume = 0.0f;
        gameSettings71.intValue6 = 0;
        gameSettings71.streamCompression = 0;
        gameSettings70.intValue9 = 0;
        gameSettings70.intValue15 = 3;
        gameSettings69.intValue20 = 4000;
        gameSettings69.flag29 = false;
        gameSettings68.invertMouse = false;
        gameSettings68.fboEnable = false;
        gameSettings67.chatLinks = true;
        gameSettings67.flag6 = true;
        gameSettings66.forceUnicodeFont = true;
        gameSettings66.flag20 = true;
        gameSettings65.intValue22 = 0;
        gameSettings65.streamMicToggleBehavior = 1;
        gameSettings64.intValue24 = 0;
        gameSettings64.heldItemTooltips = false;
        gameSettings63.intValue19 = 0;
        gameSettings63.flag4 = false;
        gameSettings62.hideGUI = false;
        gameSettings62.language = "Default";
        gameSettings61.viewBobbing = true;
        gameSettings61.flag16 = true;
        gameSettings60.flag13 = true;
        gameSettings60.flag12 = true;
        gameSettings59.flag31 = true;
        gameSettings59.enableVsync = true;
        gameSettings58.flag33 = true;
        gameSettings58.overrideWidth = 2;
        gameSettings57.flag5 = false;
        gameSettings57.flag37 = false;
        gameSettings56.flag11 = false;
        gameSettings56.intValue28 = 0;
        gameSettings55.limitFramerate = 0;
        gameSettings55.intValue21 = 0;
        gameSettings54.showLagometer = true;
        gameSettings54.flag28 = true;
        gameSettings53.flag32 = true;
        gameSettings53.chatColours = true;
        gameSettings52.flag23 = true;
        gameSettings52.showInventoryAchievementHint = true;
        gameSettings51.flag27 = true;
        gameSettings51.flag34 = true;
        gameSettings50.flag3 = true;
        gameSettings50.flag = true;
        gameSettings49.flag36 = true;
        gameSettings49.flag19 = true;
        gameSettings48.flag30 = true;
        gameSettings48.entityShadows = true;
        gameSettings47.smoothCamera = true;
        Object[] objectArray = new KeyBinding[24];
        objectArray[0] = a.keyBindAttack;
        objectArray[1] = a.keyBindTogglePerspective;
        objectArray[2] = a.keyBindSneak;
        objectArray[3] = a.keyBindDrop;
        objectArray[4] = a.keyBindJump;
        objectArray[5] = a.keyBindUseItem;
        objectArray[6] = a.keyBindLeft;
        objectArray[7] = a.keyBindChat;
        objectArray[8] = a.keyBindStreamStartStop;
        objectArray[9] = a.keyBindRight;
        objectArray[10] = a.keyBindStreamCommercials;
        objectArray[11] = a.keyBindSpectatorOutlines;
        objectArray[12] = a.keyBindFullscreen;
        objectArray[13] = a.keyBindSmoothCamera;
        objectArray[14] = a.keyBindScreenshot;
        objectArray[15] = a.keyBindStreamToggleMic;
        objectArray[16] = a.keyBindSprint;
        objectArray[17] = a.keyBindInventory;
        objectArray[18] = a.keyBindBack;
        objectArray[19] = a.keyBindPickBlock;
        objectArray[20] = a.keyBindStreamPauseUnpause;
        objectArray[21] = a.keyBinding;
        objectArray[22] = a.keyBindCommand;
        objectArray[23] = a.keyBindPlayerList;
        gameSettings47.keyBindsHotbar = (KeyBinding[])ArrayUtils.addAll((Object[])objectArray, (Object[])a.keyBindings);
        GameSettings gameSettings77 = a;
        GameSettings gameSettings78 = a;
        a.difficulty = EnumDifficulty.EASY;
        gameSettings78.text = "";
        gameSettings78.floatValue3 = 70.0f;
        gameSettings77.lastServer = "en_US";
        gameSettings77.flag17 = false;
    }

    public void setSoundLevel(SoundCategory a, float a2) {
        GameSettings a3;
        GameSettings gameSettings = a3;
        gameSettings.mc.getSoundHandler().setSoundLevel(a, a2);
        gameSettings.mapSoundLevels.put(a, Float.valueOf(a2));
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

    public void method2903(GameSettings$Options a, float a2) {
        GameSettings a3;
        GameSettings$Options gameSettings$Options = a;
        a3.setOptionFloatValue(gameSettings$Options, a2);
        if (gameSettings$Options == GameSettings$Options.gameSettings$Options8) {
            a3.chatOpacity = a2;
        }
        if (a == GameSettings$Options.STREAM_FPS) {
            a3.floatValue3 = a2;
        }
        if (a == GameSettings$Options.RENDER_DISTANCE) {
            a3.mouseSensitivity = a2;
        }
        if (a == GameSettings$Options.gameSettings$Options18) {
            a3.intValue5 = (int)a2;
            a3.flag8 = false;
            if (a3.intValue5 <= 0) {
                GameSettings gameSettings = a3;
                gameSettings.intValue5 = (int)GameSettings$Options.gameSettings$Options18.getValueMax();
                gameSettings.flag8 = true;
            }
            a3.method2906();
        }
        if (a == GameSettings$Options.VIEW_BOBBING) {
            a3.fovSetting = a2;
            a3.mc.ingameGUI.getChatGUI().clearChatMessages();
        }
        if (a == GameSettings$Options.CHAT_OPACITY) {
            a3.chatHeightFocused = a2;
            a3.mc.ingameGUI.getChatGUI().clearChatMessages();
        }
        if (a == GameSettings$Options.AMBIENT_OCCLUSION) {
            a3.streamFps = a2;
            a3.mc.ingameGUI.getChatGUI().clearChatMessages();
        }
        if (a == GameSettings$Options.gameSettings$Options3) {
            a3.floatValue = a2;
            a3.mc.ingameGUI.getChatGUI().clearChatMessages();
        }
        if (a == GameSettings$Options.gameSettings$Options50) {
            a3.chatWidth = a2;
            a3.mc.ingameGUI.getChatGUI().clearChatMessages();
        }
        if (a == GameSettings$Options.BLOCK_ALTERNATIVES) {
            int a4 = a3.intValue17;
            a3.intValue17 = (int)a2;
            if ((float)a4 != a2) {
                GameSettings gameSettings = a3;
                GameSettings gameSettings2 = a3;
                gameSettings.mc.getTextureMapBlocks().setMipmapLevels(gameSettings2.intValue17);
                gameSettings.mc.getTextureManager().deleteTexture(TextureMap.locationBlocksTexture);
                gameSettings2.mc.getTextureMapBlocks().setBlurMipmapDirect(false, a3.intValue17 > 0);
                a3.mc.scheduleResourcesRefresh();
            }
        }
        if (a == GameSettings$Options.STREAM_COMPRESSION) {
            a3.showDebugInfo = !a3.showDebugInfo;
            a3.mc.renderGlobal.updateDestroyBlockIcons();
        }
        if (a == GameSettings$Options.GAMMA) {
            a3.intValue10 = (int)a2;
            a3.mc.renderGlobal.loadRenderers();
        }
        if (a == GameSettings$Options.STREAM_MIC_TOGGLE_BEHAVIOR) {
            a3.streamBytesPerPixel = a2;
        }
        if (a == GameSettings$Options.FORCE_UNICODE_FONT) {
            a3.chatHeightUnfocused = a2;
            a3.mc.getTwitchStream().func_152922_k();
        }
        if (a == GameSettings$Options.gameSettings$Options28) {
            a3.saturation = a2;
            a3.mc.getTwitchStream().func_152922_k();
        }
        if (a == GameSettings$Options.gameSettings$Options55) {
            a3.chatScale = a2;
        }
        if (a == GameSettings$Options.SATURATION) {
            a3.floatValue2 = a2;
        }
    }

    public boolean func_181148_f() {
        GameSettings a;
        return a.advancedItemTooltips;
    }

    public void method2904() {
        try {
            GameSettings a;
            PrintWriter a2 = new PrintWriter(new FileWriter(a.optionsFile));
            a2.println("ofRenderDistanceChunks:" + a.intValue10);
            a2.println("ofFogType:" + a.ambientOcclusion);
            PrintWriter printWriter = a2;
            a2.println("ofFogStart:" + a.streamKbps);
            PrintWriter printWriter2 = a2;
            a2.println("ofMipmapType:" + a.intValue4);
            PrintWriter printWriter3 = a2;
            a2.println("ofOcclusionFancy:" + a.touchscreen);
            PrintWriter printWriter4 = a2;
            a2.println("ofSmoothFps:" + a.streamSendMetadata);
            PrintWriter printWriter5 = a2;
            a2.println("ofSmoothWorld:" + a.flag24);
            PrintWriter printWriter6 = a2;
            a2.println("ofAoLevel:" + a.gammaSetting);
            PrintWriter printWriter7 = a2;
            a2.println("ofClouds:" + a.intValue12);
            PrintWriter printWriter8 = a2;
            a2.println("ofCloudsHeight:" + a.streamMicVolume);
            PrintWriter printWriter9 = a2;
            a2.println("ofTrees:" + a.intValue6);
            PrintWriter printWriter10 = a2;
            a2.println("ofDroppedItems:" + a.intValue9);
            PrintWriter printWriter11 = a2;
            a2.println("ofRain:" + a.streamCompression);
            PrintWriter printWriter12 = a2;
            a2.println("ofAnimatedWater:" + a.limitFramerate);
            PrintWriter printWriter13 = a2;
            a2.println("ofAnimatedLava:" + a.intValue21);
            PrintWriter printWriter14 = a2;
            a2.println("ofAnimatedFire:" + a.showLagometer);
            PrintWriter printWriter15 = a2;
            a2.println("ofAnimatedPortal:" + a.flag28);
            PrintWriter printWriter16 = a2;
            a2.println("ofAnimatedRedstone:" + a.flag32);
            PrintWriter printWriter17 = a2;
            a2.println("ofAnimatedExplosion:" + a.chatColours);
            PrintWriter printWriter18 = a2;
            a2.println("ofAnimatedFlame:" + a.flag23);
            PrintWriter printWriter19 = a2;
            a2.println("ofAnimatedSmoke:" + a.showInventoryAchievementHint);
            PrintWriter printWriter20 = a2;
            a2.println("ofVoidParticles:" + a.flag27);
            PrintWriter printWriter21 = a2;
            a2.println("ofWaterParticles:" + a.flag34);
            PrintWriter printWriter22 = a2;
            a2.println("ofPortalParticles:" + a.flag);
            PrintWriter printWriter23 = a2;
            a2.println("ofPotionParticles:" + a.flag36);
            PrintWriter printWriter24 = a2;
            a2.println("ofFireworkParticles:" + a.flag19);
            PrintWriter printWriter25 = a2;
            a2.println("ofDrippingWaterLava:" + a.flag30);
            PrintWriter printWriter26 = a2;
            a2.println("ofAnimatedTerrain:" + a.entityShadows);
            PrintWriter printWriter27 = a2;
            a2.println("ofAnimatedTextures:" + a.smoothCamera);
            PrintWriter printWriter28 = a2;
            a2.println("ofRainSplash:" + a.flag3);
            PrintWriter printWriter29 = a2;
            a2.println("ofLagometer:" + a.flag29);
            PrintWriter printWriter30 = a2;
            a2.println("ofShowFps:" + a.fboEnable);
            PrintWriter printWriter31 = a2;
            a2.println("ofAutoSaveTicks:" + a.intValue20);
            PrintWriter printWriter32 = a2;
            a2.println("ofBetterGrass:" + a.intValue15);
            PrintWriter printWriter33 = a2;
            a2.println("ofConnectedTextures:" + a.overrideWidth);
            PrintWriter printWriter34 = a2;
            a2.println("ofWeather:" + a.chatLinks);
            PrintWriter printWriter35 = a2;
            a2.println("ofSky:" + a.flag6);
            PrintWriter printWriter36 = a2;
            a2.println("ofStars:" + a.forceUnicodeFont);
            PrintWriter printWriter37 = a2;
            a2.println("ofSunMoon:" + a.flag20);
            PrintWriter printWriter38 = a2;
            a2.println("ofVignette:" + a.intValue22);
            PrintWriter printWriter39 = a2;
            a2.println("ofChunkUpdates:" + a.streamMicToggleBehavior);
            PrintWriter printWriter40 = a2;
            a2.println("ofChunkLoading:" + a.intValue24);
            PrintWriter printWriter41 = a2;
            a2.println("ofChunkUpdatesDynamic:" + a.heldItemTooltips);
            PrintWriter printWriter42 = a2;
            a2.println("ofTime:" + a.intValue19);
            PrintWriter printWriter43 = a2;
            a2.println("ofClearWater:" + a.flag4);
            PrintWriter printWriter44 = a2;
            a2.println("ofAaLevel:" + a.overrideHeight);
            PrintWriter printWriter45 = a2;
            a2.println("ofAfLevel:" + a.intValue2);
            PrintWriter printWriter46 = a2;
            a2.println("ofProfiler:" + a.invertMouse);
            PrintWriter printWriter47 = a2;
            a2.println("ofBetterSnow:" + a.hideGUI);
            PrintWriter printWriter48 = a2;
            a2.println("ofSwampColors:" + a.viewBobbing);
            PrintWriter printWriter49 = a2;
            a2.println("ofRandomMobs:" + a.flag16);
            PrintWriter printWriter50 = a2;
            a2.println("ofSmoothBiomes:" + a.flag13);
            PrintWriter printWriter51 = a2;
            a2.println("ofCustomFonts:" + a.flag12);
            printWriter51.println("ofCustomColors:" + a.flag31);
            PrintWriter printWriter52 = a2;
            a2.println("ofCustomSky:" + a.enableVsync);
            PrintWriter printWriter53 = a2;
            printWriter51.println("ofShowCapes:" + a.flag33);
            PrintWriter printWriter54 = a2;
            printWriter51.println("ofNaturalTextures:" + a.flag5);
            PrintWriter printWriter55 = a2;
            printWriter51.println("ofLazyChunkLoading:" + a.allowBlockAlternatives);
            PrintWriter printWriter56 = a2;
            printWriter51.println("ofFullscreenMode:" + a.language);
            PrintWriter printWriter57 = a2;
            printWriter51.println("ofFastMath:" + a.flag37);
            PrintWriter printWriter58 = a2;
            printWriter51.println("ofFastRender:" + a.flag11);
            PrintWriter printWriter59 = a2;
            printWriter51.println("ofTranslucentBlocks:" + a.intValue28);
            PrintWriter printWriter60 = a2;
            printWriter51.println("key_" + a.keyBindForward.getKeyDescription() + ":" + a.keyBindForward.getKeyCode());
            printWriter51.close();
            return;
        }
        catch (Exception a) {
            SystemInfo.method2481("Failed to save options");
            a.printStackTrace();
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    public GameSettings(Minecraft minecraft, File file) {
        void a;
        void a2;
        GameSettings a3;
        GameSettings gameSettings = a3;
        GameSettings gameSettings2 = a3;
        GameSettings gameSettings3 = a3;
        GameSettings gameSettings4 = a3;
        GameSettings gameSettings5 = a3;
        GameSettings gameSettings6 = a3;
        GameSettings gameSettings7 = a3;
        GameSettings gameSettings8 = a3;
        GameSettings gameSettings9 = a3;
        GameSettings gameSettings10 = a3;
        GameSettings gameSettings11 = a3;
        GameSettings gameSettings12 = a3;
        GameSettings gameSettings13 = a3;
        GameSettings gameSettings14 = a3;
        GameSettings gameSettings15 = a3;
        GameSettings gameSettings16 = a3;
        GameSettings gameSettings17 = a3;
        GameSettings gameSettings18 = a3;
        GameSettings gameSettings19 = a3;
        GameSettings gameSettings20 = a3;
        GameSettings gameSettings21 = a3;
        GameSettings gameSettings22 = a3;
        gameSettings22.chatOpacity = 0.5f;
        gameSettings22.intValue10 = -1;
        gameSettings21.flag18 = true;
        gameSettings21.flag14 = true;
        gameSettings20.intValue5 = 120;
        gameSettings20.intValue16 = 2;
        gameSettings19.snooperEnabled = true;
        gameSettings19.intValue18 = 2;
        gameSettings19.resourcePacks = Lists.newArrayList();
        gameSettings18.incompatibleResourcePacks = Lists.newArrayList();
        gameSettings18.chatVisibility = EntityPlayer$EnumChatVisibility.SYSTEM;
        gameSettings18.flag2 = true;
        gameSettings17.fancyGraphics = true;
        gameSettings17.reducedDebugInfo = true;
        gameSettings16.fovSetting = 1.0f;
        gameSettings16.flag15 = true;
        gameSettings15.flag8 = true;
        gameSettings15.anaglyph = false;
        gameSettings14.showDebugInfo = true;
        gameSettings14.flag7 = false;
        gameSettings13.showDebugProfilerChart = true;
        gameSettings13.setModelParts = Sets.newHashSet((Object[])EnumPlayerModelParts.values());
        gameSettings13.flag35 = true;
        gameSettings12.chatWidth = 1.0f;
        gameSettings12.floatValue = 1.0f;
        gameSettings11.streamFps = 0.44366196f;
        gameSettings11.chatHeightFocused = 1.0f;
        gameSettings10.chatLinksPrompt = true;
        gameSettings10.intValue17 = 4;
        gameSettings9.mapSoundLevels = Maps.newEnumMap(SoundCategory.class);
        gameSettings9.streamBytesPerPixel = 0.5f;
        gameSettings8.chatHeightUnfocused = 1.0f;
        gameSettings8.saturation = 1.0f;
        gameSettings7.chatScale = 0.5412844f;
        gameSettings7.floatValue2 = 0.31690142f;
        gameSettings6.mipmapLevels = 1;
        gameSettings6.flag26 = true;
        gameSettings5.text2 = "";
        gameSettings5.intValue26 = 0;
        gameSettings4.intValue7 = 0;
        gameSettings4.intValue14 = 0;
        gameSettings3.advancedItemTooltips = true;
        gameSettings3.flag38 = true;
        GameSettings gameSettings23 = a3;
        gameSettings2.keyBindSneak = new KeyBinding("key.forward", 17, "key.categories.movement");
        GameSettings gameSettings24 = a3;
        gameSettings23.keyBindDrop = new KeyBinding("key.left", 30, "key.categories.movement");
        GameSettings gameSettings25 = a3;
        gameSettings2.keyBindJump = new KeyBinding("key.back", 31, "key.categories.movement");
        GameSettings gameSettings26 = a3;
        gameSettings2.keyBindUseItem = new KeyBinding("key.right", 32, "key.categories.movement");
        GameSettings gameSettings27 = a3;
        gameSettings2.keyBindLeft = new KeyBinding("key.jump", 57, "key.categories.movement");
        GameSettings gameSettings28 = a3;
        gameSettings2.keyBindChat = new KeyBinding("key.sneak", 42, "key.categories.movement");
        GameSettings gameSettings29 = a3;
        gameSettings2.keyBindStreamStartStop = new KeyBinding("key.sprint", 29, "key.categories.movement");
        GameSettings gameSettings30 = a3;
        gameSettings2.keyBindStreamCommercials = new KeyBinding("key.inventory", 18, "key.categories.inventory");
        GameSettings gameSettings31 = a3;
        gameSettings2.keyBindTogglePerspective = new KeyBinding("key.use", -99, "key.categories.gameplay");
        GameSettings gameSettings32 = a3;
        gameSettings2.keyBindRight = new KeyBinding("key.drop", 16, "key.categories.gameplay");
        GameSettings gameSettings33 = a3;
        gameSettings2.keyBindAttack = new KeyBinding("key.attack", -100, "key.categories.gameplay");
        GameSettings gameSettings34 = a3;
        gameSettings2.keyBindSmoothCamera = new KeyBinding("key.pickItem", -98, "key.categories.gameplay");
        GameSettings gameSettings35 = a3;
        gameSettings2.keyBindSpectatorOutlines = new KeyBinding("key.chat", 20, "key.categories.multiplayer");
        GameSettings gameSettings36 = a3;
        gameSettings2.keyBindFullscreen = new KeyBinding("key.playerlist", 15, "key.categories.multiplayer");
        GameSettings gameSettings37 = a3;
        gameSettings2.keyBindScreenshot = new KeyBinding("key.command", 53, "key.categories.multiplayer");
        GameSettings gameSettings38 = a3;
        gameSettings2.keyBindStreamToggleMic = new KeyBinding("key.screenshot", 60, "key.categories.misc");
        GameSettings gameSettings39 = a3;
        gameSettings2.keyBindSprint = new KeyBinding("key.togglePerspective", 63, "key.categories.misc");
        GameSettings gameSettings40 = a3;
        gameSettings2.keyBindInventory = new KeyBinding("Backview", 0, "key.categories.misc");
        GameSettings gameSettings41 = a3;
        gameSettings2.keyBindCommand = new KeyBinding("key.fullscreen", 87, "key.categories.misc");
        GameSettings gameSettings42 = a3;
        gameSettings2.keyBindPlayerList = new KeyBinding("key.spectatorOutlines", 0, "key.categories.misc");
        GameSettings gameSettings43 = a3;
        gameSettings2.keyBindBack = new KeyBinding("key.streamStartStop", 64, "key.categories.stream");
        GameSettings gameSettings44 = a3;
        gameSettings2.keyBindPickBlock = new KeyBinding("key.streamPauseUnpause", 65, "key.categories.stream");
        GameSettings gameSettings45 = a3;
        gameSettings.keyBindStreamPauseUnpause = new KeyBinding("key.streamCommercial", 0, "key.categories.stream");
        GameSettings gameSettings46 = a3;
        gameSettings.keyBinding = new KeyBinding("key.streamToggleMic", 0, "key.categories.stream");
        KeyBinding[] keyBindingArray = new KeyBinding[9];
        keyBindingArray[0] = new KeyBinding("key.hotbar.1", 2, "key.categories.inventory");
        keyBindingArray[1] = new KeyBinding("key.hotbar.2", 3, "key.categories.inventory");
        keyBindingArray[2] = new KeyBinding("key.hotbar.3", 4, "key.categories.inventory");
        keyBindingArray[3] = new KeyBinding("key.hotbar.4", 5, "key.categories.inventory");
        keyBindingArray[4] = new KeyBinding("key.hotbar.5", 6, "key.categories.inventory");
        keyBindingArray[5] = new KeyBinding("key.hotbar.6", 7, "key.categories.inventory");
        keyBindingArray[6] = new KeyBinding("key.hotbar.7", 8, "key.categories.inventory");
        keyBindingArray[7] = new KeyBinding("key.hotbar.8", 9, "key.categories.inventory");
        keyBindingArray[8] = new KeyBinding("key.hotbar.9", 10, "key.categories.inventory");
        gameSettings.keyBindings = keyBindingArray;
        GameSettings gameSettings47 = a3;
        GameSettings gameSettings48 = a3;
        GameSettings gameSettings49 = a3;
        GameSettings gameSettings50 = a3;
        GameSettings gameSettings51 = a3;
        GameSettings gameSettings52 = a3;
        GameSettings gameSettings53 = a3;
        GameSettings gameSettings54 = a3;
        GameSettings gameSettings55 = a3;
        GameSettings gameSettings56 = a3;
        GameSettings gameSettings57 = a3;
        GameSettings gameSettings58 = a3;
        GameSettings gameSettings59 = a3;
        GameSettings gameSettings60 = a3;
        GameSettings gameSettings61 = a3;
        GameSettings gameSettings62 = a3;
        GameSettings gameSettings63 = a3;
        GameSettings gameSettings64 = a3;
        GameSettings gameSettings65 = a3;
        GameSettings gameSettings66 = a3;
        GameSettings gameSettings67 = a3;
        GameSettings gameSettings68 = a3;
        GameSettings gameSettings69 = a3;
        GameSettings gameSettings70 = a3;
        GameSettings gameSettings71 = a3;
        GameSettings gameSettings72 = a3;
        GameSettings gameSettings73 = a3;
        GameSettings gameSettings74 = a3;
        GameSettings gameSettings75 = a3;
        GameSettings gameSettings76 = a3;
        a3.ambientOcclusion = 1;
        gameSettings76.streamKbps = 0.8f;
        gameSettings76.intValue4 = 0;
        gameSettings75.touchscreen = 0;
        gameSettings75.streamSendMetadata = false;
        gameSettings74.flag24 = SystemInfo.method2483();
        gameSettings74.allowBlockAlternatives = SystemInfo.method2483();
        gameSettings74.gammaSetting = 1.0f;
        gameSettings73.overrideHeight = 0;
        gameSettings73.intValue2 = 1;
        gameSettings72.intValue12 = 0;
        gameSettings72.streamMicVolume = 0.0f;
        gameSettings71.intValue6 = 0;
        gameSettings71.streamCompression = 0;
        gameSettings70.intValue9 = 0;
        gameSettings70.intValue15 = 3;
        gameSettings69.intValue20 = 4000;
        gameSettings69.flag29 = false;
        gameSettings68.invertMouse = false;
        gameSettings68.fboEnable = false;
        gameSettings67.chatLinks = true;
        gameSettings67.flag6 = true;
        gameSettings66.forceUnicodeFont = true;
        gameSettings66.flag20 = true;
        gameSettings65.intValue22 = 0;
        gameSettings65.streamMicToggleBehavior = 1;
        gameSettings64.intValue24 = 0;
        gameSettings64.heldItemTooltips = false;
        gameSettings63.intValue19 = 0;
        gameSettings63.flag4 = false;
        gameSettings62.hideGUI = false;
        gameSettings62.language = "Default";
        gameSettings61.viewBobbing = true;
        gameSettings61.flag16 = true;
        gameSettings60.flag13 = true;
        gameSettings60.flag12 = true;
        gameSettings59.flag31 = true;
        gameSettings59.enableVsync = true;
        gameSettings58.flag33 = true;
        gameSettings58.overrideWidth = 2;
        gameSettings57.flag5 = false;
        gameSettings57.flag37 = false;
        gameSettings56.flag11 = false;
        gameSettings56.intValue28 = 0;
        gameSettings55.limitFramerate = 0;
        gameSettings55.intValue21 = 0;
        gameSettings54.showLagometer = true;
        gameSettings54.flag28 = true;
        gameSettings53.flag32 = true;
        gameSettings53.chatColours = true;
        gameSettings52.flag23 = true;
        gameSettings52.showInventoryAchievementHint = true;
        gameSettings51.flag27 = true;
        gameSettings51.flag34 = true;
        gameSettings50.flag3 = true;
        gameSettings50.flag = true;
        gameSettings49.flag36 = true;
        gameSettings49.flag19 = true;
        gameSettings48.flag30 = true;
        gameSettings48.entityShadows = true;
        gameSettings47.smoothCamera = true;
        Object[] objectArray = new KeyBinding[24];
        objectArray[0] = a3.keyBindAttack;
        objectArray[1] = a3.keyBindTogglePerspective;
        objectArray[2] = a3.keyBindSneak;
        objectArray[3] = a3.keyBindDrop;
        objectArray[4] = a3.keyBindJump;
        objectArray[5] = a3.keyBindUseItem;
        objectArray[6] = a3.keyBindLeft;
        objectArray[7] = a3.keyBindChat;
        objectArray[8] = a3.keyBindStreamStartStop;
        objectArray[9] = a3.keyBindRight;
        objectArray[10] = a3.keyBindStreamCommercials;
        objectArray[11] = a3.keyBindSpectatorOutlines;
        objectArray[12] = a3.keyBindFullscreen;
        objectArray[13] = a3.keyBindSmoothCamera;
        objectArray[14] = a3.keyBindScreenshot;
        objectArray[15] = a3.keyBindStreamToggleMic;
        objectArray[16] = a3.keyBindSprint;
        objectArray[17] = a3.keyBindInventory;
        objectArray[18] = a3.keyBindBack;
        objectArray[19] = a3.keyBindPickBlock;
        objectArray[20] = a3.keyBindStreamPauseUnpause;
        objectArray[21] = a3.keyBinding;
        objectArray[22] = a3.keyBindCommand;
        objectArray[23] = a3.keyBindPlayerList;
        gameSettings47.keyBindsHotbar = (KeyBinding[])ArrayUtils.addAll((Object[])objectArray, (Object[])a3.keyBindings);
        GameSettings gameSettings77 = a3;
        GameSettings gameSettings78 = a3;
        GameSettings gameSettings79 = a3;
        gameSettings79.difficulty = EnumDifficulty.EASY;
        gameSettings79.text = "";
        gameSettings78.floatValue3 = 70.0f;
        gameSettings78.lastServer = "en_US";
        gameSettings77.flag17 = false;
        gameSettings77.mc = a2;
        GameSettings gameSettings80 = a3;
        a3.file = new File((File)a, "options.txt");
        GameSettings gameSettings81 = a3;
        gameSettings80.optionsFile = new File((File)a, "optionsof.txt");
        a3.intValue5 = (int)GameSettings$Options.gameSettings$Options18.getValueMax();
        GameSettings gameSettings82 = a3;
        a3.keyBindForward = new KeyBinding("Zoom", 46, "key.categories.misc");
        a3.keyBindsHotbar = (KeyBinding[])ArrayUtils.add((Object[])a3.keyBindsHotbar, (Object)a3.keyBindForward);
        GameSettings$Options.GAMMA.setValueMax(32.0f);
        GameSettings gameSettings83 = a3;
        gameSettings83.intValue10 = 8;
        gameSettings83.method2907();
        SystemInfo.method2514(gameSettings83);
    }

    public void method2905(GameSettings$Options a, int a2) {
        GameSettings a3;
        GameSettings$Options gameSettings$Options = a;
        a3.setOptionValue(gameSettings$Options, a2);
        if (gameSettings$Options == GameSettings$Options.SENSITIVITY) {
            a3.flag39 = !a3.flag39;
        }
        if (a == GameSettings$Options.gameSettings$Options51) {
            a3.intValue27 = a3.intValue27 + a2 & 3;
        }
        if (a == GameSettings$Options.STREAM_KBPS) {
            a3.streamChatUserFilter = (a3.streamChatUserFilter + a2) % 3;
        }
        if (a == GameSettings$Options.gameSettings$Options47) {
            a3.flag18 = !a3.flag18;
        }
        if (a == GameSettings$Options.PARTICLES) {
            a3.intValue16 = (a3.intValue16 + a2) % 3;
        }
        if (a == GameSettings$Options.gameSettings$Options59) {
            a3.flag17 = !a3.flag17;
            a3.mc.standardGalacticFontRenderer.setBidiFlag(a3.mc.getLanguageManager().isCurrentLocaleUnicode() || a3.flag17);
        }
        if (a == GameSettings$Options.gameSettings$Options22) {
            a3.flag14 = !a3.flag14;
        }
        if (a == GameSettings$Options.gameSettings$Options11) {
            a3.flag9 = !a3.flag9;
            a3.mc.updateDisplayMode();
        }
        if (a == GameSettings$Options.MIPMAP_LEVELS) {
            a3.snooperEnabled = !a3.snooperEnabled;
            GameSettings gameSettings = a3;
            gameSettings.method2908();
            gameSettings.mc.renderGlobal.updateDestroyBlockIcons();
        }
        if (a == GameSettings$Options.gameSettings$Options35) {
            GameSettings gameSettings = a3;
            gameSettings.intValue18 = (gameSettings.intValue18 + a2) % 3;
            gameSettings.mc.renderGlobal.updateDestroyBlockIcons();
        }
        if (a == GameSettings$Options.STREAM_SEND_METADATA) {
            a3.chatVisibility = EntityPlayer$EnumChatVisibility.getEnumChatVisibility((a3.chatVisibility.getChatVisibility() + a2) % 3);
        }
        if (a == GameSettings$Options.STREAM_CHAT_USER_FILTER) {
            a3.mipmapLevels = (a3.mipmapLevels + a2) % 3;
        }
        if (a == GameSettings$Options.gameSettings$Options27) {
            a3.flag26 = !a3.flag26;
        }
        if (a == GameSettings$Options.gameSettings$Options44) {
            a3.intValue26 = (a3.intValue26 + a2) % 3;
        }
        if (a == GameSettings$Options.gameSettings$Options43) {
            a3.intValue7 = (a3.intValue7 + a2) % 3;
        }
        if (a == GameSettings$Options.gameSettings$Options61) {
            a3.intValue14 = (a3.intValue14 + a2) % 2;
        }
        if (a == GameSettings$Options.CHAT_VISIBILITY) {
            a3.flag2 = !a3.flag2;
        }
        if (a == GameSettings$Options.gameSettings$Options13) {
            a3.fancyGraphics = !a3.fancyGraphics;
        }
        if (a == GameSettings$Options.STREAM_VOLUME_SYSTEM) {
            a3.reducedDebugInfo = !a3.reducedDebugInfo;
        }
        if (a == GameSettings$Options.gameSettings$Options10) {
            a3.flag15 = !a3.flag15;
        }
        if (a == GameSettings$Options.CHAT_LINKS) {
            a3.flag21 = !a3.flag21;
        }
        if (a == GameSettings$Options.gameSettings$Options21) {
            a3.pauseOnLostFocus = !a3.pauseOnLostFocus;
            if (a3.mc.isUnicode() != a3.pauseOnLostFocus) {
                a3.mc.stopIntegratedServer();
            }
        }
        if (a == GameSettings$Options.USE_VBO) {
            a3.flag8 = !a3.flag8;
            Display.setVSyncEnabled((boolean)a3.flag8);
        }
        if (a == GameSettings$Options.gameSettings$Options19) {
            a3.anaglyph = !a3.anaglyph;
            a3.mc.renderGlobal.updateDestroyBlockIcons();
        }
        if (a == GameSettings$Options.STREAM_COMPRESSION) {
            a3.showDebugInfo = !a3.showDebugInfo;
            a3.mc.renderGlobal.updateDestroyBlockIcons();
        }
        if (a == GameSettings$Options.gameSettings$Options29) {
            a3.flag7 = !a3.flag7;
        }
        if (a == GameSettings$Options.gameSettings$Options45) {
            a3.flag38 = !a3.flag38;
        }
        a3.loadOptions();
    }

    public void method2906() {
        GameSettings a;
        Display.setVSyncEnabled((boolean)a.flag8);
    }

    /*
     * Exception decompiling
     */
    public void method2907() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [1[TRYBLOCK]], but top level block is 8[WHILELOOP]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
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

    public static boolean isKeyDown(KeyBinding a) {
        int a2 = a.getKeyCode();
        if (a2 >= -100) {
            if (a2 <= 255) {
                if (a.getKeyCode() == 0) {
                    return false;
                }
                if (a.getKeyCode() < 0) {
                    return Mouse.isButtonDown((int)(a.getKeyCode() + 100));
                }
                return Keyboard.isKeyDown((int)a.getKeyCode());
            }
        }
        return false;
    }

    /*
     * Enabled aggressive block sorting
     */
    private void method2908() {
        GameSettings a;
        switch (a.intValue12) {
            case 1: {
                a.intValue16 = 1;
                return;
            }
            case 2: {
                a.intValue16 = 2;
                return;
            }
            case 3: {
                a.intValue16 = 0;
                return;
            }
        }
        GameSettings gameSettings = a;
        if (a.snooperEnabled) {
            gameSettings.intValue16 = 2;
            return;
        }
        gameSettings.intValue16 = 1;
    }

    public void setModelPartEnabled(EnumPlayerModelParts a, boolean a2) {
        GameSettings gameSettings;
        GameSettings a3;
        if (a2) {
            GameSettings gameSettings2 = a3;
            gameSettings = gameSettings2;
            gameSettings2.setModelParts.add(a);
        } else {
            GameSettings gameSettings3 = a3;
            gameSettings = gameSettings3;
            gameSettings3.setModelParts.remove((Object)a);
        }
        gameSettings();
    }

    /*
     * Enabled aggressive block sorting
     */
    public boolean getOptionOrdinalValue(GameSettings$Options a) {
        switch (GameSettings$2.field_151477_a[a.ordinal()]) {
            case 1: {
                GameSettings a2;
                return a2.flag39;
            }
            case 2: {
                GameSettings a2;
                return a2.flag18;
            }
            case 3: {
                GameSettings a2;
                return a2.flag9;
            }
            case 4: {
                GameSettings a2;
                return a2.flag14;
            }
            case 5: {
                GameSettings a2;
                return a2.flag2;
            }
            case 6: {
                GameSettings a2;
                return a2.fancyGraphics;
            }
            case 7: {
                GameSettings a2;
                return a2.reducedDebugInfo;
            }
            case 8: {
                GameSettings a2;
                return a2.flag15;
            }
            case 9: {
                GameSettings a2;
                return a2.pauseOnLostFocus;
            }
            case 10: {
                GameSettings a2;
                return a2.flag8;
            }
            case 11: {
                GameSettings a2;
                return a2.anaglyph;
            }
            case 12: {
                GameSettings a2;
                return a2.flag21;
            }
            case 13: {
                GameSettings a2;
                return a2.flag26;
            }
            case 14: {
                GameSettings a2;
                return a2.flag17;
            }
            case 15: {
                GameSettings a2;
                return a2.showDebugInfo;
            }
            case 16: {
                GameSettings a2;
                return a2.flag7;
            }
            case 17: {
                GameSettings a2;
                return a2.flag38;
            }
        }
        return false;
    }

    public void method2909(boolean a) {
        GameSettings a2;
        int a3 = a ? 0 : 2;
        GameSettings gameSettings = a2;
        GameSettings gameSettings2 = a2;
        GameSettings gameSettings3 = a2;
        GameSettings gameSettings4 = a2;
        GameSettings gameSettings5 = a2;
        gameSettings5.intValue21 = a2.limitFramerate = a3;
        gameSettings5.showLagometer = a;
        gameSettings4.flag32 = a2.flag28 = a;
        gameSettings4.chatColours = a;
        gameSettings3.showInventoryAchievementHint = a2.flag23 = a;
        gameSettings3.flag27 = a;
        gameSettings2.flag3 = a2.flag34 = a;
        gameSettings2.flag = a;
        gameSettings.flag19 = a2.flag36 = a;
        gameSettings.streamChatUserFilter = a ? 0 : 2;
        GameSettings gameSettings6 = a2;
        gameSettings6.entityShadows = a2.flag30 = a;
        gameSettings6.smoothCamera = a;
    }

    private static String getTranslation(String[] a, int a2) {
        if (a2 < 0 || a2 >= a.length) {
            a2 = 0;
        }
        return I18n.format(a[a2], new Object[0]);
    }

    public static String getKeyDisplayString(int a) {
        if (a < 0) {
            Object[] objectArray = new Object[1];
            objectArray[0] = a + 101;
            return I18n.format("key.mouseButton", objectArray);
        }
        if (a < 256) {
            return Keyboard.getKeyName((int)a);
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = Character.valueOf((char)(a - 256));
        return String.format("%c", objectArray).toUpperCase();
    }

    public float getOptionFloatValue(GameSettings$Options a) {
        GameSettings a2;
        if (a == GameSettings$Options.gameSettings$Options58) {
            return a2.streamMicVolume;
        }
        if (a == GameSettings$Options.CHAT_WIDTH) {
            return a2.gammaSetting;
        }
        if (a == GameSettings$Options.gameSettings$Options53) {
            return a2.overrideHeight;
        }
        if (a == GameSettings$Options.gameSettings$Options12) {
            return a2.intValue2;
        }
        if (a == GameSettings$Options.gameSettings$Options60) {
            return a2.intValue4;
        }
        if (a == GameSettings$Options.gameSettings$Options18) {
            if ((float)a2.intValue5 == GameSettings$Options.gameSettings$Options18.getValueMax() && a2.flag8) {
                return 0.0f;
            }
            return a2.intValue5;
        }
        if (a == GameSettings$Options.STREAM_FPS) {
            return a2.floatValue3;
        }
        if (a == GameSettings$Options.RENDER_DISTANCE) {
            return a2.mouseSensitivity;
        }
        if (a == GameSettings$Options.gameSettings$Options41) {
            return a2.streamGameVolume;
        }
        if (a == GameSettings$Options.gameSettings$Options8) {
            return a2.chatOpacity;
        }
        if (a == GameSettings$Options.VIEW_BOBBING) {
            return a2.fovSetting;
        }
        if (a == GameSettings$Options.CHAT_OPACITY) {
            return a2.chatHeightFocused;
        }
        if (a == GameSettings$Options.AMBIENT_OCCLUSION) {
            return a2.streamFps;
        }
        if (a == GameSettings$Options.gameSettings$Options50) {
            return a2.chatWidth;
        }
        if (a == GameSettings$Options.gameSettings$Options3) {
            return a2.floatValue;
        }
        if (a == GameSettings$Options.gameSettings$Options18) {
            return a2.intValue5;
        }
        if (a == GameSettings$Options.BLOCK_ALTERNATIVES) {
            return a2.intValue17;
        }
        if (a == GameSettings$Options.GAMMA) {
            return a2.intValue10;
        }
        if (a == GameSettings$Options.STREAM_MIC_TOGGLE_BEHAVIOR) {
            return a2.streamBytesPerPixel;
        }
        if (a == GameSettings$Options.FORCE_UNICODE_FONT) {
            return a2.chatHeightUnfocused;
        }
        if (a == GameSettings$Options.gameSettings$Options28) {
            return a2.saturation;
        }
        if (a == GameSettings$Options.gameSettings$Options55) {
            return a2.chatScale;
        }
        if (a == GameSettings$Options.SATURATION) {
            return a2.floatValue2;
        }
        return 0.0f;
    }

    private float parseFloat(String a) {
        if (a.equals("true")) {
            return 1.0f;
        }
        if (a.equals("false")) {
            return 0.0f;
        }
        return Float.parseFloat(a);
    }

    private String method2910(GameSettings$Options a) {
        GameSettings a2;
        String a3 = I18n.format(a.getEnumString(), new Object[0]) + ": ";
        if (a3 == null) {
            a3 = a.getEnumString();
        }
        if (a == GameSettings$Options.GAMMA) {
            int a4 = (int)a2.getOptionFloatValue(a);
            String a5 = "Tiny";
            int a6 = 2;
            if (a4 >= 4) {
                a5 = "Short";
                a6 = 4;
            }
            if (a4 >= 8) {
                a5 = "Normal";
                a6 = 8;
            }
            if (a4 >= 16) {
                a5 = "Far";
                a6 = 16;
            }
            if (a4 >= 32) {
                a5 = "Extreme";
                a6 = 32;
            }
            int a7 = a2.intValue10 - a6;
            String a8 = a5;
            if (a7 > 0) {
                a8 = new StringBuilder().insert(0, a5).append("+").toString();
            }
            return new StringBuilder().insert(0, a3).append(a4).append(" ").append(a8).append("").toString();
        }
        if (a == GameSettings$Options.gameSettings$Options2) {
            switch (a2.ambientOcclusion) {
                case 1: {
                    return new StringBuilder().insert(0, a3).append("Fast").toString();
                }
                case 2: {
                    return new StringBuilder().insert(0, a3).append("Fancy").toString();
                }
                case 3: {
                    return new StringBuilder().insert(0, a3).append("OFF").toString();
                }
            }
            return new StringBuilder().insert(0, a3).append("OFF").toString();
        }
        if (a == GameSettings$Options.gameSettings$Options25) {
            return new StringBuilder().insert(0, a3).append(a2.streamKbps).toString();
        }
        if (a == GameSettings$Options.gameSettings$Options60) {
            switch (a2.intValue4) {
                case 0: {
                    return new StringBuilder().insert(0, a3).append("Nearest").toString();
                }
                case 1: {
                    return new StringBuilder().insert(0, a3).append("Linear").toString();
                }
                case 2: {
                    return new StringBuilder().insert(0, a3).append("Bilinear").toString();
                }
                case 3: {
                    return new StringBuilder().insert(0, a3).append("Trilinear").toString();
                }
            }
            return new StringBuilder().insert(0, a3).append("Nearest").toString();
        }
        if (a == GameSettings$Options.STREAM_BYTES_PER_PIXEL) {
            StringBuilder stringBuilder;
            if (a2.streamSendMetadata) {
                stringBuilder = new StringBuilder();
                return stringBuilder.insert(0, a3).append("ON").toString();
            }
            stringBuilder = new StringBuilder();
            return stringBuilder.insert(0, a3).append("OFF").toString();
        }
        if (a == GameSettings$Options.gameSettings$Options54) {
            StringBuilder stringBuilder;
            if (a2.flag24) {
                stringBuilder = new StringBuilder();
                return stringBuilder.insert(0, a3).append("ON").toString();
            }
            stringBuilder = new StringBuilder();
            return stringBuilder.insert(0, a3).append("OFF").toString();
        }
        if (a == GameSettings$Options.gameSettings$Options20) {
            switch (a2.intValue12) {
                case 1: {
                    return new StringBuilder().insert(0, a3).append("Fast").toString();
                }
                case 2: {
                    return new StringBuilder().insert(0, a3).append("Fancy").toString();
                }
                case 3: {
                    return new StringBuilder().insert(0, a3).append("OFF").toString();
                }
            }
            return new StringBuilder().insert(0, a3).append("Default").toString();
        }
        if (a == GameSettings$Options.gameSettings$Options34) {
            switch (a2.intValue6) {
                case 1: {
                    return new StringBuilder().insert(0, a3).append("Fast").toString();
                }
                case 2: {
                    return new StringBuilder().insert(0, a3).append("Fancy").toString();
                }
            }
            return new StringBuilder().insert(0, a3).append("Default").toString();
        }
        if (a == GameSettings$Options.STREAM_VOLUME_MIC) {
            switch (a2.intValue9) {
                case 1: {
                    return new StringBuilder().insert(0, a3).append("Fast").toString();
                }
                case 2: {
                    return new StringBuilder().insert(0, a3).append("Fancy").toString();
                }
            }
            return new StringBuilder().insert(0, a3).append("Default").toString();
        }
        if (a == GameSettings$Options.REDUCED_DEBUG_INFO) {
            switch (a2.streamCompression) {
                case 1: {
                    return new StringBuilder().insert(0, a3).append("Fast").toString();
                }
                case 2: {
                    return new StringBuilder().insert(0, a3).append("Fancy").toString();
                }
                case 3: {
                    return new StringBuilder().insert(0, a3).append("OFF").toString();
                }
            }
            return new StringBuilder().insert(0, a3).append("Default").toString();
        }
        if (a == GameSettings$Options.gameSettings$Options15) {
            switch (a2.limitFramerate) {
                case 1: {
                    return new StringBuilder().insert(0, a3).append("Dynamic").toString();
                }
                case 2: {
                    return new StringBuilder().insert(0, a3).append("OFF").toString();
                }
            }
            return new StringBuilder().insert(0, a3).append("ON").toString();
        }
        if (a == GameSettings$Options.FOV) {
            switch (a2.intValue21) {
                case 1: {
                    return new StringBuilder().insert(0, a3).append("Dynamic").toString();
                }
                case 2: {
                    return new StringBuilder().insert(0, a3).append("OFF").toString();
                }
            }
            return new StringBuilder().insert(0, a3).append("ON").toString();
        }
        if (a == GameSettings$Options.gameSettings$Options36) {
            StringBuilder stringBuilder;
            if (a2.showLagometer) {
                stringBuilder = new StringBuilder();
                return stringBuilder.insert(0, a3).append("ON").toString();
            }
            stringBuilder = new StringBuilder();
            return stringBuilder.insert(0, a3).append("OFF").toString();
        }
        if (a == GameSettings$Options.gameSettings$Options33) {
            StringBuilder stringBuilder;
            if (a2.flag28) {
                stringBuilder = new StringBuilder();
                return stringBuilder.insert(0, a3).append("ON").toString();
            }
            stringBuilder = new StringBuilder();
            return stringBuilder.insert(0, a3).append("OFF").toString();
        }
        if (a == GameSettings$Options.gameSettings$Options49) {
            StringBuilder stringBuilder;
            if (a2.flag32) {
                stringBuilder = new StringBuilder();
                return stringBuilder.insert(0, a3).append("ON").toString();
            }
            stringBuilder = new StringBuilder();
            return stringBuilder.insert(0, a3).append("OFF").toString();
        }
        if (a == GameSettings$Options.GRAPHICS) {
            StringBuilder stringBuilder;
            if (a2.chatColours) {
                stringBuilder = new StringBuilder();
                return stringBuilder.insert(0, a3).append("ON").toString();
            }
            stringBuilder = new StringBuilder();
            return stringBuilder.insert(0, a3).append("OFF").toString();
        }
        if (a == GameSettings$Options.gameSettings$Options42) {
            StringBuilder stringBuilder;
            if (a2.flag23) {
                stringBuilder = new StringBuilder();
                return stringBuilder.insert(0, a3).append("ON").toString();
            }
            stringBuilder = new StringBuilder();
            return stringBuilder.insert(0, a3).append("OFF").toString();
        }
        if (a == GameSettings$Options.gameSettings$Options37) {
            StringBuilder stringBuilder;
            if (a2.showInventoryAchievementHint) {
                stringBuilder = new StringBuilder();
                return stringBuilder.insert(0, a3).append("ON").toString();
            }
            stringBuilder = new StringBuilder();
            return stringBuilder.insert(0, a3).append("OFF").toString();
        }
        if (a == GameSettings$Options.gameSettings$Options26) {
            StringBuilder stringBuilder;
            if (a2.flag27) {
                stringBuilder = new StringBuilder();
                return stringBuilder.insert(0, a3).append("ON").toString();
            }
            stringBuilder = new StringBuilder();
            return stringBuilder.insert(0, a3).append("OFF").toString();
        }
        if (a == GameSettings$Options.GUI_SCALE) {
            StringBuilder stringBuilder;
            if (a2.flag34) {
                stringBuilder = new StringBuilder();
                return stringBuilder.insert(0, a3).append("ON").toString();
            }
            stringBuilder = new StringBuilder();
            return stringBuilder.insert(0, a3).append("OFF").toString();
        }
        if (a == GameSettings$Options.STREAM_CHAT_ENABLED) {
            StringBuilder stringBuilder;
            if (a2.flag) {
                stringBuilder = new StringBuilder();
                return stringBuilder.insert(0, a3).append("ON").toString();
            }
            stringBuilder = new StringBuilder();
            return stringBuilder.insert(0, a3).append("OFF").toString();
        }
        if (a == GameSettings$Options.gameSettings$Options52) {
            StringBuilder stringBuilder;
            if (a2.flag36) {
                stringBuilder = new StringBuilder();
                return stringBuilder.insert(0, a3).append("ON").toString();
            }
            stringBuilder = new StringBuilder();
            return stringBuilder.insert(0, a3).append("OFF").toString();
        }
        if (a == GameSettings$Options.TOUCHSCREEN) {
            StringBuilder stringBuilder;
            if (a2.flag19) {
                stringBuilder = new StringBuilder();
                return stringBuilder.insert(0, a3).append("ON").toString();
            }
            stringBuilder = new StringBuilder();
            return stringBuilder.insert(0, a3).append("OFF").toString();
        }
        if (a == GameSettings$Options.gameSettings$Options) {
            StringBuilder stringBuilder;
            if (a2.flag30) {
                stringBuilder = new StringBuilder();
                return stringBuilder.insert(0, a3).append("ON").toString();
            }
            stringBuilder = new StringBuilder();
            return stringBuilder.insert(0, a3).append("OFF").toString();
        }
        if (a == GameSettings$Options.gameSettings$Options17) {
            StringBuilder stringBuilder;
            if (a2.entityShadows) {
                stringBuilder = new StringBuilder();
                return stringBuilder.insert(0, a3).append("ON").toString();
            }
            stringBuilder = new StringBuilder();
            return stringBuilder.insert(0, a3).append("OFF").toString();
        }
        if (a == GameSettings$Options.gameSettings$Options46) {
            StringBuilder stringBuilder;
            if (a2.smoothCamera) {
                stringBuilder = new StringBuilder();
                return stringBuilder.insert(0, a3).append("ON").toString();
            }
            stringBuilder = new StringBuilder();
            return stringBuilder.insert(0, a3).append("OFF").toString();
        }
        if (a == GameSettings$Options.SNOOPER_ENABLED) {
            StringBuilder stringBuilder;
            if (a2.flag3) {
                stringBuilder = new StringBuilder();
                return stringBuilder.insert(0, a3).append("ON").toString();
            }
            stringBuilder = new StringBuilder();
            return stringBuilder.insert(0, a3).append("OFF").toString();
        }
        if (a == GameSettings$Options.CHAT_HEIGHT_UNFOCUSED) {
            StringBuilder stringBuilder;
            if (a2.flag29) {
                stringBuilder = new StringBuilder();
                return stringBuilder.insert(0, a3).append("ON").toString();
            }
            stringBuilder = new StringBuilder();
            return stringBuilder.insert(0, a3).append("OFF").toString();
        }
        if (a == GameSettings$Options.gameSettings$Options7) {
            StringBuilder stringBuilder;
            if (a2.fboEnable) {
                stringBuilder = new StringBuilder();
                return stringBuilder.insert(0, a3).append("ON").toString();
            }
            stringBuilder = new StringBuilder();
            return stringBuilder.insert(0, a3).append("OFF").toString();
        }
        if (a == GameSettings$Options.RENDER_CLOUDS) {
            if (a2.intValue20 <= 40) {
                return new StringBuilder().insert(0, a3).append("Default (2s)").toString();
            }
            if (a2.intValue20 <= 400) {
                return new StringBuilder().insert(0, a3).append("20s").toString();
            }
            if (a2.intValue20 <= 4000) {
                return new StringBuilder().insert(0, a3).append("3min").toString();
            }
            return new StringBuilder().insert(0, a3).append("30min").toString();
        }
        if (a == GameSettings$Options.gameSettings$Options57) {
            switch (a2.intValue15) {
                case 1: {
                    return new StringBuilder().insert(0, a3).append("Fast").toString();
                }
                case 2: {
                    return new StringBuilder().insert(0, a3).append("Fancy").toString();
                }
            }
            return new StringBuilder().insert(0, a3).append("OFF").toString();
        }
        if (a == GameSettings$Options.USE_FULLSCREEN) {
            switch (a2.overrideWidth) {
                case 1: {
                    return new StringBuilder().insert(0, a3).append("Fast").toString();
                }
                case 2: {
                    return new StringBuilder().insert(0, a3).append("Fancy").toString();
                }
            }
            return new StringBuilder().insert(0, a3).append("OFF").toString();
        }
        if (a == GameSettings$Options.gameSettings$Options23) {
            StringBuilder stringBuilder;
            if (a2.chatLinks) {
                stringBuilder = new StringBuilder();
                return stringBuilder.insert(0, a3).append("ON").toString();
            }
            stringBuilder = new StringBuilder();
            return stringBuilder.insert(0, a3).append("OFF").toString();
        }
        if (a == GameSettings$Options.gameSettings$Options56) {
            StringBuilder stringBuilder;
            if (a2.flag6) {
                stringBuilder = new StringBuilder();
                return stringBuilder.insert(0, a3).append("ON").toString();
            }
            stringBuilder = new StringBuilder();
            return stringBuilder.insert(0, a3).append("OFF").toString();
        }
        if (a == GameSettings$Options.gameSettings$Options16) {
            StringBuilder stringBuilder;
            if (a2.forceUnicodeFont) {
                stringBuilder = new StringBuilder();
                return stringBuilder.insert(0, a3).append("ON").toString();
            }
            stringBuilder = new StringBuilder();
            return stringBuilder.insert(0, a3).append("OFF").toString();
        }
        if (a == GameSettings$Options.gameSettings$Options31) {
            StringBuilder stringBuilder;
            if (a2.flag20) {
                stringBuilder = new StringBuilder();
                return stringBuilder.insert(0, a3).append("ON").toString();
            }
            stringBuilder = new StringBuilder();
            return stringBuilder.insert(0, a3).append("OFF").toString();
        }
        if (a == GameSettings$Options.ANAGLYPH) {
            switch (a2.intValue22) {
                case 1: {
                    return new StringBuilder().insert(0, a3).append("Fast").toString();
                }
                case 2: {
                    return new StringBuilder().insert(0, a3).append("Fancy").toString();
                }
            }
            return new StringBuilder().insert(0, a3).append("Default").toString();
        }
        if (a == GameSettings$Options.CHAT_HEIGHT_FOCUSED) {
            return new StringBuilder().insert(0, a3).append(a2.streamMicToggleBehavior).toString();
        }
        if (a == GameSettings$Options.gameSettings$Options24) {
            if (a2.intValue24 == 1) {
                return new StringBuilder().insert(0, a3).append("Smooth").toString();
            }
            if (a2.intValue24 == 2) {
                return new StringBuilder().insert(0, a3).append("Multi-Core").toString();
            }
            return new StringBuilder().insert(0, a3).append("Default").toString();
        }
        if (a == GameSettings$Options.gameSettings$Options6) {
            StringBuilder stringBuilder;
            if (a2.heldItemTooltips) {
                stringBuilder = new StringBuilder();
                return stringBuilder.insert(0, a3).append("ON").toString();
            }
            stringBuilder = new StringBuilder();
            return stringBuilder.insert(0, a3).append("OFF").toString();
        }
        if (a == GameSettings$Options.FRAMERATE_LIMIT) {
            if (a2.intValue19 == 1) {
                return new StringBuilder().insert(0, a3).append("Day Only").toString();
            }
            if (a2.intValue19 == 3) {
                return new StringBuilder().insert(0, a3).append("Night Only").toString();
            }
            return new StringBuilder().insert(0, a3).append("Default").toString();
        }
        if (a == GameSettings$Options.gameSettings$Options32) {
            StringBuilder stringBuilder;
            if (a2.flag4) {
                stringBuilder = new StringBuilder();
                return stringBuilder.insert(0, a3).append("ON").toString();
            }
            stringBuilder = new StringBuilder();
            return stringBuilder.insert(0, a3).append("OFF").toString();
        }
        if (a == GameSettings$Options.gameSettings$Options53) {
            StringBuilder stringBuilder;
            String a9 = "";
            if (a2.overrideHeight != SystemInfo.method2584()) {
                a9 = " (restart)";
            }
            if (a2.overrideHeight == 0) {
                stringBuilder = new StringBuilder();
                return stringBuilder.insert(0, a3).append("OFF").append(a9).toString();
            }
            stringBuilder = new StringBuilder();
            return stringBuilder.insert(0, a3).append(a2.overrideHeight).append(a9).toString();
        }
        if (a == GameSettings$Options.gameSettings$Options12) {
            if (a2.intValue2 == 1) {
                return new StringBuilder().insert(0, a3).append("OFF").toString();
            }
            return new StringBuilder().insert(0, a3).append(a2.intValue2).toString();
        }
        if (a == GameSettings$Options.INVERT_MOUSE) {
            StringBuilder stringBuilder;
            if (a2.invertMouse) {
                stringBuilder = new StringBuilder();
                return stringBuilder.insert(0, a3).append("ON").toString();
            }
            stringBuilder = new StringBuilder();
            return stringBuilder.insert(0, a3).append("OFF").toString();
        }
        if (a == GameSettings$Options.gameSettings$Options14) {
            StringBuilder stringBuilder;
            if (a2.hideGUI) {
                stringBuilder = new StringBuilder();
                return stringBuilder.insert(0, a3).append("ON").toString();
            }
            stringBuilder = new StringBuilder();
            return stringBuilder.insert(0, a3).append("OFF").toString();
        }
        if (a == GameSettings$Options.gameSettings$Options48) {
            StringBuilder stringBuilder;
            if (a2.viewBobbing) {
                stringBuilder = new StringBuilder();
                return stringBuilder.insert(0, a3).append("ON").toString();
            }
            stringBuilder = new StringBuilder();
            return stringBuilder.insert(0, a3).append("OFF").toString();
        }
        if (a == GameSettings$Options.ENABLE_VSYNC) {
            StringBuilder stringBuilder;
            if (a2.flag16) {
                stringBuilder = new StringBuilder();
                return stringBuilder.insert(0, a3).append("ON").toString();
            }
            stringBuilder = new StringBuilder();
            return stringBuilder.insert(0, a3).append("OFF").toString();
        }
        if (a == GameSettings$Options.gameSettings$Options30) {
            StringBuilder stringBuilder;
            if (a2.flag13) {
                stringBuilder = new StringBuilder();
                return stringBuilder.insert(0, a3).append("ON").toString();
            }
            stringBuilder = new StringBuilder();
            return stringBuilder.insert(0, a3).append("OFF").toString();
        }
        if (a == GameSettings$Options.CHAT_COLOR) {
            StringBuilder stringBuilder;
            if (a2.flag12) {
                stringBuilder = new StringBuilder();
                return stringBuilder.insert(0, a3).append("ON").toString();
            }
            stringBuilder = new StringBuilder();
            return stringBuilder.insert(0, a3).append("OFF").toString();
        }
        if (a == GameSettings$Options.gameSettings$Options40) {
            StringBuilder stringBuilder;
            if (a2.flag31) {
                stringBuilder = new StringBuilder();
                return stringBuilder.insert(0, a3).append("ON").toString();
            }
            stringBuilder = new StringBuilder();
            return stringBuilder.insert(0, a3).append("OFF").toString();
        }
        if (a == GameSettings$Options.gameSettings$Options39) {
            StringBuilder stringBuilder;
            if (a2.enableVsync) {
                stringBuilder = new StringBuilder();
                return stringBuilder.insert(0, a3).append("ON").toString();
            }
            stringBuilder = new StringBuilder();
            return stringBuilder.insert(0, a3).append("OFF").toString();
        }
        if (a == GameSettings$Options.gameSettings$Options5) {
            StringBuilder stringBuilder;
            if (a2.flag33) {
                stringBuilder = new StringBuilder();
                return stringBuilder.insert(0, a3).append("ON").toString();
            }
            stringBuilder = new StringBuilder();
            return stringBuilder.insert(0, a3).append("OFF").toString();
        }
        if (a == GameSettings$Options.CHAT_LINKS_PROMPT) {
            StringBuilder stringBuilder;
            if (a2.flag5) {
                stringBuilder = new StringBuilder();
                return stringBuilder.insert(0, a3).append("ON").toString();
            }
            stringBuilder = new StringBuilder();
            return stringBuilder.insert(0, a3).append("OFF").toString();
        }
        if (a == GameSettings$Options.gameSettings$Options9) {
            StringBuilder stringBuilder;
            if (a2.flag37) {
                stringBuilder = new StringBuilder();
                return stringBuilder.insert(0, a3).append("ON").toString();
            }
            stringBuilder = new StringBuilder();
            return stringBuilder.insert(0, a3).append("OFF").toString();
        }
        if (a == GameSettings$Options.FBO_ENABLE) {
            StringBuilder stringBuilder;
            if (a2.flag11) {
                stringBuilder = new StringBuilder();
                return stringBuilder.insert(0, a3).append("ON").toString();
            }
            stringBuilder = new StringBuilder();
            return stringBuilder.insert(0, a3).append("OFF").toString();
        }
        if (a == GameSettings$Options.gameSettings$Options4) {
            if (a2.intValue28 == 1) {
                return new StringBuilder().insert(0, a3).append("Fast").toString();
            }
            if (a2.intValue28 == 2) {
                return new StringBuilder().insert(0, a3).append("Fancy").toString();
            }
            return new StringBuilder().insert(0, a3).append("Default").toString();
        }
        if (a == GameSettings$Options.gameSettings$Options38) {
            StringBuilder stringBuilder;
            if (a2.allowBlockAlternatives) {
                stringBuilder = new StringBuilder();
                return stringBuilder.insert(0, a3).append("ON").toString();
            }
            stringBuilder = new StringBuilder();
            return stringBuilder.insert(0, a3).append("OFF").toString();
        }
        if (a == GameSettings$Options.CHAT_SCALE) {
            return new StringBuilder().insert(0, a3).append(a2.language).toString();
        }
        if (a == GameSettings$Options.ENTITY_SHADOWS) {
            StringBuilder stringBuilder;
            if (a2.flag35) {
                stringBuilder = new StringBuilder();
                return stringBuilder.insert(0, a3).append("ON").toString();
            }
            stringBuilder = new StringBuilder();
            return stringBuilder.insert(0, a3).append("OFF").toString();
        }
        if (a == GameSettings$Options.gameSettings$Options18) {
            StringBuilder stringBuilder;
            float a10 = a2.getOptionFloatValue(a);
            if (a10 == 0.0f) {
                return new StringBuilder().insert(0, a3).append("VSync").toString();
            }
            if (a10 == GameSettings$Options.access$100(a)) {
                stringBuilder = new StringBuilder();
                return stringBuilder.insert(0, a3).append(I18n.format("options.framerateLimit.max", new Object[0])).toString();
            }
            stringBuilder = new StringBuilder();
            return stringBuilder.insert(0, a3).append((int)a10).append(" fps").toString();
        }
        return null;
    }

    /*
     * Exception decompiling
     */
    public void method2911() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [4[CATCHBLOCK], 1[TRYBLOCK]], but top level block is 3[TRYBLOCK]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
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

    static {
        streamPreferredServer = "Default";
        logger = LogManager.getLogger();
        gson = new Gson();
        typeListString = new GameSettings$1();
        String[] stringArray = new String[4];
        stringArray[0] = "options.guiScale.auto";
        stringArray[1] = "options.guiScale.small";
        stringArray[2] = "options.guiScale.normal";
        stringArray[3] = "options.guiScale.large";
        STREAM_MIC_MODES = stringArray;
        String[] stringArray2 = new String[3];
        stringArray2[0] = "options.particles.all";
        stringArray2[1] = "options.particles.decreased";
        stringArray2[2] = "options.particles.minimal";
        GUISCALES = stringArray2;
        String[] stringArray3 = new String[3];
        stringArray3[0] = "options.ao.off";
        stringArray3[1] = "options.ao.min";
        stringArray3[2] = "options.ao.max";
        STREAM_COMPRESSIONS = stringArray3;
        String[] stringArray4 = new String[3];
        stringArray4[0] = "options.stream.compression.low";
        stringArray4[1] = "options.stream.compression.medium";
        stringArray4[2] = "options.stream.compression.high";
        STREAM_CHAT_FILTER_MODES = stringArray4;
        String[] stringArray5 = new String[3];
        stringArray5[0] = "options.stream.chat.enabled.streaming";
        stringArray5[1] = "options.stream.chat.enabled.always";
        stringArray5[2] = "options.stream.chat.enabled.never";
        STREAM_CHAT_MODES = stringArray5;
        String[] stringArray6 = new String[3];
        stringArray6[0] = "options.stream.chat.userFilter.all";
        stringArray6[1] = "options.stream.chat.userFilter.subs";
        stringArray6[2] = "options.stream.chat.userFilter.mods";
        PARTICLES = stringArray6;
        String[] stringArray7 = new String[2];
        stringArray7[0] = "options.stream.mic_toggle.mute";
        stringArray7[1] = "options.stream.mic_toggle.talk";
        AMBIENT_OCCLUSIONS = stringArray7;
        String[] stringArray8 = new String[3];
        stringArray8[0] = "options.off";
        stringArray8[1] = "options.graphics.fast";
        stringArray8[2] = "options.graphics.fancy";
        CLOUDS_TYPES = stringArray8;
    }

    public int func_181147_e() {
        GameSettings a;
        if (a.intValue10 >= 4) {
            return a.intValue16;
        }
        return 0;
    }

    private void method2912() {
        GameSettings a;
        if (a.mc.isCallingFromMinecraftThread() && a.mc.getIntegratedServer() != null) {
            SystemInfo.flag5 = true;
        }
        GameSettings gameSettings = a;
        Class2283.method2797(gameSettings, gameSettings.mc.theWorld);
    }

    public Set getModelParts() {
        GameSettings a;
        return ImmutableSet.copyOf((Collection)a.setModelParts);
    }
}

