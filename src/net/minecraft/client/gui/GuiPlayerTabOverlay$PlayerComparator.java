/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ComparisonChain
 */
package net.minecraft.client.gui;

import com.google.common.collect.ComparisonChain;
import java.util.Comparator;
import net.minecraft.client.gui.MapItemRenderer$1;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.world.WorldSettings$GameType;

public class GuiPlayerTabOverlay$PlayerComparator
implements Comparator {
    public GuiPlayerTabOverlay$PlayerComparator(MapItemRenderer$1 a) {
        a2();
        GuiPlayerTabOverlay$PlayerComparator a2;
    }

    public int compare(NetworkPlayerInfo a, NetworkPlayerInfo a2) {
        ScorePlayerTeam scorePlayerTeam;
        String string;
        NetworkPlayerInfo networkPlayerInfo;
        boolean bl;
        ScorePlayerTeam a3 = a.getPlayerTeam();
        ScorePlayerTeam a4 = a2.getPlayerTeam();
        ComparisonChain comparisonChain = ComparisonChain.start();
        if (a.getGameType() != WorldSettings$GameType.SPECTATOR) {
            bl = true;
            networkPlayerInfo = a2;
        } else {
            bl = false;
            networkPlayerInfo = a2;
        }
        ComparisonChain comparisonChain2 = comparisonChain.compareTrueFirst(bl, networkPlayerInfo.getGameType() != WorldSettings$GameType.SPECTATOR);
        if (a3 != null) {
            string = a3.getTeamName();
            scorePlayerTeam = a4;
        } else {
            string = "";
            scorePlayerTeam = a4;
        }
        return comparisonChain2.compare((Comparable)((Object)string), (Comparable)((Object)(scorePlayerTeam != null ? a4.getTeamName() : ""))).compare((Comparable)((Object)a.getGameProfile().getName()), (Comparable)((Object)a2.getGameProfile().getName())).result();
    }

    private GuiPlayerTabOverlay$PlayerComparator() {
        GuiPlayerTabOverlay$PlayerComparator a;
    }
}

