/*
 * Decompiled with CFR 0.152.
 */
package today.flux.event;

import net.minecraft.enchantment.EnchantmentHelper$1;
import net.minecraft.entity.Entity;

public class EventRendererLivingEntity
implements EnchantmentHelper$1 {
    public Entity entity;

    public EventRendererLivingEntity(Entity entity) {
        EventRendererLivingEntity a;
        a.entity = entity;
    }

    public Entity getEntity() {
        EventRendererLivingEntity a;
        return a.entity;
    }
}

