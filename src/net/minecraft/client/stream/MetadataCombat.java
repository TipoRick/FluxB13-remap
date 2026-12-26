/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.stream;

import net.minecraft.client.stream.Metadata;
import net.minecraft.entity.EntityLivingBase;

public class MetadataCombat
extends Metadata {
    /*
     * WARNING - void declaration
     */
    public MetadataCombat(EntityLivingBase entityLivingBase, EntityLivingBase entityLivingBase2) {
        void a;
        void a2;
        MetadataCombat a3;
        MetadataCombat metadataCombat = a3;
        super.func_152807_a("player_combat");
        metadataCombat.func_152808_a("player", a2.getSplashSound());
        if (entityLivingBase2 != null) {
            a3.func_152808_a("primary_opponent", a.getSplashSound());
        }
        if (a != null) {
            a3("Combat between " + a2.getSplashSound() + " and " + a.getSplashSound());
            return;
        }
        a3(new StringBuilder().insert(0, "Combat between ").append(a2.getSplashSound()).append(" and others").toString());
    }
}

