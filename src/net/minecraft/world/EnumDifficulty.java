/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world;

public final class EnumDifficulty
extends Enum {
    public static final /* enum */ EnumDifficulty PEACEFUL;
    private static final EnumDifficulty[] difficultyEnums;
    public static final /* enum */ EnumDifficulty EASY;
    private static final EnumDifficulty[] $VALUES;
    private final int difficultyId;
    public static final /* enum */ EnumDifficulty NORMAL;
    private final String difficultyResourceKey;
    public static final /* enum */ EnumDifficulty HARD;

    public String getDifficultyResourceKey() {
        EnumDifficulty a;
        return a.difficultyResourceKey;
    }

    public static EnumDifficulty[] values() {
        return (EnumDifficulty[])difficultyEnums.clone();
    }

    public static EnumDifficulty getDifficultyEnum(int a) {
        return $VALUES[a % $VALUES.length];
    }

    public int getDifficultyId() {
        EnumDifficulty a;
        return a.difficultyId;
    }

    public static EnumDifficulty valueOf(String a) {
        return Enum.valueOf(EnumDifficulty.class, a);
    }

    /*
     * WARNING - void declaration
     */
    private EnumDifficulty() {
        void var4_1;
        void a;
        void var2_-1;
        void var1_-1;
        EnumDifficulty a2;
        EnumDifficulty enumDifficulty = a2;
        enumDifficulty.difficultyId = a;
        enumDifficulty.difficultyResourceKey = var4_1;
    }

    static {
        int n;
        PEACEFUL = new EnumDifficulty("PEACEFUL", 0, 0, "options.difficulty.peaceful");
        NORMAL = new EnumDifficulty("EASY", 1, 1, "options.difficulty.easy");
        EASY = new EnumDifficulty("NORMAL", 2, 2, "options.difficulty.normal");
        HARD = new EnumDifficulty("HARD", 3, 3, "options.difficulty.hard");
        EnumDifficulty[] enumDifficultyArray = new EnumDifficulty[4];
        enumDifficultyArray[0] = PEACEFUL;
        enumDifficultyArray[1] = NORMAL;
        enumDifficultyArray[2] = EASY;
        enumDifficultyArray[3] = HARD;
        difficultyEnums = enumDifficultyArray;
        $VALUES = new EnumDifficulty[EnumDifficulty.values().length];
        EnumDifficulty[] enumDifficultyArray2 = EnumDifficulty.values();
        int n2 = enumDifficultyArray2.length;
        int n3 = n = 0;
        while (n3 < n2) {
            EnumDifficulty a;
            EnumDifficulty.$VALUES[a.difficultyId] = a = enumDifficultyArray2[n];
            n3 = ++n;
        }
    }
}

