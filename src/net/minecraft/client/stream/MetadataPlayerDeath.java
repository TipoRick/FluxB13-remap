/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.stream;

import net.minecraft.client.stream.Metadata;
import net.minecraft.entity.EntityLivingBase;

public class MetadataPlayerDeath
extends Metadata {
    /*
     * WARNING - void declaration
     */
    public MetadataPlayerDeath(EntityLivingBase entityLivingBase, EntityLivingBase entityLivingBase2) {
        super.func_152807_a("player_death");
        void a;
        MetadataPlayerDeath a2;
        if (entityLivingBase != null) {
            void a3;
            a2.func_152808_a("player", a3.getSplashSound());
        }
        if (a != null) {
            a2.func_152808_a("killer", a.getSplashSound());
        }
    }
}

