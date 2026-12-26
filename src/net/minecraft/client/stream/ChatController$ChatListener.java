/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  tv.twitch.ErrorCode
 *  tv.twitch.chat.ChatRawMessage
 *  tv.twitch.chat.ChatTokenizedMessage
 *  tv.twitch.chat.ChatUserInfo
 */
package net.minecraft.client.stream;

import net.minecraft.client.stream.ChatController$ChatState;
import tv.twitch.ErrorCode;
import tv.twitch.chat.ChatRawMessage;
import tv.twitch.chat.ChatTokenizedMessage;
import tv.twitch.chat.ChatUserInfo;

public interface ChatController$ChatListener {
    public void func_180606_a(String var1);

    public void func_176018_a(String var1, ChatUserInfo[] var2, ChatUserInfo[] var3, ChatUserInfo[] var4);

    public void func_176023_d(ErrorCode var1);

    public void func_180607_b(String var1);

    public void func_176016_c(String var1);

    public void func_176020_d(String var1);

    public void func_176022_e(ErrorCode var1);

    public void func_176017_a(ChatController.ChatState var1);

    public void func_176025_a(String var1, ChatTokenizedMessage[] var2);

    public void func_180605_a(String var1, ChatRawMessage[] var2);

    public void func_176021_d();

    public void func_176019_a(String var1, String var2);

    public void func_176024_e();
}

