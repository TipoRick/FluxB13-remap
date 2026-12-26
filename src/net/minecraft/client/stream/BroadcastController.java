/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  tv.twitch.AuthToken
 *  tv.twitch.Core
 *  tv.twitch.CoreAPI
 *  tv.twitch.ErrorCode
 *  tv.twitch.MessageLevel
 *  tv.twitch.StandardCoreAPI
 *  tv.twitch.broadcast.ArchivingState
 *  tv.twitch.broadcast.AudioDeviceType
 *  tv.twitch.broadcast.AudioParams
 *  tv.twitch.broadcast.ChannelInfo
 *  tv.twitch.broadcast.DesktopStreamAPI
 *  tv.twitch.broadcast.EncodingCpuUsage
 *  tv.twitch.broadcast.FrameBuffer
 *  tv.twitch.broadcast.IStatCallbacks
 *  tv.twitch.broadcast.IStreamCallbacks
 *  tv.twitch.broadcast.IngestList
 *  tv.twitch.broadcast.IngestServer
 *  tv.twitch.broadcast.PixelFormat
 *  tv.twitch.broadcast.StartFlags
 *  tv.twitch.broadcast.Stream
 *  tv.twitch.broadcast.StreamAPI
 *  tv.twitch.broadcast.StreamInfo
 *  tv.twitch.broadcast.StreamInfoForSetting
 *  tv.twitch.broadcast.UserInfo
 *  tv.twitch.broadcast.VideoParams
 */
package net.minecraft.client.stream;

import com.google.common.collect.Lists;
import java.util.Arrays;
import java.util.List;
import net.minecraft.client.stream.BroadcastController$1;
import net.minecraft.client.stream.BroadcastController$2;
import net.minecraft.client.stream.BroadcastController$BroadcastListener;
import net.minecraft.client.stream.BroadcastController$BroadcastState;
import net.minecraft.client.stream.IngestServerTester;
import net.minecraft.client.stream.TwitchStream;
import net.minecraft.crash.CrashReport;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.util.ReportedException;
import net.minecraft.util.ThreadSafeBoundList;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.yaml.snakeyaml.events.ImplicitTuple;
import tv.twitch.AuthToken;
import tv.twitch.Core;
import tv.twitch.CoreAPI;
import tv.twitch.ErrorCode;
import tv.twitch.MessageLevel;
import tv.twitch.StandardCoreAPI;
import tv.twitch.broadcast.ArchivingState;
import tv.twitch.broadcast.AudioDeviceType;
import tv.twitch.broadcast.AudioParams;
import tv.twitch.broadcast.ChannelInfo;
import tv.twitch.broadcast.DesktopStreamAPI;
import tv.twitch.broadcast.EncodingCpuUsage;
import tv.twitch.broadcast.FrameBuffer;
import tv.twitch.broadcast.IStatCallbacks;
import tv.twitch.broadcast.IStreamCallbacks;
import tv.twitch.broadcast.IngestList;
import tv.twitch.broadcast.IngestServer;
import tv.twitch.broadcast.PixelFormat;
import tv.twitch.broadcast.StartFlags;
import tv.twitch.broadcast.Stream;
import tv.twitch.broadcast.StreamAPI;
import tv.twitch.broadcast.StreamInfo;
import tv.twitch.broadcast.StreamInfoForSetting;
import tv.twitch.broadcast.UserInfo;
import tv.twitch.broadcast.VideoParams;

public class BroadcastController {
    public AuthToken authenticationToken;
    public String field_152863_D;
    public boolean field_152871_g;
    public VideoParams videoParamaters;
    private static final ThreadSafeBoundList field_152862_C;
    public String field_152868_d;
    private static final Logger logger;
    public List field_152874_j;
    public UserInfo userInfo;
    public IngestServerTester field_152860_A;
    public long field_152890_z;
    private ErrorCode errorCode;
    public IStreamCallbacks field_177948_B;
    public final int field_152865_a = 30;
    private String field_152869_e;
    public String field_152870_f;
    public boolean field_152876_l;
    public List field_152875_k;
    public IngestList ingestList;
    public BroadcastController$BroadcastListener broadcastListener;
    public BroadcastController$BroadcastState broadcastState;
    public AudioParams audioParamaters;
    public boolean field_152877_m;
    public ChannelInfo channelInfo;
    public final int field_152866_b = 3;
    public Stream field_152873_i;
    public Core field_152872_h;
    public String field_152880_p;
    public IStatCallbacks field_177949_C;
    public boolean field_152878_n;
    public ArchivingState field_152889_y;
    public StreamInfo streamInfo;
    public IngestServer field_152884_t;

    public boolean func_152858_b() {
        BroadcastController a;
        if (a.func_152845_C()) {
            return false;
        }
        if (a.stopBroadcasting()) {
            a.field_152873_i.stop(false);
        }
        a.field_152868_d = "";
        BroadcastController broadcastController = a;
        broadcastController.authenticationToken = new AuthToken();
        if (!a.field_152878_n) {
            return false;
        }
        a.field_152878_n = false;
        if (!a.field_152871_g) {
            try {
                if (a.broadcastListener != null) {
                    a.broadcastListener.func_152895_a();
                }
            }
            catch (Exception a2) {
                a.func_152842_a(a2.toString());
            }
        }
        a.func_152827_a(BroadcastController$BroadcastState.Uninitialized);
        return true;
    }

    public void func_152827_a(BroadcastController$BroadcastState a) {
        BroadcastController a2;
        if (a != a2.broadcastState) {
            a2.broadcastState = a;
            try {
                if (a2.broadcastListener != null) {
                    a2.broadcastListener.func_152891_a(a);
                    return;
                }
            }
            catch (Exception a3) {
                a2.func_152842_a(a3.toString());
            }
        }
    }

    /*
     * WARNING - void declaration
     */
    public boolean func_152828_a(String a, String a2, String a3) {
        void a4;
        BroadcastController a5;
        if (!a5.field_152878_n) {
            return false;
        }
        if (a == null || a.equals("")) {
            a = a5.field_152868_d;
        }
        if (a2 == null) {
            a2 = "";
        }
        if (a3 == null) {
            a3 = "";
        }
        StreamInfoForSetting streamInfoForSetting = new StreamInfoForSetting();
        void v0 = a4;
        v0.streamTitle = a3;
        v0.gameName = a2;
        BroadcastController broadcastController = a5;
        ErrorCode a6 = a5.field_152873_i.setStreamInfo(broadcastController.authenticationToken, a, (StreamInfoForSetting)a4);
        broadcastController.func_152853_a(a6);
        return ErrorCode.succeeded((ErrorCode)a6);
    }

    /*
     * WARNING - void declaration
     */
    public void captureFramebuffer(FrameBuffer a) {
        BroadcastController a2;
        try {
            a2.field_152873_i.captureFrameBuffer_ReadPixels(a);
            return;
        }
        catch (Throwable a3) {
            void a4;
            CrashReport a5 = CrashReport.makeCrashReport(a3, "Trying to submit a frame to Twitch");
            CrashReportCategory crashReportCategory = a5.makeCategory(ImplicitTuple.method711("gtJgAeDuQ&vrDr@"));
            void v0 = a4;
            void v1 = a4;
            v1.addCrashSection("Last reported errors", Arrays.toString(field_152862_C.func_152756_c()));
            v1.addCrashSection(ImplicitTuple.method711("DP`CcW"), a);
            v0.addCrashSection("Free buffer count", a2.field_152874_j.size());
            v0.addCrashSection(ImplicitTuple.method711("EDvQsWc\u0005dP`CcW&FiPhQ"), a2.field_152875_k.size());
            throw new ReportedException(a5);
        }
    }

    public boolean func_152840_a(String a, long a2, String a3, String a4) {
        BroadcastController a5;
        BroadcastController broadcastController = a5;
        ErrorCode a6 = broadcastController.field_152873_i.sendActionMetaData(broadcastController.authenticationToken, a, a2, a3, a4);
        if (ErrorCode.failed((ErrorCode)a6)) {
            String a7 = ErrorCode.getString((ErrorCode)a6);
            Object[] objectArray = new Object[1];
            objectArray[0] = a7;
            a5.func_152842_a(String.format("Error while sending meta data: %s\n", objectArray));
            return false;
        }
        return true;
    }

    public BroadcastController() {
        BroadcastController a;
        BroadcastController broadcastController = a;
        BroadcastController broadcastController2 = a;
        BroadcastController broadcastController3 = a;
        BroadcastController broadcastController4 = a;
        BroadcastController broadcastController5 = a;
        BroadcastController broadcastController6 = a;
        BroadcastController broadcastController7 = a;
        BroadcastController broadcastController8 = a;
        BroadcastController broadcastController9 = a;
        broadcastController9.field_152865_a = 30;
        broadcastController9.field_152866_b = 3;
        broadcastController8.field_152869_e = null;
        broadcastController8.broadcastListener = null;
        broadcastController7.field_152863_D = "";
        broadcastController7.field_152880_p = "";
        broadcastController6.field_152870_f = "";
        broadcastController6.field_152877_m = true;
        broadcastController5.field_152872_h = null;
        broadcastController4.field_152873_i = null;
        broadcastController5.field_152875_k = Lists.newArrayList();
        broadcastController4.field_152874_j = Lists.newArrayList();
        broadcastController3.field_152876_l = false;
        broadcastController3.field_152878_n = false;
        broadcastController2.field_152871_g = false;
        broadcastController2.broadcastState = BroadcastController$BroadcastState.Starting;
        broadcastController2.field_152868_d = null;
        broadcastController.videoParamaters = null;
        broadcastController.audioParamaters = null;
        BroadcastController broadcastController10 = a;
        broadcastController.ingestList = new IngestList(new IngestServer[0]);
        BroadcastController broadcastController11 = a;
        BroadcastController broadcastController12 = a;
        BroadcastController broadcastController13 = a;
        broadcastController13.field_152884_t = null;
        BroadcastController broadcastController14 = a;
        broadcastController13.authenticationToken = new AuthToken();
        BroadcastController broadcastController15 = a;
        broadcastController14.channelInfo = new ChannelInfo();
        BroadcastController broadcastController16 = a;
        broadcastController13.userInfo = new UserInfo();
        BroadcastController broadcastController17 = a;
        broadcastController13.streamInfo = new StreamInfo();
        BroadcastController broadcastController18 = a;
        broadcastController13.field_152889_y = new ArchivingState();
        broadcastController12.field_152890_z = 0L;
        broadcastController12.field_152860_A = null;
        BroadcastController broadcastController19 = a;
        broadcastController11.field_177948_B = new BroadcastController$1(a);
        BroadcastController broadcastController20 = a;
        broadcastController19.field_177949_C = new BroadcastController$2(a);
        broadcastController11.field_152872_h = Core.getInstance();
        if (Core.getInstance() == null) {
            BroadcastController broadcastController21 = a;
            broadcastController21.field_152872_h = new Core((CoreAPI)new StandardCoreAPI());
        }
        a.field_152873_i = new Stream((StreamAPI)new DesktopStreamAPI());
    }

    public ErrorCode getErrorCode() {
        BroadcastController a;
        return a.errorCode;
    }

    public boolean isBroadcasting() {
        BroadcastController a;
        return a.field_152878_n;
    }

    public void func_152842_a(String a) {
        a.field_152869_e = a;
        field_152862_C.func_152757_a(new StringBuilder().insert(0, ImplicitTuple.method711(":`tWiW8\u0005")).append(a).toString());
        Object[] objectArray = new Object[1];
        objectArray[0] = a;
        logger.error(TwitchStream.STREAM_MARKER, "[Broadcast controller] {}", objectArray);
    }

    public void setRecordingDeviceVolume(float a) {
        BroadcastController a2;
        a2.field_152873_i.setVolume(AudioDeviceType.TTV_RECORDER_DEVICE, a);
    }

    public IngestServerTester isReady() {
        BroadcastController a;
        return a.field_152860_A;
    }

    public FrameBuffer func_152822_N() {
        BroadcastController a;
        if (a.field_152874_j.size() == 0) {
            a.func_152842_a(String.format(ImplicitTuple.method711("jsQ&J`\u0005`Wc@&GsC`@tV*\u0005rMoV&VnJsIb\u0005h@p@t\u0005nDvUcK"), new Object[0]));
            return null;
        }
        BroadcastController broadcastController = a;
        FrameBuffer frameBuffer = (FrameBuffer)broadcastController.field_152874_j.get(broadcastController.field_152874_j.size() - 1);
        BroadcastController broadcastController2 = a;
        broadcastController2.field_152874_j.remove(broadcastController2.field_152874_j.size() - 1);
        return frameBuffer;
    }

    public boolean func_152853_a(ErrorCode a) {
        if (ErrorCode.failed((ErrorCode)a)) {
            BroadcastController a2;
            a2.func_152842_a(ErrorCode.getString((ErrorCode)a));
            return false;
        }
        return true;
    }

    public IngestServer func_152833_s() {
        BroadcastController a;
        return a.field_152884_t;
    }

    public StreamInfo getStreamInfo() {
        BroadcastController a;
        return a.streamInfo;
    }

    public void func_152824_a(IngestServer a) {
        a.field_152884_t = a;
    }

    public boolean isReadyToBroadcast() {
        BroadcastController a;
        return a.field_152876_l;
    }

    public boolean isIngestTesting() {
        BroadcastController a;
        if (a.broadcastState == BroadcastController$BroadcastState.Broadcasting) {
            return true;
        }
        return false;
    }

    public void func_152820_d(String a) {
        a.field_152863_D = a;
    }

    public void statCallback() {
        BroadcastController a;
        if (a.field_152873_i != null && a.field_152876_l) {
            BroadcastController broadcastController = a;
            ErrorCode a2 = broadcastController.field_152873_i.pollTasks();
            broadcastController.func_152853_a(a2);
            if (broadcastController.func_152845_C()) {
                BroadcastController broadcastController2 = a;
                broadcastController2.field_152860_A.func_153039_l();
                if (broadcastController2.field_152860_A.func_153032_e()) {
                    a.field_152860_A = null;
                    a.func_152827_a(BroadcastController$BroadcastState.Broadcasting);
                }
            }
            switch (a.broadcastState) {
                case FindingIngestServer: {
                    BroadcastController broadcastController3 = a;
                    while (false) {
                    }
                    broadcastController3.func_152827_a(BroadcastController$BroadcastState.Paused);
                    a2 = broadcastController3.field_152873_i.login(a.authenticationToken);
                    if (!ErrorCode.failed((ErrorCode)a2)) break;
                    String a3 = ErrorCode.getString((ErrorCode)a2);
                    Object[] objectArray = new Object[1];
                    objectArray[0] = a3;
                    a.func_152842_a(String.format("Error in TTV_Login: %s\n", objectArray));
                    return;
                }
                case Stopping: {
                    BroadcastController broadcastController4 = a;
                    broadcastController4.func_152827_a(BroadcastController$BroadcastState.LoggedIn);
                    a2 = broadcastController4.field_152873_i.getIngestServers(a.authenticationToken);
                    if (!ErrorCode.failed((ErrorCode)a2)) break;
                    BroadcastController broadcastController5 = a;
                    broadcastController5.func_152827_a(BroadcastController$BroadcastState.Stopping);
                    String a4 = ErrorCode.getString((ErrorCode)a2);
                    Object[] objectArray = new Object[1];
                    objectArray[0] = a4;
                    broadcastController5.func_152842_a(String.format(ImplicitTuple.method711("CWtJt\u0005oK&qRsYbcQOKa@uQU@tScWu\u001f&\u0000u/"), objectArray));
                    return;
                }
                case ReadyToBroadcast: {
                    String a5;
                    BroadcastController broadcastController6 = a;
                    broadcastController6.func_152827_a(BroadcastController$BroadcastState.Broadcasting);
                    a2 = broadcastController6.field_152873_i.getUserInfo(a.authenticationToken);
                    if (ErrorCode.failed((ErrorCode)a2)) {
                        a5 = ErrorCode.getString((ErrorCode)a2);
                        Object[] objectArray = new Object[1];
                        objectArray[0] = a5;
                        a.func_152842_a(String.format("Error in TTV_GetUserInfo: %s\n", objectArray));
                    }
                    BroadcastController broadcastController7 = a;
                    broadcastController7.func_152831_M();
                    a2 = broadcastController7.field_152873_i.getArchivingState(a.authenticationToken);
                    if (!ErrorCode.failed((ErrorCode)a2)) break;
                    a5 = ErrorCode.getString((ErrorCode)a2);
                    Object[] objectArray = new Object[1];
                    objectArray[0] = a5;
                    a.func_152842_a(String.format(ImplicitTuple.method711("`tWiW&Lh\u0005RqPzA@rdtFnLpLhBUQgQc\u001f&\u0000u/"), objectArray));
                }
                default: {
                    return;
                }
                case ReceivedIngestServers: 
                case Authenticating: {
                    a.func_152831_M();
                }
            }
        }
    }

    public PixelFormat func_152826_z() {
        return PixelFormat.TTV_PF_RGBA;
    }

    public boolean isBroadcastPaused() {
        return true;
    }

    public void func_152832_e(String a) {
        field_152862_C.func_152757_a(new StringBuilder().insert(0, "<Warning> ").append(a).toString());
        Object[] objectArray = new Object[1];
        objectArray[0] = a;
        logger.warn(TwitchStream.STREAM_MARKER, ImplicitTuple.method711("~DWiDbFgVr\u0005eJhQtJjIcW[\u0005}X"), objectArray);
    }

    public long func_152844_x() {
        BroadcastController a;
        return a.field_152873_i.getStreamTime();
    }

    public boolean func_152849_q() {
        BroadcastController a;
        if (!a.stopBroadcasting()) {
            return false;
        }
        ErrorCode a2 = a.field_152873_i.stop(true);
        if (ErrorCode.failed((ErrorCode)a2)) {
            String a3 = ErrorCode.getString((ErrorCode)a2);
            Object[] objectArray = new Object[1];
            objectArray[0] = a3;
            a.func_152842_a(String.format("Error while stopping the broadcast: %s", objectArray));
            return false;
        }
        a.func_152827_a(BroadcastController$BroadcastState.LoggingIn);
        return ErrorCode.succeeded((ErrorCode)a2);
    }

    public IngestServerTester func_152838_J() {
        BroadcastController a;
        if (a.isIngestTesting() && a.ingestList != null) {
            if (a.func_152845_C()) {
                return null;
            }
            BroadcastController broadcastController = a;
            a.field_152860_A = new IngestServerTester(a.field_152873_i, a.ingestList);
            broadcastController.field_152860_A.func_176004_j();
            broadcastController.func_152827_a(BroadcastController$BroadcastState.Initialized);
            return broadcastController.field_152860_A;
        }
        return null;
    }

    public boolean func_152848_y() {
        BroadcastController a;
        if (!a.field_152876_l) {
            return true;
        }
        if (a.func_152845_C()) {
            return false;
        }
        BroadcastController broadcastController = a;
        broadcastController.field_152871_g = true;
        broadcastController.func_152858_b();
        broadcastController.field_152873_i.setStreamCallbacks((IStreamCallbacks)null);
        a.field_152873_i.setStatCallbacks((IStatCallbacks)null);
        BroadcastController broadcastController2 = a;
        broadcastController2.func_152853_a(broadcastController2.field_152872_h.shutdown());
        a.field_152876_l = false;
        a.field_152871_g = false;
        a.func_152827_a(BroadcastController$BroadcastState.Starting);
        return true;
    }

    /*
     * WARNING - void declaration
     */
    public VideoParams func_152834_a(int a, int a2, float a3, float a4) {
        void a5;
        BroadcastController a6;
        int[] a7 = a6.field_152873_i.getMaxResolution(a, a2, a3, a4);
        VideoParams videoParams = new VideoParams();
        void v0 = a5;
        void v1 = a5;
        void v2 = a5;
        v2.maxKbps = a;
        v2.encodingCpuUsage = EncodingCpuUsage.TTV_ECU_HIGH;
        v1.pixelFormat = a6.func_152826_z();
        v1.targetFps = a2;
        v0.outputWidth = a7[0];
        v0.outputHeight = a7[1];
        a5.disableAdaptiveBitrate = false;
        a5.verticalFlip = false;
        return a5;
    }

    public ChannelInfo getChannelInfo() {
        BroadcastController a;
        return a.channelInfo;
    }

    public static void func_152821_H() {
        logger = LogManager.getLogger();
        field_152862_C = new ThreadSafeBoundList(String.class, 50);
    }

    public boolean func_152817_A() {
        ErrorCode errorCode;
        BroadcastController a;
        if (!a.stopBroadcasting()) {
            return false;
        }
        ErrorCode a2 = a.field_152873_i.pauseVideo();
        if (ErrorCode.failed((ErrorCode)a2)) {
            BroadcastController broadcastController = a;
            broadcastController.func_152849_q();
            String a3 = ErrorCode.getString((ErrorCode)a2);
            Object[] objectArray = new Object[1];
            objectArray[0] = a3;
            broadcastController.func_152842_a(String.format(ImplicitTuple.method711("`tWiW&UgPuLhB&VrWcDk\u001f&\u0000u/"), objectArray));
            errorCode = a2;
        } else {
            a.func_152827_a(BroadcastController$BroadcastState.ReceivedIngestServers);
            errorCode = a2;
        }
        return ErrorCode.succeeded((ErrorCode)errorCode);
    }

    public ErrorCode submitStreamFrame(FrameBuffer a) {
        BroadcastController broadcastController;
        BroadcastController a2;
        if (a2.func_152854_G()) {
            BroadcastController broadcastController2 = a2;
            broadcastController = broadcastController2;
            broadcastController2.func_152823_L();
        } else {
            if (!a2.stopBroadcasting()) {
                return ErrorCode.TTV_EC_STREAM_NOT_STARTED;
            }
            broadcastController = a2;
        }
        ErrorCode a3 = broadcastController.field_152873_i.submitVideoFrame(a);
        if (a3 != ErrorCode.TTV_EC_SUCCESS) {
            BroadcastController broadcastController3;
            ErrorCode errorCode = a3;
            String a4 = ErrorCode.getString((ErrorCode)errorCode);
            BroadcastController broadcastController4 = a2;
            if (ErrorCode.succeeded((ErrorCode)errorCode)) {
                Object[] objectArray = new Object[1];
                objectArray[0] = a4;
                broadcastController4.func_152832_e(String.format("Warning in SubmitTexturePointer: %s\n", objectArray));
                broadcastController3 = a2;
            } else {
                Object[] objectArray = new Object[1];
                objectArray[0] = a4;
                broadcastController4.func_152842_a(String.format(ImplicitTuple.method711("CWtJt\u0005oK&vsGkLrqc]rPt@VJoKr@t\u001f&\u0000u/"), objectArray));
                BroadcastController broadcastController5 = a2;
                broadcastController3 = broadcastController5;
                broadcastController5.func_152849_q();
            }
            if (broadcastController3.broadcastListener != null) {
                a2.broadcastListener.func_152893_b(a3);
            }
        }
        return a3;
    }

    public long func_177946_b(String a, long a2, String a3, String a4) {
        BroadcastController a5;
        BroadcastController broadcastController = a5;
        long a6 = broadcastController.field_152873_i.sendStartSpanMetaData(broadcastController.authenticationToken, a, a2, a3, a4);
        if (a6 == -1L) {
            a5.func_152842_a(String.format("Error in SendStartSpanMetaData\n", new Object[0]));
        }
        return a6;
    }

    public boolean func_152818_a(String a, AuthToken a2) {
        BroadcastController a3;
        if (a3.func_152845_C()) {
            return false;
        }
        a3.func_152858_b();
        if (a != null && !a.isEmpty()) {
            if (a2 != null && a2.data != null && !a2.data.isEmpty()) {
                a3.field_152868_d = a;
                a3.authenticationToken = a2;
                if (a3.isReadyToBroadcast()) {
                    a3.func_152827_a(BroadcastController$BroadcastState.FindingIngestServer);
                }
                return true;
            }
            a3.func_152842_a(ImplicitTuple.method711("GPrM&QiNcK&HsVr\u0005d@&SgIoA"));
            return false;
        }
        a3.func_152842_a("Username must be valid");
        return false;
    }

    public void func_152835_I() {
        BroadcastController a;
        if (a.broadcastState != BroadcastController$BroadcastState.Starting) {
            if (a.field_152860_A != null) {
                a.field_152860_A.func_153041_j();
            }
            BroadcastController broadcastController = a;
            while (broadcastController.field_152860_A != null) {
                BroadcastController broadcastController2;
                try {
                    Thread.sleep(200L);
                    broadcastController2 = a;
                }
                catch (Exception a2) {
                    BroadcastController broadcastController3 = a;
                    broadcastController2 = broadcastController3;
                    broadcastController3.func_152842_a(a2.toString());
                }
                broadcastController2.statCallback();
                broadcastController = a;
            }
            a.func_152848_y();
        }
    }

    public boolean func_152836_a(VideoParams a) {
        BroadcastController a2;
        if (a != null && a2.isIngestTesting()) {
            BroadcastController broadcastController = a2;
            broadcastController.videoParamaters = a.clone();
            broadcastController.audioParamaters = new AudioParams();
            a2.audioParamaters.audioEnabled = a2.field_152877_m && a2.isBroadcastPaused();
            a2.audioParamaters.enableMicCapture = a2.audioParamaters.audioEnabled;
            a2.audioParamaters.enablePlaybackCapture = a2.audioParamaters.audioEnabled;
            a2.audioParamaters.enablePassthroughAudio = false;
            if (!a2.func_152851_B()) {
                BroadcastController broadcastController2 = a2;
                broadcastController2.videoParamaters = null;
                broadcastController2.audioParamaters = null;
                return false;
            }
            BroadcastController broadcastController3 = a2;
            ErrorCode a3 = a2.field_152873_i.start(a, broadcastController3.audioParamaters, broadcastController3.field_152884_t, StartFlags.None, true);
            if (ErrorCode.failed((ErrorCode)a3)) {
                BroadcastController broadcastController4 = a2;
                broadcastController4.<clinit>();
                String a4 = ErrorCode.getString((ErrorCode)a3);
                Object[] objectArray = new Object[1];
                objectArray[0] = a4;
                broadcastController4.func_152842_a(String.format(ImplicitTuple.method711("`tWiW&RnLj@&VrDtQoKa\u0005rJ&GtJgAeDuQ<\u0005#V"), objectArray));
                BroadcastController broadcastController5 = a2;
                broadcastController5.videoParamaters = null;
                broadcastController5.audioParamaters = null;
                return false;
            }
            a2.func_152827_a(BroadcastController$BroadcastState.IngestTesting);
            return true;
        }
        return false;
    }

    public boolean func_152851_B() {
        int a;
        int n = a = 0;
        while (true) {
            BroadcastController a2;
            if (n >= 3) break;
            BroadcastController broadcastController = a2;
            FrameBuffer a3 = broadcastController.field_152873_i.allocateFrameBuffer(broadcastController.videoParamaters.outputWidth * a2.videoParamaters.outputHeight * 4);
            if (!a3.getIsValid()) {
                a2.func_152842_a(String.format("Error while allocating frame buffer", new Object[0]));
                return false;
            }
            a2.field_152875_k.add(a3);
            a2.field_152874_j.add(a3);
            n = ++a;
        }
        return true;
    }

    public void setPlaybackDeviceVolume(float a) {
        BroadcastController a2;
        a2.field_152873_i.setVolume(AudioDeviceType.TTV_PLAYBACK_DEVICE, a);
    }

    public boolean func_152845_C() {
        BroadcastController a;
        if (a.broadcastState == BroadcastController$BroadcastState.Initialized) {
            return true;
        }
        return false;
    }

    public boolean requestCommercial() {
        BroadcastController a;
        if (a.field_152876_l) {
            return false;
        }
        BroadcastController broadcastController = a;
        BroadcastController broadcastController2 = a;
        broadcastController.field_152873_i.setStreamCallbacks(broadcastController2.field_177948_B);
        ErrorCode a2 = broadcastController2.field_152872_h.initialize(a.field_152863_D, System.getProperty(ImplicitTuple.method711("OgSg\u000bjLdWgW\u007f\u000bvDrM")));
        if (!broadcastController.func_152853_a(a2)) {
            a.field_152873_i.setStreamCallbacks((IStreamCallbacks)null);
            a.errorCode = a2;
            return false;
        }
        BroadcastController broadcastController3 = a;
        a2 = broadcastController3.field_152872_h.setTraceLevel(MessageLevel.TTV_ML_ERROR);
        if (!broadcastController3.func_152853_a(a2)) {
            a.field_152873_i.setStreamCallbacks((IStreamCallbacks)null);
            a.field_152872_h.shutdown();
            a.errorCode = a2;
            return false;
        }
        if (ErrorCode.succeeded((ErrorCode)a2)) {
            a.field_152876_l = true;
            a.func_152827_a(BroadcastController$BroadcastState.Uninitialized);
            return true;
        }
        a.errorCode = a2;
        a.field_152872_h.shutdown();
        return false;
    }

    public boolean func_177947_a(String a, long a2, long a3, String a4, String a5) {
        BroadcastController a6;
        if (a3 == -1L) {
            Object[] objectArray = new Object[1];
            objectArray[0] = a3;
            a6.func_152842_a(String.format("Invalid sequence id: %d\n", objectArray));
            return false;
        }
        BroadcastController broadcastController = a6;
        ErrorCode a7 = broadcastController.field_152873_i.sendEndSpanMetaData(broadcastController.authenticationToken, a, a2, a3, a4, a5);
        if (ErrorCode.failed((ErrorCode)a7)) {
            String a8 = ErrorCode.getString((ErrorCode)a7);
            Object[] objectArray = new Object[1];
            objectArray[0] = a8;
            a6.func_152842_a(String.format(ImplicitTuple.method711("CWtJt\u0005oK&vcKbvrJvvvDhhcQgagQg\u001f&\u0000u/"), objectArray));
            return false;
        }
        return true;
    }

    public void func_152831_M() {
        BroadcastController a;
        long a2 = System.nanoTime();
        if ((a2 - a.field_152890_z) / 1000000000L >= 30L) {
            a.field_152890_z = a2;
            BroadcastController broadcastController = a;
            ErrorCode a3 = a.field_152873_i.getStreamInfo(broadcastController.authenticationToken, broadcastController.field_152868_d);
            if (ErrorCode.failed((ErrorCode)a3)) {
                String a4 = ErrorCode.getString((ErrorCode)a3);
                Object[] objectArray = new Object[1];
                objectArray[0] = a4;
                a.func_152842_a(String.format("Error in TTV_GetStreamInfo: %s", objectArray));
            }
        }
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

    public void func_152841_a(BroadcastController$BroadcastListener a) {
        a.broadcastListener = a;
    }

    public boolean stopBroadcasting() {
        BroadcastController a;
        if (a.broadcastState == BroadcastController$BroadcastState.Authenticating || a.broadcastState == BroadcastController$BroadcastState.ReceivedIngestServers) {
            return true;
        }
        return false;
    }

    public boolean func_152847_F() {
        BroadcastController a;
        if (!a.stopBroadcasting()) {
            return false;
        }
        BroadcastController broadcastController = a;
        ErrorCode a2 = broadcastController.field_152873_i.runCommercial(broadcastController.authenticationToken);
        broadcastController.func_152853_a(a2);
        return ErrorCode.succeeded((ErrorCode)a2);
    }

    public boolean func_152854_G() {
        BroadcastController a;
        if (a.broadcastState == BroadcastController$BroadcastState.ReceivedIngestServers) {
            return true;
        }
        return false;
    }

    public boolean func_152823_L() {
        BroadcastController a;
        if (!a.func_152854_G()) {
            return false;
        }
        a.func_152827_a(BroadcastController$BroadcastState.Authenticating);
        return true;
    }

    public IngestList func_152855_t() {
        BroadcastController a;
        return a.ingestList;
    }
}

