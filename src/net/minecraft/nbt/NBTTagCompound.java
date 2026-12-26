/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 */
package net.minecraft.nbt;

import com.google.common.collect.Maps;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import net.minecraft.crash.CrashReport;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTBase$NBTPrimitive;
import net.minecraft.nbt.NBTSizeTracker;
import net.minecraft.nbt.NBTTagByte;
import net.minecraft.nbt.NBTTagByteArray;
import net.minecraft.nbt.NBTTagCompound$1;
import net.minecraft.nbt.NBTTagCompound$2;
import net.minecraft.nbt.NBTTagDouble;
import net.minecraft.nbt.NBTTagFloat;
import net.minecraft.nbt.NBTTagInt;
import net.minecraft.nbt.NBTTagIntArray;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagLong;
import net.minecraft.nbt.NBTTagShort;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.util.ReportedException;

public class NBTTagCompound
extends NBTBase {
    private Map tagMap = Maps.newHashMap();

    public Set getKeySet() {
        NBTTagCompound a;
        return a.tagMap.keySet();
    }

    public byte[] getByteArray(String a) {
        NBTTagCompound a2;
        block3: {
            try {
                if (a2.hasKey(a, 7)) break block3;
                return new byte[0];
            }
            catch (ClassCastException a3) {
                throw new ReportedException(a2.createCrashReport(a, 7, a3));
            }
        }
        return ((NBTTagByteArray)a2.tagMap.get(a)).getByteArray();
    }

    public String getString(String a) {
        NBTTagCompound a2;
        block3: {
            try {
                if (a2.hasKey(a, 8)) break block3;
                return "";
            }
            catch (ClassCastException a3) {
                return "";
            }
        }
        return ((NBTBase)a2.tagMap.get(a)).getString();
    }

    public static Map access$000(NBTTagCompound a) {
        return a.tagMap;
    }

    @Override
    public byte getId() {
        return 10;
    }

    private static String readKey(DataInput a, NBTSizeTracker a2) throws IOException {
        return a.readUTF();
    }

    public byte getTagId(String a) {
        NBTTagCompound a2;
        NBTBase a3 = (NBTBase)a2.tagMap.get(a);
        if (a3 != null) {
            return a3.getId();
        }
        return 0;
    }

    public void setString(String a, String a2) {
        NBTTagCompound a3;
        a3.tagMap.put(a, new NBTTagString(a2));
    }

    public void setFloat(String a, float a2) {
        NBTTagCompound a3;
        a3.tagMap.put(a, new NBTTagFloat(a2));
    }

    public byte getByte(String a) {
        NBTTagCompound a2;
        block3: {
            try {
                if (a2.hasKey(a, 99)) break block3;
                return 0;
            }
            catch (ClassCastException a3) {
                return 0;
            }
        }
        return ((NBTBase$NBTPrimitive)a2.tagMap.get(a)).getByte();
    }

    public NBTBase getTag(String a) {
        NBTTagCompound a2;
        return (NBTBase)a2.tagMap.get(a);
    }

    public void merge(NBTTagCompound a) {
        for (String a2 : a.tagMap.keySet()) {
            NBTTagCompound a3;
            NBTBase a4 = (NBTBase)a.tagMap.get(a2);
            if (a4.getId() == 10) {
                if (a3.hasKey(a2, 10)) {
                    a3.getCompoundTag(a2).merge((NBTTagCompound)a4);
                    continue;
                }
                a3.setTag(a2, a4.copy());
                continue;
            }
            a3.setTag(a2, a4.copy());
        }
    }

    public long getLong(String a) {
        NBTTagCompound a2;
        block3: {
            try {
                if (a2.hasKey(a, 99)) break block3;
                return 0L;
            }
            catch (ClassCastException a3) {
                return 0L;
            }
        }
        return ((NBTBase$NBTPrimitive)a2.tagMap.get(a)).getLong();
    }

    public double getDouble(String a) {
        NBTTagCompound a2;
        block3: {
            try {
                if (a2.hasKey(a, 99)) break block3;
                return 0.0;
            }
            catch (ClassCastException a3) {
                return 0.0;
            }
        }
        return ((NBTBase$NBTPrimitive)a2.tagMap.get(a)).getDouble();
    }

    public void setIntArray(String a, int[] a2) {
        NBTTagCompound a3;
        a3.tagMap.put(a, new NBTTagIntArray(a2));
    }

    /*
     * WARNING - void declaration
     */
    public static NBTBase readNBT(byte a, String a2, DataInput a3, int a4, NBTSizeTracker a5) throws IOException {
        NBTBase a6 = NBTBase.createNewByType(a);
        try {
            a6.read(a3, a4, a5);
            return a6;
        }
        catch (IOException a7) {
            void a8;
            CrashReport a9 = CrashReport.makeCrashReport(a7, "Loading NBT data");
            CrashReportCategory crashReportCategory = a9.makeCategory("NBT Tag");
            void v0 = a8;
            v0.addCrashSection("Tag name", a2);
            v0.addCrashSection("Tag type", a);
            throw new ReportedException(a9);
        }
    }

    public void setByteArray(String a, byte[] a2) {
        NBTTagCompound a3;
        a3.tagMap.put(a, new NBTTagByteArray(a2));
    }

    public void setInteger(String a, int a2) {
        NBTTagCompound a3;
        a3.tagMap.put(a, new NBTTagInt(a2));
    }

    public boolean hasKey(String a) {
        NBTTagCompound a2;
        return a2.tagMap.containsKey(a);
    }

    public boolean hasKey(String a, int a2) {
        block8: {
            block7: {
                NBTTagCompound a3;
                byte a4 = a3.getTagId(a);
                if (a4 == a2) {
                    return true;
                }
                if (a2 != 99) {
                    if (a4 > 0) {
                        // empty if block
                    }
                    return false;
                }
                if (a4 == 1) break block7;
                if (a4 == 2) break block7;
                if (a4 == 3) break block7;
                if (a4 == 4) break block7;
                if (a4 == 5) break block7;
                if (a4 != 6) break block8;
            }
            return true;
        }
        return false;
    }

    private static void writeEntry(String a, NBTBase a2, DataOutput a3) throws IOException {
        NBTBase nBTBase = a2;
        a3.writeByte(nBTBase.getId());
        if (nBTBase.getId() != 0) {
            DataOutput dataOutput = a3;
            dataOutput.writeUTF(a);
            a2.write(dataOutput);
        }
    }

    public int[] getIntArray(String a) {
        NBTTagCompound a2;
        block3: {
            try {
                if (a2.hasKey(a, 11)) break block3;
                return new int[0];
            }
            catch (ClassCastException a3) {
                throw new ReportedException(a2.createCrashReport(a, 11, a3));
            }
        }
        return ((NBTTagIntArray)a2.tagMap.get(a)).getIntArray();
    }

    /*
     * WARNING - void declaration
     */
    private CrashReport createCrashReport(String a, int a2, ClassCastException a3) {
        NBTTagCompound a4;
        void a5;
        CrashReport crashReport = CrashReport.makeCrashReport(a3, "Reading NBT data");
        CrashReportCategory crashReportCategory = crashReport.makeCategoryDepth("Corrupt NBT tag", 1);
        void v1 = a5;
        a5.addCrashSectionCallable("Tag type found", new NBTTagCompound$1(a4, a));
        v1.addCrashSectionCallable("Tag type expected", new NBTTagCompound$2(a4, a2));
        v1.addCrashSection("Tag name", a);
        return crashReport;
    }

    @Override
    public boolean equals(Object a) {
        NBTTagCompound a2;
        if (super.equals(a)) {
            NBTTagCompound a3 = (NBTTagCompound)a;
            return a2.tagMap.entrySet().equals(a3.tagMap.entrySet());
        }
        return false;
    }

    public short getShort(String a) {
        NBTTagCompound a2;
        block3: {
            try {
                if (a2.hasKey(a, 99)) break block3;
                return 0;
            }
            catch (ClassCastException a3) {
                return 0;
            }
        }
        return ((NBTBase$NBTPrimitive)a2.tagMap.get(a)).getShort();
    }

    private static byte readType(DataInput a, NBTSizeTracker a2) throws IOException {
        return a.readByte();
    }

    public NBTTagList getTagList(String a, int a2) {
        NBTTagList a3;
        block5: {
            NBTTagCompound a4;
            block4: {
                try {
                    if (a4.getTagId(a) == 9) break block4;
                    return new NBTTagList();
                }
                catch (ClassCastException a5) {
                    throw new ReportedException(a4.createCrashReport(a, 9, a5));
                }
            }
            a3 = (NBTTagList)a4.tagMap.get(a);
            if (a3.getTagType() <= 0 || a3.hashCode() == a2) break block5;
            return new NBTTagList();
        }
        return a3;
    }

    @Override
    public String toString() {
        NBTTagCompound a;
        Iterator iterator;
        StringBuilder a2 = new StringBuilder("{");
        Iterator iterator2 = iterator = a.tagMap.entrySet().iterator();
        while (iterator2.hasNext()) {
            Map.Entry a3 = iterator.next();
            if (a2.length() != 1) {
                a2.append(',');
            }
            a2.append((String)a3.getKey()).append(':').append(a3.getValue());
            iterator2 = iterator;
        }
        return a2.append('}').toString();
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void read(DataInput dataInput, int n, NBTSizeTracker nBTSizeTracker) throws IOException {
        void a;
        byte a2;
        NBTTagCompound a3;
        void a4;
        a4(384L);
        if (n > 512) {
            throw new RuntimeException("Tried to read NBT tag with too high complexity, depth > 512");
        }
        a3.tagMap.clear();
        while ((a2 = NBTTagCompound.readType((DataInput)a, (NBTSizeTracker)a4)) != 0) {
            void a5;
            void a6;
            String string = NBTTagCompound.readKey((DataInput)a, (NBTSizeTracker)a4);
            a4(224 + 16 * a6.length());
            NBTBase a7 = NBTTagCompound.readNBT(a2, (String)a6, (DataInput)a, (int)(a5 + true), (NBTSizeTracker)a4);
            if (a3.tagMap.put(a6, a7) == null) continue;
            a4(288L);
        }
    }

    public boolean getBoolean(String a) {
        NBTTagCompound a2;
        if (a2.getByte(a) != 0) {
            return true;
        }
        return false;
    }

    public void setShort(String a, short a2) {
        NBTTagCompound a3;
        a3.tagMap.put(a, new NBTTagShort(a2));
    }

    public void setByte(String a, byte a2) {
        NBTTagCompound a3;
        a3.tagMap.put(a, new NBTTagByte(a2));
    }

    public float getFloat(String a) {
        NBTTagCompound a2;
        block3: {
            try {
                if (a2.hasKey(a, 99)) break block3;
                return 0.0f;
            }
            catch (ClassCastException a3) {
                return 0.0f;
            }
        }
        return ((NBTBase$NBTPrimitive)a2.tagMap.get(a)).getFloat();
    }

    @Override
    public NBTBase copy() {
        NBTTagCompound a;
        Iterator iterator;
        NBTTagCompound a2 = new NBTTagCompound();
        Iterator iterator2 = iterator = a.tagMap.keySet().iterator();
        while (iterator2.hasNext()) {
            String a3;
            String string = a3 = (String)iterator.next();
            a2.setTag(string, ((NBTBase)a.tagMap.get(string)).copy());
            iterator2 = iterator;
        }
        return a2;
    }

    public NBTTagCompound getCompoundTag(String a) {
        NBTTagCompound a2;
        block3: {
            try {
                if (a2.hasKey(a, 10)) break block3;
                return new NBTTagCompound();
            }
            catch (ClassCastException a3) {
                throw new ReportedException(a2.createCrashReport(a, 10, a3));
            }
        }
        return (NBTTagCompound)a2.tagMap.get(a);
    }

    public void setBoolean(String a, boolean a2) {
        NBTTagCompound a3;
        a3.setByte(a, (byte)(a2 ? 1 : 0));
    }

    public int getInteger(String a) {
        NBTTagCompound a2;
        block3: {
            try {
                if (a2.hasKey(a, 99)) break block3;
                return 0;
            }
            catch (ClassCastException a3) {
                return 0;
            }
        }
        return ((NBTBase$NBTPrimitive)a2.tagMap.get(a)).getInt();
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void write(DataOutput a) throws IOException {
        NBTTagCompound a2;
        Iterator iterator;
        Iterator iterator2 = iterator = a2.tagMap.keySet().iterator();
        while (iterator2.hasNext()) {
            void a3;
            String a4 = (String)iterator.next();
            NBTBase nBTBase = (NBTBase)a2.tagMap.get(a4);
            iterator2 = iterator;
            NBTTagCompound.writeEntry(a4, (NBTBase)a3, a);
        }
        a.writeByte(0);
    }

    @Override
    public int hashCode() {
        NBTTagCompound a;
        return super.hashCode() ^ a.tagMap.hashCode();
    }

    public void setDouble(String a, double a2) {
        NBTTagCompound a3;
        a3.tagMap.put(a, new NBTTagDouble(a2));
    }

    public void setLong(String a, long a2) {
        NBTTagCompound a3;
        a3.tagMap.put(a, new NBTTagLong(a2));
    }

    @Override
    public boolean hasNoTags() {
        NBTTagCompound a;
        return a.tagMap.isEmpty();
    }

    public void setTag(String a, NBTBase a2) {
        NBTTagCompound a3;
        a3.tagMap.put(a, a2);
    }

    public void removeTag(String a) {
        NBTTagCompound a2;
        a2.tagMap.remove(a);
    }

    public NBTTagCompound() {
        NBTTagCompound a;
    }
}

