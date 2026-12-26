/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  tv.twitch.AuthToken
 *  tv.twitch.ErrorCode
 *  tv.twitch.broadcast.ArchivingState
 *  tv.twitch.broadcast.ChannelInfo
 *  tv.twitch.broadcast.GameInfoList
 *  tv.twitch.broadcast.IStreamCallbacks
 *  tv.twitch.broadcast.IngestList
 *  tv.twitch.broadcast.StreamInfo
 *  tv.twitch.broadcast.UserInfo
 */
package net.minecraft.client.stream;

import net.minecraft.client.stream.IngestServerTester;
import net.minecraft.client.stream.IngestServerTester$IngestTestState;
import tv.twitch.AuthToken;
import tv.twitch.ErrorCode;
import tv.twitch.broadcast.ArchivingState;
import tv.twitch.broadcast.ChannelInfo;
import tv.twitch.broadcast.GameInfoList;
import tv.twitch.broadcast.IStreamCallbacks;
import tv.twitch.broadcast.IngestList;
import tv.twitch.broadcast.StreamInfo;
import tv.twitch.broadcast.UserInfo;

public class IngestServerTester$1
implements IStreamCallbacks {
    public final IngestServerTester field_176010_a;

    public void stopCallback(ErrorCode a) {
        IngestServerTester$1 a2;
        if (ErrorCode.failed((ErrorCode)a)) {
            System.out.println(new StringBuilder().insert(0, "IngestTester.stopCallback failed to stop - ").append(a2.field_176010_a.field_153059_q.serverName).append(": ").append(a.toString()).toString());
        }
        IngestServerTester$1 ingestServerTester$1 = a2;
        ingestServerTester$1.field_176010_a.field_176007_z = false;
        ingestServerTester$1.field_176010_a.field_176009_x = false;
        ingestServerTester$1.field_176010_a.func_153034_a(IngestServerTester$IngestTestState.Failed);
        ingestServerTester$1.field_176010_a.field_153059_q = null;
        if (ingestServerTester$1.field_176010_a.field_153056_n) {
            a2.field_176010_a.func_153034_a(IngestServerTester$IngestTestState.Cancelling);
        }
    }

    public void sendStartSpanMetaDataCallback(ErrorCode a) {
    }

    public void runCommercialCallback(ErrorCode a) {
    }

    public void loginCallback(ErrorCode a, ChannelInfo a2) {
    }

    public void getIngestServersCallback(ErrorCode a, IngestList a2) {
    }

    public void bufferUnlockCallback(long a) {
    }

    public IngestServerTester$1(IngestServerTester a) {
        IngestServerTester$1 a2;
        a2.field_176010_a = a;
    }

    public void requestAuthTokenCallback(ErrorCode a, AuthToken a2) {
    }

    public void getGameNameListCallback(ErrorCode a, GameInfoList a2) {
    }

    public void getStreamInfoCallback(ErrorCode a, StreamInfo a2) {
    }

    public void sendEndSpanMetaDataCallback(ErrorCode a) {
    }

    public void getUserInfoCallback(ErrorCode a, UserInfo a2) {
    }

    public void startCallback(ErrorCode errorCode) {
        IngestServerTester$1 a;
        a.field_176010_a.field_153060_r = false;
        if (ErrorCode.succeeded((ErrorCode)errorCode)) {
            a.field_176010_a.field_176009_x = true;
            a.field_176010_a.field_153050_h = System.currentTimeMillis();
            a.field_176010_a.func_153034_a(IngestServerTester$IngestTestState.DoneTestingServer);
            return;
        }
        a.field_176010_a.field_153061_s = false;
        a.field_176010_a.func_153034_a(IngestServerTester$IngestTestState.Failed);
    }

    public void sendActionMetaDataCallback(ErrorCode a) {
    }

    public void getArchivingStateCallback(ErrorCode a, ArchivingState a2) {
    }

    public void setStreamInfoCallback(ErrorCode a) {
    }
}

