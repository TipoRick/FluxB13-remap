/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.server.management;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.List;
import net.minecraft.server.management.PlayerProfileCache$ProfileEntry;

public final class PlayerProfileCache$2
implements ParameterizedType {
    @Override
    public Type getRawType() {
        return List.class;
    }

    public PlayerProfileCache$2() {
        PlayerProfileCache$2 a;
    }

    @Override
    public Type[] getActualTypeArguments() {
        Type[] typeArray = new Type[1];
        typeArray[0] = PlayerProfileCache.ProfileEntry.class;
        return typeArray;
    }

    @Override
    public Type getOwnerType() {
        return null;
    }
}

