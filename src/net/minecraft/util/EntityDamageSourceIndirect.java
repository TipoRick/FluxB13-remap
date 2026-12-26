/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.util;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.EntityDamageSource;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.StatCollector;

public class EntityDamageSourceIndirect
extends EntityDamageSource {
    private Entity indirectEntity;

    @Override
    public IChatComponent getDeathMessage(EntityLivingBase a) {
        EntityDamageSourceIndirect a2;
        IChatComponent a3 = a2.indirectEntity == null ? a2.damageSourceEntity.getDisplayName() : a2.indirectEntity.getDisplayName();
        ItemStack a4 = a2.indirectEntity instanceof EntityLivingBase ? ((EntityLivingBase)a2.indirectEntity).getHeldItem() : null;
        String a5 = new StringBuilder().insert(0, "death.attack.").append(a2.damageType).toString();
        String a6 = new StringBuilder().insert(0, a5).append(".item").toString();
        if (a4 != null && a4.hasEffect() && StatCollector.canTranslate(a6)) {
            Object[] objectArray = new Object[3];
            objectArray[0] = a.getDisplayName();
            objectArray[1] = a3;
            objectArray[2] = a4.getChatComponent();
            return new ChatComponentTranslation(a6, objectArray);
        }
        Object[] objectArray = new Object[2];
        objectArray[0] = a.getDisplayName();
        objectArray[1] = a3;
        return new ChatComponentTranslation(a5, objectArray);
    }

    /*
     * WARNING - void declaration
     */
    public EntityDamageSourceIndirect(String string, Entity entity, Entity entity2) {
        super((String)a2, (Entity)a);
        void a;
        void a2;
        EntityDamageSourceIndirect a3;
        a3.indirectEntity = entity2;
    }

    @Override
    public Entity getSourceOfDamage() {
        EntityDamageSourceIndirect a;
        return a.damageSourceEntity;
    }

    @Override
    public Entity getEntity() {
        EntityDamageSourceIndirect a;
        return a.indirectEntity;
    }
}

