/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.item;

import net.minecraft.block.material.MapColor;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.IStringSerializable;

public final class EnumDyeColor
extends Enum
implements IStringSerializable {
    public static final /* enum */ EnumDyeColor WHITE;
    public static final /* enum */ EnumDyeColor ORANGE;
    public static final /* enum */ EnumDyeColor MAGENTA;
    private static final EnumDyeColor[] META_LOOKUP;
    public static final /* enum */ EnumDyeColor LIGHT_BLUE;
    private static final EnumDyeColor[] DYE_DMG_LOOKUP;
    public static final /* enum */ EnumDyeColor YELLOW;
    public static final /* enum */ EnumDyeColor LIME;
    private final String name;
    public static final /* enum */ EnumDyeColor PINK;
    public static final /* enum */ EnumDyeColor GRAY;
    public static final /* enum */ EnumDyeColor SILVER;
    private final int meta;
    public static final /* enum */ EnumDyeColor CYAN;
    private final MapColor mapColor;
    private final EnumChatFormatting chatColor;
    private static final EnumDyeColor[] $VALUES;
    public static final /* enum */ EnumDyeColor PURPLE;
    public static final /* enum */ EnumDyeColor BLUE;
    public static final /* enum */ EnumDyeColor BROWN;
    public static final /* enum */ EnumDyeColor GREEN;
    private final int dyeDamage;
    public static final /* enum */ EnumDyeColor RED;
    private final String unlocalizedName;
    public static final /* enum */ EnumDyeColor BLACK;

    public String getUnlocalizedName() {
        EnumDyeColor a;
        return a.unlocalizedName;
    }

    public String toString() {
        EnumDyeColor a;
        return a.name;
    }

    static {
        int n;
        RED = new EnumDyeColor("WHITE", 0, 0, 15, "white", "white", MapColor.quartzColor, EnumChatFormatting.DARK_RED);
        GRAY = new EnumDyeColor("ORANGE", 1, 1, 14, "orange", "orange", MapColor.greenColor, EnumChatFormatting.DARK_GREEN);
        CYAN = new EnumDyeColor("MAGENTA", 2, 2, 13, "magenta", "magenta", MapColor.diamondColor, EnumChatFormatting.GRAY);
        ORANGE = new EnumDyeColor("LIGHT_BLUE", 3, 3, 12, "light_blue", "lightBlue", MapColor.magentaColor, EnumChatFormatting.BLACK);
        LIME = new EnumDyeColor("YELLOW", 4, 4, 11, "yellow", "yellow", MapColor.woodColor, EnumChatFormatting.DARK_GRAY);
        PURPLE = new EnumDyeColor("LIME", 5, 5, 10, "lime", "lime", MapColor.tntColor, EnumChatFormatting.BLUE);
        BLUE = new EnumDyeColor("PINK", 6, 6, 9, "pink", "pink", MapColor.waterColor, EnumChatFormatting.GREEN);
        BROWN = new EnumDyeColor("GRAY", 7, 7, 8, "gray", "gray", MapColor.clothColor, EnumChatFormatting.RESET);
        BLACK = new EnumDyeColor("SILVER", 8, 8, 7, "silver", "silver", MapColor.emeraldColor, EnumChatFormatting.GOLD);
        LIGHT_BLUE = new EnumDyeColor("CYAN", 9, 9, 6, "cyan", "cyan", MapColor.silverColor, EnumChatFormatting.DARK_PURPLE);
        YELLOW = new EnumDyeColor("PURPLE", 10, 10, 5, "purple", "purple", MapColor.obsidianColor, EnumChatFormatting.DARK_BLUE);
        GREEN = new EnumDyeColor("BLUE", 11, 11, 4, "blue", "blue", MapColor.ironColor, EnumChatFormatting.AQUA);
        WHITE = new EnumDyeColor("BROWN", 12, 12, 3, "brown", "brown", MapColor.purpleColor, EnumChatFormatting.DARK_GREEN);
        MAGENTA = new EnumDyeColor("GREEN", 13, 13, 2, "green", "green", MapColor.iceColor, EnumChatFormatting.ITALIC);
        PINK = new EnumDyeColor("RED", 14, 14, 1, "red", "red", MapColor.snowColor, EnumChatFormatting.UNDERLINE);
        SILVER = new EnumDyeColor("BLACK", 15, 15, 0, "black", "black", MapColor.netherrackColor, EnumChatFormatting.LIGHT_PURPLE);
        EnumDyeColor[] enumDyeColorArray = new EnumDyeColor[16];
        enumDyeColorArray[0] = RED;
        enumDyeColorArray[1] = GRAY;
        enumDyeColorArray[2] = CYAN;
        enumDyeColorArray[3] = ORANGE;
        enumDyeColorArray[4] = LIME;
        enumDyeColorArray[5] = PURPLE;
        enumDyeColorArray[6] = BLUE;
        enumDyeColorArray[7] = BROWN;
        enumDyeColorArray[8] = BLACK;
        enumDyeColorArray[9] = LIGHT_BLUE;
        enumDyeColorArray[10] = YELLOW;
        enumDyeColorArray[11] = GREEN;
        enumDyeColorArray[12] = WHITE;
        enumDyeColorArray[13] = MAGENTA;
        enumDyeColorArray[14] = PINK;
        enumDyeColorArray[15] = SILVER;
        META_LOOKUP = enumDyeColorArray;
        DYE_DMG_LOOKUP = new EnumDyeColor[EnumDyeColor.values().length];
        $VALUES = new EnumDyeColor[EnumDyeColor.values().length];
        EnumDyeColor[] enumDyeColorArray2 = EnumDyeColor.values();
        int n2 = enumDyeColorArray2.length;
        int n3 = n = 0;
        while (n3 < n2) {
            EnumDyeColor a;
            EnumDyeColor.DYE_DMG_LOOKUP[a.getMetadata()] = a = enumDyeColorArray2[n];
            EnumDyeColor.$VALUES[a.getDyeDamage()] = a;
            n3 = ++n;
        }
    }

    public static EnumDyeColor valueOf(String a) {
        return Enum.valueOf(EnumDyeColor.class, a);
    }

    public int getMetadata() {
        EnumDyeColor a;
        return a.dyeDamage;
    }

    public MapColor getMapColor() {
        EnumDyeColor a;
        return a.mapColor;
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private EnumDyeColor(String string, String string2, MapColor mapColor, EnumChatFormatting enumChatFormatting) {
        void var8_6;
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        void var2_-1;
        void var1_-1;
        EnumDyeColor a6;
        EnumDyeColor enumDyeColor = a6;
        EnumDyeColor enumDyeColor2 = a6;
        EnumDyeColor enumDyeColor3 = a6;
        enumDyeColor3.dyeDamage = a5;
        enumDyeColor3.meta = a4;
        enumDyeColor2.name = a3;
        enumDyeColor2.unlocalizedName = a2;
        enumDyeColor.mapColor = a;
        enumDyeColor.chatColor = var8_6;
    }

    public int getDyeDamage() {
        EnumDyeColor a;
        return a.meta;
    }

    public static EnumDyeColor byDyeDamage(int a) {
        if (a < 0 || a >= $VALUES.length) {
            a = 0;
        }
        return $VALUES[a];
    }

    public static EnumDyeColor[] values() {
        return (EnumDyeColor[])META_LOOKUP.clone();
    }

    public static EnumDyeColor byMetadata(int a) {
        if (a < 0 || a >= DYE_DMG_LOOKUP.length) {
            a = 0;
        }
        return DYE_DMG_LOOKUP[a];
    }

    @Override
    public String getName() {
        EnumDyeColor a;
        return a.unlocalizedName;
    }
}

