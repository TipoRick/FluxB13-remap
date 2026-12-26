/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.rcon;

import net.minecraft.command.CommandResultStats$Type;
import net.minecraft.command.ICommandSender;
import net.minecraft.entity.Entity;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;

public class RConConsoleSource
implements ICommandSender {
    private StringBuffer buffer;
    private static final RConConsoleSource instance = new RConConsoleSource();

    @Override
    public Vec3 getPositionVector() {
        return new Vec3(0.0, 0.0, 0.0);
    }

    @Override
    public IChatComponent getDisplayName() {
        RConConsoleSource a;
        return new ChatComponentText(a.getName());
    }

    @Override
    public void setCommandStat(CommandResultStats$Type a, int a2) {
    }

    @Override
    public Entity getCommandSenderEntity() {
        return null;
    }

    @Override
    public BlockPos getPosition() {
        return new BlockPos(0, 0, 0);
    }

    public RConConsoleSource() {
        RConConsoleSource a;
        RConConsoleSource rConConsoleSource = a;
        rConConsoleSource.buffer = new StringBuffer();
    }

    @Override
    public boolean canCommandSenderUseCommand(int a, String a2) {
        return true;
    }

    @Override
    public World getEntityWorld() {
        return MinecraftServer.N().e();
    }

    @Override
    public void addChatMessage(IChatComponent a) {
        RConConsoleSource a2;
        a2.buffer.append(a.getFormattedText());
    }

    @Override
    public boolean sendCommandFeedback() {
        return true;
    }

    @Override
    public String getName() {
        return "Rcon";
    }
}

