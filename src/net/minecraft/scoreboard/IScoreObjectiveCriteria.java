/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 */
package net.minecraft.scoreboard;

import com.google.common.collect.Maps;
import java.util.List;
import java.util.Map;
import net.minecraft.scoreboard.GoalColor;
import net.minecraft.scoreboard.IScoreObjectiveCriteria$EnumRenderType;
import net.minecraft.scoreboard.ScoreDummyCriteria;
import net.minecraft.scoreboard.ScoreHealthCriteria;
import net.minecraft.util.EnumChatFormatting;

public interface IScoreObjectiveCriteria {
    public static final IScoreObjectiveCriteria[] field_178792_h;
    public static final IScoreObjectiveCriteria DUMMY;
    public static final IScoreObjectiveCriteria TRIGGER;
    public static final IScoreObjectiveCriteria deathCount;
    public static final IScoreObjectiveCriteria playerKillCount;
    public static final IScoreObjectiveCriteria totalKillCount;
    public static final Map INSTANCES;
    public static final IScoreObjectiveCriteria[] field_178793_i;
    public static final IScoreObjectiveCriteria health;

    public int func_96635_a(List var1);

    public String getName();

    public IScoreObjectiveCriteria$EnumRenderType getRenderType();

    static {
        INSTANCES = Maps.newHashMap();
        totalKillCount = new ScoreDummyCriteria("dummy");
        health = new ScoreDummyCriteria("trigger");
        playerKillCount = new ScoreDummyCriteria("deathCount");
        deathCount = new ScoreDummyCriteria("playerKillCount");
        TRIGGER = new ScoreDummyCriteria("totalKillCount");
        DUMMY = new ScoreHealthCriteria("health");
        IScoreObjectiveCriteria[] iScoreObjectiveCriteriaArray = new IScoreObjectiveCriteria[16];
        iScoreObjectiveCriteriaArray[0] = new GoalColor("teamkill.", EnumChatFormatting.LIGHT_PURPLE);
        iScoreObjectiveCriteriaArray[1] = new GoalColor("teamkill.", EnumChatFormatting.AQUA);
        iScoreObjectiveCriteriaArray[2] = new GoalColor("teamkill.", EnumChatFormatting.ITALIC);
        iScoreObjectiveCriteriaArray[3] = new GoalColor("teamkill.", EnumChatFormatting.DARK_PURPLE);
        iScoreObjectiveCriteriaArray[4] = new GoalColor("teamkill.", EnumChatFormatting.UNDERLINE);
        iScoreObjectiveCriteriaArray[5] = new GoalColor("teamkill.", EnumChatFormatting.DARK_BLUE);
        iScoreObjectiveCriteriaArray[6] = new GoalColor("teamkill.", EnumChatFormatting.DARK_GREEN);
        iScoreObjectiveCriteriaArray[7] = new GoalColor("teamkill.", EnumChatFormatting.GOLD);
        iScoreObjectiveCriteriaArray[8] = new GoalColor("teamkill.", EnumChatFormatting.RESET);
        iScoreObjectiveCriteriaArray[9] = new GoalColor("teamkill.", EnumChatFormatting.BLACK);
        iScoreObjectiveCriteriaArray[10] = new GoalColor("teamkill.", EnumChatFormatting.BLUE);
        iScoreObjectiveCriteriaArray[11] = new GoalColor("teamkill.", EnumChatFormatting.GRAY);
        iScoreObjectiveCriteriaArray[12] = new GoalColor("teamkill.", EnumChatFormatting.RED);
        iScoreObjectiveCriteriaArray[13] = new GoalColor("teamkill.", EnumChatFormatting.GREEN);
        iScoreObjectiveCriteriaArray[14] = new GoalColor("teamkill.", EnumChatFormatting.DARK_GRAY);
        iScoreObjectiveCriteriaArray[15] = new GoalColor("teamkill.", EnumChatFormatting.DARK_RED);
        field_178792_h = iScoreObjectiveCriteriaArray;
        IScoreObjectiveCriteria[] iScoreObjectiveCriteriaArray2 = new IScoreObjectiveCriteria[16];
        iScoreObjectiveCriteriaArray2[0] = new GoalColor("killedByTeam.", EnumChatFormatting.LIGHT_PURPLE);
        iScoreObjectiveCriteriaArray2[1] = new GoalColor("killedByTeam.", EnumChatFormatting.AQUA);
        iScoreObjectiveCriteriaArray2[2] = new GoalColor("killedByTeam.", EnumChatFormatting.ITALIC);
        iScoreObjectiveCriteriaArray2[3] = new GoalColor("killedByTeam.", EnumChatFormatting.DARK_PURPLE);
        iScoreObjectiveCriteriaArray2[4] = new GoalColor("killedByTeam.", EnumChatFormatting.UNDERLINE);
        iScoreObjectiveCriteriaArray2[5] = new GoalColor("killedByTeam.", EnumChatFormatting.DARK_BLUE);
        iScoreObjectiveCriteriaArray2[6] = new GoalColor("killedByTeam.", EnumChatFormatting.DARK_GREEN);
        iScoreObjectiveCriteriaArray2[7] = new GoalColor("killedByTeam.", EnumChatFormatting.GOLD);
        iScoreObjectiveCriteriaArray2[8] = new GoalColor("killedByTeam.", EnumChatFormatting.RESET);
        iScoreObjectiveCriteriaArray2[9] = new GoalColor("killedByTeam.", EnumChatFormatting.BLACK);
        iScoreObjectiveCriteriaArray2[10] = new GoalColor("killedByTeam.", EnumChatFormatting.BLUE);
        iScoreObjectiveCriteriaArray2[11] = new GoalColor("killedByTeam.", EnumChatFormatting.GRAY);
        iScoreObjectiveCriteriaArray2[12] = new GoalColor("killedByTeam.", EnumChatFormatting.RED);
        iScoreObjectiveCriteriaArray2[13] = new GoalColor("killedByTeam.", EnumChatFormatting.GREEN);
        iScoreObjectiveCriteriaArray2[14] = new GoalColor("killedByTeam.", EnumChatFormatting.DARK_GRAY);
        iScoreObjectiveCriteriaArray2[15] = new GoalColor("killedByTeam.", EnumChatFormatting.DARK_RED);
        field_178793_i = iScoreObjectiveCriteriaArray2;
    }

    public boolean isReadOnly();
}

