/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;

public class S2BPacketChangeGameState
implements Packet {
    private float field_149141_c;
    public static final String[] MESSAGE_NAMES;
    private int state;

    public S2BPacketChangeGameState() {
        S2BPacketChangeGameState a;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void readPacketData(PacketBuffer packetBuffer) throws IOException {
        void a;
        S2BPacketChangeGameState a2;
        S2BPacketChangeGameState s2BPacketChangeGameState = a2;
        s2BPacketChangeGameState.state = a.readUnsignedByte();
        s2BPacketChangeGameState.field_149141_c = packetBuffer.readFloat();
    }

    @Override
    public void writePacketData(PacketBuffer a) throws IOException {
        S2BPacketChangeGameState a2;
        a.writeByte(a2.state);
        a.writeFloat(a2.field_149141_c);
    }

    static {
        String[] stringArray = new String[1];
        stringArray[0] = "tile.bed.notValid";
        MESSAGE_NAMES = stringArray;
    }

    public int getGameState() {
        S2BPacketChangeGameState a;
        return a.state;
    }

    public float func_149137_d() {
        S2BPacketChangeGameState a;
        return a.field_149141_c;
    }

    public void processPacket(INetHandlerPlayClient a) {
        S2BPacketChangeGameState a2;
        a.handleChangeGameState(a2);
    }

    /*
     * WARNING - void declaration
     */
    public S2BPacketChangeGameState(int n, float f) {
        void a;
        S2BPacketChangeGameState a2;
        S2BPacketChangeGameState s2BPacketChangeGameState = a2;
        s2BPacketChangeGameState.state = a;
        s2BPacketChangeGameState.field_149141_c = f;
    }
}

