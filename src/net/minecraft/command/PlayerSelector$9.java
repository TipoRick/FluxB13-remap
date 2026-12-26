/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 */
package net.minecraft.command;

import com.google.common.base.Predicate;
import java.util.Map;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.scoreboard.ScoreObjective;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.server.MinecraftServer;

public final class PlayerSelector$9
implements Predicate {
    public final Map field_179604_a;

    public boolean apply(Entity a) {
        PlayerSelector$9 a2;
        Scoreboard a3 = MinecraftServer.N().a(0).getScoreboard();
        for (Map.Entry a4 : a2.field_179604_a.entrySet()) {
            String a5;
            ScoreObjective a6;
            String a7 = (String)a4.getKey();
            boolean a8 = false;
            if (a7.endsWith("_min")) {
                if (a7.length() > 4) {
                    a8 = true;
                    String string = a7;
                    a7 = string.substring(0, string.length() - 4);
                }
            }
            if ((a6 = a3.getObjective(a7)) == null) {
                return false;
            }
            String string = a5 = a instanceof EntityPlayerMP ? a.getSplashSound() : a.getUniqueID().toString();
            if (!a3.entityHasObjective(a5, a6)) {
                return false;
            }
            int a9 = a3.getValueFromObjective(a5, a6).getScorePoints();
            if (a9 < (Integer)a4.getValue() && a8) {
                return false;
            }
            if (a9 <= (Integer)a4.getValue() || a8) continue;
            return false;
        }
        return true;
    }

    public PlayerSelector$9(Map map) {
        PlayerSelector$9 a;
        a.field_179604_a = map;
    }
}

