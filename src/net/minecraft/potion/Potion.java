/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 */
package net.minecraft.potion;

import com.google.common.collect.Maps;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.entity.ai.attributes.BaseAttributeMap;
import net.minecraft.entity.ai.attributes.IAttribute;
import net.minecraft.entity.ai.attributes.IAttributeInstance;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.potion.PotionAbsorption;
import net.minecraft.potion.PotionAttackDamage;
import net.minecraft.potion.PotionEffect;
import net.minecraft.potion.PotionHealth;
import net.minecraft.potion.PotionHealthBoost;
import net.minecraft.util.DamageSource;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.StringUtils;

public class Potion {
    public static final Potion field_180151_b;
    public static final Potion moveSpeed;
    public static final Potion moveSlowdown;
    public final int id;
    public static final Potion digSpeed;
    public static final Potion digSlowdown;
    public static final Potion damageBoost;
    private final int liquidColor;
    public static final Potion heal;
    public static final Potion harm;
    public static final Potion jump;
    public static final Potion confusion;
    public static final Potion regeneration;
    public static final Potion resistance;
    public static final Potion fireResistance;
    private int statusIconIndex;
    public static final Potion waterBreathing;
    public static final Potion invisibility;
    public static final Potion blindness;
    public static final Potion nightVision;
    private static final Map field_180150_I;
    public static final Potion hunger;
    public static final Potion weakness;
    public static final Potion poison;
    private String name;
    public static final Potion wither;
    private boolean isBadEffect;
    public static final Potion healthBoost;
    public static final Potion[] potionTypes;
    public static final Potion absorption;
    public static final Potion saturation;
    public static final Potion field_180153_z;
    public static final Potion field_180147_A;
    public static final Potion field_180148_B;
    public static final Potion field_180149_C;
    private final Map attributeModifierMap;
    public static final Potion field_180143_D;
    public static final Potion field_180144_E;
    public static final Potion field_180145_F;
    private double effectiveness;
    public static final Potion field_180146_G;
    private final boolean usable;

    public boolean isInstant() {
        return false;
    }

    public Potion setEffectiveness(double a) {
        Potion a2;
        a2.effectiveness = a;
        return a2;
    }

    public double getEffectiveness() {
        Potion a;
        return a.effectiveness;
    }

    static {
        potionTypes = new Potion[32];
        field_180150_I = Maps.newHashMap();
        damageBoost = null;
        harm = new Potion(1, new ResourceLocation("speed"), false, 8171462).getPotionFromResourceLocation("potion.moveSpeed").setIconIndex(0, 0).registerPotionAttributeModifier(SharedMonsterAttributes.knockbackResistance, "91AEAA56-376B-4498-935B-2F7F68070635", 0.2f, 2);
        field_180145_F = new Potion(2, new ResourceLocation("slowness"), true, 5926017).getPotionFromResourceLocation("potion.moveSlowdown").setIconIndex(1, 0).registerPotionAttributeModifier(SharedMonsterAttributes.knockbackResistance, "7107DE5E-7CE8-4030-940E-514C1F160890", -0.15f, 2);
        healthBoost = new Potion(3, new ResourceLocation("haste"), false, 14270531).getPotionFromResourceLocation("potion.digSpeed").setIconIndex(2, 0).setEffectiveness(1.5);
        poison = new Potion(4, new ResourceLocation("mining_fatigue"), true, 4866583).getPotionFromResourceLocation("potion.digSlowDown").setIconIndex(3, 0);
        waterBreathing = new PotionAttackDamage(5, new ResourceLocation("strength"), false, 9643043).getPotionFromResourceLocation("potion.damageBoost").setIconIndex(4, 0).registerPotionAttributeModifier(SharedMonsterAttributes.movementSpeed, "648D7064-6A60-4F59-8ABE-C2C23A6DD7A9", 2.5, 2);
        field_180143_D = new PotionHealth(6, new ResourceLocation("instant_health"), false, 16262179).getPotionFromResourceLocation("potion.heal");
        field_180151_b = new PotionHealth(7, new ResourceLocation("instant_damage"), true, 4393481).getPotionFromResourceLocation("potion.harm");
        heal = new Potion(8, new ResourceLocation("jump_boost"), false, 2293580).getPotionFromResourceLocation("potion.jump").setIconIndex(2, 1);
        field_180148_B = new Potion(9, new ResourceLocation("nausea"), true, 5578058).getPotionFromResourceLocation("potion.confusion").setIconIndex(3, 1).setEffectiveness(0.25);
        regeneration = new Potion(10, new ResourceLocation("regeneration"), false, 13458603).getPotionFromResourceLocation("potion.regeneration").setIconIndex(7, 0).setEffectiveness(0.25);
        moveSpeed = new Potion(11, new ResourceLocation("resistance"), false, 10044730).getPotionFromResourceLocation("potion.resistance").setIconIndex(6, 1);
        weakness = new Potion(12, new ResourceLocation("fire_resistance"), false, 14981690).getPotionFromResourceLocation("potion.fireResistance").setIconIndex(7, 1);
        invisibility = new Potion(13, new ResourceLocation("water_breathing"), false, 3035801).getPotionFromResourceLocation("potion.waterBreathing").setIconIndex(0, 2);
        resistance = new Potion(14, new ResourceLocation("invisibility"), false, 8356754).getPotionFromResourceLocation("potion.invisibility").setIconIndex(0, 1);
        blindness = new Potion(15, new ResourceLocation("blindness"), true, 2039587).getPotionFromResourceLocation("potion.blindness").setIconIndex(5, 1).setEffectiveness(0.25);
        jump = new Potion(16, new ResourceLocation("night_vision"), false, 0x1F1FA1).getPotionFromResourceLocation("potion.nightVision").setIconIndex(4, 1);
        confusion = new Potion(17, new ResourceLocation("hunger"), true, 5797459).getPotionFromResourceLocation("potion.hunger").setIconIndex(1, 1);
        wither = new PotionAttackDamage(18, new ResourceLocation("weakness"), true, 0x484D48).getPotionFromResourceLocation("potion.weakness").setIconIndex(5, 0).registerPotionAttributeModifier(SharedMonsterAttributes.movementSpeed, "22653B89-116E-49DC-9B6B-9971489B5BE5", 2.0, 0);
        field_180146_G = new Potion(19, new ResourceLocation("poison"), true, 5149489).getPotionFromResourceLocation("potion.poison").setIconIndex(6, 0).setEffectiveness(0.25);
        field_180149_C = new Potion(20, new ResourceLocation("wither"), true, 3484199).getPotionFromResourceLocation("potion.wither").setIconIndex(1, 2).setEffectiveness(0.25);
        digSlowdown = new PotionHealthBoost(21, new ResourceLocation("health_boost"), false, 16284963).getPotionFromResourceLocation("potion.healthBoost").setIconIndex(2, 2).registerPotionAttributeModifier(SharedMonsterAttributes.followRange, "5D6F0BA2-1186-46AC-B896-C61C5CEE99CC", 4.0, 0);
        field_180147_A = new PotionAbsorption(22, new ResourceLocation("absorption"), false, 0x2552A5).getPotionFromResourceLocation("potion.absorption").setIconIndex(2, 2);
        nightVision = new PotionHealth(23, new ResourceLocation("saturation"), false, 16262179).getPotionFromResourceLocation("potion.saturation");
        hunger = null;
        fireResistance = null;
        moveSlowdown = null;
        digSpeed = null;
        absorption = null;
        field_180144_E = null;
        saturation = null;
        field_180153_z = null;
    }

    public void affectEntity(Entity a, Entity a2, EntityLivingBase a3, int a4, double a5) {
        Potion a6;
        if (!(a6.id == Potion.field_180143_D.id && !a3.canDropLoot() || a6.id == Potion.field_180151_b.id && a3.canDropLoot())) {
            if (a6.id == Potion.field_180151_b.id && !a3.canDropLoot() || a6.id == Potion.field_180143_D.id && a3.canDropLoot()) {
                int a7 = (int)(a5 * (double)(6 << a4) + 0.5);
                if (a == null) {
                    a3.attackEntityFrom(DamageSource.outOfWorld, a7);
                    return;
                }
                a3.attackEntityFrom(DamageSource.causeThrownDamage(a, a2), a7);
                return;
            }
        } else {
            int a8 = (int)(a5 * (double)(4 << a4) + 0.5);
            a3.damageArmor(a8);
        }
    }

    /*
     * WARNING - void declaration
     */
    public void removeAttributesModifiersFromEntity(EntityLivingBase a, BaseAttributeMap a2, int a3) {
        Potion a4;
        for (Map.Entry a5 : a4.attributeModifierMap.entrySet()) {
            void a6;
            IAttributeInstance a7 = a2.getAttributeInstance((IAttribute)a5.getKey());
            if (a7 == null) continue;
            AttributeModifier attributeModifier = (AttributeModifier)a5.getValue();
            a7.applyModifier(attributeModifier);
            a7.removeModifier(new AttributeModifier(a6.getID(), new StringBuilder().insert(0, a4.getName()).append(" ").append(a3).toString(), a4.getAttributeModifierAmount(a3, (AttributeModifier)a6), a6.hashCode()));
        }
    }

    public boolean hasStatusIcon() {
        Potion a;
        if (a.statusIconIndex >= 0) {
            return true;
        }
        return false;
    }

    public Potion setIconIndex(int a, int a2) {
        Potion a3;
        a3.statusIconIndex = a + a2 * 8;
        return a3;
    }

    public String getName() {
        Potion a;
        return a.name;
    }

    public int getId() {
        Potion a;
        return a.liquidColor;
    }

    public Potion getPotionFromResourceLocation(String a) {
        Potion a2;
        a2.name = a;
        return a2;
    }

    public int getStatusIconIndex() {
        Potion a;
        return a.statusIconIndex;
    }

    public static Set getPotionLocations() {
        return field_180150_I.keySet();
    }

    public void applyAttributesModifiersToEntity(EntityLivingBase a, BaseAttributeMap a2, int a3) {
        Potion a4;
        for (Map.Entry a5 : a4.attributeModifierMap.entrySet()) {
            IAttributeInstance a6 = a2.getAttributeInstance((IAttribute)a5.getKey());
            if (a6 == null) continue;
            a6.applyModifier((AttributeModifier)a5.getValue());
        }
    }

    public int getLiquidColor() {
        Potion a;
        return a.id;
    }

    public boolean isBadEffect() {
        Potion a;
        return a.usable;
    }

    public static String getDurationString(PotionEffect a) {
        if (a.getIsAmbient()) {
            return "**:**";
        }
        return StringUtils.ticksToElapsedTime(a.getPotionID());
    }

    public boolean isReady(int a, int a2) {
        Potion a3;
        if (a3.id == Potion.regeneration.id) {
            int a4 = 50 >> a2;
            if (a4 > 0) {
                if (a % a4 == 0) {
                    return true;
                }
                return false;
            }
            return true;
        }
        if (a3.id == Potion.field_180146_G.id) {
            int a5 = 25 >> a2;
            if (a5 > 0) {
                if (a % a5 == 0) {
                    return true;
                }
                return false;
            }
            return true;
        }
        if (a3.id == Potion.field_180149_C.id) {
            int a6 = 40 >> a2;
            if (a6 > 0) {
                if (a % a6 == 0) {
                    return true;
                }
                return false;
            }
            return true;
        }
        if (a3.id == Potion.confusion.id) {
            return true;
        }
        return false;
    }

    public double getAttributeModifierAmount(int a, AttributeModifier a2) {
        return a2.getAmount() * (double)(a + 1);
    }

    public Potion registerPotionAttributeModifier(IAttribute a, String a2, double a3, int a4) {
        Potion a5;
        AttributeModifier a6 = new AttributeModifier(UUID.fromString(a2), a5.getName(), a3, a4);
        Potion potion = a5;
        potion.attributeModifierMap.put(a, a6);
        return potion;
    }

    public void performEffect(EntityLivingBase a, int a2) {
        Potion a3;
        if (a3.id == Potion.regeneration.id) {
            if (a.getSoundPitch() < a.getAIMoveSpeed()) {
                a.damageArmor(1.0f);
                return;
            }
        } else if (a3.id == Potion.field_180146_G.id) {
            if (a.getSoundPitch() > 1.0f) {
                a.attackEntityFrom(DamageSource.outOfWorld, 1.0f);
                return;
            }
        } else {
            if (a3.id == Potion.field_180149_C.id) {
                a.attackEntityFrom(DamageSource.fall, 1.0f);
                return;
            }
            if (a3.id == Potion.confusion.id && a instanceof EntityPlayer) {
                ((EntityPlayer)a).setAbsorptionAmount(0.025f * (float)(a2 + 1));
                return;
            }
            if (a3.id == Potion.nightVision.id && a instanceof EntityPlayer) {
                if (!a.worldObj.scheduledUpdatesAreImmediate) {
                    ((EntityPlayer)a).getFoodStats().addStats(a2 + 1, 1.0f);
                    return;
                }
            } else if (!(a3.id == Potion.field_180143_D.id && !a.canDropLoot() || a3.id == Potion.field_180151_b.id && a.canDropLoot())) {
                if (a3.id == Potion.field_180151_b.id && !a.canDropLoot() || a3.id == Potion.field_180143_D.id && a.canDropLoot()) {
                    a.attackEntityFrom(DamageSource.outOfWorld, 6 << a2);
                    return;
                }
            } else {
                a.damageArmor(Math.max(4 << a2, 0));
            }
        }
    }

    public Map getAttributeModifierMap() {
        Potion a;
        return a.attributeModifierMap;
    }

    public static Potion setPotionName(String a) {
        return (Potion)field_180150_I.get(new ResourceLocation(a));
    }

    public boolean isUsable() {
        Potion a;
        return a.isBadEffect;
    }

    /*
     * WARNING - void declaration
     */
    public Potion(int n, ResourceLocation resourceLocation, boolean bl, int n2) {
        void a;
        Potion potion;
        void a2;
        void a3;
        Potion a4;
        Potion potion2 = a4;
        a4.attributeModifierMap = Maps.newHashMap();
        potion2.name = "";
        potion2.statusIconIndex = -1;
        potion2.id = n;
        Potion.potionTypes[a] = a4;
        field_180150_I.put(a3, a4);
        a4.usable = a2;
        if (a4.usable) {
            potion = a4;
            a4.effectiveness = 0.5;
        } else {
            potion = a4;
            a4.effectiveness = 1.0;
        }
        potion.liquidColor = a;
    }
}

