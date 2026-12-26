/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.scoreboard;

import java.util.Comparator;
import net.minecraft.scoreboard.Score;

public final class Score$1
implements Comparator {
    public Score$1() {
        Score$1 a;
    }

    public int compare(Score a, Score a2) {
        if (a.getScorePoints() > a2.getScorePoints()) {
            return 1;
        }
        if (a.getScorePoints() < a2.getScorePoints()) {
            return -1;
        }
        return a2.getPlayerName().compareToIgnoreCase(a.getPlayerName());
    }
}

