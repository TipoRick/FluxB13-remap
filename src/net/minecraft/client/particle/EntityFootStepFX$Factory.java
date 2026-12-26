/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.particle;

import net.minecraft.client.Minecraft;
import net.minecraft.client.particle.EntityFX;
import net.minecraft.client.particle.EntityFootStepFX;
import net.minecraft.client.particle.IParticleFactory;
import net.minecraft.world.World;

public class EntityFootStepFX$Factory
implements IParticleFactory {
    @Override
    public EntityFX getEntityFX(int a, World a2, double a3, double a4, double a5, double a6, double a7, double a8, int ... a9) {
        return new EntityFootStepFX(Minecraft.getMinecraft().getTextureManager(), a2, a3, a4, a5);
    }

    public EntityFootStepFX$Factory() {
        EntityFootStepFX$Factory a;
    }
}

