/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.server;

import java.io.IOException;
import java.util.List;
import java.util.UUID;
import net.minecraft.entity.DataWatcher;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.util.MathHelper;

public class S0CPacketSpawnPlayer
implements Packet {
    private int entityId;
    private List field_148958_j;
    private byte yaw;
    private byte pitch;
    private int x;
    private int y;
    private int z;
    private int currentItem;
    private DataWatcher watcher;
    private UUID playerId;

    public int getEntityID() {
        S0CPacketSpawnPlayer a;
        return a.x;
    }

    public int getX() {
        S0CPacketSpawnPlayer a;
        return a.z;
    }

    public void processPacket(INetHandlerPlayClient a) {
        S0CPacketSpawnPlayer a2;
        a.handleSpawnPlayer(a2);
    }

    public byte getYaw() {
        S0CPacketSpawnPlayer a;
        return a.pitch;
    }

    public int getY() {
        S0CPacketSpawnPlayer a;
        return a.currentItem;
    }

    public byte getPitch() {
        S0CPacketSpawnPlayer a;
        return a.yaw;
    }

    public int getZ() {
        S0CPacketSpawnPlayer a;
        return a.entityId;
    }

    public UUID getPlayer() {
        S0CPacketSpawnPlayer a;
        return a.playerId;
    }

    public S0CPacketSpawnPlayer() {
        S0CPacketSpawnPlayer a;
    }

    /*
     * WARNING - void declaration
     */
    public S0CPacketSpawnPlayer(EntityPlayer entityPlayer) {
        void a;
        S0CPacketSpawnPlayer a2;
        S0CPacketSpawnPlayer s0CPacketSpawnPlayer = a2;
        void v1 = a;
        S0CPacketSpawnPlayer s0CPacketSpawnPlayer2 = a2;
        void v3 = a;
        S0CPacketSpawnPlayer s0CPacketSpawnPlayer3 = a2;
        s0CPacketSpawnPlayer3.entityId = a.getPortalCooldown();
        s0CPacketSpawnPlayer3.playerId = a.getGameProfile().getId();
        a2.y = MathHelper.floor_double(v3.movedDistance * 32.0);
        s0CPacketSpawnPlayer2.currentItem = MathHelper.floor_double(v3.renderOffsetY * 32.0);
        s0CPacketSpawnPlayer2.z = MathHelper.floor_double(a.limbSwingAmount * 32.0);
        a2.pitch = (byte)(v1.experienceTotal * 256.0f / 360.0f);
        s0CPacketSpawnPlayer.yaw = (byte)(v1.isJumping * 256.0f / 360.0f);
        ItemStack a3 = entityPlayer.inventory.getItemStack();
        s0CPacketSpawnPlayer.x = a3 == null ? 0 : Item.getIdFromItem(a3.getItem());
        a2.watcher = a.getDataWatcher();
    }

    public int getCurrentItemID() {
        S0CPacketSpawnPlayer a;
        return a.y;
    }

    public List func_148944_c() {
        S0CPacketSpawnPlayer a;
        if (a.field_148958_j == null) {
            a.field_148958_j = a.watcher.getChanged();
        }
        return a.field_148958_j;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void readPacketData(PacketBuffer packetBuffer) throws IOException {
        void a;
        S0CPacketSpawnPlayer a2;
        S0CPacketSpawnPlayer s0CPacketSpawnPlayer = a2;
        void v1 = a;
        S0CPacketSpawnPlayer s0CPacketSpawnPlayer2 = a2;
        void v3 = a;
        S0CPacketSpawnPlayer s0CPacketSpawnPlayer3 = a2;
        void v5 = a;
        a2.entityId = v5.readVarIntFromBuffer();
        s0CPacketSpawnPlayer3.playerId = v5.readUuid();
        s0CPacketSpawnPlayer3.y = a.readInt();
        a2.currentItem = v3.readInt();
        s0CPacketSpawnPlayer2.z = v3.readInt();
        s0CPacketSpawnPlayer2.pitch = a.readByte();
        a2.yaw = v1.readByte();
        s0CPacketSpawnPlayer.x = v1.readShort();
        s0CPacketSpawnPlayer.field_148958_j = DataWatcher.readWatchedListFromPacketBuffer(packetBuffer);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writePacketData(PacketBuffer packetBuffer) throws IOException {
        S0CPacketSpawnPlayer a;
        void a2;
        void v0 = a2;
        S0CPacketSpawnPlayer s0CPacketSpawnPlayer = a;
        a2.writeVarIntToBuffer(s0CPacketSpawnPlayer.entityId);
        v0.writeUuid(s0CPacketSpawnPlayer.playerId);
        v0.writeInt(this.y);
        a2.writeInt(a.currentItem);
        a2.writeInt(a.z);
        a2.writeByte(a.pitch);
        a2.writeByte(a.yaw);
        a2.writeShort(a.x);
        a.watcher.writeTo((PacketBuffer)a2);
    }
}

