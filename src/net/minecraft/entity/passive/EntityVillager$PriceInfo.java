/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.passive;

import java.util.Random;
import today.flux.misc.Class2060;

public class EntityVillager$PriceInfo
extends Class2060 {
    public EntityVillager$PriceInfo(int a, int a2) {
        super(a, a2);
        EntityVillager$PriceInfo a3;
    }

    public int getPrice(Random a) {
        EntityVillager$PriceInfo a2;
        if ((Integer)a2.getObject2() >= (Integer)a2.getObject()) {
            return (Integer)a2.getObject2();
        }
        return (Integer)a2.getObject2() + a.nextInt((Integer)a2.getObject() - (Integer)a2.getObject2() + 1);
    }
}

