/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world;

import net.minecraft.util.IChatComponent;

public interface IWorldNameable {
    public IChatComponent getDisplayName();

    public String getName();

    public boolean hasCustomName();
}

