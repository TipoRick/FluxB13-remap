/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity;

import net.minecraft.stats.StatBase;
import net.minecraft.stats.StatList;

public class EntityList$EntityEggInfo {
    public final int spawnedID;
    public final StatBase field_151512_d;
    public final StatBase field_151513_e;
    public final int primaryColor;
    public final int secondaryColor;

    public EntityList$EntityEggInfo(int a, int a2, int a3) {
        EntityList$EntityEggInfo a4;
        a4.primaryColor = a;
        a4.spawnedID = a2;
        a4.secondaryColor = a3;
        a4.field_151512_d = StatList.getStatKillEntity(a4);
        a4.field_151513_e = StatList.getStatEntityKilledBy(a4);
    }
}

