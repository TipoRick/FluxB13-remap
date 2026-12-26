/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 */
package net.minecraft.entity.monster;

import com.google.common.base.Predicate;
import java.util.Collections;
import java.util.List;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAINearestAttackableTarget;
import net.minecraft.entity.monster.EntityEnderman;
import net.minecraft.entity.player.EntityPlayer;

public class EntityEnderman$AIFindPlayer
extends EntityAINearestAttackableTarget {
    private EntityPlayer player;
    private EntityEnderman enderman;
    private int field_179450_h;
    private int field_179451_i;

    /*
     * WARNING - void declaration
     */
    public EntityEnderman$AIFindPlayer(EntityEnderman entityEnderman) {
        super((EntityCreature)a, EntityPlayer.class, true);
        void a;
        EntityEnderman$AIFindPlayer a2;
        a2.enderman = entityEnderman;
    }

    @Override
    public boolean shouldExecute() {
        EntityEnderman$AIFindPlayer a;
        if (a.player != null) {
            EntityEnderman$AIFindPlayer entityEnderman$AIFindPlayer = a;
            if (!EntityEnderman.access$100(entityEnderman$AIFindPlayer.enderman, entityEnderman$AIFindPlayer.player)) {
                return false;
            }
            EntityEnderman.access$202(a.enderman, true);
            EntityEnderman$AIFindPlayer entityEnderman$AIFindPlayer2 = a;
            entityEnderman$AIFindPlayer2.enderman.faceEntity(entityEnderman$AIFindPlayer2.player, 10.0f, 10.0f);
            return true;
        }
        return super.continueExecuting();
    }

    @Override
    public void startExecuting() {
        EntityEnderman$AIFindPlayer a;
        EntityEnderman$AIFindPlayer entityEnderman$AIFindPlayer = a;
        entityEnderman$AIFindPlayer.player = null;
        entityEnderman$AIFindPlayer.enderman.setScreaming(false);
        entityEnderman$AIFindPlayer.enderman.getEntityAttribute(SharedMonsterAttributes.knockbackResistance).applyModifier(EntityEnderman.access$000());
        super.resetTask();
    }

    @Override
    public boolean continueExecuting() {
        double a;
        EntityEnderman$AIFindPlayer a2;
        EntityEnderman$AIFindPlayer entityEnderman$AIFindPlayer = a2;
        double d = a = entityEnderman$AIFindPlayer.getTargetDistance();
        List a3 = ((EntityCreature)((Object)entityEnderman$AIFindPlayer.player)).worldObj.getEntitiesWithinAABB(EntityPlayer.class, a2.player.getEntityBoundingBox().offset(d, 4.0, d), (Predicate)a2.field_179450_h);
        Collections.sort(a3, a2.field_179451_i);
        if (a3.isEmpty()) {
            return false;
        }
        a2.player = (EntityPlayer)a3.get(0);
        return true;
    }

    @Override
    public void resetTask() {
        EntityEnderman$AIFindPlayer a;
        EntityEnderman$AIFindPlayer entityEnderman$AIFindPlayer = a;
        entityEnderman$AIFindPlayer.field_179451_i = 5;
        entityEnderman$AIFindPlayer.field_179450_h = 0;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Override
    public void updateTask() {
        block8: {
            block7: {
                if (a.player == null) break block7;
                if (--a.field_179451_i <= 0) {
                    v0 = a;
                    a.enderman = a.player;
                    v0.player = null;
                    super.startExecuting();
                    v0.enderman.playSound("mob.endermen.stare", 1.0f, 1.0f);
                    v0.enderman.setScreaming(true);
                    v0.enderman.getEntityAttribute(SharedMonsterAttributes.knockbackResistance).removeModifier(EntityEnderman.access$000());
                    return;
                }
                break block8;
            }
            if (a.enderman == null) ** GOTO lbl44
            if (!(a.enderman instanceof EntityPlayer)) ** GOTO lbl-1000
            v1 = a;
            if (EntityEnderman.access$100(v1.enderman, (EntityPlayer)v1.enderman)) {
                v2 = a;
                if (v2.enderman.getDistanceSqToEntity(v2.enderman) < 16.0) {
                    a.enderman.teleportRandomly();
                }
                v3 /* !! */  = a;
                a.field_179450_h = 0;
            } else lbl-1000:
            // 2 sources

            {
                v4 = a;
                if (v4.enderman.getDistanceSqToEntity(v4.enderman) > 256.0) {
                    v5 = a.field_179450_h;
                    a.field_179450_h = v5 + 1;
                    if (v5 >= 30) {
                        v6 = a;
                        if (v6.enderman.teleportToEntity(v6.enderman)) {
                            a.field_179450_h = 0;
                        }
                    }
                }
lbl44:
                // 8 sources

                v3 /* !! */  = a;
            }
            v3 /* !! */ ();
        }
    }
}

