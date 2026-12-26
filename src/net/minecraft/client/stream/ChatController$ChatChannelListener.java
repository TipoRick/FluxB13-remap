/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  tv.twitch.ErrorCode
 *  tv.twitch.chat.ChatBadgeData
 *  tv.twitch.chat.ChatChannelInfo
 *  tv.twitch.chat.ChatEvent
 *  tv.twitch.chat.ChatRawMessage
 *  tv.twitch.chat.ChatTokenizedMessage
 *  tv.twitch.chat.ChatUserInfo
 *  tv.twitch.chat.IChatChannelListener
 */
package net.minecraft.client.stream;

import com.google.common.collect.Lists;
import java.util.LinkedList;
import java.util.List;
import net.minecraft.client.stream.ChatController;
import net.minecraft.client.stream.ChatController$EnumChannelState;
import net.minecraft.client.stream.ChatController$EnumEmoticonMode;
import tv.twitch.ErrorCode;
import tv.twitch.chat.ChatBadgeData;
import tv.twitch.chat.ChatChannelInfo;
import tv.twitch.chat.ChatEvent;
import tv.twitch.chat.ChatRawMessage;
import tv.twitch.chat.ChatTokenizedMessage;
import tv.twitch.chat.ChatUserInfo;
import tv.twitch.chat.IChatChannelListener;

public class ChatController$ChatChannelListener
implements IChatChannelListener {
    public LinkedList field_176045_e;
    public LinkedList field_176042_f;
    public ChatController$EnumChannelState field_176047_c;
    public List field_176044_d;
    public ChatBadgeData field_176043_g;
    public boolean field_176046_b;
    public String field_176048_a;
    public final ChatController field_176049_h;

    /*
     * WARNING - void declaration
     */
    public ChatController$ChatChannelListener(ChatController chatController, String string) {
        void a;
        ChatController$ChatChannelListener a2;
        ChatController$ChatChannelListener chatController$ChatChannelListener = a2;
        ChatController$ChatChannelListener chatController$ChatChannelListener2 = a2;
        ChatController$ChatChannelListener chatController$ChatChannelListener3 = a2;
        a2.field_176049_h = a;
        chatController$ChatChannelListener3.field_176048_a = null;
        chatController$ChatChannelListener2.field_176046_b = false;
        chatController$ChatChannelListener3.field_176047_c = ChatController$EnumChannelState.Disconnected;
        chatController$ChatChannelListener2.field_176044_d = Lists.newArrayList();
        ChatController$ChatChannelListener chatController$ChatChannelListener4 = a2;
        chatController$ChatChannelListener2.field_176045_e = new LinkedList();
        ChatController$ChatChannelListener chatController$ChatChannelListener5 = a2;
        chatController$ChatChannelListener2.field_176042_f = new LinkedList();
        chatController$ChatChannelListener.field_176043_g = null;
        chatController$ChatChannelListener.field_176048_a = string;
    }

    private void func_176041_h() {
        ChatController$ChatChannelListener a;
        if (a.field_176047_c != ChatController$EnumChannelState.Disconnecting) {
            ChatController$ChatChannelListener chatController$ChatChannelListener = a;
            chatController$ChatChannelListener.func_176035_a(ChatController$EnumChannelState.Disconnecting);
            chatController$ChatChannelListener.func_176031_c(chatController$ChatChannelListener.field_176048_a);
            chatController$ChatChannelListener.func_176039_i();
        }
    }

    /*
     * Unable to fully structure code
     */
    public void func_176032_a(String a) {
        block7: {
            if (a.field_176049_h.field_175995_l != ChatController$EnumEmoticonMode.TextureAtlas) break block7;
            v0 = a;
            v1 = v0;
            v0.field_176045_e.clear();
            v0.field_176042_f.clear();
            ** GOTO lbl24
        }
        if (a.field_176045_e.size() > 0) {
            a = a.field_176045_e.listIterator();
            while (a.hasNext()) {
                a = (ChatRawMessage)a.next();
                if (!a.userName.equals(a)) continue;
                a.remove();
            }
        }
        if (a.field_176042_f.size() > 0) {
            a = a.field_176042_f.listIterator();
            while (a.hasNext()) {
                a = (ChatTokenizedMessage)a.next();
                if (!a.displayName.equals(a)) continue;
                a.remove();
            }
        }
        try {
            v1 = a;
lbl24:
            // 2 sources

            if (v1.field_176049_h.field_153003_a != null) {
                a.field_176049_h.field_153003_a.func_176019_a(a.field_176048_a, a);
                return;
            }
        }
        catch (Exception a) {
            a.field_176049_h.func_152984_a(a.toString());
        }
    }

    public void chatChannelRawMessageCallback(String a, ChatRawMessage[] a2) {
        ChatController$ChatChannelListener a3;
        int a4;
        int n = a4 = 0;
        while (n < a2.length) {
            a3.field_176045_e.addLast(a2[a4++]);
            n = a4;
        }
        try {
            if (a3.field_176049_h.field_153003_a != null) {
                a3.field_176049_h.field_153003_a.func_180605_a(a3.field_176048_a, a2);
            }
        }
        catch (Exception a22) {
            a3.field_176049_h.func_152984_a(a22.toString());
        }
        ChatController$ChatChannelListener chatController$ChatChannelListener = a3;
        while (chatController$ChatChannelListener.field_176045_e.size() > a3.field_176049_h.field_175994_o) {
            ChatController$ChatChannelListener chatController$ChatChannelListener2 = a3;
            chatController$ChatChannelListener = chatController$ChatChannelListener2;
            chatController$ChatChannelListener2.field_176045_e.removeFirst();
        }
    }

    public void chatBadgeDataDownloadCallback(String a, ErrorCode a2) {
        if (ErrorCode.succeeded((ErrorCode)a2)) {
            ChatController$ChatChannelListener a3;
            a3.func_176033_j();
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    public void chatChannelMembershipCallback(String a, ChatEvent a2, ChatChannelInfo a3) {
        switch (a2) {
            case TTV_CHAT_JOINED_CHANNEL: {
                ChatController$ChatChannelListener a4;
                a4.func_176035_a(ChatController$EnumChannelState.Created);
                a4.func_176036_d(a);
                return;
            }
            case TTV_CHAT_LEFT_CHANNEL: {
                ChatController$ChatChannelListener a4;
                a4.func_176041_h();
                return;
            }
        }
    }

    public void chatStatusCallback(String a, ErrorCode a2) {
        if (!ErrorCode.succeeded((ErrorCode)a2)) {
            ChatController$ChatChannelListener a3;
            a3.field_176049_h.field_175998_i.remove(a);
            a3.func_176041_h();
        }
    }

    public void chatChannelUserChangeCallback(String a, ChatUserInfo[] a2, ChatUserInfo[] a3, ChatUserInfo[] a4) {
        int a5;
        ChatController$ChatChannelListener a6;
        int a7;
        int n = a7 = 0;
        while (n < a3.length) {
            a5 = a6.field_176044_d.indexOf(a3[a7]);
            if (a5 >= 0) {
                a6.field_176044_d.remove(a5);
            }
            n = ++a7;
        }
        int n2 = a7 = 0;
        while (n2 < a4.length) {
            a5 = a6.field_176044_d.indexOf(a4[a7]);
            if (a5 >= 0) {
                a6.field_176044_d.remove(a5);
            }
            a6.field_176044_d.add(a4[a7++]);
            n2 = a7;
        }
        int n3 = a7 = 0;
        while (n3 < a2.length) {
            a6.field_176044_d.add(a2[a7++]);
            n3 = a7;
        }
        try {
            if (a6.field_176049_h.field_153003_a != null) {
                a6.field_176049_h.field_153003_a.func_176018_a(a6.field_176048_a, a2, a3, a4);
                return;
            }
        }
        catch (Exception a22) {
            a6.field_176049_h.func_152984_a(a22.toString());
        }
    }

    public void chatClearCallback(String a, String a2) {
        ChatController$ChatChannelListener a3;
        a3.func_176032_a(a2);
    }

    public ChatController$EnumChannelState func_176040_a() {
        ChatController$ChatChannelListener a;
        return a.field_176047_c;
    }

    public void func_176039_i() {
        block5: {
            ChatController$ChatChannelListener a;
            if (a.field_176043_g != null) {
                ErrorCode a2 = a.field_176049_h.field_153008_f.clearBadgeData(a.field_176048_a);
                if (ErrorCode.succeeded((ErrorCode)a2)) {
                    a.field_176043_g = null;
                    try {
                        if (a.field_176049_h.field_153003_a != null) {
                            a.field_176049_h.field_153003_a.func_176020_d(a.field_176048_a);
                            return;
                        }
                        break block5;
                    }
                    catch (Exception a3) {
                        a.field_176049_h.func_152984_a(a3.toString());
                        return;
                    }
                }
                a.field_176049_h.func_152984_a(new StringBuilder().insert(0, "Error releasing badge data: ").append(ErrorCode.getString((ErrorCode)a2)).toString());
            }
        }
    }

    public boolean func_176037_b(String a) {
        ChatController$ChatChannelListener a2;
        if (a2.field_176047_c != ChatController$EnumChannelState.Created) {
            return false;
        }
        ErrorCode a3 = a2.field_176049_h.field_153008_f.sendMessage(a2.field_176048_a, a);
        if (ErrorCode.failed((ErrorCode)a3)) {
            String a4 = ErrorCode.getString((ErrorCode)a3);
            Object[] objectArray = new Object[1];
            objectArray[0] = a4;
            a2.field_176049_h.func_152984_a(String.format("Error sending chat message: %s", objectArray));
            return false;
        }
        return true;
    }

    public void func_176031_c(String a) {
        ChatController$ChatChannelListener a2;
        try {
            if (a2.field_176049_h.field_153003_a != null) {
                a2.field_176049_h.field_153003_a.func_180606_a(a);
                return;
            }
        }
        catch (Exception a3) {
            a2.field_176049_h.func_152984_a(a3.toString());
        }
    }

    public void func_176035_a(ChatController$EnumChannelState a) {
        ChatController$ChatChannelListener a2;
        if (a != a2.field_176047_c) {
            a2.field_176047_c = a;
        }
    }

    public void func_176033_j() {
        block5: {
            ChatController$ChatChannelListener a;
            if (a.field_176043_g == null) {
                a.field_176043_g = new ChatBadgeData();
                ChatController$ChatChannelListener chatController$ChatChannelListener = a;
                ErrorCode a2 = a.field_176049_h.field_153008_f.getBadgeData(chatController$ChatChannelListener.field_176048_a, chatController$ChatChannelListener.field_176043_g);
                if (ErrorCode.succeeded((ErrorCode)a2)) {
                    try {
                        if (a.field_176049_h.field_153003_a != null) {
                            a.field_176049_h.field_153003_a.func_176016_c(a.field_176048_a);
                            return;
                        }
                        break block5;
                    }
                    catch (Exception a3) {
                        a.field_176049_h.func_152984_a(a3.toString());
                        return;
                    }
                }
                a.field_176049_h.func_152984_a(new StringBuilder().insert(0, "Error preparing badge data: ").append(ErrorCode.getString((ErrorCode)a2)).toString());
            }
        }
    }

    public boolean func_176038_a(boolean a) {
        ErrorCode errorCode;
        ChatController$ChatChannelListener a2;
        a2.field_176046_b = a;
        ErrorCode a3 = ErrorCode.TTV_EC_SUCCESS;
        if (a) {
            errorCode = a3 = a2.field_176049_h.field_153008_f.connectAnonymous(a2.field_176048_a, (IChatChannelListener)a2);
        } else {
            ChatController$ChatChannelListener chatController$ChatChannelListener = a2;
            errorCode = a3 = a2.field_176049_h.field_153008_f.connect(chatController$ChatChannelListener.field_176048_a, chatController$ChatChannelListener.field_176049_h.field_153007_e, a2.field_176049_h.field_153012_j.data, (IChatChannelListener)a2);
        }
        if (ErrorCode.failed((ErrorCode)errorCode)) {
            String a4 = ErrorCode.getString((ErrorCode)a3);
            Object[] objectArray = new Object[1];
            objectArray[0] = a4;
            a2.field_176049_h.func_152984_a(String.format("Error connecting: %s", objectArray));
            ChatController$ChatChannelListener chatController$ChatChannelListener = a2;
            chatController$ChatChannelListener.func_176031_c(chatController$ChatChannelListener.field_176048_a);
            return false;
        }
        ChatController$ChatChannelListener chatController$ChatChannelListener = a2;
        chatController$ChatChannelListener.func_176035_a(ChatController$EnumChannelState.Connecting);
        chatController$ChatChannelListener.func_176030_k();
        return true;
    }

    public void chatChannelTokenizedMessageCallback(String a, ChatTokenizedMessage[] a2) {
        ChatController$ChatChannelListener a3;
        int a4;
        int n = a4 = 0;
        while (n < a2.length) {
            a3.field_176042_f.addLast(a2[a4++]);
            n = a4;
        }
        try {
            if (a3.field_176049_h.field_153003_a != null) {
                a3.field_176049_h.field_153003_a.func_176025_a(a3.field_176048_a, a2);
            }
        }
        catch (Exception a22) {
            a3.field_176049_h.func_152984_a(a22.toString());
        }
        ChatController$ChatChannelListener chatController$ChatChannelListener = a3;
        while (chatController$ChatChannelListener.field_176042_f.size() > a3.field_176049_h.field_175994_o) {
            ChatController$ChatChannelListener chatController$ChatChannelListener2 = a3;
            chatController$ChatChannelListener = chatController$ChatChannelListener2;
            chatController$ChatChannelListener2.field_176042_f.removeFirst();
        }
    }

    public void func_176036_d(String a) {
        ChatController$ChatChannelListener a2;
        try {
            if (a2.field_176049_h.field_153003_a != null) {
                a2.field_176049_h.field_153003_a.func_180607_b(a);
                return;
            }
        }
        catch (Exception a3) {
            a2.field_176049_h.func_152984_a(a3.toString());
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    public boolean func_176034_g() {
        ChatController$ChatChannelListener a;
        switch (a.field_176047_c) {
            case Created: 
            case Connecting: {
                ErrorCode a2 = a.field_176049_h.field_153008_f.disconnect(a.field_176048_a);
                if (ErrorCode.failed((ErrorCode)a2)) {
                    String a3 = ErrorCode.getString((ErrorCode)a2);
                    Object[] objectArray = new Object[1];
                    objectArray[0] = a3;
                    a.field_176049_h.func_152984_a(String.format("Error disconnecting: %s", objectArray));
                    return false;
                }
                a.func_176035_a(ChatController$EnumChannelState.Connected);
                return true;
            }
        }
        return false;
    }

    public void func_176030_k() {
        ErrorCode a;
        ChatController$ChatChannelListener a2;
        if (a2.field_176049_h.field_175995_l != ChatController$EnumEmoticonMode.TextureAtlas && a2.field_176043_g == null && ErrorCode.failed((ErrorCode)(a = a2.field_176049_h.field_153008_f.downloadBadgeData(a2.field_176048_a)))) {
            String a3 = ErrorCode.getString((ErrorCode)a);
            Object[] objectArray = new Object[1];
            objectArray[0] = a3;
            a2.field_176049_h.func_152984_a(String.format("Error trying to download badge data: %s", objectArray));
        }
    }
}

