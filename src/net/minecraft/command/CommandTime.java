/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.command;

import java.util.List;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.CommandResultStats$Type;
import net.minecraft.command.ICommand;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.WrongUsageException;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.BlockPos;
import net.minecraft.world.WorldServer;

public class CommandTime
extends CommandBase {
    public void setTime(ICommandSender a, int a2) {
        int a3;
        int n = a3 = 0;
        while (n < MinecraftServer.N().d.length) {
            WorldServer worldServer = MinecraftServer.N().d[a3];
            worldServer.setWorldTime(a2);
            n = ++a3;
        }
    }

    public CommandTime() {
        CommandTime a;
    }

    @Override
    public String getCommandName() {
        return "time";
    }

    @Override
    public String getCommandUsage(ICommandSender a) {
        return "commands.time.usage";
    }

    @Override
    public void processCommand(ICommandSender a, String[] a2) throws CommandException {
        if (a2.length > 1) {
            CommandTime a3;
            if (a2[0].equals("set")) {
                CommandTime commandTime;
                int a4;
                if (a2[1].equals("day")) {
                    a4 = 1000;
                    commandTime = a3;
                } else if (a2[1].equals("night")) {
                    a4 = 13000;
                    commandTime = a3;
                } else {
                    a4 = CommandTime.parseInt(a2[1], 0);
                    commandTime = a3;
                }
                commandTime.setTime(a, a4);
                Object[] objectArray = new Object[1];
                objectArray[0] = a4;
                CommandTime.notifyOperators(a, (ICommand)a3, "commands.time.set", objectArray);
                return;
            }
            if (a2[0].equals("add")) {
                int a5 = CommandTime.parseInt(a2[1], 0);
                ICommandSender iCommandSender = a;
                a3.addTime(iCommandSender, a5);
                Object[] objectArray = new Object[1];
                objectArray[0] = a5;
                CommandTime.notifyOperators(iCommandSender, (ICommand)a3, "commands.time.added", objectArray);
                return;
            }
            if (a2[0].equals("query")) {
                if (a2[1].equals("daytime")) {
                    ICommandSender iCommandSender = a;
                    int a6 = (int)(iCommandSender.getEntityWorld().getWorldTime() % Integer.MAX_VALUE);
                    iCommandSender.setCommandStat(CommandResultStats$Type.AFFECTED_ENTITIES, a6);
                    Object[] objectArray = new Object[1];
                    objectArray[0] = a6;
                    CommandTime.notifyOperators(iCommandSender, (ICommand)a3, "commands.time.query", objectArray);
                    return;
                }
                if (a2[1].equals("gametime")) {
                    ICommandSender iCommandSender = a;
                    int a7 = (int)(iCommandSender.getEntityWorld().getTotalWorldTime() % Integer.MAX_VALUE);
                    iCommandSender.setCommandStat(CommandResultStats$Type.AFFECTED_ENTITIES, a7);
                    Object[] objectArray = new Object[1];
                    objectArray[0] = a7;
                    CommandTime.notifyOperators(iCommandSender, (ICommand)a3, "commands.time.query", objectArray);
                    return;
                }
            }
        }
        throw new WrongUsageException("commands.time.usage", new Object[0]);
    }

    public void addTime(ICommandSender a, int a2) {
        int a3;
        int n = a3 = 0;
        while (n < MinecraftServer.N().d.length) {
            WorldServer worldServer = MinecraftServer.N().d[a3];
            worldServer.setWorldTime(worldServer.getWorldTime() + (long)a2);
            n = ++a3;
        }
    }

    @Override
    public List addTabCompletionOptions(ICommandSender a, String[] a2, BlockPos a3) {
        if (a2.length == 1) {
            String[] stringArray = new String[3];
            stringArray[0] = "set";
            stringArray[1] = "add";
            stringArray[2] = "query";
            return CommandTime.getListOfStringsMatchingLastWord(a2, stringArray);
        }
        if (a2.length == 2) {
            if (a2[0].equals("set")) {
                String[] stringArray = new String[2];
                stringArray[0] = "day";
                stringArray[1] = "night";
                return CommandTime.getListOfStringsMatchingLastWord(a2, stringArray);
            }
        }
        if (a2.length == 2) {
            if (a2[0].equals("query")) {
                String[] stringArray = new String[2];
                stringArray[0] = "daytime";
                stringArray[1] = "gametime";
                return CommandTime.getListOfStringsMatchingLastWord(a2, stringArray);
            }
        }
        return null;
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 2;
    }
}

