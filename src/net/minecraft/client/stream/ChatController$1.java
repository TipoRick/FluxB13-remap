/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  tv.twitch.ErrorCode
 *  tv.twitch.chat.IChatAPIListener
 */
package net.minecraft.client.stream;

import net.minecraft.client.stream.ChatController;
import net.minecraft.client.stream.ChatController$ChatState;
import tv.twitch.ErrorCode;
import tv.twitch.chat.IChatAPIListener;

public class ChatController$1
implements IChatAPIListener {
    public final ChatController field_176000_a;

    /*
     * Unable to fully structure code
     */
    public void chatInitializationCallback(ErrorCode a) {
        block3: {
            if (!ErrorCode.succeeded((ErrorCode)a)) break block3;
            v0 = a;
            a.field_176000_a.field_153008_f.setMessageFlushInterval(a.field_176000_a.field_153015_m);
            v1 = v0;
            a.field_176000_a.field_153008_f.setUserChangeEventInterval(v0.field_176000_a.field_175993_n);
            v2 = a;
            v2.field_176000_a.func_152997_n();
            v2.field_176000_a.func_175985_a(ChatController$ChatState.ShuttingDown);
            ** GOTO lbl16
        }
        a.field_176000_a.func_175985_a(ChatController$ChatState.Uninitialized);
        try {
            v1 = a;
lbl16:
            // 2 sources

            if (v1.field_176000_a.field_153003_a != null) {
                a.field_176000_a.field_153003_a.func_176023_d(a);
                return;
            }
        }
        catch (Exception a) {
            a.field_176000_a.func_152984_a(a.toString());
        }
    }

    public void chatEmoticonDataDownloadCallback(ErrorCode a) {
        if (ErrorCode.succeeded((ErrorCode)a)) {
            ChatController$1 a2;
            a2.field_176000_a.func_175988_p();
        }
    }

    public ChatController$1(ChatController a) {
        ChatController$1 a2;
        a2.field_176000_a = a;
    }

    /*
     * Unable to fully structure code
     */
    public void chatShutdownCallback(ErrorCode a) {
        block4: {
            if (!ErrorCode.succeeded((ErrorCode)a)) break block4;
            a = a.field_176000_a.field_175992_e.shutdown();
            if (ErrorCode.failed((ErrorCode)a)) {
                a = ErrorCode.getString((ErrorCode)a);
                v0 = new Object[1];
                v0[0] = a;
                a.field_176000_a.func_152984_a(String.format("Error shutting down the Twitch sdk: %s", v0));
            }
            v1 = a;
            v2 = v1;
            v1.field_176000_a.func_175985_a(ChatController$ChatState.Uninitialized);
            ** GOTO lbl32
        }
        v3 = a;
        v3.field_176000_a.func_175985_a(ChatController$ChatState.ShuttingDown);
        v4 = new Object[1];
        v4[0] = a;
        v3.field_176000_a.func_152984_a(String.format("Error shutting down Twith chat: %s", v4));
        try {
            v2 = a;
lbl32:
            // 2 sources

            if (v2.field_176000_a.field_153003_a != null) {
                a.field_176000_a.field_153003_a.func_176022_e(a);
                return;
            }
        }
        catch (Exception a) {
            a.field_176000_a.func_152984_a(a.toString());
        }
    }
}

