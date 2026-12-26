/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity;

public class DataWatcher$WatchableObject {
    private boolean watched;
    private final int objectType;
    private Object watchedObject;
    private final int dataValueId;

    public int getDataValueId() {
        DataWatcher$WatchableObject a;
        return a.dataValueId;
    }

    public int getObjectType() {
        DataWatcher$WatchableObject a;
        return a.objectType;
    }

    /*
     * WARNING - void declaration
     */
    public DataWatcher$WatchableObject(int n, int n2, Object object) {
        void a;
        void a2;
        void a3;
        DataWatcher$WatchableObject a4;
        DataWatcher$WatchableObject dataWatcher$WatchableObject = a4;
        DataWatcher$WatchableObject dataWatcher$WatchableObject2 = a4;
        dataWatcher$WatchableObject2.dataValueId = a3;
        dataWatcher$WatchableObject2.watchedObject = a2;
        dataWatcher$WatchableObject.objectType = a;
        dataWatcher$WatchableObject.watched = true;
    }

    public Object getObject() {
        DataWatcher$WatchableObject a;
        return a.watchedObject;
    }

    public boolean isWatched() {
        DataWatcher$WatchableObject a;
        return a.watched;
    }

    public static boolean access$002(DataWatcher$WatchableObject a, boolean a2) {
        a.watched = a2;
        return a.watched;
    }

    public void setObject(Object a) {
        a.watchedObject = a;
    }

    public void setWatched(boolean a) {
        a.watched = a;
    }
}

