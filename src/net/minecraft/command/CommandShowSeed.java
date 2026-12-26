/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.command;

import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommandSender;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.world.World;

public class CommandShowSeed
extends CommandBase {
    /*
     * WARNING - void declaration
     */
    @Override
    public void processCommand(ICommandSender a, String[] a2) throws CommandException {
        void a3;
        World world = a instanceof EntityPlayer ? ((EntityPlayer)a).worldObj : MinecraftServer.N().a(0);
        Object[] objectArray = new Object[1];
        objectArray[0] = a3.getSeed();
        a.addChatMessage(new ChatComponentTranslation("commands.seed.success", objectArray));
    }

    @Override
    public String getCommandUsage(ICommandSender a) {
        return "commands.seed.usage";
    }

    @Override
    public String getCommandName() {
        return "seed";
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 2;
    }

    @Override
    public boolean canCommandSenderUseCommand(ICommandSender a) {
        CommandShowSeed a2;
        if (MinecraftServer.N().W() || super.canCommandSenderUseCommand(a)) {
            return true;
        }
        return false;
    }

    public CommandShowSeed() {
        CommandShowSeed a;
    }
}

