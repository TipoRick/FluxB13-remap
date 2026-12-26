/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 *  org.apache.commons.lang3.ObjectUtils
 */
package net.minecraft.entity;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import net.minecraft.crash.CrashReport;
import net.minecraft.entity.DataWatcher$WatchableObject;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import net.minecraft.network.PacketBuffer;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ReportedException;
import net.minecraft.util.Rotations;
import org.apache.commons.lang3.ObjectUtils;

public class DataWatcher {
    private boolean isBlank;
    private final Entity owner;
    private ReadWriteLock lock;
    private boolean objectChanged;
    private static final Map dataTypes;
    private final Map watchedObjects;

    public void addObjectByDataType(int a, int a2) {
        DataWatcher a3;
        DataWatcher$WatchableObject a4 = new DataWatcher$WatchableObject(a2, a, null);
        DataWatcher dataWatcher = a3;
        dataWatcher.lock.writeLock().lock();
        dataWatcher.watchedObjects.put(a, a4);
        a3.lock.writeLock().unlock();
        a3.objectChanged = false;
    }

    public void setObjectWatched(int a) {
        DataWatcher a2;
        DataWatcher$WatchableObject.access$002(a2.getWatchedObject(a), true);
        a2.isBlank = true;
    }

    public ItemStack getWatchableObjectItemStack(int a) {
        DataWatcher a2;
        return (ItemStack)a2.getWatchedObject(a).getObject();
    }

    public byte getWatchableObjectByte(int a) {
        DataWatcher a2;
        return (Byte)a2.getWatchedObject(a).getObject();
    }

    public void addObject(int a, Object a2) {
        DataWatcher a3;
        DataWatcher$WatchableObject a4 = a3.getWatchedObject(a);
        if (ObjectUtils.notEqual((Object)a2, (Object)a4.getObject())) {
            DataWatcher$WatchableObject dataWatcher$WatchableObject = a4;
            dataWatcher$WatchableObject.setObject(a2);
            a3.owner.setFire(a);
            dataWatcher$WatchableObject.setWatched(true);
            a3.isBlank = true;
        }
    }

    public boolean hasObjectChanged() {
        DataWatcher a;
        return a.isBlank;
    }

    public static List readWatchedListFromPacketBuffer(PacketBuffer a) throws IOException {
        byte a2;
        ArrayList a3 = null;
        byte by = a2 = a.readByte();
        while (true) {
            ArrayList arrayList;
            if (by == 127) break;
            if (a3 == null) {
                a3 = Lists.newArrayList();
            }
            int a4 = (a2 & 0xE0) >> 5;
            int a5 = a2 & 0x1F;
            DataWatcher$WatchableObject a6 = null;
            switch (a4) {
                case 0: {
                    a6 = new DataWatcher$WatchableObject(a4, a5, a.readByte());
                    arrayList = a3;
                    break;
                }
                case 1: {
                    a6 = new DataWatcher$WatchableObject(a4, a5, a.readShort());
                    arrayList = a3;
                    break;
                }
                case 2: {
                    a6 = new DataWatcher$WatchableObject(a4, a5, a.readInt());
                    arrayList = a3;
                    break;
                }
                case 3: {
                    a6 = new DataWatcher$WatchableObject(a4, a5, Float.valueOf(a.readFloat()));
                    arrayList = a3;
                    break;
                }
                case 4: {
                    a6 = new DataWatcher$WatchableObject(a4, a5, a.readStringFromBuffer(Short.MAX_VALUE));
                    arrayList = a3;
                    break;
                }
                case 5: {
                    a6 = new DataWatcher$WatchableObject(a4, a5, a.readItemStackFromBuffer());
                    arrayList = a3;
                    break;
                }
                case 6: {
                    PacketBuffer packetBuffer = a;
                    while (false) {
                    }
                    int a7 = packetBuffer.readInt();
                    int a8 = packetBuffer.readInt();
                    int a9 = packetBuffer.readInt();
                    a6 = new DataWatcher$WatchableObject(a4, a5, new BlockPos(a7, a8, a9));
                    arrayList = a3;
                    break;
                }
                case 7: {
                    PacketBuffer packetBuffer = a;
                    float a10 = packetBuffer.readFloat();
                    float a11 = packetBuffer.readFloat();
                    float a12 = packetBuffer.readFloat();
                    a6 = new DataWatcher$WatchableObject(a4, a5, new Rotations(a10, a11, a12));
                }
                default: {
                    arrayList = a3;
                }
            }
            arrayList.add(a6);
            a2 = a.readByte();
            by = a2;
        }
        return a3;
    }

    public DataWatcher(Entity entity) {
        DataWatcher a;
        DataWatcher dataWatcher = a;
        a.objectChanged = true;
        dataWatcher.watchedObjects = Maps.newHashMap();
        DataWatcher dataWatcher2 = a;
        dataWatcher.lock = new ReentrantReadWriteLock();
        dataWatcher.owner = entity;
    }

    public List getChanged() {
        Iterator iterator;
        DataWatcher a;
        ArrayList a2 = null;
        DataWatcher dataWatcher = a;
        dataWatcher.lock.readLock().lock();
        Iterator iterator2 = iterator = dataWatcher.watchedObjects.values().iterator();
        while (iterator2.hasNext()) {
            DataWatcher$WatchableObject a3 = (DataWatcher$WatchableObject)iterator.next();
            if (a2 == null) {
                a2 = Lists.newArrayList();
            }
            a2.add(a3);
            iterator2 = iterator;
        }
        a.lock.readLock().unlock();
        return a2;
    }

    public boolean getIsBlank() {
        DataWatcher a;
        return a.objectChanged;
    }

    public static void func_111144_e() {
        dataTypes = Maps.newHashMap();
        dataTypes.put(Byte.class, 0);
        dataTypes.put(Short.class, 1);
        dataTypes.put(Integer.class, 2);
        dataTypes.put(Float.class, 3);
        dataTypes.put(String.class, 4);
        dataTypes.put(ItemStack.class, 5);
        dataTypes.put(BlockPos.class, 6);
        dataTypes.put(Rotations.class, 7);
    }

    public List getAllWatched() {
        DataWatcher a;
        ArrayList a2 = null;
        if (a.isBlank) {
            DataWatcher dataWatcher = a;
            dataWatcher.lock.readLock().lock();
            for (DataWatcher$WatchableObject a3 : dataWatcher.watchedObjects.values()) {
                if (!a3.isWatched()) continue;
                a3.setWatched(false);
                if (a2 == null) {
                    a2 = Lists.newArrayList();
                }
                a2.add(a3);
            }
            a.lock.readLock().unlock();
        }
        a.isBlank = false;
        return a2;
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     */
    private static void writeWatchableObjectToPacketBuffer(PacketBuffer packetBuffer, DataWatcher$WatchableObject dataWatcher$WatchableObject) throws IOException {
        void a;
        void v0 = a;
        packetBuffer.writeByte((dataWatcher$WatchableObject.getObjectType() << 5 | v0.getDataValueId() & 0x1F) & 0xFF);
        switch (v0.getObjectType()) {
            case 0: {
                PacketBuffer a2;
                a2.writeByte(((Byte)a.getObject()).byteValue());
                return;
            }
            case 1: {
                PacketBuffer a2;
                a2.writeShort(((Short)a.getObject()).shortValue());
                return;
            }
            case 2: {
                PacketBuffer a2;
                a2.writeInt((Integer)a.getObject());
                return;
            }
            case 3: {
                PacketBuffer a2;
                a2.writeFloat(((Float)a.getObject()).floatValue());
                return;
            }
            case 4: {
                PacketBuffer a2;
                a2.writeString((String)a.getObject());
                return;
            }
            case 5: {
                PacketBuffer a2;
                ItemStack a3 = (ItemStack)a.getObject();
                a2.writeItemStackToBuffer(a3);
                return;
            }
            case 6: {
                PacketBuffer a2;
                BlockPos a4 = (BlockPos)a.getObject();
                a2.writeInt(a4.getY());
                a2.writeInt(a4.getX());
                a2.writeInt(a4.getZ());
                return;
            }
            case 7: {
                PacketBuffer a2;
                Rotations a5 = (Rotations)a.getObject();
                a2.writeFloat(a5.getY());
                a2.writeFloat(a5.getZ());
                a2.writeFloat(a5.getX());
                return;
            }
        }
    }

    public float getWatchableObjectFloat(int a) {
        DataWatcher a2;
        return ((Float)a2.getWatchedObject(a).getObject()).floatValue();
    }

    public String getWatchableObjectString(int a) {
        DataWatcher a2;
        return (String)a2.getWatchedObject(a).getObject();
    }

    public void updateWatchedObjectsFromList(List list) {
        DataWatcher a;
        a.lock.writeLock().lock();
        for (DataWatcher$WatchableObject a2 : list) {
            DataWatcher$WatchableObject a3 = (DataWatcher$WatchableObject)a.watchedObjects.get(a2.getDataValueId());
            if (a3 == null) continue;
            a3.setObject(a2.getObject());
            a.owner.setFire(a2.getDataValueId());
        }
        a.lock.writeLock().unlock();
        a.isBlank = true;
    }

    public void writeTo(PacketBuffer a) throws IOException {
        Iterator iterator;
        DataWatcher a2;
        DataWatcher dataWatcher = a2;
        dataWatcher.lock.readLock().lock();
        Iterator iterator2 = iterator = dataWatcher.watchedObjects.values().iterator();
        while (iterator2.hasNext()) {
            DataWatcher$WatchableObject a3 = (DataWatcher$WatchableObject)iterator.next();
            iterator2 = iterator;
            DataWatcher.writeWatchableObjectToPacketBuffer(a, a3);
        }
        a2.lock.readLock().unlock();
        a.writeByte(127);
    }

    public static void writeWatchedListToPacketBuffer(List a, PacketBuffer a2) throws IOException {
        if (a != null) {
            Iterator iterator;
            Iterator iterator2 = iterator = a.iterator();
            while (iterator2.hasNext()) {
                DataWatcher$WatchableObject a3 = (DataWatcher$WatchableObject)iterator.next();
                iterator2 = iterator;
                DataWatcher.writeWatchableObjectToPacketBuffer(a2, a3);
            }
        }
        a2.writeByte(127);
    }

    public void updateObject(int a, Object a2) {
        DataWatcher a3;
        Integer a4 = (Integer)dataTypes.get(a2.getClass());
        if (a4 == null) {
            throw new IllegalArgumentException(new StringBuilder().insert(0, "Unknown data type: ").append(a2.getClass()).toString());
        }
        if (a > 31) {
            throw new IllegalArgumentException(new StringBuilder().insert(0, "Data value id is too big with ").append(a).append("! (Max is ").append(31).append(")").toString());
        }
        if (a3.watchedObjects.containsKey(a)) {
            throw new IllegalArgumentException(new StringBuilder().insert(0, "Duplicate id value for ").append(a).append("!").toString());
        }
        DataWatcher$WatchableObject a5 = new DataWatcher$WatchableObject(a4, a, a2);
        DataWatcher dataWatcher = a3;
        dataWatcher.lock.writeLock().lock();
        dataWatcher.watchedObjects.put(a, a5);
        a3.lock.writeLock().unlock();
        a3.objectChanged = false;
    }

    /*
     * Exception decompiling
     */
    static {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * java.lang.IllegalStateException: Invisible function parameters on a non-constructor (or reads of uninitialised local variables).
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.assignSSAIdentifiers(Op02WithProcessedDataAndRefs.java:1631)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.discoverStorageLiveness(Op02WithProcessedDataAndRefs.java:1871)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:461)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    public int getWatchableObjectInt(int a) {
        DataWatcher a2;
        return (Integer)a2.getWatchedObject(a).getObject();
    }

    public Rotations getWatchableObjectRotations(int a) {
        DataWatcher a2;
        return (Rotations)a2.getWatchedObject(a).getObject();
    }

    private DataWatcher$WatchableObject getWatchedObject(int a) {
        DataWatcher$WatchableObject a2;
        DataWatcher a3;
        a3.lock.readLock().lock();
        try {
            a2 = (DataWatcher$WatchableObject)a3.watchedObjects.get(a);
        }
        catch (Throwable a4) {
            CrashReport a5 = CrashReport.makeCrashReport(a4, "Getting synched entity data");
            a5.makeCategory("Synched entity data").addCrashSection("Data ID", a);
            throw new ReportedException(a5);
        }
        a3.lock.readLock().unlock();
        return a2;
    }

    public short getWatchableObjectShort(int a) {
        DataWatcher a2;
        return (Short)a2.getWatchedObject(a).getObject();
    }
}

