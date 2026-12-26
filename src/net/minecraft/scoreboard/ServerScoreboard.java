/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Sets
 */
package net.minecraft.scoreboard;

import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S3BPacketScoreboardObjective;
import net.minecraft.network.play.server.S3CPacketUpdateScore;
import net.minecraft.network.play.server.S3DPacketDisplayScoreboard;
import net.minecraft.network.play.server.S3EPacketTeams;
import net.minecraft.scoreboard.Score;
import net.minecraft.scoreboard.ScoreObjective;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.scoreboard.ScoreboardSaveData;
import net.minecraft.server.MinecraftServer;

public class ServerScoreboard
extends Scoreboard {
    private final Set field_96553_b = Sets.newHashSet();
    private final MinecraftServer scoreboardMCServer;
    private ScoreboardSaveData scoreboardSaveData;

    @Override
    public boolean addPlayerToTeam(String a, String a2) {
        ServerScoreboard a3;
        if (super.addPlayerToTeam(a, a2)) {
            ServerScoreboard serverScoreboard = a3;
            ScorePlayerTeam a4 = serverScoreboard.getPlayersTeam(a2);
            String[] stringArray = new String[1];
            stringArray[0] = a;
            serverScoreboard.scoreboardMCServer.ap().sendPacketToAllPlayers(new S3EPacketTeams(a4, Arrays.asList(stringArray), 3));
            a3.markSaveDataDirty();
            return true;
        }
        return false;
    }

    @Override
    public void broadcastTeamCreated(ScorePlayerTeam a) {
        ServerScoreboard a2;
        ServerScoreboard serverScoreboard = a2;
        super.sendTeamUpdate(a);
        serverScoreboard.scoreboardMCServer.ap().sendPacketToAllPlayers(new S3EPacketTeams(a, 1));
        serverScoreboard.markSaveDataDirty();
    }

    /*
     * WARNING - void declaration
     */
    public List func_96550_d(ScoreObjective a) {
        void a2;
        ArrayList arrayList = Lists.newArrayList();
        a2.add(new S3BPacketScoreboardObjective(a, 1));
        int a3 = 0;
        int n = a3;
        while (true) {
            ServerScoreboard a4;
            if (n >= 19) break;
            if (a4.getObjectiveInDisplaySlot(a3) == a) {
                a2.add(new S3DPacketDisplayScoreboard(a3, a));
            }
            n = ++a3;
        }
        return a2;
    }

    @Override
    public void onScoreObjectiveAdded(ScoreObjective a) {
        ServerScoreboard a2;
        ServerScoreboard serverScoreboard = a2;
        super.onScoreObjectiveRemoved(a);
        if (serverScoreboard.field_96553_b.contains(a)) {
            a2.onObjectiveDisplayNameChanged(a);
        }
        a2.markSaveDataDirty();
    }

    @Override
    public void func_96516_a(String a) {
        ServerScoreboard a2;
        ServerScoreboard serverScoreboard = a2;
        super.func_96516_a(a);
        serverScoreboard.scoreboardMCServer.ap().sendPacketToAllPlayers(new S3CPacketUpdateScore(a));
        serverScoreboard.markSaveDataDirty();
    }

    @Override
    public void sendTeamUpdate(ScorePlayerTeam a) {
        ServerScoreboard a2;
        ServerScoreboard serverScoreboard = a2;
        super.broadcastTeamCreated(a);
        serverScoreboard.scoreboardMCServer.ap().sendPacketToAllPlayers(new S3EPacketTeams(a, 0));
        serverScoreboard.markSaveDataDirty();
    }

    public ServerScoreboard(MinecraftServer minecraftServer) {
        ServerScoreboard a;
        a.scoreboardMCServer = minecraftServer;
    }

    /*
     * WARNING - void declaration
     */
    public List func_96548_f(ScoreObjective a) {
        Iterator iterator;
        ServerScoreboard a2;
        void a3;
        ArrayList arrayList = Lists.newArrayList();
        a3.add(new S3BPacketScoreboardObjective(a, 0));
        int a4 = 0;
        int n = a4;
        while (true) {
            if (n >= 19) break;
            if (a2.getObjectiveInDisplaySlot(a4) == a) {
                a3.add(new S3DPacketDisplayScoreboard(a4, a));
            }
            n = ++a4;
        }
        Iterator iterator2 = iterator = a2.getSortedScores(a).iterator();
        while (iterator2.hasNext()) {
            void a5;
            Score score = (Score)iterator.next();
            iterator2 = iterator;
            a3.add(new S3CPacketUpdateScore((Score)a5));
        }
        return a3;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public void setObjectiveInDisplaySlot(int a, ScoreObjective a) {
        v0 = a;
        a = v0.getObjectiveInDisplaySlot(a);
        super.setObjectiveInDisplaySlot(a, a);
        if (a == a || a == null) ** GOTO lbl10
        if (a.func_96552_h(a) > 0) {
            v1 = a;
            a.scoreboardMCServer.ap().sendPacketToAllPlayers(new S3DPacketDisplayScoreboard(a, a));
        } else {
            a.onObjectiveDisplayNameChanged(a);
lbl10:
            // 2 sources

            v1 = a;
        }
        if (v1 == null) ** GOTO lbl18
        if (a.field_96553_b.contains(a)) {
            v2 = a;
            v3 = v2;
            v2.scoreboardMCServer.ap().sendPacketToAllPlayers(new S3DPacketDisplayScoreboard(a, a));
        } else {
            a.func_96549_e(a);
lbl18:
            // 2 sources

            v3 = a;
        }
        v3.markSaveDataDirty();
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void onObjectiveDisplayNameChanged(ScoreObjective a) {
        ServerScoreboard a2;
        ServerScoreboard serverScoreboard = a2;
        List a3 = serverScoreboard.func_96550_d(a);
        for (EntityPlayerMP a4 : serverScoreboard.scoreboardMCServer.ap().getPlayerList()) {
            Iterator iterator = a3.iterator();
            while (iterator.hasNext()) {
                void a5;
                Iterator iterator2;
                Packet packet = (Packet)iterator2.next();
                iterator = iterator2;
                a4.playerNetServerHandler.sendPacket((Packet)a5);
            }
        }
        a2.field_96553_b.remove(a);
    }

    public int func_96552_h(ScoreObjective a) {
        int a2;
        int a3 = 0;
        int n = a2 = 0;
        while (true) {
            ServerScoreboard a4;
            if (n >= 19) break;
            if (a4.getObjectiveInDisplaySlot(a2) == a) {
                ++a3;
            }
            n = ++a2;
        }
        return a3;
    }

    public void markSaveDataDirty() {
        ServerScoreboard a;
        if (a.scoreboardSaveData != null) {
            a.scoreboardSaveData.markDirty();
        }
    }

    @Override
    public void func_96536_a(Score a) {
        ServerScoreboard a2;
        ServerScoreboard serverScoreboard = a2;
        super.func_96536_a(a);
        if (serverScoreboard.field_96553_b.contains(a.getObjective())) {
            a2.scoreboardMCServer.ap().sendPacketToAllPlayers(new S3CPacketUpdateScore(a));
        }
        a2.markSaveDataDirty();
    }

    @Override
    public void onScoreObjectiveRemoved(ScoreObjective a) {
        ServerScoreboard a2;
        ServerScoreboard serverScoreboard = a2;
        super.removeObjective(a);
        if (serverScoreboard.field_96553_b.contains(a)) {
            a2.scoreboardMCServer.ap().sendPacketToAllPlayers(new S3BPacketScoreboardObjective(a, 2));
        }
        a2.markSaveDataDirty();
    }

    /*
     * WARNING - void declaration
     */
    public void func_96549_e(ScoreObjective a) {
        ServerScoreboard a2;
        ServerScoreboard serverScoreboard = a2;
        List a3 = serverScoreboard.func_96548_f(a);
        for (EntityPlayerMP a4 : serverScoreboard.scoreboardMCServer.ap().getPlayerList()) {
            Iterator iterator = a3.iterator();
            while (iterator.hasNext()) {
                void a5;
                Iterator iterator2;
                Packet packet = (Packet)iterator2.next();
                iterator = iterator2;
                a4.playerNetServerHandler.sendPacket((Packet)a5);
            }
        }
        a2.field_96553_b.add(a);
    }

    @Override
    public void func_96513_c(ScorePlayerTeam a) {
        ServerScoreboard a2;
        ServerScoreboard serverScoreboard = a2;
        super.func_96513_c(a);
        serverScoreboard.scoreboardMCServer.ap().sendPacketToAllPlayers(new S3EPacketTeams(a, 2));
        serverScoreboard.markSaveDataDirty();
    }

    @Override
    public void func_178820_a(String a, ScoreObjective a2) {
        ServerScoreboard a3;
        ServerScoreboard serverScoreboard = a3;
        super.removeObjectiveFromEntity(a, a2);
        serverScoreboard.scoreboardMCServer.ap().sendPacketToAllPlayers(new S3CPacketUpdateScore(a, a2));
        serverScoreboard.markSaveDataDirty();
    }

    @Override
    public void removePlayerFromTeam(String a, ScorePlayerTeam a2) {
        ServerScoreboard a3;
        ServerScoreboard serverScoreboard = a3;
        super.removePlayerFromTeam(a, a2);
        String[] stringArray = new String[1];
        stringArray[0] = a;
        serverScoreboard.scoreboardMCServer.ap().sendPacketToAllPlayers(new S3EPacketTeams(a2, Arrays.asList(stringArray), 4));
        a3.markSaveDataDirty();
    }

    public void func_96547_a(ScoreboardSaveData a) {
        a.scoreboardSaveData = a;
    }

    public void sendDisplaySlotRemovalPackets(ScoreObjective a) {
        ServerScoreboard a2;
        ServerScoreboard serverScoreboard = a2;
        super.onScoreObjectiveAdded(a);
        serverScoreboard.markSaveDataDirty();
    }
}

