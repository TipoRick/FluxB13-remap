/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.passive;

import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.passive.EntitySquid;
import net.minecraft.util.MathHelper;

public class EntitySquid$AIMoveRandom
extends EntityAIBase {
    private EntitySquid squid;

    @Override
    public boolean shouldExecute() {
        return true;
    }

    public EntitySquid$AIMoveRandom(EntitySquid entitySquid) {
        EntitySquid$AIMoveRandom a;
        a.squid = entitySquid;
    }

    @Override
    public void updateTask() {
        EntitySquid$AIMoveRandom a;
        if (a.squid.getArmSwingAnimationEnd() > 100) {
            a.squid.func_175568_b(0.0f, 0.0f, 0.0f);
            return;
        }
        if (a.squid.getRNG().nextInt(50) == 0 || !EntitySquid.access$000(a.squid) || !a.squid.func_175567_n()) {
            EntitySquid$AIMoveRandom entitySquid$AIMoveRandom = a;
            float a2 = entitySquid$AIMoveRandom.squid.getRNG().nextFloat() * (float)Math.PI * 2.0f;
            float a3 = MathHelper.sqrt_float(a2) * 0.2f;
            float a4 = -0.1f + a.squid.getRNG().nextFloat() * 0.2f;
            float a5 = MathHelper.cos(a2) * 0.2f;
            entitySquid$AIMoveRandom.squid.func_175568_b(a3, a4, a5);
        }
    }
}

