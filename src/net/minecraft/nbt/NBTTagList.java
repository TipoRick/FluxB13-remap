/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.minecraft.nbt;

import com.google.common.collect.Lists;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTSizeTracker;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagDouble;
import net.minecraft.nbt.NBTTagEnd;
import net.minecraft.nbt.NBTTagFloat;
import net.minecraft.nbt.NBTTagIntArray;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class NBTTagList
extends NBTBase {
    private static final Logger LOGGER = LogManager.getLogger();
    private List tagList = Lists.newArrayList();
    private byte tagType = 0;

    /*
     * WARNING - void declaration
     */
    @Override
    public void read(DataInput dataInput, int n, NBTSizeTracker nBTSizeTracker) throws IOException {
        int a;
        NBTTagList a2;
        void a3;
        void a4;
        a4(296L);
        if (n > 512) {
            throw new RuntimeException("Tried to read NBT tag with too high complexity, depth > 512");
        }
        void v0 = a3;
        a2.tagType = v0.readByte();
        int a5 = v0.readInt();
        if (a2.tagType == 0 && a5 > 0) {
            throw new RuntimeException("Missing type on ListTag");
        }
        a4(32L * (long)a5);
        a2.tagList = Lists.newArrayListWithCapacity((int)a5);
        int n2 = a = 0;
        while (n2 < a5) {
            void a6;
            NBTTagList nBTTagList = a2;
            NBTBase a7 = NBTBase.createNewByType(nBTTagList.tagType);
            a7.read((DataInput)a3, (int)(a6 + true), (NBTSizeTracker)a4);
            nBTTagList.tagList.add(a7);
            n2 = ++a;
        }
    }

    @Override
    public boolean equals(Object a) {
        NBTTagList a2;
        if (super.equals(a)) {
            NBTTagList a3 = (NBTTagList)a;
            if (a2.tagType == a3.tagType) {
                return a2.tagList.equals(a3.tagList);
            }
        }
        return false;
    }

    public NBTTagCompound getCompoundTagAt(int a) {
        NBTTagList a2;
        if (a >= 0 && a < a2.tagList.size()) {
            NBTBase a3 = (NBTBase)a2.tagList.get(a);
            if (a3.getId() == 10) {
                return (NBTTagCompound)a3;
            }
            return new NBTTagCompound();
        }
        return new NBTTagCompound();
    }

    public float getFloatAt(int a) {
        NBTTagList a2;
        if (a >= 0 && a < a2.tagList.size()) {
            NBTBase a3 = (NBTBase)a2.tagList.get(a);
            if (a3.getId() == 5) {
                return ((NBTTagFloat)a3).getFloat();
            }
            return 0.0f;
        }
        return 0.0f;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public NBTBase copy() {
        Iterator iterator;
        NBTTagList a;
        NBTTagList a2 = new NBTTagList();
        NBTTagList nBTTagList = a;
        new NBTTagList().tagType = nBTTagList.tagType;
        Iterator iterator2 = iterator = nBTTagList.tagList.iterator();
        while (iterator2.hasNext()) {
            void a3;
            NBTBase nBTBase = ((NBTBase)iterator.next()).copy();
            iterator2 = iterator;
            a2.tagList.add(a3);
        }
        return a2;
    }

    @Override
    public boolean hasNoTags() {
        NBTTagList a;
        return a.tagList.isEmpty();
    }

    public NBTTagList() {
        NBTTagList a;
    }

    @Override
    public void write(DataOutput a) throws IOException {
        int a2;
        DataOutput dataOutput;
        NBTTagList a3;
        if (!a3.tagList.isEmpty()) {
            a3.tagType = ((NBTBase)a3.tagList.get(0)).getId();
            dataOutput = a;
        } else {
            a3.tagType = 0;
            dataOutput = a;
        }
        dataOutput.writeByte(a3.tagType);
        a.writeInt(a3.tagList.size());
        int n = a2 = 0;
        while (n < a3.tagList.size()) {
            Object e = a3.tagList.get(a2);
            ((NBTBase)e).write(a);
            n = ++a2;
        }
    }

    public NBTBase removeTag(int a) {
        NBTTagList a2;
        return (NBTBase)a2.tagList.remove(a);
    }

    public int tagCount() {
        NBTTagList a;
        return super.hashCode() ^ a.tagList.hashCode();
    }

    @Override
    public String toString() {
        NBTTagList a;
        int a2;
        StringBuilder a3 = new StringBuilder("[");
        int n = a2 = 0;
        while (n < a.tagList.size()) {
            if (a2 != 0) {
                a3.append(',');
            }
            a3.append(a2).append(':').append(a.tagList.get(a2++));
            n = a2;
        }
        return a3.append(']').toString();
    }

    public void set(int a, NBTBase a2) {
        NBTTagList a3;
        if (a2.getId() == 0) {
            LOGGER.warn("Invalid TagEnd added to ListTag");
            return;
        }
        if (a >= 0 && a < a3.tagList.size()) {
            NBTTagList nBTTagList;
            if (a3.tagType == 0) {
                nBTTagList = a3;
                a3.tagType = a2.getId();
            } else {
                if (a3.tagType != a2.getId()) {
                    LOGGER.warn("Adding mismatching tag types to tag list");
                    return;
                }
                nBTTagList = a3;
            }
            nBTTagList.tagList.set(a, a2);
            return;
        }
        LOGGER.warn("index out of bounds to set tag in tag list");
    }

    public String getStringTagAt(int a) {
        NBTTagList a2;
        if (a >= 0 && a < a2.tagList.size()) {
            NBTBase a3 = (NBTBase)a2.tagList.get(a);
            if (a3.getId() == 8) {
                return a3.getString();
            }
            return a3.toString();
        }
        return "";
    }

    public void appendTag(NBTBase a) {
        NBTTagList nBTTagList;
        NBTTagList a2;
        if (a.getId() == 0) {
            LOGGER.warn("Invalid TagEnd added to ListTag");
            return;
        }
        if (a2.tagType == 0) {
            nBTTagList = a2;
            a2.tagType = a.getId();
        } else {
            if (a2.tagType != a.getId()) {
                LOGGER.warn("Adding mismatching tag types to tag list");
                return;
            }
            nBTTagList = a2;
        }
        nBTTagList.tagList.add(a);
    }

    public double getDoubleAt(int a) {
        NBTTagList a2;
        if (a >= 0 && a < a2.tagList.size()) {
            NBTBase a3 = (NBTBase)a2.tagList.get(a);
            if (a3.getId() == 6) {
                return ((NBTTagDouble)a3).getDouble();
            }
            return 0.0;
        }
        return 0.0;
    }

    public NBTBase get(int a) {
        NBTTagList a2;
        if (a >= 0 && a < a2.tagList.size()) {
            return (NBTBase)a2.tagList.get(a);
        }
        return new NBTTagEnd();
    }

    @Override
    public int hashCode() {
        NBTTagList a;
        return a.tagType;
    }

    public int getTagType() {
        NBTTagList a;
        return a.tagList.size();
    }

    @Override
    public byte getId() {
        return 9;
    }

    public int[] getIntArrayAt(int a) {
        NBTTagList a2;
        if (a >= 0 && a < a2.tagList.size()) {
            NBTBase a3 = (NBTBase)a2.tagList.get(a);
            if (a3.getId() == 11) {
                return ((NBTTagIntArray)a3).getIntArray();
            }
            return new int[0];
        }
        return new int[0];
    }
}

