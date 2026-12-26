/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.ai;

import net.minecraft.entity.EntityCreature;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3;

public class RandomPositionGenerator {
    private static Vec3 staticVector;

    public static Vec3 findRandomTarget(EntityCreature a, int a2, int a3) {
        return RandomPositionGenerator.findRandomTargetBlock(a, a2, a3, null);
    }

    /*
     * WARNING - void declaration
     */
    public static Vec3 findRandomTargetBlockTowards(EntityCreature entityCreature, int n, int n2, Vec3 vec3) {
        void a;
        void a2;
        EntityCreature a3;
        EntityCreature entityCreature2 = a3;
        staticVector = a2.addVector(entityCreature2.bodyHelper, a3.entityLivingToAttack, a3.limbSwingAmount);
        return RandomPositionGenerator.findRandomTargetBlock(entityCreature2, n, (int)a, staticVector);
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

    public static Vec3 findRandomTargetBlockAwayFrom(EntityCreature a, int a2, int a3, Vec3 a4) {
        staticVector = new Vec3(a.bodyHelper, a.entityLivingToAttack, a.limbSwingAmount).crossProduct(a4);
        return RandomPositionGenerator.findRandomTargetBlock(a, a2, a3, staticVector);
    }

    /*
     * Unable to fully structure code
     */
    private static Vec3 findRandomTargetBlock(EntityCreature a, int a, int a, Vec3 a) {
        v0 = a;
        a = v0.getRNG();
        a = false;
        a = 0;
        a = 0;
        a = 0;
        a = -99999.0f;
        if (v0.getCanSpawnHere()) {
            v1 = a;
            a = a.getHomePosition().distanceSq(MathHelper.floor_double(v1.bodyHelper), MathHelper.floor_double(a.entityLivingToAttack), MathHelper.floor_double(a.limbSwingAmount)) + 4.0;
            v2 = a = (double)(v1.getMaximumHomeDistance() + (float)a);
            a = a < v2 * v2;
        } else {
            a = false;
        }
        v3 = a = 0;
        while (true) {
            block10: {
                if (v3 >= 10) break;
                v4 = a;
                a = v4.nextInt(2 * a + 1) - a;
                a = v4.nextInt(2 * a + 1) - a;
                a = v4.nextInt(2 * a + 1) - a;
                if (a != null && !((double)a * a.zCoord + (double)a * a.xCoord >= 0.0)) break block10;
                if (!a.getCanSpawnHere()) ** GOTO lbl70
                if (a <= 1) ** GOTO lbl70
                v5 = a;
                a = v5.getHomePosition();
                v6 = a;
                if (v5.bodyHelper > (double)a.getY()) {
                    a = v6 - a.nextInt(a / 2);
                    v7 = a;
                } else {
                    a = v6 + a.nextInt(a / 2);
                    v7 = a;
                }
                v8 = a;
                if (v7.limbSwingAmount > (double)a.getZ()) {
                    a = v8 - a.nextInt(a / 2);
                    v9 = a;
                } else {
                    a = v8 + a.nextInt(a / 2);
lbl70:
                    // 3 sources

                    v9 = a;
                }
                a = v9 + MathHelper.floor_double(a.bodyHelper);
                a = new BlockPos(a, a += MathHelper.floor_double(a.entityLivingToAttack), a += MathHelper.floor_double(a.limbSwingAmount));
                if (!a || a.isWithinHomeDistanceFromPosition(a)) {
                    a = a.getBlockPathWeight(a);
                    if (v10 > a) {
                        a = a;
                        a = a;
                        a = a;
                        a = a;
                        a = true;
                    }
                }
            }
            v3 = ++a;
        }
        if (a) {
            return new Vec3(a, a, a);
        }
        return null;
    }

    static {
        staticVector = new Vec3(0.0, 0.0, 0.0);
    }
}

