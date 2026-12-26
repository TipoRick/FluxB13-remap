/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.login.client;

import java.io.IOException;
import java.security.Key;
import java.security.PrivateKey;
import java.security.PublicKey;
import javax.crypto.SecretKey;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.login.INetHandlerLoginServer;
import net.minecraft.util.CryptManager;

public class C01PacketEncryptionResponse
implements Packet {
    private byte[] secretKeyEncrypted;
    private byte[] verifyTokenEncrypted;

    /*
     * WARNING - void declaration
     */
    @Override
    public void readPacketData(PacketBuffer packetBuffer) throws IOException {
        void a;
        C01PacketEncryptionResponse a2;
        C01PacketEncryptionResponse c01PacketEncryptionResponse = a2;
        c01PacketEncryptionResponse.secretKeyEncrypted = a.readByteArray();
        c01PacketEncryptionResponse.verifyTokenEncrypted = packetBuffer.readByteArray();
    }

    public void processPacket(INetHandlerLoginServer a) {
        C01PacketEncryptionResponse a2;
        a.processEncryptionResponse(a2);
    }

    public byte[] getVerifyToken(PrivateKey a) {
        C01PacketEncryptionResponse a2;
        if (a == null) {
            return a2.verifyTokenEncrypted;
        }
        return CryptManager.encryptData(a, a2.verifyTokenEncrypted);
    }

    public C01PacketEncryptionResponse() {
        C01PacketEncryptionResponse a;
        C01PacketEncryptionResponse c01PacketEncryptionResponse = a;
        c01PacketEncryptionResponse.secretKeyEncrypted = new byte[0];
        c01PacketEncryptionResponse.verifyTokenEncrypted = new byte[0];
    }

    /*
     * WARNING - void declaration
     */
    public C01PacketEncryptionResponse(SecretKey secretKey, PublicKey publicKey, byte[] byArray) {
        void a;
        void a2;
        void a3;
        C01PacketEncryptionResponse a4;
        C01PacketEncryptionResponse c01PacketEncryptionResponse = a4;
        C01PacketEncryptionResponse c01PacketEncryptionResponse2 = a4;
        c01PacketEncryptionResponse2.secretKeyEncrypted = new byte[0];
        c01PacketEncryptionResponse2.verifyTokenEncrypted = new byte[0];
        c01PacketEncryptionResponse.secretKeyEncrypted = CryptManager.decryptData((Key)a3, a2.getEncoded());
        c01PacketEncryptionResponse.verifyTokenEncrypted = CryptManager.decryptData(publicKey, (byte[])a);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writePacketData(PacketBuffer packetBuffer) throws IOException {
        C01PacketEncryptionResponse a;
        void a2;
        void v0 = a2;
        v0.writeByteArray(a.secretKeyEncrypted);
        v0.writeByteArray(this.verifyTokenEncrypted);
    }

    public SecretKey getSecretKey(PrivateKey a) {
        C01PacketEncryptionResponse a2;
        return CryptManager.decryptSharedKey(a, a2.secretKeyEncrypted);
    }
}

