/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 */
package net.minecraft.entity;

import io.netty.buffer.ByteBuf;
import net.minecraft.command.server.CommandBlockLogic;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityMinecartCommandBlock;
import net.minecraft.util.BlockPos;
import net.minecraft.util.IChatComponent$Serializer;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;

public class EntityMinecartCommandBlock$1
extends CommandBlockLogic {
    public final EntityMinecartCommandBlock field_145768_a;

    @Override
    public void updateCommand() {
        EntityMinecartCommandBlock$1 a;
        EntityMinecartCommandBlock$1 entityMinecartCommandBlock$1 = a;
        this.field_145768_a.getDataWatcher().addObject(23, entityMinecartCommandBlock$1.getCommand());
        entityMinecartCommandBlock$1.field_145768_a.getDataWatcher().addObject(24, IChatComponent$Serializer.componentToJson(a.getDisplayName()));
    }

    @Override
    public Vec3 getPositionVector() {
        EntityMinecartCommandBlock$1 a;
        return new Vec3(a.field_145768_a.lastTickPosX, a.field_145768_a.motionY, a.field_145768_a.posZ);
    }

    @Override
    public World getEntityWorld() {
        EntityMinecartCommandBlock$1 a;
        return a.field_145768_a.worldObj;
    }

    public EntityMinecartCommandBlock$1(EntityMinecartCommandBlock a) {
        EntityMinecartCommandBlock$1 a2;
        a2.field_145768_a = a;
    }

    @Override
    public BlockPos getPosition() {
        EntityMinecartCommandBlock$1 a;
        return new BlockPos(a.field_145768_a.lastTickPosX, a.field_145768_a.motionY + 0.5, a.field_145768_a.posZ);
    }

    @Override
    public Entity getCommandSenderEntity() {
        EntityMinecartCommandBlock$1 a;
        return a.field_145768_a;
    }

    @Override
    public void func_145757_a(ByteBuf a) {
        EntityMinecartCommandBlock$1 a2;
        a.writeInt(a2.field_145768_a.getPortalCooldown());
    }

    @Override
    public int func_145751_f() {
        return 1;
    }
}

