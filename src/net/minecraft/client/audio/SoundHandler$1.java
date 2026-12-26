/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.audio;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.List;
import net.minecraft.server.management.UserListEntry;

public final class SoundHandler$1
implements ParameterizedType {
    @Override
    public Type getRawType() {
        return List.class;
    }

    public SoundHandler$1() {
        SoundHandler$1 a;
    }

    @Override
    public Type[] getActualTypeArguments() {
        Type[] typeArray = new Type[1];
        typeArray[0] = UserListEntry.class;
        return typeArray;
    }

    @Override
    public Type getOwnerType() {
        return null;
    }
}

