/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world;

import net.minecraft.util.MathHelper;
import net.minecraft.world.EnumDifficulty;

public class DifficultyInstance {
    private final EnumDifficulty worldDifficulty;
    private final float additionalDifficulty;

    public float getAdditionalDifficulty() {
        DifficultyInstance a;
        if (a.additionalDifficulty < 2.0f) {
            return 0.0f;
        }
        if (a.additionalDifficulty > 4.0f) {
            return 1.0f;
        }
        return (a.additionalDifficulty - 2.0f) / 2.0f;
    }

    public float getClampedAdditionalDifficulty() {
        DifficultyInstance a;
        return a.additionalDifficulty;
    }

    public DifficultyInstance(EnumDifficulty a, long a2, long a3, float a4) {
        DifficultyInstance a5;
        a5.worldDifficulty = a;
        a5.additionalDifficulty = a5.calculateAdditionalDifficulty(a5.worldDifficulty, a2, a3, a4);
    }

    private float calculateAdditionalDifficulty(EnumDifficulty a, long a2, long a3, float a4) {
        if (a == EnumDifficulty.PEACEFUL) {
            return 0.0f;
        }
        boolean a5 = a == EnumDifficulty.HARD;
        float a6 = 0.75f;
        float a7 = MathHelper.clamp_float(((float)a2 + -72000.0f) / 1440000.0f, 0.0f, 1.0f) * 0.25f;
        a6 += a7;
        float a8 = 0.0f;
        a8 = 0.0f + MathHelper.clamp_float((float)a3 / 3600000.0f, 0.0f, 1.0f) * (a5 ? 1.0f : 0.75f);
        a8 += MathHelper.clamp_float(a4 * 0.25f, 0.0f, a7);
        if (a == EnumDifficulty.NORMAL) {
            a8 *= 0.5f;
        }
        return (float)a.getDifficultyId() * (a6 += a8);
    }

    public static String method3296(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = (3 ^ 5) << 4 ^ 1;
        int cfr_ignored_0 = 5 << 3 ^ 4;
        int n4 = n2;
        int n5 = 4 << 4;
        while (n4 >= 0) {
            int n6 = n2--;
            cArray[n6] = (char)(a.charAt(n6) ^ n5);
            if (n2 < 0) break;
            int n7 = n2--;
            cArray[n7] = (char)(a.charAt(n7) ^ n3);
            n4 = n2;
        }
        return new String(cArray);
    }
}

