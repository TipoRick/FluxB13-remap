/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.particle;

import net.minecraft.block.Block;
import net.minecraft.client.particle.EntityDiggingFX;
import net.minecraft.client.particle.EntityFX;
import net.minecraft.client.particle.IParticleFactory;
import net.minecraft.world.World;

public class EntityDiggingFX$Factory
implements IParticleFactory {
    @Override
    public EntityFX getEntityFX(int a, World a2, double a3, double a4, double a5, double a6, double a7, double a8, int ... a9) {
        return new EntityDiggingFX(a2, a3, a4, a5, a6, a7, a8, Block.getStateFromMeta(a9[0])).func_174845_l();
    }

    public EntityDiggingFX$Factory() {
        EntityDiggingFX$Factory a;
    }
}

