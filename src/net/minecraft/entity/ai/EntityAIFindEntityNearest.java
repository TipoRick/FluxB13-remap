/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.minecraft.entity.ai;

import com.google.common.base.Predicate;
import java.util.Collections;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.ai.EntityAIFindEntityNearest$1;
import net.minecraft.entity.ai.EntityAINearestAttackableTarget$Sorter;
import net.minecraft.entity.ai.attributes.IAttributeInstance;
import net.minecraft.entity.player.EntityPlayerMP;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class EntityAIFindEntityNearest
extends EntityAIBase {
    private Class field_179439_f;
    private static final Logger field_179444_a;
    private EntityLivingBase field_179441_e;
    private final Predicate field_179443_c;
    private EntityLiving field_179442_b;
    private final EntityAINearestAttackableTarget$Sorter field_179440_d;

    public static void startExecuting() {
        field_179444_a = LogManager.getLogger();
    }

    @Override
    public void resetTask() {
        EntityAIFindEntityNearest a;
        EntityAIFindEntityNearest entityAIFindEntityNearest = a;
        this.field_179442_b.setAttackTarget(entityAIFindEntityNearest.field_179441_e);
        super.updateTask();
    }

    public double func_179438_f() {
        EntityAIFindEntityNearest a;
        IAttributeInstance a2 = a.field_179442_b.getEntityAttribute(SharedMonsterAttributes.maxHealth);
        if (a2 == null) {
            return 16.0;
        }
        return a2.getAttributeValue();
    }

    @Override
    public boolean shouldExecute() {
        EntityAIFindEntityNearest a;
        EntityAIFindEntityNearest entityAIFindEntityNearest = a;
        double a2 = entityAIFindEntityNearest.func_179438_f();
        EntityAIFindEntityNearest entityAIFindEntityNearest2 = a;
        double d = a2;
        List a3 = entityAIFindEntityNearest.field_179442_b.worldObj.getEntitiesWithinAABB(entityAIFindEntityNearest2.field_179439_f, entityAIFindEntityNearest2.field_179442_b.getEntityBoundingBox().offset(d, 4.0, d), a.field_179443_c);
        Collections.sort(a3, a.field_179440_d);
        if (a3.isEmpty()) {
            return false;
        }
        a.field_179441_e = (EntityLivingBase)a3.get(0);
        return true;
    }

    public static EntityLiving access$000(EntityAIFindEntityNearest a) {
        return a.field_179442_b;
    }

    /*
     * WARNING - void declaration
     */
    public EntityAIFindEntityNearest(EntityLiving entityLiving, Class clazz) {
        void a;
        void a2;
        EntityAIFindEntityNearest a3;
        EntityAIFindEntityNearest entityAIFindEntityNearest = a3;
        entityAIFindEntityNearest.field_179442_b = a2;
        entityAIFindEntityNearest.field_179439_f = a;
        if (entityLiving instanceof EntityCreature) {
            field_179444_a.warn("Use NearestAttackableTargetGoal.class for PathfinerMob mobs!");
        }
        a3.field_179443_c = new EntityAIFindEntityNearest$1(a3);
        EntityAIFindEntityNearest entityAIFindEntityNearest2 = a3;
        a3.field_179440_d = new EntityAINearestAttackableTarget$Sorter((Entity)a2);
    }

    @Override
    public boolean continueExecuting() {
        double a;
        EntityAIFindEntityNearest a2;
        EntityLivingBase a3 = a2.field_179442_b.getAttackTarget();
        if (a3 == null) {
            return false;
        }
        if (!a3.isPlayerSleeping()) {
            return false;
        }
        EntityAIFindEntityNearest entityAIFindEntityNearest = a2;
        double d = a = entityAIFindEntityNearest.func_179438_f();
        if (entityAIFindEntityNearest.field_179442_b.getDistanceSqToEntity(a3) > d * d) {
            return false;
        }
        if (!(a3 instanceof EntityPlayerMP) || !((EntityPlayerMP)a3).theItemInWorldManager.survivalOrAdventure()) {
            return true;
        }
        return false;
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

