/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 *  com.google.common.base.Predicates
 */
package net.minecraft.entity.ai;

import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import net.minecraft.block.BlockTallGrass;
import net.minecraft.block.BlockTallGrass$EnumType;
import net.minecraft.block.state.pattern.BlockStateHelper;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class EntityAIEatGrass
extends EntityAIBase {
    private World entityWorld;
    private static final Predicate field_179505_b;
    public int eatingGrassTimer;
    private EntityLiving grassEaterEntity;

    @Override
    public void startExecuting() {
        EntityAIEatGrass a;
        this.eatingGrassTimer = 40;
        EntityAIEatGrass entityAIEatGrass = a;
        this.entityWorld.setEntityState(entityAIEatGrass.grassEaterEntity, (byte)10);
        entityAIEatGrass.grassEaterEntity.getNavigator().onUpdateNavigation();
    }

    public static void resetTask() {
        field_179505_b = BlockStateHelper.forBlock(Blocks.tallgrass).where(BlockTallGrass.TYPE, Predicates.equalTo((Object)BlockTallGrass$EnumType.DEAD_BUSH));
    }

    @Override
    public void updateTask() {
        a.eatingGrassTimer = 0;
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

    public int getEatingGrassTimer() {
        EntityAIEatGrass a;
        return a.eatingGrassTimer;
    }

    @Override
    public boolean shouldExecute() {
        EntityAIEatGrass a;
        if (a.eatingGrassTimer > 0) {
            return true;
        }
        return false;
    }

    @Override
    public boolean continueExecuting() {
        EntityAIEatGrass a;
        if (a.grassEaterEntity.getRNG().nextInt(a.grassEaterEntity.isChild() ? 50 : 1000) != 0) {
            return false;
        }
        BlockPos a2 = new BlockPos((double)a.grassEaterEntity.bodyHelper, a.grassEaterEntity.entityLivingToAttack, a.grassEaterEntity.limbSwingAmount);
        if (field_179505_b.apply((Object)a.entityWorld.getBlockState(a2))) {
            return true;
        }
        if (a.entityWorld.getBlockState(a2.up()).getBlock() == Blocks.grass) {
            return true;
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    public EntityAIEatGrass(EntityLiving entityLiving) {
        void a;
        EntityAIEatGrass a2;
        a2.grassEaterEntity = a;
        a2.entityWorld = a2.grassEaterEntity.worldObj;
        a2.setMutexBits(7);
    }
}

