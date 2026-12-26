/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms$1;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.network.play.server.S44PacketWorldBorder$Action;
import net.minecraft.world.border.WorldBorder;

public class S44PacketWorldBorder
implements Packet {
    private double centerX;
    private double centerZ;
    private S44PacketWorldBorder$Action action;
    private double targetSize;
    private int size;
    private double diameter;
    private int warningTime;
    private long timeUntilTarget;
    private int warningDistance;

    public void processPacket(INetHandlerPlayClient a) {
        S44PacketWorldBorder a2;
        a.handleWorldBorder(a2);
    }

    /*
     * Enabled aggressive block sorting
     */
    @Override
    public void readPacketData(PacketBuffer a) throws IOException {
        S44PacketWorldBorder a2;
        a.writeEnumValue(a2.action);
        switch (ItemCameraTransforms$1.field_181684_a[a2.action.ordinal()]) {
            case 1: {
                a.writeDouble(a2.targetSize);
                return;
            }
            case 2: {
                a.writeDouble(a2.diameter);
                a.writeDouble(a2.targetSize);
                a.writeVarLong(a2.timeUntilTarget);
                return;
            }
            case 3: {
                a.writeDouble(a2.centerX);
                a.writeDouble(a2.centerZ);
                return;
            }
            case 4: {
                a.writeVarIntToBuffer(a2.warningTime);
                return;
            }
            case 5: {
                a.writeVarIntToBuffer(a2.warningDistance);
                return;
            }
            case 6: {
                a.writeDouble(a2.centerX);
                a.writeDouble(a2.centerZ);
                a.writeDouble(a2.diameter);
                a.writeDouble(a2.targetSize);
                PacketBuffer packetBuffer = a;
                S44PacketWorldBorder s44PacketWorldBorder = a2;
                a.writeVarLong(a2.timeUntilTarget);
                a.writeVarIntToBuffer(s44PacketWorldBorder.size);
                packetBuffer.writeVarIntToBuffer(s44PacketWorldBorder.warningTime);
                packetBuffer.writeVarIntToBuffer(a2.warningDistance);
                return;
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    @Override
    public void writePacketData(PacketBuffer a) throws IOException {
        S44PacketWorldBorder a2;
        a2.action = (S44PacketWorldBorder$Action)a.readEnumValue(S44PacketWorldBorder$Action.class);
        switch (ItemCameraTransforms$1.field_181684_a[a2.action.ordinal()]) {
            case 1: {
                a2.targetSize = a.readDouble();
                return;
            }
            case 2: {
                S44PacketWorldBorder s44PacketWorldBorder = a2;
                PacketBuffer packetBuffer = a;
                a2.diameter = a.readDouble();
                s44PacketWorldBorder.targetSize = packetBuffer.readDouble();
                s44PacketWorldBorder.timeUntilTarget = packetBuffer.memoryAddress();
                return;
            }
            case 3: {
                S44PacketWorldBorder s44PacketWorldBorder = a2;
                PacketBuffer packetBuffer = a;
                s44PacketWorldBorder.centerX = packetBuffer.readDouble();
                s44PacketWorldBorder.centerZ = packetBuffer.readDouble();
                return;
            }
            case 4: {
                a2.warningTime = a.readVarIntFromBuffer();
                return;
            }
            case 5: {
                a2.warningDistance = a.readVarIntFromBuffer();
                return;
            }
            case 6: {
                S44PacketWorldBorder s44PacketWorldBorder = a2;
                PacketBuffer packetBuffer = a;
                S44PacketWorldBorder s44PacketWorldBorder2 = a2;
                PacketBuffer packetBuffer2 = a;
                S44PacketWorldBorder s44PacketWorldBorder3 = a2;
                PacketBuffer packetBuffer3 = a;
                a2.centerX = packetBuffer3.readDouble();
                s44PacketWorldBorder3.centerZ = packetBuffer3.readDouble();
                s44PacketWorldBorder3.diameter = a.readDouble();
                a2.targetSize = packetBuffer2.readDouble();
                s44PacketWorldBorder2.timeUntilTarget = packetBuffer2.memoryAddress();
                s44PacketWorldBorder2.size = a.readVarIntFromBuffer();
                s44PacketWorldBorder.warningTime = packetBuffer.readVarIntFromBuffer();
                s44PacketWorldBorder.warningDistance = packetBuffer.readVarIntFromBuffer();
                return;
            }
        }
    }

    public S44PacketWorldBorder() {
        S44PacketWorldBorder a;
    }

    /*
     * WARNING - void declaration
     */
    public S44PacketWorldBorder(WorldBorder worldBorder, S44PacketWorldBorder$Action s44PacketWorldBorder$Action) {
        void a;
        void a2;
        S44PacketWorldBorder a3;
        S44PacketWorldBorder s44PacketWorldBorder = a3;
        void v1 = a2;
        S44PacketWorldBorder s44PacketWorldBorder2 = a3;
        void v3 = a2;
        S44PacketWorldBorder s44PacketWorldBorder3 = a3;
        a3.action = a;
        s44PacketWorldBorder3.centerX = a2.getResizeSpeed();
        s44PacketWorldBorder3.centerZ = a2.getDamageBuffer();
        a3.diameter = v3.getCenterX();
        s44PacketWorldBorder2.targetSize = v3.maxX();
        s44PacketWorldBorder2.timeUntilTarget = a2.getTimeUntilTarget();
        a3.size = v1.getWarningTime();
        s44PacketWorldBorder.warningTime = v1.getSize();
        s44PacketWorldBorder.warningDistance = worldBorder.getWarningDistance();
    }

    /*
     * Enabled aggressive block sorting
     */
    public void func_179788_a(WorldBorder a) {
        S44PacketWorldBorder a2;
        switch (ItemCameraTransforms$1.field_181684_a[a2.action.ordinal()]) {
            case 1: {
                a.setDamageAmount(a2.targetSize);
                return;
            }
            case 2: {
                a.setTransition(a2.diameter, a2.targetSize, a2.timeUntilTarget);
                return;
            }
            case 3: {
                a.setCenter(a2.centerX, a2.centerZ);
                return;
            }
            case 4: {
                a.setWarningDistance(a2.warningTime);
                return;
            }
            case 5: {
                a.setWarningTime(a2.warningDistance);
                return;
            }
            case 6: {
                WorldBorder worldBorder;
                a.setCenter(a2.centerX, a2.centerZ);
                WorldBorder worldBorder2 = a;
                if (a2.timeUntilTarget > 0L) {
                    worldBorder2.setTransition(a2.diameter, a2.targetSize, a2.timeUntilTarget);
                    worldBorder = a;
                } else {
                    worldBorder2.setDamageAmount(a2.targetSize);
                    worldBorder = a;
                }
                worldBorder.setSize(a2.size);
                WorldBorder worldBorder3 = a;
                worldBorder3.setWarningDistance(a2.warningTime);
                worldBorder3.setWarningTime(a2.warningDistance);
                return;
            }
        }
    }
}

