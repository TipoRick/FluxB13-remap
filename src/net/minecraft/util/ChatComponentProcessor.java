/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.util;

import net.minecraft.command.CommandException;
import net.minecraft.command.EntityNotFoundException;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.PlayerSelector;
import net.minecraft.entity.Entity;
import net.minecraft.util.ChatComponentScore;
import net.minecraft.util.ChatComponentSelector;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.IChatComponent;

public class ChatComponentProcessor {
    /*
     * Unable to fully structure code
     */
    public static IChatComponent processComponent(ICommandSender a, IChatComponent a, Entity a) throws CommandException {
        block11: {
            block12: {
                block10: {
                    a = null;
                    if (!(a instanceof ChatComponentScore)) break block10;
                    a = (ChatComponentScore)a;
                    a = a.getUnformattedTextForChat();
                    if (PlayerSelector.matchesMultiplePlayers(a)) {
                        a = PlayerSelector.matchEntities(a, a, Entity.class);
                        if (a.size() != 1) {
                            throw new EntityNotFoundException();
                        }
                        a = ((Entity)a.get(0)).getSplashSound();
                    }
                    a = a != null && a.equals("*") != false ? new ChatComponentScore(a.getSplashSound(), a.getObjective()) : new ChatComponentScore(a, a.getObjective());
                    ((ChatComponentScore)a).setValue(a.toString());
                    v0 = a;
                    break block11;
                }
                if (!(a instanceof ChatComponentSelector)) break block12;
                a = ((ChatComponentSelector)a).getSelector();
                a = PlayerSelector.matchEntitiesToChatComponent(a, (String)a);
                if (a == null) {
                    a = new ChatComponentText("");
                }
                ** GOTO lbl41
            }
            if (a instanceof ChatComponentText) {
                a = new ChatComponentText(((ChatComponentText)a).toString());
                v0 = a;
            } else {
                if (!(a instanceof ChatComponentTranslation)) {
                    return a;
                }
                a = ((ChatComponentTranslation)a).getFormatArgs();
                v1 = a = 0;
                while (v1 < ((Object)a).length) {
                    a = a[a];
                    if (a instanceof IChatComponent) {
                        a[a] = ChatComponentProcessor.processComponent(a, (IChatComponent)a, a);
                    }
                    v1 = ++a;
                }
                a = new ChatComponentTranslation(((ChatComponentTranslation)a).toString(), (Object[])a);
lbl41:
                // 2 sources

                v0 = a;
            }
        }
        a = v0.getChatStyle();
        if (a != null) {
            a.setChatStyle(a.getParent());
        }
        v2 = var5_7 = a.getSiblings().iterator();
        while (v2.hasNext()) {
            a = (IChatComponent)var5_7.next();
            v2 = var5_7;
            a.appendSibling(ChatComponentProcessor.processComponent(a, (IChatComponent)a, a));
        }
        return a;
    }

    public static String method1826(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = 4 << 4 ^ 1;
        int cfr_ignored_0 = (2 ^ 5) << 3 ^ 3;
        int n4 = n2;
        int n5 = 2 << 3 ^ 5;
        while (n4 >= 0) {
            int n6 = n2--;
            cArray[n6] = (char)(a.charAt(n6) ^ n5);
            if (n2 < 0) break;
            int n7 = n2--;
            cArray[n7] = (char)(a.charAt(n7) ^ n3);
            n4 = n2;
        }
        return new String(cArray);
    }

    public ChatComponentProcessor() {
        ChatComponentProcessor a;
    }
}

