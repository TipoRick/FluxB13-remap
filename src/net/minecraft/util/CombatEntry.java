/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.util;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.DamageSource;
import net.minecraft.util.IChatComponent;

public class CombatEntry {
    private final float damage;
    private final float health;
    private final String field_94566_e;
    private final float fallDistance;
    private final DamageSource damageSrc;
    private final int field_94567_b;

    public String func_94562_g() {
        CombatEntry a;
        return a.field_94566_e;
    }

    public DamageSource getDamageSrc() {
        CombatEntry a;
        return a.damageSrc;
    }

    public float func_94563_c() {
        CombatEntry a;
        if (a.damageSrc == DamageSource.inWall) {
            return Float.MAX_VALUE;
        }
        return a.fallDistance;
    }

    public boolean isLivingDamageSrc() {
        CombatEntry a;
        return a.damageSrc.getSourceOfDamage() instanceof EntityLivingBase;
    }

    public static String method2279(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getClassName()).append(stackTraceElement.getMethodName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = 3 << 3 ^ (3 ^ 5);
        int cfr_ignored_0 = 3 << 3 ^ (2 ^ 5);
        int n5 = 2 << 3 ^ 4;
        int n6 = n = string.length() - 1;
        int n7 = n3;
        String string2 = string;
        while (n7 >= 0) {
            int n8 = n3--;
            cArray[n8] = (char)(n5 ^ (a.charAt(n8) ^ string2.charAt(n)));
            if (n3 < 0) break;
            int n9 = n3--;
            char c = cArray[n9] = (char)(n4 ^ (a.charAt(n9) ^ string2.charAt(n)));
            if (--n < 0) {
                n = n6;
            }
            n7 = n3;
        }
        return new String(cArray);
    }

    public IChatComponent getDamageSrcDisplayName() {
        CombatEntry a;
        if (a.getDamageSrc().getSourceOfDamage() == null) {
            return null;
        }
        return a.getDamageSrc().getSourceOfDamage().getDisplayName();
    }

    /*
     * WARNING - void declaration
     */
    public CombatEntry(DamageSource damageSource, int n, float f, float f2, String string, float f3) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        CombatEntry a6;
        CombatEntry combatEntry = a6;
        CombatEntry combatEntry2 = a6;
        CombatEntry combatEntry3 = a6;
        combatEntry3.damageSrc = a5;
        combatEntry3.field_94567_b = a4;
        combatEntry2.damage = a3;
        combatEntry2.health = a2;
        combatEntry.field_94566_e = a;
        combatEntry.fallDistance = f3;
    }

    public float getDamageAmount() {
        CombatEntry a;
        return a.damage;
    }
}

