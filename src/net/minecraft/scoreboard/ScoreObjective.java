/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.scoreboard;

import net.minecraft.scoreboard.IScoreObjectiveCriteria;
import net.minecraft.scoreboard.IScoreObjectiveCriteria$EnumRenderType;
import net.minecraft.scoreboard.Scoreboard;

public class ScoreObjective {
    private final String name;
    private String displayName;
    private final IScoreObjectiveCriteria objectiveCriteria;
    private final Scoreboard theScoreboard;
    private IScoreObjectiveCriteria$EnumRenderType renderType;

    /*
     * WARNING - void declaration
     */
    public ScoreObjective(Scoreboard scoreboard, String string, IScoreObjectiveCriteria iScoreObjectiveCriteria) {
        void a;
        void a2;
        void a3;
        ScoreObjective a4;
        ScoreObjective scoreObjective = a4;
        ScoreObjective scoreObjective2 = a4;
        a4.theScoreboard = a3;
        scoreObjective2.name = a2;
        scoreObjective2.objectiveCriteria = a;
        scoreObjective.displayName = a2;
        scoreObjective.renderType = iScoreObjectiveCriteria.getRenderType();
    }

    public static String method2644(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = 5 << 4 ^ (2 ^ 5);
        int cfr_ignored_0 = (3 ^ 5) << 3 ^ (2 ^ 5);
        int n4 = n2;
        int n5 = 4 << 4 ^ 5;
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

    public IScoreObjectiveCriteria$EnumRenderType getRenderType() {
        ScoreObjective a;
        return a.renderType;
    }

    public void setDisplayName(String a) {
        ScoreObjective a2;
        a2.displayName = a;
        a2.theScoreboard.removeObjective(a2);
    }

    public IScoreObjectiveCriteria getCriteria() {
        ScoreObjective a;
        return a.objectiveCriteria;
    }

    public void setRenderType(IScoreObjectiveCriteria$EnumRenderType a) {
        ScoreObjective a2;
        a2.renderType = a;
        a2.theScoreboard.removeObjective(a2);
    }

    public String getName() {
        ScoreObjective a;
        return a.displayName;
    }

    public String getDisplayName() {
        ScoreObjective a;
        return a.name;
    }

    public Scoreboard getScoreboard() {
        ScoreObjective a;
        return a.theScoreboard;
    }
}

