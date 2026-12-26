/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.monster;

import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityMoveHelper;
import net.minecraft.entity.monster.EntitySlime;
import net.minecraft.item.ItemStack;

public class EntitySlime$SlimeMoveHelper
extends EntityMoveHelper {
    private int field_179924_h;
    private boolean field_179923_j;
    private EntitySlime slime;
    private float field_179922_g;

    /*
     * WARNING - void declaration
     */
    public EntitySlime$SlimeMoveHelper(EntitySlime entitySlime) {
        super((EntityLiving)a);
        void a;
        EntitySlime$SlimeMoveHelper a2;
        a2.slime = entitySlime;
    }

    /*
     * WARNING - void declaration
     */
    public void setSpeed(double d) {
        void a;
        EntitySlime$SlimeMoveHelper a2;
        EntitySlime$SlimeMoveHelper entitySlime$SlimeMoveHelper = a2;
        entitySlime$SlimeMoveHelper.posX = a;
        entitySlime$SlimeMoveHelper.field_179924_h = 1;
    }

    /*
     * WARNING - void declaration
     */
    public void func_179920_a(float f, boolean bl) {
        void a;
        EntitySlime$SlimeMoveHelper a2;
        EntitySlime$SlimeMoveHelper entitySlime$SlimeMoveHelper = a2;
        entitySlime$SlimeMoveHelper.field_179922_g = a;
        entitySlime$SlimeMoveHelper.field_179923_j = bl;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public void onUpdateMoveHelper() {
        EntitySlime$SlimeMoveHelper a;
        a.field_179923_j.prevDistanceWalkedModified = a.limitAngle(a.field_179923_j.prevDistanceWalkedModified, a.field_179922_g, 30.0f);
        a.field_179923_j.equipment = (ItemStack[])a.field_179923_j.prevDistanceWalkedModified;
        a.field_179923_j.cameraPitch = a.field_179923_j.prevDistanceWalkedModified;
        if (a.field_179924_h == 0) {
            a.field_179923_j.setMoveForward(0.0f);
            return;
        }
        a.field_179924_h = 0;
        if (a.field_179923_j.prevLimbSwingAmount) {
            EntitySlime$SlimeMoveHelper entitySlime$SlimeMoveHelper = a;
            a.field_179923_j.setAIMoveSpeed((float)(entitySlime$SlimeMoveHelper.posX * a.field_179923_j.getEntityAttribute(SharedMonsterAttributes.knockbackResistance).getAttributeValue()));
            int n = entitySlime$SlimeMoveHelper.field_179924_h;
            entitySlime$SlimeMoveHelper.field_179924_h = n - 1;
            if (n <= 0) {
                EntitySlime$SlimeMoveHelper entitySlime$SlimeMoveHelper2 = a;
                entitySlime$SlimeMoveHelper2.field_179924_h = entitySlime$SlimeMoveHelper2.slime.getVerticalFaceSpeed();
                if (entitySlime$SlimeMoveHelper2.field_179923_j) {
                    a.field_179924_h /= 3;
                }
                EntitySlime$SlimeMoveHelper entitySlime$SlimeMoveHelper3 = a;
                entitySlime$SlimeMoveHelper3.slime.getJumpHelper().doJump();
                if (!entitySlime$SlimeMoveHelper3.slime.getCanSpawnHere()) return;
                EntitySlime$SlimeMoveHelper entitySlime$SlimeMoveHelper4 = a;
                entitySlime$SlimeMoveHelper4.slime.playSound(entitySlime$SlimeMoveHelper4.slime.getHurtSound(), a.slime.getSoundVolume(), ((a.slime.getRNG().nextFloat() - a.slime.getRNG().nextFloat()) * 0.2f + 1.0f) * 0.8f);
                return;
            }
            EntitySlime$SlimeMoveHelper entitySlime$SlimeMoveHelper5 = a;
            entitySlime$SlimeMoveHelper5.slime.equipmentDropChances = 0.0f;
            entitySlime$SlimeMoveHelper5.slime.field_70769_ao = 0.0f;
            a.field_179923_j.setAIMoveSpeed(0.0f);
            return;
        }
        EntitySlime$SlimeMoveHelper entitySlime$SlimeMoveHelper = a;
        entitySlime$SlimeMoveHelper.field_179923_j.setAIMoveSpeed((float)(entitySlime$SlimeMoveHelper.posX * a.field_179923_j.getEntityAttribute(SharedMonsterAttributes.knockbackResistance).getAttributeValue()));
    }
}

