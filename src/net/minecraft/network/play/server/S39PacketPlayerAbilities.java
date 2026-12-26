/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.entity.player.PlayerCapabilities;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;

public class S39PacketPlayerAbilities
implements Packet {
    private float flySpeed;
    private float walkSpeed;
    private boolean invulnerable;
    private boolean flying;
    private boolean allowFlying;
    private boolean creativeMode;

    public void processPacket(INetHandlerPlayClient a) {
        S39PacketPlayerAbilities a2;
        a.handlePlayerAbilities(a2);
    }

    public void setFlySpeed(float a) {
        a.walkSpeed = a;
    }

    public void setInvulnerable(boolean a) {
        a.creativeMode = a;
    }

    public float getFlySpeed() {
        S39PacketPlayerAbilities a;
        return a.flySpeed;
    }

    public boolean isInvulnerable() {
        S39PacketPlayerAbilities a;
        return a.flying;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void readPacketData(PacketBuffer packetBuffer) throws IOException {
        S39PacketPlayerAbilities a;
        void a2;
        byte a3 = a2.readByte();
        this.setAllowFlying((a3 & 1) > 0);
        a.setInvulnerable((a3 & 2) > 0);
        a.setCreativeMode((a3 & 4) > 0);
        a.setFlying((a3 & 8) > 0);
        S39PacketPlayerAbilities s39PacketPlayerAbilities = a;
        s39PacketPlayerAbilities.setWalkSpeed(a2.readFloat());
        s39PacketPlayerAbilities.setFlySpeed(a2.readFloat());
    }

    /*
     * WARNING - void declaration
     */
    public S39PacketPlayerAbilities(PlayerCapabilities playerCapabilities) {
        void a;
        S39PacketPlayerAbilities a2;
        S39PacketPlayerAbilities s39PacketPlayerAbilities = a2;
        void v1 = a;
        S39PacketPlayerAbilities s39PacketPlayerAbilities2 = a2;
        void v3 = a;
        a2.setAllowFlying(v3.allowFlying);
        s39PacketPlayerAbilities2.setInvulnerable(v3.disableDamage);
        s39PacketPlayerAbilities2.setCreativeMode(a.isFlying);
        a2.setFlying(v1.isCreativeMode);
        s39PacketPlayerAbilities.setWalkSpeed(v1.getFlySpeed());
        s39PacketPlayerAbilities.setFlySpeed(playerCapabilities.getWalkSpeed());
    }

    public void setFlying(boolean a) {
        a.allowFlying = a;
    }

    public void setAllowFlying(boolean a) {
        a.invulnerable = a;
    }

    public boolean isFlying() {
        S39PacketPlayerAbilities a;
        return a.invulnerable;
    }

    public void setCreativeMode(boolean a) {
        a.flying = a;
    }

    public boolean isAllowFlying() {
        S39PacketPlayerAbilities a;
        return a.allowFlying;
    }

    @Override
    public void writePacketData(PacketBuffer a) throws IOException {
        S39PacketPlayerAbilities a2;
        byte a3 = 0;
        if (a2.isFlying()) {
            a3 = (byte)(a3 | 1);
        }
        if (a2.isCreativeMode()) {
            a3 = (byte)(a3 | 2);
        }
        if (a2.isInvulnerable()) {
            a3 = (byte)(a3 | 4);
        }
        if (a2.isAllowFlying()) {
            a3 = (byte)(a3 | 8);
        }
        a.writeByte(a3);
        a.writeFloat(a2.flySpeed);
        a.writeFloat(a2.walkSpeed);
    }

    public float getWalkSpeed() {
        S39PacketPlayerAbilities a;
        return a.walkSpeed;
    }

    public boolean isCreativeMode() {
        S39PacketPlayerAbilities a;
        return a.creativeMode;
    }

    public void setWalkSpeed(float a) {
        a.flySpeed = a;
    }

    public S39PacketPlayerAbilities() {
        S39PacketPlayerAbilities a;
    }
}

