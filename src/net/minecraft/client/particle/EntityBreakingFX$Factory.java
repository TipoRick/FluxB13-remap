/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.particle;

import net.minecraft.client.particle.EntityBreakingFX;
import net.minecraft.client.particle.EntityFX;
import net.minecraft.client.particle.IParticleFactory;
import net.minecraft.item.Item;
import net.minecraft.world.World;

public class EntityBreakingFX$Factory
implements IParticleFactory {
    public EntityBreakingFX$Factory() {
        EntityBreakingFX$Factory a;
    }

    @Override
    public EntityFX getEntityFX(int a, World a2, double a3, double a4, double a5, double a6, double a7, double a8, int ... a9) {
        int a10 = a9.length > 1 ? a9[1] : 0;
        return new EntityBreakingFX(a2, a3, a4, a5, a6, a7, a8, Item.getItemById(a9[0]), a10);
    }
}

