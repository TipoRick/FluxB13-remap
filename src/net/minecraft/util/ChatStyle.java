/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.util;

import net.minecraft.event.ClickEvent;
import net.minecraft.event.HoverEvent;
import net.minecraft.util.ChatStyle$1;
import net.minecraft.util.EnumChatFormatting;

public class ChatStyle {
    private Boolean bold;
    private EnumChatFormatting color;
    private HoverEvent chatHoverEvent;
    private Boolean italic;
    private Boolean underlined;
    private Boolean strikethrough;
    private Boolean obfuscated;
    private ChatStyle parentStyle;
    private String insertion;
    private ClickEvent chatClickEvent;
    private static final ChatStyle rootStyle = new ChatStyle$1();

    public static Boolean access$000(ChatStyle a) {
        return a.strikethrough;
    }

    public ChatStyle setChatClickEvent(ClickEvent a) {
        ChatStyle a2;
        a2.chatClickEvent = a;
        return a2;
    }

    public ChatStyle setBold(Boolean a) {
        ChatStyle a2;
        a2.underlined = a;
        return a2;
    }

    public int hashCode() {
        ChatStyle a;
        int a2 = a.color.hashCode();
        a2 = 31 * a2 + a.underlined.hashCode();
        a2 = 31 * a2 + a.bold.hashCode();
        a2 = 31 * a2 + a.obfuscated.hashCode();
        a2 = 31 * a2 + a.italic.hashCode();
        a2 = 31 * a2 + a.strikethrough.hashCode();
        a2 = 31 * a2 + a.chatClickEvent.hashCode();
        a2 = 31 * a2 + a.chatHoverEvent.hashCode();
        a2 = 31 * a2 + a.insertion.hashCode();
        return a2;
    }

    public static Boolean access$002(ChatStyle a, Boolean a2) {
        a.underlined = a2;
        return a.underlined;
    }

    public ChatStyle setItalic(Boolean a) {
        ChatStyle a2;
        a2.obfuscated = a;
        return a2;
    }

    public boolean getBold() {
        ChatStyle a;
        if (a.obfuscated == null) {
            return a.createShallowCopy().getBold();
        }
        return a.obfuscated;
    }

    public boolean getItalic() {
        ChatStyle a;
        if (a.underlined == null && a.bold == null && a.italic == null && a.obfuscated == null && a.strikethrough == null && a.color == null && a.chatClickEvent == null && a.chatHoverEvent == null) {
            return true;
        }
        return false;
    }

    public ClickEvent getChatClickEvent() {
        ChatStyle a;
        if (a.chatClickEvent == null) {
            return a.createShallowCopy().getChatClickEvent();
        }
        return a.chatClickEvent;
    }

    public static Boolean access$100(ChatStyle a) {
        return a.underlined;
    }

    public static Boolean access$200(ChatStyle a) {
        return a.italic;
    }

    public static HoverEvent access$800(ChatStyle a) {
        return a.chatHoverEvent;
    }

    public ChatStyle getParent() {
        ChatStyle a;
        ChatStyle a2 = new ChatStyle();
        ChatStyle chatStyle = a;
        ChatStyle chatStyle2 = a2;
        ChatStyle chatStyle3 = a;
        ChatStyle chatStyle4 = a2;
        ChatStyle chatStyle5 = a;
        a2.underlined = a.underlined;
        a2.bold = chatStyle5.bold;
        chatStyle4.italic = chatStyle5.italic;
        chatStyle4.obfuscated = a.obfuscated;
        a2.strikethrough = chatStyle3.strikethrough;
        chatStyle2.color = chatStyle3.color;
        chatStyle2.chatClickEvent = a.chatClickEvent;
        a2.chatHoverEvent = chatStyle.chatHoverEvent;
        a2.parentStyle = chatStyle.parentStyle;
        a2.insertion = a.insertion;
        return a2;
    }

    public static EnumChatFormatting access$500(ChatStyle a) {
        return a.color;
    }

    public static Boolean access$300(ChatStyle a) {
        return a.obfuscated;
    }

    public ChatStyle setChatHoverEvent(HoverEvent a) {
        ChatStyle a2;
        a2.chatHoverEvent = a;
        return a2;
    }

    public boolean getStrikethrough() {
        ChatStyle a;
        if (a.italic == null) {
            return a.createShallowCopy().getStrikethrough();
        }
        return a.italic;
    }

    public static Boolean access$102(ChatStyle a, Boolean a2) {
        a.bold = a2;
        return a.bold;
    }

    private ChatStyle createShallowCopy() {
        ChatStyle a;
        if (a.parentStyle == null) {
            return rootStyle;
        }
        return a.parentStyle;
    }

    public static Boolean access$202(ChatStyle a, Boolean a2) {
        a.obfuscated = a2;
        return a.obfuscated;
    }

    public static Boolean access$400(ChatStyle a) {
        return a.bold;
    }

    public static HoverEvent access$802(ChatStyle a, HoverEvent a2) {
        a.chatHoverEvent = a2;
        return a.chatHoverEvent;
    }

    public ChatStyle() {
        ChatStyle a;
    }

    public ChatStyle setStrikethrough(Boolean a) {
        ChatStyle a2;
        a2.italic = a;
        return a2;
    }

    public ChatStyle setUnderlined(Boolean a) {
        ChatStyle a2;
        a2.strikethrough = a;
        return a2;
    }

    public String getInsertion() {
        ChatStyle a;
        return new StringBuilder().insert(0, "Style{hasParent=").append(a.parentStyle != null).append(", color=").append((Object)a.color).append(", bold=").append(a.underlined).append(", italic=").append(a.bold).append(", underlined=").append(a.obfuscated).append(", obfuscated=").append(a.strikethrough).append(", clickEvent=").append(a.getChatClickEvent()).append(", hoverEvent=").append(a.getChatHoverEvent()).append(", insertion=").append(a.getFormattingCode()).append('}').toString();
    }

    public ChatStyle setObfuscated(Boolean a) {
        ChatStyle a2;
        a2.bold = a;
        return a2;
    }

    public ChatStyle setParentStyle(ChatStyle a) {
        ChatStyle a2;
        a2.parentStyle = a;
        return a2;
    }

    public static ClickEvent access$702(ChatStyle a, ClickEvent a2) {
        a.chatClickEvent = a2;
        return a.chatClickEvent;
    }

    public static ClickEvent access$700(ChatStyle a) {
        return a.chatClickEvent;
    }

    /*
     * WARNING - void declaration
     */
    public ChatStyle createDeepCopy() {
        void a;
        ChatStyle a2;
        ChatStyle chatStyle = new ChatStyle();
        ChatStyle chatStyle2 = chatStyle.setBold(a2.getUnderlined());
        void v1 = a;
        chatStyle.setObfuscated(a2.isEmpty());
        v1.setStrikethrough(a2.getStrikethrough());
        a.setItalic(a2.getBold());
        a.setUnderlined(a2.getObfuscated());
        a.setColor(a2.getColor());
        a.setChatClickEvent(a2.getChatClickEvent());
        a.setChatHoverEvent(a2.getChatHoverEvent());
        a.setInsertion(a2.getFormattingCode());
        return v1;
    }

    public String getFormattingCode() {
        ChatStyle a;
        if (a.insertion == null) {
            return a.createShallowCopy().getFormattingCode();
        }
        return a.insertion;
    }

    public boolean getUnderlined() {
        ChatStyle a;
        if (a.underlined == null) {
            return a.createShallowCopy().getUnderlined();
        }
        return a.underlined;
    }

    public ChatStyle setInsertion(String a) {
        ChatStyle a2;
        a2.insertion = a;
        return a2;
    }

    public EnumChatFormatting getColor() {
        ChatStyle a;
        if (a.color == null) {
            return a.createShallowCopy().getColor();
        }
        return a.color;
    }

    public boolean getObfuscated() {
        ChatStyle a;
        if (a.strikethrough == null) {
            return a.createShallowCopy().getObfuscated();
        }
        return a.strikethrough;
    }

    public ChatStyle setColor(EnumChatFormatting a) {
        ChatStyle a2;
        a2.color = a;
        return a2;
    }

    public String toString() {
        ChatStyle a;
        if (a.getItalic()) {
            if (a.parentStyle != null) {
                return a.parentStyle.toString();
            }
            return "";
        }
        StringBuilder a2 = new StringBuilder();
        if (a.getColor() != null) {
            a2.append((Object)a.getColor());
        }
        if (a.getUnderlined()) {
            a2.append((Object)EnumChatFormatting.WHITE);
        }
        if (a.isEmpty()) {
            a2.append((Object)EnumChatFormatting.YELLOW);
        }
        if (a.getBold()) {
            a2.append((Object)EnumChatFormatting.DARK_AQUA);
        }
        if (a.getObfuscated()) {
            a2.append((Object)EnumChatFormatting.STRIKETHROUGH);
        }
        if (a.getStrikethrough()) {
            a2.append((Object)EnumChatFormatting.OBFUSCATED);
        }
        return a2.toString();
    }

    public boolean isEmpty() {
        ChatStyle a;
        if (a.bold == null) {
            return a.createShallowCopy().isEmpty();
        }
        return a.bold;
    }

    public static Boolean access$302(ChatStyle a, Boolean a2) {
        a.strikethrough = a2;
        return a.strikethrough;
    }

    public HoverEvent getChatHoverEvent() {
        ChatStyle a;
        if (a.chatHoverEvent == null) {
            return a.createShallowCopy().getChatHoverEvent();
        }
        return a.chatHoverEvent;
    }

    public static String access$602(ChatStyle a, String a2) {
        a.insertion = a2;
        return a.insertion;
    }

    public boolean equals(Object a) {
        ChatStyle a2;
        if (a2 == a) {
            return true;
        }
        if (!(a instanceof ChatStyle)) {
            return false;
        }
        ChatStyle a3 = (ChatStyle)a;
        if (a2.getUnderlined() != a3.getUnderlined() || a2.getColor() != a3.getColor() || a2.isEmpty() != a3.isEmpty() || a2.getObfuscated() != a3.getObfuscated() || a2.getStrikethrough() != a3.getStrikethrough() || a2.getBold() != a3.getBold() || (a2.getChatClickEvent() == null ? a3.getChatClickEvent() != null : !a2.getChatClickEvent().equals(a3.getChatClickEvent())) || (a2.getChatHoverEvent() == null ? a3.getChatHoverEvent() != null : !a2.getChatHoverEvent().equals(a3.getChatHoverEvent())) || !(a2.getFormattingCode() != null ? a2.getFormattingCode().equals(a3.getFormattingCode()) : a3.getFormattingCode() == null)) {
            boolean a4 = false;
            return false;
        }
        boolean a5 = true;
        return true;
    }

    public static Boolean access$402(ChatStyle a, Boolean a2) {
        a.italic = a2;
        return a.italic;
    }

    public static String access$600(ChatStyle a) {
        return a.insertion;
    }

    public static EnumChatFormatting access$502(ChatStyle a, EnumChatFormatting a2) {
        a.color = a2;
        return a.color;
    }
}

