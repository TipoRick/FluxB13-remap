/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.tileentity;

import net.minecraft.command.CommandResultStats$Type;
import net.minecraft.command.ICommandSender;
import net.minecraft.entity.Entity;
import net.minecraft.tileentity.TileEntitySign;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.Vec3;
import net.minecraft.util.Vec3i;
import net.minecraft.world.World;

public class TileEntitySign$1
implements ICommandSender {
    public final TileEntitySign field_174795_a;

    @Override
    public void setCommandStat(CommandResultStats.Type a, int a2) {
    }

    @Override
    public boolean canCommandSenderUseCommand(int a, String a2) {
        return true;
    }

    @Override
    public IChatComponent getDisplayName() {
        TileEntitySign$1 a;
        return new ChatComponentText(a.getName());
    }

    @Override
    public Vec3 getPositionVector() {
        TileEntitySign$1 a;
        return new Vec3((double)((Vec3i)((Object)a.field_174795_a.stats)).getY() + 0.5, (double)((Vec3i)((Object)a.field_174795_a.stats)).getX() + 0.5, (double)((Vec3i)((Object)a.field_174795_a.stats)).getZ() + 0.5);
    }

    @Override
    public Entity getCommandSenderEntity() {
        return null;
    }

    @Override
    public World getEntityWorld() {
        TileEntitySign$1 a;
        return a.field_174795_a.player;
    }

    @Override
    public boolean sendCommandFeedback() {
        return false;
    }

    @Override
    public void addChatMessage(IChatComponent a) {
    }

    @Override
    public BlockPos getPosition() {
        TileEntitySign$1 a;
        return a.field_174795_a.stats;
    }

    public TileEntitySign$1(TileEntitySign a) {
        TileEntitySign$1 a2;
        a2.field_174795_a = a;
    }

    @Override
    public String getName() {
        return "Sign";
    }
}

