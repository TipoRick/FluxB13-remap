/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.command;

import net.minecraft.command.CommandResultStats;
import net.minecraft.command.CommandResultStats$Type;
import net.minecraft.command.ICommandSender;
import net.minecraft.entity.Entity;
import net.minecraft.util.BlockPos;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;

public class CommandResultStats$1
implements ICommandSender {
    public final ICommandSender field_181547_a;
    public final CommandResultStats field_181548_b;

    @Override
    public Entity getCommandSenderEntity() {
        CommandResultStats$1 a;
        return a.field_181547_a.getCommandSenderEntity();
    }

    @Override
    public IChatComponent getDisplayName() {
        CommandResultStats$1 a;
        return a.field_181547_a.getDisplayName();
    }

    @Override
    public String getName() {
        CommandResultStats$1 a;
        return a.field_181547_a.getName();
    }

    @Override
    public Vec3 getPositionVector() {
        CommandResultStats$1 a;
        return a.field_181547_a.getPositionVector();
    }

    @Override
    public World getEntityWorld() {
        CommandResultStats$1 a;
        return a.field_181547_a.getEntityWorld();
    }

    @Override
    public void addChatMessage(IChatComponent a) {
        CommandResultStats$1 a2;
        a2.field_181547_a.addChatMessage(a);
    }

    @Override
    public boolean canCommandSenderUseCommand(int a, String a2) {
        return true;
    }

    @Override
    public boolean sendCommandFeedback() {
        CommandResultStats$1 a;
        return a.field_181547_a.sendCommandFeedback();
    }

    @Override
    public BlockPos getPosition() {
        CommandResultStats$1 a;
        return a.field_181547_a.getPosition();
    }

    @Override
    public void setCommandStat(CommandResultStats$Type a, int a2) {
        CommandResultStats$1 a3;
        a3.field_181547_a.setCommandStat(a, a2);
    }

    /*
     * WARNING - void declaration
     */
    public CommandResultStats$1(CommandResultStats commandResultStats, ICommandSender iCommandSender) {
        CommandResultStats$1 a;
        void a2;
        a.field_181548_b = a2;
        a.field_181547_a = iCommandSender;
    }
}

