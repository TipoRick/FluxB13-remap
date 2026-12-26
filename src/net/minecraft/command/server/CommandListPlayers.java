/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.command.server;

import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.CommandResultStats$Type;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ChatComponentTranslation;

public class CommandListPlayers
extends CommandBase {
    /*
     * Unable to fully structure code
     */
    @Override
    public void processCommand(ICommandSender a, String[] a) throws CommandException {
        var3_3 = MinecraftServer.N().aK();
        v0 = new Object[2];
        v0[0] = (int)a;
        v0[1] = MinecraftServer.N().J();
        a.addChatMessage(new ChatComponentTranslation("commands.players.list", v0));
        v1 = MinecraftServer.N().ap();
        if (a.length <= 0) ** GOTO lbl-1000
        if ("uuids".equalsIgnoreCase(a[0])) {
            v2 = true;
        } else lbl-1000:
        // 2 sources

        {
            v2 = false;
        }
        a.addChatMessage(new ChatComponentText(v1.func_181058_b(v2)));
        a.setCommandStat(CommandResultStats$Type.AFFECTED_ENTITIES, (int)a);
    }

    public CommandListPlayers() {
        CommandListPlayers a;
    }

    @Override
    public String getCommandUsage(ICommandSender a) {
        return "commands.players.usage";
    }

    @Override
    public String getCommandName() {
        return "list";
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 0;
    }
}

