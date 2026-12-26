/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.command.server;

import net.minecraft.client.AnvilConverterException;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommand;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.world.WorldServer;

public class CommandSaveAll
extends CommandBase {
    public CommandSaveAll() {
        CommandSaveAll a;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void processCommand(ICommandSender a, String[] a2) throws CommandException {
        CommandSaveAll a3;
        block9: {
            boolean a4;
            WorldServer a5;
            int a6;
            void a7;
            MinecraftServer minecraftServer = MinecraftServer.N();
            a.addChatMessage(new ChatComponentTranslation("commands.save.start", new Object[0]));
            if (a7.ap() != null) {
                a7.ap().<clinit>();
            }
            int n = a6 = 0;
            while (n < a7.d.length) {
                if (a7.d[a6] != null) {
                    a5 = a7.d[a6];
                    a4 = a5.allPlayersSleeping;
                    a5.allPlayersSleeping = false;
                    a5.saveAllChunks(true, null);
                    a5.allPlayersSleeping = a4;
                }
                n = ++a6;
            }
            try {
                if (a2.length <= 0) break block9;
                if (!"flush".equals(a2[0])) break block9;
                a.addChatMessage(new ChatComponentTranslation("commands.save.flushStart", new Object[0]));
                int n2 = a6 = 0;
                while (n2 < a7.d.length) {
                    if (a7.d[a6] != null) {
                        a5 = a7.d[a6];
                        a4 = a5.allPlayersSleeping;
                        a5.allPlayersSleeping = false;
                        a5.updateEntities();
                        a5.allPlayersSleeping = a4;
                    }
                    n2 = ++a6;
                }
            }
            catch (AnvilConverterException a22) {
                Object[] objectArray = new Object[1];
                objectArray[0] = a22.getMessage();
                CommandSaveAll.notifyOperators(a, (ICommand)a3, "commands.save.failed", objectArray);
                return;
            }
            a.addChatMessage(new ChatComponentTranslation("commands.save.flushEnd", new Object[0]));
        }
        CommandSaveAll.notifyOperators(a, (ICommand)a3, "commands.save.success", new Object[0]);
    }

    @Override
    public String getCommandUsage(ICommandSender a) {
        return "commands.save.usage";
    }

    @Override
    public String getCommandName() {
        return "save-all";
    }
}

