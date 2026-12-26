/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.monster;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.monster.EntitySpider;
import net.minecraft.entity.passive.IAnimals;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.World;

public class EntityCaveSpider
extends EntitySpider {
    public IAnimals method222(DifficultyInstance a, IAnimals a2) {
        return a2;
    }

    /*
     * WARNING - void declaration
     */
    public EntityCaveSpider(World world) {
        void a;
        EntityCaveSpider a2;
        EntityCaveSpider entityCaveSpider = a2;
        super((World)a);
        entityCaveSpider.setAngles(0.7f, 0.5f);
    }

    @Override
    public float getEyeHeight() {
        return 0.45f;
    }

    @Override
    public void applyEntityAttributes() {
        EntityCaveSpider a;
        EntityCaveSpider entityCaveSpider = a;
        super.setInWeb();
        entityCaveSpider.getEntityAttribute(SharedMonsterAttributes.followRange).setBaseValue(12.0);
    }

    @Override
    public boolean attackEntityAsMob(Entity a) {
        EntityCaveSpider a2;
        if (super.attackEntityAsMob(a)) {
            if (a instanceof EntityLivingBase) {
                int n;
                int a3 = 0;
                if (a2.worldObj.getDifficulty() == EnumDifficulty.EASY) {
                    n = a3 = 7;
                } else {
                    if (a2.worldObj.getDifficulty() == EnumDifficulty.HARD) {
                        a3 = 15;
                    }
                    n = a3;
                }
                if (n > 0) {
                    ((EntityLivingBase)a).onFinishedPotionEffect(new PotionEffect(Potion.field_180146_G.id, a3 * 20, 0));
                }
            }
            return true;
        }
        return false;
    }
}

