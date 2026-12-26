/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.client;

import java.io.IOException;
import net.minecraft.entity.player.PlayerCapabilities;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayServer;

public class C13PacketPlayerAbilities
implements Packet {
    private float flySpeed;
    private boolean invulnerable;
    private boolean flying;
    private boolean allowFlying;
    private float walkSpeed;
    private boolean creativeMode;

    public void processPacket(INetHandlerPlayServer a) {
        C13PacketPlayerAbilities a2;
        a.processPlayerAbilities(a2);
    }

    public void setFlySpeed(float a) {
        a.flySpeed = a;
    }

    @Override
    public void readPacketData(PacketBuffer a) throws IOException {
        C13PacketPlayerAbilities a2;
        byte a3 = 0;
        if (a2.isInvulnerable()) {
            a3 = (byte)(a3 | 1);
        }
        if (a2.isFlying()) {
            a3 = (byte)(a3 | 2);
        }
        if (a2.isAllowFlying()) {
            a3 = (byte)(a3 | 4);
        }
        if (a2.isCreativeMode()) {
            a3 = (byte)(a3 | 8);
        }
        a.writeByte(a3);
        a.writeFloat(a2.flySpeed);
        a.writeFloat(a2.walkSpeed);
    }

    public void setInvulnerable(boolean a) {
        a.invulnerable = a;
    }

    public void setFlying(boolean a) {
        a.flying = a;
    }

    public void setAllowFlying(boolean a) {
        a.creativeMode = a;
    }

    public void setCreativeMode(boolean a) {
        a.allowFlying = a;
    }

    public void setWalkSpeed(float a) {
        a.walkSpeed = a;
    }

    public boolean isInvulnerable() {
        C13PacketPlayerAbilities a;
        return a.flying;
    }

    public boolean isFlying() {
        C13PacketPlayerAbilities a;
        return a.creativeMode;
    }

    /*
     * WARNING - void declaration
     */
    public C13PacketPlayerAbilities(PlayerCapabilities playerCapabilities) {
        void a;
        C13PacketPlayerAbilities a2;
        C13PacketPlayerAbilities c13PacketPlayerAbilities = a2;
        void v1 = a;
        C13PacketPlayerAbilities c13PacketPlayerAbilities2 = a2;
        void v3 = a;
        a2.setFlying(v3.allowFlying);
        c13PacketPlayerAbilities2.setAllowFlying(v3.disableDamage);
        c13PacketPlayerAbilities2.setInvulnerable(a.isFlying);
        a2.setCreativeMode(v1.isCreativeMode);
        c13PacketPlayerAbilities.setFlySpeed(v1.getFlySpeed());
        c13PacketPlayerAbilities.setWalkSpeed(playerCapabilities.getWalkSpeed());
    }

    public boolean isAllowFlying() {
        C13PacketPlayerAbilities a;
        return a.invulnerable;
    }

    public C13PacketPlayerAbilities() {
        C13PacketPlayerAbilities a;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writePacketData(PacketBuffer packetBuffer) throws IOException {
        C13PacketPlayerAbilities a;
        void a2;
        byte a3 = a2.readByte();
        this.setFlying((a3 & 1) > 0);
        a.setAllowFlying((a3 & 2) > 0);
        a.setInvulnerable((a3 & 4) > 0);
        a.setCreativeMode((a3 & 8) > 0);
        C13PacketPlayerAbilities c13PacketPlayerAbilities = a;
        c13PacketPlayerAbilities.setFlySpeed(a2.readFloat());
        c13PacketPlayerAbilities.setWalkSpeed(a2.readFloat());
    }

    public boolean isCreativeMode() {
        C13PacketPlayerAbilities a;
        return a.allowFlying;
    }
}

