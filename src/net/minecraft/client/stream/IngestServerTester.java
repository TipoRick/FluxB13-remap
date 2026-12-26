/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  tv.twitch.ErrorCode
 *  tv.twitch.broadcast.AudioParams
 *  tv.twitch.broadcast.EncodingCpuUsage
 *  tv.twitch.broadcast.FrameBuffer
 *  tv.twitch.broadcast.IStatCallbacks
 *  tv.twitch.broadcast.IStreamCallbacks
 *  tv.twitch.broadcast.IngestList
 *  tv.twitch.broadcast.IngestServer
 *  tv.twitch.broadcast.PixelFormat
 *  tv.twitch.broadcast.RTMPState
 *  tv.twitch.broadcast.StartFlags
 *  tv.twitch.broadcast.Stream
 *  tv.twitch.broadcast.VideoParams
 */
package net.minecraft.client.stream;

import com.google.common.collect.Lists;
import java.util.List;
import net.minecraft.client.stream.IngestServerTester$1;
import net.minecraft.client.stream.IngestServerTester$2;
import net.minecraft.client.stream.IngestServerTester$3;
import net.minecraft.client.stream.IngestServerTester$IngestTestListener;
import net.minecraft.client.stream.IngestServerTester$IngestTestState;
import tv.twitch.ErrorCode;
import tv.twitch.broadcast.AudioParams;
import tv.twitch.broadcast.EncodingCpuUsage;
import tv.twitch.broadcast.FrameBuffer;
import tv.twitch.broadcast.IStatCallbacks;
import tv.twitch.broadcast.IStreamCallbacks;
import tv.twitch.broadcast.IngestList;
import tv.twitch.broadcast.IngestServer;
import tv.twitch.broadcast.PixelFormat;
import tv.twitch.broadcast.RTMPState;
import tv.twitch.broadcast.StartFlags;
import tv.twitch.broadcast.Stream;
import tv.twitch.broadcast.VideoParams;

public class IngestServerTester {
    public AudioParams audioParameters;
    public VideoParams field_153052_j;
    public boolean field_153056_n;
    public Stream field_153045_c;
    public boolean field_153060_r;
    public IngestList field_153046_d;
    public IngestServerTester$IngestTestListener field_153044_b;
    public boolean field_153061_s;
    public int field_153062_t;
    public IngestServerTester$IngestTestState field_153047_e;
    public IStatCallbacks field_153058_p;
    public boolean field_176009_x;
    public long field_153048_f;
    public IStreamCallbacks field_153057_o;
    public boolean field_176008_y;
    public float field_153065_w;
    public List field_153055_m;
    public RTMPState field_153051_i;
    public long field_153049_g;
    public IStreamCallbacks field_176005_A;
    public long field_153050_h;
    public IngestServer field_153059_q;
    public boolean field_176007_z;
    public long field_153054_l;
    public long field_153064_v;
    public float field_153066_x;
    public IStatCallbacks field_176006_B;
    public int field_153063_u;

    public int func_153028_p() {
        IngestServerTester a;
        return a.field_153063_u;
    }

    public void func_153035_b(IngestServer a) {
        IngestServerTester a2;
        if (a2.field_153060_r) {
            a2.field_176008_y = true;
            return;
        }
        if (a2.field_176009_x) {
            a2.field_176007_z = true;
            ErrorCode a3 = a2.field_153045_c.stop(true);
            if (ErrorCode.failed((ErrorCode)a3)) {
                a2.field_176005_A.stopCallback(ErrorCode.TTV_EC_SUCCESS);
                System.out.println(new StringBuilder().insert(0, "Stop failed: ").append(a3.toString()).toString());
            }
            a2.field_153045_c.pollStats();
            return;
        }
        a2.field_176005_A.stopCallback(ErrorCode.TTV_EC_SUCCESS);
    }

    public IngestServer func_153040_c() {
        IngestServerTester a;
        return a.field_153059_q;
    }

    public void func_153042_a(IngestServerTester$IngestTestListener a) {
        a.field_153044_b = a;
    }

    public boolean func_153032_e() {
        IngestServerTester a;
        if (a.field_153047_e == IngestServerTester$IngestTestState.Starting || a.field_153047_e == IngestServerTester$IngestTestState.ConnectingToServer || a.field_153047_e == IngestServerTester$IngestTestState.Finished) {
            return true;
        }
        return false;
    }

    public void func_176004_j() {
        IngestServerTester a;
        if (a.field_153047_e == IngestServerTester$IngestTestState.Cancelled) {
            IngestServerTester ingestServerTester = a;
            IngestServerTester ingestServerTester2 = a;
            IngestServerTester ingestServerTester3 = a;
            ingestServerTester3.field_153063_u = 0;
            ingestServerTester3.field_153056_n = false;
            ingestServerTester2.field_176008_y = false;
            ingestServerTester2.field_176009_x = false;
            a.field_153060_r = false;
            ingestServerTester.field_176007_z = false;
            ingestServerTester.field_176006_B = a.field_153045_c.getStatCallbacks();
            ingestServerTester.field_153045_c.setStatCallbacks(a.field_153058_p);
            ingestServerTester.field_153057_o = ingestServerTester.field_153045_c.getStreamCallbacks();
            ingestServerTester.field_153045_c.setStreamCallbacks(a.field_176005_A);
            IngestServerTester ingestServerTester4 = a;
            ingestServerTester.field_153052_j = new VideoParams();
            ingestServerTester.field_153052_j.targetFps = 60;
            ingestServerTester.field_153052_j.maxKbps = 3500;
            ingestServerTester.field_153052_j.outputWidth = 1280;
            ingestServerTester.field_153052_j.outputHeight = 720;
            ingestServerTester.field_153052_j.pixelFormat = PixelFormat.TTV_PF_BGRA;
            ingestServerTester.field_153052_j.encodingCpuUsage = EncodingCpuUsage.TTV_ECU_HIGH;
            ingestServerTester.field_153052_j.disableAdaptiveBitrate = true;
            ingestServerTester.field_153052_j.verticalFlip = false;
            ingestServerTester.field_153045_c.getDefaultParams(a.field_153052_j);
            IngestServerTester ingestServerTester5 = a;
            IngestServerTester ingestServerTester6 = a;
            ingestServerTester5.audioParameters = new AudioParams();
            ingestServerTester6.audioParameters.audioEnabled = false;
            ingestServerTester5.audioParameters.enableMicCapture = false;
            ingestServerTester5.audioParameters.enablePlaybackCapture = false;
            ingestServerTester5.audioParameters.enablePassthroughAudio = false;
            ingestServerTester5.field_153055_m = Lists.newArrayList();
            int a2 = 3;
            int a3 = 0;
            int n = a3;
            while (n < a2) {
                IngestServerTester ingestServerTester7 = a;
                FrameBuffer a4 = ingestServerTester7.field_153045_c.allocateFrameBuffer(ingestServerTester7.field_153052_j.outputWidth * a.field_153052_j.outputHeight * 4);
                if (!a4.getIsValid()) {
                    IngestServerTester ingestServerTester8 = a;
                    ingestServerTester8.func_153031_o();
                    ingestServerTester8.func_153034_a(IngestServerTester$IngestTestState.Finished);
                    return;
                }
                a.field_153055_m.add(a4);
                a.field_153045_c.randomizeFrameBuffer(a4);
                n = ++a3;
            }
            a.func_153034_a(IngestServerTester$IngestTestState.Uninitalized);
            a.field_153050_h = System.currentTimeMillis();
        }
    }

    /*
     * WARNING - void declaration
     */
    public IngestServerTester(Stream stream, IngestList ingestList) {
        void a;
        IngestServerTester a2;
        IngestServerTester ingestServerTester = a2;
        IngestServerTester ingestServerTester2 = a2;
        IngestServerTester ingestServerTester3 = a2;
        IngestServerTester ingestServerTester4 = a2;
        IngestServerTester ingestServerTester5 = a2;
        IngestServerTester ingestServerTester6 = a2;
        IngestServerTester ingestServerTester7 = a2;
        IngestServerTester ingestServerTester8 = a2;
        IngestServerTester ingestServerTester9 = a2;
        IngestServerTester ingestServerTester10 = a2;
        IngestServerTester ingestServerTester11 = a2;
        IngestServerTester ingestServerTester12 = a2;
        IngestServerTester ingestServerTester13 = a2;
        a2.field_153044_b = null;
        ingestServerTester13.field_153045_c = null;
        ingestServerTester13.field_153046_d = null;
        ingestServerTester12.field_153047_e = IngestServerTester$IngestTestState.Cancelled;
        ingestServerTester12.field_153048_f = 8000L;
        ingestServerTester11.field_153049_g = 2000L;
        ingestServerTester11.field_153064_v = 0L;
        ingestServerTester11.field_153051_i = RTMPState.Invalid;
        ingestServerTester10.field_153052_j = null;
        ingestServerTester10.audioParameters = null;
        ingestServerTester9.field_153050_h = 0L;
        ingestServerTester9.field_153055_m = null;
        ingestServerTester8.field_153061_s = false;
        ingestServerTester8.field_153057_o = null;
        ingestServerTester7.field_176006_B = null;
        ingestServerTester7.field_153059_q = null;
        ingestServerTester6.field_153056_n = false;
        ingestServerTester6.field_176008_y = false;
        ingestServerTester5.field_153063_u = -1;
        ingestServerTester5.field_153062_t = 0;
        ingestServerTester4.field_153054_l = 0L;
        ingestServerTester4.field_153065_w = 0.0f;
        ingestServerTester3.field_153066_x = 0.0f;
        ingestServerTester3.field_176009_x = false;
        ingestServerTester2.field_153060_r = false;
        ingestServerTester2.field_176007_z = false;
        IngestServerTester ingestServerTester14 = a2;
        ingestServerTester2.field_176005_A = new IngestServerTester$1(a2);
        IngestServerTester ingestServerTester15 = a2;
        ingestServerTester14.field_153058_p = new IngestServerTester$2(a2);
        ingestServerTester.field_153045_c = a;
        ingestServerTester.field_153046_d = ingestList;
    }

    public void func_153041_j() {
        IngestServerTester a;
        if (!a.func_153032_e() && !a.field_153056_n) {
            a.field_153056_n = true;
            if (a.field_153059_q != null) {
                a.field_153059_q.bitrateKbps = 0.0f;
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    public void func_153039_l() {
        IngestServerTester a;
        if (!(a.func_153032_e() || a.field_153047_e == IngestServerTester$IngestTestState.Cancelled || a.field_153060_r || a.field_176007_z)) {
            IngestServerTester ingestServerTester;
            switch (IngestServerTester$3.field_176003_a[a.field_153047_e.ordinal()]) {
                case 1: 
                case 2: {
                    if (a.field_153059_q != null) {
                        if (a.field_176008_y || !a.field_153061_s) {
                            a.field_153059_q.bitrateKbps = 0.0f;
                        }
                        IngestServerTester ingestServerTester2 = a;
                        ingestServerTester = ingestServerTester2;
                        ingestServerTester2.func_153035_b(ingestServerTester2.field_153059_q);
                        break;
                    }
                    IngestServerTester ingestServerTester3 = a;
                    a.field_153050_h = 0L;
                    ingestServerTester3.field_176008_y = false;
                    ingestServerTester3.field_153061_s = true;
                    if (a.field_153047_e != IngestServerTester$IngestTestState.Uninitalized) {
                        ++a.field_153063_u;
                    }
                    IngestServerTester ingestServerTester4 = a;
                    if (ingestServerTester4.field_153063_u < ingestServerTester4.field_153046_d.getServers().length) {
                        IngestServerTester ingestServerTester5 = a;
                        ingestServerTester = ingestServerTester5;
                        IngestServerTester ingestServerTester6 = a;
                        ingestServerTester5.field_153059_q = ingestServerTester5.field_153046_d.getServers()[ingestServerTester6.field_153063_u];
                        ingestServerTester5.func_153036_a(ingestServerTester6.field_153059_q);
                        break;
                    }
                    IngestServerTester ingestServerTester7 = a;
                    ingestServerTester = ingestServerTester7;
                    ingestServerTester7.func_153034_a(IngestServerTester$IngestTestState.Starting);
                    break;
                }
                case 3: 
                case 4: {
                    IngestServerTester ingestServerTester8 = a;
                    ingestServerTester = ingestServerTester8;
                    ingestServerTester8.func_153029_c(ingestServerTester8.field_153059_q);
                    break;
                }
                case 5: {
                    a.func_153034_a(IngestServerTester$IngestTestState.ConnectingToServer);
                }
                default: {
                    ingestServerTester = a;
                }
            }
            ingestServerTester.func_153038_n();
            if (a.field_153047_e == IngestServerTester$IngestTestState.ConnectingToServer || a.field_153047_e == IngestServerTester$IngestTestState.Starting) {
                a.func_153031_o();
            }
        }
    }

    public boolean func_153036_a(IngestServer a) {
        IngestServerTester a2;
        IngestServerTester ingestServerTester = a2;
        ingestServerTester.field_153061_s = true;
        ingestServerTester.field_153064_v = 0L;
        ingestServerTester.field_153051_i = RTMPState.Idle;
        a2.field_153059_q = a;
        a2.field_153060_r = true;
        a2.func_153034_a(IngestServerTester$IngestTestState.DoneTestingServer);
        IngestServerTester ingestServerTester2 = a2;
        if (ErrorCode.failed((ErrorCode)a2.field_153045_c.start(ingestServerTester2.field_153052_j, ingestServerTester2.audioParameters, a, StartFlags.TTV_Start_BandwidthTest, true))) {
            a2.field_153060_r = false;
            a2.field_153061_s = false;
            a2.func_153034_a(IngestServerTester$IngestTestState.Failed);
            return false;
        }
        a2.field_153054_l = a2.field_153064_v;
        a.bitrateKbps = 0.0f;
        a2.field_153062_t = 0;
        return true;
    }

    public float func_153030_h() {
        IngestServerTester a;
        return a.field_153066_x;
    }

    /*
     * Enabled aggressive block sorting
     */
    public void func_153038_n() {
        IngestServerTester a;
        float a2 = a.func_153037_m();
        switch (IngestServerTester$3.field_176003_a[a.field_153047_e.ordinal()]) {
            case 1: 
            case 3: 
            case 6: 
            case 7: 
            case 8: 
            case 9: {
                a.field_153066_x = 0.0f;
                break;
            }
            case 2: {
                a.field_153066_x = 1.0f;
                break;
            }
            default: {
                a.field_153066_x = a2 / (float)a.field_153048_f;
            }
        }
        switch (IngestServerTester$3.field_176003_a[a.field_153047_e.ordinal()]) {
            case 7: 
            case 8: 
            case 9: {
                a.field_153065_w = 1.0f;
                return;
            }
        }
        a.field_153065_w = (float)a.field_153063_u / (float)a.field_153046_d.getServers().length;
        IngestServerTester ingestServerTester = a;
        a.field_153065_w += ingestServerTester.field_153066_x / (float)ingestServerTester.field_153046_d.getServers().length;
    }

    public boolean func_153029_c(IngestServer a) {
        IngestServerTester a2;
        if (!a2.field_176008_y && !a2.field_153056_n && a2.func_153037_m() < a2.field_153048_f) {
            if (!a2.field_153060_r && !a2.field_176007_z) {
                IngestServerTester ingestServerTester = a2;
                if (ErrorCode.failed((ErrorCode)ingestServerTester.field_153045_c.submitVideoFrame((FrameBuffer)ingestServerTester.field_153055_m.get(a2.field_153062_t)))) {
                    a2.field_153061_s = false;
                    a2.func_153034_a(IngestServerTester$IngestTestState.Failed);
                    return false;
                }
                IngestServerTester ingestServerTester2 = a2;
                IngestServerTester ingestServerTester3 = a2;
                ingestServerTester2.field_153062_t = (ingestServerTester2.field_153062_t + 1) % ingestServerTester3.field_153055_m.size();
                ingestServerTester3.field_153045_c.pollStats();
                if (ingestServerTester2.field_153051_i == RTMPState.SendVideo) {
                    IngestServerTester ingestServerTester4 = a2;
                    ingestServerTester4.func_153034_a(IngestServerTester$IngestTestState.TestingServer);
                    if (ingestServerTester4.func_153037_m() > 0L && a2.field_153064_v > a2.field_153054_l) {
                        IngestServerTester ingestServerTester5 = a2;
                        a.bitrateKbps = (float)(ingestServerTester5.field_153064_v * 8L) / (float)a2.func_153037_m();
                        ingestServerTester5.field_153054_l = ingestServerTester5.field_153064_v;
                    }
                }
                return true;
            }
            return true;
        }
        a2.func_153034_a(IngestServerTester$IngestTestState.Failed);
        return true;
    }

    public long func_153037_m() {
        IngestServerTester a;
        return System.currentTimeMillis() - a.field_153050_h;
    }

    public void func_153031_o() {
        IngestServerTester a;
        a.field_153059_q = null;
        if (a.field_153055_m != null) {
            int a2;
            int n = a2 = 0;
            while (n < a.field_153055_m.size()) {
                ((FrameBuffer)a.field_153055_m.get(a2++)).free();
                n = a2;
            }
            a.field_153055_m = null;
        }
        if (a.field_153045_c.getStatCallbacks() == a.field_153058_p) {
            a.field_153045_c.setStatCallbacks(a.field_176006_B);
            a.field_176006_B = null;
        }
        if (a.field_153045_c.getStreamCallbacks() == a.field_176005_A) {
            a.field_153045_c.setStreamCallbacks(a.field_153057_o);
            a.field_153057_o = null;
        }
    }

    public static String method2816(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getMethodName()).insert(0, stackTraceElement.getClassName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = (2 ^ 5) << 4 ^ 2 << 1;
        int cfr_ignored_0 = (2 ^ 5) << 4 ^ 5;
        int n5 = 5 << 4 ^ (3 << 2 ^ 3);
        int n6 = n = string.length() - 1;
        int n7 = n3;
        String string2 = string;
        while (n7 >= 0) {
            int n8 = n3--;
            cArray[n8] = (char)(n5 ^ (a.charAt(n8) ^ string2.charAt(n)));
            if (n3 < 0) break;
            int n9 = n3--;
            char c = cArray[n9] = (char)(n4 ^ (a.charAt(n9) ^ string2.charAt(n)));
            if (--n < 0) {
                n = n6;
            }
            n7 = n3;
        }
        return new String(cArray);
    }

    public void func_153034_a(IngestServerTester$IngestTestState a) {
        IngestServerTester a2;
        if (a != a2.field_153047_e) {
            a2.field_153047_e = a;
            if (a2.field_153044_b != null) {
                a2.field_153044_b.func_152907_a(a2, a);
            }
        }
    }
}

