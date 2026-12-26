/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.particle;

import net.minecraft.client.particle.EntityRainFX;
import net.minecraft.world.World;

public class EntitySplashFX
extends EntityRainFX {
    /*
     * WARNING - void declaration
     */
    public EntitySplashFX(World world, double d, double d2, double d3, double d4, double d5, double d6) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        void a6;
        EntitySplashFX a7;
        EntitySplashFX entitySplashFX = a7;
        super((World)a6, (double)a5, (double)a4, (double)a3);
        entitySplashFX.particleGravity = 0.04f;
        entitySplashFX.entityInit();
        if (d5 == 0.0 && (a2 != 0.0 || a != 0.0)) {
            void a8;
            EntitySplashFX entitySplashFX2 = a7;
            entitySplashFX2.posY = a2;
            entitySplashFX2.motionZ = a8 + 0.1;
            a7.prevPosX = a;
        }
    }
}

