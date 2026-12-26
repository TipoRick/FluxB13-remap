/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.command;

import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommand;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.storage.WorldInfo;

public class CommandToggleDownfall
extends CommandBase {
    @Override
    public String getCommandUsage(ICommandSender a) {
        return "commands.downfall.usage";
    }

    @Override
    public String getCommandName() {
        return "toggledownfall";
    }

    public CommandToggleDownfall() {
        CommandToggleDownfall a;
    }

    @Override
    public void processCommand(ICommandSender iCommandSender, String[] stringArray) throws CommandException {
        CommandToggleDownfall a;
        CommandToggleDownfall commandToggleDownfall = a;
        commandToggleDownfall.toggleDownfall();
        CommandToggleDownfall.notifyOperators(iCommandSender, (ICommand)commandToggleDownfall, "commands.downfall.success", new Object[0]);
    }

    public void toggleDownfall() {
        WorldInfo worldInfo = MinecraftServer.N().d[0].getWorldInfo();
        worldInfo.setDifficultyLocked(!worldInfo.isThundering());
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 2;
    }
}

