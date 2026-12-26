/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.tileentity;

import net.minecraft.block.BlockFlower$EnumFlowerType;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;

public final class TileEntityBanner$EnumBannerPattern
extends Enum {
    public static final /* enum */ TileEntityBanner$EnumBannerPattern BASE;
    public static final /* enum */ TileEntityBanner$EnumBannerPattern SQUARE_BOTTOM_LEFT;
    public static final /* enum */ TileEntityBanner$EnumBannerPattern SQUARE_BOTTOM_RIGHT;
    private String patternName;
    public static final /* enum */ TileEntityBanner$EnumBannerPattern SQUARE_TOP_LEFT;
    private ItemStack patternCraftingStack;
    public static final /* enum */ TileEntityBanner$EnumBannerPattern SQUARE_TOP_RIGHT;
    public static final /* enum */ TileEntityBanner$EnumBannerPattern STRIPE_BOTTOM;
    private String[] craftingLayers;
    public static final /* enum */ TileEntityBanner$EnumBannerPattern STRIPE_TOP;
    public static final /* enum */ TileEntityBanner$EnumBannerPattern STRIPE_LEFT;
    private static final TileEntityBanner$EnumBannerPattern[] $VALUES;
    public static final /* enum */ TileEntityBanner$EnumBannerPattern STRIPE_RIGHT;
    public static final /* enum */ TileEntityBanner$EnumBannerPattern STRIPE_CENTER;
    public static final /* enum */ TileEntityBanner$EnumBannerPattern STRIPE_MIDDLE;
    public static final /* enum */ TileEntityBanner$EnumBannerPattern STRIPE_DOWNRIGHT;
    public static final /* enum */ TileEntityBanner$EnumBannerPattern STRIPE_DOWNLEFT;
    private String patternID;
    public static final /* enum */ TileEntityBanner$EnumBannerPattern STRIPE_SMALL;
    public static final /* enum */ TileEntityBanner$EnumBannerPattern CROSS;
    public static final /* enum */ TileEntityBanner$EnumBannerPattern STRAIGHT_CROSS;
    public static final /* enum */ TileEntityBanner$EnumBannerPattern TRIANGLE_BOTTOM;
    public static final /* enum */ TileEntityBanner$EnumBannerPattern TRIANGLE_TOP;
    public static final /* enum */ TileEntityBanner$EnumBannerPattern TRIANGLES_BOTTOM;
    public static final /* enum */ TileEntityBanner$EnumBannerPattern TRIANGLES_TOP;
    public static final /* enum */ TileEntityBanner$EnumBannerPattern DIAGONAL_LEFT;
    public static final /* enum */ TileEntityBanner$EnumBannerPattern DIAGONAL_RIGHT;
    public static final /* enum */ TileEntityBanner$EnumBannerPattern DIAGONAL_LEFT_MIRROR;
    public static final /* enum */ TileEntityBanner$EnumBannerPattern DIAGONAL_RIGHT_MIRROR;
    public static final /* enum */ TileEntityBanner$EnumBannerPattern CIRCLE_MIDDLE;
    public static final /* enum */ TileEntityBanner$EnumBannerPattern RHOMBUS_MIDDLE;
    public static final /* enum */ TileEntityBanner$EnumBannerPattern HALF_VERTICAL;
    public static final /* enum */ TileEntityBanner$EnumBannerPattern HALF_HORIZONTAL;
    public static final /* enum */ TileEntityBanner$EnumBannerPattern HALF_VERTICAL_MIRROR;
    public static final /* enum */ TileEntityBanner$EnumBannerPattern HALF_HORIZONTAL_MIRROR;
    public static final /* enum */ TileEntityBanner$EnumBannerPattern BORDER;
    public static final /* enum */ TileEntityBanner$EnumBannerPattern CURLY_BORDER;
    public static final /* enum */ TileEntityBanner$EnumBannerPattern CREEPER;
    public static final /* enum */ TileEntityBanner$EnumBannerPattern GRADIENT;
    public static final /* enum */ TileEntityBanner$EnumBannerPattern GRADIENT_UP;
    public static final /* enum */ TileEntityBanner$EnumBannerPattern BRICKS;
    public static final /* enum */ TileEntityBanner$EnumBannerPattern SKULL;
    public static final /* enum */ TileEntityBanner$EnumBannerPattern FLOWER;
    public static final /* enum */ TileEntityBanner$EnumBannerPattern MOJANG;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private TileEntityBanner$EnumBannerPattern(ItemStack itemStack) {
        a3((String)var1_-1, (int)var2_-1, (String)a2, (String)a);
        void var5_3;
        void a;
        void a2;
        void var2_-1;
        void var1_-1;
        TileEntityBanner$EnumBannerPattern a3;
        a3.patternCraftingStack = var5_3;
    }

    public String getPatternName() {
        TileEntityBanner$EnumBannerPattern a;
        return a.patternID;
    }

    /*
     * WARNING - void declaration
     */
    private TileEntityBanner$EnumBannerPattern() {
        void a;
        void a2;
        void var2_-1;
        void var1_-1;
        TileEntityBanner$EnumBannerPattern a3;
        a3.craftingLayers = new String[3];
        TileEntityBanner$EnumBannerPattern tileEntityBanner$EnumBannerPattern = a3;
        tileEntityBanner$EnumBannerPattern.patternName = a2;
        tileEntityBanner$EnumBannerPattern.patternID = a;
    }

    public String[] getCraftingLayers() {
        TileEntityBanner$EnumBannerPattern a;
        return a.craftingLayers;
    }

    public boolean hasValidCrafting() {
        TileEntityBanner$EnumBannerPattern a;
        if (a.patternCraftingStack != null) {
            return true;
        }
        return false;
    }

    public static TileEntityBanner$EnumBannerPattern[] values() {
        return (TileEntityBanner$EnumBannerPattern[])$VALUES.clone();
    }

    static {
        HALF_VERTICAL = new TileEntityBanner$EnumBannerPattern("BASE", 0, "base", "b");
        CURLY_BORDER = new TileEntityBanner$EnumBannerPattern("SQUARE_BOTTOM_LEFT", 1, "square_bottom_left", "bl", "   ", "   ", "#  ");
        TRIANGLE_TOP = new TileEntityBanner$EnumBannerPattern("SQUARE_BOTTOM_RIGHT", 2, "square_bottom_right", "br", "   ", "   ", "  #");
        STRIPE_RIGHT = new TileEntityBanner$EnumBannerPattern("SQUARE_TOP_LEFT", 3, "square_top_left", "tl", "#  ", "   ", "   ");
        MOJANG = new TileEntityBanner$EnumBannerPattern("SQUARE_TOP_RIGHT", 4, "square_top_right", "tr", "  #", "   ", "   ");
        DIAGONAL_RIGHT_MIRROR = new TileEntityBanner$EnumBannerPattern("STRIPE_BOTTOM", 5, "stripe_bottom", "bs", "   ", "   ", "###");
        SQUARE_TOP_LEFT = new TileEntityBanner$EnumBannerPattern("STRIPE_TOP", 6, "stripe_top", "ts", "###", "   ", "   ");
        CREEPER = new TileEntityBanner$EnumBannerPattern("STRIPE_LEFT", 7, "stripe_left", "ls", "#  ", "#  ", "#  ");
        CROSS = new TileEntityBanner$EnumBannerPattern("STRIPE_RIGHT", 8, "stripe_right", "rs", "  #", "  #", "  #");
        CIRCLE_MIDDLE = new TileEntityBanner$EnumBannerPattern("STRIPE_CENTER", 9, "stripe_center", "cs", " # ", " # ", " # ");
        STRAIGHT_CROSS = new TileEntityBanner$EnumBannerPattern("STRIPE_MIDDLE", 10, "stripe_middle", "ms", "   ", "###", "   ");
        STRIPE_MIDDLE = new TileEntityBanner$EnumBannerPattern("STRIPE_DOWNRIGHT", 11, "stripe_downright", "drs", "#  ", " # ", "  #");
        DIAGONAL_LEFT_MIRROR = new TileEntityBanner$EnumBannerPattern("STRIPE_DOWNLEFT", 12, "stripe_downleft", "dls", "  #", " # ", "#  ");
        SQUARE_TOP_RIGHT = new TileEntityBanner$EnumBannerPattern("STRIPE_SMALL", 13, "small_stripes", "ss", "# #", "# #", "   ");
        SKULL = new TileEntityBanner$EnumBannerPattern("CROSS", 14, "cross", "cr", "# #", " # ", "# #");
        STRIPE_DOWNLEFT = new TileEntityBanner$EnumBannerPattern("STRAIGHT_CROSS", 15, "straight_cross", "sc", " # ", "###", " # ");
        STRIPE_DOWNRIGHT = new TileEntityBanner$EnumBannerPattern("TRIANGLE_BOTTOM", 16, "triangle_bottom", "bt", "   ", " # ", "# #");
        STRIPE_BOTTOM = new TileEntityBanner$EnumBannerPattern("TRIANGLE_TOP", 17, "triangle_top", "tt", "# #", " # ", "   ");
        STRIPE_SMALL = new TileEntityBanner$EnumBannerPattern("TRIANGLES_BOTTOM", 18, "triangles_bottom", "bts", "   ", "# #", " # ");
        DIAGONAL_LEFT = new TileEntityBanner$EnumBannerPattern("TRIANGLES_TOP", 19, "triangles_top", "tts", " # ", "# #", "   ");
        HALF_HORIZONTAL = new TileEntityBanner$EnumBannerPattern("DIAGONAL_LEFT", 20, "diagonal_left", "ld", "## ", "#  ", "   ");
        GRADIENT = new TileEntityBanner$EnumBannerPattern("DIAGONAL_RIGHT", 21, "diagonal_up_right", "rd", "   ", "  #", " ##");
        STRIPE_TOP = new TileEntityBanner$EnumBannerPattern("DIAGONAL_LEFT_MIRROR", 22, "diagonal_up_left", "lud", "   ", "#  ", "## ");
        HALF_VERTICAL_MIRROR = new TileEntityBanner$EnumBannerPattern("DIAGONAL_RIGHT_MIRROR", 23, "diagonal_right", "rud", " ##", "  #", "   ");
        STRIPE_CENTER = new TileEntityBanner$EnumBannerPattern("CIRCLE_MIDDLE", 24, "circle", "mc", "   ", " # ", "   ");
        BRICKS = new TileEntityBanner$EnumBannerPattern("RHOMBUS_MIDDLE", 25, "rhombus", "mr", " # ", "# #", " # ");
        TRIANGLES_BOTTOM = new TileEntityBanner$EnumBannerPattern("HALF_VERTICAL", 26, "half_vertical", "vh", "## ", "## ", "## ");
        STRIPE_LEFT = new TileEntityBanner$EnumBannerPattern("HALF_HORIZONTAL", 27, "half_horizontal", "hh", "###", "###", "   ");
        TRIANGLE_BOTTOM = new TileEntityBanner$EnumBannerPattern("HALF_VERTICAL_MIRROR", 28, "half_vertical_right", "vhr", " ##", " ##", " ##");
        DIAGONAL_RIGHT = new TileEntityBanner$EnumBannerPattern("HALF_HORIZONTAL_MIRROR", 29, "half_horizontal_bottom", "hhb", "   ", "###", "###");
        RHOMBUS_MIDDLE = new TileEntityBanner$EnumBannerPattern("BORDER", 30, "border", "bo", "###", "# #", "###");
        SQUARE_BOTTOM_LEFT = new TileEntityBanner$EnumBannerPattern("CURLY_BORDER", 31, "curly_border", "cbo", new ItemStack(Blocks.stone_button));
        SQUARE_BOTTOM_RIGHT = new TileEntityBanner$EnumBannerPattern("CREEPER", 32, "creeper", "cre", new ItemStack(Items.record_strad, 1, 4));
        HALF_HORIZONTAL_MIRROR = new TileEntityBanner$EnumBannerPattern("GRADIENT", 33, "gradient", "gra", "# #", " # ", " # ");
        BORDER = new TileEntityBanner$EnumBannerPattern("GRADIENT_UP", 34, "gradient_up", "gru", " # ", " # ", "# #");
        GRADIENT_UP = new TileEntityBanner$EnumBannerPattern("BRICKS", 35, "bricks", "bri", new ItemStack(Blocks.bed));
        TRIANGLES_TOP = new TileEntityBanner$EnumBannerPattern("SKULL", 36, "skull", "sku", new ItemStack(Items.record_strad, 1, 1));
        FLOWER = new TileEntityBanner$EnumBannerPattern("FLOWER", 37, "flower", "flo", new ItemStack(Blocks.red_flower, 1, BlockFlower$EnumFlowerType.RED_TULIP.getMeta()));
        BASE = new TileEntityBanner$EnumBannerPattern("MOJANG", 38, "mojang", "moj", new ItemStack(Items.rabbit, 1, 1));
        TileEntityBanner$EnumBannerPattern[] tileEntityBanner$EnumBannerPatternArray = new TileEntityBanner$EnumBannerPattern[39];
        tileEntityBanner$EnumBannerPatternArray[0] = HALF_VERTICAL;
        tileEntityBanner$EnumBannerPatternArray[1] = CURLY_BORDER;
        tileEntityBanner$EnumBannerPatternArray[2] = TRIANGLE_TOP;
        tileEntityBanner$EnumBannerPatternArray[3] = STRIPE_RIGHT;
        tileEntityBanner$EnumBannerPatternArray[4] = MOJANG;
        tileEntityBanner$EnumBannerPatternArray[5] = DIAGONAL_RIGHT_MIRROR;
        tileEntityBanner$EnumBannerPatternArray[6] = SQUARE_TOP_LEFT;
        tileEntityBanner$EnumBannerPatternArray[7] = CREEPER;
        tileEntityBanner$EnumBannerPatternArray[8] = CROSS;
        tileEntityBanner$EnumBannerPatternArray[9] = CIRCLE_MIDDLE;
        tileEntityBanner$EnumBannerPatternArray[10] = STRAIGHT_CROSS;
        tileEntityBanner$EnumBannerPatternArray[11] = STRIPE_MIDDLE;
        tileEntityBanner$EnumBannerPatternArray[12] = DIAGONAL_LEFT_MIRROR;
        tileEntityBanner$EnumBannerPatternArray[13] = SQUARE_TOP_RIGHT;
        tileEntityBanner$EnumBannerPatternArray[14] = SKULL;
        tileEntityBanner$EnumBannerPatternArray[15] = STRIPE_DOWNLEFT;
        tileEntityBanner$EnumBannerPatternArray[16] = STRIPE_DOWNRIGHT;
        tileEntityBanner$EnumBannerPatternArray[17] = STRIPE_BOTTOM;
        tileEntityBanner$EnumBannerPatternArray[18] = STRIPE_SMALL;
        tileEntityBanner$EnumBannerPatternArray[19] = DIAGONAL_LEFT;
        tileEntityBanner$EnumBannerPatternArray[20] = HALF_HORIZONTAL;
        tileEntityBanner$EnumBannerPatternArray[21] = GRADIENT;
        tileEntityBanner$EnumBannerPatternArray[22] = STRIPE_TOP;
        tileEntityBanner$EnumBannerPatternArray[23] = HALF_VERTICAL_MIRROR;
        tileEntityBanner$EnumBannerPatternArray[24] = STRIPE_CENTER;
        tileEntityBanner$EnumBannerPatternArray[25] = BRICKS;
        tileEntityBanner$EnumBannerPatternArray[26] = TRIANGLES_BOTTOM;
        tileEntityBanner$EnumBannerPatternArray[27] = STRIPE_LEFT;
        tileEntityBanner$EnumBannerPatternArray[28] = TRIANGLE_BOTTOM;
        tileEntityBanner$EnumBannerPatternArray[29] = DIAGONAL_RIGHT;
        tileEntityBanner$EnumBannerPatternArray[30] = RHOMBUS_MIDDLE;
        tileEntityBanner$EnumBannerPatternArray[31] = SQUARE_BOTTOM_LEFT;
        tileEntityBanner$EnumBannerPatternArray[32] = SQUARE_BOTTOM_RIGHT;
        tileEntityBanner$EnumBannerPatternArray[33] = HALF_HORIZONTAL_MIRROR;
        tileEntityBanner$EnumBannerPatternArray[34] = BORDER;
        tileEntityBanner$EnumBannerPatternArray[35] = GRADIENT_UP;
        tileEntityBanner$EnumBannerPatternArray[36] = TRIANGLES_TOP;
        tileEntityBanner$EnumBannerPatternArray[37] = FLOWER;
        tileEntityBanner$EnumBannerPatternArray[38] = BASE;
        $VALUES = tileEntityBanner$EnumBannerPatternArray;
    }

    public static TileEntityBanner$EnumBannerPattern getPatternByID(String a) {
        int n;
        TileEntityBanner$EnumBannerPattern[] tileEntityBanner$EnumBannerPatternArray = TileEntityBanner$EnumBannerPattern.values();
        int n2 = tileEntityBanner$EnumBannerPatternArray.length;
        int n3 = n = 0;
        while (n3 < n2) {
            TileEntityBanner$EnumBannerPattern a2 = tileEntityBanner$EnumBannerPatternArray[n];
            if (a2.patternID.equals(a)) {
                return a2;
            }
            n3 = ++n;
        }
        return null;
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private TileEntityBanner$EnumBannerPattern(String a, String a2, String a3) {
        void a4;
        void a5;
        void var2_-1;
        void var1_-1;
        TileEntityBanner$EnumBannerPattern a6;
        TileEntityBanner$EnumBannerPattern tileEntityBanner$EnumBannerPattern = a6;
        tileEntityBanner$EnumBannerPattern((String)var1_-1, (int)var2_-1, a, a2);
        tileEntityBanner$EnumBannerPattern.craftingLayers[0] = a3;
        tileEntityBanner$EnumBannerPattern.craftingLayers[1] = a5;
        tileEntityBanner$EnumBannerPattern.craftingLayers[2] = a4;
    }

    public static TileEntityBanner$EnumBannerPattern valueOf(String a) {
        return Enum.valueOf(TileEntityBanner$EnumBannerPattern.class, a);
    }

    public ItemStack getCraftingStack() {
        TileEntityBanner$EnumBannerPattern a;
        return a.patternCraftingStack;
    }

    public boolean hasCraftingStack() {
        block3: {
            block2: {
                TileEntityBanner$EnumBannerPattern a;
                if (a.patternCraftingStack != null) break block2;
                if (a.craftingLayers[0] == null) break block3;
            }
            return true;
        }
        return false;
    }

    public String getPatternID() {
        TileEntityBanner$EnumBannerPattern a;
        return a.patternName;
    }
}

