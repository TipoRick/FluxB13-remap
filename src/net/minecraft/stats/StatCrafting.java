/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.stats;

import net.minecraft.item.Item;
import net.minecraft.scoreboard.IScoreObjectiveCriteria;
import net.minecraft.stats.StatBase;
import net.minecraft.util.IChatComponent;

public class StatCrafting
extends StatBase {
    private final Item field_150960_a;

    public Item func_150959_a() {
        StatCrafting a;
        return a.field_150960_a;
    }

    public StatCrafting(String a, String a2, IChatComponent a3, Item a4) {
        super(a + a2, a3);
        StatCrafting a5;
        a5.field_150960_a = a4;
        int a6 = Item.getIdFromItem(a5.field_150960_a);
        if (a6 != 0) {
            IScoreObjectiveCriteria.INSTANCES.put(new StringBuilder().insert(0, a).append(a6).toString(), a5.func_150952_k());
        }
    }
}

