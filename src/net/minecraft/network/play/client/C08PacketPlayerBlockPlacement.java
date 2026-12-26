/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.client;

import java.io.IOException;
import net.minecraft.item.ItemStack;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayServer;
import net.minecraft.util.BlockPos;

public class C08PacketPlayerBlockPlacement
implements Packet {
    private int placedBlockDirection;
    private float facingX;
    private static final BlockPos field_179726_a;
    private BlockPos position;
    private float facingY;
    private float facingZ;
    private ItemStack stack;

    public float getPlacedBlockOffsetX() {
        C08PacketPlayerBlockPlacement a;
        return a.facingX;
    }

    public static C08PacketPlayerBlockPlacement() {
        field_179726_a = new BlockPos(-1, -1, -1);
    }

    public float getPlacedBlockOffsetY() {
        C08PacketPlayerBlockPlacement a;
        return a.facingZ;
    }

    public BlockPos getPosition() {
        C08PacketPlayerBlockPlacement a;
        return a.position;
    }

    public int getPlacedBlockDirection() {
        C08PacketPlayerBlockPlacement a;
        return a.placedBlockDirection;
    }

    /*
     * WARNING - void declaration
     */
    public C08PacketPlayerBlockPlacement(BlockPos blockPos, int n, ItemStack itemStack, float f, float f2, float f3) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        void a6;
        C08PacketPlayerBlockPlacement a7;
        C08PacketPlayerBlockPlacement c08PacketPlayerBlockPlacement = a7;
        a7.position = a6;
        c08PacketPlayerBlockPlacement.placedBlockDirection = a5;
        c08PacketPlayerBlockPlacement.stack = itemStack != null ? a4.copy() : null;
        C08PacketPlayerBlockPlacement c08PacketPlayerBlockPlacement2 = a7;
        a7.facingX = a3;
        c08PacketPlayerBlockPlacement2.facingZ = a2;
        c08PacketPlayerBlockPlacement2.facingY = a;
    }

    public ItemStack getStack() {
        C08PacketPlayerBlockPlacement a;
        return a.stack;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void readPacketData(PacketBuffer packetBuffer) throws IOException {
        C08PacketPlayerBlockPlacement a;
        void a2;
        void v0 = a2;
        v0.writeBlockPos(a.position);
        v0.writeByte(this.placedBlockDirection);
        void v1 = a2;
        v1.writeItemStackToBuffer(a.stack);
        v1.writeByte((int)(a.facingX * 16.0f));
        a2.writeByte((int)(a.facingZ * 16.0f));
        a2.writeByte((int)(a.facingY * 16.0f));
    }

    public C08PacketPlayerBlockPlacement(ItemStack a) {
        a2(field_179726_a, 255, a, 0.0f, 0.0f, 0.0f);
        C08PacketPlayerBlockPlacement a2;
    }

    /*
     * Exception decompiling
     */
    static {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * java.lang.IllegalStateException: Invisible function parameters on a non-constructor (or reads of uninitialised local variables).
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.assignSSAIdentifiers(Op02WithProcessedDataAndRefs.java:1631)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.discoverStorageLiveness(Op02WithProcessedDataAndRefs.java:1871)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:461)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    public void processPacket(INetHandlerPlayServer a) {
        C08PacketPlayerBlockPlacement a2;
        a.processPlayerBlockPlacement(a2);
    }

    public float getPlacedBlockOffsetZ() {
        C08PacketPlayerBlockPlacement a;
        return a.facingY;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writePacketData(PacketBuffer packetBuffer) throws IOException {
        void a;
        C08PacketPlayerBlockPlacement a2;
        C08PacketPlayerBlockPlacement c08PacketPlayerBlockPlacement = a2;
        void v1 = a;
        C08PacketPlayerBlockPlacement c08PacketPlayerBlockPlacement2 = a2;
        void v3 = a;
        a2.position = v3.readBlockPos();
        c08PacketPlayerBlockPlacement2.placedBlockDirection = v3.readUnsignedByte();
        c08PacketPlayerBlockPlacement2.stack = a.readItemStackFromBuffer();
        a2.facingX = (float)v1.readUnsignedByte() / 16.0f;
        c08PacketPlayerBlockPlacement.facingZ = (float)v1.readUnsignedByte() / 16.0f;
        c08PacketPlayerBlockPlacement.facingY = (float)packetBuffer.readUnsignedByte() / 16.0f;
    }
}

