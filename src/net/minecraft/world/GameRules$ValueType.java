/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world;

public final class GameRules$ValueType
extends Enum {
    public static final /* enum */ GameRules$ValueType ANY_VALUE;
    public static final /* enum */ GameRules$ValueType BOOLEAN_VALUE;
    public static final /* enum */ GameRules$ValueType NUMERICAL_VALUE;
    private static final GameRules$ValueType[] $VALUES;
    private static final GameRules$ValueType[] array;

    public static GameRules$ValueType valueOf(String a) {
        return Enum.valueOf(GameRules$ValueType.class, a);
    }

    private GameRules$ValueType() {
        GameRules$ValueType a;
    }

    public static GameRules$ValueType[] values() {
        return (GameRules$ValueType[])$VALUES.clone();
    }

    static {
        BOOLEAN_VALUE = new GameRules$ValueType("ANY_VALUE", 0, "ANY_VALUE", 0);
        NUMERICAL_VALUE = new GameRules$ValueType("BOOLEAN_VALUE", 1, "BOOLEAN_VALUE", 1);
        ANY_VALUE = new GameRules$ValueType("NUMERICAL_VALUE", 2, "NUMERICAL_VALUE", 2);
        GameRules$ValueType[] gameRules$ValueTypeArray = new GameRules$ValueType[3];
        gameRules$ValueTypeArray[0] = BOOLEAN_VALUE;
        gameRules$ValueTypeArray[1] = NUMERICAL_VALUE;
        gameRules$ValueTypeArray[2] = ANY_VALUE;
        $VALUES = gameRules$ValueTypeArray;
        GameRules$ValueType[] gameRules$ValueTypeArray2 = new GameRules$ValueType[3];
        gameRules$ValueTypeArray2[0] = BOOLEAN_VALUE;
        gameRules$ValueTypeArray2[1] = NUMERICAL_VALUE;
        gameRules$ValueTypeArray2[2] = ANY_VALUE;
        array = gameRules$ValueTypeArray2;
    }
}

