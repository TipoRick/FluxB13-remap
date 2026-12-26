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
import net.minecraft.nbt.NBTTagList;
import net.minecraft.world.MinecraftException;

public class JsonToNBT$List
extends JsonToNBT$Any {
    public List field_150492_b = Lists.newArrayList();

    public JsonToNBT$List(String string) {
        JsonToNBT$List a;
        a.field_150492_b = string;
    }

    @Override
    public NBTBase parse() throws MinecraftException {
        JsonToNBT$List a;
        Iterator iterator;
        NBTTagList a2 = new NBTTagList();
        Iterator iterator2 = iterator = a.field_150492_b.iterator();
        while (iterator2.hasNext()) {
            JsonToNBT$Any a3 = (JsonToNBT$Any)iterator.next();
            iterator2 = iterator;
            a2.appendTag(a3.parse());
        }
        return a2;
    }
}

