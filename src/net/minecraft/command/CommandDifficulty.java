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
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.world.EnumDifficulty;

public class CommandDifficulty
extends CommandBase {
    @Override
    public String getCommandName() {
        return "difficulty";
    }

    public EnumDifficulty getDifficultyFromCommand(String a) throws CommandException, NumberInvalidException {
        if (!a.equalsIgnoreCase("peaceful") && !a.equalsIgnoreCase("p")) {
            if (!a.equalsIgnoreCase("easy") && !a.equalsIgnoreCase("e")) {
                if (!a.equalsIgnoreCase("normal") && !a.equalsIgnoreCase("n")) {
                    if (!a.equalsIgnoreCase("hard") && !a.equalsIgnoreCase("h")) {
                        return EnumDifficulty.getDifficultyEnum(CommandDifficulty.parseInt(a, 0, 3));
                    }
                    return EnumDifficulty.HARD;
                }
                return EnumDifficulty.EASY;
            }
            return EnumDifficulty.NORMAL;
        }
        return EnumDifficulty.PEACEFUL;
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 2;
    }

    @Override
    public List addTabCompletionOptions(ICommandSender a, String[] a2, BlockPos a3) {
        if (a2.length == 1) {
            String[] stringArray = new String[4];
            stringArray[0] = "peaceful";
            stringArray[1] = "easy";
            stringArray[2] = "normal";
            stringArray[3] = "hard";
            return CommandDifficulty.getListOfStringsMatchingLastWord(a2, stringArray);
        }
        return null;
    }

    @Override
    public void processCommand(ICommandSender a, String[] a2) throws CommandException {
        CommandDifficulty a3;
        if (a2.length <= 0) {
            throw new WrongUsageException("commands.difficulty.usage", new Object[0]);
        }
        EnumDifficulty a4 = a3.getDifficultyFromCommand(a2[0]);
        MinecraftServer.N().a(a4);
        Object[] objectArray = new Object[1];
        objectArray[0] = new ChatComponentTranslation(a4.getDifficultyResourceKey(), new Object[0]);
        CommandDifficulty.notifyOperators(a, (ICommand)a3, "commands.difficulty.success", objectArray);
    }

    @Override
    public String getCommandUsage(ICommandSender a) {
        return "commands.difficulty.usage";
    }

    public CommandDifficulty() {
        CommandDifficulty a;
    }
}

