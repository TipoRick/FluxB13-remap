/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.command;

import java.util.List;
import java.util.Random;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommand;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.WrongUsageException;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.BlockPos;
import net.minecraft.world.storage.WorldInfo;

public class CommandWeather
extends CommandBase {
    @Override
    public List addTabCompletionOptions(ICommandSender a, String[] a2, BlockPos a3) {
        if (a2.length == 1) {
            String[] stringArray = new String[3];
            stringArray[0] = "clear";
            stringArray[1] = "rain";
            stringArray[2] = "thunder";
            return CommandWeather.getListOfStringsMatchingLastWord(a2, stringArray);
        }
        return null;
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 2;
    }

    @Override
    public String getCommandName() {
        return "weather";
    }

    @Override
    public void processCommand(ICommandSender a, String[] a2) throws CommandException {
        if (a2.length >= 1) {
            if (a2.length <= 2) {
                CommandWeather a3;
                int a4 = (300 + new Random().nextInt(600)) * 20;
                if (a2.length >= 2) {
                    a4 = CommandWeather.parseInt(a2[1], 1, 1000000) * 20;
                }
                WorldInfo a5 = MinecraftServer.N().d[0].getWorldInfo();
                if ("clear".equalsIgnoreCase(a2[0])) {
                    WorldInfo worldInfo = a5;
                    WorldInfo worldInfo2 = a5;
                    a5.setThunderTime(a4);
                    worldInfo2.setSpawnY(0);
                    worldInfo2.setBorderWarningTime(0);
                    worldInfo.setDifficultyLocked(false);
                    worldInfo.setThundering(false);
                    CommandWeather.notifyOperators(a, (ICommand)a3, "commands.weather.clear", new Object[0]);
                    return;
                }
                if ("rain".equalsIgnoreCase(a2[0])) {
                    WorldInfo worldInfo = a5;
                    WorldInfo worldInfo3 = a5;
                    a5.setThunderTime(0);
                    worldInfo3.setSpawnY(a4);
                    worldInfo3.setBorderWarningTime(a4);
                    worldInfo.setDifficultyLocked(true);
                    worldInfo.setThundering(false);
                    CommandWeather.notifyOperators(a, (ICommand)a3, "commands.weather.rain", new Object[0]);
                    return;
                }
                if (!"thunder".equalsIgnoreCase(a2[0])) {
                    throw new WrongUsageException("commands.weather.usage", new Object[0]);
                }
                WorldInfo worldInfo = a5;
                int n = a4;
                a5.setThunderTime(0);
                a5.setSpawnY(n);
                worldInfo.setBorderWarningTime(n);
                worldInfo.setDifficultyLocked(true);
                a5.setThundering(true);
                CommandWeather.notifyOperators(a, (ICommand)a3, "commands.weather.thunder", new Object[0]);
                return;
            }
        }
        throw new WrongUsageException("commands.weather.usage", new Object[0]);
    }

    @Override
    public String getCommandUsage(ICommandSender a) {
        return "commands.weather.usage";
    }

    public CommandWeather() {
        CommandWeather a;
    }
}

