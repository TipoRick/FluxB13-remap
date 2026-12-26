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
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.ai.EntityAIFindEntityNearestPlayer$1;
import net.minecraft.entity.ai.EntityAINearestAttackableTarget$Sorter;
import net.minecraft.entity.ai.attributes.IAttributeInstance;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.scoreboard.Team;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class EntityAIFindEntityNearestPlayer
extends EntityAIBase {
    private final Predicate field_179435_c;
    private static final Logger field_179436_a;
    private EntityLivingBase field_179433_e;
    private final EntityAINearestAttackableTarget$Sorter field_179432_d;
    private EntityLiving field_179434_b;

    @Override
    public void startExecuting() {
        EntityAIFindEntityNearestPlayer a;
        a.field_179434_b.setAttackTarget(null);
        super.updateTask();
    }

    public static void resetTask() {
        field_179436_a = LogManager.getLogger();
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

    public static EntityLiving access$000(EntityAIFindEntityNearestPlayer a) {
        return a.field_179434_b;
    }

    @Override
    public boolean shouldExecute() {
        double a;
        EntityAIFindEntityNearestPlayer a2;
        EntityAIFindEntityNearestPlayer entityAIFindEntityNearestPlayer = a2;
        double d = a = entityAIFindEntityNearestPlayer.func_179431_f();
        List a3 = entityAIFindEntityNearestPlayer.field_179434_b.worldObj.getEntitiesWithinAABB(EntityPlayer.class, a2.field_179434_b.getEntityBoundingBox().offset(d, 4.0, d), a2.field_179435_c);
        Collections.sort(a3, a2.field_179432_d);
        if (a3.isEmpty()) {
            return false;
        }
        a2.field_179433_e = (EntityLivingBase)a3.get(0);
        return true;
    }

    public EntityAIFindEntityNearestPlayer(EntityLiving a) {
        EntityAIFindEntityNearestPlayer a2;
        a2.field_179434_b = a;
        if (a2.field_179434_b instanceof EntityCreature) {
            field_179436_a.warn("Use NearestAttackableTargetGoal.class for PathfinerMob mobs!");
        }
        a2.field_179435_c = new EntityAIFindEntityNearestPlayer$1(a2);
        EntityAIFindEntityNearestPlayer entityAIFindEntityNearestPlayer = a2;
        a2.field_179432_d = new EntityAINearestAttackableTarget$Sorter(a);
    }

    public double func_179431_f() {
        EntityAIFindEntityNearestPlayer a;
        IAttributeInstance a2 = a.field_179434_b.getEntityAttribute(SharedMonsterAttributes.maxHealth);
        if (a2 == null) {
            return 16.0;
        }
        return a2.getAttributeValue();
    }

    @Override
    public boolean continueExecuting() {
        double a;
        EntityAIFindEntityNearestPlayer a2;
        EntityLivingBase a3 = a2.field_179434_b.getAttackTarget();
        if (a3 == null) {
            return false;
        }
        if (!a3.isPlayerSleeping()) {
            return false;
        }
        if (a3 instanceof EntityPlayer && ((EntityPlayer)a3).capabilities.allowFlying) {
            return false;
        }
        Team a4 = a2.field_179434_b.getTeam();
        Team a5 = a3.getTeam();
        if (a4 != null && a5 == a4) {
            return false;
        }
        EntityAIFindEntityNearestPlayer entityAIFindEntityNearestPlayer = a2;
        double d = a = entityAIFindEntityNearestPlayer.func_179431_f();
        if (entityAIFindEntityNearestPlayer.field_179434_b.getDistanceSqToEntity(a3) > d * d) {
            return false;
        }
        if (!(a3 instanceof EntityPlayerMP) || !((EntityPlayerMP)a3).theItemInWorldManager.survivalOrAdventure()) {
            return true;
        }
        return false;
    }
}

