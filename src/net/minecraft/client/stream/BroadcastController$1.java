/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  tv.twitch.AuthToken
 *  tv.twitch.ErrorCode
 *  tv.twitch.broadcast.ArchivingState
 *  tv.twitch.broadcast.ChannelInfo
 *  tv.twitch.broadcast.FrameBuffer
 *  tv.twitch.broadcast.GameInfo
 *  tv.twitch.broadcast.GameInfoList
 *  tv.twitch.broadcast.IStreamCallbacks
 *  tv.twitch.broadcast.IngestList
 *  tv.twitch.broadcast.StreamInfo
 *  tv.twitch.broadcast.UserInfo
 */
package net.minecraft.client.stream;

import net.minecraft.client.stream.BroadcastController;
import net.minecraft.client.stream.BroadcastController$BroadcastState;
import tv.twitch.AuthToken;
import tv.twitch.ErrorCode;
import tv.twitch.broadcast.ArchivingState;
import tv.twitch.broadcast.ChannelInfo;
import tv.twitch.broadcast.FrameBuffer;
import tv.twitch.broadcast.GameInfo;
import tv.twitch.broadcast.GameInfoList;
import tv.twitch.broadcast.IStreamCallbacks;
import tv.twitch.broadcast.IngestList;
import tv.twitch.broadcast.StreamInfo;
import tv.twitch.broadcast.UserInfo;

public class BroadcastController$1
implements IStreamCallbacks {
    public final BroadcastController field_177945_a;

    public void startCallback(ErrorCode a) {
        BroadcastController$1 a2;
        if (ErrorCode.succeeded((ErrorCode)a)) {
            try {
                if (a2.field_177945_a.broadcastListener != null) {
                    a2.field_177945_a.broadcastListener.func_152899_b();
                }
            }
            catch (Exception a3) {
                a2.field_177945_a.func_152842_a(a3.toString());
            }
            a2.field_177945_a.func_152827_a(BroadcastController$BroadcastState.Authenticating);
            return;
        }
        a2.field_177945_a.videoParamaters = null;
        a2.field_177945_a.audioParamaters = null;
        a2.field_177945_a.func_152827_a(BroadcastController$BroadcastState.Broadcasting);
        try {
            if (a2.field_177945_a.broadcastListener != null) {
                a2.field_177945_a.broadcastListener.func_152892_c(a);
            }
        }
        catch (Exception a4) {
            a2.field_177945_a.func_152842_a(a4.toString());
        }
        String a5 = ErrorCode.getString((ErrorCode)a);
        Object[] objectArray = new Object[1];
        objectArray[0] = a5;
        a2.field_177945_a.func_152842_a(String.format("startCallback got failure: %s", objectArray));
    }

    /*
     * WARNING - void declaration
     */
    public void getUserInfoCallback(ErrorCode errorCode, UserInfo userInfo) {
        void a;
        a2.field_177945_a.userInfo = a;
        if (ErrorCode.failed((ErrorCode)errorCode)) {
            BroadcastController$1 a2;
            void a3;
            String a4 = ErrorCode.getString((ErrorCode)a3);
            Object[] objectArray = new Object[1];
            objectArray[0] = a4;
            a2.field_177945_a.func_152842_a(String.format("UserInfoDoneCallback got failure: %s", objectArray));
        }
    }

    /*
     * Unable to fully structure code
     */
    public void loginCallback(ErrorCode a, ChannelInfo a) {
        block3: {
            if (!ErrorCode.succeeded((ErrorCode)a)) break block3;
            v0 = a;
            v1 = v0;
            v0.field_177945_a.channelInfo = a;
            v0.field_177945_a.func_152827_a(BroadcastController$BroadcastState.Stopping);
            v0.field_177945_a.field_152878_n = true;
            ** GOTO lbl27
        }
        a.field_177945_a.func_152827_a(BroadcastController$BroadcastState.Uninitialized);
        a.field_177945_a.field_152878_n = false;
        a = ErrorCode.getString((ErrorCode)a);
        v2 = new Object[1];
        v2[0] = a;
        a.field_177945_a.func_152842_a(String.format("LoginCallback got failure: %s", v2));
        try {
            v1 = a;
lbl27:
            // 2 sources

            if (v1.field_177945_a.broadcastListener != null) {
                a.field_177945_a.broadcastListener.func_152897_a(a);
                return;
            }
        }
        catch (Exception a) {
            a.field_177945_a.func_152842_a(a.toString());
        }
    }

    public void bufferUnlockCallback(long a) {
        BroadcastController$1 a2;
        FrameBuffer a3 = FrameBuffer.lookupBuffer((long)a);
        a2.field_177945_a.field_152874_j.add(a3);
    }

    public void sendActionMetaDataCallback(ErrorCode a) {
        if (ErrorCode.failed((ErrorCode)a)) {
            BroadcastController$1 a2;
            String a3 = ErrorCode.getString((ErrorCode)a);
            Object[] objectArray = new Object[1];
            objectArray[0] = a3;
            a2.field_177945_a.func_152842_a(String.format("sendActionMetaDataCallback got failure: %s", objectArray));
        }
    }

    public void runCommercialCallback(ErrorCode a) {
        if (ErrorCode.failed((ErrorCode)a)) {
            BroadcastController$1 a2;
            String a3 = ErrorCode.getString((ErrorCode)a);
            Object[] objectArray = new Object[1];
            objectArray[0] = a3;
            a2.field_177945_a.func_152832_e(String.format("RunCommercialCallback got failure: %s", objectArray));
        }
    }

    public void stopCallback(ErrorCode a) {
        BroadcastController$1 a2;
        if (ErrorCode.succeeded((ErrorCode)a)) {
            a2.field_177945_a.videoParamaters = null;
            a2.field_177945_a.audioParamaters = null;
            a2.field_177945_a.<clinit>();
            try {
                if (a2.field_177945_a.broadcastListener != null) {
                    a2.field_177945_a.broadcastListener.func_152901_c();
                }
            }
            catch (Exception a3) {
                a2.field_177945_a.func_152842_a(a3.toString());
            }
            if (a2.field_177945_a.field_152878_n) {
                a2.field_177945_a.func_152827_a(BroadcastController$BroadcastState.Broadcasting);
                return;
            }
            a2.field_177945_a.func_152827_a(BroadcastController$BroadcastState.Uninitialized);
            return;
        }
        a2.field_177945_a.func_152827_a(BroadcastController$BroadcastState.Broadcasting);
        String a4 = ErrorCode.getString((ErrorCode)a);
        Object[] objectArray = new Object[1];
        objectArray[0] = a4;
        a2.field_177945_a.func_152842_a(String.format("stopCallback got failure: %s", objectArray));
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void getGameNameListCallback(ErrorCode a, GameInfoList a2) {
        BroadcastController$1 a3;
        if (ErrorCode.failed((ErrorCode)a)) {
            String a4 = ErrorCode.getString((ErrorCode)a);
            Object[] objectArray = new Object[1];
            objectArray[0] = a4;
            a3.field_177945_a.func_152842_a(String.format("GameNameListCallback got failure: %s", objectArray));
        }
        try {
            if (a3.field_177945_a.broadcastListener == null) return;
            a3.field_177945_a.broadcastListener.func_152898_a(a, a2 == null ? new GameInfo[]{} : a2.list);
            return;
        }
        catch (Exception a5) {
            a3.field_177945_a.func_152842_a(a5.toString());
        }
    }

    public void sendStartSpanMetaDataCallback(ErrorCode a) {
        if (ErrorCode.failed((ErrorCode)a)) {
            BroadcastController$1 a2;
            String a3 = ErrorCode.getString((ErrorCode)a);
            Object[] objectArray = new Object[1];
            objectArray[0] = a3;
            a2.field_177945_a.func_152842_a(String.format("sendStartSpanMetaDataCallback got failure: %s", objectArray));
        }
    }

    /*
     * WARNING - void declaration
     */
    public void getArchivingStateCallback(ErrorCode errorCode, ArchivingState archivingState) {
        void a;
        a.field_177945_a.field_152889_y = a;
        if (ErrorCode.failed((ErrorCode)errorCode)) {
            // empty if block
        }
    }

    public void getStreamInfoCallback(ErrorCode a, StreamInfo a2) {
        block4: {
            BroadcastController$1 a3;
            if (ErrorCode.succeeded((ErrorCode)a)) {
                a3.field_177945_a.streamInfo = a2;
                try {
                    if (a3.field_177945_a.broadcastListener != null) {
                        a3.field_177945_a.broadcastListener.func_152894_a(a2);
                        return;
                    }
                    break block4;
                }
                catch (Exception a4) {
                    a3.field_177945_a.func_152842_a(a4.toString());
                    return;
                }
            }
            String a5 = ErrorCode.getString((ErrorCode)a);
            Object[] objectArray = new Object[1];
            objectArray[0] = a5;
            a3.field_177945_a.func_152832_e(String.format("StreamInfoDoneCallback got failure: %s", objectArray));
        }
    }

    public void getIngestServersCallback(ErrorCode a, IngestList a2) {
        block4: {
            BroadcastController$1 a3;
            if (ErrorCode.succeeded((ErrorCode)a)) {
                BroadcastController$1 broadcastController$1 = a3;
                broadcastController$1.field_177945_a.ingestList = a2;
                BroadcastController$1 broadcastController$12 = a3;
                broadcastController$1.field_177945_a.field_152884_t = broadcastController$12.field_177945_a.ingestList.getDefaultServer();
                broadcastController$12.field_177945_a.func_152827_a(BroadcastController$BroadcastState.ReadyToBroadcast);
                try {
                    if (a3.field_177945_a.broadcastListener != null) {
                        a3.field_177945_a.broadcastListener.func_152896_a(a2);
                        return;
                    }
                    break block4;
                }
                catch (Exception a4) {
                    a3.field_177945_a.func_152842_a(a4.toString());
                    return;
                }
            }
            String a5 = ErrorCode.getString((ErrorCode)a);
            Object[] objectArray = new Object[1];
            objectArray[0] = a5;
            a3.field_177945_a.func_152842_a(String.format("IngestListCallback got failure: %s", objectArray));
            a3.field_177945_a.func_152827_a(BroadcastController$BroadcastState.Paused);
        }
    }

    /*
     * Unable to fully structure code
     */
    public void requestAuthTokenCallback(ErrorCode a, AuthToken a) {
        block3: {
            if (!ErrorCode.succeeded((ErrorCode)a)) break block3;
            v0 = a;
            v1 = v0;
            v0.field_177945_a.authenticationToken = a;
            v0.field_177945_a.func_152827_a(BroadcastController$BroadcastState.FindingIngestServer);
            ** GOTO lbl22
        }
        a.field_177945_a.authenticationToken.data = "";
        a.field_177945_a.func_152827_a(BroadcastController$BroadcastState.Uninitialized);
        a = ErrorCode.getString((ErrorCode)a);
        v2 = new Object[1];
        v2[0] = a;
        a.field_177945_a.func_152842_a(String.format("RequestAuthTokenDoneCallback got failure: %s", v2));
        try {
            v1 = a;
lbl22:
            // 2 sources

            if (v1.field_177945_a.broadcastListener != null) {
                a.field_177945_a.broadcastListener.func_152900_a(a, a);
                return;
            }
        }
        catch (Exception a) {
            a.field_177945_a.func_152842_a(a.toString());
        }
    }

    public void sendEndSpanMetaDataCallback(ErrorCode a) {
        if (ErrorCode.failed((ErrorCode)a)) {
            BroadcastController$1 a2;
            String a3 = ErrorCode.getString((ErrorCode)a);
            Object[] objectArray = new Object[1];
            objectArray[0] = a3;
            a2.field_177945_a.func_152842_a(String.format("sendEndSpanMetaDataCallback got failure: %s", objectArray));
        }
    }

    public BroadcastController$1(BroadcastController a) {
        BroadcastController$1 a2;
        a2.field_177945_a = a;
    }

    public void setStreamInfoCallback(ErrorCode a) {
        if (ErrorCode.failed((ErrorCode)a)) {
            BroadcastController$1 a2;
            String a3 = ErrorCode.getString((ErrorCode)a);
            Object[] objectArray = new Object[1];
            objectArray[0] = a3;
            a2.field_177945_a.func_152832_e(String.format("SetStreamInfoCallback got failure: %s", objectArray));
        }
    }
}

