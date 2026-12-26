/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.nbt;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.DataOutput;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import net.minecraft.crash.CrashReport;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTSizeTracker;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagEnd;
import net.minecraft.util.ReportedException;

public class CompressedStreamTools {
    public static NBTTagCompound readCompressed(InputStream a) throws IOException {
        try (DataInputStream a2 = new DataInputStream(new BufferedInputStream(new GZIPInputStream(a)));){
            NBTTagCompound a3 = CompressedStreamTools.read(a2, NBTSizeTracker.INFINITE);
            return a3;
        }
    }

    public static void safeWrite(NBTTagCompound a, File a2) throws IOException {
        try (DataOutputStream a3 = new DataOutputStream(new FileOutputStream(a2));){
            CompressedStreamTools.write(a, a3);
            return;
        }
    }

    public static NBTTagCompound read(File a) throws IOException {
        if (!a.exists()) {
            return null;
        }
        try (DataInputStream a2 = new DataInputStream(new FileInputStream(a));){
            NBTTagCompound a3 = CompressedStreamTools.read(a2, NBTSizeTracker.INFINITE);
            return a3;
        }
    }

    public static NBTTagCompound read(DataInputStream a) throws IOException {
        return CompressedStreamTools.read(a, NBTSizeTracker.INFINITE);
    }

    public static NBTTagCompound read(DataInput a, NBTSizeTracker a2) throws IOException {
        NBTBase a3 = CompressedStreamTools.func_152455_a(a, 0, a2);
        if (a3 instanceof NBTTagCompound) {
            return (NBTTagCompound)a3;
        }
        throw new IOException("Root tag must be a named compound tag");
    }

    public static String method2741(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getMethodName()).insert(0, stackTraceElement.getClassName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = (2 ^ 5) << 3 ^ 1;
        int cfr_ignored_0 = 1 << 3 ^ (2 ^ 5);
        int n5 = 4 << 4 ^ 3;
        int n6 = n = string.length() - 1;
        int n7 = n3;
        String string2 = string;
        while (n7 >= 0) {
            int n8 = n3--;
            cArray[n8] = (char)(n5 ^ (a.charAt(n8) ^ string2.charAt(n)));
            if (n3 < 0) break;
            int n9 = n3--;
            char c = cArray[n9] = (char)(n4 ^ (a.charAt(n9) ^ string2.charAt(n)));
            if (--n < 0) {
                n = n6;
            }
            n7 = n3;
        }
        return new String(cArray);
    }

    public static void write(NBTTagCompound a, DataOutput a2) throws IOException {
        CompressedStreamTools.writeTag(a, a2);
    }

    public static void write(NBTTagCompound a, File a2) throws IOException {
        File a3 = new File(new StringBuilder().insert(0, a2.getAbsolutePath()).append("_tmp").toString());
        if (a3.exists()) {
            a3.delete();
        }
        CompressedStreamTools.safeWrite(a, a3);
        if (a2.exists()) {
            a2.delete();
        }
        if (a2.exists()) {
            throw new IOException(new StringBuilder().insert(0, "Failed to delete ").append(a2).toString());
        }
        a3.renameTo(a2);
    }

    /*
     * WARNING - void declaration
     */
    private static NBTBase func_152455_a(DataInput a, int a2, NBTSizeTracker a3) throws IOException {
        byte a4 = a.readByte();
        if (a4 == 0) {
            return new NBTTagEnd();
        }
        a.readUTF();
        NBTBase nBTBase = NBTBase.createNewByType(a4);
        try {
            void a5;
            a5.read(a, a2, a3);
            return a5;
        }
        catch (IOException a6) {
            void a7;
            CrashReport a8 = CrashReport.makeCrashReport(a6, "Loading NBT data");
            CrashReportCategory crashReportCategory = a8.makeCategory("NBT Tag");
            void v0 = a7;
            v0.addCrashSection("Tag name", "[UNNAMED TAG]");
            v0.addCrashSection("Tag type", a4);
            throw new ReportedException(a8);
        }
    }

    private static void writeTag(NBTBase a, DataOutput a2) throws IOException {
        NBTBase nBTBase = a;
        a2.writeByte(nBTBase.getId());
        if (nBTBase.getId() != 0) {
            DataOutput dataOutput = a2;
            dataOutput.writeUTF("");
            a.write(dataOutput);
        }
    }

    public CompressedStreamTools() {
        CompressedStreamTools a;
    }

    public static void writeCompressed(NBTTagCompound a, OutputStream a2) throws IOException {
        try (DataOutputStream a3 = new DataOutputStream(new BufferedOutputStream(new GZIPOutputStream(a2)));){
            CompressedStreamTools.write(a, a3);
            return;
        }
    }
}

