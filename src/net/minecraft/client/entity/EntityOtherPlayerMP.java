/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 */
package net.minecraft.client.entity;

import com.mojang.authlib.GameProfile;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockPos;
import net.minecraft.util.DamageSource;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class EntityOtherPlayerMP
extends AbstractClientPlayer {
    private int otherPlayerMPPosRotationIncrements;
    private boolean isItemInUse;
    private double otherPlayerMPX;
    private double otherPlayerMPY;
    private double otherPlayerMPZ;
    private double otherPlayerMPYaw;
    private double otherPlayerMPPitch;

    @Override
    public void setCurrentItemOrArmor(int a, ItemStack a2) {
        if (a == 0) {
            a.inventory.mainInventory[a.inventory.currentItem] = a2;
            return;
        }
        a.inventory.armorInventory[a - 1] = a2;
    }

    @Override
    public boolean attackEntityFrom(DamageSource a, float a2) {
        return true;
    }

    @Override
    public boolean canCommandSenderUseCommand(int a, String a2) {
        return false;
    }

    @Override
    public void onUpdate() {
        float f;
        EntityOtherPlayerMP a;
        EntityOtherPlayerMP entityOtherPlayerMP = a;
        entityOtherPlayerMP.otherPlayerMPY = 0.0f;
        super.stopUsingItem();
        entityOtherPlayerMP.rotationYawHead = (float)entityOtherPlayerMP.otherPlayerMPX;
        double a2 = entityOtherPlayerMP.movedDistance - a.inventoryContainer;
        double a3 = entityOtherPlayerMP.limbSwingAmount - a.landMovementFactor;
        double d = a2;
        double d2 = a3;
        float a4 = MathHelper.sqrt_double(d * d + d2 * d2) * 4.0f;
        if (f > 1.0f) {
            a4 = 1.0f;
        }
        EntityOtherPlayerMP entityOtherPlayerMP2 = a;
        entityOtherPlayerMP2.otherPlayerMPX += (a4 - a.otherPlayerMPX) * 0.4f;
        entityOtherPlayerMP2.itemInUseCount += a.otherPlayerMPX;
        if (!entityOtherPlayerMP2.isItemInUse && a.isEntityAlive() && a.inventory.mainInventory[a.inventory.currentItem] != null) {
            EntityOtherPlayerMP entityOtherPlayerMP3 = a;
            EntityOtherPlayerMP entityOtherPlayerMP4 = a;
            ItemStack a5 = entityOtherPlayerMP3.inventory.mainInventory[entityOtherPlayerMP4.inventory.currentItem];
            entityOtherPlayerMP4.updateItemUse(entityOtherPlayerMP3.inventory.mainInventory[a.inventory.currentItem], a5.getItem().getMaxItemUseDuration(a5));
            entityOtherPlayerMP3.isItemInUse = true;
            return;
        }
        if (a.isItemInUse && !a.isEntityAlive()) {
            a.onUpdate();
            a.isItemInUse = false;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void onLivingUpdate() {
        EntityOtherPlayerMP a;
        if (a.otherPlayerMPPosRotationIncrements > 0) {
            void a2;
            double a3;
            EntityOtherPlayerMP entityOtherPlayerMP = a;
            double d = entityOtherPlayerMP.movedDistance + (a.otherPlayerMPYaw - a.movedDistance) / (double)a.otherPlayerMPPosRotationIncrements;
            EntityOtherPlayerMP entityOtherPlayerMP2 = a;
            double a4 = entityOtherPlayerMP.renderOffsetY + (entityOtherPlayerMP2.otherPlayerMPY - a.renderOffsetY) / (double)a.otherPlayerMPPosRotationIncrements;
            double a5 = entityOtherPlayerMP2.limbSwingAmount + (a.otherPlayerMPPitch - a.limbSwingAmount) / (double)a.otherPlayerMPPosRotationIncrements;
            double d2 = a3 = entityOtherPlayerMP.otherPlayerMPZ - (double)a.experienceTotal;
            while (d2 < -180.0) {
                d2 = a3 + 360.0;
            }
            double d3 = a3;
            while (d3 >= 180.0) {
                d3 = a3 - 360.0;
            }
            EntityOtherPlayerMP entityOtherPlayerMP3 = a;
            EntityOtherPlayerMP entityOtherPlayerMP4 = a;
            EntityOtherPlayerMP entityOtherPlayerMP5 = a;
            entityOtherPlayerMP5.experienceTotal = (float)((double)entityOtherPlayerMP5.experienceTotal + a3 / (double)a.otherPlayerMPPosRotationIncrements);
            entityOtherPlayerMP5.isJumping = (float)((double)entityOtherPlayerMP5.isJumping + (a.otherPlayerMPX - (double)a.isJumping) / (double)a.otherPlayerMPPosRotationIncrements);
            --entityOtherPlayerMP4.otherPlayerMPPosRotationIncrements;
            entityOtherPlayerMP4.setPosition((double)a2, a4, a5);
            entityOtherPlayerMP3.fall(entityOtherPlayerMP3.experienceTotal, a.isJumping);
        }
        EntityOtherPlayerMP entityOtherPlayerMP = a;
        entityOtherPlayerMP.renderOffsetX = entityOtherPlayerMP.prevCameraYaw;
        entityOtherPlayerMP.markPotionsDirty();
        float a6 = MathHelper.sqrt_double(entityOtherPlayerMP.flyToggleTimer * a.flyToggleTimer + a.prevPosX * a.prevPosX);
        float a7 = (float)Math.atan(-entityOtherPlayerMP.itemInUseCount * (double)0.2f) * 15.0f;
        if (a6 > 0.1f) {
            a6 = 0.1f;
        }
        if (!a.xpCooldown || a.getSoundPitch() <= 0.0f) {
            a6 = 0.0f;
        }
        if (a.xpCooldown || a.getSoundPitch() <= 0.0f) {
            a7 = 0.0f;
        }
        EntityOtherPlayerMP entityOtherPlayerMP6 = a;
        entityOtherPlayerMP6.prevCameraYaw += (a6 - a.prevCameraYaw) * 0.4f;
        entityOtherPlayerMP6.prevRenderYawOffset += (a7 - a.prevRenderYawOffset) * 0.8f;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void setPositionAndRotation2(double d, double d2, double d3, float f, float f2, int n, boolean bl) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        EntityOtherPlayerMP a6;
        EntityOtherPlayerMP entityOtherPlayerMP = a6;
        EntityOtherPlayerMP entityOtherPlayerMP2 = a6;
        EntityOtherPlayerMP entityOtherPlayerMP3 = a6;
        entityOtherPlayerMP3.otherPlayerMPYaw = a5;
        entityOtherPlayerMP3.otherPlayerMPY = a4;
        entityOtherPlayerMP2.otherPlayerMPPitch = a3;
        entityOtherPlayerMP2.otherPlayerMPZ = (double)a2;
        entityOtherPlayerMP.otherPlayerMPX = (double)a;
        entityOtherPlayerMP.otherPlayerMPPosRotationIncrements = n;
    }

    /*
     * WARNING - void declaration
     */
    public EntityOtherPlayerMP(World world, GameProfile gameProfile) {
        void a;
        void a2;
        EntityOtherPlayerMP a3;
        EntityOtherPlayerMP entityOtherPlayerMP = a3;
        EntityOtherPlayerMP entityOtherPlayerMP2 = a3;
        super((World)a2, (GameProfile)a);
        entityOtherPlayerMP2.theInventoryEnderChest = 0.0f;
        entityOtherPlayerMP2.renderOffsetZ = true;
        entityOtherPlayerMP.otherPlayerMPY = 0.25f;
        entityOtherPlayerMP.renderDistanceWeight = 10.0;
    }

    @Override
    public void addChatMessage(IChatComponent a) {
        Minecraft.getMinecraft().ingameGUI.getChatGUI().printChatMessage(a);
    }

    @Override
    public BlockPos getPosition() {
        EntityOtherPlayerMP a;
        return new BlockPos(a.movedDistance + 0.5, a.renderOffsetY + 0.5, a.limbSwingAmount + 0.5);
    }
}

