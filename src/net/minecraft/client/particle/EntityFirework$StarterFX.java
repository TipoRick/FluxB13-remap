/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.particle;

import net.minecraft.client.Minecraft;
import net.minecraft.client.particle.EffectRenderer;
import net.minecraft.client.particle.EntityFX;
import net.minecraft.client.particle.EntityFirework$OverlayFX;
import net.minecraft.client.particle.EntityFirework$SparkFX;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemDye;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class EntityFirework$StarterFX
extends EntityFX {
    public boolean twinkle;
    private final EffectRenderer theEffectRenderer;
    private int fireworkAge;
    private NBTTagList fireworkExplosions;

    @Override
    public void renderParticle(WorldRenderer a, Entity a2, float a3, float a4, float a5, float a6, float a7, float a8) {
    }

    /*
     * WARNING - void declaration
     */
    public EntityFirework$StarterFX(World world, double d, double d2, double d3, double d4, double d5, double d6, EffectRenderer effectRenderer, NBTTagCompound nBTTagCompound) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        void a6;
        void a7;
        void a8;
        EntityFirework$StarterFX a9;
        EntityFirework$StarterFX entityFirework$StarterFX = a9;
        EntityFirework$StarterFX entityFirework$StarterFX2 = a9;
        super((World)a8, (double)a7, (double)a6, (double)a5, 0.0, 0.0, 0.0);
        a9.posY = a4;
        entityFirework$StarterFX2.motionZ = a3;
        entityFirework$StarterFX2.prevPosX = a2;
        entityFirework$StarterFX.theEffectRenderer = a;
        entityFirework$StarterFX.particleTextureIndexX = 8;
        if (nBTTagCompound != null) {
            int a10;
            void a11;
            a9.fireworkExplosions = a11.getTagList("Explosions", 10);
            if (a9.fireworkExplosions.getTagType() == 0) {
                a9.fireworkExplosions = null;
                return;
            }
            a9.particleTextureIndexX = a9.fireworkExplosions.getTagType() * 2 - 1;
            int n = a10 = 0;
            while (n < a9.fireworkExplosions.getTagType()) {
                if (a9.fireworkExplosions.getCompoundTagAt(a10).getBoolean("Flicker")) {
                    a9.twinkle = true;
                    a9.particleTextureIndexX += 15;
                    return;
                }
                n = ++a10;
            }
        }
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void onUpdate() {
        int a;
        EntityFirework$StarterFX a2;
        if (a2.fireworkAge == 0 && a2.fireworkExplosions != null) {
            EntityFirework$StarterFX entityFirework$StarterFX = a2;
            a = entityFirework$StarterFX.func_92037_i();
            boolean a3 = false;
            if (entityFirework$StarterFX.fireworkExplosions.getTagType() >= 3) {
                a3 = true;
            } else {
                int a4;
                int n = a4 = 0;
                while (n < a2.fireworkExplosions.getTagType()) {
                    NBTTagCompound a5 = a2.fireworkExplosions.getCompoundTagAt(a4);
                    if (a5.getByte("Type") == 1) {
                        a3 = true;
                        break;
                    }
                    n = ++a4;
                }
            }
            String a6 = new StringBuilder().insert(0, "fireworks.").append(a3 ? "largeBlast" : "blast").append(a != 0 ? "_far" : "").toString();
            EntityFirework$StarterFX entityFirework$StarterFX2 = a2;
            entityFirework$StarterFX2.worldObj.playSound(entityFirework$StarterFX2.particleTextureJitterX, a2.motionY, a2.posZ, a6, 20.0f, 0.95f + a2.particleGravity.nextFloat() * 0.1f, true);
        }
        if (a2.fireworkAge % 2 == 0 && a2.fireworkExplosions != null) {
            if (a2.fireworkAge / 2 < a2.fireworkExplosions.getTagType()) {
                void a7;
                int[] nArray;
                EntityFirework$StarterFX entityFirework$StarterFX = a2;
                a = entityFirework$StarterFX.fireworkAge / 2;
                NBTTagCompound a8 = entityFirework$StarterFX.fireworkExplosions.getCompoundTagAt(a);
                byte a9 = a8.getByte("Type");
                boolean a10 = a8.getBoolean("Trail");
                boolean a11 = a8.getBoolean("Flicker");
                int[] a12 = a8.getIntArray("Colors");
                int[] a13 = a8.getIntArray("FadeColors");
                if (a12.length == 0) {
                    int[] nArray2 = new int[1];
                    nArray2[0] = ItemDye.dyeColors[0];
                    a12 = nArray2;
                }
                if (a9 == 1) {
                    nArray = a12;
                    a2.createBall(0.5, 4, a12, a13, a10, a11);
                } else if (a9 == 2) {
                    double[][] dArrayArray = new double[6][];
                    double[] dArray = new double[2];
                    dArray[0] = 0.0;
                    dArray[1] = 1.0;
                    dArrayArray[0] = dArray;
                    double[] dArray2 = new double[2];
                    dArray2[0] = 0.3455;
                    dArray2[1] = 0.309;
                    dArrayArray[1] = dArray2;
                    double[] dArray3 = new double[2];
                    dArray3[0] = 0.9511;
                    dArray3[1] = 0.309;
                    dArrayArray[2] = dArray3;
                    double[] dArray4 = new double[2];
                    dArray4[0] = 0.3795918367346939;
                    dArray4[1] = -0.12653061224489795;
                    dArrayArray[3] = dArray4;
                    double[] dArray5 = new double[2];
                    dArray5[0] = 0.6122448979591837;
                    dArray5[1] = -0.8040816326530612;
                    dArrayArray[4] = dArray5;
                    double[] dArray6 = new double[2];
                    dArray6[0] = 0.0;
                    dArray6[1] = -0.35918367346938773;
                    dArrayArray[5] = dArray6;
                    a2.createShaped(0.5, dArrayArray, a12, a13, a10, a11, false);
                    nArray = a12;
                } else if (a9 == 3) {
                    double[][] dArrayArray = new double[12][];
                    double[] dArray = new double[2];
                    dArray[0] = 0.0;
                    dArray[1] = 0.2;
                    dArrayArray[0] = dArray;
                    double[] dArray7 = new double[2];
                    dArray7[0] = 0.2;
                    dArray7[1] = 0.2;
                    dArrayArray[1] = dArray7;
                    double[] dArray8 = new double[2];
                    dArray8[0] = 0.2;
                    dArray8[1] = 0.6;
                    dArrayArray[2] = dArray8;
                    double[] dArray9 = new double[2];
                    dArray9[0] = 0.6;
                    dArray9[1] = 0.6;
                    dArrayArray[3] = dArray9;
                    double[] dArray10 = new double[2];
                    dArray10[0] = 0.6;
                    dArray10[1] = 0.2;
                    dArrayArray[4] = dArray10;
                    double[] dArray11 = new double[2];
                    dArray11[0] = 0.2;
                    dArray11[1] = 0.2;
                    dArrayArray[5] = dArray11;
                    double[] dArray12 = new double[2];
                    dArray12[0] = 0.2;
                    dArray12[1] = 0.0;
                    dArrayArray[6] = dArray12;
                    double[] dArray13 = new double[2];
                    dArray13[0] = 0.4;
                    dArray13[1] = 0.0;
                    dArrayArray[7] = dArray13;
                    double[] dArray14 = new double[2];
                    dArray14[0] = 0.4;
                    dArray14[1] = -0.6;
                    dArrayArray[8] = dArray14;
                    double[] dArray15 = new double[2];
                    dArray15[0] = 0.2;
                    dArray15[1] = -0.6;
                    dArrayArray[9] = dArray15;
                    double[] dArray16 = new double[2];
                    dArray16[0] = 0.2;
                    dArray16[1] = -0.4;
                    dArrayArray[10] = dArray16;
                    double[] dArray17 = new double[2];
                    dArray17[0] = 0.0;
                    dArray17[1] = -0.4;
                    dArrayArray[11] = dArray17;
                    a2.createShaped(0.5, dArrayArray, a12, a13, a10, a11, true);
                    nArray = a12;
                } else if (a9 == 4) {
                    nArray = a12;
                    a2.createBurst(a12, a13, a10, a11);
                } else {
                    a2.createBall(0.25, 2, a12, a13, a10, a11);
                    nArray = a12;
                }
                int a14 = nArray[0];
                float a15 = (float)((a14 & 0xFF0000) >> 16) / 255.0f;
                float a16 = (float)((a14 & 0xFF00) >> 8) / 255.0f;
                float a17 = (float)((a14 & 0xFF) >> 0) / 255.0f;
                EntityFirework$StarterFX entityFirework$StarterFX3 = a2;
                EntityFirework$OverlayFX entityFirework$OverlayFX = new EntityFirework$OverlayFX(entityFirework$StarterFX3.worldObj, entityFirework$StarterFX3.particleTextureJitterX, a2.motionY, a2.posZ);
                a7.setRBGColorF(a15, a16, a17);
                a2.theEffectRenderer.moveToAlphaLayer((EntityFX)a7);
            }
        }
        EntityFirework$StarterFX entityFirework$StarterFX = a2;
        ++entityFirework$StarterFX.fireworkAge;
        if (entityFirework$StarterFX.fireworkAge > a2.particleTextureIndexX) {
            if (a2.twinkle) {
                a = a2.func_92037_i();
                String a18 = new StringBuilder().insert(0, "fireworks.").append(a != 0 ? "twinkle_far" : "twinkle").toString();
                EntityFirework$StarterFX entityFirework$StarterFX4 = a2;
                entityFirework$StarterFX4.worldObj.playSound(entityFirework$StarterFX4.particleTextureJitterX, a2.motionY, a2.posZ, a18, 20.0f, 0.9f + a2.particleGravity.nextFloat() * 0.15f, true);
            }
            a2.preparePlayerToSpawn();
        }
    }

    private void createBurst(int[] a, int[] a2, boolean a3, boolean a4) {
        int a5;
        EntityFirework$StarterFX a6;
        EntityFirework$StarterFX entityFirework$StarterFX = a6;
        double a7 = entityFirework$StarterFX.particleGravity.nextGaussian() * 0.05;
        double a8 = entityFirework$StarterFX.particleGravity.nextGaussian() * 0.05;
        int n = a5 = 0;
        while (true) {
            if (n >= 70) break;
            EntityFirework$StarterFX entityFirework$StarterFX2 = a6;
            double a9 = entityFirework$StarterFX2.posY * 0.5 + a6.particleGravity.nextGaussian() * 0.15 + a7;
            EntityFirework$StarterFX entityFirework$StarterFX3 = a6;
            double a10 = entityFirework$StarterFX2.prevPosX * 0.5 + entityFirework$StarterFX3.particleGravity.nextGaussian() * 0.15 + a8;
            double a11 = entityFirework$StarterFX3.motionZ * 0.5 + a6.particleGravity.nextDouble() * 0.5;
            entityFirework$StarterFX2.createParticle(entityFirework$StarterFX2.particleTextureJitterX, a6.motionY, a6.posZ, a9, a11, a10, a, a2, a3, a4);
            n = ++a5;
        }
    }

    /*
     * WARNING - void declaration
     */
    private void createBall(double a, int a2, int[] a3, int[] a4, boolean a5, boolean a6) {
        int a7;
        EntityFirework$StarterFX a8;
        EntityFirework$StarterFX entityFirework$StarterFX = a8;
        double a9 = entityFirework$StarterFX.particleTextureJitterX;
        double a10 = entityFirework$StarterFX.motionY;
        double a11 = entityFirework$StarterFX.posZ;
        int n = a7 = -a2;
        while (n <= a2) {
            int n2 = -a2;
            while (n2 <= a2) {
                int a12;
                int n3 = -a2;
                while (n3 <= a2) {
                    void a13;
                    int a14;
                    double a15 = (double)a12 + (a8.particleGravity.nextDouble() - a8.particleGravity.nextDouble()) * 0.5;
                    double a16 = (double)a7 + (a8.particleGravity.nextDouble() - a8.particleGravity.nextDouble()) * 0.5;
                    double a17 = (double)a14 + (a8.particleGravity.nextDouble() - a8.particleGravity.nextDouble()) * 0.5;
                    double d = a15;
                    double d2 = a16;
                    double d3 = a17;
                    double d4 = (double)MathHelper.sqrt_double(d * d + d2 * d2 + d3 * d3) / a + a8.particleGravity.nextGaussian() * 0.05;
                    a8.createParticle(a9, a10, a11, a15 / a13, a16 / a13, a17 / a13, a3, a4, a5, a6);
                    if (a7 != -a2 && a7 != a2 && a12 != -a2 && a12 != a2) {
                        a14 += a2 * 2 - 1;
                    }
                    n3 = ++a14;
                }
                n2 = ++a12;
            }
            n = ++a7;
        }
    }

    /*
     * WARNING - void declaration
     */
    private void createShaped(double a, double[][] a2, int[] a3, int[] a4, boolean a5, boolean a6, boolean a7) {
        int a8;
        EntityFirework$StarterFX a9;
        double a10 = a2[0][0];
        double a11 = a2[0][1];
        EntityFirework$StarterFX entityFirework$StarterFX = a9;
        entityFirework$StarterFX.createParticle(entityFirework$StarterFX.particleTextureJitterX, a9.motionY, a9.posZ, a10 * a, a11 * a, 0.0, a3, a4, a5, a6);
        float a12 = entityFirework$StarterFX.particleGravity.nextFloat() * (float)Math.PI;
        double a13 = a7 ? 0.034 : 0.34;
        int n = a8 = 0;
        while (true) {
            int a14;
            if (n >= 3) break;
            double a15 = (double)a12 + (double)((float)a8 * (float)Math.PI) * a13;
            double a16 = a10;
            double a17 = a11;
            int n2 = a14 = 1;
            while (n2 < a2.length) {
                double a18;
                double a19 = a2[a14][0];
                double a20 = a2[a14][1];
                double d = a18 = 0.25;
                while (d <= 1.0) {
                    double a21;
                    void a22;
                    double d2 = a16;
                    double d3 = (d2 + (a19 - d2) * a18) * a;
                    double d4 = a17;
                    double a23 = (d4 + (a20 - d4) * a18) * a;
                    void a24 = a22 * Math.sin(a15);
                    a22 *= Math.cos(a15);
                    double d5 = a21 = -1.0;
                    while (d5 <= 1.0) {
                        EntityFirework$StarterFX entityFirework$StarterFX2 = a9;
                        entityFirework$StarterFX2.createParticle(a9.particleTextureJitterX, entityFirework$StarterFX2.motionY, a9.posZ, (double)(a22 * a21), a23, (double)(a24 * a21), a3, a4, a5, a6);
                        d5 = a21 + 2.0;
                    }
                    d = a18 + 0.25;
                }
                a16 = a19;
                a17 = a20;
                n2 = ++a14;
            }
            n = ++a8;
        }
    }

    @Override
    public int getFXLayer() {
        return 0;
    }

    /*
     * WARNING - void declaration
     */
    private void createParticle(double a, double a2, double a3, double a4, double a5, double a6, int[] a7, int[] a8, boolean a9, boolean a10) {
        void a11;
        void a12;
        EntityFirework$StarterFX a13;
        EntityFirework$SparkFX entityFirework$SparkFX = new EntityFirework$SparkFX(a13.worldObj, a, a2, a3, a4, a5, a6, a13.theEffectRenderer);
        void v0 = a12;
        a12.setAlphaF(0.99f);
        v0.setTrail(a9);
        v0.setTwinkle(a10);
        int n = a13.particleGravity.nextInt(a7.length);
        a12.setFadeColour(a7[a11]);
        if (a8 != null && a8.length > 0) {
            a12.setColour(a8[a13.particleGravity.nextInt(a8.length)]);
        }
        a13.theEffectRenderer.moveToAlphaLayer((EntityFX)a12);
    }

    private boolean func_92037_i() {
        EntityFirework$StarterFX a;
        Minecraft a2 = Minecraft.getMinecraft();
        if (a2 == null || a2.getRenderViewEntity() == null || a2.getRenderViewEntity().getDistanceSq(a.particleTextureJitterX, a.motionY, a.posZ) >= 256.0) {
            return true;
        }
        return false;
    }
}

