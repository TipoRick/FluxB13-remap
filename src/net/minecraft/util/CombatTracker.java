/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package net.minecraft.util;

import com.google.common.collect.Lists;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.CombatEntry;
import net.minecraft.util.DamageSource;
import net.minecraft.util.IChatComponent;

public class CombatTracker {
    private final List combatEntries = Lists.newArrayList();
    private int field_94555_c;
    private final EntityLivingBase fighter;
    private boolean field_94552_d;
    private int field_152775_d;
    private int field_152776_e;
    private String field_94551_f;
    private boolean field_94553_e;

    public EntityLivingBase func_94550_c() {
        CombatTracker a;
        return a.fighter;
    }

    public static String method2445(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = (3 ^ 5) << 3;
        int cfr_ignored_0 = 3 << 3 ^ 2;
        int n4 = n2;
        int n5 = 5 << 4 ^ 1 << 1;
        while (n4 >= 0) {
            int n6 = n2--;
            cArray[n6] = (char)(a.charAt(n6) ^ n5);
            if (n2 < 0) break;
            int n7 = n2--;
            cArray[n7] = (char)(a.charAt(n7) ^ n3);
            n4 = n2;
        }
        return new String(cArray);
    }

    public void trackDamage(DamageSource a, float a2, float a3) {
        CombatTracker a4;
        CombatTracker combatTracker = a4;
        combatTracker.func_94545_a();
        combatTracker.reset();
        CombatTracker combatTracker2 = a4;
        CombatEntry a5 = new CombatEntry(a, a4.fighter.chunkCoordY, a2, a3, combatTracker2.field_94551_f, (float)combatTracker2.fighter._combatTracker);
        combatTracker.combatEntries.add(a5);
        a4.field_94555_c = a4.fighter.chunkCoordY;
        a4.field_94553_e = true;
        if (a5.isLivingDamageSrc() && !a4.field_94552_d && a4.fighter.isPlayerSleeping()) {
            CombatTracker combatTracker3 = a4;
            combatTracker3.field_94552_d = true;
            combatTracker3.field_152776_e = combatTracker3.field_152775_d = combatTracker3.fighter.chunkCoordY;
            combatTracker3.fighter.addRandomDrop();
        }
    }

    public EntityLivingBase getFighter() {
        CombatTracker a;
        EntityLivingBase a2 = null;
        EntityPlayer a3 = null;
        float a4 = 0.0f;
        float a5 = 0.0f;
        for (CombatEntry a6 : a.combatEntries) {
            if (a6.getDamageSrc().getSourceOfDamage() instanceof EntityPlayer && (a3 == null || a6.getDamageAmount() > a5)) {
                CombatEntry combatEntry = a6;
                a5 = combatEntry.getDamageAmount();
                a3 = (EntityPlayer)combatEntry.getDamageSrc().getSourceOfDamage();
            }
            if (!(a6.getDamageSrc().getSourceOfDamage() instanceof EntityLivingBase) || a2 != null && !(a6.getDamageAmount() > a4)) continue;
            CombatEntry combatEntry = a6;
            a4 = combatEntry.getDamageAmount();
            a2 = (EntityLivingBase)combatEntry.getDamageSrc().getSourceOfDamage();
        }
        if (a3 != null && a5 >= a4 / 3.0f) {
            return a3;
        }
        return a2;
    }

    public void func_94545_a() {
        CombatTracker a;
        int a2 = a.field_94552_d ? 300 : 100;
        if (a.field_94553_e && (!a.fighter.isPlayerSleeping() || a.fighter.chunkCoordY - a.field_94555_c > a2)) {
            CombatTracker combatTracker = a;
            boolean a3 = combatTracker.field_94552_d;
            combatTracker.field_94553_e = false;
            combatTracker.field_94552_d = false;
            combatTracker.field_152776_e = combatTracker.fighter.chunkCoordY;
            if (a3) {
                a.fighter.onLivingUpdate();
            }
            a.combatEntries.clear();
        }
    }

    public CombatTracker(EntityLivingBase entityLivingBase) {
        CombatTracker a;
        a.fighter = entityLivingBase;
    }

    private String func_94548_b(CombatEntry a) {
        if (a.func_94562_g() == null) {
            return "generic";
        }
        return a.func_94562_g();
    }

    private void func_94542_g() {
        a.field_94551_f = null;
    }

    private CombatEntry func_94544_f() {
        CombatTracker a;
        int a2;
        CombatEntry a3 = null;
        CombatEntry a4 = null;
        int a5 = 0;
        float a6 = 0.0f;
        int n = a2 = 0;
        while (n < a.combatEntries.size()) {
            CombatEntry a7;
            CombatEntry a8 = (CombatEntry)a.combatEntries.get(a2);
            CombatEntry combatEntry = a2 > 0 ? (CombatEntry)a.combatEntries.get(a2 - 1) : (a7 = null);
            if ((a8.getDamageSrc() == DamageSource.lava || a8.getDamageSrc() == DamageSource.inWall) && a8.func_94563_c() > 0.0f && (a3 == null || a8.func_94563_c() > a6)) {
                CombatEntry combatEntry2;
                if (a2 > 0) {
                    a3 = a7;
                    combatEntry2 = a8;
                } else {
                    combatEntry2 = a8;
                }
                a6 = combatEntry2.func_94563_c();
            }
            if (a8.func_94562_g() != null && (a4 == null || a8.getDamageAmount() > (float)a5)) {
                a4 = a8;
            }
            n = ++a2;
        }
        if (a6 > 5.0f && a3 != null) {
            return a3;
        }
        if (a5 > 5 && a4 != null) {
            return a4;
        }
        return null;
    }

    public int func_180134_f() {
        CombatTracker a;
        if (a.field_94552_d) {
            return a.fighter.chunkCoordY - a.field_152775_d;
        }
        CombatTracker combatTracker = a;
        return combatTracker.field_152776_e - combatTracker.field_152775_d;
    }

    public void reset() {
        CombatTracker a;
        CombatTracker combatTracker = a;
        combatTracker.func_94542_g();
        if (combatTracker.fighter.isEntityAlive()) {
            Block a2 = a.fighter.worldObj.getBlockState(new BlockPos(a.fighter.movedDistance, a.fighter.getEntityBoundingBox().minZ, a.fighter.limbSwingAmount)).getBlock();
            if (a2 == Blocks.dropper) {
                a.field_94551_f = "ladder";
                return;
            }
            if (a2 == Blocks.stone_button) {
                a.field_94551_f = "vines";
                return;
            }
        } else if (a.fighter.canBeCollidedWith()) {
            a.field_94551_f = "water";
        }
    }

    public IChatComponent getDeathMessage() {
        IChatComponent a;
        CombatTracker a2;
        if (a2.combatEntries.size() == 0) {
            Object[] objectArray = new Object[1];
            objectArray[0] = a2.fighter.getDisplayName();
            return new ChatComponentTranslation("death.attack.generic", objectArray);
        }
        CombatTracker combatTracker = a2;
        CombatEntry a3 = combatTracker.func_94544_f();
        CombatEntry a4 = (CombatEntry)combatTracker.combatEntries.get(a2.combatEntries.size() - 1);
        IChatComponent a5 = a4.getDamageSrcDisplayName();
        Entity a6 = a4.getDamageSrc().getSourceOfDamage();
        if (a3 != null && a4.getDamageSrc() == DamageSource.lava) {
            CombatEntry combatEntry = a3;
            IChatComponent a7 = combatEntry.getDamageSrcDisplayName();
            if (combatEntry.getDamageSrc() != DamageSource.lava && a3.getDamageSrc() != DamageSource.inWall) {
                if (!(a7 == null || a5 != null && a7.equals(a5))) {
                    ItemStack a8;
                    Entity a9 = a3.getDamageSrc().getSourceOfDamage();
                    ItemStack itemStack = a8 = a9 instanceof EntityLivingBase ? ((EntityLivingBase)a9).getHeldItem() : null;
                    if (a8 != null && a8.hasEffect()) {
                        Object[] objectArray = new Object[3];
                        objectArray[0] = a2.fighter.getDisplayName();
                        objectArray[1] = a7;
                        objectArray[2] = a8.getChatComponent();
                        a = new ChatComponentTranslation("death.fell.assist.item", objectArray);
                    } else {
                        Object[] objectArray = new Object[2];
                        objectArray[0] = a2.fighter.getDisplayName();
                        objectArray[1] = a7;
                        a = new ChatComponentTranslation("death.fell.assist", objectArray);
                    }
                } else if (a5 != null) {
                    ItemStack a10;
                    ItemStack itemStack = a10 = a6 instanceof EntityLivingBase ? ((EntityLivingBase)a6).getHeldItem() : null;
                    if (a10 != null && a10.hasEffect()) {
                        Object[] objectArray = new Object[3];
                        objectArray[0] = a2.fighter.getDisplayName();
                        objectArray[1] = a5;
                        objectArray[2] = a10.getChatComponent();
                        a = new ChatComponentTranslation("death.fell.finish.item", objectArray);
                    } else {
                        Object[] objectArray = new Object[2];
                        objectArray[0] = a2.fighter.getDisplayName();
                        objectArray[1] = a5;
                        a = new ChatComponentTranslation("death.fell.finish", objectArray);
                    }
                } else {
                    Object[] objectArray = new Object[1];
                    objectArray[0] = a2.fighter.getDisplayName();
                    a = new ChatComponentTranslation("death.fell.killer", objectArray);
                }
            } else {
                Object[] objectArray = new Object[1];
                objectArray[0] = a2.fighter.getDisplayName();
                a = new ChatComponentTranslation(new StringBuilder().insert(0, "death.fell.accident.").append(a2.func_94548_b(a3)).toString(), objectArray);
            }
        } else {
            a = a4.getDamageSrc().getDeathMessage(a2.fighter);
        }
        return a;
    }
}

