/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 *  com.google.common.collect.Iterators
 *  com.google.common.collect.Lists
 */
package net.minecraft.command.server;

import com.google.common.base.Predicate;
import com.google.common.collect.Iterators;
import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommand;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.WrongUsageException;
import net.minecraft.command.server.CommandAchievement$1;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.server.MinecraftServer;
import net.minecraft.stats.Achievement;
import net.minecraft.stats.AchievementList;
import net.minecraft.stats.StatBase;
import net.minecraft.stats.StatList;
import net.minecraft.util.BlockPos;

public class CommandAchievement
extends CommandBase {
    @Override
    public boolean isUsernameIndex(String[] a, int a2) {
        if (a2 == 2) {
            return true;
        }
        return false;
    }

    public CommandAchievement() {
        CommandAchievement a;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public List addTabCompletionOptions(ICommandSender a, String[] a2, BlockPos a3) {
        Iterator iterator;
        if (a2.length == 1) {
            String[] stringArray = new String[2];
            stringArray[0] = "give";
            stringArray[1] = "take";
            return CommandAchievement.getListOfStringsMatchingLastWord(a2, stringArray);
        }
        if (a2.length != 2) {
            if (a2.length == 3) {
                return CommandAchievement.getListOfStringsMatchingLastWord(a2, MinecraftServer.N().K());
            }
            return null;
        }
        ArrayList a4 = Lists.newArrayList();
        Iterator iterator2 = iterator = StatList.generalStats.iterator();
        while (iterator2.hasNext()) {
            void a5;
            StatBase statBase = (StatBase)iterator.next();
            iterator2 = iterator;
            a4.add(a5.statId);
        }
        return CommandAchievement.getListOfStringsMatchingLastWord(a2, a4);
    }

    @Override
    public String getCommandName() {
        return "achievement";
    }

    @Override
    public String getCommandUsage(ICommandSender a) {
        return "commands.achievement.usage";
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void processCommand(ICommandSender a, String[] a2) throws CommandException {
        if (a2.length < 2) {
            throw new WrongUsageException("commands.achievement.usage", new Object[0]);
        }
        StatBase a3 = StatList.getOneShotStat(a2[1]);
        if (a3 == null) {
            if (!a2[1].equals("*")) {
                Object[] objectArray = new Object[1];
                objectArray[0] = a2[1];
                throw new CommandException("commands.achievement.unknownAchievement", objectArray);
            }
        }
        EntityPlayerMP a4 = a2.length >= 3 ? CommandAchievement.getPlayer(a, a2[2]) : CommandAchievement.getCommandSenderAsPlayer(a);
        boolean a5 = a2[0].equalsIgnoreCase("give");
        boolean a6 = a2[0].equalsIgnoreCase("take");
        if (a5 || a6) {
            CommandAchievement a7;
            if (a3 == null) {
                if (a5) {
                    Iterator iterator;
                    Iterator iterator2 = iterator = AchievementList.achievementList.iterator();
                    while (iterator2.hasNext()) {
                        void a8;
                        Achievement achievement = (Achievement)iterator.next();
                        iterator2 = iterator;
                        a4.triggerAchievement((StatBase)a8);
                    }
                    Object[] objectArray = new Object[1];
                    objectArray[0] = a4.getName();
                    CommandAchievement.notifyOperators(a, (ICommand)a7, "commands.achievement.give.success.all", objectArray);
                    return;
                }
                if (a6) {
                    Iterator iterator;
                    Iterator iterator3 = iterator = Lists.reverse((List)AchievementList.achievementList).iterator();
                    while (iterator3.hasNext()) {
                        Achievement a8 = (Achievement)iterator.next();
                        iterator3 = iterator;
                        a4.func_175145_a(a8);
                    }
                    Object[] objectArray = new Object[1];
                    objectArray[0] = a4.getName();
                    CommandAchievement.notifyOperators(a, (ICommand)a7, "commands.achievement.take.success.all", objectArray);
                    return;
                }
            } else {
                if (a3 instanceof Achievement) {
                    Achievement a9 = (Achievement)a3;
                    if (a5) {
                        Iterator iterator;
                        if (a4.getStatFile().hasAchievementUnlocked(a9)) {
                            Object[] objectArray = new Object[2];
                            objectArray[0] = a4.getName();
                            objectArray[1] = a3.func_150955_j();
                            throw new CommandException("commands.achievement.alreadyHave", objectArray);
                        }
                        ArrayList a10 = Lists.newArrayList();
                        Achievement achievement = a9;
                        while (achievement.parentAchievement != null && !a4.getStatFile().hasAchievementUnlocked(a9.parentAchievement)) {
                            a10.add(a9.parentAchievement);
                            a9 = a9.parentAchievement;
                            achievement = a9;
                        }
                        Iterator iterator4 = iterator = Lists.reverse((List)a10).iterator();
                        while (iterator4.hasNext()) {
                            void a11;
                            Achievement achievement2 = (Achievement)iterator.next();
                            iterator4 = iterator;
                            a4.triggerAchievement((StatBase)a11);
                        }
                    } else if (a6) {
                        Achievement a12;
                        if (!a4.getStatFile().hasAchievementUnlocked(a9)) {
                            Object[] objectArray = new Object[2];
                            objectArray[0] = a4.getName();
                            objectArray[1] = a3.func_150955_j();
                            throw new CommandException("commands.achievement.dontHave", objectArray);
                        }
                        ArrayList a13 = Lists.newArrayList((Iterator)Iterators.filter(AchievementList.achievementList.iterator(), (Predicate)new CommandAchievement$1(a7, a4, a3)));
                        ArrayList a14 = Lists.newArrayList((Iterable)a13);
                        Iterator iterator = a13.iterator();
                        while (iterator.hasNext()) {
                            Achievement a15 = a12 = (Achievement)iterator.next();
                            boolean a16 = false;
                            Achievement achievement = a15;
                            while (achievement != null) {
                                if (a15 == a3) {
                                    a16 = true;
                                }
                                achievement = a15.parentAchievement;
                            }
                            if (a16) continue;
                            Achievement achievement3 = a15 = a12;
                            while (achievement3 != null) {
                                a14.remove(a12);
                                a15 = a15.parentAchievement;
                                achievement3 = a15;
                            }
                        }
                        iterator = a14.iterator();
                        Iterator iterator5 = iterator;
                        while (iterator5.hasNext()) {
                            a12 = (Achievement)iterator.next();
                            iterator5 = iterator;
                            a4.func_175145_a(a12);
                        }
                    }
                }
                if (a5) {
                    a4.triggerAchievement(a3);
                    Object[] objectArray = new Object[2];
                    objectArray[0] = a4.getName();
                    objectArray[1] = a3.func_150955_j();
                    CommandAchievement.notifyOperators(a, (ICommand)a7, "commands.achievement.give.success.one", objectArray);
                    return;
                }
                if (a6) {
                    a4.func_175145_a(a3);
                    Object[] objectArray = new Object[2];
                    objectArray[0] = a3.func_150955_j();
                    objectArray[1] = a4.getName();
                    CommandAchievement.notifyOperators(a, (ICommand)a7, "commands.achievement.take.success.one", objectArray);
                }
            }
        }
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 2;
    }
}

