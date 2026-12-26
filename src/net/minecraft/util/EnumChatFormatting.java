/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 */
package net.minecraft.util;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import java.util.regex.Pattern;

public final class EnumChatFormatting
extends Enum {
    public static final /* enum */ EnumChatFormatting BLACK;
    public static final /* enum */ EnumChatFormatting DARK_BLUE;
    public static final /* enum */ EnumChatFormatting DARK_GREEN;
    public static final /* enum */ EnumChatFormatting DARK_AQUA;
    public static final /* enum */ EnumChatFormatting DARK_RED;
    public static final /* enum */ EnumChatFormatting DARK_PURPLE;
    public static final /* enum */ EnumChatFormatting GOLD;
    public static final /* enum */ EnumChatFormatting GRAY;
    public static final /* enum */ EnumChatFormatting DARK_GRAY;
    private final String name;
    public static final /* enum */ EnumChatFormatting BLUE;
    private final int colorIndex;
    private static final EnumChatFormatting[] $VALUES;
    public static final /* enum */ EnumChatFormatting GREEN;
    private final String controlString;
    public static final /* enum */ EnumChatFormatting AQUA;
    private static final Pattern formattingCodePattern;
    public static final /* enum */ EnumChatFormatting RED;
    public static final /* enum */ EnumChatFormatting LIGHT_PURPLE;
    private static final Map nameMapping;
    public static final /* enum */ EnumChatFormatting YELLOW;
    public static final /* enum */ EnumChatFormatting WHITE;
    private final char formattingCode;
    private final boolean fancyStyling;
    public static final /* enum */ EnumChatFormatting OBFUSCATED;
    public static final /* enum */ EnumChatFormatting BOLD;
    public static final /* enum */ EnumChatFormatting STRIKETHROUGH;
    public static final /* enum */ EnumChatFormatting UNDERLINE;
    public static final /* enum */ EnumChatFormatting ITALIC;
    public static final /* enum */ EnumChatFormatting RESET;

    public String getFriendlyName() {
        EnumChatFormatting a;
        return a.name().toLowerCase();
    }

    public static Collection getValidValues(boolean a, boolean a2) {
        int n;
        ArrayList a3 = Lists.newArrayList();
        EnumChatFormatting[] enumChatFormattingArray = EnumChatFormatting.values();
        int n2 = enumChatFormattingArray.length;
        int n3 = n = 0;
        while (n3 < n2) {
            EnumChatFormatting a4 = enumChatFormattingArray[n];
            if (!(a4.isFancyStyling() && !a || a4.isColor() && !a2)) {
                a3.add(a4.getFriendlyName());
            }
            n3 = ++n;
        }
        return a3;
    }

    public static EnumChatFormatting func_175744_a(int a) {
        int n;
        if (a < 0) {
            return BOLD;
        }
        EnumChatFormatting[] enumChatFormattingArray = EnumChatFormatting.values();
        int n2 = enumChatFormattingArray.length;
        int n3 = n = 0;
        while (n3 < n2) {
            EnumChatFormatting a2 = enumChatFormattingArray[n];
            if (a2.getColorIndex() == a) {
                return a2;
            }
            n3 = ++n;
        }
        return null;
    }

    public String toString() {
        EnumChatFormatting a;
        return a.controlString;
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private EnumChatFormatting(boolean bl, int n) {
        void var6_4;
        void a;
        void a2;
        void a3;
        void var2_-1;
        void var1_-1;
        EnumChatFormatting a4;
        EnumChatFormatting enumChatFormatting = a4;
        EnumChatFormatting enumChatFormatting2 = a4;
        enumChatFormatting2.name = a3;
        enumChatFormatting2.formattingCode = a2;
        enumChatFormatting.fancyStyling = a;
        enumChatFormatting.colorIndex = var6_4;
        EnumChatFormatting enumChatFormatting3 = a4;
        enumChatFormatting.controlString = "\u00a7" + (char)a2;
    }

    private static String func_175745_c(String a) {
        return a.toLowerCase().replaceAll("[^a-z]", "");
    }

    public boolean isFancyStyling() {
        EnumChatFormatting a;
        if (!a.fancyStyling && a != BOLD) {
            return true;
        }
        return false;
    }

    public static EnumChatFormatting getValueByName(String a) {
        if (a == null) {
            return null;
        }
        return (EnumChatFormatting)((Object)nameMapping.get(EnumChatFormatting.func_175745_c(a)));
    }

    public int getColorIndex() {
        EnumChatFormatting a;
        return a.colorIndex;
    }

    static {
        int n;
        LIGHT_PURPLE = new EnumChatFormatting("BLACK", 0, "BLACK", '0', 0);
        AQUA = new EnumChatFormatting("DARK_BLUE", 1, "DARK_BLUE", '1', 1);
        ITALIC = new EnumChatFormatting("DARK_GREEN", 2, "DARK_GREEN", '2', 2);
        DARK_PURPLE = new EnumChatFormatting("DARK_AQUA", 3, "DARK_AQUA", '3', 3);
        UNDERLINE = new EnumChatFormatting("DARK_RED", 4, "DARK_RED", '4', 4);
        DARK_BLUE = new EnumChatFormatting("DARK_PURPLE", 5, "DARK_PURPLE", '5', 5);
        DARK_GREEN = new EnumChatFormatting("GOLD", 6, "GOLD", '6', 6);
        GOLD = new EnumChatFormatting("GRAY", 7, "GRAY", '7', 7);
        RESET = new EnumChatFormatting("DARK_GRAY", 8, "DARK_GRAY", '8', 8);
        BLACK = new EnumChatFormatting("BLUE", 9, "BLUE", '9', 9);
        BLUE = new EnumChatFormatting("GREEN", 10, "GREEN", 'a', 10);
        GRAY = new EnumChatFormatting("AQUA", 11, "AQUA", 'b', 11);
        RED = new EnumChatFormatting("RED", 12, "RED", 'c', 12);
        GREEN = new EnumChatFormatting("LIGHT_PURPLE", 13, "LIGHT_PURPLE", 'd', 13);
        DARK_GRAY = new EnumChatFormatting("YELLOW", 14, "YELLOW", 'e', 14);
        DARK_RED = new EnumChatFormatting("WHITE", 15, "WHITE", 'f', 15);
        STRIKETHROUGH = new EnumChatFormatting("OBFUSCATED", 16, "OBFUSCATED", 'k', true);
        WHITE = new EnumChatFormatting("BOLD", 17, "BOLD", 'l', true);
        OBFUSCATED = new EnumChatFormatting("STRIKETHROUGH", 18, "STRIKETHROUGH", 'm', true);
        DARK_AQUA = new EnumChatFormatting("UNDERLINE", 19, "UNDERLINE", 'n', true);
        YELLOW = new EnumChatFormatting("ITALIC", 20, "ITALIC", 'o', true);
        BOLD = new EnumChatFormatting("RESET", 21, "RESET", 'r', -1);
        EnumChatFormatting[] enumChatFormattingArray = new EnumChatFormatting[22];
        enumChatFormattingArray[0] = LIGHT_PURPLE;
        enumChatFormattingArray[1] = AQUA;
        enumChatFormattingArray[2] = ITALIC;
        enumChatFormattingArray[3] = DARK_PURPLE;
        enumChatFormattingArray[4] = UNDERLINE;
        enumChatFormattingArray[5] = DARK_BLUE;
        enumChatFormattingArray[6] = DARK_GREEN;
        enumChatFormattingArray[7] = GOLD;
        enumChatFormattingArray[8] = RESET;
        enumChatFormattingArray[9] = BLACK;
        enumChatFormattingArray[10] = BLUE;
        enumChatFormattingArray[11] = GRAY;
        enumChatFormattingArray[12] = RED;
        enumChatFormattingArray[13] = GREEN;
        enumChatFormattingArray[14] = DARK_GRAY;
        enumChatFormattingArray[15] = DARK_RED;
        enumChatFormattingArray[16] = STRIKETHROUGH;
        enumChatFormattingArray[17] = WHITE;
        enumChatFormattingArray[18] = OBFUSCATED;
        enumChatFormattingArray[19] = DARK_AQUA;
        enumChatFormattingArray[20] = YELLOW;
        enumChatFormattingArray[21] = BOLD;
        $VALUES = enumChatFormattingArray;
        nameMapping = Maps.newHashMap();
        formattingCodePattern = Pattern.compile(new StringBuilder().insert(0, "(?i)").append(String.valueOf('\u00a7')).append("[0-9A-FK-OR]").toString());
        EnumChatFormatting[] enumChatFormattingArray2 = EnumChatFormatting.values();
        int n2 = enumChatFormattingArray2.length;
        int n3 = n = 0;
        while (n3 < n2) {
            EnumChatFormatting a = enumChatFormattingArray2[n];
            nameMapping.put(EnumChatFormatting.func_175745_c(a.name), a);
            n3 = ++n;
        }
    }

    public static String getTextWithoutFormattingCodes(String a) {
        if (a == null) {
            return null;
        }
        return formattingCodePattern.matcher(a).replaceAll("");
    }

    public static EnumChatFormatting[] values() {
        return (EnumChatFormatting[])$VALUES.clone();
    }

    public boolean isColor() {
        EnumChatFormatting a;
        return a.fancyStyling;
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private EnumChatFormatting(boolean a) {
        a4((String)var1_-1, (int)var2_-1, (String)a, (char)a3, (boolean)a2, -1);
        void a2;
        void a3;
        void var2_-1;
        void var1_-1;
        EnumChatFormatting a4;
    }

    public static EnumChatFormatting valueOf(String a) {
        return Enum.valueOf(EnumChatFormatting.class, a);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private EnumChatFormatting(int a) {
        a4((String)var1_-1, (int)var2_-1, (String)a, (char)a3, false, (int)a2);
        void a2;
        void a3;
        void var2_-1;
        void var1_-1;
        EnumChatFormatting a4;
    }
}

