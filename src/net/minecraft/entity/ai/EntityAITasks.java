/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.minecraft.entity.ai;

import com.google.common.collect.Lists;
import java.util.Iterator;
import java.util.List;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.ai.EntityAITasks$EntityAITaskEntry;
import net.minecraft.profiler.Profiler;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class EntityAITasks {
    private List taskEntries;
    private int tickCount;
    private final Profiler theProfiler;
    private int tickRate;
    private List executingTaskEntries;
    private static final Logger logger = LogManager.getLogger();

    public void onUpdateTasks() {
        Iterator iterator;
        EntityAITasks$EntityAITaskEntry a3;
        EntityAITasks a2;
        EntityAITasks entityAITasks = a2;
        entityAITasks.theProfiler.endStartSection("goalSetup");
        int n = entityAITasks.tickCount;
        entityAITasks.tickCount = n + 1;
        if (n % a2.tickRate == 0) {
            for (EntityAITasks$EntityAITaskEntry a3 : a2.executingTaskEntries) {
                EntityAITasks entityAITasks2;
                if (!a2.taskEntries.contains(a3)) {
                    entityAITasks2 = a2;
                } else {
                    if (a2.canContinue(a3) && a2.canUse(a3)) continue;
                    a3.action.startExecuting();
                    EntityAITasks entityAITasks3 = a2;
                    entityAITasks2 = entityAITasks3;
                    entityAITasks3.taskEntries.remove(a3);
                }
                if (!entityAITasks2.canContinue(a3) || !a3.action.shouldExecute()) continue;
                a3.action.updateTask();
                a2.taskEntries.add(a3);
            }
        } else {
            Iterator a4 = a2.taskEntries.iterator();
            while (a4.hasNext()) {
                a3 = (EntityAITasks$EntityAITaskEntry)a4.next();
                if (a2.canUse(a3)) continue;
                a3.action.startExecuting();
                a4.remove();
            }
        }
        EntityAITasks entityAITasks4 = a2;
        entityAITasks4.theProfiler.<clinit>();
        entityAITasks4.theProfiler.endStartSection("goalTick");
        Iterator iterator2 = iterator = entityAITasks4.taskEntries.iterator();
        while (iterator2.hasNext()) {
            a3 = (EntityAITasks$EntityAITaskEntry)iterator.next();
            iterator2 = iterator;
            a3.action();
        }
        a2.theProfiler.<clinit>();
    }

    private boolean areTasksCompatible(EntityAITasks$EntityAITaskEntry a, EntityAITasks$EntityAITaskEntry a2) {
        if ((a.action.getMutexBits() & a2.action.getMutexBits()) == 0) {
            return true;
        }
        return false;
    }

    private boolean canContinue(EntityAITasks$EntityAITaskEntry a) {
        EntityAITasks a2;
        for (EntityAITasks$EntityAITaskEntry a3 : a2.executingTaskEntries) {
            if (a3 == a || !(a.priority >= a3.priority ? !a2.areTasksCompatible(a, a3) && a2.taskEntries.contains(a3) : !a3.action.continueExecuting() && a2.taskEntries.contains(a3))) continue;
            return false;
        }
        return true;
    }

    private boolean canUse(EntityAITasks$EntityAITaskEntry a) {
        return a.action.isInterruptible();
    }

    public EntityAITasks(Profiler profiler) {
        EntityAITasks a;
        EntityAITasks entityAITasks = a;
        a.executingTaskEntries = Lists.newArrayList();
        a.taskEntries = Lists.newArrayList();
        entityAITasks.tickRate = 3;
        entityAITasks.theProfiler = profiler;
    }

    public void addTask(int a, EntityAIBase a2) {
        EntityAITasks a3;
        a3.executingTaskEntries.add(new EntityAITasks$EntityAITaskEntry(a3, a, a2));
    }

    public void removeTask(EntityAIBase a) {
        EntityAITasks a2;
        Iterator a3 = a2.executingTaskEntries.iterator();
        while (a3.hasNext()) {
            EntityAITasks$EntityAITaskEntry a4 = (EntityAITasks$EntityAITaskEntry)a3.next();
            EntityAIBase a5 = a4.action;
            if (a5 != a) continue;
            if (a2.taskEntries.contains(a4)) {
                a5.startExecuting();
                a2.taskEntries.remove(a4);
            }
            a3.remove();
        }
    }
}

