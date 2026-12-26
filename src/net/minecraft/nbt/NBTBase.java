/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.nbt;

import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import net.minecraft.nbt.NBTSizeTracker;
import net.minecraft.nbt.NBTTagByte;
import net.minecraft.nbt.NBTTagByteArray;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagDouble;
import net.minecraft.nbt.NBTTagEnd;
import net.minecraft.nbt.NBTTagFloat;
import net.minecraft.nbt.NBTTagInt;
import net.minecraft.nbt.NBTTagIntArray;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagLong;
import net.minecraft.nbt.NBTTagShort;
import net.minecraft.nbt.NBTTagString;

public abstract class NBTBase {
    public static final String[] NBT_TYPES;

    public String getString() {
        NBTBase a;
        return a.toString();
    }

    public abstract byte getId();

    public abstract NBTBase copy();

    public abstract void write(DataOutput var1) throws IOException;

    public abstract void read(DataInput var1, int var2, NBTSizeTracker var3) throws IOException;

    public NBTBase() {
        NBTBase a;
    }

    public int hashCode() {
        NBTBase a;
        return a.getId();
    }

    public boolean equals(Object a) {
        NBTBase a2;
        if (!(a instanceof NBTBase)) {
            return false;
        }
        NBTBase a3 = (NBTBase)a;
        if (a2.getId() == a3.getId()) {
            return true;
        }
        return false;
    }

    public static NBTBase createNewByType(byte a) {
        switch (a) {
            case 0: {
                return new NBTTagEnd();
            }
            case 1: {
                return new NBTTagByte();
            }
            case 2: {
                return new NBTTagShort();
            }
            case 3: {
                return new NBTTagInt();
            }
            case 4: {
                return new NBTTagLong();
            }
            case 5: {
                return new NBTTagFloat();
            }
            case 6: {
                return new NBTTagDouble();
            }
            case 7: {
                return new NBTTagByteArray();
            }
            case 8: {
                return new NBTTagString();
            }
            case 9: {
                return new NBTTagList();
            }
            case 10: {
                return new NBTTagCompound();
            }
            case 11: {
                return new NBTTagIntArray();
            }
        }
        return null;
    }

    public boolean hasNoTags() {
        return false;
    }

    public abstract String toString();

    static {
        String[] stringArray = new String[12];
        stringArray[0] = "END";
        stringArray[1] = "BYTE";
        stringArray[2] = "SHORT";
        stringArray[3] = "INT";
        stringArray[4] = "LONG";
        stringArray[5] = "FLOAT";
        stringArray[6] = "DOUBLE";
        stringArray[7] = "BYTE[]";
        stringArray[8] = "STRING";
        stringArray[9] = "LIST";
        stringArray[10] = "COMPOUND";
        stringArray[11] = "INT[]";
        NBT_TYPES = stringArray;
    }
}

