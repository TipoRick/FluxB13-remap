/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  tv.twitch.chat.ChatUserInfo
 *  tv.twitch.chat.ChatUserMode
 *  tv.twitch.chat.ChatUserSubscription
 */
package net.minecraft.client.gui.stream;

import com.google.common.collect.Lists;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.stream.IStream;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.IChatComponent;
import tv.twitch.chat.ChatUserInfo;
import tv.twitch.chat.ChatUserMode;
import tv.twitch.chat.ChatUserSubscription;

public class GuiTwitchUserMode
extends GuiScreen {
    private static final EnumChatFormatting field_152331_a;
    private final IStream stream;
    private final ChatUserInfo field_152337_h;
    private static final EnumChatFormatting field_152335_f;
    private final IChatComponent field_152338_i;
    private final List field_152332_r;
    private int field_152334_t;
    private static final EnumChatFormatting field_152336_g;

    @Override
    public void actionPerformed(GuiButton a) throws IOException {
        if (a.enabled) {
            GuiTwitchUserMode guiTwitchUserMode;
            GuiTwitchUserMode a2;
            if (a.width == 0) {
                GuiTwitchUserMode guiTwitchUserMode2 = a2;
                guiTwitchUserMode = guiTwitchUserMode2;
                a2.stream.func_152917_b(new StringBuilder().insert(0, "/ban ").append(guiTwitchUserMode2.field_152337_h.displayName).toString());
            } else if (a.width == 3) {
                GuiTwitchUserMode guiTwitchUserMode3 = a2;
                guiTwitchUserMode = guiTwitchUserMode3;
                a2.stream.func_152917_b(new StringBuilder().insert(0, "/unban ").append(guiTwitchUserMode3.field_152337_h.displayName).toString());
            } else if (a.width == 2) {
                GuiTwitchUserMode guiTwitchUserMode4 = a2;
                guiTwitchUserMode = guiTwitchUserMode4;
                a2.stream.func_152917_b(new StringBuilder().insert(0, "/mod ").append(guiTwitchUserMode4.field_152337_h.displayName).toString());
            } else if (a.width == 4) {
                GuiTwitchUserMode guiTwitchUserMode5 = a2;
                guiTwitchUserMode = guiTwitchUserMode5;
                a2.stream.func_152917_b(new StringBuilder().insert(0, "/unmod ").append(guiTwitchUserMode5.field_152337_h.displayName).toString());
            } else {
                if (a.width == 1) {
                    a2.stream.func_152917_b(new StringBuilder().insert(0, "/timeout ").append(a2.field_152337_h.displayName).toString());
                }
                guiTwitchUserMode = a2;
            }
            guiTwitchUserMode.field_152337_h.displayGuiScreen(null);
        }
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void drawScreen(int n, int n2, float f) {
        void a;
        void a2;
        void a3;
        Iterator iterator;
        GuiTwitchUserMode a4;
        GuiTwitchUserMode guiTwitchUserMode = a4;
        a4();
        guiTwitchUserMode.drawCenteredString(guiTwitchUserMode.fontRendererObj, a4.field_152338_i.getFormattedText(), a4.eventButton / 2, 70, 0xFFFFFF);
        int a5 = 80;
        Iterator iterator2 = iterator = guiTwitchUserMode.field_152332_r.iterator();
        while (iterator2.hasNext()) {
            IChatComponent iChatComponent = (IChatComponent)iterator.next();
            iterator2 = iterator;
            GuiTwitchUserMode guiTwitchUserMode2 = a4;
            guiTwitchUserMode2.drawString(a4.fontRendererObj, iChatComponent.getUnformattedTextForChat(), guiTwitchUserMode2.field_152334_t, a5, 0xFFFFFF);
            a5 += a4.fontRendererObj.FONT_HEIGHT;
        }
        super.drawScreen((int)a3, (int)a2, (float)a);
    }

    /*
     * WARNING - void declaration
     */
    public GuiTwitchUserMode(IStream iStream, ChatUserInfo chatUserInfo) {
        void a;
        GuiTwitchUserMode a2;
        void a3;
        GuiTwitchUserMode guiTwitchUserMode = this;
        this.field_152332_r = Lists.newArrayList();
        guiTwitchUserMode.stream = iStream;
        guiTwitchUserMode.field_152337_h = chatUserInfo;
        guiTwitchUserMode.field_152338_i = new ChatComponentText(a3.displayName);
        void v1 = a3;
        a2.field_152332_r.addAll(GuiTwitchUserMode.func_152328_a(v1.modes, v1.subscriptions, (IStream)a));
    }

    public static void initGui() {
        field_152331_a = EnumChatFormatting.ITALIC;
        field_152335_f = EnumChatFormatting.RED;
        field_152336_g = EnumChatFormatting.DARK_BLUE;
    }

    public static List func_152328_a(Set a, Set a2, IStream a3) {
        ChatComponentText a4;
        IChatComponent a5;
        String a6;
        String string = a6 = a3 == null ? null : a3.func_152921_C();
        boolean a7 = a3 != null && a3.func_152927_B();
        ArrayList a8 = Lists.newArrayList();
        for (ChatUserMode a9 : a) {
            a5 = GuiTwitchUserMode.func_152329_a(a9, a6, a7);
            if (a5 == null) continue;
            a4 = new ChatComponentText("- ");
            a4.appendSibling(a5);
            a8.add(a4);
        }
        for (ChatUserMode a9 : a2) {
            a5 = GuiTwitchUserMode.func_152330_a((ChatUserSubscription)a9, a6, a7);
            if (a5 == null) continue;
            a4 = new ChatComponentText("- ");
            a4.appendSibling(a5);
            a8.add(a4);
        }
        return a8;
    }

    public static IChatComponent func_152330_a(ChatUserSubscription a, String a2, boolean a3) {
        ChatComponentTranslation a4 = null;
        if (a == ChatUserSubscription.TTV_CHAT_USERSUB_SUBSCRIBER) {
            ChatComponentTranslation chatComponentTranslation;
            if (a2 == null) {
                chatComponentTranslation = a4 = new ChatComponentTranslation("stream.user.subscription.subscriber", new Object[0]);
            } else if (a3) {
                chatComponentTranslation = a4 = new ChatComponentTranslation("stream.user.subscription.subscriber.self", new Object[0]);
            } else {
                Object[] objectArray = new Object[1];
                objectArray[0] = a2;
                chatComponentTranslation = a4 = new ChatComponentTranslation("stream.user.subscription.subscriber.other", objectArray);
            }
            chatComponentTranslation.getChatStyle().setColor(field_152331_a);
            return a4;
        }
        if (a == ChatUserSubscription.TTV_CHAT_USERSUB_TURBO) {
            a4 = new ChatComponentTranslation("stream.user.subscription.turbo", new Object[0]);
            a4.getChatStyle().setColor(field_152336_g);
        }
        return a4;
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

    public static IChatComponent func_152329_a(ChatUserMode a, String a2, boolean a3) {
        ChatComponentTranslation a4 = null;
        if (a == ChatUserMode.TTV_CHAT_USERMODE_ADMINSTRATOR) {
            a4 = new ChatComponentTranslation("stream.user.mode.administrator", new Object[0]);
            a4.getChatStyle().setColor(field_152336_g);
            return a4;
        }
        if (a == ChatUserMode.TTV_CHAT_USERMODE_BANNED) {
            ChatComponentTranslation chatComponentTranslation;
            ChatComponentTranslation chatComponentTranslation2;
            if (a2 == null) {
                chatComponentTranslation2 = a4 = new ChatComponentTranslation("stream.user.mode.banned", new Object[0]);
            } else if (a3) {
                chatComponentTranslation = new ChatComponentTranslation("stream.user.mode.banned.self", new Object[0]);
                chatComponentTranslation2 = a4 = chatComponentTranslation;
            } else {
                Object[] objectArray = new Object[1];
                objectArray[0] = a2;
                chatComponentTranslation = new ChatComponentTranslation("stream.user.mode.banned.other", objectArray);
                chatComponentTranslation2 = a4 = chatComponentTranslation;
            }
            chatComponentTranslation2.getChatStyle().setColor(field_152335_f);
            return a4;
        }
        if (a == ChatUserMode.TTV_CHAT_USERMODE_BROADCASTER) {
            ChatComponentTranslation chatComponentTranslation;
            ChatComponentTranslation chatComponentTranslation3;
            if (a2 == null) {
                chatComponentTranslation3 = a4 = new ChatComponentTranslation("stream.user.mode.broadcaster", new Object[0]);
            } else if (a3) {
                chatComponentTranslation = new ChatComponentTranslation("stream.user.mode.broadcaster.self", new Object[0]);
                chatComponentTranslation3 = a4 = chatComponentTranslation;
            } else {
                chatComponentTranslation = new ChatComponentTranslation("stream.user.mode.broadcaster.other", new Object[0]);
                chatComponentTranslation3 = a4 = chatComponentTranslation;
            }
            chatComponentTranslation3.getChatStyle().setColor(field_152331_a);
            return a4;
        }
        if (a == ChatUserMode.TTV_CHAT_USERMODE_MODERATOR) {
            ChatComponentTranslation chatComponentTranslation;
            ChatComponentTranslation chatComponentTranslation4;
            if (a2 == null) {
                chatComponentTranslation4 = a4 = new ChatComponentTranslation("stream.user.mode.moderator", new Object[0]);
            } else if (a3) {
                chatComponentTranslation = new ChatComponentTranslation("stream.user.mode.moderator.self", new Object[0]);
                chatComponentTranslation4 = a4 = chatComponentTranslation;
            } else {
                Object[] objectArray = new Object[1];
                objectArray[0] = a2;
                chatComponentTranslation = new ChatComponentTranslation("stream.user.mode.moderator.other", objectArray);
                chatComponentTranslation4 = a4 = chatComponentTranslation;
            }
            chatComponentTranslation4.getChatStyle().setColor(field_152331_a);
            return a4;
        }
        if (a == ChatUserMode.TTV_CHAT_USERMODE_STAFF) {
            a4 = new ChatComponentTranslation("stream.user.mode.staff", new Object[0]);
            a4.getChatStyle().setColor(field_152336_g);
        }
        return a4;
    }
}

