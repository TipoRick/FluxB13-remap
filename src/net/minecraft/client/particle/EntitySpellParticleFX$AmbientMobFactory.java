/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.particle;

import net.minecraft.client.particle.EntityFX;
import net.minecraft.client.particle.EntitySpellParticleFX;
import net.minecraft.client.particle.IParticleFactory;
import net.minecraft.world.World;

public class EntitySpellParticleFX$AmbientMobFactory
implements IParticleFactory {
    /*
     * WARNING - void declaration
     */
    @Override
    public EntityFX getEntityFX(int a, World a2, double a3, double a4, double a5, double a6, double a7, double a8, int ... a9) {
        void a10;
        EntitySpellParticleFX entitySpellParticleFX = new EntitySpellParticleFX(a2, a3, a4, a5, a6, a7, a8);
        void v0 = a10;
        v0.setAlphaF(0.15f);
        v0.setRBGColorF((float)a6, (float)a7, (float)a8);
        return v0;
    }

    public EntitySpellParticleFX$AmbientMobFactory() {
        EntitySpellParticleFX$AmbientMobFactory a;
    }
}

