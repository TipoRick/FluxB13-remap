/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 */
package net.minecraft.scoreboard;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.scoreboard.IScoreObjectiveCriteria;
import net.minecraft.scoreboard.Score;
import net.minecraft.scoreboard.ScoreObjective;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.util.EnumChatFormatting;

public class Scoreboard {
    private final Map scoreObjectives;
    private final Map scoreObjectiveCriterias;
    private final Map entitiesScoreObjectives;
    private final ScoreObjective[] objectiveDisplaySlots;
    private final Map teams;
    private final Map teamMemberships;
    private static String[] field_178823_g;

    public void removeObjectiveFromEntity(String a, ScoreObjective a2) {
    }

    public void func_96516_a(String a) {
    }

    public void func_181140_a(Entity a) {
        if (a != null && !(a instanceof EntityPlayer) && !a.doesEntityNotTriggerPressurePlate()) {
            Scoreboard a2;
            String a3 = a.getUniqueID().toString();
            a2.func_178820_a(a3, null);
            a2.removePlayerFromTeams(a3);
        }
    }

    public ScoreObjective getObjective(String a) {
        Scoreboard a2;
        return (ScoreObjective)a2.scoreObjectiveCriterias.get(a);
    }

    public Map getObjectivesForEntity(String a) {
        Scoreboard a2;
        Map a3 = (Map)a2.teamMemberships.get(a);
        if (a3 == null) {
            a3 = Maps.newHashMap();
        }
        return a3;
    }

    public void setObjectiveInDisplaySlot(int a, ScoreObjective a2) {
        a.objectiveDisplaySlots[a] = a2;
    }

    public ScorePlayerTeam getTeam(String a) {
        Scoreboard a2;
        if (a.length() > 16) {
            throw new IllegalArgumentException(new StringBuilder().insert(0, "The team name '").append(a).append("' is too long!").toString());
        }
        ScorePlayerTeam a3 = a2.getPlayersTeam(a);
        if (a3 != null) {
            throw new IllegalArgumentException(new StringBuilder().insert(0, "A team with the name '").append(a).append("' already exists!").toString());
        }
        ScorePlayerTeam scorePlayerTeam = a3 = new ScorePlayerTeam(a2, a);
        a2.teams.put(a, scorePlayerTeam);
        a2.broadcastTeamCreated(a3);
        return scorePlayerTeam;
    }

    public static Scoreboard() {
        field_178823_g = null;
    }

    public Collection getScoreObjectives() {
        Scoreboard a;
        return a.teams.values();
    }

    public static int getObjectiveDisplaySlotNumber(String a) {
        EnumChatFormatting a2;
        if (a.equalsIgnoreCase("list")) {
            return 0;
        }
        if (a.equalsIgnoreCase("sidebar")) {
            return 1;
        }
        if (a.equalsIgnoreCase("belowName")) {
            return 2;
        }
        if (a.startsWith("sidebar.team.") && (a2 = EnumChatFormatting.getValueByName(a.substring("sidebar.team.".length()))) != null && a2.getColorIndex() >= 0) {
            return a2.getColorIndex() + 3;
        }
        return -1;
    }

    public boolean entityHasObjective(String a, ScoreObjective a2) {
        Scoreboard a3;
        Map a4 = (Map)a3.teamMemberships.get(a);
        if (a4 == null) {
            return false;
        }
        if ((Score)a4.get(a2) != null) {
            return true;
        }
        return false;
    }

    public static String[] getDisplaySlotStrings() {
        if (field_178823_g == null) {
            int a;
            field_178823_g = new String[19];
            int n = a = 0;
            while (true) {
                if (n >= 19) break;
                int n2 = a++;
                Scoreboard.field_178823_g[n2] = Scoreboard.getObjectiveDisplaySlot(n2);
                n = a;
            }
        }
        return field_178823_g;
    }

    public ScorePlayerTeam createTeam(String a) {
        Scoreboard a2;
        return (ScorePlayerTeam)a2.entitiesScoreObjectives.get(a);
    }

    public void removeObjective(ScoreObjective a) {
    }

    public void removeTeam(ScorePlayerTeam a) {
        Scoreboard a2;
        a2.teams.remove(a.getTeamName());
        Iterator iterator = a.getMembershipCollection().iterator();
        Iterator iterator2 = iterator;
        while (iterator2.hasNext()) {
            String a3 = (String)iterator.next();
            iterator2 = iterator;
            a2.entitiesScoreObjectives.remove(a3);
        }
        a2.sendTeamUpdate(a);
    }

    public void func_96536_a(Score a) {
    }

    public ScorePlayerTeam getPlayersTeam(String a) {
        Scoreboard a2;
        return (ScorePlayerTeam)a2.teams.get(a);
    }

    public Score getValueFromObjective(String a, ScoreObjective a2) {
        Score a3;
        Scoreboard a4;
        if (a.length() > 40) {
            throw new IllegalArgumentException(new StringBuilder().insert(0, "The player name '").append(a).append("' is too long!").toString());
        }
        Map a5 = (Map)a4.teamMemberships.get(a);
        if (a5 == null) {
            a5 = Maps.newHashMap();
            a4.teamMemberships.put(a, a5);
        }
        if ((a3 = (Score)a5.get(a2)) == null) {
            a3 = new Score(a4, a2, a);
            a5.put(a2, a3);
        }
        return a3;
    }

    public boolean addPlayerToTeam(String a, String a2) {
        Scoreboard a3;
        if (a.length() > 40) {
            throw new IllegalArgumentException(new StringBuilder().insert(0, "The player name '").append(a).append("' is too long!").toString());
        }
        if (!a3.teams.containsKey(a2)) {
            return false;
        }
        Scoreboard scoreboard = a3;
        ScorePlayerTeam a4 = scoreboard.getPlayersTeam(a2);
        if (scoreboard.createTeam(a) != null) {
            a3.removePlayerFromTeams(a);
        }
        a3.entitiesScoreObjectives.put(a, a4);
        a4.getMembershipCollection().add(a);
        return true;
    }

    public Collection getSortedScores(ScoreObjective a) {
        Scoreboard a2;
        ArrayList a3 = Lists.newArrayList();
        Iterator iterator = a2.teamMemberships.values().iterator();
        while (iterator.hasNext()) {
            Score a4 = (Score)((Map)iterator.next()).get(a);
            if (a4 == null) continue;
            a3.add(a4);
        }
        ArrayList arrayList = a3;
        Collections.sort(arrayList, Score.scoreComparator);
        return arrayList;
    }

    public void broadcastTeamCreated(ScorePlayerTeam a) {
    }

    public Collection getObjectiveNames() {
        Scoreboard a;
        return a.teams.keySet();
    }

    public ScoreObjective addScoreObjective(String a, IScoreObjectiveCriteria a2) {
        Scoreboard a3;
        if (a.length() > 16) {
            throw new IllegalArgumentException(new StringBuilder().insert(0, "The objective name '").append(a).append("' is too long!").toString());
        }
        ScoreObjective a4 = a3.getObjective(a);
        if (a4 != null) {
            throw new IllegalArgumentException(new StringBuilder().insert(0, "An objective with the name '").append(a).append("' already exists!").toString());
        }
        a4 = new ScoreObjective(a3, a, a2);
        List a5 = (List)a3.scoreObjectives.get(a2);
        if (a5 == null) {
            a5 = Lists.newArrayList();
            a3.scoreObjectives.put(a2, a5);
        }
        a5.add(a4);
        a3.scoreObjectiveCriterias.put(a, a4);
        a3.onScoreObjectiveAdded(a4);
        return a4;
    }

    public void sendTeamUpdate(ScorePlayerTeam a) {
    }

    public Collection getScores() {
        Scoreboard a;
        return a.scoreObjectiveCriterias.values();
    }

    public void onScoreObjectiveAdded(ScoreObjective a) {
    }

    public void removePlayerFromTeam(String a, ScorePlayerTeam a2) {
        Scoreboard a3;
        if (a3.createTeam(a) != a2) {
            throw new IllegalStateException(new StringBuilder().insert(0, "Player is either on another team or not on any team. Cannot remove from team '").append(a2.getTeamName()).append("'.").toString());
        }
        a3.entitiesScoreObjectives.remove(a);
        a2.getMembershipCollection().remove(a);
    }

    public ScoreObjective getObjectiveInDisplaySlot(int a) {
        Scoreboard a2;
        return a2.objectiveDisplaySlots[a];
    }

    /*
     * Enabled aggressive block sorting
     */
    public static String getObjectiveDisplaySlot(int a) {
        switch (a) {
            case 0: {
                return "list";
            }
            case 1: {
                return "sidebar";
            }
            case 2: {
                return "belowName";
            }
        }
        if (a >= 3) {
            if (a <= 18) {
                EnumChatFormatting a2 = EnumChatFormatting.func_175744_a(a - 3);
                if (a2 != null && a2 != EnumChatFormatting.BOLD) {
                    return new StringBuilder().insert(0, "sidebar.team.").append(a2.getFriendlyName()).toString();
                }
            }
        }
        return null;
    }

    public void onObjectiveDisplayNameChanged(ScoreObjective a) {
        Iterator iterator;
        Scoreboard a2;
        a2.scoreObjectiveCriterias.remove(a.getDisplayName());
        int a3 = 0;
        int n = a3;
        while (true) {
            if (n >= 19) break;
            if (a2.getObjectiveInDisplaySlot(a3) == a) {
                a2.setObjectiveInDisplaySlot(a3, null);
            }
            n = ++a3;
        }
        List a22 = (List)a2.scoreObjectives.get(a.getCriteria());
        if (a22 != null) {
            a22.remove(a);
        }
        Iterator iterator2 = iterator = a2.teamMemberships.values().iterator();
        while (iterator2.hasNext()) {
            ((Map)iterator.next()).remove(a);
            iterator2 = iterator;
        }
        a2.onScoreObjectiveRemoved(a);
    }

    public void onScoreObjectiveRemoved(ScoreObjective a) {
    }

    public void func_96513_c(ScorePlayerTeam a) {
    }

    /*
     * Exception decompiling
     */
    static {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * java.lang.IllegalStateException: Invisible function parameters on a non-constructor (or reads of uninitialised local variables).
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.assignSSAIdentifiers(Op02WithProcessedDataAndRefs.java:1631)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.discoverStorageLiveness(Op02WithProcessedDataAndRefs.java:1871)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:461)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    public Collection getObjectivesFromCriteria(IScoreObjectiveCriteria a) {
        Scoreboard a2;
        Collection a3 = (Collection)a2.scoreObjectives.get(a);
        if (a3 == null) {
            return Lists.newArrayList();
        }
        return Lists.newArrayList((Iterable)a3);
    }

    public Collection getTeamNames() {
        Scoreboard a;
        return a.teamMemberships.keySet();
    }

    public void func_178820_a(String a, ScoreObjective a2) {
        Scoreboard a3;
        if (a2 == null) {
            Map a4 = (Map)a3.teamMemberships.remove(a);
            if (a4 != null) {
                a3.func_96516_a(a);
                return;
            }
        } else {
            Map a5 = (Map)a3.teamMemberships.get(a);
            if (a5 != null) {
                Score a6 = (Score)a5.remove(a2);
                if (a5.size() < 1) {
                    if ((Map)a3.teamMemberships.remove(a) != null) {
                        a3.func_96516_a(a);
                        return;
                    }
                } else if (a6 != null) {
                    a3.removeObjectiveFromEntity(a, a2);
                }
            }
        }
    }

    public boolean removePlayerFromTeams(String a) {
        Scoreboard a2;
        ScorePlayerTeam a3 = a2.createTeam(a);
        if (a3 != null) {
            a2.removePlayerFromTeam(a, a3);
            return true;
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    public Collection getTeams() {
        Iterator iterator;
        Scoreboard a;
        Collection a2 = a.teamMemberships.values();
        ArrayList a3 = Lists.newArrayList();
        Iterator iterator2 = iterator = a2.iterator();
        while (iterator2.hasNext()) {
            void a4;
            Map map = (Map)iterator.next();
            iterator2 = iterator;
            a3.addAll(a4.values());
        }
        return a3;
    }
}

