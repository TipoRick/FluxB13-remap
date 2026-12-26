/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity;

import java.util.UUID;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.ai.EntityAIMoveTowardsRestriction;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public abstract class EntityCreature
extends EntityLiving {
    public static final AttributeModifier FLEEING_SPEED_MODIFIER;
    private float maximumHomeDistance;
    public static final UUID FLEEING_SPEED_MODIFIER_UUID;
    private EntityAIBase aiBase;
    private BlockPos homePosition;
    private boolean isMovementAITaskSet;

    /*
     * WARNING - void declaration
     */
    public EntityCreature(World world) {
        void a;
        EntityCreature a2;
        EntityCreature entityCreature = a2;
        super((World)a);
        entityCreature.homePosition = BlockPos.ORIGIN;
        entityCreature.maximumHomeDistance = -1.0f;
        EntityCreature entityCreature2 = a2;
        entityCreature.aiBase = new EntityAIMoveTowardsRestriction(a2, 1.0);
    }

    public BlockPos getHomePosition() {
        EntityCreature a;
        return a.homePosition;
    }

    public boolean isWithinHomeDistanceFromPosition(BlockPos a) {
        EntityCreature a2;
        if (a2.maximumHomeDistance == -1.0f) {
            return true;
        }
        EntityCreature entityCreature = a2;
        if (a2.homePosition.distanceSq(a) < (double)(entityCreature.maximumHomeDistance * entityCreature.maximumHomeDistance)) {
            return true;
        }
        return false;
    }

    @Override
    public boolean getCanSpawnHere() {
        EntityCreature a;
        if (a.maximumHomeDistance != -1.0f) {
            return true;
        }
        return false;
    }

    public void detachHome() {
        a.maximumHomeDistance = -1.0f;
    }

    public void func_142017_o(float a) {
    }

    public float getMaximumHomeDistance() {
        EntityCreature a;
        return a.maximumHomeDistance;
    }

    public static void updateLeashedState() {
        FLEEING_SPEED_MODIFIER_UUID = UUID.fromString("E199AD21-BA8A-4C53-8D13-6182D5C69D3A");
        FLEEING_SPEED_MODIFIER = new AttributeModifier(FLEEING_SPEED_MODIFIER_UUID, "Fleeing speed bonus", 2.0, 2).setSaved(false);
    }

    public boolean hasPath() {
        EntityCreature a;
        EntityCreature entityCreature = this;
        EntityCreature entityCreature2 = a;
        return entityCreature2.isWithinHomeDistanceFromPosition(new BlockPos(entityCreature2));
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

    /*
     * WARNING - void declaration
     */
    public void setHomePosAndDistance(BlockPos blockPos, int n) {
        void a;
        EntityCreature a2;
        EntityCreature entityCreature = a2;
        entityCreature.homePosition = a;
        entityCreature.maximumHomeDistance = n;
    }

    public boolean isWithinHomeDistanceCurrentPosition() {
        EntityCreature a;
        if (!a.navigator.canNavigate()) {
            return true;
        }
        return false;
    }

    public boolean hasHome() {
        EntityCreature a;
        if (super.getLeashed()) {
            EntityCreature entityCreature = a;
            EntityCreature entityCreature2 = a;
            BlockPos blockPos = new BlockPos(entityCreature2.bodyHelper, a.getEntityBoundingBox().minZ, a.limbSwingAmount);
            if (entityCreature2.getBlockPathWeight(blockPos) >= 0.0f) {
                return true;
            }
        }
        return false;
    }

    public float getBlockPathWeight(BlockPos a) {
        return 0.0f;
    }
}

