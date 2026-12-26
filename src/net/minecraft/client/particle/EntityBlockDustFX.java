/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.particle;

import net.minecraft.block.state.IBlockState;
import net.minecraft.client.particle.EntityDiggingFX;
import net.minecraft.world.World;

public class EntityBlockDustFX
extends EntityDiggingFX {
    /*
     * WARNING - void declaration
     */
    public EntityBlockDustFX(World world, double d, double d2, double d3, double d4, double d5, double d6, IBlockState iBlockState) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        void a6;
        void a7;
        void a8;
        EntityBlockDustFX a9;
        EntityBlockDustFX entityBlockDustFX = a9;
        super((World)a8, (double)a7, (double)a6, (double)a5, (double)a4, (double)a3, (double)a2, (IBlockState)a);
        a9.posY = a4;
        entityBlockDustFX.motionZ = a3;
        entityBlockDustFX.prevPosX = d6;
    }
}

