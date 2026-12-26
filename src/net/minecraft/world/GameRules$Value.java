/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world;

import net.minecraft.world.GameRules$ValueType;

public class GameRules$Value {
    private double valueDouble;
    private final GameRules.ValueType type;
    private String valueString;
    private int valueInteger;
    private boolean valueBoolean;

    public GameRules.ValueType getType() {
        GameRules$Value a;
        return a.type;
    }

    /*
     * WARNING - void declaration
     */
    public GameRules$Value(String string, GameRules.ValueType valueType) {
        void a;
        GameRules$Value a2;
        a2.type = a;
        a2.setValue(string);
    }

    public boolean getBoolean() {
        GameRules$Value a;
        return a.valueBoolean;
    }

    public int getInt() {
        GameRules$Value a;
        return a.valueInteger;
    }

    public String getString() {
        GameRules$Value a;
        return a.valueString;
    }

    /*
     * Unable to fully structure code
     */
    public void setValue(String a) {
        a.valueString = a;
        if (a.valueString != null) {
            if (a.equals("false")) {
                a.valueBoolean = false;
                return;
            }
            if (a.equals("true")) {
                a.valueBoolean = true;
                return;
            }
        }
        a.valueBoolean = Boolean.parseBoolean(a);
        a.valueInteger = a.valueBoolean ? 1 : 0;
        try {
            a.valueInteger = Integer.parseInt(a);
            v0 = a;
            ** GOTO lbl22
        }
        catch (NumberFormatException var2_2) {
            try {
                v0 = a;
lbl22:
                // 2 sources

                v0.valueDouble = Double.parseDouble(a);
                return;
            }
            catch (NumberFormatException var2_3) {
                return;
            }
        }
    }
}

