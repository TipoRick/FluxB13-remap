/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package net.minecraft.entity.ai;

import com.google.common.collect.Lists;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.util.MovementInput;

public class EntitySenses {
    public EntityLiving entityObj;
    public List seenEntities;
    public List unseenEntities;

    public boolean canSee(Entity a) {
        EntitySenses a2;
        if (a2.seenEntities.contains(a)) {
            return true;
        }
        if (a2.unseenEntities.contains(a)) {
            return false;
        }
        EntitySenses entitySenses = a2;
        entitySenses.entityObj.worldObj.theProfiler.endStartSection(MovementInput.method163("\u0002g\u000fU\u0004c"));
        boolean a3 = entitySenses.entityObj.method1993(a);
        entitySenses.entityObj.worldObj.theProfiler.<clinit>();
        EntitySenses entitySenses2 = a2;
        if (a3) {
            entitySenses2.seenEntities.add(a);
            return a3;
        }
        entitySenses2.unseenEntities.add(a);
        return a3;
    }

    public EntitySenses(EntityLiving entityLiving) {
        EntitySenses a;
        EntitySenses entitySenses = a;
        entitySenses.seenEntities = Lists.newArrayList();
        entitySenses.unseenEntities = Lists.newArrayList();
        entitySenses.entityObj = entityLiving;
    }

    public void clearSensingCache() {
        EntitySenses a;
        EntitySenses entitySenses = a;
        entitySenses.seenEntities.clear();
        entitySenses.unseenEntities.clear();
    }

    public static String method3011(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = (3 ^ 5) << 4 ^ 3;
        int cfr_ignored_0 = 2 ^ 5;
        int n4 = n2;
        int n5 = (2 ^ 5) << 4 ^ (2 << 2 ^ 3);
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
}

