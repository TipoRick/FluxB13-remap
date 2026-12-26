/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.particle;

import net.minecraft.client.particle.EntityCrit2FX;
import net.minecraft.client.particle.EntityFX;
import net.minecraft.client.particle.IParticleFactory;
import net.minecraft.world.World;

public class EntityCrit2FX$MagicFactory
implements IParticleFactory {
    public EntityCrit2FX$MagicFactory() {
        EntityCrit2FX$MagicFactory a;
    }

    @Override
    public EntityFX getEntityFX(int a, World a2, double a3, double a4, double a5, double a6, double a7, double a8, int ... a9) {
        EntityCrit2FX a10;
        EntityCrit2FX entityCrit2FX = a10 = new EntityCrit2FX(a2, a3, a4, a5, a6, a7, a8);
        a10.setRBGColorF(a10.getAlpha() * 0.3f, entityCrit2FX.getBlueColorF() * 0.8f, a10.getRedColorF());
        entityCrit2FX.entityInit();
        return a10;
    }
}

