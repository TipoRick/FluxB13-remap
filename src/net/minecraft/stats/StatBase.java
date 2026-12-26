/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.stats;

import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.Locale;
import net.minecraft.event.HoverEvent;
import net.minecraft.event.HoverEvent$Action;
import net.minecraft.scoreboard.IScoreObjectiveCriteria;
import net.minecraft.stats.IStatType;
import net.minecraft.stats.ObjectiveStat;
import net.minecraft.stats.StatBase$1;
import net.minecraft.stats.StatBase$2;
import net.minecraft.stats.StatBase$3;
import net.minecraft.stats.StatBase$4;
import net.minecraft.stats.StatList;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.IChatComponent;

public class StatBase {
    public static IStatType type;
    private final IScoreObjectiveCriteria field_150957_c;
    public static IStatType simpleStatType;
    private static NumberFormat numberFormat;
    private Class field_150956_d;
    private static DecimalFormat decimalFormat;
    public boolean isIndependent;
    public final String statId;
    private final IStatType timeStatType;
    public static IStatType distanceStatType;
    private final IChatComponent statName;
    public static IStatType field_111202_k;

    public StatBase initIndependentStat() {
        StatBase a;
        a.isIndependent = true;
        return a;
    }

    public static DecimalFormat access$100() {
        return decimalFormat;
    }

    public String format(int a) {
        StatBase a2;
        return a2.timeStatType.format(a);
    }

    public String toString() {
        StatBase a;
        return new StringBuilder().insert(0, "Stat{id=").append(a.statId).append(", nameId=").append(a.statName).append(", awardLocallyOnly=").append(a.isIndependent).append(", formatter=").append(a.timeStatType).append(", objectiveCriteria=").append(a.field_150957_c).append('}').toString();
    }

    public static NumberFormat access$000() {
        return numberFormat;
    }

    public boolean isAchievement() {
        return false;
    }

    public Class func_150954_l() {
        StatBase a;
        return a.field_150956_d;
    }

    public int hashCode() {
        StatBase a;
        return a.statId.hashCode();
    }

    static {
        numberFormat = NumberFormat.getIntegerInstance(Locale.US);
        simpleStatType = new StatBase$1();
        decimalFormat = new DecimalFormat("########0.00");
        field_111202_k = new StatBase$2();
        type = new StatBase$3();
        distanceStatType = new StatBase$4();
    }

    public IScoreObjectiveCriteria func_150952_k() {
        StatBase a;
        return a.field_150957_c;
    }

    /*
     * WARNING - void declaration
     */
    public IChatComponent getStatName() {
        void a;
        StatBase a2;
        IChatComponent iChatComponent = a2.statName.createCopy();
        void v0 = a;
        iChatComponent.getChatStyle().setColor(EnumChatFormatting.GOLD);
        v0.getChatStyle().setChatHoverEvent(new HoverEvent(HoverEvent$Action.SHOW_ACHIEVEMENT, new ChatComponentText(a2.statId)));
        return v0;
    }

    public IChatComponent func_150955_j() {
        StatBase a;
        IChatComponent a2 = a.getStatName();
        IChatComponent iChatComponent = new ChatComponentText("[").appendSibling(a2).appendText("]");
        iChatComponent.setChatStyle(a2.getChatStyle());
        return iChatComponent;
    }

    public StatBase func_150953_b(Class a) {
        StatBase a2;
        a2.field_150956_d = a;
        return a2;
    }

    public boolean equals(Object a) {
        StatBase a2;
        if (a2 == a) {
            return true;
        }
        if (a != null && a2.getClass() == a.getClass()) {
            StatBase a3 = (StatBase)a;
            return a2.statId.equals(a3.statId);
        }
        return false;
    }

    public StatBase(String a, IChatComponent a2) {
        a3(a, a2, simpleStatType);
        StatBase a3;
    }

    /*
     * WARNING - void declaration
     */
    public StatBase(String string, IChatComponent iChatComponent, IStatType iStatType) {
        void a;
        void a2;
        StatBase a3;
        StatBase statBase = a3;
        a3.statId = a2;
        statBase.statName = a;
        statBase.timeStatType = iStatType;
        StatBase statBase2 = a3;
        statBase.field_150957_c = new ObjectiveStat(a3);
        IScoreObjectiveCriteria.INSTANCES.put(a3.field_150957_c.getName(), a3.field_150957_c);
    }

    public StatBase registerStat() {
        StatBase a;
        if (StatList.oneShotStats.containsKey(a.statId)) {
            throw new RuntimeException(new StringBuilder().insert(0, "Duplicate stat id: \"").append(((StatBase)StatList.oneShotStats.get((Object)a.statId)).statName).append("\" and \"").append(a.statName).append("\" at id ").append(a.statId).toString());
        }
        StatList.generalStats.add(a);
        StatList.oneShotStats.put(a.statId, a);
        return a;
    }
}

