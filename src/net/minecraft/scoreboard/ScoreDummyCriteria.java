/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.scoreboard;

import java.util.List;
import net.minecraft.scoreboard.IScoreObjectiveCriteria;
import net.minecraft.scoreboard.IScoreObjectiveCriteria$EnumRenderType;

public class ScoreDummyCriteria
implements IScoreObjectiveCriteria {
    private final String dummyName;

    @Override
    public int func_96635_a(List a) {
        return 0;
    }

    @Override
    public boolean isReadOnly() {
        return false;
    }

    @Override
    public String getName() {
        ScoreDummyCriteria a;
        return a.dummyName;
    }

    /*
     * WARNING - void declaration
     */
    public ScoreDummyCriteria(String string) {
        void a;
        ScoreDummyCriteria a2;
        a2.dummyName = string;
        IScoreObjectiveCriteria.INSTANCES.put(a, a2);
    }

    @Override
    public IScoreObjectiveCriteria$EnumRenderType getRenderType() {
        return IScoreObjectiveCriteria$EnumRenderType.HEARTS;
    }
}

