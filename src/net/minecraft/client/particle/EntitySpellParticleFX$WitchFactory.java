/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.particle;

import net.minecraft.client.particle.EntityFX;
import net.minecraft.client.particle.EntitySpellParticleFX;
import net.minecraft.client.particle.IParticleFactory;
import net.minecraft.world.World;

public class EntitySpellParticleFX$WitchFactory
implements IParticleFactory {
    public EntitySpellParticleFX$WitchFactory() {
        EntitySpellParticleFX$WitchFactory a;
    }

    @Override
    public EntityFX getEntityFX(int a, World a2, double a3, double a4, double a5, double a6, double a7, double a8, int ... a9) {
        EntitySpellParticleFX a10 = new EntitySpellParticleFX(a2, a3, a4, a5, a6, a7, a8);
        a10.setBaseSpellTextureIndex(144);
        float a11 = a2.rand.nextFloat() * 0.5f + 0.35f;
        a10.setRBGColorF(1.0f * a11, 0.0f * a11, 1.0f * a11);
        return a10;
    }
}

