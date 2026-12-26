/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.particle;

import net.minecraft.client.particle.EntityAuraFX;
import net.minecraft.client.particle.EntityFX;
import net.minecraft.client.particle.IParticleFactory;
import net.minecraft.world.World;

public class EntityAuraFX$HappyVillagerFactory
implements IParticleFactory {
    public EntityAuraFX$HappyVillagerFactory() {
        EntityAuraFX$HappyVillagerFactory a;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public EntityFX getEntityFX(int a, World a2, double a3, double a4, double a5, double a6, double a7, double a8, int ... a9) {
        void a10;
        EntityAuraFX entityAuraFX = new EntityAuraFX(a2, a3, a4, a5, a6, a7, a8);
        void v0 = a10;
        v0.setParticleTextureIndex(82);
        v0.setRBGColorF(1.0f, 1.0f, 1.0f);
        return v0;
    }
}

