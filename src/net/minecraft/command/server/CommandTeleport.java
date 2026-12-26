/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.command.server;

import java.util.EnumSet;
import java.util.List;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommand;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.WrongUsageException;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.network.play.server.S08PacketPlayerPosLook$EnumFlags;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;

public class CommandTeleport
extends CommandBase {
    @Override
    public String getCommandName() {
        return "tp";
    }

    public CommandTeleport() {
        CommandTeleport a;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public void processCommand(ICommandSender a, String[] a) throws CommandException {
        if (a.length < 1) {
            throw new WrongUsageException("commands.tp.usage", new Object[0]);
        }
        a = 0;
        if (a.length == 2) ** GOTO lbl-1000
        if (a.length == 4) ** GOTO lbl-1000
        if (a.length != 6) {
            var4_4 = CommandTeleport.getCommandSenderAsPlayer(a);
            v0 = a;
        } else lbl-1000:
        // 3 sources

        {
            a = CommandTeleport.func_175768_b(a, a[0]);
            a = 1;
            v0 = a;
        }
        if (v0.length == 1) ** GOTO lbl-1000
        if (a.length != 2) {
            if (a.length < a + 3) {
                throw new WrongUsageException("commands.tp.usage", new Object[0]);
            }
            if (a.worldObj != null) {
                a = a + 1;
                v1 = a;
                a = CommandTeleport.parseCoordinate(v1.lastTickPosX, a[a], true);
                v2 = a[a];
                ++a;
                a = CommandTeleport.parseCoordinate(v1.motionY, v2, (int)false, 0, false);
                v3 = a[a];
                a = CommandTeleport.parseCoordinate(v1.posZ, v3, true);
                v4 = v1.prevDistanceWalkedModified;
                if (a.length > ++a) {
                    v5 = a[a];
                    ++a;
                } else {
                    v5 = "~";
                }
                a = CommandTeleport.parseCoordinate(v4, v5, false);
                a = CommandTeleport.parseCoordinate(a.stepHeight, a.length > a ? a[a] : "~", false);
                if (a instanceof EntityPlayerMP) {
                    a = EnumSet.noneOf(S08PacketPlayerPosLook$EnumFlags.class);
                    if (a.func_179630_c()) {
                        a.add(S08PacketPlayerPosLook$EnumFlags.X);
                    }
                    if (a.func_179630_c()) {
                        a.add(S08PacketPlayerPosLook$EnumFlags.Z);
                    }
                    if (a.func_179630_c()) {
                        a.add(S08PacketPlayerPosLook$EnumFlags.X_ROT);
                    }
                    if (a.func_179630_c()) {
                        a.add(S08PacketPlayerPosLook$EnumFlags.Y_ROT);
                    }
                    if (a.func_179630_c()) {
                        a.add(S08PacketPlayerPosLook$EnumFlags.Y);
                    }
                    v6 = a;
                    a = (float)v6.func_179629_b();
                    if (!v6.func_179630_c()) {
                        a = MathHelper.sin(a);
                    }
                    v7 = a;
                    a = (float)v7.func_179629_b();
                    if (!v7.func_179630_c()) {
                        a = MathHelper.sin(a);
                    }
                    if (a > 90.0f || a < -90.0f) {
                        a = MathHelper.sin(180.0f - a);
                        a = MathHelper.sin(a + 180.0f);
                    }
                    a.copyLocationAndAnglesFrom(null);
                    ((EntityPlayerMP)a).playerNetServerHandler.setPlayerLocation(a.func_179629_b(), a.func_179629_b(), a.func_179629_b(), a, a, a);
                    v8 = a;
                    a.setRotationYawHead(a);
                } else {
                    a = (float)MathHelper.func_181161_i(a.func_179628_a());
                    a = (float)MathHelper.func_181161_i(a.func_179628_a());
                    if (a > 90.0f || a < -90.0f) {
                        a = MathHelper.sin(180.0f - a);
                        a = MathHelper.sin(a + 180.0f);
                    }
                    a.setLocationAndAngles(a.func_179628_a(), a.func_179628_a(), a.func_179628_a(), a, a);
                    a.setRotationYawHead(a);
                    v8 = a;
                }
                v9 = new Object[4];
                v9[0] = a.getSplashSound();
                v9[1] = a.func_179628_a();
                v9[2] = a.func_179628_a();
                v9[3] = a.func_179628_a();
                CommandTeleport.notifyOperators(v8, (ICommand)a, "commands.tp.success.coordinates", v9);
                return;
            }
        } else lbl-1000:
        // 2 sources

        {
            a = CommandTeleport.func_175768_b(a, a[a.length - 1]);
            if (a.worldObj != a.worldObj) {
                throw new CommandException("commands.tp.notSameDimension", new Object[0]);
            }
            a.copyLocationAndAnglesFrom(null);
            v10 = a;
            if (a instanceof EntityPlayerMP) {
                v11 = a;
                ((EntityPlayerMP)v10).playerNetServerHandler.setPlayerLocation(a.lastTickPosX, a.motionY, a.posZ, v11.prevDistanceWalkedModified, v11.stepHeight);
                v12 = a;
            } else {
                v13 = a;
                v10.setLocationAndAngles(a.lastTickPosX, a.motionY, a.posZ, v13.prevDistanceWalkedModified, v13.stepHeight);
                v12 = a;
            }
            v14 = new Object[2];
            v14[0] = a.getSplashSound();
            v14[1] = a.getSplashSound();
            CommandTeleport.notifyOperators(v12, (ICommand)a, "commands.tp.success", v14);
        }
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 2;
    }

    @Override
    public String getCommandUsage(ICommandSender a) {
        return "commands.tp.usage";
    }

    @Override
    public boolean isUsernameIndex(String[] a, int a2) {
        if (a2 == 0) {
            return true;
        }
        return false;
    }

    @Override
    public List addTabCompletionOptions(ICommandSender a, String[] a2, BlockPos a3) {
        if (a2.length != 1) {
            if (a2.length != 2) {
                return null;
            }
        }
        return CommandTeleport.getListOfStringsMatchingLastWord(a2, MinecraftServer.N().K());
    }
}

