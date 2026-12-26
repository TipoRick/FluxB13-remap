/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package net.minecraft.nbt;

import com.google.common.collect.Lists;
import java.util.Iterator;
import java.util.List;
import net.minecraft.nbt.JsonToNBT$Any;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.MinecraftException;

public class JsonToNBT$Compound
extends JsonToNBT$Any {
    public List field_150491_b = Lists.newArrayList();

    public JsonToNBT$Compound(String string) {
        JsonToNBT$Compound a;
        a.field_150491_b = string;
    }

    @Override
    public NBTBase parse() throws MinecraftException {
        JsonToNBT$Compound a;
        Iterator iterator;
        NBTTagCompound a2 = new NBTTagCompound();
        Iterator iterator2 = iterator = a.field_150491_b.iterator();
        while (iterator2.hasNext()) {
            JsonToNBT$Any a3 = (JsonToNBT$Any)iterator.next();
            iterator2 = iterator;
            a2.setTag(a3.json, a3.parse());
        }
        return a2;
    }
}

