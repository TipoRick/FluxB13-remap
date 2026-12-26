/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.settings;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.List;

public final class GameSettings$1
implements ParameterizedType {
    @Override
    public Type getRawType() {
        return List.class;
    }

    @Override
    public Type getOwnerType() {
        return null;
    }

    public GameSettings$1() {
        GameSettings$1 a;
    }

    @Override
    public Type[] getActualTypeArguments() {
        Type[] typeArray = new Type[1];
        typeArray[0] = String.class;
        return typeArray;
    }
}

