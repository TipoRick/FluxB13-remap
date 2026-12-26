/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 */
package net.minecraft.command.server;

import com.google.common.base.Predicate;
import net.minecraft.command.server.CommandAchievement;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.stats.Achievement;
import net.minecraft.stats.StatBase;

public class CommandAchievement$1
implements Predicate {
    public final StatBase field_179606_b;
    public final CommandAchievement field_179607_c;
    public final EntityPlayerMP field_179608_a;

    /*
     * WARNING - void declaration
     */
    public CommandAchievement$1(CommandAchievement commandAchievement, EntityPlayerMP entityPlayerMP, StatBase statBase) {
        CommandAchievement$1 a;
        void a2;
        a.field_179607_c = a2;
        a.field_179608_a = entityPlayerMP;
        a.field_179606_b = statBase;
    }

    public boolean apply(Achievement a) {
        CommandAchievement$1 a2;
        if (a2.field_179608_a.getStatFile().hasAchievementUnlocked(a) && a != a2.field_179606_b) {
            return true;
        }
        return false;
    }
}

