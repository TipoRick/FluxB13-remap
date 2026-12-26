/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Charsets
 *  io.netty.buffer.ByteBuf
 *  io.netty.buffer.ByteBufAllocator
 *  io.netty.buffer.ByteBufInputStream
 *  io.netty.buffer.ByteBufOutputStream
 *  io.netty.buffer.ByteBufProcessor
 *  io.netty.handler.codec.DecoderException
 *  io.netty.handler.codec.EncoderException
 */
package net.minecraft.network;

import com.google.common.base.Charsets;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.buffer.ByteBufInputStream;
import io.netty.buffer.ByteBufOutputStream;
import io.netty.buffer.ByteBufProcessor;
import io.netty.handler.codec.DecoderException;
import io.netty.handler.codec.EncoderException;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.GatheringByteChannel;
import java.nio.channels.ScatteringByteChannel;
import java.nio.charset.Charset;
import java.util.UUID;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.CompressedStreamTools;
import net.minecraft.nbt.NBTSizeTracker;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.BlockPos;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.IChatComponent$Serializer;

public class PacketBuffer
extends ByteBuf {
    private final ByteBuf buf;

    public ByteBuf setBoolean(int a, boolean a2) {
        PacketBuffer a3;
        return a3.buf.setBoolean(a, a2);
    }

    public String toString(Charset a) {
        PacketBuffer a2;
        return a2.buf.toString(a);
    }

    public byte readByte() {
        PacketBuffer a;
        return a.buf.readByte();
    }

    public boolean getBoolean(int a) {
        PacketBuffer a2;
        return a2.buf.getBoolean(a);
    }

    public int readVarIntFromBuffer() {
        byte a;
        int a2 = 0;
        int a3 = 0;
        do {
            PacketBuffer a4;
            a = a4.readByte();
            int n = a3++;
            a2 |= (a & 0x7F) << n * 7;
            if (a3 > 5) {
                throw new RuntimeException("VarInt too big");
            }
        } while ((a & 0x80) == 128);
        return a2;
    }

    public int compareTo(ByteBuf a) {
        PacketBuffer a2;
        return a2.buf.compareTo(a);
    }

    public int bytesBefore(int a, byte a2) {
        PacketBuffer a3;
        return a3.buf.bytesBefore(a, a2);
    }

    public ByteBuf writeInt(int a) {
        PacketBuffer a2;
        return a2.buf.writeInt(a);
    }

    public int readBytes(GatheringByteChannel a, int a2) throws IOException {
        PacketBuffer a3;
        return a3.buf.readBytes(a, a2);
    }

    public boolean readBoolean() {
        PacketBuffer a;
        return a.buf.readBoolean();
    }

    public short readShort() {
        PacketBuffer a;
        return a.buf.readShort();
    }

    public ByteBuf retain() {
        PacketBuffer a;
        return a.buf.retain();
    }

    public long getLong(int a) {
        PacketBuffer a2;
        return a2.buf.getLong(a);
    }

    public void writeVarLong(long a) {
        PacketBuffer a2;
        long l = a;
        while ((l & 0xFFFFFFFFFFFFFF80L) != 0L) {
            a2.writeByte((int)(a & 0x7FL) | 0x80);
            l = a >>>= 7;
        }
        a2.writeByte((int)a);
    }

    public int forEachByteDesc(int a, int a2, ByteBufProcessor a3) {
        PacketBuffer a4;
        return a4.buf.forEachByteDesc(a, a2, a3);
    }

    public long readVarLong() {
        PacketBuffer a;
        return a.buf.memoryAddress();
    }

    public ByteBuf getBytes(int a, ByteBuf a2, int a3) {
        PacketBuffer a4;
        return a4.buf.getBytes(a, a2, a3);
    }

    public ByteOrder order() {
        PacketBuffer a;
        return a.buf.order();
    }

    public ByteBuf getBytes(int a, ByteBuffer a2) {
        PacketBuffer a3;
        return a3.buf.getBytes(a, a2);
    }

    public ByteBuf resetReaderIndex() {
        PacketBuffer a;
        return a.buf.resetReaderIndex();
    }

    public int writerIndex() {
        PacketBuffer a;
        return a.buf.writerIndex();
    }

    public ByteBuf readBytes(ByteBuffer a) {
        PacketBuffer a2;
        return a2.buf.readBytes(a);
    }

    public byte[] readByteArray() {
        PacketBuffer a;
        PacketBuffer packetBuffer = a;
        byte[] a2 = new byte[packetBuffer.readVarIntFromBuffer()];
        packetBuffer.readBytes(a2);
        return a2;
    }

    public ByteBuf readBytes(ByteBuf a, int a2) {
        PacketBuffer a3;
        return a3.buf.readBytes(a, a2);
    }

    public int setBytes(int a, ScatteringByteChannel a2, int a3) throws IOException {
        PacketBuffer a4;
        return a4.buf.setBytes(a, a2, a3);
    }

    public PacketBuffer(ByteBuf byteBuf) {
        PacketBuffer a;
        a.buf = byteBuf;
    }

    public ByteBuf writeZero(int a) {
        PacketBuffer a2;
        return a2.buf.writeZero(a);
    }

    public double getDouble(int a) {
        PacketBuffer a2;
        return a2.buf.getDouble(a);
    }

    public ByteBuf getBytes(int a, OutputStream a2, int a3) throws IOException {
        PacketBuffer a4;
        return a4.buf.getBytes(a, a2, a3);
    }

    public boolean isReadable() {
        PacketBuffer a;
        return a.buf.isReadable();
    }

    public ByteBuf order(ByteOrder a) {
        PacketBuffer a2;
        return a2.buf.order(a);
    }

    public ByteBuf setChar(int a, int a2) {
        PacketBuffer a3;
        return a3.buf.setChar(a, a2);
    }

    public ByteBuf setDouble(int a, double a2) {
        PacketBuffer a3;
        return a3.buf.setDouble(a, a2);
    }

    public IChatComponent readChatComponent() throws IOException {
        PacketBuffer a;
        return IChatComponent$Serializer.jsonToComponent(a.readStringFromBuffer(Short.MAX_VALUE));
    }

    public ByteBuf ensureWritable(int a) {
        PacketBuffer a2;
        return a2.buf.ensureWritable(a);
    }

    public long readUnsignedInt() {
        PacketBuffer a;
        return a.buf.readUnsignedInt();
    }

    public boolean hasMemoryAddress() {
        PacketBuffer a;
        return a.buf.hasMemoryAddress();
    }

    public ByteBuffer internalNioBuffer(int a, int a2) {
        PacketBuffer a3;
        return a3.buf.internalNioBuffer(a, a2);
    }

    public ByteBuf discardReadBytes() {
        PacketBuffer a;
        return a.buf.discardReadBytes();
    }

    public ByteBuf readSlice(int a) {
        PacketBuffer a2;
        return a2.buf.readSlice(a);
    }

    public int readMedium() {
        PacketBuffer a;
        return a.buf.readMedium();
    }

    public ByteBuf capacity(int a) {
        PacketBuffer a2;
        return a2.buf.capacity(a);
    }

    public short getShort(int a) {
        PacketBuffer a2;
        return a2.buf.getShort(a);
    }

    public Enum readEnumValue(Class a) {
        PacketBuffer a2;
        return ((Enum[])a.getEnumConstants())[a2.readVarIntFromBuffer()];
    }

    public byte[] array() {
        PacketBuffer a;
        return a.buf.array();
    }

    public String readStringFromBuffer(int a) {
        PacketBuffer a2;
        int a3 = a2.readVarIntFromBuffer();
        if (a3 > a * 4) {
            throw new DecoderException(new StringBuilder().insert(0, "The received encoded string buffer length is longer than maximum allowed (").append(a3).append(" > ").append(a * 4).append(")").toString());
        }
        if (a3 < 0) {
            throw new DecoderException("The received encoded string buffer length is less than zero! Weird string!");
        }
        String a4 = new String(a2.readBytes(a3).array(), Charsets.UTF_8);
        if (a4.length() > a) {
            throw new DecoderException(new StringBuilder().insert(0, "The received string length is longer than maximum allowed (").append(a3).append(" > ").append(a).append(")").toString());
        }
        return a4;
    }

    public ByteBuf readerIndex(int a) {
        PacketBuffer a2;
        return a2.buf.readerIndex(a);
    }

    public ByteBuf writerIndex(int a) {
        PacketBuffer a2;
        return a2.buf.writerIndex(a);
    }

    public ByteBuf readBytes(ByteBuf a, int a2, int a3) {
        PacketBuffer a4;
        return a4.buf.readBytes(a, a2, a3);
    }

    public int getVarIntSize(int a) {
        PacketBuffer a2;
        return a2.buf.getUnsignedMedium(a);
    }

    public void writeBlockPos(BlockPos a) {
        PacketBuffer a2;
        a2.writeLong(a.toLong());
    }

    public ByteBuf writeBytes(byte[] a, int a2, int a3) {
        PacketBuffer a4;
        return a4.buf.writeBytes(a, a2, a3);
    }

    public ByteBuf duplicate() {
        PacketBuffer a;
        return a.buf.duplicate();
    }

    public long getUnsignedInt(int a) {
        PacketBuffer a2;
        return a2.buf.getUnsignedInt(a);
    }

    public int arrayOffset() {
        PacketBuffer a;
        return a.buf.arrayOffset();
    }

    public int bytesBefore(int a, int a2, byte a3) {
        PacketBuffer a4;
        return a4.buf.bytesBefore(a, a2, a3);
    }

    public ByteBuf writeBytes(ByteBuf a, int a2, int a3) {
        PacketBuffer a4;
        return a4.buf.writeBytes(a, a2, a3);
    }

    public int maxCapacity() {
        PacketBuffer a;
        return a.buf.maxCapacity();
    }

    public ByteBuf copy() {
        PacketBuffer a;
        return a.buf.copy();
    }

    public int ensureWritable(int a, boolean a2) {
        PacketBuffer a3;
        return a3.buf.ensureWritable(a, a2);
    }

    public ByteBuf writeBytes(byte[] a) {
        PacketBuffer a2;
        return a2.buf.writeBytes(a);
    }

    public ByteBuf setIndex(int a, int a2) {
        PacketBuffer a3;
        return a3.buf.setIndex(a, a2);
    }

    public void writeNBTTagCompoundToBuffer(NBTTagCompound a) {
        PacketBuffer a2;
        if (a == null) {
            a2.writeByte(0);
            return;
        }
        try {
            CompressedStreamTools.write(a, (DataOutput)new ByteBufOutputStream((ByteBuf)a2));
            return;
        }
        catch (IOException a3) {
            throw new EncoderException((Throwable)a3);
        }
    }

    public boolean isWritable() {
        PacketBuffer a;
        return a.buf.isWritable();
    }

    public int maxWritableBytes() {
        PacketBuffer a;
        return a.buf.maxWritableBytes();
    }

    public ByteBuf setBytes(int a, ByteBuffer a2) {
        PacketBuffer a3;
        return a3.buf.setBytes(a, a2);
    }

    public ByteBuf setBytes(int a, ByteBuf a2) {
        PacketBuffer a3;
        return a3.buf.setBytes(a, a2);
    }

    public ByteBuffer[] nioBuffers(int a, int a2) {
        PacketBuffer a3;
        return a3.buf.nioBuffers(a, a2);
    }

    public ByteBuf readBytes(byte[] a, int a2, int a3) {
        PacketBuffer a4;
        return a4.buf.readBytes(a, a2, a3);
    }

    public ByteBuf setInt(int a, int a2) {
        PacketBuffer a3;
        return a3.buf.setInt(a, a2);
    }

    public ByteBuf discardSomeReadBytes() {
        PacketBuffer a;
        return a.buf.discardSomeReadBytes();
    }

    public ByteBuf readBytes(OutputStream a, int a2) throws IOException {
        PacketBuffer a3;
        return a3.buf.readBytes(a, a2);
    }

    public ByteBuf clear() {
        PacketBuffer a;
        return a.buf.clear();
    }

    public ByteBuf setBytes(int a, ByteBuf a2, int a3) {
        PacketBuffer a4;
        return a4.buf.setBytes(a, a2, a3);
    }

    public ByteBuf setBytes(int a, byte[] a2, int a3, int a4) {
        PacketBuffer a5;
        return a5.buf.setBytes(a, a2, a3, a4);
    }

    public short getUnsignedByte(int a) {
        PacketBuffer a2;
        return a2.buf.getUnsignedByte(a);
    }

    public ByteBuf readBytes(byte[] a) {
        PacketBuffer a2;
        return a2.buf.readBytes(a);
    }

    public UUID readUuid() {
        PacketBuffer a;
        return new UUID(a.readLong(), a.readLong());
    }

    public ByteBuf setMedium(int a, int a2) {
        PacketBuffer a3;
        return a3.buf.setMedium(a, a2);
    }

    public int getBytes(int a, GatheringByteChannel a2, int a3) throws IOException {
        PacketBuffer a4;
        return a4.buf.getBytes(a, a2, a3);
    }

    public void writeVarIntToBuffer(int a) {
        PacketBuffer a2;
        int n = a;
        while (true) {
            if ((n & 0xFFFFFF80) == 0) break;
            a2.writeByte(a & 0x7F | 0x80);
            n = a >>>= 7;
        }
        a2.writeByte(a);
    }

    public int indexOf(int a, int a2, byte a3) {
        PacketBuffer a4;
        return a4.buf.indexOf(a, a2, a3);
    }

    public String toString(int a, int a2, Charset a3) {
        PacketBuffer a4;
        return a4.buf.toString(a, a2, a3);
    }

    public char readChar() {
        PacketBuffer a;
        return a.buf.readChar();
    }

    public void writeEnumValue(Enum a) {
        PacketBuffer a2;
        a2.writeVarIntToBuffer(a.ordinal());
    }

    public ByteBuf setZero(int a, int a2) {
        PacketBuffer a3;
        return a3.buf.setZero(a, a2);
    }

    public ByteBuf skipBytes(int a) {
        PacketBuffer a2;
        return a2.buf.skipBytes(a);
    }

    public ByteBuf slice(int a, int a2) {
        PacketBuffer a3;
        return a3.buf.slice(a, a2);
    }

    public boolean isReadable(int a) {
        PacketBuffer a2;
        return a2.buf.isReadable(a);
    }

    public int writeBytes(ScatteringByteChannel a, int a2) throws IOException {
        PacketBuffer a3;
        return a3.buf.writeBytes(a, a2);
    }

    public byte getByte(int a) {
        PacketBuffer a2;
        return a2.buf.getByte(a);
    }

    public ByteBuf readBytes(ByteBuf a) {
        PacketBuffer a2;
        return a2.buf.readBytes(a);
    }

    public ByteBufAllocator alloc() {
        PacketBuffer a;
        return a.buf.alloc();
    }

    public ByteBuf unwrap() {
        PacketBuffer a;
        return a.buf.unwrap();
    }

    public int writeBytes(InputStream a, int a2) throws IOException {
        PacketBuffer a3;
        return a3.buf.writeBytes(a, a2);
    }

    public int forEachByteDesc(ByteBufProcessor a) {
        PacketBuffer a2;
        return a2.buf.forEachByteDesc(a);
    }

    public ByteBuf setByte(int a, int a2) {
        PacketBuffer a3;
        return a3.buf.setByte(a, a2);
    }

    public ByteBuf setShort(int a, int a2) {
        PacketBuffer a3;
        return a3.buf.setShort(a, a2);
    }

    public PacketBuffer writeString(String a) {
        PacketBuffer a2;
        byte[] a3 = a.getBytes(Charsets.UTF_8);
        if (a3.length > Short.MAX_VALUE) {
            throw new EncoderException(new StringBuilder().insert(0, "String too big (was ").append(a.length()).append(" bytes encoded, max ").append(Short.MAX_VALUE).append(")").toString());
        }
        a2.writeVarIntToBuffer(a3.length);
        PacketBuffer packetBuffer = a2;
        packetBuffer.writeBytes(a3);
        return packetBuffer;
    }

    public int setBytes(int a, InputStream a2, int a3) throws IOException {
        PacketBuffer a4;
        return a4.buf.setBytes(a, a2, a3);
    }

    public short readUnsignedByte() {
        PacketBuffer a;
        return a.buf.readUnsignedByte();
    }

    public int refCnt() {
        PacketBuffer a;
        return a.buf.refCnt();
    }

    public ByteBuf writeBytes(ByteBuf a) {
        PacketBuffer a2;
        return a2.buf.writeBytes(a);
    }

    public int forEachByte(ByteBufProcessor a) {
        PacketBuffer a2;
        return a2.buf.forEachByte(a);
    }

    public ByteBuf setBytes(int a, ByteBuf a2, int a3, int a4) {
        PacketBuffer a5;
        return a5.buf.setBytes(a, a2, a3, a4);
    }

    public ByteBuf writeLong(long a) {
        PacketBuffer a2;
        return a2.buf.writeLong(a);
    }

    public ByteBuf writeByte(int a) {
        PacketBuffer a2;
        return a2.buf.writeByte(a);
    }

    public boolean hasArray() {
        PacketBuffer a;
        return a.buf.hasArray();
    }

    public int getUnsignedMedium(int a) {
        PacketBuffer a2;
        return a2.buf.getInt(a);
    }

    public int writableBytes() {
        PacketBuffer a;
        return a.buf.writableBytes();
    }

    public double readDouble() {
        PacketBuffer a;
        return a.buf.readDouble();
    }

    public ByteBuf writeDouble(double a) {
        PacketBuffer a2;
        return a2.buf.writeDouble(a);
    }

    public ByteBuf slice() {
        PacketBuffer a;
        return a.buf.slice();
    }

    public int readInt() {
        PacketBuffer a;
        return a.buf.readInt();
    }

    public ByteBuf getBytes(int a, ByteBuf a2) {
        PacketBuffer a3;
        return a3.buf.getBytes(a, a2);
    }

    public int readUnsignedShort() {
        PacketBuffer a;
        return a.buf.readUnsignedShort();
    }

    public int capacity() {
        PacketBuffer a;
        return a.buf.capacity();
    }

    public ByteBuf markWriterIndex() {
        PacketBuffer a;
        return a.buf.markWriterIndex();
    }

    public float readFloat() {
        PacketBuffer a;
        return a.buf.readFloat();
    }

    public int nioBufferCount() {
        PacketBuffer a;
        return a.buf.nioBufferCount();
    }

    public ByteBuf getBytes(int a, ByteBuf a2, int a3, int a4) {
        PacketBuffer a5;
        return a5.buf.getBytes(a, a2, a3, a4);
    }

    public ByteBuf getBytes(int a, byte[] a2) {
        PacketBuffer a3;
        return a3.buf.getBytes(a, a2);
    }

    public boolean release(int a) {
        PacketBuffer a2;
        return a2.buf.release(a);
    }

    public int readableBytes() {
        PacketBuffer a;
        return a.buf.readableBytes();
    }

    public void writeItemStackToBuffer(ItemStack a) {
        NBTTagCompound a2;
        PacketBuffer a3;
        if (a == null) {
            a3.writeShort(-1);
            return;
        }
        a3.writeShort(Item.getIdFromItem(a.getItem()));
        a3.writeByte(a.itemDamage);
        a3.writeShort(a.getMetadata());
        Object var2_2 = null;
        if (a.getItem().isFull3D() || a.getItem().getHasSubtypes()) {
            a2 = a.getTagCompound();
        }
        a3.writeNBTTagCompoundToBuffer(a2);
    }

    public float getFloat(int a) {
        PacketBuffer a2;
        return a2.buf.getFloat(a);
    }

    public void writeChatComponent(IChatComponent a) throws IOException {
        PacketBuffer a2;
        a2.writeString(IChatComponent$Serializer.componentToJson(a));
    }

    public boolean isDirect() {
        PacketBuffer a;
        return a.buf.isDirect();
    }

    public ByteBuf writeBoolean(boolean a) {
        PacketBuffer a2;
        return a2.buf.writeBoolean(a);
    }

    public void writeByteArray(byte[] a) {
        PacketBuffer a2;
        a2.writeVarIntToBuffer(a.length);
        a2.writeBytes(a);
    }

    public int getMedium(int a) {
        PacketBuffer a2;
        return a2.buf.getMedium(a);
    }

    public int forEachByte(int a, int a2, ByteBufProcessor a3) {
        PacketBuffer a4;
        return a4.buf.forEachByte(a, a2, a3);
    }

    public int bytesBefore(byte a) {
        PacketBuffer a2;
        return a2.buf.bytesBefore(a);
    }

    public ByteBuf setBytes(int a, byte[] a2) {
        PacketBuffer a3;
        return a3.buf.setBytes(a, a2);
    }

    public ByteBuffer[] nioBuffers() {
        PacketBuffer a;
        return a.buf.nioBuffers();
    }

    public String toString() {
        PacketBuffer a;
        return a.buf.toString();
    }

    public boolean equals(Object a) {
        PacketBuffer a2;
        return a2.buf.equals(a);
    }

    public long readLong() {
        PacketBuffer a;
        return a.buf.readLong();
    }

    public boolean release() {
        PacketBuffer a;
        return a.buf.release();
    }

    public void writeUuid(UUID a) {
        PacketBuffer a2;
        a2.writeLong(a.getMostSignificantBits());
        a2.writeLong(a.getLeastSignificantBits());
    }

    public ByteBuf resetWriterIndex() {
        PacketBuffer a;
        return a.buf.resetWriterIndex();
    }

    public long memoryAddress() {
        byte a;
        long a2 = 0L;
        int a3 = 0;
        do {
            PacketBuffer a4;
            a = a4.readByte();
            int n = a3++;
            a2 |= (long)(a & 0x7F) << n * 7;
            if (a3 > 10) {
                throw new RuntimeException("VarLong too big");
            }
        } while ((a & 0x80) == 128);
        return a2;
    }

    public ByteBuf getBytes(int a, byte[] a2, int a3, int a4) {
        PacketBuffer a5;
        return a5.buf.getBytes(a, a2, a3, a4);
    }

    public ByteBuf writeChar(int a) {
        PacketBuffer a2;
        return a2.buf.writeChar(a);
    }

    public ByteBuf copy(int a, int a2) {
        PacketBuffer a3;
        return a3.buf.copy(a, a2);
    }

    public ByteBuf markReaderIndex() {
        PacketBuffer a;
        return a.buf.markReaderIndex();
    }

    public static int getInt(int a) {
        int a2;
        int n = a2 = 1;
        while (true) {
            if (n >= 5) break;
            if ((a & -1 << a2 * 7) == 0) {
                return a2;
            }
            n = ++a2;
        }
        return 5;
    }

    public ItemStack readItemStackFromBuffer() throws IOException {
        PacketBuffer a;
        ItemStack a2 = null;
        short a3 = a.readShort();
        if (a3 >= 0) {
            PacketBuffer packetBuffer = a;
            byte a4 = packetBuffer.readByte();
            short a5 = packetBuffer.readShort();
            a2 = new ItemStack(Item.getItemById(a3), (int)a4, (int)a5);
            a2.readFromNBT(a.readNBTTagCompoundFromBuffer());
        }
        return a2;
    }

    public char getChar(int a) {
        PacketBuffer a2;
        return a2.buf.getChar(a);
    }

    public NBTTagCompound readNBTTagCompoundFromBuffer() throws IOException {
        NBTSizeTracker nBTSizeTracker;
        PacketBuffer a;
        PacketBuffer packetBuffer = a;
        int a2 = packetBuffer.readerIndex();
        if (packetBuffer.readByte() == 0) {
            return null;
        }
        a.readerIndex(a2);
        ByteBufInputStream byteBufInputStream = new ByteBufInputStream((ByteBuf)a);
        nBTSizeTracker.read(0x200000L);
        return CompressedStreamTools.read((DataInput)byteBufInputStream, nBTSizeTracker);
    }

    public ByteBuf writeBytes(ByteBuf a, int a2) {
        PacketBuffer a3;
        return a3.buf.writeBytes(a, a2);
    }

    public ByteBuf setLong(int a, long a2) {
        PacketBuffer a3;
        return a3.buf.setLong(a, a2);
    }

    public BlockPos readBlockPos() {
        PacketBuffer a;
        return BlockPos.fromLong(a.readLong());
    }

    public ByteBuf writeBytes(ByteBuffer a) {
        PacketBuffer a2;
        return a2.buf.writeBytes(a);
    }

    public ByteBuf readBytes(int a) {
        PacketBuffer a2;
        return a2.buf.readBytes(a);
    }

    public int getUnsignedShort(int a) {
        PacketBuffer a2;
        return a2.buf.getUnsignedShort(a);
    }

    public int hashCode() {
        PacketBuffer a;
        return a.buf.hashCode();
    }

    public ByteBuffer nioBuffer(int a, int a2) {
        PacketBuffer a3;
        return a3.buf.nioBuffer(a, a2);
    }

    public int readerIndex() {
        PacketBuffer a;
        return a.buf.readerIndex();
    }

    public ByteBuf writeFloat(float a) {
        PacketBuffer a2;
        return a2.buf.writeFloat(a);
    }

    public boolean isWritable(int a) {
        PacketBuffer a2;
        return a2.buf.isWritable(a);
    }

    public ByteBuf writeMedium(int a) {
        PacketBuffer a2;
        return a2.buf.writeMedium(a);
    }

    public ByteBuf writeShort(int a) {
        PacketBuffer a2;
        return a2.buf.writeShort(a);
    }

    public ByteBuffer nioBuffer() {
        PacketBuffer a;
        return a.buf.nioBuffer();
    }

    public int readUnsignedMedium() {
        PacketBuffer a;
        return a.buf.readUnsignedMedium();
    }

    public ByteBuf retain(int a) {
        PacketBuffer a2;
        return a2.buf.retain(a);
    }

    public ByteBuf setFloat(int a, float a2) {
        PacketBuffer a3;
        return a3.buf.setFloat(a, a2);
    }
}

