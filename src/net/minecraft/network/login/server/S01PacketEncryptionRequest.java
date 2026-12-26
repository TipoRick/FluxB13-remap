/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.login.server;

import java.io.IOException;
import java.security.PublicKey;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.login.INetHandlerLoginClient;
import net.minecraft.util.CryptManager;

public class S01PacketEncryptionRequest
implements Packet {
    private PublicKey publicKey;
    private byte[] verifyToken;
    private String hashedServerId;

    public byte[] getVerifyToken() {
        S01PacketEncryptionRequest a;
        return a.verifyToken;
    }

    public S01PacketEncryptionRequest() {
        S01PacketEncryptionRequest a;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void readPacketData(PacketBuffer packetBuffer) throws IOException {
        void a;
        S01PacketEncryptionRequest a2;
        S01PacketEncryptionRequest s01PacketEncryptionRequest = a2;
        void v1 = a;
        a2.hashedServerId = v1.readStringFromBuffer(20);
        s01PacketEncryptionRequest.publicKey = CryptManager.decodePublicKey(v1.readByteArray());
        s01PacketEncryptionRequest.verifyToken = packetBuffer.readByteArray();
    }

    public void processPacket(INetHandlerLoginClient a) {
        S01PacketEncryptionRequest a2;
        a.handleEncryptionRequest(a2);
    }

    public PublicKey getPublicKey() {
        S01PacketEncryptionRequest a;
        return a.publicKey;
    }

    /*
     * WARNING - void declaration
     */
    public S01PacketEncryptionRequest(String string, PublicKey publicKey, byte[] byArray) {
        void a;
        void a2;
        S01PacketEncryptionRequest a3;
        S01PacketEncryptionRequest s01PacketEncryptionRequest = a3;
        a3.hashedServerId = a2;
        s01PacketEncryptionRequest.publicKey = a;
        s01PacketEncryptionRequest.verifyToken = byArray;
    }

    public String getServerId() {
        S01PacketEncryptionRequest a;
        return a.hashedServerId;
    }

    @Override
    public void writePacketData(PacketBuffer a) throws IOException {
        S01PacketEncryptionRequest a2;
        a.writeString(a2.hashedServerId);
        PacketBuffer packetBuffer = a;
        packetBuffer.writeByteArray(a2.publicKey.getEncoded());
        packetBuffer.writeByteArray(a2.verifyToken);
    }
}

