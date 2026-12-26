/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.item;

public final class EntityPainting$EnumArt
extends Enum {
    public static final /* enum */ EntityPainting$EnumArt KEBAB;
    public static final int field_180001_A;
    public final int sizeX;
    public static final /* enum */ EntityPainting$EnumArt AZTEC;
    public static final /* enum */ EntityPainting$EnumArt ALBAN;
    public final String title;
    public static final /* enum */ EntityPainting$EnumArt AZTEC_2;
    public static final /* enum */ EntityPainting$EnumArt BOMB;
    public static final /* enum */ EntityPainting$EnumArt PLANT;
    public static final /* enum */ EntityPainting$EnumArt WASTELAND;
    public static final /* enum */ EntityPainting$EnumArt POOL;
    public static final /* enum */ EntityPainting$EnumArt COURBET;
    public final int sizeY;
    public static final /* enum */ EntityPainting$EnumArt SEA;
    public static final /* enum */ EntityPainting$EnumArt SUNSET;
    public static final /* enum */ EntityPainting$EnumArt CREEBET;
    public static final /* enum */ EntityPainting$EnumArt WANDERER;
    public static final /* enum */ EntityPainting$EnumArt GRAHAM;
    public static final /* enum */ EntityPainting$EnumArt MATCH;
    public static final /* enum */ EntityPainting$EnumArt BUST;
    public static final /* enum */ EntityPainting$EnumArt STAGE;
    public static final /* enum */ EntityPainting$EnumArt VOID;
    private static final EntityPainting$EnumArt[] $VALUES;
    public static final /* enum */ EntityPainting$EnumArt SKULL_AND_ROSES;
    public final int offsetX;
    public static final /* enum */ EntityPainting$EnumArt WITHER;
    public static final /* enum */ EntityPainting$EnumArt FIGHTERS;
    public static final /* enum */ EntityPainting$EnumArt POINTER;
    public static final /* enum */ EntityPainting$EnumArt PIGSCENE;
    public static final /* enum */ EntityPainting$EnumArt BURNING_SKULL;
    public static final /* enum */ EntityPainting$EnumArt SKELETON;
    public static final /* enum */ EntityPainting$EnumArt DONKEY_KONG;
    public final int offsetY;

    public static EntityPainting$EnumArt valueOf(String a) {
        return Enum.valueOf(EntityPainting$EnumArt.class, a);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private EntityPainting$EnumArt(int n, int n2, int n3) {
        void var7_5;
        void a;
        void a2;
        void a3;
        void a4;
        void var2_-1;
        void var1_-1;
        EntityPainting$EnumArt a5;
        EntityPainting$EnumArt entityPainting$EnumArt = a5;
        EntityPainting$EnumArt entityPainting$EnumArt2 = a5;
        a5.title = a4;
        entityPainting$EnumArt2.sizeY = a3;
        entityPainting$EnumArt2.offsetX = a2;
        entityPainting$EnumArt.sizeX = a;
        entityPainting$EnumArt.offsetY = var7_5;
    }

    public static EntityPainting$EnumArt[] values() {
        return (EntityPainting$EnumArt[])$VALUES.clone();
    }

    static {
        AZTEC = new EntityPainting$EnumArt("KEBAB", 0, "Kebab", 16, 16, 0, 0);
        POOL = new EntityPainting$EnumArt("AZTEC", 1, "Aztec", 16, 16, 16, 0);
        ALBAN = new EntityPainting$EnumArt("ALBAN", 2, "Alban", 16, 16, 32, 0);
        BUST = new EntityPainting$EnumArt("AZTEC_2", 3, "Aztec2", 16, 16, 48, 0);
        KEBAB = new EntityPainting$EnumArt("BOMB", 4, "Bomb", 16, 16, 64, 0);
        SUNSET = new EntityPainting$EnumArt("PLANT", 5, "Plant", 16, 16, 80, 0);
        VOID = new EntityPainting$EnumArt("WASTELAND", 6, "Wasteland", 16, 16, 96, 0);
        SKULL_AND_ROSES = new EntityPainting$EnumArt("POOL", 7, "Pool", 32, 16, 0, 32);
        PLANT = new EntityPainting$EnumArt("COURBET", 8, "Courbet", 32, 16, 32, 32);
        STAGE = new EntityPainting$EnumArt("SEA", 9, "Sea", 32, 16, 64, 32);
        SKELETON = new EntityPainting$EnumArt("SUNSET", 10, "Sunset", 32, 16, 96, 32);
        GRAHAM = new EntityPainting$EnumArt("CREEBET", 11, "Creebet", 32, 16, 128, 32);
        SEA = new EntityPainting$EnumArt("WANDERER", 12, "Wanderer", 16, 32, 0, 64);
        COURBET = new EntityPainting$EnumArt("GRAHAM", 13, "Graham", 16, 32, 16, 64);
        BURNING_SKULL = new EntityPainting$EnumArt("MATCH", 14, "Match", 32, 32, 0, 128);
        WASTELAND = new EntityPainting$EnumArt("BUST", 15, "Bust", 32, 32, 32, 128);
        WANDERER = new EntityPainting$EnumArt("STAGE", 16, "Stage", 32, 32, 64, 128);
        POINTER = new EntityPainting$EnumArt("VOID", 17, "Void", 32, 32, 96, 128);
        BOMB = new EntityPainting$EnumArt("SKULL_AND_ROSES", 18, "SkullAndRoses", 32, 32, 128, 128);
        AZTEC_2 = new EntityPainting$EnumArt("WITHER", 19, "Wither", 32, 32, 160, 128);
        FIGHTERS = new EntityPainting$EnumArt("FIGHTERS", 20, "Fighters", 64, 32, 0, 96);
        WITHER = new EntityPainting$EnumArt("POINTER", 21, "Pointer", 64, 64, 0, 192);
        PIGSCENE = new EntityPainting$EnumArt("PIGSCENE", 22, "Pigscene", 64, 64, 64, 192);
        MATCH = new EntityPainting$EnumArt("BURNING_SKULL", 23, "BurningSkull", 64, 64, 128, 192);
        CREEBET = new EntityPainting$EnumArt("SKELETON", 24, "Skeleton", 64, 48, 192, 64);
        DONKEY_KONG = new EntityPainting$EnumArt("DONKEY_KONG", 25, "DonkeyKong", 64, 48, 192, 112);
        EntityPainting$EnumArt[] entityPainting$EnumArtArray = new EntityPainting$EnumArt[26];
        entityPainting$EnumArtArray[0] = AZTEC;
        entityPainting$EnumArtArray[1] = POOL;
        entityPainting$EnumArtArray[2] = ALBAN;
        entityPainting$EnumArtArray[3] = BUST;
        entityPainting$EnumArtArray[4] = KEBAB;
        entityPainting$EnumArtArray[5] = SUNSET;
        entityPainting$EnumArtArray[6] = VOID;
        entityPainting$EnumArtArray[7] = SKULL_AND_ROSES;
        entityPainting$EnumArtArray[8] = PLANT;
        entityPainting$EnumArtArray[9] = STAGE;
        entityPainting$EnumArtArray[10] = SKELETON;
        entityPainting$EnumArtArray[11] = GRAHAM;
        entityPainting$EnumArtArray[12] = SEA;
        entityPainting$EnumArtArray[13] = COURBET;
        entityPainting$EnumArtArray[14] = BURNING_SKULL;
        entityPainting$EnumArtArray[15] = WASTELAND;
        entityPainting$EnumArtArray[16] = WANDERER;
        entityPainting$EnumArtArray[17] = POINTER;
        entityPainting$EnumArtArray[18] = BOMB;
        entityPainting$EnumArtArray[19] = AZTEC_2;
        entityPainting$EnumArtArray[20] = FIGHTERS;
        entityPainting$EnumArtArray[21] = WITHER;
        entityPainting$EnumArtArray[22] = PIGSCENE;
        entityPainting$EnumArtArray[23] = MATCH;
        entityPainting$EnumArtArray[24] = CREEBET;
        entityPainting$EnumArtArray[25] = DONKEY_KONG;
        $VALUES = entityPainting$EnumArtArray;
        field_180001_A = "SkullAndRoses".length();
    }
}

