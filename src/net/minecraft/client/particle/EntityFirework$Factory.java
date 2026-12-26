/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.particle;

import net.minecraft.client.Minecraft;
import net.minecraft.client.particle.EntityFX;
import net.minecraft.client.particle.EntityFirework$SparkFX;
import net.minecraft.client.particle.IParticleFactory;
import net.minecraft.world.World;

public class EntityFirework$Factory
implements IParticleFactory {
    @Override
    public EntityFX getEntityFX(int a, World a2, double a3, double a4, double a5, double a6, double a7, double a8, int ... a9) {
        EntityFirework$SparkFX entityFirework$SparkFX = new EntityFirework$SparkFX(a2, a3, a4, a5, a6, a7, a8, Minecraft.getMinecraft().effectRenderer);
        entityFirework$SparkFX.setAlphaF(0.99f);
        return entityFirework$SparkFX;
    }

    public EntityFirework$Factory() {
        EntityFirework$Factory a;
    }
}

