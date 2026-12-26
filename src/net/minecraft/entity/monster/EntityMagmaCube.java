/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.monster;

import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.monster.EntitySlime;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.World;

public class EntityMagmaCube
extends EntitySlime {
    public int getTotalArmorValue() {
        EntityMagmaCube a;
        return a.getAttackStrength() * 3;
    }

    @Override
    public void applyEntityAttributes() {
        a.squishFactor *= 0.9f;
    }

    @Override
    public String getJumpSound() {
        EntityMagmaCube a;
        if (a.getAttackStrength() > 1) {
            return "mob.magmacube.big";
        }
        return "mob.magmacube.small";
    }

    @Override
    public boolean getCanSpawnHere() {
        EntityMagmaCube a;
        if (a.worldObj.getDifficulty() != EnumDifficulty.PEACEFUL) {
            return true;
        }
        return false;
    }

    @Override
    public boolean isNotColliding() {
        return false;
    }

    @Override
    public Item getDropItem() {
        return Items.baked_potato;
    }

    @Override
    public float getBrightness(float a) {
        return 1.0f;
    }

    @Override
    public boolean isBurning() {
        return true;
    }

    @Override
    public int getBrightnessForRender(float a) {
        return 0xF000F0;
    }

    @Override
    public int getJumpDelay() {
        EntityMagmaCube a;
        return super.getJumpDelay() + 2;
    }

    @Override
    public int getAttackStrength() {
        EntityMagmaCube a;
        return super.getVerticalFaceSpeed() * 4;
    }

    @Override
    public void alterSquishAmount() {
        EntityMagmaCube a;
        EntityMagmaCube entityMagmaCube = a;
        entityMagmaCube.jumpMovementFactor = 0.22f + (float)a.getAttackStrength() * 0.05f;
        entityMagmaCube.intValue = true;
    }

    @Override
    public void dropFewItems(boolean a, int a2) {
        EntityMagmaCube a3;
        Item a4 = a3.getDropItem();
        if (a4 != null) {
            if (a3.getAttackStrength() > 1) {
                int a5;
                int a6 = a3.persistenceRequired.nextInt(4) - 2;
                if (a2 > 0) {
                    a6 += a3.persistenceRequired.nextInt(a2 + 1);
                }
                int n = a5 = 0;
                while (n < a6) {
                    a3.dropItem(a4, 1);
                    n = ++a5;
                }
            }
        }
    }

    @Override
    public EntitySlime createInstance() {
        EntityMagmaCube a;
        return new EntityMagmaCube(a.worldObj);
    }

    @Override
    public void fall(float a, float a2) {
    }

    @Override
    public EnumParticleTypes getParticleType() {
        return EnumParticleTypes.BLOCK_DUST;
    }

    /*
     * WARNING - void declaration
     */
    public EntityMagmaCube(World world) {
        super((World)a);
        void a;
        EntityMagmaCube a2;
        a2.activePotionsMap = true;
    }

    @Override
    public boolean canDamagePlayer() {
        return true;
    }

    @Override
    public boolean makesSoundOnLand() {
        EntityMagmaCube a;
        if (a.worldObj.checkNoEntityCollision(a.getEntityBoundingBox(), a)) {
            EntityMagmaCube entityMagmaCube = a;
            if (a.worldObj.getEntitiesWithinAABBExcludingEntity(entityMagmaCube, entityMagmaCube.getEntityBoundingBox()).isEmpty() && !a.worldObj.checkNoEntityCollision(a.getEntityBoundingBox())) {
                return true;
            }
        }
        return false;
    }

    @Override
    public void jump() {
        EntityMagmaCube a;
        EntityMagmaCube entityMagmaCube = a;
        entityMagmaCube.jumpMovementFactor = 0.42f + (float)a.getAttackStrength() * 0.1f;
        entityMagmaCube.intValue = true;
    }

    @Override
    public void handleJumpLava() {
        EntityMagmaCube a;
        EntityMagmaCube entityMagmaCube = a;
        super.updateEntityActionState();
        entityMagmaCube.getEntityAttribute(SharedMonsterAttributes.knockbackResistance).setBaseValue(0.2f);
    }
}

