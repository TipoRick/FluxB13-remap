/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.stats.IStatStringFormat;

public class Minecraft$1
implements IStatStringFormat {
    public final Minecraft field_74532_a;

    public Minecraft$1(Minecraft a) {
        Minecraft$1 a2;
        a2.field_74532_a = a;
    }

    @Override
    public String formatString(String a) {
        try {
            Minecraft$1 a2;
            Object[] objectArray = new Object[1];
            objectArray[0] = GameSettings.getKeyDisplayString(a2.field_74532_a.gameSettings.keyBindStreamCommercials.getKeyCode());
            return String.format(a, objectArray);
        }
        catch (Exception a3) {
            return new StringBuilder().insert(0, "Error: ").append(a3.getLocalizedMessage()).toString();
        }
    }
}

