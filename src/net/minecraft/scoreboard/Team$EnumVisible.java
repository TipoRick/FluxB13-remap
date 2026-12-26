/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 */
package net.minecraft.scoreboard;

import com.google.common.collect.Maps;
import java.util.Map;

public final class Team$EnumVisible
extends Enum {
    private static final Team$EnumVisible[] $VALUES;
    public static final /* enum */ Team$EnumVisible ALWAYS;
    public final String internalName;
    private static Map field_178828_g;
    public static final /* enum */ Team$EnumVisible NEVER;
    public final int id;
    public static final /* enum */ Team$EnumVisible HIDE_FOR_OTHER_TEAMS;
    public static final /* enum */ Team$EnumVisible HIDE_FOR_OWN_TEAM;

    public static Team$EnumVisible func_178824_a(String a) {
        return (Team$EnumVisible)((Object)field_178828_g.get(a));
    }

    public static Team$EnumVisible valueOf(String a) {
        return Enum.valueOf(Team$EnumVisible.class, a);
    }

    public static String[] func_178825_a() {
        return field_178828_g.keySet().toArray(new String[field_178828_g.size()]);
    }

    public static Team$EnumVisible[] values() {
        return (Team$EnumVisible[])$VALUES.clone();
    }

    /*
     * WARNING - void declaration
     */
    private Team$EnumVisible() {
        void var4_1;
        void a;
        void var2_-1;
        void var1_-1;
        Team$EnumVisible a2;
        Team$EnumVisible team$EnumVisible = a2;
        team$EnumVisible.internalName = a;
        team$EnumVisible.id = var4_1;
    }

    static {
        int n;
        HIDE_FOR_OTHER_TEAMS = new Team$EnumVisible("ALWAYS", 0, "always", 0);
        NEVER = new Team$EnumVisible("NEVER", 1, "never", 1);
        ALWAYS = new Team$EnumVisible("HIDE_FOR_OTHER_TEAMS", 2, "hideForOtherTeams", 2);
        HIDE_FOR_OWN_TEAM = new Team$EnumVisible("HIDE_FOR_OWN_TEAM", 3, "hideForOwnTeam", 3);
        Team$EnumVisible[] team$EnumVisibleArray = new Team$EnumVisible[4];
        team$EnumVisibleArray[0] = HIDE_FOR_OTHER_TEAMS;
        team$EnumVisibleArray[1] = NEVER;
        team$EnumVisibleArray[2] = ALWAYS;
        team$EnumVisibleArray[3] = HIDE_FOR_OWN_TEAM;
        $VALUES = team$EnumVisibleArray;
        field_178828_g = Maps.newHashMap();
        Team$EnumVisible[] team$EnumVisibleArray2 = Team$EnumVisible.values();
        int n2 = team$EnumVisibleArray2.length;
        int n3 = n = 0;
        while (n3 < n2) {
            Team$EnumVisible a = team$EnumVisibleArray2[n];
            field_178828_g.put(a.internalName, a);
            n3 = ++n;
        }
    }
}

