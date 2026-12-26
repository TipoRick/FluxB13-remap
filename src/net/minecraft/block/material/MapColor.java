/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block.material;

public class MapColor {
    public static final MapColor airColor;
    public static final MapColor grassColor;
    public static final MapColor sandColor;
    public static final MapColor clothColor;
    public static final MapColor tntColor;
    public static final MapColor iceColor;
    public static final MapColor ironColor;
    public final int colorValue;
    public static final MapColor foliageColor;
    public static final MapColor snowColor;
    public static final MapColor[] mapColorArray;
    public static final MapColor clayColor;
    public static final MapColor dirtColor;
    public static final MapColor stoneColor;
    public final int colorIndex;
    public static final MapColor waterColor;
    public static final MapColor woodColor;
    public static final MapColor quartzColor;
    public static final MapColor adobeColor;
    public static final MapColor magentaColor;
    public static final MapColor lightBlueColor;
    public static final MapColor yellowColor;
    public static final MapColor limeColor;
    public static final MapColor pinkColor;
    public static final MapColor grayColor;
    public static final MapColor silverColor;
    public static final MapColor cyanColor;
    public static final MapColor purpleColor;
    public static final MapColor blueColor;
    public static final MapColor brownColor;
    public static final MapColor greenColor;
    public static final MapColor redColor;
    public static final MapColor blackColor;
    public static final MapColor goldColor;
    public static final MapColor diamondColor;
    public static final MapColor lapisColor;
    public static final MapColor emeraldColor;
    public static final MapColor obsidianColor;
    public static final MapColor netherrackColor;

    /*
     * WARNING - void declaration
     */
    private MapColor(int n, int n2) {
        MapColor a;
        if (n >= 0) {
            void a2;
            if (a2 <= 63) {
                void a3;
                MapColor mapColor = a;
                mapColor.colorIndex = a2;
                mapColor.colorValue = a3;
                MapColor.mapColorArray[a2] = a;
                return;
            }
        }
        throw new IndexOutOfBoundsException("Map colour ID must be between 0 and 63 (inclusive)");
    }

    static {
        mapColorArray = new MapColor[64];
        blueColor = new MapColor(0, 0);
        pinkColor = new MapColor(1, 8368696);
        adobeColor = new MapColor(2, 16247203);
        sandColor = new MapColor(3, 0xC7C7C7);
        lightBlueColor = new MapColor(4, 0xFF0000);
        clayColor = new MapColor(5, 0xA0A0FF);
        redColor = new MapColor(6, 0xA7A7A7);
        foliageColor = new MapColor(7, 31744);
        quartzColor = new MapColor(8, 0xFFFFFF);
        yellowColor = new MapColor(9, 10791096);
        cyanColor = new MapColor(10, 9923917);
        stoneColor = new MapColor(11, 0x707070);
        dirtColor = new MapColor(12, 0x4040FF);
        blackColor = new MapColor(13, 9402184);
        limeColor = new MapColor(14, 0xFFFCF5);
        greenColor = new MapColor(15, 14188339);
        diamondColor = new MapColor(16, 11685080);
        magentaColor = new MapColor(17, 6724056);
        woodColor = new MapColor(18, 0xE5E533);
        tntColor = new MapColor(19, 8375321);
        waterColor = new MapColor(20, 15892389);
        clothColor = new MapColor(21, 0x4C4C4C);
        emeraldColor = new MapColor(22, 0x999999);
        silverColor = new MapColor(23, 5013401);
        obsidianColor = new MapColor(24, 8339378);
        ironColor = new MapColor(25, 3361970);
        purpleColor = new MapColor(26, 6704179);
        iceColor = new MapColor(27, 6717235);
        snowColor = new MapColor(28, 0x993333);
        netherrackColor = new MapColor(29, 0x191919);
        grayColor = new MapColor(30, 16445005);
        lapisColor = new MapColor(31, 6085589);
        grassColor = new MapColor(32, 4882687);
        airColor = new MapColor(33, 55610);
        brownColor = new MapColor(34, 8476209);
        goldColor = new MapColor(35, 0x700200);
    }

    public int func_151643_b(int a) {
        MapColor a2;
        int a3 = 220;
        if (a == 3) {
            a3 = 135;
        }
        if (a == 2) {
            a3 = 255;
        }
        if (a == 1) {
            a3 = 220;
        }
        if (a == 0) {
            a3 = 180;
        }
        MapColor mapColor = a2;
        int a4 = (mapColor.colorValue >> 16 & 0xFF) * a3 / 255;
        int a5 = (mapColor.colorValue >> 8 & 0xFF) * a3 / 255;
        int a6 = (mapColor.colorValue & 0xFF) * a3 / 255;
        return 0xFF000000 | a4 << 16 | a5 << 8 | a6;
    }
}

