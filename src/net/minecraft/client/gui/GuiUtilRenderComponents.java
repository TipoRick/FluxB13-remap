/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package net.minecraft.client.gui;

import com.google.common.collect.Lists;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.IChatComponent;

public class GuiUtilRenderComponents {
    public static String func_178909_a(String a, boolean a2) {
        if (!a2 && !Minecraft.getMinecraft().gameSettings.flag2) {
            return EnumChatFormatting.getTextWithoutFormattingCodes(a);
        }
        return a;
    }

    public static String method2368(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getMethodName()).append(stackTraceElement.getClassName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = (2 ^ 5) << 4 ^ (3 << 2 ^ 1);
        int cfr_ignored_0 = (2 ^ 5) << 4 ^ (3 << 2 ^ 1);
        int n5 = 5 << 4 ^ (2 ^ 5);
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

    public GuiUtilRenderComponents() {
        GuiUtilRenderComponents a;
    }

    /*
     * Unable to fully structure code
     */
    public static List func_178908_a(IChatComponent a, int a, FontRenderer a, boolean a, boolean a) {
        a = 0;
        a = new ChatComponentText("");
        a = Lists.newArrayList();
        a = Lists.newArrayList((Iterable)a);
        v0 = a = 0;
        while (v0 < a.size()) {
            block11: {
                block12: {
                    a = (IChatComponent)a.get(a);
                    a = a.getUnformattedText();
                    a = 0;
                    if (a.contains("\n")) {
                        v1 = a;
                        a = v1.indexOf(10);
                        a = v1.substring(a + 1);
                        a = v1.substring(0, a + 1);
                        a = new ChatComponentText(a);
                        a.setChatStyle(a.getChatStyle().getParent());
                        a.add(a + 1, a);
                        a = 1;
                    }
                    if ((a = GuiUtilRenderComponents.func_178909_a(new StringBuilder().insert(0, a.getChatStyle().toString()).append(a).toString(), a)).endsWith("\n")) {
                        v2 = a;
                        v3 = v2.substring(0, v2.length() - 1);
                    } else {
                        v3 = a;
                    }
                    a = v3;
                    a = a.getStringWidth(a);
                    var16_18 = new ChatComponentText(a);
                    a.setChatStyle(a.getChatStyle().getParent());
                    if (a + a <= a) break block11;
                    a = a.trimStringToWidth(a, a - a, false);
                    v4 = a = a.length() < a.length() ? a.substring(a.length()) : null;
                    if (a == null || a.length() <= 0) break block12;
                    a = a.lastIndexOf(" ");
                    if (a < 0) ** GOTO lbl-1000
                    if (a.getStringWidth(a.substring(0, a)) > 0) {
                        a = a.substring(0, a);
                        if (a) {
                            ++a;
                        }
                        a = a.substring(a);
                    } else if (a > 0 && !a.contains(" ")) {
                        a = "";
                        a = a;
                    }
                    a = new ChatComponentText(a);
                    a.setChatStyle(a.getChatStyle().getParent());
                    a.add(a + 1, a);
                }
                a = a.getStringWidth(a);
                a = new ChatComponentText(a);
                a.setChatStyle(a.getChatStyle().getParent());
                a = 1;
            }
            if (a + a <= a) {
                a += a;
                v5 = a;
                a.appendSibling(a);
            } else {
                v5 = a = 1;
            }
            if (v5 != 0) {
                a.add(a);
                a = 0;
                a = new ChatComponentText("");
            }
            v0 = ++a;
        }
        v6 = a;
        v6.add(a);
        return v6;
    }
}

