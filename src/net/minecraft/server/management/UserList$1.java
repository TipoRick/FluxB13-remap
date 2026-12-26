/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.server.management;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Map;
import net.minecraft.client.audio.SoundList;

public final class UserList$1
implements ParameterizedType {
    @Override
    public Type[] getActualTypeArguments() {
        Type[] typeArray = new Type[2];
        typeArray[0] = String.class;
        typeArray[1] = SoundList.class;
        return typeArray;
    }

    public UserList$1() {
        UserList$1 a;
    }

    @Override
    public Type getOwnerType() {
        return null;
    }

    @Override
    public Type getRawType() {
        return Map.class;
    }
}

