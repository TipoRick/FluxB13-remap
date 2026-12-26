/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 */
package net.minecraft.command.server;

import com.mojang.authlib.GameProfile;
import java.util.List;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommand;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.WrongUsageException;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.BlockPos;

public class CommandDeOp
extends CommandBase {
    @Override
    public List addTabCompletionOptions(ICommandSender a, String[] a2, BlockPos a3) {
        if (a2.length == 1) {
            return CommandDeOp.getListOfStringsMatchingLastWord(a2, MinecraftServer.N().ap().getAllUsernames());
        }
        return null;
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 3;
    }

    @Override
    public String getCommandUsage(ICommandSender a) {
        return "commands.deop.usage";
    }

    @Override
    public void processCommand(ICommandSender a, String[] a2) throws CommandException {
        if (a2.length == 1) {
            if (a2[0].length() > 0) {
                CommandDeOp a3;
                MinecraftServer a4 = MinecraftServer.N();
                GameProfile a5 = a4.ap().getOppedPlayers().getGameProfileFromName(a2[0]);
                if (a5 == null) {
                    Object[] objectArray = new Object[1];
                    objectArray[0] = a2[0];
                    throw new CommandException("commands.deop.failed", objectArray);
                }
                a4.ap().addOp(a5);
                Object[] objectArray = new Object[1];
                objectArray[0] = a2[0];
                CommandDeOp.notifyOperators(a, (ICommand)a3, "commands.deop.success", objectArray);
                return;
            }
        }
        throw new WrongUsageException("commands.deop.usage", new Object[0]);
    }

    @Override
    public String getCommandName() {
        return "deop";
    }

    public CommandDeOp() {
        CommandDeOp a;
    }
}

