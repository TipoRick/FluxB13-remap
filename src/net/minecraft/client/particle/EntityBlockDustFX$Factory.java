/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.particle;

import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.particle.EntityBlockDustFX;
import net.minecraft.client.particle.EntityFX;
import net.minecraft.client.particle.IParticleFactory;
import net.minecraft.world.World;

public class EntityBlockDustFX$Factory
implements IParticleFactory {
    @Override
    public EntityFX getEntityFX(int a, World a2, double a3, double a4, double a5, double a6, double a7, double a8, int ... a9) {
        IBlockState a10 = Block.getStateFromMeta(a9[0]);
        if (a10.getBlock().getLightValue() == -1) {
            return null;
        }
        return new EntityBlockDustFX(a2, a3, a4, a5, a6, a7, a8, a10).func_174845_l();
    }

    public EntityBlockDustFX$Factory() {
        EntityBlockDustFX$Factory a;
    }
}

