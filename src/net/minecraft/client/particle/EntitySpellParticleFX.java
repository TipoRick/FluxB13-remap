/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.particle;

import java.util.Random;
import net.minecraft.client.particle.EntityFX;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class EntitySpellParticleFX
extends EntityFX {
    private static final Random RANDOM;
    private int baseSpellTextureIndex;

    /*
     * WARNING - void declaration
     */
    public EntitySpellParticleFX(World world, double d, double d2, double d3, double d4, double d5, double d6) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        void a6;
        EntitySpellParticleFX a7;
        EntitySpellParticleFX entitySpellParticleFX = a7;
        super((World)a6, (double)a5, (double)a4, (double)a3, 0.5 - RANDOM.nextDouble(), (double)a2, 0.5 - RANDOM.nextDouble());
        entitySpellParticleFX.baseSpellTextureIndex = 128;
        entitySpellParticleFX.motionZ *= (double)0.2f;
        if (d4 == 0.0 && a == 0.0) {
            EntitySpellParticleFX entitySpellParticleFX2 = a7;
            entitySpellParticleFX2.posY *= (double)0.1f;
            entitySpellParticleFX2.prevPosX *= (double)0.1f;
        }
        a7.particleAlpha *= 0.75f;
        a7.particleTextureIndexX = (int)(8.0 / (Math.random() * 0.8 + 0.2));
        a7.particleGreen = false;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void renderParticle(WorldRenderer worldRenderer, Entity entity, float f, float f2, float f3, float f4, float f5, float f6) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        void a6;
        void a7;
        EntitySpellParticleFX a8;
        EntitySpellParticleFX entitySpellParticleFX = a8;
        float a9 = ((float)this.particleMaxAge + a7) / (float)entitySpellParticleFX.particleTextureIndexX * 32.0f;
        a9 = MathHelper.clamp_float(a9, 0.0f, 1.0f);
        super.renderParticle(worldRenderer, (Entity)a6, (float)a7, (float)a5, (float)a4, (float)a3, (float)a2, (float)a);
    }

    public static void onUpdate() {
        RANDOM = new Random();
    }

    public void setBaseSpellTextureIndex(int a) {
        a.baseSpellTextureIndex = a;
    }

    /*
     * Exception decompiling
     */
    static {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * java.lang.IllegalStateException: Invisible function parameters on a non-constructor (or reads of uninitialised local variables).
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.assignSSAIdentifiers(Op02WithProcessedDataAndRefs.java:1631)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.discoverStorageLiveness(Op02WithProcessedDataAndRefs.java:1871)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:461)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }
}

