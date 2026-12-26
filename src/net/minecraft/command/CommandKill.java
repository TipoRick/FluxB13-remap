/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.command;

import java.util.List;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommand;
import net.minecraft.command.ICommandSender;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.BlockPos;

public class CommandKill
extends CommandBase {
    @Override
    public String getCommandUsage(ICommandSender a) {
        return "commands.kill.usage";
    }

    public CommandKill() {
        CommandKill a;
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 2;
    }

    @Override
    public List addTabCompletionOptions(ICommandSender a, String[] a2, BlockPos a3) {
        if (a2.length == 1) {
            return CommandKill.getListOfStringsMatchingLastWord(a2, MinecraftServer.N().K());
        }
        return null;
    }

    @Override
    public String getCommandName() {
        return "kill";
    }

    @Override
    public boolean isUsernameIndex(String[] a, int a2) {
        if (a2 == 0) {
            return true;
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void processCommand(ICommandSender a, String[] a2) throws CommandException {
        CommandKill a3;
        if (a2.length == 0) {
            void a4;
            ICommandSender iCommandSender = a;
            EntityPlayerMP entityPlayerMP = CommandKill.getCommandSenderAsPlayer(iCommandSender);
            a4.updatePotionMetadata();
            Object[] objectArray = new Object[1];
            objectArray[0] = a4.getDisplayName();
            CommandKill.notifyOperators(iCommandSender, (ICommand)a3, "commands.kill.successful", objectArray);
            return;
        }
        ICommandSender iCommandSender = a;
        Entity a4 = CommandKill.func_175768_b(iCommandSender, a2[0]);
        a4.extinguish();
        Object[] objectArray = new Object[1];
        objectArray[0] = a4.getDisplayName();
        CommandKill.notifyOperators(iCommandSender, (ICommand)a3, "commands.kill.successful", objectArray);
    }
}

