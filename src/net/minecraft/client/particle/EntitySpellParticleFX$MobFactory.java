/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.particle;

import net.minecraft.client.particle.EntityFX;
import net.minecraft.client.particle.EntitySpellParticleFX;
import net.minecraft.client.particle.IParticleFactory;
import net.minecraft.world.World;

public class EntitySpellParticleFX$MobFactory
implements IParticleFactory {
    @Override
    public EntityFX getEntityFX(int a, World a2, double a3, double a4, double a5, double a6, double a7, double a8, int ... a9) {
        EntitySpellParticleFX entitySpellParticleFX = new EntitySpellParticleFX(a2, a3, a4, a5, a6, a7, a8);
        entitySpellParticleFX.setRBGColorF((float)a6, (float)a7, (float)a8);
        return entitySpellParticleFX;
    }

    public EntitySpellParticleFX$MobFactory() {
        EntitySpellParticleFX$MobFactory a;
    }
}

