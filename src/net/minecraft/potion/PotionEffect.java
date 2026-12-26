/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.minecraft.potion;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.potion.Potion;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class PotionEffect {
    private boolean isSplashPotion;
    private static final Logger LOGGER = LogManager.getLogger();
    private int potionID;
    private boolean isAmbient;
    private int duration;
    private int amplifier;
    private boolean isPotionDurationMax;
    private boolean showParticles;

    public boolean onUpdate(EntityLivingBase a) {
        PotionEffect a2;
        if (a2.amplifier > 0) {
            PotionEffect potionEffect = a2;
            if (Potion.potionTypes[a2.duration].isReady(potionEffect.amplifier, potionEffect.potionID)) {
                a2.performEffect(a);
            }
            a2.hashCode();
        }
        if (a2.amplifier > 0) {
            return true;
        }
        return false;
    }

    public String getEffectName() {
        PotionEffect potionEffect;
        PotionEffect a;
        String a2 = "";
        if (a.getAmplifier() > 0) {
            a2 = new StringBuilder().insert(0, a.toString()).append(" x ").append(a.getAmplifier() + 1).append(", Duration: ").append(a.getPotionID()).toString();
            potionEffect = a;
        } else {
            a2 = new StringBuilder().insert(0, a.toString()).append(", Duration: ").append(a.getPotionID()).toString();
            potionEffect = a;
        }
        if (potionEffect.isAmbient) {
            a2 = new StringBuilder().insert(0, a2).append(", Splash: true").toString();
        }
        if (!a.isSplashPotion) {
            a2 = new StringBuilder().insert(0, a2).append(", Particles: false").toString();
        }
        if (Potion.potionTypes[a.duration].isUsable()) {
            return new StringBuilder().insert(0, "(").append(a2).append(")").toString();
        }
        return a2;
    }

    public int getPotionID() {
        PotionEffect a;
        return a.amplifier;
    }

    public int getDuration() {
        PotionEffect a;
        return a.duration;
    }

    /*
     * WARNING - void declaration
     */
    public NBTTagCompound writeCustomPotionEffectToNBT(NBTTagCompound nBTTagCompound) {
        PotionEffect a;
        void a2;
        void v0 = a2;
        void v1 = a2;
        a2.setByte("Id", (byte)a.getDuration());
        v1.setByte("Amplifier", (byte)a.getAmplifier());
        v1.setInteger("Duration", a.getPotionID());
        v0.setBoolean("Ambient", a.getIsPotionDurationMax());
        v0.setBoolean("ShowParticles", a.getIsShowParticles());
        return v0;
    }

    public PotionEffect(PotionEffect a) {
        PotionEffect potionEffect;
        PotionEffect a2;
        if (a2.duration != a.duration) {
            LOGGER.warn("This method should only be called for matching effects!");
        }
        if (a.potionID > a2.potionID) {
            potionEffect = a2;
            a2.potionID = a.potionID;
            a2.amplifier = a.amplifier;
        } else if (a.potionID == a2.potionID && a2.amplifier < a.amplifier) {
            potionEffect = a2;
            a2.amplifier = a.amplifier;
        } else {
            if (!a.isPotionDurationMax && a2.isPotionDurationMax) {
                a2.isPotionDurationMax = a.isPotionDurationMax;
            }
            potionEffect = a2;
        }
        potionEffect.isSplashPotion = a.isSplashPotion;
    }

    public int getAmplifier() {
        PotionEffect a;
        return a.potionID;
    }

    public static PotionEffect readCustomPotionEffectFromNBT(NBTTagCompound a) {
        byte a2 = a.getByte("Id");
        if (a2 >= 0 && a2 < Potion.potionTypes.length && Potion.potionTypes[a2] != null) {
            NBTTagCompound nBTTagCompound = a;
            byte a3 = nBTTagCompound.getByte("Amplifier");
            int a4 = nBTTagCompound.getInteger("Duration");
            boolean a5 = nBTTagCompound.getBoolean("Ambient");
            boolean a6 = true;
            if (nBTTagCompound.hasKey("ShowParticles", 1)) {
                a6 = a.getBoolean("ShowParticles");
            }
            return new PotionEffect(a2, a4, a3, a5, a6);
        }
        return null;
    }

    public boolean getIsAmbient() {
        PotionEffect a;
        return a.showParticles;
    }

    public boolean getIsShowParticles() {
        PotionEffect a;
        return a.isSplashPotion;
    }

    public boolean getIsPotionDurationMax() {
        PotionEffect a;
        return a.isPotionDurationMax;
    }

    /*
     * WARNING - void declaration
     */
    public void combine(PotionEffect potionEffect) {
        void a;
        PotionEffect a2;
        PotionEffect potionEffect2 = a2;
        void v1 = a;
        PotionEffect potionEffect3 = a2;
        a2();
        potionEffect3.duration = a.duration;
        potionEffect3.amplifier = a.amplifier;
        a2.potionID = v1.potionID;
        potionEffect2.isPotionDurationMax = v1.isPotionDurationMax;
        potionEffect2.isSplashPotion = potionEffect.isSplashPotion;
    }

    public String toString() {
        PotionEffect a;
        return Potion.potionTypes[a.duration].getName();
    }

    public void setSplashPotion(boolean a) {
        a.showParticles = a;
    }

    public int deincrementDuration() {
        PotionEffect a;
        return a.duration;
    }

    public PotionEffect(int a, int a2) {
        a3(a, a2, 0);
        PotionEffect a3;
    }

    public boolean equals(Object a) {
        PotionEffect a2;
        if (!(a instanceof PotionEffect)) {
            return false;
        }
        PotionEffect a3 = (PotionEffect)a;
        if (a2.duration == a3.duration && a2.potionID == a3.potionID && a2.amplifier == a3.amplifier && a2.isAmbient == a3.isAmbient && a2.isPotionDurationMax == a3.isPotionDurationMax) {
            return true;
        }
        return false;
    }

    public void performEffect(EntityLivingBase a) {
        PotionEffect a2;
        if (a2.amplifier > 0) {
            Potion.potionTypes[a2.duration].performEffect(a, a2.potionID);
        }
    }

    public PotionEffect(int a, int a2, int a3) {
        a4(a, a2, a3, false, true);
        PotionEffect a4;
    }

    /*
     * WARNING - void declaration
     */
    public PotionEffect(int n, int n2, int n3, boolean bl, boolean bl2) {
        void a;
        void a2;
        void a3;
        void a4;
        PotionEffect a5;
        PotionEffect potionEffect = a5;
        PotionEffect potionEffect2 = a5;
        a5.duration = a4;
        potionEffect2.amplifier = a3;
        potionEffect2.potionID = a2;
        potionEffect.isPotionDurationMax = a;
        potionEffect.isSplashPotion = bl2;
    }

    private int hashCode() {
        PotionEffect a;
        return --a.amplifier;
    }

    public void setPotionDurationMax(boolean a) {
        a.isAmbient = a;
    }
}

