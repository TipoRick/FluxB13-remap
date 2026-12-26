/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Sets
 */
package net.minecraft.scoreboard;

import com.google.common.collect.Sets;
import java.util.Collection;
import java.util.Set;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.scoreboard.Team;
import net.minecraft.scoreboard.Team$EnumVisible;
import net.minecraft.util.EnumChatFormatting;

public class ScorePlayerTeam
extends Team {
    private boolean allowFriendlyFire;
    private boolean canSeeFriendlyInvisibles;
    private String registeredName;
    private final Set membershipSet;
    private String teamNameSPT;
    private EnumChatFormatting chatFormat;
    private Team$EnumVisible nameTagVisibility;
    private Team$EnumVisible deathMessageVisibility;
    private String namePrefixSPT;
    private final Scoreboard theScoreboard;
    private final String colorSuffix;

    @Override
    public boolean getAllowFriendlyFire() {
        ScorePlayerTeam a;
        return a.allowFriendlyFire;
    }

    public void setNameTagVisibility(Team$EnumVisible a) {
        ScorePlayerTeam a2;
        a2.deathMessageVisibility = a;
        a2.theScoreboard.func_96513_c(a2);
    }

    public void setChatFormat(EnumChatFormatting a) {
        a.chatFormat = a;
    }

    /*
     * WARNING - void declaration
     */
    public ScorePlayerTeam(Scoreboard scoreboard, String string) {
        void a;
        void a2;
        ScorePlayerTeam a3;
        ScorePlayerTeam scorePlayerTeam = a3;
        ScorePlayerTeam scorePlayerTeam2 = a3;
        ScorePlayerTeam scorePlayerTeam3 = a3;
        ScorePlayerTeam scorePlayerTeam4 = a3;
        a3.membershipSet = Sets.newHashSet();
        scorePlayerTeam4.namePrefixSPT = "";
        scorePlayerTeam4.teamNameSPT = "";
        scorePlayerTeam3.allowFriendlyFire = true;
        scorePlayerTeam3.canSeeFriendlyInvisibles = true;
        scorePlayerTeam3.deathMessageVisibility = Team$EnumVisible.HIDE_FOR_OTHER_TEAMS;
        scorePlayerTeam2.nameTagVisibility = Team$EnumVisible.HIDE_FOR_OTHER_TEAMS;
        scorePlayerTeam2.chatFormat = EnumChatFormatting.BOLD;
        scorePlayerTeam2.theScoreboard = a2;
        scorePlayerTeam.colorSuffix = a;
        scorePlayerTeam.registeredName = string;
    }

    @Override
    public boolean getSeeFriendlyInvisiblesEnabled() {
        ScorePlayerTeam a;
        return a.canSeeFriendlyInvisibles;
    }

    @Override
    public String getRegisteredName() {
        ScorePlayerTeam a;
        return a.teamNameSPT;
    }

    public String getTeamName() {
        ScorePlayerTeam a;
        return a.colorSuffix;
    }

    public void func_98298_a(int a) {
        ScorePlayerTeam a2;
        a2.setSeeFriendlyInvisiblesEnabled((a & 1) > 0);
        a2.setAllowFriendlyFire((a & 2) > 0);
    }

    public void setAllowFriendlyFire(boolean a) {
        ScorePlayerTeam a2;
        a2.canSeeFriendlyInvisibles = a;
        a2.theScoreboard.func_96513_c(a2);
    }

    public void setTeamName(String a) {
        ScorePlayerTeam a2;
        a2.teamNameSPT = a;
        a2.theScoreboard.func_96513_c(a2);
    }

    public void setDeathMessageVisibility(Team$EnumVisible a) {
        ScorePlayerTeam a2;
        a2.nameTagVisibility = a;
        a2.theScoreboard.func_96513_c(a2);
    }

    public void setSeeFriendlyInvisiblesEnabled(boolean a) {
        ScorePlayerTeam a2;
        a2.allowFriendlyFire = a;
        a2.theScoreboard.func_96513_c(a2);
    }

    @Override
    public String formatString(String a) {
        ScorePlayerTeam a2;
        return new StringBuilder().insert(0, a2.getColorPrefix()).append(a).append(a2.getRegisteredName()).toString();
    }

    public void setNamePrefix(String a) {
        ScorePlayerTeam a2;
        if (a == null) {
            throw new IllegalArgumentException("Name cannot be null");
        }
        a2.registeredName = a;
        a2.theScoreboard.func_96513_c(a2);
    }

    public void setNameSuffix(String a) {
        ScorePlayerTeam a2;
        if (a == null) {
            throw new IllegalArgumentException("Prefix cannot be null");
        }
        a2.namePrefixSPT = a;
        a2.theScoreboard.func_96513_c(a2);
    }

    public static String formatPlayerName(Team a, String a2) {
        if (a == null) {
            return a2;
        }
        return a.method152(a2);
    }

    @Override
    public Collection getMembershipCollection() {
        ScorePlayerTeam a;
        return a.membershipSet;
    }

    public int func_98299_i() {
        ScorePlayerTeam a;
        int a2 = 0;
        if (a.getAllowFriendlyFire()) {
            a2 |= 1;
        }
        if (a.getSeeFriendlyInvisiblesEnabled()) {
            a2 |= 2;
        }
        return a2;
    }

    public String getColorPrefix() {
        ScorePlayerTeam a;
        return a.namePrefixSPT;
    }

    @Override
    public Team$EnumVisible getNameTagVisibility() {
        ScorePlayerTeam a;
        return a.deathMessageVisibility;
    }

    public EnumChatFormatting getChatFormat() {
        ScorePlayerTeam a;
        return a.chatFormat;
    }

    @Override
    public Team$EnumVisible getDeathMessageVisibility() {
        ScorePlayerTeam a;
        return a.nameTagVisibility;
    }

    public String getColorSuffix() {
        ScorePlayerTeam a;
        return a.registeredName;
    }
}

