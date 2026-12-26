/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package net.minecraft.command;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.CommandResultStats;
import net.minecraft.command.CommandResultStats$Type;
import net.minecraft.command.ICommand;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.WrongUsageException;
import net.minecraft.entity.Entity;
import net.minecraft.scoreboard.ScoreObjective;
import net.minecraft.server.MinecraftServer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityCommandBlock;
import net.minecraft.tileentity.TileEntitySign;
import net.minecraft.util.BlockPos;
import net.minecraft.util.Vec3i;
import net.minecraft.world.World;

public class CommandStats
extends CommandBase {
    @Override
    public boolean isUsernameIndex(String[] a, int a2) {
        if (a.length > 0) {
            if (a[0].equals("entity")) {
                if (a2 == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public String getCommandUsage(ICommandSender a) {
        return "commands.stats.usage";
    }

    @Override
    public String getCommandName() {
        return "stats";
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 2;
    }

    public List func_175777_e() {
        Collection a = MinecraftServer.N().a(0).getScoreboard().getScores();
        ArrayList a2 = Lists.newArrayList();
        for (ScoreObjective a3 : a) {
            if (a3.getCriteria().isReadOnly()) continue;
            a2.add(a3.getDisplayName());
        }
        return a2;
    }

    public String[] func_175776_d() {
        return MinecraftServer.N().K();
    }

    @Override
    public List addTabCompletionOptions(ICommandSender a, String[] a2, BlockPos a3) {
        block10: {
            block13: {
                CommandStats a4;
                block16: {
                    block17: {
                        block15: {
                            block14: {
                                block12: {
                                    block11: {
                                        block9: {
                                            if (a2.length == 1) {
                                                String[] stringArray = new String[2];
                                                stringArray[0] = "entity";
                                                stringArray[1] = "block";
                                                return CommandStats.getListOfStringsMatchingLastWord(a2, stringArray);
                                            }
                                            if (a2.length == 2) {
                                                if (a2[0].equals("entity")) {
                                                    return CommandStats.getListOfStringsMatchingLastWord(a2, a4.func_175776_d());
                                                }
                                            }
                                            if (a2.length >= 2) {
                                                if (a2.length <= 4) {
                                                    if (a2[0].equals("block")) {
                                                        return CommandStats.func_181043_b(a2, 1, a3);
                                                    }
                                                }
                                            }
                                            if (a2.length != 3) break block9;
                                            if (a2[0].equals("entity")) break block10;
                                        }
                                        if (a2.length != 5) break block11;
                                        if (a2[0].equals("block")) break block10;
                                    }
                                    if (a2.length != 4) break block12;
                                    if (a2[0].equals("entity")) break block13;
                                }
                                if (a2.length != 6) break block14;
                                if (a2[0].equals("block")) break block13;
                            }
                            if (a2.length != 6) break block15;
                            if (a2[0].equals("entity")) break block16;
                        }
                        if (a2.length != 8) break block17;
                        if (a2[0].equals("block")) break block16;
                    }
                    return null;
                }
                return CommandStats.getListOfStringsMatchingLastWord(a2, a4.func_175777_e());
            }
            return CommandStats.getListOfStringsMatchingLastWord(a2, CommandResultStats$Type.getTypeNames());
        }
        String[] stringArray = new String[2];
        stringArray[0] = "set";
        stringArray[1] = "clear";
        return CommandStats.getListOfStringsMatchingLastWord(a2, stringArray);
    }

    @Override
    public void processCommand(ICommandSender a, String[] a2) throws CommandException {
        boolean bl;
        CommandStats a3;
        CommandResultStats a4;
        Object a5;
        Object a6;
        int a7;
        String[] stringArray;
        boolean bl2;
        boolean a8;
        if (a2.length < 1) {
            throw new WrongUsageException("commands.stats.usage", new Object[0]);
        }
        if (a2[0].equals("entity")) {
            bl2 = a8 = false;
        } else {
            if (!a2[0].equals("block")) {
                throw new WrongUsageException("commands.stats.usage", new Object[0]);
            }
            bl2 = a8 = true;
        }
        if (bl2) {
            if (a2.length < 5) {
                throw new WrongUsageException("commands.stats.block.usage", new Object[0]);
            }
            int n = 4;
            stringArray = a2;
        } else {
            if (a2.length < 3) {
                throw new WrongUsageException("commands.stats.entity.usage", new Object[0]);
            }
            a7 = 2;
            stringArray = a2;
        }
        String a9 = stringArray[a7];
        ++a7;
        if ("set".equals(a9)) {
            if (a2.length < a7 + 3) {
                if (a7 == 5) {
                    throw new WrongUsageException("commands.stats.block.set.usage", new Object[0]);
                }
                throw new WrongUsageException("commands.stats.entity.set.usage", new Object[0]);
            }
        } else {
            if (!"clear".equals(a9)) {
                throw new WrongUsageException("commands.stats.usage", new Object[0]);
            }
            if (a2.length < a7 + 1) {
                if (a7 == 5) {
                    throw new WrongUsageException("commands.stats.block.clear.usage", new Object[0]);
                }
                throw new WrongUsageException("commands.stats.entity.clear.usage", new Object[0]);
            }
        }
        CommandResultStats$Type commandResultStats$Type = CommandResultStats$Type.getTypeByName(a2[a7]);
        ++a7;
        CommandResultStats$Type a10 = commandResultStats$Type;
        if (commandResultStats$Type == null) {
            throw new CommandException("commands.stats.failed", new Object[0]);
        }
        World a11 = a.getEntityWorld();
        if (a8) {
            a6 = CommandStats.parseBlockPos(a, a2, 1, false);
            a5 = a11.getTileEntity((BlockPos)a6);
            if (a5 == null) {
                Object[] objectArray = new Object[3];
                objectArray[0] = ((Vec3i)a6).getY();
                objectArray[1] = ((Vec3i)a6).getX();
                objectArray[2] = ((Vec3i)a6).getZ();
                throw new CommandException("commands.stats.noCompatibleBlock", objectArray);
            }
            TileEntity tileEntity = a5;
            if (a5 instanceof TileEntityCommandBlock) {
                a4 = ((TileEntityCommandBlock)tileEntity).getCommandResultStats();
            } else {
                if (!(tileEntity instanceof TileEntitySign)) {
                    Object[] objectArray = new Object[3];
                    objectArray[0] = ((Vec3i)a6).getY();
                    objectArray[1] = ((Vec3i)a6).getX();
                    objectArray[2] = ((Vec3i)a6).getZ();
                    throw new CommandException("commands.stats.noCompatibleBlock", objectArray);
                }
                a4 = ((TileEntitySign)a5).getStats();
            }
        } else {
            a6 = CommandStats.func_175768_b(a, a2[1]);
            a4 = ((Entity)a6).getCommandStats();
        }
        if ("set".equals(a9)) {
            a6 = a2[a7];
            a5 = a2[++a7];
            if (((String)a6).length() == 0 || ((String)a5).length() == 0) {
                throw new CommandException("commands.stats.failed", new Object[0]);
            }
            CommandResultStats.func_179667_a(a4, a10, (String)a6, (String)a5);
            Object[] objectArray = new Object[3];
            objectArray[0] = a10.getTypeName();
            objectArray[1] = a5;
            objectArray[2] = a6;
            CommandStats.notifyOperators(a, (ICommand)a3, "commands.stats.success", objectArray);
            bl = a8;
        } else {
            if ("clear".equals(a9)) {
                CommandResultStats.func_179667_a(a4, a10, null, null);
                Object[] objectArray = new Object[1];
                objectArray[0] = a10.getTypeName();
                CommandStats.notifyOperators(a, (ICommand)a3, "commands.stats.cleared", objectArray);
            }
            bl = a8;
        }
        if (bl) {
            a6 = CommandStats.parseBlockPos(a, a2, 1, false);
            a5 = a11.getTileEntity((BlockPos)a6);
            ((TileEntity)a5).updateContainingBlockInfo();
        }
    }

    public CommandStats() {
        CommandStats a;
    }
}

