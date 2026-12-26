/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Sets
 */
package net.minecraft.command.server;

import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.CommandResultStats$Type;
import net.minecraft.command.ICommand;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.SyntaxErrorException;
import net.minecraft.command.WrongUsageException;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.JsonToNBT;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTUtil;
import net.minecraft.scoreboard.IScoreObjectiveCriteria;
import net.minecraft.scoreboard.Score;
import net.minecraft.scoreboard.ScoreObjective;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.scoreboard.Team$EnumVisible;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.world.MinecraftException;

public class CommandScoreboard
extends CommandBase {
    public CommandScoreboard() {
        CommandScoreboard a;
    }

    public ScorePlayerTeam getTeam(String a) throws CommandException {
        CommandScoreboard a2;
        ScorePlayerTeam a3 = a2.getScoreboard().getPlayersTeam(a);
        if (a3 == null) {
            Object[] objectArray = new Object[1];
            objectArray[0] = a;
            throw new CommandException("commands.scoreboard.teamNotFound", objectArray);
        }
        return a3;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public List addTabCompletionOptions(ICommandSender a, String[] a2, BlockPos a3) {
        CommandScoreboard a4;
        if (a2.length == 1) {
            String[] stringArray = new String[3];
            stringArray[0] = "objectives";
            stringArray[1] = "players";
            stringArray[2] = "teams";
            return CommandScoreboard.getListOfStringsMatchingLastWord(a2, stringArray);
        }
        if (a2[0].equalsIgnoreCase("objectives")) {
            if (a2.length == 2) {
                String[] stringArray = new String[4];
                stringArray[0] = "list";
                stringArray[1] = "add";
                stringArray[2] = "remove";
                stringArray[3] = "setdisplay";
                return CommandScoreboard.getListOfStringsMatchingLastWord(a2, stringArray);
            }
            if (a2[1].equalsIgnoreCase("add")) {
                if (a2.length != 4) return null;
                Set a5 = IScoreObjectiveCriteria.INSTANCES.keySet();
                return CommandScoreboard.getListOfStringsMatchingLastWord(a2, a5);
            }
            if (a2[1].equalsIgnoreCase("remove")) {
                if (a2.length != 3) return null;
                return CommandScoreboard.getListOfStringsMatchingLastWord(a2, a4.func_147184_a(false));
            }
            if (!a2[1].equalsIgnoreCase("setdisplay")) return null;
            if (a2.length == 3) {
                return CommandScoreboard.getListOfStringsMatchingLastWord(a2, Scoreboard.getDisplaySlotStrings());
            }
            if (a2.length != 4) return null;
            return CommandScoreboard.getListOfStringsMatchingLastWord(a2, a4.func_147184_a(false));
        }
        if (a2[0].equalsIgnoreCase("players")) {
            if (a2.length == 2) {
                String[] stringArray = new String[8];
                stringArray[0] = "set";
                stringArray[1] = "add";
                stringArray[2] = "remove";
                stringArray[3] = "reset";
                stringArray[4] = "list";
                stringArray[5] = "enable";
                stringArray[6] = "test";
                stringArray[7] = "operation";
                return CommandScoreboard.getListOfStringsMatchingLastWord(a2, stringArray);
            }
            if (!a2[1].equalsIgnoreCase("set")) {
                if (!a2[1].equalsIgnoreCase("add")) {
                    if (!a2[1].equalsIgnoreCase("remove")) {
                        if (!a2[1].equalsIgnoreCase("reset")) {
                            if (a2[1].equalsIgnoreCase("enable")) {
                                if (a2.length == 3) {
                                    return CommandScoreboard.getListOfStringsMatchingLastWord(a2, MinecraftServer.N().K());
                                }
                                if (a2.length != 4) return null;
                                return CommandScoreboard.getListOfStringsMatchingLastWord(a2, a4.func_175782_e());
                            }
                            if (!a2[1].equalsIgnoreCase("list")) {
                                if (!a2[1].equalsIgnoreCase("test")) {
                                    if (!a2[1].equalsIgnoreCase("operation")) return null;
                                    if (a2.length == 3) {
                                        return CommandScoreboard.getListOfStringsMatchingLastWord(a2, a4.getScoreboard().getTeamNames());
                                    }
                                    if (a2.length == 4) {
                                        return CommandScoreboard.getListOfStringsMatchingLastWord(a2, a4.func_147184_a(true));
                                    }
                                    if (a2.length == 5) {
                                        String[] stringArray = new String[9];
                                        stringArray[0] = "+=";
                                        stringArray[1] = "-=";
                                        stringArray[2] = "*=";
                                        stringArray[3] = "/=";
                                        stringArray[4] = "%=";
                                        stringArray[5] = "=";
                                        stringArray[6] = "<";
                                        stringArray[7] = ">";
                                        stringArray[8] = "><";
                                        return CommandScoreboard.getListOfStringsMatchingLastWord(a2, stringArray);
                                    }
                                    if (a2.length == 6) {
                                        return CommandScoreboard.getListOfStringsMatchingLastWord(a2, MinecraftServer.N().K());
                                    }
                                    if (a2.length != 7) return null;
                                    return CommandScoreboard.getListOfStringsMatchingLastWord(a2, a4.func_147184_a(false));
                                }
                            }
                            if (a2.length == 3) {
                                return CommandScoreboard.getListOfStringsMatchingLastWord(a2, a4.getScoreboard().getTeamNames());
                            }
                            if (a2.length != 4) return null;
                            if (!a2[1].equalsIgnoreCase("test")) return null;
                            return CommandScoreboard.getListOfStringsMatchingLastWord(a2, a4.func_147184_a(false));
                        }
                    }
                }
            }
            if (a2.length == 3) {
                return CommandScoreboard.getListOfStringsMatchingLastWord(a2, MinecraftServer.N().K());
            }
            if (a2.length != 4) return null;
            return CommandScoreboard.getListOfStringsMatchingLastWord(a2, a4.func_147184_a(true));
        }
        if (!a2[0].equalsIgnoreCase("teams")) return null;
        if (a2.length == 2) {
            String[] stringArray = new String[7];
            stringArray[0] = "add";
            stringArray[1] = "remove";
            stringArray[2] = "join";
            stringArray[3] = "leave";
            stringArray[4] = "empty";
            stringArray[5] = "list";
            stringArray[6] = "option";
            return CommandScoreboard.getListOfStringsMatchingLastWord(a2, stringArray);
        }
        if (a2[1].equalsIgnoreCase("join")) {
            if (a2.length == 3) {
                return CommandScoreboard.getListOfStringsMatchingLastWord(a2, a4.getScoreboard().getObjectiveNames());
            }
            if (a2.length < 4) return null;
            return CommandScoreboard.getListOfStringsMatchingLastWord(a2, MinecraftServer.N().K());
        }
        if (a2[1].equalsIgnoreCase("leave")) {
            return CommandScoreboard.getListOfStringsMatchingLastWord(a2, MinecraftServer.N().K());
        }
        if (!a2[1].equalsIgnoreCase("empty")) {
            if (!a2[1].equalsIgnoreCase("list")) {
                if (!a2[1].equalsIgnoreCase("remove")) {
                    if (!a2[1].equalsIgnoreCase("option")) return null;
                    if (a2.length == 3) {
                        return CommandScoreboard.getListOfStringsMatchingLastWord(a2, a4.getScoreboard().getObjectiveNames());
                    }
                    if (a2.length == 4) {
                        String[] stringArray = new String[5];
                        stringArray[0] = "color";
                        stringArray[1] = "friendlyfire";
                        stringArray[2] = "seeFriendlyInvisibles";
                        stringArray[3] = "nametagVisibility";
                        stringArray[4] = "deathMessageVisibility";
                        return CommandScoreboard.getListOfStringsMatchingLastWord(a2, stringArray);
                    }
                    if (a2.length != 5) return null;
                    if (a2[3].equalsIgnoreCase("color")) {
                        return CommandScoreboard.getListOfStringsMatchingLastWord(a2, EnumChatFormatting.getValidValues(true, false));
                    }
                    if (a2[3].equalsIgnoreCase("nametagVisibility")) return CommandScoreboard.getListOfStringsMatchingLastWord(a2, Team$EnumVisible.func_178825_a());
                    if (a2[3].equalsIgnoreCase("deathMessageVisibility")) {
                        return CommandScoreboard.getListOfStringsMatchingLastWord(a2, Team$EnumVisible.func_178825_a());
                    }
                    if (!a2[3].equalsIgnoreCase("friendlyfire")) {
                        if (!a2[3].equalsIgnoreCase("seeFriendlyInvisibles")) return null;
                    }
                    String[] stringArray = new String[2];
                    stringArray[0] = "true";
                    stringArray[1] = "false";
                    return CommandScoreboard.getListOfStringsMatchingLastWord(a2, stringArray);
                }
            }
        }
        if (a2.length != 3) return null;
        return CommandScoreboard.getListOfStringsMatchingLastWord(a2, a4.getScoreboard().getObjectiveNames());
    }

    public void addObjective(ICommandSender a, String[] a2, int a3) throws CommandException {
        CommandScoreboard a4;
        String a5 = a2[a3];
        ++a3;
        Scoreboard a6 = a4.getScoreboard();
        if (a6.getPlayersTeam(a5) != null) {
            Object[] objectArray = new Object[1];
            objectArray[0] = a5;
            throw new CommandException("commands.scoreboard.teams.add.alreadyExists", objectArray);
        }
        if (a5.length() > 16) {
            Object[] objectArray = new Object[2];
            objectArray[0] = a5;
            objectArray[1] = 16;
            throw new SyntaxErrorException("commands.scoreboard.teams.add.tooLong", objectArray);
        }
        if (a5.length() == 0) {
            throw new WrongUsageException("commands.scoreboard.teams.add.usage", new Object[0]);
        }
        if (a2.length > a3) {
            String a7 = CommandScoreboard.getChatComponentFromNthArg(a, a2, a3).getFormattedText();
            if (a7.length() > 32) {
                Object[] objectArray = new Object[2];
                objectArray[0] = a7;
                objectArray[1] = 32;
                throw new SyntaxErrorException("commands.scoreboard.teams.add.displayTooLong", objectArray);
            }
            if (a7.length() > 0) {
                a6.getTeam(a5).setNamePrefix(a7);
            } else {
                a6.getTeam(a5);
            }
        } else {
            a6.getTeam(a5);
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = a5;
        CommandScoreboard.notifyOperators(a, (ICommand)a4, "commands.scoreboard.teams.add.success", objectArray);
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 2;
    }

    public List func_175782_e() {
        CommandScoreboard a;
        Collection a2 = a.getScoreboard().getScores();
        ArrayList a3 = Lists.newArrayList();
        for (ScoreObjective a4 : a2) {
            if (a4.getCriteria() != IScoreObjectiveCriteria.health) continue;
            a3.add(a4.getDisplayName());
        }
        return a3;
    }

    public void addTeam(ICommandSender a, String[] a2, int a3) throws CommandException {
        CommandScoreboard a4;
        Scoreboard a5 = a4.getScoreboard();
        String a6 = a2[a3];
        ++a3;
        int a7 = Scoreboard.getObjectiveDisplaySlotNumber(a6);
        ScoreObjective a8 = null;
        if (a2.length == 4) {
            a8 = a4.getObjective(a2[a3], false);
        }
        if (a7 < 0) {
            Object[] objectArray = new Object[1];
            objectArray[0] = a6;
            throw new CommandException("commands.scoreboard.objectives.setdisplay.invalidSlot", objectArray);
        }
        a5.setObjectiveInDisplaySlot(a7, a8);
        if (a8 != null) {
            Object[] objectArray = new Object[2];
            objectArray[0] = Scoreboard.getObjectiveDisplaySlot(a7);
            objectArray[1] = a8.getDisplayName();
            CommandScoreboard.notifyOperators(a, (ICommand)a4, "commands.scoreboard.objectives.setdisplay.successSet", objectArray);
            return;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = Scoreboard.getObjectiveDisplaySlot(a7);
        CommandScoreboard.notifyOperators(a, (ICommand)a4, "commands.scoreboard.objectives.setdisplay.successCleared", objectArray);
    }

    @Override
    public String getCommandName() {
        return "scoreboard";
    }

    /*
     * WARNING - void declaration
     */
    public void removeObjective(ICommandSender a, String a2) throws CommandException {
        void a3;
        CommandScoreboard a4;
        CommandScoreboard commandScoreboard = a4;
        Scoreboard a5 = commandScoreboard.getScoreboard();
        ScoreObjective scoreObjective = commandScoreboard.getObjective(a2, false);
        a5.onObjectiveDisplayNameChanged((ScoreObjective)a3);
        Object[] objectArray = new Object[1];
        objectArray[0] = a2;
        CommandScoreboard.notifyOperators(a, (ICommand)a4, "commands.scoreboard.objectives.remove.success", objectArray);
    }

    /*
     * Unable to fully structure code
     */
    public void setTeamOption(ICommandSender a, String[] a, int a) throws CommandException {
        block11: {
            block15: {
                block14: {
                    block13: {
                        block12: {
                            block10: {
                                v0 = a;
                                a = v0.getScoreboard();
                                a = CommandScoreboard.getPlayerName(a, a[a]);
                                v1 = a[++a];
                                var6_6 = v0.getObjective(v1, true);
                                a = a[++a];
                                a = CommandScoreboard.getPlayerName(a, a[++a]);
                                a = v0.getObjective(a[++a], false);
                                if (a.length() > 40) {
                                    v2 = new Object[2];
                                    v2[0] = a;
                                    v2[1] = 40;
                                    throw new SyntaxErrorException("commands.scoreboard.players.name.tooLong", v2);
                                }
                                if (a.length() > 40) {
                                    v3 = new Object[2];
                                    v3[0] = a;
                                    v3[1] = 40;
                                    throw new SyntaxErrorException("commands.scoreboard.players.name.tooLong", v3);
                                }
                                v4 = a;
                                a = v4.getValueFromObjective(a, (ScoreObjective)a);
                                if (!v4.entityHasObjective(a, a)) {
                                    v5 = new Object[2];
                                    v5[0] = a.getDisplayName();
                                    v5[1] = a;
                                    throw new CommandException("commands.scoreboard.players.operation.notFound", v5);
                                }
                                a = a.getValueFromObjective(a, a);
                                if (!a.equals("+=")) break block10;
                                v6 = a;
                                v7 = a;
                                v7.setScorePoints(v7.getScorePoints() + a.getScorePoints());
                                break block11;
                            }
                            if (!a.equals("-=")) break block12;
                            v6 = a;
                            v8 = a;
                            v8.setScorePoints(v8.getScorePoints() - a.getScorePoints());
                            break block11;
                        }
                        if (!a.equals("*=")) break block13;
                        v6 = a;
                        v9 = a;
                        v9.setScorePoints(v9.getScorePoints() * a.getScorePoints());
                        break block11;
                    }
                    if (!a.equals("/=")) break block14;
                    if (a.getScorePoints() == 0) ** GOTO lbl120
                    v6 = a;
                    v10 = a;
                    v10.setScorePoints(v10.getScorePoints() / a.getScorePoints());
                    break block11;
                }
                if (!a.equals("%=")) break block15;
                if (a.getScorePoints() == 0) ** GOTO lbl120
                v6 = a;
                v11 = a;
                v11.setScorePoints(v11.getScorePoints() % a.getScorePoints());
                break block11;
            }
            if (a.equals("=")) {
                v6 = a;
                a.setScorePoints(a.getScorePoints());
            } else if (a.equals("<")) {
                v6 = a;
                v12 = a;
                v12.setScorePoints(Math.min(v12.getScorePoints(), a.getScorePoints()));
            } else if (a.equals(">")) {
                v6 = a;
                v13 = a;
                v13.setScorePoints(Math.max(v13.getScorePoints(), a.getScorePoints()));
            } else {
                if (!a.equals("><")) {
                    v14 = new Object[1];
                    v14[0] = a;
                    throw new CommandException("commands.scoreboard.players.operation.invalidOperation", v14);
                }
                a = a.getScorePoints();
                a.setScorePoints(a.getScorePoints());
                a.setScorePoints(a);
lbl120:
                // 3 sources

                v6 = a;
            }
        }
        CommandScoreboard.notifyOperators(v6, (ICommand)a, "commands.scoreboard.players.operation.success", new Object[0]);
    }

    @Override
    public String getCommandUsage(ICommandSender a) {
        return "commands.scoreboard.usage";
    }

    public List func_147184_a(boolean a) {
        CommandScoreboard a2;
        Collection a3 = a2.getScoreboard().getScores();
        ArrayList a4 = Lists.newArrayList();
        for (ScoreObjective a5 : a3) {
            if (a && a5.getCriteria().isReadOnly()) continue;
            a4.add(a5.getDisplayName());
        }
        return a4;
    }

    /*
     * WARNING - void declaration
     */
    public void removeTeam(ICommandSender a, String[] a2, int a3) throws CommandException {
        CommandScoreboard a4;
        CommandScoreboard commandScoreboard = a4;
        Scoreboard a5 = commandScoreboard.getScoreboard();
        ScorePlayerTeam a6 = commandScoreboard.getTeam(a2[a3]);
        if (a6 != null) {
            Iterator iterator;
            ArrayList a7;
            ArrayList arrayList = a7 = Lists.newArrayList((Iterable)a6.getMembershipCollection());
            a.setCommandStat(CommandResultStats$Type.AFFECTED_BLOCKS, arrayList.size());
            if (arrayList.isEmpty()) {
                Object[] objectArray = new Object[1];
                objectArray[0] = a6.getTeamName();
                throw new CommandException("commands.scoreboard.teams.empty.alreadyEmpty", objectArray);
            }
            Iterator iterator2 = iterator = a7.iterator();
            while (iterator2.hasNext()) {
                void a8;
                String string = (String)iterator.next();
                iterator2 = iterator;
                a5.removePlayerFromTeam((String)a8, a6);
            }
            Object[] objectArray = new Object[2];
            objectArray[0] = a7.size();
            objectArray[1] = a6.getTeamName();
            CommandScoreboard.notifyOperators(a, (ICommand)a4, "commands.scoreboard.teams.empty.success", objectArray);
        }
    }

    /*
     * WARNING - void declaration
     */
    public void listTeams(ICommandSender a, String[] a2, int a3) throws CommandException {
        void a4;
        CommandScoreboard a5;
        Scoreboard a6 = a5.getScoreboard();
        String string = CommandScoreboard.getPlayerName(a, a2[a3]);
        if (a2.length > ++a3) {
            void a7;
            String string2 = a2[a3];
            ++a3;
            ScoreObjective scoreObjective = a5.getObjective(string2, false);
            a6.func_178820_a((String)a4, (ScoreObjective)a7);
            Object[] objectArray = new Object[2];
            objectArray[0] = a7.getDisplayName();
            objectArray[1] = a4;
            CommandScoreboard.notifyOperators(a, (ICommand)a5, "commands.scoreboard.players.resetscore.success", objectArray);
            return;
        }
        a6.func_178820_a((String)a4, null);
        Object[] objectArray = new Object[1];
        objectArray[0] = a4;
        CommandScoreboard.notifyOperators(a, (ICommand)a5, "commands.scoreboard.players.reset.success", objectArray);
    }

    public ScoreObjective getObjective(String a, boolean a2) throws CommandException {
        CommandScoreboard a3;
        ScoreObjective a4 = a3.getScoreboard().getObjective(a);
        if (a4 == null) {
            Object[] objectArray = new Object[1];
            objectArray[0] = a;
            throw new CommandException("commands.scoreboard.objectiveNotFound", objectArray);
        }
        if (a2 && a4.getCriteria().isReadOnly()) {
            Object[] objectArray = new Object[1];
            objectArray[0] = a;
            throw new CommandException("commands.scoreboard.objectiveReadOnly", objectArray);
        }
        return a4;
    }

    public void joinTeam(ICommandSender a, String[] a2, int a3) throws CommandException {
        CommandScoreboard a4;
        CommandScoreboard commandScoreboard = a4;
        Scoreboard a5 = commandScoreboard.getScoreboard();
        ScorePlayerTeam a6 = commandScoreboard.getTeam(a2[a3]);
        if (a6 != null) {
            a5.removeTeam(a6);
            Object[] objectArray = new Object[1];
            objectArray[0] = a6.getTeamName();
            CommandScoreboard.notifyOperators(a, (ICommand)a4, "commands.scoreboard.teams.remove.success", objectArray);
        }
    }

    /*
     * WARNING - void declaration
     */
    public void leaveTeam(ICommandSender a, String[] a2, int a3) throws CommandException {
        Collection a4;
        CommandScoreboard a5;
        Scoreboard a6 = a5.getScoreboard();
        if (a2.length > a3) {
            Collection a7;
            ScorePlayerTeam a8 = a5.getTeam(a2[a3]);
            if (a8 == null) {
                return;
            }
            Collection collection = a7 = a8.getMembershipCollection();
            a.setCommandStat(CommandResultStats$Type.AFFECTED_ENTITIES, collection.size());
            if (collection.size() <= 0) {
                Object[] objectArray = new Object[1];
                objectArray[0] = a8.getTeamName();
                throw new CommandException("commands.scoreboard.teams.list.player.empty", objectArray);
            }
            Object[] objectArray = new Object[2];
            objectArray[0] = a7.size();
            objectArray[1] = a8.getTeamName();
            ChatComponentTranslation a9 = new ChatComponentTranslation("commands.scoreboard.teams.list.player.count", objectArray);
            a9.getChatStyle().setColor(EnumChatFormatting.ITALIC);
            a.addChatMessage(a9);
            a.addChatMessage(new ChatComponentText(CommandScoreboard.joinNiceString(a7.toArray())));
            return;
        }
        Collection collection = a4 = a6.getScoreObjectives();
        a.setCommandStat(CommandResultStats$Type.AFFECTED_ENTITIES, collection.size());
        if (collection.size() <= 0) {
            throw new CommandException("commands.scoreboard.teams.list.empty", new Object[0]);
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = a4.size();
        ChatComponentTranslation a10 = new ChatComponentTranslation("commands.scoreboard.teams.list.count", objectArray);
        a10.getChatStyle().setColor(EnumChatFormatting.ITALIC);
        a.addChatMessage(a10);
        Iterator iterator = a4.iterator();
        Iterator iterator2 = iterator;
        while (iterator2.hasNext()) {
            void a11;
            ScorePlayerTeam scorePlayerTeam = (ScorePlayerTeam)iterator.next();
            Object[] objectArray2 = new Object[3];
            objectArray2[0] = a11.getTeamName();
            objectArray2[1] = a11.getColorSuffix();
            objectArray2[2] = a11.getMembershipCollection().size();
            a.addChatMessage(new ChatComponentTranslation("commands.scoreboard.teams.list.entry", objectArray2));
            iterator2 = iterator;
        }
    }

    @Override
    public boolean isUsernameIndex(String[] a, int a2) {
        block7: {
            block9: {
                block8: {
                    if (!a[0].equalsIgnoreCase("players")) {
                        if (a[0].equalsIgnoreCase("teams")) {
                            if (a2 == 2) {
                                return true;
                            }
                            return false;
                        }
                        return false;
                    }
                    if (a.length <= 1) break block7;
                    if (!a[1].equalsIgnoreCase("operation")) break block7;
                    if (a2 == 2) break block8;
                    if (a2 != 5) break block9;
                }
                return true;
            }
            return false;
        }
        if (a2 == 2) {
            return true;
        }
        return false;
    }

    public void emptyTeam(ICommandSender a, String[] a2, int a3) throws CommandException {
        CommandScoreboard a4;
        String a5 = a2[a3];
        String a6 = a2[++a3];
        ++a3;
        Scoreboard a7 = a4.getScoreboard();
        IScoreObjectiveCriteria a8 = (IScoreObjectiveCriteria)IScoreObjectiveCriteria.INSTANCES.get(a6);
        if (a8 == null) {
            Object[] objectArray = new Object[1];
            objectArray[0] = a6;
            throw new WrongUsageException("commands.scoreboard.objectives.add.wrongType", objectArray);
        }
        if (a7.getObjective(a5) != null) {
            Object[] objectArray = new Object[1];
            objectArray[0] = a5;
            throw new CommandException("commands.scoreboard.objectives.add.alreadyExists", objectArray);
        }
        if (a5.length() > 16) {
            Object[] objectArray = new Object[2];
            objectArray[0] = a5;
            objectArray[1] = 16;
            throw new SyntaxErrorException("commands.scoreboard.objectives.add.tooLong", objectArray);
        }
        if (a5.length() == 0) {
            throw new WrongUsageException("commands.scoreboard.objectives.add.usage", new Object[0]);
        }
        if (a2.length > a3) {
            String a9 = CommandScoreboard.getChatComponentFromNthArg(a, a2, a3).getFormattedText();
            if (a9.length() > 32) {
                Object[] objectArray = new Object[2];
                objectArray[0] = a9;
                objectArray[1] = 32;
                throw new SyntaxErrorException("commands.scoreboard.objectives.add.displayTooLong", objectArray);
            }
            if (a9.length() > 0) {
                a7.addScoreObjective(a5, a8).setDisplayName(a9);
            } else {
                a7.addScoreObjective(a5, a8);
            }
        } else {
            a7.addScoreObjective(a5, a8);
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = a5;
        CommandScoreboard.notifyOperators(a, (ICommand)a4, "commands.scoreboard.objectives.add.success", objectArray);
    }

    public void setObjectiveDisplay(ICommandSender a, String[] a2, int a3) throws CommandException {
        CommandScoreboard a4;
        Scoreboard a5 = a4.getScoreboard();
        HashSet a6 = Sets.newHashSet();
        HashSet a7 = Sets.newHashSet();
        if (a instanceof EntityPlayer && a3 == a2.length) {
            String a8 = CommandScoreboard.getCommandSenderAsPlayer(a).getName();
            if (a5.removePlayerFromTeams(a8)) {
                a6.add(a8);
            } else {
                a7.add(a8);
            }
        } else {
            while (a3 < a2.length) {
                String a9 = a2[a3];
                ++a3;
                if (a9.startsWith("@")) {
                    for (Entity a10 : CommandScoreboard.func_175763_c(a, a9)) {
                        String a11 = CommandScoreboard.getPlayerName(a, a10.getUniqueID().toString());
                        if (a5.removePlayerFromTeams(a11)) {
                            a6.add(a11);
                            continue;
                        }
                        a7.add(a11);
                    }
                    continue;
                }
                String a12 = CommandScoreboard.getPlayerName(a, a9);
                if (a5.removePlayerFromTeams(a12)) {
                    a6.add(a12);
                    continue;
                }
                a7.add(a12);
            }
        }
        if (!a6.isEmpty()) {
            ICommandSender iCommandSender = a;
            iCommandSender.setCommandStat(CommandResultStats$Type.AFFECTED_BLOCKS, a6.size());
            Object[] objectArray = new Object[2];
            objectArray[0] = a6.size();
            HashSet hashSet = a6;
            objectArray[1] = CommandScoreboard.joinNiceString(hashSet.toArray(new String[hashSet.size()]));
            CommandScoreboard.notifyOperators(iCommandSender, (ICommand)a4, "commands.scoreboard.teams.leave.success", objectArray);
        }
        if (!a7.isEmpty()) {
            Object[] objectArray = new Object[2];
            objectArray[0] = a7.size();
            HashSet hashSet = a7;
            objectArray[1] = CommandScoreboard.joinNiceString(hashSet.toArray(new String[hashSet.size()]));
            throw new CommandException("commands.scoreboard.teams.leave.failure", objectArray);
        }
    }

    private boolean func_175780_b(ICommandSender a, String[] a2) throws CommandException {
        CommandScoreboard a3;
        int a4;
        int a5 = -1;
        int n = a4 = 0;
        while (n < a2.length) {
            if (a3.isUsernameIndex(a2, a4) && "*".equals(a2[a4])) {
                if (a5 >= 0) {
                    throw new CommandException("commands.scoreboard.noMultiWildcard", new Object[0]);
                }
                a5 = a4;
            }
            n = ++a4;
        }
        if (a5 < 0) {
            return false;
        }
        ArrayList a22 = Lists.newArrayList((Iterable)a3.getScoreboard().getTeamNames());
        String a6 = a2[a5];
        ArrayList a7 = Lists.newArrayList();
        Iterator iterator = a22.iterator();
        while (iterator.hasNext()) {
            String a8;
            a2[a5] = a8 = (String)iterator.next();
            try {
                a3.processCommand(a, a2);
                a7.add(a8);
            }
            catch (CommandException a9) {
                ChatComponentTranslation a10 = new ChatComponentTranslation(a9.getMessage(), a9.getErrorObjects());
                a10.getChatStyle().setColor(EnumChatFormatting.RED);
                a.addChatMessage(a10);
            }
        }
        a2[a5] = a6;
        ArrayList arrayList = a7;
        a.setCommandStat(CommandResultStats$Type.AFFECTED_BLOCKS, arrayList.size());
        if (arrayList.size() == 0) {
            throw new WrongUsageException("commands.scoreboard.allMatchesFailed", new Object[0]);
        }
        return true;
    }

    public void listPlayers(ICommandSender a, String[] a2, int a3) throws CommandException {
        CommandScoreboard a4;
        Scoreboard a5 = a4.getScoreboard();
        String string = CommandScoreboard.getEntityName(a, a2[a3]);
        ++a3;
        String a6 = string;
        if (string.length() > 40) {
            Object[] objectArray = new Object[2];
            objectArray[0] = a6;
            objectArray[1] = 40;
            throw new SyntaxErrorException("commands.scoreboard.players.name.tooLong", objectArray);
        }
        ScoreObjective a7 = a4.getObjective(a2[a3], false);
        if (a7.getCriteria() != IScoreObjectiveCriteria.health) {
            Object[] objectArray = new Object[1];
            objectArray[0] = a7.getDisplayName();
            throw new CommandException("commands.scoreboard.players.enable.noTrigger", objectArray);
        }
        a5.getValueFromObjective(a6, a7).setLocked(false);
        Object[] objectArray = new Object[2];
        objectArray[0] = a7.getDisplayName();
        objectArray[1] = a6;
        CommandScoreboard.notifyOperators(a, (ICommand)a4, "commands.scoreboard.players.enable.success", objectArray);
    }

    public void setPlayer(ICommandSender a, String[] a2, int a3) throws CommandException {
        CommandScoreboard a4;
        ScorePlayerTeam scorePlayerTeam = a4.getTeam(a2[a3]);
        ++a3;
        ScorePlayerTeam a5 = scorePlayerTeam;
        if (scorePlayerTeam != null) {
            ICommandSender iCommandSender;
            String string = a2[a3].toLowerCase();
            ++a3;
            String a6 = string;
            if (!(string.equalsIgnoreCase("color") || a6.equalsIgnoreCase("friendlyfire") || a6.equalsIgnoreCase("seeFriendlyInvisibles") || a6.equalsIgnoreCase("nametagVisibility") || a6.equalsIgnoreCase("deathMessageVisibility"))) {
                throw new WrongUsageException("commands.scoreboard.teams.option.usage", new Object[0]);
            }
            if (a2.length == 4) {
                if (a6.equalsIgnoreCase("color")) {
                    Object[] objectArray = new Object[2];
                    objectArray[0] = a6;
                    objectArray[1] = CommandScoreboard.joinNiceStringFromCollection(EnumChatFormatting.getValidValues(1 != 0, false));
                    throw new WrongUsageException("commands.scoreboard.teams.option.noValue", objectArray);
                }
                if (!a6.equalsIgnoreCase("friendlyfire") && !a6.equalsIgnoreCase("seeFriendlyInvisibles")) {
                    if (!a6.equalsIgnoreCase("nametagVisibility") && !a6.equalsIgnoreCase("deathMessageVisibility")) {
                        throw new WrongUsageException("commands.scoreboard.teams.option.usage", new Object[0]);
                    }
                    Object[] objectArray = new Object[2];
                    objectArray[0] = a6;
                    objectArray[1] = CommandScoreboard.joinNiceString(Team$EnumVisible.func_178825_a());
                    throw new WrongUsageException("commands.scoreboard.teams.option.noValue", objectArray);
                }
                Object[] objectArray = new Object[2];
                objectArray[0] = a6;
                String[] stringArray = new String[2];
                stringArray[0] = "true";
                stringArray[1] = "false";
                objectArray[1] = CommandScoreboard.joinNiceStringFromCollection(Arrays.asList(stringArray));
                throw new WrongUsageException("commands.scoreboard.teams.option.noValue", objectArray);
            }
            String a7 = a2[a3];
            if (a6.equalsIgnoreCase("color")) {
                EnumChatFormatting a8 = EnumChatFormatting.getValueByName(a7);
                if (a8 == null || a8.isColor()) {
                    Object[] objectArray = new Object[2];
                    objectArray[0] = a6;
                    objectArray[1] = CommandScoreboard.joinNiceStringFromCollection(EnumChatFormatting.getValidValues(1 != 0, false));
                    throw new WrongUsageException("commands.scoreboard.teams.option.noValue", objectArray);
                }
                ScorePlayerTeam scorePlayerTeam2 = a5;
                scorePlayerTeam2.setChatFormat(a8);
                scorePlayerTeam2.setNameSuffix(a8.toString());
                a5.setTeamName(EnumChatFormatting.BOLD.toString());
                iCommandSender = a;
            } else if (a6.equalsIgnoreCase("friendlyfire")) {
                if (!a7.equalsIgnoreCase("true") && !a7.equalsIgnoreCase("false")) {
                    Object[] objectArray = new Object[2];
                    objectArray[0] = a6;
                    String[] stringArray = new String[2];
                    stringArray[0] = "true";
                    stringArray[1] = "false";
                    objectArray[1] = CommandScoreboard.joinNiceStringFromCollection(Arrays.asList(stringArray));
                    throw new WrongUsageException("commands.scoreboard.teams.option.noValue", objectArray);
                }
                a5.setSeeFriendlyInvisiblesEnabled(a7.equalsIgnoreCase("true"));
                iCommandSender = a;
            } else if (a6.equalsIgnoreCase("seeFriendlyInvisibles")) {
                if (!a7.equalsIgnoreCase("true") && !a7.equalsIgnoreCase("false")) {
                    Object[] objectArray = new Object[2];
                    objectArray[0] = a6;
                    String[] stringArray = new String[2];
                    stringArray[0] = "true";
                    stringArray[1] = "false";
                    objectArray[1] = CommandScoreboard.joinNiceStringFromCollection(Arrays.asList(stringArray));
                    throw new WrongUsageException("commands.scoreboard.teams.option.noValue", objectArray);
                }
                a5.setAllowFriendlyFire(a7.equalsIgnoreCase("true"));
                iCommandSender = a;
            } else if (a6.equalsIgnoreCase("nametagVisibility")) {
                Team$EnumVisible a9 = Team$EnumVisible.func_178824_a(a7);
                if (a9 == null) {
                    Object[] objectArray = new Object[2];
                    objectArray[0] = a6;
                    objectArray[1] = CommandScoreboard.joinNiceString(Team$EnumVisible.func_178825_a());
                    throw new WrongUsageException("commands.scoreboard.teams.option.noValue", objectArray);
                }
                a5.setNameTagVisibility(a9);
                iCommandSender = a;
            } else {
                if (a6.equalsIgnoreCase("deathMessageVisibility")) {
                    Team$EnumVisible a10 = Team$EnumVisible.func_178824_a(a7);
                    if (a10 == null) {
                        Object[] objectArray = new Object[2];
                        objectArray[0] = a6;
                        objectArray[1] = CommandScoreboard.joinNiceString(Team$EnumVisible.func_178825_a());
                        throw new WrongUsageException("commands.scoreboard.teams.option.noValue", objectArray);
                    }
                    a5.setDeathMessageVisibility(a10);
                }
                iCommandSender = a;
            }
            Object[] objectArray = new Object[3];
            objectArray[0] = a6;
            objectArray[1] = a5.getTeamName();
            objectArray[2] = a7;
            CommandScoreboard.notifyOperators(iCommandSender, (ICommand)a4, "commands.scoreboard.teams.option.success", objectArray);
        }
    }

    public void resetPlayers(ICommandSender a, String[] a2, int a3) throws CommandException {
        CommandScoreboard a4;
        Scoreboard a5 = a4.getScoreboard();
        String a6 = a2[a3];
        HashSet a7 = Sets.newHashSet();
        HashSet a8 = Sets.newHashSet();
        if (a instanceof EntityPlayer && ++a3 == a2.length) {
            String a9 = CommandScoreboard.getCommandSenderAsPlayer(a).getName();
            if (a5.addPlayerToTeam(a9, a6)) {
                a7.add(a9);
            } else {
                a8.add(a9);
            }
        } else {
            while (a3 < a2.length) {
                String a10 = a2[a3];
                ++a3;
                if (a10.startsWith("@")) {
                    for (Entity a11 : CommandScoreboard.func_175763_c(a, a10)) {
                        String a12 = CommandScoreboard.getPlayerName(a, a11.getUniqueID().toString());
                        if (a5.addPlayerToTeam(a12, a6)) {
                            a7.add(a12);
                            continue;
                        }
                        a8.add(a12);
                    }
                    continue;
                }
                String a13 = CommandScoreboard.getPlayerName(a, a10);
                if (a5.addPlayerToTeam(a13, a6)) {
                    a7.add(a13);
                    continue;
                }
                a8.add(a13);
            }
        }
        if (!a7.isEmpty()) {
            ICommandSender iCommandSender = a;
            iCommandSender.setCommandStat(CommandResultStats$Type.AFFECTED_BLOCKS, a7.size());
            Object[] objectArray = new Object[3];
            objectArray[0] = a7.size();
            objectArray[1] = a6;
            HashSet hashSet = a7;
            objectArray[2] = CommandScoreboard.joinNiceString(hashSet.toArray(new String[hashSet.size()]));
            CommandScoreboard.notifyOperators(iCommandSender, (ICommand)a4, "commands.scoreboard.teams.join.success", objectArray);
        }
        if (!a8.isEmpty()) {
            Object[] objectArray = new Object[3];
            objectArray[0] = a8.size();
            objectArray[1] = a6;
            HashSet hashSet = a8;
            objectArray[2] = CommandScoreboard.joinNiceString(hashSet.toArray(new String[hashSet.size()]));
            throw new CommandException("commands.scoreboard.teams.join.failure", objectArray);
        }
    }

    public Scoreboard getScoreboard() {
        return MinecraftServer.N().a(0).getScoreboard();
    }

    @Override
    public void processCommand(ICommandSender a, String[] a2) throws CommandException {
        CommandScoreboard a3;
        if (!a3.func_175780_b(a, a2)) {
            if (a2.length < 1) {
                throw new WrongUsageException("commands.scoreboard.usage", new Object[0]);
            }
            if (a2[0].equalsIgnoreCase("objectives")) {
                if (a2.length == 1) {
                    throw new WrongUsageException("commands.scoreboard.objectives.usage", new Object[0]);
                }
                if (a2[1].equalsIgnoreCase("list")) {
                    a3.listObjectives(a);
                    return;
                }
                if (a2[1].equalsIgnoreCase("add")) {
                    if (a2.length < 4) {
                        throw new WrongUsageException("commands.scoreboard.objectives.add.usage", new Object[0]);
                    }
                    a3.emptyTeam(a, a2, 2);
                    return;
                }
                if (a2[1].equalsIgnoreCase("remove")) {
                    if (a2.length != 3) {
                        throw new WrongUsageException("commands.scoreboard.objectives.remove.usage", new Object[0]);
                    }
                    a3.removeObjective(a, a2[2]);
                    return;
                }
                if (!a2[1].equalsIgnoreCase("setdisplay")) {
                    throw new WrongUsageException("commands.scoreboard.objectives.usage", new Object[0]);
                }
                if (a2.length != 3) {
                    if (a2.length != 4) {
                        throw new WrongUsageException("commands.scoreboard.objectives.setdisplay.usage", new Object[0]);
                    }
                }
                a3.addTeam(a, a2, 2);
                return;
            }
            if (a2[0].equalsIgnoreCase("players")) {
                if (a2.length == 1) {
                    throw new WrongUsageException("commands.scoreboard.players.usage", new Object[0]);
                }
                if (a2[1].equalsIgnoreCase("list")) {
                    if (a2.length > 3) {
                        throw new WrongUsageException("commands.scoreboard.players.list.usage", new Object[0]);
                    }
                    a3.func_175778_p(a, a2, 2);
                    return;
                }
                if (a2[1].equalsIgnoreCase("add")) {
                    if (a2.length < 5) {
                        throw new WrongUsageException("commands.scoreboard.players.add.usage", new Object[0]);
                    }
                    a3.func_175781_o(a, a2, 2);
                    return;
                }
                if (a2[1].equalsIgnoreCase("remove")) {
                    if (a2.length < 5) {
                        throw new WrongUsageException("commands.scoreboard.players.remove.usage", new Object[0]);
                    }
                    a3.func_175781_o(a, a2, 2);
                    return;
                }
                if (a2[1].equalsIgnoreCase("set")) {
                    if (a2.length < 5) {
                        throw new WrongUsageException("commands.scoreboard.players.set.usage", new Object[0]);
                    }
                    a3.func_175781_o(a, a2, 2);
                    return;
                }
                if (a2[1].equalsIgnoreCase("reset")) {
                    if (a2.length != 3) {
                        if (a2.length != 4) {
                            throw new WrongUsageException("commands.scoreboard.players.reset.usage", new Object[0]);
                        }
                    }
                    a3.listTeams(a, a2, 2);
                    return;
                }
                if (a2[1].equalsIgnoreCase("enable")) {
                    if (a2.length != 4) {
                        throw new WrongUsageException("commands.scoreboard.players.enable.usage", new Object[0]);
                    }
                    a3.listPlayers(a, a2, 2);
                    return;
                }
                if (a2[1].equalsIgnoreCase("test")) {
                    if (a2.length != 5) {
                        if (a2.length != 6) {
                            throw new WrongUsageException("commands.scoreboard.players.test.usage", new Object[0]);
                        }
                    }
                    a3.func_175779_n(a, a2, 2);
                    return;
                }
                if (!a2[1].equalsIgnoreCase("operation")) {
                    throw new WrongUsageException("commands.scoreboard.players.usage", new Object[0]);
                }
                if (a2.length != 7) {
                    throw new WrongUsageException("commands.scoreboard.players.operation.usage", new Object[0]);
                }
                a3.setTeamOption(a, a2, 2);
                return;
            }
            if (!a2[0].equalsIgnoreCase("teams")) {
                throw new WrongUsageException("commands.scoreboard.usage", new Object[0]);
            }
            if (a2.length == 1) {
                throw new WrongUsageException("commands.scoreboard.teams.usage", new Object[0]);
            }
            if (a2[1].equalsIgnoreCase("list")) {
                if (a2.length > 3) {
                    throw new WrongUsageException("commands.scoreboard.teams.list.usage", new Object[0]);
                }
                a3.leaveTeam(a, a2, 2);
                return;
            }
            if (a2[1].equalsIgnoreCase("add")) {
                if (a2.length < 3) {
                    throw new WrongUsageException("commands.scoreboard.teams.add.usage", new Object[0]);
                }
                a3.addObjective(a, a2, 2);
                return;
            }
            if (a2[1].equalsIgnoreCase("remove")) {
                if (a2.length != 3) {
                    throw new WrongUsageException("commands.scoreboard.teams.remove.usage", new Object[0]);
                }
                a3.joinTeam(a, a2, 2);
                return;
            }
            if (a2[1].equalsIgnoreCase("empty")) {
                if (a2.length != 3) {
                    throw new WrongUsageException("commands.scoreboard.teams.empty.usage", new Object[0]);
                }
                a3.removeTeam(a, a2, 2);
                return;
            }
            if (a2[1].equalsIgnoreCase("join")) {
                if (a2.length < 4) {
                    if (a2.length != 3 || !(a instanceof EntityPlayer)) {
                        throw new WrongUsageException("commands.scoreboard.teams.join.usage", new Object[0]);
                    }
                }
                a3.resetPlayers(a, a2, 2);
                return;
            }
            if (a2[1].equalsIgnoreCase("leave")) {
                if (a2.length < 3 && !(a instanceof EntityPlayer)) {
                    throw new WrongUsageException("commands.scoreboard.teams.leave.usage", new Object[0]);
                }
                a3.setObjectiveDisplay(a, a2, 2);
                return;
            }
            if (!a2[1].equalsIgnoreCase("option")) {
                throw new WrongUsageException("commands.scoreboard.teams.usage", new Object[0]);
            }
            if (a2.length != 4) {
                if (a2.length != 5) {
                    throw new WrongUsageException("commands.scoreboard.teams.option.usage", new Object[0]);
                }
            }
            a3.setPlayer(a, a2, 2);
        }
    }

    public void func_175779_n(ICommandSender a, String[] a2, int a3) throws CommandException {
        CommandScoreboard a4;
        Scoreboard a5 = a4.getScoreboard();
        String string = CommandScoreboard.getPlayerName(a, a2[a3]);
        ++a3;
        String a6 = string;
        if (string.length() > 40) {
            Object[] objectArray = new Object[2];
            objectArray[0] = a6;
            objectArray[1] = 40;
            throw new SyntaxErrorException("commands.scoreboard.players.name.tooLong", objectArray);
        }
        String string2 = a2[a3];
        ++a3;
        ScoreObjective a7 = a4.getObjective(string2, false);
        if (!a5.entityHasObjective(a6, a7)) {
            Object[] objectArray = new Object[2];
            objectArray[0] = a7.getDisplayName();
            objectArray[1] = a6;
            throw new CommandException("commands.scoreboard.players.test.notFound", objectArray);
        }
        int a8 = a2[a3].equals("*") ? Integer.MIN_VALUE : CommandScoreboard.parseInt(a2[a3]);
        int a9 = ++a3 < a2.length && !a2[a3].equals("*") ? CommandScoreboard.parseInt(a2[a3], a8) : Integer.MAX_VALUE;
        Score a10 = a5.getValueFromObjective(a6, a7);
        if (a10.getScorePoints() >= a8 && a10.getScorePoints() <= a9) {
            Object[] objectArray = new Object[3];
            objectArray[0] = a10.getScorePoints();
            objectArray[1] = a8;
            objectArray[2] = a9;
            CommandScoreboard.notifyOperators(a, (ICommand)a4, "commands.scoreboard.players.test.success", objectArray);
            return;
        }
        Object[] objectArray = new Object[3];
        objectArray[0] = a10.getScorePoints();
        objectArray[1] = a8;
        objectArray[2] = a9;
        throw new CommandException("commands.scoreboard.players.test.failed", objectArray);
    }

    /*
     * WARNING - void declaration
     */
    public void listObjectives(ICommandSender a) throws CommandException {
        CommandScoreboard a2;
        Collection a3 = a2.getScoreboard().getScores();
        if (a3.size() <= 0) {
            throw new CommandException("commands.scoreboard.objectives.list.empty", new Object[0]);
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = a3.size();
        ChatComponentTranslation a4 = new ChatComponentTranslation("commands.scoreboard.objectives.list.count", objectArray);
        a4.getChatStyle().setColor(EnumChatFormatting.ITALIC);
        a.addChatMessage(a4);
        Iterator iterator = a3.iterator();
        Iterator iterator2 = iterator;
        while (iterator2.hasNext()) {
            void a5;
            ScoreObjective scoreObjective = (ScoreObjective)iterator.next();
            Object[] objectArray2 = new Object[3];
            objectArray2[0] = a5.getDisplayName();
            objectArray2[1] = a5.getName();
            objectArray2[2] = a5.getCriteria().getName();
            a.addChatMessage(new ChatComponentTranslation("commands.scoreboard.objectives.list.entry", objectArray2));
            iterator2 = iterator;
        }
    }

    /*
     * WARNING - void declaration
     */
    public void func_175781_o(ICommandSender a, String[] a2, int a3) throws CommandException {
        ICommandSender iCommandSender;
        Object a4;
        Object a5;
        int a6;
        int n;
        CommandScoreboard a7;
        String a8 = a2[a3 - 1];
        int a9 = a3;
        String string = CommandScoreboard.getPlayerName(a, a2[a3]);
        ++a3;
        String a10 = string;
        if (string.length() > 40) {
            Object[] objectArray = new Object[2];
            objectArray[0] = a10;
            objectArray[1] = 40;
            throw new SyntaxErrorException("commands.scoreboard.players.name.tooLong", objectArray);
        }
        String string2 = a2[a3];
        ++a3;
        ScoreObjective a11 = a7.getObjective(string2, true);
        if (a8.equalsIgnoreCase("set")) {
            n = CommandScoreboard.parseInt(a2[a3]);
            ++a3;
        } else {
            String string3 = a2[a3];
            ++a3;
            n = a6 = CommandScoreboard.parseInt(string3, 0);
        }
        if (a2.length > a3) {
            a5 = CommandScoreboard.func_175768_b(a, a2[a9]);
            try {
                void a12;
                a4 = JsonToNBT.getTagFromJson(CommandScoreboard.buildString(a2, a3));
                NBTTagCompound nBTTagCompound = new NBTTagCompound();
                void v5 = a12;
                ((Entity)a5).writeToNBT((NBTTagCompound)v5);
                if (!NBTUtil.func_181123_a((NBTBase)a4, (NBTBase)v5, true)) {
                    Object[] objectArray = new Object[1];
                    objectArray[0] = a10;
                    throw new CommandException("commands.scoreboard.players.set.tagMismatch", objectArray);
                }
            }
            catch (MinecraftException a13) {
                Object[] objectArray = new Object[1];
                objectArray[0] = a13.getMessage();
                throw new CommandException("commands.scoreboard.players.set.tagError", objectArray);
            }
        }
        a5 = a7.getScoreboard();
        a4 = ((Scoreboard)a5).getValueFromObjective(a10, a11);
        if (a8.equalsIgnoreCase("set")) {
            iCommandSender = a;
            ((Score)a4).setScorePoints(a6);
        } else {
            Object object = a4;
            if (a8.equalsIgnoreCase("add")) {
                ((Score)object).decreaseScore(a6);
                iCommandSender = a;
            } else {
                ((Score)object).increseScore(a6);
                iCommandSender = a;
            }
        }
        Object[] objectArray = new Object[3];
        objectArray[0] = a11.getDisplayName();
        objectArray[1] = a10;
        objectArray[2] = ((Score)a4).getScorePoints();
        CommandScoreboard.notifyOperators(iCommandSender, (ICommand)a7, "commands.scoreboard.players.set.success", objectArray);
    }

    /*
     * WARNING - void declaration
     */
    public void func_175778_p(ICommandSender a, String[] a2, int a3) throws CommandException {
        CommandScoreboard a4;
        Scoreboard a5 = a4.getScoreboard();
        if (a2.length > a3) {
            ICommandSender iCommandSender = a;
            String a6 = CommandScoreboard.getPlayerName(iCommandSender, a2[a3]);
            Map a7 = a5.getObjectivesForEntity(a6);
            iCommandSender.setCommandStat(CommandResultStats$Type.AFFECTED_ENTITIES, a7.size());
            if (a7.size() <= 0) {
                Object[] objectArray = new Object[1];
                objectArray[0] = a6;
                throw new CommandException("commands.scoreboard.players.list.player.empty", objectArray);
            }
            Object[] objectArray = new Object[2];
            objectArray[0] = a7.size();
            objectArray[1] = a6;
            ChatComponentTranslation a8 = new ChatComponentTranslation("commands.scoreboard.players.list.player.count", objectArray);
            a8.getChatStyle().setColor(EnumChatFormatting.ITALIC);
            a.addChatMessage(a8);
            Iterator iterator = a7.values().iterator();
            Iterator iterator2 = iterator;
            while (iterator2.hasNext()) {
                void a9;
                Score score = (Score)iterator.next();
                Object[] objectArray2 = new Object[3];
                objectArray2[0] = a9.getScorePoints();
                objectArray2[1] = a9.getObjective().getName();
                objectArray2[2] = a9.getObjective().getDisplayName();
                a.addChatMessage(new ChatComponentTranslation("commands.scoreboard.players.list.player.entry", objectArray2));
                iterator2 = iterator;
            }
        } else {
            Collection a10;
            Collection collection = a10 = a5.getTeamNames();
            a.setCommandStat(CommandResultStats$Type.AFFECTED_ENTITIES, collection.size());
            if (collection.size() <= 0) {
                throw new CommandException("commands.scoreboard.players.list.empty", new Object[0]);
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = a10.size();
            ChatComponentTranslation a11 = new ChatComponentTranslation("commands.scoreboard.players.list.count", objectArray);
            a11.getChatStyle().setColor(EnumChatFormatting.ITALIC);
            a.addChatMessage(a11);
            a.addChatMessage(new ChatComponentText(CommandScoreboard.joinNiceString(a10.toArray())));
        }
    }
}

