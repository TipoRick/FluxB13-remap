/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.scoreboard;

import java.util.List;
import net.minecraft.scoreboard.IScoreObjectiveCriteria;
import net.minecraft.scoreboard.IScoreObjectiveCriteria$EnumRenderType;
import net.minecraft.util.EnumChatFormatting;

public class GoalColor
implements IScoreObjectiveCriteria {
    private final String goalName;

    @Override
    public int func_96635_a(List a) {
        return 0;
    }

    @Override
    public boolean isReadOnly() {
        return false;
    }

    /*
     * WARNING - void declaration
     */
    public GoalColor(String string, EnumChatFormatting enumChatFormatting) {
        void a;
        void a2;
        GoalColor a3;
        GoalColor goalColor = a3;
        goalColor.goalName = (String)a2 + a.getFriendlyName();
        IScoreObjectiveCriteria.INSTANCES.put(a3.goalName, a3);
    }

    @Override
    public IScoreObjectiveCriteria$EnumRenderType getRenderType() {
        return IScoreObjectiveCriteria$EnumRenderType.HEARTS;
    }

    @Override
    public String getName() {
        GoalColor a;
        return a.goalName;
    }
}

