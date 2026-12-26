/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.StringUtils
 */
package net.minecraft.network.play.client;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayServer;
import net.minecraft.util.BlockPos;
import org.apache.commons.lang3.StringUtils;

public class C14PacketTabComplete
implements Packet {
    private String message;
    private BlockPos targetBlock;

    public void processPacket(INetHandlerPlayServer a) {
        C14PacketTabComplete a2;
        a.processTabComplete(a2);
    }

    public BlockPos getTargetBlock() {
        C14PacketTabComplete a;
        return a.targetBlock;
    }

    @Override
    public void readPacketData(PacketBuffer a) throws IOException {
        boolean a2;
        C14PacketTabComplete a3;
        C14PacketTabComplete c14PacketTabComplete = a3;
        a.writeString(StringUtils.substring((String)c14PacketTabComplete.message, (int)0, (int)Short.MAX_VALUE));
        boolean bl = a2 = c14PacketTabComplete.targetBlock != null;
        a.writeBoolean(bl);
        if (bl) {
            a.writeBlockPos(a3.targetBlock);
        }
    }

    @Override
    public void writePacketData(PacketBuffer a) throws IOException {
        PacketBuffer packetBuffer = a;
        a.message = packetBuffer.readStringFromBuffer(Short.MAX_VALUE);
        if (packetBuffer.readBoolean()) {
            a.targetBlock = a.readBlockPos();
        }
    }

    public String getMessage() {
        C14PacketTabComplete a;
        return a.message;
    }

    public C14PacketTabComplete() {
        C14PacketTabComplete a;
    }

    /*
     * WARNING - void declaration
     */
    public C14PacketTabComplete(String string, BlockPos blockPos) {
        void a;
        C14PacketTabComplete a2;
        C14PacketTabComplete c14PacketTabComplete = a2;
        c14PacketTabComplete.message = a;
        c14PacketTabComplete.targetBlock = blockPos;
    }

    public C14PacketTabComplete(String a) {
        a2(a, null);
        C14PacketTabComplete a2;
    }
}

