/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.particle;

import net.minecraft.client.particle.EntityBreakingFX;
import net.minecraft.client.particle.EntityFX;
import net.minecraft.client.particle.IParticleFactory;
import net.minecraft.init.Items;
import net.minecraft.world.World;

public class EntityBreakingFX$SnowballFactory
implements IParticleFactory {
    public EntityBreakingFX$SnowballFactory() {
        EntityBreakingFX$SnowballFactory a;
    }

    @Override
    public EntityFX getEntityFX(int a, World a2, double a3, double a4, double a5, double a6, double a7, double a8, int ... a9) {
        return new EntityBreakingFX(a2, a3, a4, a5, Items.stone_hoe);
    }
}

