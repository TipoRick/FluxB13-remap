/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.monster;

import net.minecraft.entity.monster.EntityZombie;
import net.minecraft.entity.passive.IAnimals;
import today.flux.misc.Class3017;

public class EntityZombie$GroupData
implements IAnimals {
    public boolean isChild;
    public boolean isVillager;
    public final EntityZombie field_142047_c;

    /*
     * WARNING - void declaration
     */
    private EntityZombie$GroupData(EntityZombie entityZombie, boolean bl, boolean bl2) {
        void a;
        void a2;
        EntityZombie$GroupData a3;
        EntityZombie$GroupData entityZombie$GroupData = a3;
        EntityZombie$GroupData entityZombie$GroupData2 = a3;
        a3.field_142047_c = a2;
        entityZombie$GroupData2.isVillager = false;
        entityZombie$GroupData2.isChild = false;
        entityZombie$GroupData.isVillager = a;
        entityZombie$GroupData.isChild = bl2;
    }

    public EntityZombie$GroupData(EntityZombie a, boolean a2, boolean a3, Class3017 a4) {
        a5(a, a2, a3);
        EntityZombie$GroupData a5;
    }
}

