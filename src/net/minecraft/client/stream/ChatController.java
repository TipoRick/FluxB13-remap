/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  tv.twitch.AuthToken
 *  tv.twitch.Core
 *  tv.twitch.CoreAPI
 *  tv.twitch.ErrorCode
 *  tv.twitch.StandardCoreAPI
 *  tv.twitch.chat.Chat
 *  tv.twitch.chat.ChatAPI
 *  tv.twitch.chat.ChatEmoticonData
 *  tv.twitch.chat.ChatTokenizationOption
 *  tv.twitch.chat.IChatAPIListener
 *  tv.twitch.chat.StandardChatAPI
 */
package net.minecraft.client.stream;

import java.util.HashMap;
import java.util.HashSet;
import net.minecraft.client.stream.ChatController$1;
import net.minecraft.client.stream.ChatController$ChatChannelListener;
import net.minecraft.client.stream.ChatController$ChatListener;
import net.minecraft.client.stream.ChatController$ChatState;
import net.minecraft.client.stream.ChatController$EnumChannelState;
import net.minecraft.client.stream.ChatController$EnumEmoticonMode;
import net.minecraft.client.stream.TwitchStream;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import tv.twitch.AuthToken;
import tv.twitch.Core;
import tv.twitch.CoreAPI;
import tv.twitch.ErrorCode;
import tv.twitch.StandardCoreAPI;
import tv.twitch.chat.Chat;
import tv.twitch.chat.ChatAPI;
import tv.twitch.chat.ChatEmoticonData;
import tv.twitch.chat.ChatTokenizationOption;
import tv.twitch.chat.IChatAPIListener;
import tv.twitch.chat.StandardChatAPI;

public class ChatController {
    public int field_153015_m;
    public String field_153004_b;
    public ChatController$ChatState field_153011_i;
    public ChatController$EnumEmoticonMode field_175997_k;
    public String field_153006_d;
    public int field_175993_n;
    public ChatEmoticonData field_175996_m;
    public ChatController$ChatListener field_153003_a;
    public String field_153007_e;
    private static final Logger LOGGER;
    public int field_175994_o;
    public IChatAPIListener field_175999_p;
    public ChatController$EnumEmoticonMode field_175995_l;
    public HashMap field_175998_i;
    public Chat field_153008_f;
    public AuthToken field_153012_j;
    public Core field_175992_e;

    public void func_152994_a(AuthToken a) {
        a.field_153012_j = a;
    }

    public ChatController$ChatState func_153000_j() {
        ChatController a;
        return a.field_153011_i;
    }

    public void func_175985_a(ChatController$ChatState a) {
        ChatController a2;
        if (a != a2.field_153011_i) {
            a2.field_153011_i = a;
            try {
                if (a2.field_153003_a != null) {
                    a2.field_153003_a.func_176017_a(a);
                    return;
                }
            }
            catch (Exception a3) {
                a2.func_152984_a(a3.toString());
            }
        }
    }

    public static ChatController() {
        LOGGER = LogManager.getLogger();
    }

    public boolean func_175990_d(String a) {
        ChatController a2;
        return a2.func_175987_a(a, false);
    }

    public boolean func_175984_n() {
        ChatController a;
        if (a.field_153011_i != ChatController$ChatState.ShuttingDown) {
            return false;
        }
        ErrorCode a2 = a.field_153008_f.shutdown();
        if (ErrorCode.failed((ErrorCode)a2)) {
            String a3 = ErrorCode.getString((ErrorCode)a2);
            Object[] objectArray = new Object[1];
            objectArray[0] = a3;
            a.func_152984_a(String.format("Error shutting down chat: %s", objectArray));
            return false;
        }
        ChatController chatController = a;
        chatController.func_152988_s();
        chatController.func_175985_a(ChatController$ChatState.Initializing);
        return true;
    }

    /*
     * Enabled aggressive block sorting
     */
    public boolean func_152993_m() {
        ChatController chatController;
        ChatController a;
        if (a.field_153011_i != ChatController$ChatState.Uninitialized) {
            return false;
        }
        ChatController chatController2 = a;
        chatController2.func_175985_a(ChatController$ChatState.Initialized);
        ErrorCode a2 = chatController2.field_175992_e.initialize(a.field_153004_b, (String)null);
        if (ErrorCode.failed((ErrorCode)a2)) {
            ChatController chatController3 = a;
            chatController3.func_175985_a(ChatController$ChatState.Uninitialized);
            String a3 = ErrorCode.getString((ErrorCode)a2);
            Object[] objectArray = new Object[1];
            objectArray[0] = a3;
            chatController3.func_152984_a(String.format("Error initializing Twitch sdk: %s", objectArray));
            return false;
        }
        a.field_175995_l = a.field_175997_k;
        HashSet<ChatTokenizationOption> a4 = new HashSet<ChatTokenizationOption>();
        switch (a.field_175997_k) {
            case TextureAtlas: {
                a4.add(ChatTokenizationOption.TTV_CHAT_TOKENIZATION_OPTION_NONE);
                chatController = a;
                break;
            }
            case None: {
                a4.add(ChatTokenizationOption.TTV_CHAT_TOKENIZATION_OPTION_EMOTICON_URLS);
                chatController = a;
                break;
            }
            case Url: {
                a4.add(ChatTokenizationOption.TTV_CHAT_TOKENIZATION_OPTION_EMOTICON_TEXTURES);
            }
            default: {
                chatController = a;
            }
        }
        a2 = chatController.field_153008_f.initialize(a4, a.field_175999_p);
        if (ErrorCode.failed((ErrorCode)a2)) {
            ChatController chatController4 = a;
            a.field_175992_e.shutdown();
            chatController4.func_175985_a(ChatController$ChatState.Uninitialized);
            String a5 = ErrorCode.getString((ErrorCode)a2);
            Object[] objectArray = new Object[1];
            objectArray[0] = a5;
            chatController4.func_152984_a(String.format("Error initializing Twitch chat: %s", objectArray));
            return false;
        }
        a.func_175985_a(ChatController$ChatState.ShuttingDown);
        return true;
    }

    public boolean func_152986_d(String a) {
        ChatController a2;
        if (!a2.field_175998_i.containsKey(a)) {
            return false;
        }
        if (((ChatController$ChatChannelListener)a2.field_175998_i.get(a)).func_176040_a() == ChatController$EnumChannelState.Created) {
            return true;
        }
        return false;
    }

    public ChatController$EnumChannelState func_175989_e(String a) {
        ChatController a2;
        if (!a2.field_175998_i.containsKey(a)) {
            return ChatController$EnumChannelState.Disconnecting;
        }
        return ((ChatController$ChatChannelListener)a2.field_175998_i.get(a)).func_176040_a();
    }

    public void func_175988_p() {
        block5: {
            ChatController a;
            if (a.field_175996_m == null) {
                a.field_175996_m = new ChatEmoticonData();
                ErrorCode a2 = a.field_153008_f.getEmoticonData(a.field_175996_m);
                if (ErrorCode.succeeded((ErrorCode)a2)) {
                    try {
                        if (a.field_153003_a != null) {
                            a.field_153003_a.func_176024_e();
                            return;
                        }
                        break block5;
                    }
                    catch (Exception a3) {
                        a.func_152984_a(a3.toString());
                        return;
                    }
                }
                a.func_152984_a(new StringBuilder().insert(0, "Error preparing emoticon data: ").append(ErrorCode.getString((ErrorCode)a2)).toString());
            }
        }
    }

    public void func_152984_a(String a) {
        Object[] objectArray = new Object[1];
        objectArray[0] = a;
        LOGGER.error(TwitchStream.STREAM_MARKER, "[Chat controller] {}", objectArray);
    }

    public void func_152997_n() {
        ErrorCode a;
        ChatController a2;
        if (a2.field_175995_l != ChatController$EnumEmoticonMode.TextureAtlas && a2.field_175996_m == null && ErrorCode.failed((ErrorCode)(a = a2.field_153008_f.downloadEmoticonData()))) {
            String a3 = ErrorCode.getString((ErrorCode)a);
            Object[] objectArray = new Object[1];
            objectArray[0] = a3;
            a2.func_152984_a(String.format("Error trying to download emoticon data: %s", objectArray));
        }
    }

    public boolean func_175991_l(String a) {
        ChatController a2;
        if (a2.field_153011_i != ChatController$ChatState.ShuttingDown) {
            return false;
        }
        if (!a2.field_175998_i.containsKey(a)) {
            a2.func_152984_a("Not in channel: " + a);
            return false;
        }
        return ((ChatController$ChatChannelListener)a2.field_175998_i.get(a)).func_176034_g();
    }

    public boolean func_175986_a(String a, String a2) {
        ChatController a3;
        if (a3.field_153011_i != ChatController$ChatState.ShuttingDown) {
            return false;
        }
        if (!a3.field_175998_i.containsKey(a)) {
            a3.func_152984_a("Not in channel: " + a);
            return false;
        }
        return ((ChatController$ChatChannelListener)a3.field_175998_i.get(a)).func_176037_b(a2);
    }

    public void func_152998_c(String a) {
        a.field_153007_e = a;
    }

    /*
     * WARNING - void declaration
     */
    public boolean func_175987_a(String a, boolean a2) {
        ChatController a3;
        if (a3.field_153011_i != ChatController$ChatState.ShuttingDown) {
            return false;
        }
        if (a3.field_175998_i.containsKey(a)) {
            a3.func_152984_a("Already in channel: " + a);
            return false;
        }
        if (a != null && !a.equals("")) {
            void a4;
            ChatController$ChatChannelListener a5 = new ChatController$ChatChannelListener(a3, a);
            a3.field_175998_i.put(a, a5);
            boolean bl = a5.func_176038_a(a2);
            if (a4 == false) {
                a3.field_175998_i.remove(a);
            }
            return (boolean)a4;
        }
        return false;
    }

    public void func_152990_a(ChatController$ChatListener a) {
        a.field_153003_a = a;
    }

    public void func_153001_r() {
        ChatController a;
        if (a.func_153000_j() != ChatController$ChatState.Uninitialized) {
            ChatController chatController = a;
            chatController.func_175984_n();
            if (chatController.func_153000_j() == ChatController$ChatState.Initializing) {
                ChatController chatController2 = a;
                while (chatController2.func_153000_j() != ChatController$ChatState.Uninitialized) {
                    try {
                        Thread.sleep(200L);
                        a.<clinit>();
                        chatController2 = a;
                    }
                    catch (InterruptedException interruptedException) {
                        chatController2 = a;
                    }
                }
            }
        }
    }

    public void func_152988_s() {
        block5: {
            ChatController a;
            if (a.field_175996_m != null) {
                ErrorCode a2 = a.field_153008_f.clearEmoticonData();
                if (ErrorCode.succeeded((ErrorCode)a2)) {
                    a.field_175996_m = null;
                    try {
                        if (a.field_153003_a != null) {
                            a.field_153003_a.func_176021_d();
                            return;
                        }
                        break block5;
                    }
                    catch (Exception a3) {
                        a.func_152984_a(a3.toString());
                        return;
                    }
                }
                a.func_152984_a(new StringBuilder().insert(0, "Error clearing emoticon data: ").append(ErrorCode.getString((ErrorCode)a2)).toString());
            }
        }
    }

    public void func_152995_h(String a) {
        a.field_153004_b = a;
    }

    public void func_152996_t() {
        ChatController a;
        ChatController chatController = a;
        ChatController chatController2 = a;
        ChatController chatController3 = a;
        ChatController chatController4 = a;
        ChatController chatController5 = a;
        ChatController chatController6 = a;
        ((Object)a)();
        chatController6.field_153003_a = null;
        chatController6.field_153007_e = "";
        chatController5.field_153004_b = "";
        chatController5.field_153006_d = "";
        chatController4.field_175992_e = null;
        chatController4.field_153008_f = null;
        chatController4.field_153011_i = ChatController$ChatState.Uninitialized;
        ChatController chatController7 = a;
        chatController3.field_153012_j = new AuthToken();
        ChatController chatController8 = a;
        chatController3.field_175998_i = new HashMap();
        chatController3.field_175994_o = 128;
        chatController2.field_175997_k = ChatController$EnumEmoticonMode.TextureAtlas;
        chatController2.field_175995_l = ChatController$EnumEmoticonMode.TextureAtlas;
        chatController2.field_175996_m = null;
        chatController.field_153015_m = 500;
        chatController.field_175993_n = 2000;
        ChatController chatController9 = a;
        a.field_175999_p = new ChatController$1(a);
        chatController9.field_175992_e = Core.getInstance();
        if (a.field_175992_e == null) {
            ChatController chatController10 = a;
            chatController10.field_175992_e = new Core((CoreAPI)new StandardCoreAPI());
        }
        a.field_153008_f = new Chat((ChatAPI)new StandardChatAPI());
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

