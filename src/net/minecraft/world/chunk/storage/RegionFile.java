/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package net.minecraft.world.chunk.storage;

import com.google.common.collect.Lists;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.List;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.GZIPInputStream;
import java.util.zip.InflaterInputStream;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.chunk.storage.RegionFile$ChunkBuffer;

public class RegionFile {
    private static final byte[] emptySector;
    private int sizeDelta;
    private long lastModified;
    private final int[] offsets;
    private List sectorFree;
    private final int[] chunkTimestamps;
    private RandomAccessFile dataFile;
    private final File fileName;

    public static void close() {
        emptySector = new byte[4096];
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public RegionFile(File file) {
        void a;
        RegionFile a2;
        RegionFile regionFile = a2;
        RegionFile regionFile2 = a2;
        regionFile2.offsets = new int[1024];
        regionFile2.chunkTimestamps = new int[1024];
        regionFile.fileName = a;
        regionFile.sizeDelta = 0;
        try {
            int a3;
            int a4;
            int a5;
            if (a.exists()) {
                a2.lastModified = a.lastModified();
            }
            a2.dataFile = new RandomAccessFile((File)a, "rw");
            if (a2.dataFile.length() < 4096L) {
                int n = a5 = 0;
                while (n < 1024) {
                    a2.dataFile.writeInt(0);
                    n = ++a5;
                }
                int n2 = a5 = 0;
                while (n2 < 1024) {
                    a2.dataFile.writeInt(0);
                    n2 = ++a5;
                }
                a2.sizeDelta += 8192;
            }
            if ((a2.dataFile.length() & 0xFFFL) != 0L) {
                int n = a5 = 0;
                while ((long)n < (a2.dataFile.length() & 0xFFFL)) {
                    a2.dataFile.write(0);
                    n = ++a5;
                }
            }
            a5 = (int)a2.dataFile.length() / 4096;
            a2.sectorFree = Lists.newArrayListWithCapacity((int)a5);
            int n = a4 = 0;
            while (n < a5) {
                a2.sectorFree.add(true);
                n = ++a4;
            }
            a2.sectorFree.set(0, false);
            a2.sectorFree.set(1, false);
            a2.dataFile.seek(0L);
            a4 = 0;
            int n3 = a4;
            while (n3 < 1024) {
                RegionFile regionFile3 = a2;
                regionFile3.offsets[a4] = a3 = regionFile3.dataFile.readInt();
                if (a3 != 0) {
                    if ((a3 >> 8) + (a3 & 0xFF) <= a2.sectorFree.size()) {
                        int a6;
                        int n4 = a6 = 0;
                        while (n4 < (a3 & 0xFF)) {
                            int n5 = (a3 >> 8) + a6;
                            a2.sectorFree.set(n5, false);
                            n4 = ++a6;
                        }
                    }
                }
                n3 = ++a4;
            }
            a4 = 0;
            while (a4 < 1024) {
                RegionFile regionFile4 = a2;
                a3 = regionFile4.dataFile.readInt();
                regionFile4.chunkTimestamps[a4++] = a3;
            }
            return;
        }
        catch (IOException a7) {
            a7.printStackTrace();
        }
    }

    private int getOffset(int a, int a2) {
        RegionFile a3;
        return a3.offsets[a + a2 * 32];
    }

    private void setOffset(int a, int a2, int a3) throws IOException {
        RegionFile a4;
        RegionFile regionFile = a4;
        regionFile.chunkTimestamps[a + a2 * 32] = a3;
        regionFile.dataFile.seek(4096 + (a + a2 * 32) * 4);
        regionFile.dataFile.writeInt(a3);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public synchronized void write(int a, int a2, byte[] a3, int a4) {
        try {
            RegionFile regionFile;
            RegionFile a5;
            int a6 = a5.getOffset(a, a2);
            int a7 = a6 >> 8;
            int a8 = a6 & 0xFF;
            int a9 = (a4 + 5) / 4096 + 1;
            if (a9 >= 256) {
                return;
            }
            if (a7 != 0 && a8 == a9) {
                RegionFile regionFile2 = a5;
                regionFile = regionFile2;
                regionFile2.write(a7, a3, a4);
            } else {
                int n;
                int a10;
                int a11;
                block18: {
                    int n2 = a11 = 0;
                    while (n2 < a8) {
                        int n3 = a7 + a11;
                        a5.sectorFree.set(n3, true);
                        n2 = ++a11;
                    }
                    a11 = a5.sectorFree.indexOf(true);
                    int a12 = 0;
                    if (a11 != -1) {
                        int n4 = a10 = a11;
                        while (n4 < a5.sectorFree.size()) {
                            int n5;
                            if (a12 != 0) {
                                n5 = ((Boolean)a5.sectorFree.get(a10)).booleanValue() ? ++a12 : (a12 = 0);
                            } else {
                                if (((Boolean)a5.sectorFree.get(a10)).booleanValue()) {
                                    a11 = a10;
                                    a12 = 1;
                                }
                                n5 = a12;
                            }
                            if (n5 >= a9) {
                                n = a12;
                                break block18;
                            }
                            n4 = ++a10;
                        }
                    }
                    n = a12;
                }
                if (n >= a9) {
                    a7 = a11;
                    a5.setChunkTimestamp(a, a2, a11 << 8 | a9);
                    int n6 = a10 = 0;
                    while (n6 < a9) {
                        int n7 = a7 + a10;
                        a5.sectorFree.set(n7, false);
                        n6 = ++a10;
                    }
                    RegionFile regionFile3 = a5;
                    regionFile = regionFile3;
                    regionFile3.write(a7, a3, a4);
                } else {
                    RegionFile regionFile4 = a5;
                    regionFile4.dataFile.seek(regionFile4.dataFile.length());
                    a7 = regionFile4.sectorFree.size();
                    int n8 = a10 = 0;
                    while (n8 < a9) {
                        RegionFile regionFile5 = a5;
                        regionFile5.dataFile.write(emptySector);
                        regionFile5.sectorFree.add(false);
                        n8 = ++a10;
                    }
                    regionFile = a5;
                    RegionFile regionFile6 = a5;
                    a5.sizeDelta += 4096 * a9;
                    regionFile6.write(a7, a3, a4);
                    regionFile6.setChunkTimestamp(a, a2, a7 << 8 | a9);
                }
            }
            regionFile.setOffset(a, a2, (int)(MinecraftServer.az() / 1000L));
            return;
        }
        catch (IOException a13) {
            a13.printStackTrace();
            return;
        }
    }

    public synchronized DataInputStream getChunkDataInputStream(int a, int a2) {
        int a3;
        RegionFile a4;
        block9: {
            if (a4.isChunkSaved(a, a2)) {
                return null;
            }
            try {
                a3 = a4.getOffset(a, a2);
                if (a3 != 0) break block9;
                return null;
            }
            catch (IOException a5) {
                return null;
            }
        }
        int a6 = a3 >> 8;
        int a7 = a3 & 0xFF;
        if (a6 + a7 > a4.sectorFree.size()) {
            return null;
        }
        RegionFile regionFile = a4;
        regionFile.dataFile.seek(a6 * 4096);
        int a8 = regionFile.dataFile.readInt();
        if (a8 > 4096 * a7) {
            return null;
        }
        if (a8 <= 0) {
            return null;
        }
        byte a9 = a4.dataFile.readByte();
        if (a9 == 1) {
            byte[] a10 = new byte[a8 - 1];
            a4.dataFile.read(a10);
            return new DataInputStream(new BufferedInputStream(new GZIPInputStream(new ByteArrayInputStream(a10))));
        }
        if (a9 == 2) {
            byte[] a11 = new byte[a8 - 1];
            a4.dataFile.read(a11);
            return new DataInputStream(new BufferedInputStream(new InflaterInputStream(new ByteArrayInputStream(a11))));
        }
        return null;
    }

    private void write(int a, byte[] a2, int a3) throws IOException {
        RegionFile a4;
        RegionFile regionFile = a4;
        regionFile.dataFile.seek(a * 4096);
        regionFile.dataFile.writeInt(a3 + 1);
        regionFile.dataFile.writeByte(2);
        regionFile.dataFile.write(a2, 0, a3);
    }

    public boolean outOfBounds(int a, int a2) {
        RegionFile a3;
        if (a3.getOffset(a, a2) != 0) {
            return true;
        }
        return false;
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

    public DataOutputStream getChunkDataOutputStream(int a, int a2) {
        RegionFile a3;
        if (a3.isChunkSaved(a, a2)) {
            return null;
        }
        return new DataOutputStream(new DeflaterOutputStream(new RegionFile$ChunkBuffer(a3, a, a2)));
    }

    private boolean isChunkSaved(int a, int a2) {
        block3: {
            block2: {
                if (a < 0) break block2;
                if (a >= 32 || a2 < 0) break block2;
                if (a2 < 32) break block3;
            }
            return true;
        }
        return false;
    }

    private void setChunkTimestamp(int a, int a2, int a3) throws IOException {
        RegionFile a4;
        RegionFile regionFile = a4;
        regionFile.offsets[a + a2 * 32] = a3;
        regionFile.dataFile.seek((a + a2 * 32) * 4);
        regionFile.dataFile.writeInt(a3);
    }
}

