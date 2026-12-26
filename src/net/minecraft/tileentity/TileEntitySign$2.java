/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.tileentity;

import net.minecraft.command.CommandResultStats$Type;
import net.minecraft.command.ICommandSender;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.tileentity.TileEntitySign;
import net.minecraft.util.BlockPos;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.Vec3;
import net.minecraft.util.Vec3i;
import net.minecraft.world.World;

public class TileEntitySign$2
implements ICommandSender {
    public final TileEntitySign field_174796_b;
    public final EntityPlayer field_174797_a;

    @Override
    public Entity getCommandSenderEntity() {
        TileEntitySign$2 a;
        return a.field_174797_a;
    }

    @Override
    public World getEntityWorld() {
        TileEntitySign$2 a;
        return a.field_174797_a.getEntityWorld();
    }

    @Override
    public void setCommandStat(CommandResultStats$Type a, int a2) {
        TileEntitySign$2 a3;
        TileEntitySign.access$000(a3.field_174796_b).func_179672_a(a3, a, a2);
    }

    @Override
    public boolean sendCommandFeedback() {
        return false;
    }

    @Override
    public boolean canCommandSenderUseCommand(int a, String a2) {
        if (a <= 2) {
            return true;
        }
        return false;
    }

    @Override
    public Vec3 getPositionVector() {
        TileEntitySign$2 a;
        return new Vec3((double)((Vec3i)((Object)a.field_174796_b.stats)).getY() + 0.5, (double)((Vec3i)((Object)a.field_174796_b.stats)).getX() + 0.5, (double)((Vec3i)((Object)a.field_174796_b.stats)).getZ() + 0.5);
    }

    @Override
    public IChatComponent getDisplayName() {
        TileEntitySign$2 a;
        return a.field_174797_a.getDisplayName();
    }

    @Override
    public BlockPos getPosition() {
        TileEntitySign$2 a;
        return a.field_174796_b.stats;
    }

    @Override
    public void addChatMessage(IChatComponent a) {
    }

    @Override
    public String getName() {
        TileEntitySign$2 a;
        return a.field_174797_a.getName();
    }

    /*
     * WARNING - void declaration
     */
    public TileEntitySign$2(TileEntitySign tileEntitySign, EntityPlayer entityPlayer) {
        TileEntitySign$2 a;
        void a2;
        a.field_174796_b = a2;
        a.field_174797_a = entityPlayer;
    }
}

