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
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.BlockPos;

public class CommandXP
extends CommandBase {
    @Override
    public String getCommandName() {
        return "xp";
    }

    @Override
    public String getCommandUsage(ICommandSender a) {
        return "commands.xp.usage";
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 2;
    }

    @Override
    public void processCommand(ICommandSender a, String[] a2) throws CommandException {
        CommandXP a3;
        EntityPlayerMP a4;
        int a5;
        if (a2.length <= 0) {
            throw new WrongUsageException("commands.xp.usage", new Object[0]);
        }
        String a6 = a2[0];
        boolean a7 = a6.endsWith("l") || a6.endsWith("L");
        if (a7) {
            if (a6.length() > 1) {
                String string = a6;
                a6 = string.substring(0, string.length() - 1);
            }
        }
        boolean a8 = (a5 = CommandXP.parseInt(a6)) < 0;
        if (a8) {
            a5 *= -1;
        }
        EntityPlayerMP entityPlayerMP = a2.length > 1 ? CommandXP.getPlayer(a, a2[1]) : (a4 = CommandXP.getCommandSenderAsPlayer(a));
        if (a7) {
            a.setCommandStat(CommandResultStats$Type.AFFECTED_ENTITIES, a4.flyToggleTimer);
            EntityPlayerMP entityPlayerMP2 = a4;
            if (a8) {
                ((EntityPlayer)entityPlayerMP2).removeExperienceLevel(-a5);
                Object[] objectArray = new Object[2];
                objectArray[0] = a5;
                objectArray[1] = a4.getName();
                CommandXP.notifyOperators(a, (ICommand)a3, "commands.xp.success.negative.levels", objectArray);
                return;
            }
            ((EntityPlayer)entityPlayerMP2).removeExperienceLevel(a5);
            Object[] objectArray = new Object[2];
            objectArray[0] = a5;
            objectArray[1] = a4.getName();
            CommandXP.notifyOperators(a, (ICommand)a3, "commands.xp.success.levels", objectArray);
            return;
        }
        a.setCommandStat(CommandResultStats$Type.AFFECTED_ENTITIES, a4.experienceTotal);
        if (a8) {
            throw new CommandException("commands.xp.failure.widthdrawXp", new Object[0]);
        }
        ((EntityPlayer)a4).addExperienceLevel(a5);
        Object[] objectArray = new Object[2];
        objectArray[0] = a5;
        objectArray[1] = a4.getName();
        CommandXP.notifyOperators(a, (ICommand)a3, "commands.xp.success", objectArray);
    }

    public String[] getAllUsernames() {
        return MinecraftServer.N().K();
    }

    @Override
    public boolean isUsernameIndex(String[] a, int a2) {
        if (a2 == 1) {
            return true;
        }
        return false;
    }

    public CommandXP() {
        CommandXP a;
    }

    @Override
    public List addTabCompletionOptions(ICommandSender a, String[] a2, BlockPos a3) {
        if (a2.length == 2) {
            CommandXP a4;
            return CommandXP.getListOfStringsMatchingLastWord(a2, a4.getAllUsernames());
        }
        return null;
    }
}

