/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.nbt;

import net.minecraft.nbt.NBTBase;
import net.minecraft.world.MinecraftException;

public abstract class JsonToNBT$Any {
    public String json;

    public JsonToNBT$Any() {
        JsonToNBT$Any a;
    }

    public abstract NBTBase parse() throws MinecraftException;
}

