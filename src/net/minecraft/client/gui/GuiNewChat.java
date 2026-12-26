/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.minecraft.client.gui;

import com.google.common.collect.Lists;
import java.util.Iterator;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ChatLine;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiChat;
import net.minecraft.client.gui.GuiUtilRenderComponents;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.player.EntityPlayer$EnumChatVisibility;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.MathHelper;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.yaml.snakeyaml.representer.SafeRepresenter$RepresentEnum;
import today.flux.event.DrawTextEvent;
import today.flux.misc.Class2798;
import today.flux.module.implement.Render.NoRender;

public class GuiNewChat
extends Gui {
    private int scrollPos;
    private final List sentMessages;
    private boolean isScrolled;
    private final Minecraft mc;
    private final List chatLines;
    private final List field_146253_i;
    private static final Logger logger;

    public int getChatWidth() {
        GuiNewChat a;
        return a.getChatHeight() / 9;
    }

    public void clearChatMessages() {
        int a;
        GuiNewChat a2;
        GuiNewChat guiNewChat = a2;
        guiNewChat.sentMessages.clear();
        guiNewChat.refreshChat();
        int n = a = guiNewChat.chatLines.size() - 1;
        while (n >= 0) {
            ChatLine a3 = (ChatLine)a2.chatLines.get(a);
            a2.setChatLine(a3.getChatComponent(), a3.getChatLineID(), a3.getUpdatedCounter(), true);
            n = --a;
        }
    }

    /*
     * WARNING - void declaration
     */
    public void drawChat(int a) {
        GuiNewChat a2;
        if (Class2798.noRender.isEnabled() && NoRender.chatbox.getValue().booleanValue()) {
            return;
        }
        if (a2.mc.gameSettings.chatVisibility != EntityPlayer$EnumChatVisibility.HIDDEN) {
            GuiNewChat guiNewChat = a2;
            int a3 = guiNewChat.getChatWidth();
            boolean a4 = false;
            int a5 = 0;
            int a6 = guiNewChat.sentMessages.size();
            float a7 = guiNewChat.mc.gameSettings.fovSetting * 0.9f + 0.1f;
            if (a6 > 0) {
                int a8;
                int a9;
                int a10;
                int a11;
                if (a2.getChatOpen()) {
                    a4 = true;
                }
                GuiNewChat guiNewChat2 = a2;
                float a12 = guiNewChat2.getChatScale();
                int a13 = MathHelper.ceiling_float_int((float)guiNewChat2.getLineCount() / a12);
                GlStateManager.disableRescaleNormal();
                GlStateManager.translate(2.0f, 20.0f, 0.0f);
                float f = a12;
                GlStateManager.scale(f, f, 1.0f);
                int n = a11 = 0;
                while (n + a2.scrollPos < a2.sentMessages.size() && a11 < a3) {
                    ChatLine a14 = (ChatLine)a2.sentMessages.get(a11 + a2.scrollPos);
                    if (a14 != null) {
                        a10 = a - a14.getUpdatedCounter();
                        if (a10 < 200 || a4) {
                            double a15 = (double)a10 / 200.0;
                            a15 = 1.0 - a15;
                            a15 *= 10.0;
                            a15 = MathHelper.func_181160_c(a15, 0.0, 1.0);
                            a15 *= a15;
                            a9 = (int)(255.0 * a15);
                            if (a4) {
                                a9 = 255;
                            }
                            ++a5;
                            a9 = (int)((float)a9 * a7);
                            if (a9 > 3) {
                                void a16;
                                a8 = 0;
                                int n2 = -a11 * 9;
                                int n3 = a8;
                                GuiNewChat.drawRect(n3, n2 - 9, n3 + a13 + 4, (int)a16, a9 / 2 << 24);
                                String a17 = a14.getChatComponent().getUnformattedTextForChat();
                                DrawTextEvent a18 = new DrawTextEvent(a17);
                                SafeRepresenter$RepresentEnum.method238(a18);
                                a17 = a18.text;
                                GlStateManager.enableFog();
                                a2.mc.standardGalacticFontRenderer.drawStringWithShadow(a17, a8, (float)(a16 - 8), 0xFFFFFF + (a9 << 24));
                                GlStateManager.enableTexture2D();
                                GlStateManager.<clinit>();
                            }
                        }
                    }
                    n = ++a11;
                }
                if (a4) {
                    GuiNewChat guiNewChat3 = a2;
                    a11 = guiNewChat3.mc.standardGalacticFontRenderer.FONT_HEIGHT;
                    GlStateManager.translate(-3.0f, 0.0f, 0.0f);
                    int a19 = a6 * a11 + a6;
                    a10 = a5 * a11 + a5;
                    int a20 = guiNewChat3.scrollPos * a10 / a6;
                    int n4 = a10;
                    int a21 = n4 * n4 / a19;
                    if (a19 != a10) {
                        a9 = a20 > 0 ? 170 : 96;
                        a8 = a2.isScrolled ? 0xCC3333 : 0x3333AA;
                        GuiNewChat.drawRect(0, -a20, 2, -a20 - a21, a8 + (a9 << 24));
                        GuiNewChat.drawRect(2, -a20, 1, -a20 - a21, 0xCCCCCC + (a9 << 24));
                    }
                }
                GlStateManager.pushMatrix();
            }
        }
    }

    public void printChatMessage(IChatComponent a) {
        GuiNewChat a2;
        a2.printChatMessageWithOptionalDeletion(a, 0);
    }

    public int getChatHeight() {
        GuiNewChat a;
        return GuiNewChat.calculateChatboxHeight(a.getChatOpen() ? a.mc.gameSettings.chatHeightFocused : a.mc.gameSettings.streamFps);
    }

    public void scroll(int a) {
        GuiNewChat a2;
        GuiNewChat guiNewChat = a2;
        guiNewChat.scrollPos += a;
        int a3 = guiNewChat.sentMessages.size();
        if (guiNewChat.scrollPos > a3 - a2.getChatWidth()) {
            a2.scrollPos = a3 - a2.getChatWidth();
        }
        if (a2.scrollPos <= 0) {
            GuiNewChat guiNewChat2 = a2;
            guiNewChat2.scrollPos = 0;
            guiNewChat2.isScrolled = false;
        }
    }

    public boolean getChatOpen() {
        GuiNewChat a;
        return a.mc.currentScreen instanceof GuiChat;
    }

    public static int calculateChatboxWidth(float a) {
        int a2 = 320;
        int a3 = 40;
        return MathHelper.floor_float(a * (float)(a2 - a3) + (float)a3);
    }

    public List getSentMessages() {
        GuiNewChat a;
        return a.field_146253_i;
    }

    public float getChatScale() {
        GuiNewChat a;
        return a.mc.gameSettings.chatWidth;
    }

    public void refreshChat() {
        GuiNewChat a;
        GuiNewChat guiNewChat = a;
        guiNewChat.scrollPos = 0;
        guiNewChat.isScrolled = false;
    }

    public GuiNewChat(Minecraft minecraft) {
        GuiNewChat a;
        GuiNewChat guiNewChat = a;
        a.field_146253_i = Lists.newArrayList();
        guiNewChat.chatLines = Lists.newArrayList();
        guiNewChat.sentMessages = Lists.newArrayList();
        guiNewChat.mc = minecraft;
    }

    public static void resetScroll() {
        logger = LogManager.getLogger();
    }

    public void deleteChatLine(int a) {
        ChatLine a2;
        GuiNewChat a3;
        Iterator a4 = a3.sentMessages.iterator();
        while (a4.hasNext()) {
            a2 = (ChatLine)a4.next();
            if (a2.getChatLineID() != a) continue;
            a4.remove();
        }
        a4 = a3.chatLines.iterator();
        while (a4.hasNext()) {
            a2 = (ChatLine)a4.next();
            if (a2.getChatLineID() != a) continue;
            a4.remove();
            return;
        }
    }

    public void addToSentMessages(String a) {
        block3: {
            GuiNewChat a2;
            block2: {
                if (a2.field_146253_i.isEmpty()) break block2;
                GuiNewChat guiNewChat = a2;
                if (((String)guiNewChat.field_146253_i.get(guiNewChat.field_146253_i.size() - 1)).equals(a)) break block3;
            }
            a2.field_146253_i.add(a);
        }
    }

    private void setChatLine(IChatComponent a, int a2, int a3, boolean a4) {
        Iterator iterator;
        GuiNewChat a5;
        if (a2 != 0) {
            a5.deleteChatLine(a2);
        }
        List a6 = GuiUtilRenderComponents.func_178908_a(a, MathHelper.floor_float((float)a5.getLineCount() / a5.getChatScale()), a5.mc.standardGalacticFontRenderer, false, false);
        boolean a7 = a5.getChatOpen();
        Iterator iterator2 = iterator = a6.iterator();
        while (iterator2.hasNext()) {
            IChatComponent a8 = (IChatComponent)iterator.next();
            if (a7 && a5.scrollPos > 0) {
                a5.isScrolled = true;
                a5.scroll(1);
            }
            a5.sentMessages.add(0, new ChatLine(a3, a8, a2));
            iterator2 = iterator;
        }
        GuiNewChat guiNewChat = a5;
        while (true) {
            if (guiNewChat.sentMessages.size() <= 100) break;
            GuiNewChat guiNewChat2 = a5;
            guiNewChat = guiNewChat2;
            a5.sentMessages.remove(guiNewChat2.sentMessages.size() - 1);
        }
        if (!a4) {
            GuiNewChat guiNewChat3 = a5;
            GuiNewChat guiNewChat4 = guiNewChat3;
            guiNewChat3.chatLines.add(0, new ChatLine(a3, a, a2));
            while (true) {
                if (guiNewChat4.chatLines.size() <= 100) break;
                GuiNewChat guiNewChat5 = a5;
                guiNewChat4 = guiNewChat5;
                a5.chatLines.remove(guiNewChat5.chatLines.size() - 1);
            }
        }
    }

    public int getLineCount() {
        GuiNewChat a;
        return GuiNewChat.calculateChatboxWidth(a.mc.gameSettings.floatValue);
    }

    /*
     * WARNING - void declaration
     */
    public void printChatMessageWithOptionalDeletion(IChatComponent iChatComponent, int n) {
        void a;
        void a2;
        GuiNewChat a3;
        GuiNewChat guiNewChat = a3;
        guiNewChat.setChatLine(iChatComponent, (int)a2, guiNewChat.mc.ingameGUI.getUpdateCounter(), false);
        logger.info(new StringBuilder().insert(0, "[CHAT] ").append(a.getFormattedText()).toString());
    }

    public static int calculateChatboxHeight(float a) {
        int a2 = 180;
        int a3 = 20;
        return MathHelper.floor_float(a * (float)(a2 - a3) + (float)a3);
    }

    public IChatComponent getChatComponent(int a, int a2) {
        GuiNewChat a3;
        if (!a3.getChatOpen()) {
            return null;
        }
        int a4 = new ScaledResolution(a3.mc).getScaledHeight();
        float a5 = a3.getChatScale();
        int a6 = a / a4 - 3;
        int a7 = a2 / a4 - 27;
        a6 = MathHelper.floor_float((float)a6 / a5);
        a7 = MathHelper.floor_float((float)a7 / a5);
        if (a6 >= 0 && a7 >= 0) {
            int a8 = Math.min(a3.getChatWidth(), a3.sentMessages.size());
            if (a6 <= MathHelper.floor_float((float)a3.getLineCount() / a3.getChatScale()) && a7 < a3.mc.standardGalacticFontRenderer.FONT_HEIGHT * a8 + a8) {
                int a9 = a7 / a3.mc.standardGalacticFontRenderer.FONT_HEIGHT + a3.scrollPos;
                if (a9 >= 0 && a9 < a3.sentMessages.size()) {
                    ChatLine a10 = (ChatLine)a3.sentMessages.get(a9);
                    int a11 = 0;
                    for (IChatComponent a12 : a10.getChatComponent()) {
                        if (!(a12 instanceof ChatComponentText)) continue;
                        if ((a11 += a3.mc.standardGalacticFontRenderer.getStringWidth(GuiUtilRenderComponents.func_178909_a(((ChatComponentText)a12).toString(), false))) <= a6) continue;
                        return a12;
                    }
                }
                return null;
            }
            return null;
        }
        return null;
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

