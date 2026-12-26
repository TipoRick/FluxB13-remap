/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.monster;

import java.util.Random;
import net.minecraft.entity.passive.IAnimals;
import net.minecraft.potion.Potion;

public class EntitySpider$GroupData
implements IAnimals {
    public int potionEffectId;

    public void func_111104_a(Random a) {
        int a2 = a.nextInt(5);
        if (a2 <= 1) {
            a.potionEffectId = Potion.harm.id;
            return;
        }
        if (a2 <= 2) {
            a.potionEffectId = Potion.waterBreathing.id;
            return;
        }
        if (a2 <= 3) {
            a.potionEffectId = Potion.regeneration.id;
            return;
        }
        if (a2 <= 4) {
            a.potionEffectId = Potion.resistance.id;
        }
    }

    public EntitySpider$GroupData() {
        EntitySpider$GroupData a;
    }
}

