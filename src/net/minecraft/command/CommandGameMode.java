/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.command;

import java.util.List;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommand;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.NumberInvalidException;
import net.minecraft.command.WrongUsageException;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.world.WorldSettings;
import net.minecraft.world.WorldSettings$GameType;

public class CommandGameMode
extends CommandBase {
    @Override
    public String getCommandUsage(ICommandSender a) {
        return "commands.gamemode.usage";
    }

    public WorldSettings$GameType getGameModeFromCommand(ICommandSender a, String a2) throws CommandException, NumberInvalidException {
        if (!a2.equalsIgnoreCase(WorldSettings$GameType.NOT_SET.getName()) && !a2.equalsIgnoreCase("s")) {
            if (!a2.equalsIgnoreCase(WorldSettings$GameType.SURVIVAL.getName()) && !a2.equalsIgnoreCase("c")) {
                if (!a2.equalsIgnoreCase(WorldSettings$GameType.ADVENTURE.getName()) && !a2.equalsIgnoreCase("a")) {
                    if (!a2.equalsIgnoreCase(WorldSettings$GameType.SPECTATOR.getName()) && !a2.equalsIgnoreCase("sp")) {
                        return WorldSettings.getGameTypeById(CommandGameMode.parseInt(a2, 0, WorldSettings$GameType.values().length - 2));
                    }
                    return WorldSettings$GameType.SPECTATOR;
                }
                return WorldSettings$GameType.ADVENTURE;
            }
            return WorldSettings$GameType.SURVIVAL;
        }
        return WorldSettings$GameType.NOT_SET;
    }

    public String[] getListOfPlayerUsernames() {
        return MinecraftServer.N().K();
    }

    @Override
    public List addTabCompletionOptions(ICommandSender a, String[] a2, BlockPos a3) {
        if (a2.length == 1) {
            String[] stringArray = new String[4];
            stringArray[0] = "survival";
            stringArray[1] = "creative";
            stringArray[2] = "adventure";
            stringArray[3] = "spectator";
            return CommandGameMode.getListOfStringsMatchingLastWord(a2, stringArray);
        }
        if (a2.length == 2) {
            CommandGameMode a4;
            return CommandGameMode.getListOfStringsMatchingLastWord(a2, a4.getListOfPlayerUsernames());
        }
        return null;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void processCommand(ICommandSender a, String[] a2) throws CommandException {
        void a3;
        CommandGameMode a4;
        if (a2.length <= 0) {
            throw new WrongUsageException("commands.gamemode.usage", new Object[0]);
        }
        WorldSettings$GameType a5 = a4.getGameModeFromCommand(a, a2[0]);
        EntityPlayerMP entityPlayerMP = a2.length >= 2 ? CommandGameMode.getPlayer(a, a2[1]) : CommandGameMode.getCommandSenderAsPlayer(a);
        a3.setGameType(a5);
        a3.experienceLevel = (int)0.0f;
        if (a.getEntityWorld().getGameRules().getBoolean("sendCommandFeedback")) {
            a3.addChatMessage(new ChatComponentTranslation("gameMode.changed", new Object[0]));
        }
        ChatComponentTranslation a6 = new ChatComponentTranslation(new StringBuilder().insert(0, "gameMode.").append(a5.getName()).toString(), new Object[0]);
        if (a3 != a) {
            Object[] objectArray = new Object[2];
            objectArray[0] = a3.getName();
            objectArray[1] = a6;
            CommandGameMode.notifyOperators(a, (ICommand)a4, 1, "commands.gamemode.success.other", objectArray);
            return;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = a6;
        CommandGameMode.notifyOperators(a, (ICommand)a4, 1, "commands.gamemode.success.self", objectArray);
    }

    @Override
    public boolean isUsernameIndex(String[] a, int a2) {
        if (a2 == 1) {
            return true;
        }
        return false;
    }

    public CommandGameMode() {
        CommandGameMode a;
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 2;
    }

    @Override
    public String getCommandName() {
        return "gamemode";
    }
}

