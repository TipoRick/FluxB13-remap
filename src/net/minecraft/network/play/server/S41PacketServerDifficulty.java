/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.world.EnumDifficulty;

public class S41PacketServerDifficulty
implements Packet {
    private EnumDifficulty difficulty;
    private boolean difficultyLocked;

    /*
     * WARNING - void declaration
     */
    public S41PacketServerDifficulty(EnumDifficulty enumDifficulty, boolean bl) {
        void a;
        S41PacketServerDifficulty a2;
        S41PacketServerDifficulty s41PacketServerDifficulty = a2;
        s41PacketServerDifficulty.difficulty = a;
        s41PacketServerDifficulty.difficultyLocked = bl;
    }

    @Override
    public void readPacketData(PacketBuffer a) throws IOException {
        S41PacketServerDifficulty a2;
        a.writeByte(a2.difficulty.getDifficultyId());
    }

    public S41PacketServerDifficulty() {
        S41PacketServerDifficulty a;
    }

    public EnumDifficulty getDifficulty() {
        S41PacketServerDifficulty a;
        return a.difficulty;
    }

    public boolean isDifficultyLocked() {
        S41PacketServerDifficulty a;
        return a.difficultyLocked;
    }

    @Override
    public void writePacketData(PacketBuffer a) throws IOException {
        a.difficulty = EnumDifficulty.getDifficultyEnum(a.readUnsignedByte());
    }

    public void processPacket(INetHandlerPlayClient a) {
        S41PacketServerDifficulty a2;
        a.handleServerDifficulty(a2);
    }
}

