/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.server.management;

import net.minecraft.network.play.server.S44PacketWorldBorder;
import net.minecraft.network.play.server.S44PacketWorldBorder$Action;
import net.minecraft.server.management.ServerConfigurationManager;
import net.minecraft.world.border.IBorderListener;
import net.minecraft.world.border.WorldBorder;

public class ServerConfigurationManager$1
implements IBorderListener {
    public final ServerConfigurationManager field_177697_a;

    public ServerConfigurationManager$1(ServerConfigurationManager a) {
        ServerConfigurationManager$1 a2;
        a2.field_177697_a = a;
    }

    @Override
    public void onSizeChanged(WorldBorder a, double a2) {
        ServerConfigurationManager$1 a3;
        a3.field_177697_a.sendPacketToAllPlayers(new S44PacketWorldBorder(a, S44PacketWorldBorder$Action.SET_WARNING_TIME));
    }

    @Override
    public void onDamageAmountChanged(WorldBorder a, double a2) {
    }

    @Override
    public void onCenterChanged(WorldBorder a, double a2, double a3) {
        ServerConfigurationManager$1 a4;
        a4.field_177697_a.sendPacketToAllPlayers(new S44PacketWorldBorder(a, S44PacketWorldBorder$Action.SET_SIZE));
    }

    @Override
    public void onTransitionStarted(WorldBorder a, double a2, double a3, long a4) {
        ServerConfigurationManager$1 a5;
        a5.field_177697_a.sendPacketToAllPlayers(new S44PacketWorldBorder(a, S44PacketWorldBorder$Action.LERP_SIZE));
    }

    @Override
    public void onDamageBufferChanged(WorldBorder a, double a2) {
    }

    @Override
    public void onWarningTimeChanged(WorldBorder a, int a2) {
        ServerConfigurationManager$1 a3;
        a3.field_177697_a.sendPacketToAllPlayers(new S44PacketWorldBorder(a, S44PacketWorldBorder$Action.SET_CENTER));
    }

    @Override
    public void onWarningDistanceChanged(WorldBorder a, int a2) {
        ServerConfigurationManager$1 a3;
        a3.field_177697_a.sendPacketToAllPlayers(new S44PacketWorldBorder(a, S44PacketWorldBorder$Action.SET_WARNING_BLOCKS));
    }
}

