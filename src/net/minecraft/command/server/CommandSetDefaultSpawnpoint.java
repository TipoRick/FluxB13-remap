/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.command.server;

import java.util.List;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommand;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.WrongUsageException;
import net.minecraft.network.play.server.S36PacketSignEditorOpen;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.BlockPos;

public class CommandSetDefaultSpawnpoint
extends CommandBase {
    @Override
    public void processCommand(ICommandSender a, String[] a2) throws CommandException {
        CommandSetDefaultSpawnpoint a3;
        BlockPos a4;
        ICommandSender iCommandSender;
        if (a2.length == 0) {
            ICommandSender iCommandSender2 = a;
            iCommandSender = iCommandSender2;
            a4 = CommandSetDefaultSpawnpoint.getCommandSenderAsPlayer(iCommandSender2).getPosition();
        } else {
            if (a2.length != 3 || a.getEntityWorld() == null) {
                throw new WrongUsageException("commands.setworldspawn.usage", new Object[0]);
            }
            ICommandSender iCommandSender3 = a;
            iCommandSender = iCommandSender3;
            a4 = CommandSetDefaultSpawnpoint.parseBlockPos(iCommandSender3, a2, 0, true);
        }
        iCommandSender.getEntityWorld().markBlockForUpdate(a4);
        MinecraftServer.N().ap().sendPacketToAllPlayers(new S36PacketSignEditorOpen(a4));
        Object[] objectArray = new Object[3];
        objectArray[0] = a4.getY();
        objectArray[1] = a4.getX();
        objectArray[2] = a4.getZ();
        CommandSetDefaultSpawnpoint.notifyOperators(a, (ICommand)a3, "commands.setworldspawn.success", objectArray);
    }

    public CommandSetDefaultSpawnpoint() {
        CommandSetDefaultSpawnpoint a;
    }

    @Override
    public String getCommandName() {
        return "setworldspawn";
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 2;
    }

    @Override
    public List addTabCompletionOptions(ICommandSender a, String[] a2, BlockPos a3) {
        if (a2.length > 0) {
            if (a2.length <= 3) {
                return CommandSetDefaultSpawnpoint.func_181043_b(a2, 0, a3);
            }
        }
        return null;
    }

    @Override
    public String getCommandUsage(ICommandSender a) {
        return "commands.setworldspawn.usage";
    }
}

