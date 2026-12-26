/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.ai;

import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.ai.EntityAITasks;

public class EntityAITasks$EntityAITaskEntry {
    public int priority;
    public final EntityAITasks field_75732_c;
    public EntityAIBase action;

    /*
     * WARNING - void declaration
     */
    public EntityAITasks$EntityAITaskEntry(EntityAITasks entityAITasks, int n, EntityAIBase entityAIBase) {
        void a;
        void a2;
        EntityAITasks$EntityAITaskEntry a3;
        EntityAITasks$EntityAITaskEntry entityAITasks$EntityAITaskEntry = a3;
        a3.field_75732_c = a2;
        entityAITasks$EntityAITaskEntry.priority = a;
        entityAITasks$EntityAITaskEntry.action = entityAIBase;
    }
}

