/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.command;

import net.minecraft.command.CommandExecuteAt;
import net.minecraft.command.CommandResultStats$Type;
import net.minecraft.command.ICommandSender;
import net.minecraft.entity.Entity;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.BlockPos;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;

public class CommandExecuteAt$1
implements ICommandSender {
    public final Entity field_174804_a;
    public final double field_174800_d;
    public final ICommandSender field_174802_b;
    public final double field_174801_e;
    public final CommandExecuteAt field_174799_g;
    public final BlockPos field_174803_c;
    public final double field_174798_f;

    @Override
    public Vec3 getPositionVector() {
        CommandExecuteAt$1 a;
        return new Vec3(a.field_174798_f, a.field_174800_d, a.field_174801_e);
    }

    @Override
    public void setCommandStat(CommandResultStats$Type a, int a2) {
        CommandExecuteAt$1 a3;
        a3.field_174804_a.setCommandStat(a, a2);
    }

    @Override
    public boolean sendCommandFeedback() {
        block3: {
            block2: {
                MinecraftServer a = MinecraftServer.N();
                if (a == null) break block2;
                if (!a.d[0].getGameRules().getBoolean("commandBlockOutput")) break block3;
            }
            return true;
        }
        return false;
    }

    @Override
    public Entity getCommandSenderEntity() {
        CommandExecuteAt$1 a;
        return a.field_174804_a;
    }

    @Override
    public String getName() {
        CommandExecuteAt$1 a;
        return a.field_174804_a.getSplashSound();
    }

    @Override
    public BlockPos getPosition() {
        CommandExecuteAt$1 a;
        return a.field_174803_c;
    }

    @Override
    public IChatComponent getDisplayName() {
        CommandExecuteAt$1 a;
        return a.field_174804_a.getDisplayName();
    }

    /*
     * WARNING - void declaration
     */
    public CommandExecuteAt$1(CommandExecuteAt commandExecuteAt, Entity entity, ICommandSender iCommandSender, BlockPos blockPos, double d, double d2, double d3) {
        void a;
        CommandExecuteAt$1 a2;
        CommandExecuteAt$1 commandExecuteAt$1 = a2;
        CommandExecuteAt$1 commandExecuteAt$12 = a2;
        a2.field_174799_g = a;
        commandExecuteAt$12.field_174804_a = entity;
        commandExecuteAt$12.field_174802_b = iCommandSender;
        commandExecuteAt$1.field_174803_c = blockPos;
        commandExecuteAt$1.field_174798_f = d;
        a2.field_174800_d = d2;
        a2.field_174801_e = d3;
    }

    @Override
    public World getEntityWorld() {
        CommandExecuteAt$1 a;
        return a.field_174804_a.worldObj;
    }

    @Override
    public void addChatMessage(IChatComponent a) {
        CommandExecuteAt$1 a2;
        a2.field_174802_b.addChatMessage(a);
    }

    @Override
    public boolean canCommandSenderUseCommand(int a, String a2) {
        CommandExecuteAt$1 a3;
        return a3.field_174802_b.canCommandSenderUseCommand(a, a2);
    }
}

