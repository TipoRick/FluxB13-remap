/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.command;

import java.util.List;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommand;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.WrongUsageException;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.BlockPos;

public class CommandSetSpawnpoint
extends CommandBase {
    @Override
    public int getRequiredPermissionLevel() {
        return 2;
    }

    @Override
    public String getCommandUsage(ICommandSender a) {
        return "commands.spawnpoint.usage";
    }

    public CommandSetSpawnpoint() {
        CommandSetSpawnpoint a;
    }

    @Override
    public List addTabCompletionOptions(ICommandSender a, String[] a2, BlockPos a3) {
        if (a2.length == 1) {
            return CommandSetSpawnpoint.getListOfStringsMatchingLastWord(a2, MinecraftServer.N().K());
        }
        if (a2.length > 1) {
            if (a2.length <= 4) {
                return CommandSetSpawnpoint.func_181043_b(a2, 1, a3);
            }
        }
        return null;
    }

    @Override
    public String getCommandName() {
        return "spawnpoint";
    }

    @Override
    public boolean isUsernameIndex(String[] a, int a2) {
        if (a2 == 0) {
            return true;
        }
        return false;
    }

    @Override
    public void processCommand(ICommandSender a, String[] a2) throws CommandException {
        BlockPos a3;
        if (a2.length > 1) {
            if (a2.length < 4) {
                throw new WrongUsageException("commands.spawnpoint.usage", new Object[0]);
            }
        }
        EntityPlayerMP a4 = a2.length > 0 ? CommandSetSpawnpoint.getPlayer(a, a2[0]) : CommandSetSpawnpoint.getCommandSenderAsPlayer(a);
        BlockPos blockPos = a2.length > 3 ? CommandSetSpawnpoint.parseBlockPos(a, a2, 1, true) : (a3 = a4.getPosition());
        if (a4.worldObj != null) {
            CommandSetSpawnpoint a5;
            a4.setSpawnPoint(a3, true);
            Object[] objectArray = new Object[4];
            objectArray[0] = a4.getName();
            objectArray[1] = a3.getY();
            objectArray[2] = a3.getX();
            objectArray[3] = a3.getZ();
            CommandSetSpawnpoint.notifyOperators(a, (ICommand)a5, "commands.spawnpoint.success", objectArray);
        }
    }
}

