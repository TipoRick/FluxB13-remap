/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.mojang.authlib.GameProfile
 */
package net.minecraft.command.server;

import com.google.common.collect.Lists;
import com.mojang.authlib.GameProfile;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommand;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.WrongUsageException;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.BlockPos;

public class CommandOp
extends CommandBase {
    @Override
    public String getCommandName() {
        return "op";
    }

    public CommandOp() {
        CommandOp a;
    }

    @Override
    public String getCommandUsage(ICommandSender a) {
        return "commands.op.usage";
    }

    @Override
    public List addTabCompletionOptions(ICommandSender a, String[] a2, BlockPos a3) {
        if (a2.length == 1) {
            int n;
            String a4 = a2[a2.length - 1];
            ArrayList a5 = Lists.newArrayList();
            GameProfile[] gameProfileArray = MinecraftServer.N().L();
            int n2 = gameProfileArray.length;
            int n3 = n = 0;
            while (n3 < n2) {
                GameProfile a6 = gameProfileArray[n];
                if (!MinecraftServer.N().ap().canSendCommands(a6) && CommandOp.doesStringStartWith(a4, a6.getName())) {
                    a5.add(a6.getName());
                }
                n3 = ++n;
            }
            return a5;
        }
        return null;
    }

    @Override
    public void processCommand(ICommandSender a, String[] a2) throws CommandException {
        if (a2.length == 1) {
            if (a2[0].length() > 0) {
                CommandOp a3;
                MinecraftServer a4 = MinecraftServer.N();
                GameProfile a5 = a4.aF().getGameProfileForUsername(a2[0]);
                if (a5 == null) {
                    Object[] objectArray = new Object[1];
                    objectArray[0] = a2[0];
                    throw new CommandException("commands.op.failed", objectArray);
                }
                a4.ap().removePlayerFromWhitelist(a5);
                Object[] objectArray = new Object[1];
                objectArray[0] = a2[0];
                CommandOp.notifyOperators(a, (ICommand)a3, "commands.op.success", objectArray);
                return;
            }
        }
        throw new WrongUsageException("commands.op.usage", new Object[0]);
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 3;
    }
}

