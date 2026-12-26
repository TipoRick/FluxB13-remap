/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Strings
 *  com.google.common.collect.Maps
 *  com.mojang.authlib.properties.Property
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.apache.logging.log4j.Marker
 *  org.apache.logging.log4j.MarkerManager
 *  org.lwjgl.opengl.GL11
 *  tv.twitch.AuthToken
 *  tv.twitch.ErrorCode
 *  tv.twitch.broadcast.EncodingCpuUsage
 *  tv.twitch.broadcast.FrameBuffer
 *  tv.twitch.broadcast.GameInfo
 *  tv.twitch.broadcast.IngestList
 *  tv.twitch.broadcast.IngestServer
 *  tv.twitch.broadcast.StreamInfo
 *  tv.twitch.broadcast.VideoParams
 *  tv.twitch.chat.ChatRawMessage
 *  tv.twitch.chat.ChatTokenizedMessage
 *  tv.twitch.chat.ChatUserInfo
 *  tv.twitch.chat.ChatUserMode
 *  tv.twitch.chat.ChatUserSubscription
 */
package net.minecraft.client.stream;

import com.google.common.base.Strings;
import com.google.common.collect.Maps;
import com.mojang.authlib.properties.Property;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.stream.GuiTwitchUserMode;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.client.shader.Framebuffer;
import net.minecraft.client.stream.BroadcastController;
import net.minecraft.client.stream.BroadcastController$BroadcastListener;
import net.minecraft.client.stream.BroadcastController$BroadcastState;
import net.minecraft.client.stream.ChatController;
import net.minecraft.client.stream.ChatController$ChatListener;
import net.minecraft.client.stream.ChatController$ChatState;
import net.minecraft.client.stream.ChatController$EnumChannelState;
import net.minecraft.client.stream.IStream;
import net.minecraft.client.stream.IStream$AuthFailureReason;
import net.minecraft.client.stream.IngestServerTester;
import net.minecraft.client.stream.IngestServerTester$IngestTestListener;
import net.minecraft.client.stream.IngestServerTester$IngestTestState;
import net.minecraft.client.stream.Metadata;
import net.minecraft.client.stream.TwitchStream$1;
import net.minecraft.event.ClickEvent;
import net.minecraft.event.ClickEvent$Action;
import net.minecraft.event.HoverEvent;
import net.minecraft.event.HoverEvent$Action;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Util;
import net.minecraft.util.Util$EnumOS;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.Marker;
import org.apache.logging.log4j.MarkerManager;
import org.lwjgl.opengl.GL11;
import tv.twitch.AuthToken;
import tv.twitch.ErrorCode;
import tv.twitch.broadcast.EncodingCpuUsage;
import tv.twitch.broadcast.FrameBuffer;
import tv.twitch.broadcast.GameInfo;
import tv.twitch.broadcast.IngestList;
import tv.twitch.broadcast.IngestServer;
import tv.twitch.broadcast.StreamInfo;
import tv.twitch.broadcast.VideoParams;
import tv.twitch.chat.ChatRawMessage;
import tv.twitch.chat.ChatTokenizedMessage;
import tv.twitch.chat.ChatUserInfo;
import tv.twitch.chat.ChatUserMode;
import tv.twitch.chat.ChatUserSubscription;

public class TwitchStream
implements BroadcastController$BroadcastListener,
ChatController$ChatListener,
IngestServerTester$IngestTestListener,
IStream {
    private boolean field_152957_i;
    private long field_152959_k;
    private String field_176029_e;
    private int targetFPS;
    private final BroadcastController broadcastController;
    private final Map field_152955_g;
    public static final Marker STREAM_MARKER;
    private boolean field_152960_l;
    private static final Logger LOGGER;
    private boolean loggedIn;
    private final Minecraft mc;
    private IStream$AuthFailureReason authFailureReason;
    private final IChatComponent twitchComponent;
    private final ChatController chatController;
    private static boolean field_152962_n;
    private Framebuffer framebuffer;
    private boolean field_152963_o;
    private boolean field_152965_q;

    @Override
    public void shutdownStream() {
        TwitchStream a;
        a.broadcastController.func_152823_L();
        a.field_152960_l = false;
        a.func_152901_c();
    }

    @Override
    public void func_152897_a(ErrorCode a) {
        if (ErrorCode.succeeded((ErrorCode)a)) {
            LOGGER.debug(STREAM_MARKER, "Login attempt successful");
            a.field_152957_i = true;
            return;
        }
        Object[] objectArray = new Object[2];
        objectArray[0] = ErrorCode.getString((ErrorCode)a);
        objectArray[1] = a.getValue();
        LOGGER.warn(STREAM_MARKER, "Login attempt unsuccessful: {} (error code {})", objectArray);
        a.field_152957_i = false;
    }

    private void func_176027_a(String a, ChatRawMessage a2) {
        TwitchStream a3;
        ChatUserInfo a4 = (ChatUserInfo)a3.field_152955_g.get(a);
        if (a4 == null) {
            a4 = new ChatUserInfo();
            a4.displayName = a;
            a3.field_152955_g.put(a, a4);
        }
        ChatUserInfo chatUserInfo = a4;
        ChatRawMessage chatRawMessage = a2;
        a4.subscriptions = a2.subscriptions;
        chatUserInfo.modes = chatRawMessage.modes;
        chatUserInfo.nameColorARGB = chatRawMessage.nameColorARGB;
    }

    public static Logger access$000() {
        return LOGGER;
    }

    @Override
    public void func_152894_a(StreamInfo a) {
        Object[] objectArray = new Object[2];
        objectArray[0] = a.viewers;
        objectArray[1] = a.streamId;
        LOGGER.debug(STREAM_MARKER, "Stream info updated; {} viewers on stream ID {}", objectArray);
    }

    @Override
    public String func_152921_C() {
        TwitchStream a;
        return a.field_176029_e;
    }

    @Override
    public void func_152896_a(IngestList a) {
    }

    private boolean func_176028_a(Set a, Set a2, int a3) {
        if (a.contains(ChatUserMode.TTV_CHAT_USERMODE_BANNED)) {
            return false;
        }
        if (a.contains(ChatUserMode.TTV_CHAT_USERMODE_ADMINSTRATOR)) {
            return true;
        }
        if (a.contains(ChatUserMode.TTV_CHAT_USERMODE_MODERATOR)) {
            return true;
        }
        if (a.contains(ChatUserMode.TTV_CHAT_USERMODE_STAFF)) {
            return true;
        }
        if (a3 == 0) {
            return true;
        }
        if (a3 == 1) {
            return a2.contains(ChatUserSubscription.TTV_CHAT_USERSUB_SUBSCRIBER);
        }
        return false;
    }

    @Override
    public void func_180606_a(String a) {
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public void func_152935_j() {
        block8: {
            block9: {
                block7: {
                    v0 = a;
                    a = v0.mc.gameSettings.intValue26;
                    if (v0.field_176029_e == null) ** GOTO lbl-1000
                    v1 = a;
                    if (v1.chatController.func_152986_d(v1.field_176029_e)) {
                        v2 = true;
                    } else lbl-1000:
                    // 2 sources

                    {
                        v2 = false;
                    }
                    a = v2;
                    if (a.chatController.func_153000_j() != ChatController$ChatState.ShuttingDown) ** GOTO lbl-1000
                    if (a.field_176029_e == null) ** GOTO lbl-1000
                    v3 = a;
                    if (v3.chatController.func_175989_e(v3.field_176029_e) == ChatController$EnumChannelState.Disconnecting) lbl-1000:
                    // 2 sources

                    {
                        v4 = true;
                    } else lbl-1000:
                    // 2 sources

                    {
                        v4 = false;
                    }
                    a = v4;
                    if (a != 2) break block7;
                    if (!a) ** GOTO lbl56
                    TwitchStream.LOGGER.debug(TwitchStream.STREAM_MARKER, "Disconnecting from twitch chat per user options");
                    v5 = a;
                    v6 = v5;
                    a.chatController.func_175991_l(v5.field_176029_e);
                    break block8;
                }
                if (a != 1) break block9;
                if (!a || !a.broadcastController.isBroadcasting()) ** GOTO lbl56
                TwitchStream.LOGGER.debug(TwitchStream.STREAM_MARKER, "Connecting to twitch chat per user options");
                v7 = a;
                v6 = v7;
                v7.func_152930_t();
                break block8;
            }
            if (a != 0) ** GOTO lbl56
            if (a && !a.func_152927_B()) {
                TwitchStream.LOGGER.debug(TwitchStream.STREAM_MARKER, "Disconnecting from twitch chat as user is no longer streaming");
                v8 = a;
                v6 = v8;
                a.chatController.func_175991_l(v8.field_176029_e);
            } else {
                if (a && a.func_152927_B()) {
                    TwitchStream.LOGGER.debug(TwitchStream.STREAM_MARKER, "Connecting to twitch chat as user is streaming");
                    a.func_152930_t();
                }
lbl56:
                // 6 sources

                v6 = a;
            }
        }
        v6.broadcastController.statCallback();
        a.chatController.<clinit>();
    }

    @Override
    public IngestServer[] func_152925_v() {
        TwitchStream a;
        return a.broadcastController.func_152855_t().getServers();
    }

    @Override
    public void func_180607_b(String a) {
        LOGGER.debug(STREAM_MARKER, "Chat connected");
    }

    @Override
    public ChatUserInfo func_152926_a(String a) {
        TwitchStream a2;
        return (ChatUserInfo)a2.field_152955_g.get(a);
    }

    @Override
    public void func_152893_b(ErrorCode a) {
        if (ErrorCode.failed((ErrorCode)a)) {
            LOGGER.error(STREAM_MARKER, "Chat failed to initialize");
        }
    }

    @Override
    public void func_152892_c(ErrorCode a) {
        TwitchStream a2;
        Object[] objectArray = new Object[2];
        objectArray[0] = ErrorCode.getString((ErrorCode)a);
        objectArray[1] = a.getValue();
        LOGGER.warn(STREAM_MARKER, "Issue submitting frame: {} (Error code {})", objectArray);
        a2.mc.ingameGUI.getChatGUI().printChatMessageWithOptionalDeletion(new ChatComponentText(new StringBuilder().insert(0, "Issue streaming frame: ").append(a).append(" (").append(ErrorCode.getString((ErrorCode)a)).append(")").toString()), 2);
    }

    public void func_152942_I() {
        TwitchStream a;
        if (a.broadcastController.func_152847_F()) {
            LOGGER.debug(STREAM_MARKER, "Requested commercial from Twitch");
            return;
        }
        LOGGER.warn(STREAM_MARKER, "Could not request commercial from Twitch");
    }

    @Override
    public void func_152922_k() {
        TwitchStream a;
        if (a.broadcastController.func_152849_q()) {
            LOGGER.info(STREAM_MARKER, "Stopped streaming to Twitch");
            return;
        }
        LOGGER.warn(STREAM_MARKER, "Could not stop streaming to Twitch");
    }

    @Override
    public boolean func_152936_l() {
        TwitchStream a;
        return a.broadcastController.isBroadcasting();
    }

    @Override
    public void func_152900_a(ErrorCode a, AuthToken a2) {
    }

    public static ChatController access$200(TwitchStream a) {
        return a.chatController;
    }

    @Override
    public void requestCommercial() {
        TwitchStream a;
        IngestServerTester a2 = a.broadcastController.func_152838_J();
        if (a2 != null) {
            a2.func_153042_a(a);
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    @Override
    public void pause() {
        VideoParams a;
        GameSettings a2;
        TwitchStream a3;
        block10: {
            TwitchStream twitchStream;
            GameSettings gameSettings;
            TwitchStream twitchStream2;
            TwitchStream twitchStream3 = a3;
            a2 = twitchStream3.mc.gameSettings;
            a = twitchStream3.broadcastController.func_152834_a(TwitchStream.formatStreamKbps(a2.chatScale), TwitchStream.formatStreamFps(a2.floatValue2), TwitchStream.formatStreamBps(a2.streamBytesPerPixel), (float)a3.mc.leftClickCounter / (float)a3.mc.tempDisplayHeight);
            switch (a2.mipmapLevels) {
                case 0: {
                    a.encodingCpuUsage = EncodingCpuUsage.TTV_ECU_LOW;
                    twitchStream2 = a3;
                    break;
                }
                case 1: {
                    a.encodingCpuUsage = EncodingCpuUsage.TTV_ECU_MEDIUM;
                    twitchStream2 = a3;
                    break;
                }
                case 2: {
                    a.encodingCpuUsage = EncodingCpuUsage.TTV_ECU_HIGH;
                }
                default: {
                    twitchStream2 = a3;
                }
            }
            if (twitchStream2.framebuffer == null) {
                TwitchStream twitchStream4 = a3;
                VideoParams videoParams = a;
                a3.framebuffer = new Framebuffer(videoParams.outputWidth, videoParams.outputHeight, false);
                gameSettings = a2;
            } else {
                VideoParams videoParams = a;
                a3.framebuffer.createFramebuffer(videoParams.outputWidth, videoParams.outputHeight);
                gameSettings = a2;
            }
            if (gameSettings.text2 != null && a2.text2.length() > 0) {
                int n;
                IngestServer[] ingestServerArray = a3.func_152925_v();
                int n2 = ingestServerArray.length;
                int n3 = n = 0;
                while (n3 < n2) {
                    IngestServer a4 = ingestServerArray[n];
                    if (a4.serverUrl.equals(a2.text2)) {
                        TwitchStream twitchStream5 = a3;
                        twitchStream = twitchStream5;
                        twitchStream5.broadcastController.func_152824_a(a4);
                        break block10;
                    }
                    n3 = ++n;
                }
            }
            twitchStream = a3;
        }
        twitchStream.targetFPS = a.targetFps;
        a3.field_152963_o = a2.flag26;
        a3.broadcastController.func_152836_a(a);
        Object[] objectArray = new Object[4];
        objectArray[0] = a.outputWidth;
        objectArray[1] = a.outputHeight;
        objectArray[2] = a.maxKbps;
        objectArray[3] = a3.broadcastController.func_152833_s().serverUrl;
        LOGGER.info(STREAM_MARKER, "Streaming at {}/{} at {} kbps to {}", objectArray);
        a3.broadcastController.func_152828_a(null, "Minecraft", null);
    }

    /*
     * WARNING - void declaration
     */
    public TwitchStream(Minecraft minecraft, Property property) {
        void a;
        ChatController chatController;
        void a2;
        TwitchStream a3;
        TwitchStream twitchStream = a3;
        TwitchStream twitchStream2 = a3;
        TwitchStream twitchStream3 = a3;
        TwitchStream twitchStream4 = a3;
        a3.twitchComponent = new ChatComponentText("Twitch");
        twitchStream4.field_152955_g = Maps.newHashMap();
        twitchStream3.targetFPS = 30;
        twitchStream3.field_152959_k = 0L;
        twitchStream2.field_152965_q = false;
        twitchStream2.authFailureReason = IStream$AuthFailureReason.ERROR;
        twitchStream2.mc = a2;
        TwitchStream twitchStream5 = a3;
        twitchStream.broadcastController = new BroadcastController();
        TwitchStream twitchStream6 = a3;
        chatController.func_152996_t();
        twitchStream5.chatController = chatController;
        twitchStream.broadcastController.func_152841_a(a3);
        twitchStream.chatController.func_152990_a(a3);
        twitchStream.broadcastController.func_152820_d("nmt37qblda36pvonovdkbopzfzw3wlq");
        twitchStream.chatController.func_152995_h("nmt37qblda36pvonovdkbopzfzw3wlq");
        twitchStream.twitchComponent.getChatStyle().setColor(EnumChatFormatting.DARK_BLUE);
        if (property != null && !Strings.isNullOrEmpty((String)a.getValue()) && OpenGlHelper.arbVbo) {
            TwitchStream$1 twitchStream$1 = new TwitchStream$1(a3, "Twitch authenticator", (Property)a);
            twitchStream$1.setDaemon(true);
            twitchStream$1.start();
        }
    }

    @Override
    public boolean isReadyToBroadcast() {
        TwitchStream a;
        return a.broadcastController.isIngestTesting();
    }

    @Override
    public boolean isBroadcasting() {
        TwitchStream a;
        return a.broadcastController.func_152845_C();
    }

    @Override
    public void unpause() {
        TwitchStream a;
        a.broadcastController.func_152817_A();
        a.field_152960_l = true;
        a.func_152901_c();
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void updateStreamVolume() {
        TwitchStream a;
        if (a.broadcastController.stopBroadcasting() && !a.broadcastController.func_152854_G()) {
            long a2;
            long a3 = System.nanoTime();
            boolean a4 = a3 - a.field_152959_k >= (a2 = (long)(1000000000 / a.targetFPS));
            if (a4) {
                void a5;
                TwitchStream twitchStream = a;
                FrameBuffer a6 = twitchStream.broadcastController.func_152822_N();
                Framebuffer a7 = twitchStream.mc.getFramebuffer();
                twitchStream.framebuffer.bindFramebuffer(true);
                GlStateManager.matrixMode(5889);
                GlStateManager.disableRescaleNormal();
                GlStateManager.enablePolygonOffset();
                GlStateManager.ortho(0.0, a.framebuffer.depthBuffer, a.framebuffer.framebufferTextureWidth, 0.0, 1000.0, 3000.0);
                GlStateManager.matrixMode(5888);
                GlStateManager.disableRescaleNormal();
                GlStateManager.enablePolygonOffset();
                GlStateManager.translate(0.0f, 0.0f, -2000.0f);
                GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
                GlStateManager.viewport(0, 0, a.framebuffer.depthBuffer, a.framebuffer.framebufferTextureWidth);
                GlStateManager.disableNormalize();
                GlStateManager.enableTexture2D();
                GlStateManager.<clinit>();
                float a8 = twitchStream.framebuffer.depthBuffer;
                float a9 = twitchStream.framebuffer.framebufferTextureWidth;
                Framebuffer framebuffer = a7;
                Framebuffer framebuffer2 = a7;
                float a10 = (float)framebuffer.depthBuffer / (float)framebuffer2.framebufferHeight;
                float a11 = (float)framebuffer.framebufferTextureWidth / (float)a7.framebufferObject;
                framebuffer2.bindFramebufferTexture();
                GL11.glTexParameterf((int)3553, (int)10241, (float)9729.0f);
                GL11.glTexParameterf((int)3553, (int)10240, (float)9729.0f);
                Tessellator tessellator = Tessellator.getInstance();
                WorldRenderer worldRenderer = tessellator.getWorldRenderer();
                void v4 = a5;
                float f = a8;
                void v6 = a5;
                v6.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR_NORMAL);
                v6.pos(0.0, a9, 0.0).tex(0.0, a11).noColor();
                a5.pos(f, a9, 0.0).tex(a10, a11).noColor();
                v4.pos(f, 0.0, 0.0).tex(a10, 0.0).noColor();
                v4.pos(0.0, 0.0, 0.0).tex(0.0, 0.0).noColor();
                tessellator.<clinit>();
                framebuffer.unbindFramebuffer();
                GlStateManager.pushMatrix();
                GlStateManager.matrixMode(5889);
                GlStateManager.pushMatrix();
                GlStateManager.matrixMode(5888);
                twitchStream.broadcastController.captureFramebuffer(a6);
                twitchStream.framebuffer.checkFramebufferComplete();
                twitchStream.broadcastController.submitStreamFrame(a6);
                a.field_152959_k = a3;
            }
        }
    }

    @Override
    public void func_176019_a(String a, String a2) {
    }

    @Override
    public void func_152930_t() {
        String a;
        TwitchStream a2;
        TwitchStream twitchStream = a2;
        ChatController$ChatState a3 = twitchStream.chatController.func_153000_j();
        twitchStream.field_176029_e = a = twitchStream.broadcastController.getChannelInfo().name;
        if (a3 != ChatController$ChatState.ShuttingDown) {
            Object[] objectArray = new Object[1];
            objectArray[0] = a3;
            LOGGER.warn("Invalid twitch chat state {}", objectArray);
            return;
        }
        TwitchStream twitchStream2 = a2;
        if (twitchStream2.chatController.func_175989_e(twitchStream2.field_176029_e) == ChatController$EnumChannelState.Disconnecting) {
            a2.chatController.func_175990_d(a);
            return;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = a3;
        LOGGER.warn("Invalid twitch chat state {}", objectArray);
    }

    @Override
    public boolean isPaused() {
        TwitchStream a;
        boolean a2 = a.mc.gameSettings.intValue14 == 1;
        if (a.field_152960_l || a.mc.gameSettings.chatHeightUnfocused <= 0.0f || a2 != a.loggedIn) {
            return true;
        }
        return false;
    }

    public static int formatStreamFps(float a) {
        return MathHelper.floor_float(10.0f + a * 50.0f);
    }

    @Override
    public IngestServerTester func_152932_y() {
        TwitchStream a;
        return a.broadcastController.isReady();
    }

    @Override
    public void func_176026_a(Metadata a, long a2, long a3) {
        TwitchStream a4;
        if (a4.func_152927_B() && a4.field_152963_o) {
            TwitchStream twitchStream = a4;
            long a5 = twitchStream.broadcastController.func_152844_x();
            String a6 = a.func_152809_a();
            String a7 = a.toString();
            long a8 = twitchStream.broadcastController.func_177946_b(a.func_152806_b(), a5 + a2, a6, a7);
            if (a8 < 0L) {
                Object[] objectArray = new Object[3];
                objectArray[0] = a5 + a2;
                objectArray[1] = a5 + a3;
                objectArray[2] = a;
                LOGGER.warn(STREAM_MARKER, "Could not send stream metadata sequence from {} to {}: {}", objectArray);
                return;
            }
            if (a4.broadcastController.func_177947_a(a.func_152806_b(), a5 + a3, a8, a6, a7)) {
                Object[] objectArray = new Object[3];
                objectArray[0] = a5 + a2;
                objectArray[1] = a5 + a3;
                objectArray[2] = a;
                LOGGER.debug(STREAM_MARKER, "Sent stream metadata sequence from {} to {}: {}", objectArray);
                return;
            }
            Object[] objectArray = new Object[3];
            objectArray[0] = a5 + a2;
            objectArray[1] = a5 + a3;
            objectArray[2] = a;
            LOGGER.warn(STREAM_MARKER, "Half-sent stream metadata sequence from {} to {}: {}", objectArray);
        }
    }

    public static float formatStreamBps(float f) {
        return 0.1f + f * 0.1f;
    }

    public static int formatStreamKbps(float a) {
        return MathHelper.floor_float(230.0f + a * 3270.0f);
    }

    @Override
    public void func_176018_a(String a, ChatUserInfo[] a2, ChatUserInfo[] a3, ChatUserInfo[] a4) {
        TwitchStream a5;
        ChatUserInfo a6;
        int n;
        ChatUserInfo[] chatUserInfoArray = a3;
        int n2 = a3.length;
        int n3 = n = 0;
        while (n3 < n2) {
            a6 = chatUserInfoArray[n];
            a5.field_152955_g.remove(a6.displayName);
            n3 = ++n;
        }
        chatUserInfoArray = a4;
        n2 = a4.length;
        int n4 = n = 0;
        while (n4 < n2) {
            a6 = chatUserInfoArray[n];
            a5.field_152955_g.put(a6.displayName, a6);
            n4 = ++n;
        }
        chatUserInfoArray = a2;
        n2 = a2.length;
        int n5 = n = 0;
        while (n5 < n2) {
            a6 = chatUserInfoArray[n];
            a5.field_152955_g.put(a6.displayName, a6);
            n5 = ++n;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void stopBroadcasting() {
        LOGGER = LogManager.getLogger();
        STREAM_MARKER = MarkerManager.getMarker((String)"STREAM");
        try {
            if (Util.getOSType() == Util$EnumOS.SOLARIS) {
                System.loadLibrary("avutil-ttv-51");
                System.loadLibrary("swresample-ttv-0");
                System.loadLibrary("libmp3lame-ttv");
                if (System.getProperty("os.arch").contains("64")) {
                    System.loadLibrary("libmfxsw64");
                } else {
                    System.loadLibrary("libmfxsw32");
                }
            }
            field_152962_n = true;
            return;
        }
        catch (Throwable a) {
            field_152962_n = false;
            return;
        }
    }

    @Override
    public void func_176016_c(String a) {
        TwitchStream a2;
        LOGGER.debug(STREAM_MARKER, "Chat disconnected");
        a2.field_152955_g.clear();
    }

    @Override
    public void func_152895_a() {
    }

    @Override
    public void func_152899_b() {
        TwitchStream a;
        a.func_152901_c();
        LOGGER.info(STREAM_MARKER, "Broadcast to Twitch has started");
    }

    @Override
    public void func_176025_a(String a, ChatTokenizedMessage[] a2) {
    }

    @Override
    public void func_176020_d(String a) {
        TwitchStream a2;
        TwitchStream twitchStream = a2;
        twitchStream.chatController.func_175986_a(twitchStream.field_176029_e, a);
    }

    @Override
    public void func_152911_a(Metadata a, long a2) {
        TwitchStream a3;
        if (a3.func_152927_B() && a3.field_152963_o) {
            TwitchStream twitchStream = a3;
            long a4 = twitchStream.broadcastController.func_152844_x();
            if (!twitchStream.broadcastController.func_152840_a(a.func_152806_b(), a4 + a2, a.func_152809_a(), a.toString())) {
                Object[] objectArray = new Object[2];
                objectArray[0] = a4 + a2;
                objectArray[1] = a;
                LOGGER.warn(STREAM_MARKER, "Couldn't send stream metadata action at {}: {}", objectArray);
                return;
            }
            Object[] objectArray = new Object[2];
            objectArray[0] = a4 + a2;
            objectArray[1] = a;
            LOGGER.debug(STREAM_MARKER, "Sent stream metadata action at {}: {}", objectArray);
        }
    }

    public static BroadcastController access$100(TwitchStream a) {
        return a.broadcastController;
    }

    @Override
    public void func_176023_d(ErrorCode a) {
        TwitchStream a2;
        if (a == ErrorCode.TTV_EC_SOUNDFLOWER_NOT_INSTALLED) {
            ChatComponentTranslation a3 = new ChatComponentTranslation("stream.unavailable.soundflower.chat.link", new Object[0]);
            a3.getChatStyle().setChatClickEvent(new ClickEvent(ClickEvent$Action.OPEN_URL, "https://help.mojang.com/customer/portal/articles/1374877-configuring-soundflower-for-streaming-on-apple-computers"));
            a3.getChatStyle().setItalic(true);
            Object[] objectArray = new Object[1];
            objectArray[0] = a3;
            ChatComponentTranslation a4 = new ChatComponentTranslation("stream.unavailable.soundflower.chat", objectArray);
            a4.getChatStyle().setColor(EnumChatFormatting.UNDERLINE);
            a2.mc.ingameGUI.getChatGUI().printChatMessage(a4);
            return;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = ErrorCode.getString((ErrorCode)a);
        ChatComponentTranslation a5 = new ChatComponentTranslation("stream.unavailable.unknown.chat", objectArray);
        a5.getChatStyle().setColor(EnumChatFormatting.UNDERLINE);
        a2.mc.ingameGUI.getChatGUI().printChatMessage(a5);
    }

    @Override
    public boolean func_152908_z() {
        TwitchStream a;
        if (a.field_176029_e != null) {
            TwitchStream twitchStream = a;
            if (twitchStream.field_176029_e.equals(twitchStream.broadcastController.getChannelInfo().name)) {
                return true;
            }
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void func_180605_a(String a, ChatRawMessage[] a2) {
        int n;
        ChatRawMessage[] chatRawMessageArray = a2;
        int n2 = a2.length;
        int n3 = n = 0;
        while (n3 < n2) {
            TwitchStream a3;
            ChatRawMessage chatRawMessage;
            ChatRawMessage chatRawMessage2 = chatRawMessage = chatRawMessageArray[n];
            a3.func_176027_a(chatRawMessage.userName, chatRawMessage2);
            TwitchStream twitchStream = a3;
            if (twitchStream.func_176028_a(chatRawMessage2.modes, chatRawMessage.subscriptions, twitchStream.mc.gameSettings.intValue7)) {
                void a4;
                void a5;
                ChatComponentText a6 = new ChatComponentText(a5.userName);
                Object[] objectArray = new Object[3];
                objectArray[0] = a3.twitchComponent;
                objectArray[1] = a6;
                objectArray[2] = EnumChatFormatting.getTextWithoutFormattingCodes(a5.message);
                ChatComponentTranslation a7 = new ChatComponentTranslation(new StringBuilder().insert(0, "chat.stream.").append(a5.action ? "emote" : "text").toString(), objectArray);
                if (a5.action) {
                    a7.getChatStyle().setObfuscated(true);
                }
                ChatComponentText chatComponentText = new ChatComponentText("");
                a4.appendSibling(new ChatComponentTranslation("stream.userinfo.chatTooltip", new Object[0]));
                void v4 = a5;
                Iterator iterator = GuiTwitchUserMode.func_152328_a(v4.modes, v4.subscriptions, null).iterator();
                while (iterator.hasNext()) {
                    void a8;
                    Iterator iterator2;
                    IChatComponent iChatComponent = (IChatComponent)iterator2.next();
                    iterator = iterator2;
                    a4.appendText("\n");
                    a4.appendSibling((IChatComponent)a8);
                }
                a6.getChatStyle().setChatHoverEvent(new HoverEvent(HoverEvent$Action.SHOW_ENTITY, (IChatComponent)a4));
                a6.getChatStyle().setChatClickEvent(new ClickEvent(ClickEvent$Action.SUGGEST_COMMAND, a5.userName));
                a3.mc.ingameGUI.getChatGUI().printChatMessage(a7);
            }
            n3 = ++n;
        }
    }

    @Override
    public void func_152891_a(BroadcastController$BroadcastState a) {
        Object[] objectArray = new Object[1];
        objectArray[0] = a;
        LOGGER.debug(STREAM_MARKER, "Broadcast state changed to {}", objectArray);
        if (a == BroadcastController$BroadcastState.Uninitialized) {
            TwitchStream a2;
            a2.broadcastController.func_152827_a(BroadcastController$BroadcastState.FindingIngestServer);
        }
    }

    @Override
    public void func_152917_b(String a) {
    }

    @Override
    public void func_152901_c() {
        TwitchStream a;
        if (a.func_152927_B()) {
            TwitchStream twitchStream = a;
            float a2 = twitchStream.mc.gameSettings.saturation;
            boolean a3 = twitchStream.field_152960_l || a2 <= 0.0f;
            a.broadcastController.setPlaybackDeviceVolume(a3 ? 0.0f : a2);
            a.broadcastController.setRecordingDeviceVolume(a.isPaused() ? 0.0f : a.mc.gameSettings.chatHeightUnfocused);
        }
    }

    @Override
    public void func_152907_a(IngestServerTester a, IngestServerTester$IngestTestState a2) {
        Object[] objectArray = new Object[1];
        objectArray[0] = a2;
        LOGGER.debug(STREAM_MARKER, "Ingest test state changed to {}", objectArray);
        if (a2 == IngestServerTester$IngestTestState.Starting) {
            a.field_152965_q = true;
        }
    }

    @Override
    public boolean func_152927_B() {
        TwitchStream a;
        return a.broadcastController.stopBroadcasting();
    }

    @Override
    public boolean func_152928_D() {
        TwitchStream a;
        return a.broadcastController.func_152854_G();
    }

    @Override
    public void func_152898_a(ErrorCode a, GameInfo[] a2) {
    }

    @Override
    public void func_176022_e(ErrorCode a) {
        if (ErrorCode.failed((ErrorCode)a)) {
            LOGGER.error(STREAM_MARKER, "Chat failed to shutdown");
        }
    }

    @Override
    public IStream$AuthFailureReason func_152918_H() {
        TwitchStream a;
        return a.authFailureReason;
    }

    @Override
    public boolean func_152913_F() {
        TwitchStream a;
        return a.field_152957_i;
    }

    @Override
    public boolean func_152929_G() {
        TwitchStream a;
        if (field_152962_n && a.broadcastController.isReadyToBroadcast()) {
            return true;
        }
        return false;
    }

    @Override
    public int func_152920_A() {
        TwitchStream a;
        if (a.func_152927_B()) {
            return a.broadcastController.getStreamInfo().viewers;
        }
        return 0;
    }

    @Override
    public void func_176017_a(ChatController$ChatState a) {
    }

    @Override
    public void func_152909_x() {
        LOGGER.info(STREAM_MARKER, "Broadcast to Twitch has stopped");
    }

    @Override
    public void muteMicrophone(boolean a) {
        TwitchStream a2;
        a2.loggedIn = a;
        a2.func_152901_c();
    }

    @Override
    public void func_176021_d() {
        LOGGER.info(STREAM_MARKER, "Logged out of twitch");
    }

    @Override
    public ErrorCode func_152912_E() {
        TwitchStream a;
        if (!field_152962_n) {
            return ErrorCode.TTV_EC_OS_TOO_OLD;
        }
        return a.broadcastController.getErrorCode();
    }

    public static IStream$AuthFailureReason access$302(TwitchStream a, IStream$AuthFailureReason a2) {
        a.authFailureReason = a2;
        return a.authFailureReason;
    }

    @Override
    public void func_176024_e() {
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
}

