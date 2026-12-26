/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.command;

import java.util.Iterator;
import net.minecraft.command.CommandException;
import net.minecraft.command.CommandGameMode;
import net.minecraft.command.ICommand;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.WrongUsageException;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.world.WorldSettings$GameType;

public class CommandDefaultGameMode
extends CommandGameMode {
    @Override
    public void processCommand(ICommandSender a, String[] a2) throws CommandException {
        CommandDefaultGameMode a3;
        if (a2.length <= 0) {
            throw new WrongUsageException("commands.defaultgamemode.usage", new Object[0]);
        }
        CommandDefaultGameMode commandDefaultGameMode = a3;
        WorldSettings$GameType a4 = commandDefaultGameMode.getGameModeFromCommand(a, a2[0]);
        commandDefaultGameMode.setGameType(a4);
        Object[] objectArray = new Object[1];
        objectArray[0] = new ChatComponentTranslation(new StringBuilder().insert(0, "gameMode.").append(a4.getName()).toString(), new Object[0]);
        CommandDefaultGameMode.notifyOperators(a, (ICommand)a3, "commands.defaultgamemode.success", objectArray);
    }

    public CommandDefaultGameMode() {
        CommandDefaultGameMode a;
    }

    @Override
    public String getCommandName() {
        return "defaultgamemode";
    }

    @Override
    public String getCommandUsage(ICommandSender a) {
        return "commands.defaultgamemode.usage";
    }

    /*
     * WARNING - void declaration
     */
    public void setGameType(WorldSettings$GameType a) {
        MinecraftServer minecraftServer = MinecraftServer.N();
        minecraftServer.a(a);
        if (minecraftServer.u_()) {
            Iterator iterator;
            Iterator iterator2 = iterator = MinecraftServer.N().ap().getPlayerList().iterator();
            while (iterator2.hasNext()) {
                void a2;
                EntityPlayerMP entityPlayerMP = (EntityPlayerMP)iterator.next();
                iterator2 = iterator;
                a2.setGameType(a);
                a2.experienceLevel = 0.0f;
            }
        }
    }
}

