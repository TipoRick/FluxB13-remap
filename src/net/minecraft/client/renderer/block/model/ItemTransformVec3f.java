/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.util.vector.ReadableVector3f
 *  org.lwjgl.util.vector.Vector3f
 */
package net.minecraft.client.renderer.block.model;

import org.lwjgl.util.vector.ReadableVector3f;
import org.lwjgl.util.vector.Vector3f;

public class ItemTransformVec3f {
    public final Vector3f rotation;
    public final Vector3f translation;
    public final Vector3f scale;
    public static final ItemTransformVec3f DEFAULT = new ItemTransformVec3f(new Vector3f(), new Vector3f(), new Vector3f(1.0f, 1.0f, 1.0f));

    public int hashCode() {
        ItemTransformVec3f a;
        int a2 = a.translation.hashCode();
        a2 = 31 * a2 + a.rotation.hashCode();
        a2 = 31 * a2 + a.scale.hashCode();
        return a2;
    }

    public ItemTransformVec3f(Vector3f a, Vector3f a2, Vector3f a3) {
        ItemTransformVec3f a4;
        ItemTransformVec3f itemTransformVec3f = a4;
        a4.translation = new Vector3f((ReadableVector3f)a);
        ItemTransformVec3f itemTransformVec3f2 = a4;
        itemTransformVec3f.rotation = new Vector3f((ReadableVector3f)a2);
        ItemTransformVec3f itemTransformVec3f3 = a4;
        a4.scale = new Vector3f((ReadableVector3f)a3);
    }

    public boolean equals(Object a) {
        ItemTransformVec3f a2;
        if (a2 == a) {
            return true;
        }
        if (a2.getClass() != a.getClass()) {
            return false;
        }
        ItemTransformVec3f a3 = (ItemTransformVec3f)a;
        if (!a2.translation.equals((Object)a3.translation)) {
            return false;
        }
        if (!a2.scale.equals((Object)a3.scale)) {
            return false;
        }
        return a2.rotation.equals((Object)a3.rotation);
    }
}

