/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 */
package net.minecraft.world.storage;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.minecraft.nbt.CompressedStreamTools;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagShort;
import net.minecraft.world.WorldSavedData;
import net.minecraft.world.storage.ISaveHandler;

public class MapStorage {
    private ISaveHandler saveHandler;
    public Map loadedDataMap = Maps.newHashMap();
    private List loadedDataList = Lists.newArrayList();
    private Map idCounts = Maps.newHashMap();

    public MapStorage(ISaveHandler iSaveHandler) {
        MapStorage a;
        a.saveHandler = iSaveHandler;
        a.saveAllData();
    }

    private void saveData(WorldSavedData a) {
        MapStorage a2;
        if (a2.saveHandler != null) {
            try {
                File a3 = a2.saveHandler.getMapFileFromName(a.mapName);
                if (a3 != null) {
                    NBTTagCompound a4 = new NBTTagCompound();
                    a.readFromNBT(a4);
                    NBTTagCompound nBTTagCompound = new NBTTagCompound();
                    nBTTagCompound.setTag("data", a4);
                    FileOutputStream a5 = new FileOutputStream(a3);
                    CompressedStreamTools.writeCompressed(nBTTagCompound, a5);
                    a5.close();
                    return;
                }
            }
            catch (Exception a6) {
                a6.printStackTrace();
            }
        }
    }

    private void saveAllData() {
        MapStorage a;
        block5: {
            MapStorage mapStorage = a;
            mapStorage.idCounts.clear();
            if (mapStorage.saveHandler != null) break block5;
            return;
        }
        try {
            File a2 = a.saveHandler.getMapFileFromName("idcounts");
            if (a2 != null && a2.exists()) {
                DataInputStream dataInputStream = new DataInputStream(new FileInputStream(a2));
                NBTTagCompound a3 = CompressedStreamTools.read(dataInputStream);
                dataInputStream.close();
                for (String a4 : a3.getKeySet()) {
                    NBTBase a5 = a3.getTag(a4);
                    if (!(a5 instanceof NBTTagShort)) continue;
                    short a6 = ((NBTTagShort)a5).getShort();
                    a.idCounts.put(a4, a6);
                }
            }
        }
        catch (Exception a7) {
            a7.printStackTrace();
        }
    }

    public void loadIdCounts() {
        MapStorage a;
        int a2;
        int n = a2 = 0;
        while (n < a.loadedDataList.size()) {
            WorldSavedData a3 = (WorldSavedData)a.loadedDataList.get(a2);
            if (a3.isDirty()) {
                WorldSavedData worldSavedData = a3;
                a.saveData(worldSavedData);
                worldSavedData.setDirty(false);
            }
            n = ++a2;
        }
    }

    public static String method2389(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getMethodName()).insert(0, stackTraceElement.getClassName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = (2 ^ 5) << 4 ^ (2 ^ 5);
        int cfr_ignored_0 = (3 ^ 5) << 4 ^ 2 << 1;
        int n5 = (3 ^ 5) << 3 ^ (2 ^ 5);
        int n6 = n = string.length() - 1;
        int n7 = n3;
        String string2 = string;
        while (n7 >= 0) {
            int n8 = n3--;
            cArray[n8] = (char)(n5 ^ (a.charAt(n8) ^ string2.charAt(n)));
            if (n3 < 0) break;
            int n9 = n3--;
            char c = cArray[n9] = (char)(n4 ^ (a.charAt(n9) ^ string2.charAt(n)));
            if (--n < 0) {
                n = n6;
            }
            n7 = n3;
        }
        return new String(cArray);
    }

    /*
     * Exception decompiling
     */
    public WorldSavedData loadData(Class a, String a) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK], 3[CATCHBLOCK]], but top level block is 2[TRYBLOCK]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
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

    /*
     * WARNING - void declaration
     */
    public int getUniqueDataId(String a) {
        MapStorage mapStorage;
        MapStorage a2;
        Short a3 = (Short)a2.idCounts.get(a);
        if (a3 == null) {
            a3 = 0;
            mapStorage = a2;
        } else {
            a3 = (short)(a3 + 1);
            mapStorage = a2;
        }
        mapStorage.idCounts.put(a, a3);
        if (a2.saveHandler == null) {
            return a3.shortValue();
        }
        try {
            File a4 = a2.saveHandler.getMapFileFromName("idcounts");
            if (a4 != null) {
                DataOutputStream a5;
                Iterator iterator;
                NBTTagCompound a6 = new NBTTagCompound();
                Iterator iterator2 = iterator = a2.idCounts.keySet().iterator();
                while (iterator2.hasNext()) {
                    void a7;
                    String a8 = (String)iterator.next();
                    short s = (Short)a2.idCounts.get(a8);
                    iterator2 = iterator;
                    a6.setShort(a8, (short)a7);
                }
                DataOutputStream dataOutputStream = a5 = new DataOutputStream(new FileOutputStream(a4));
                CompressedStreamTools.write(a6, dataOutputStream);
                dataOutputStream.close();
            }
        }
        catch (Exception a9) {
            a9.printStackTrace();
        }
        return a3.shortValue();
    }

    public void setData(String a, WorldSavedData a2) {
        MapStorage a3;
        if (a3.loadedDataMap.containsKey(a)) {
            MapStorage mapStorage = a3;
            mapStorage.loadedDataList.remove(mapStorage.loadedDataMap.remove(a));
        }
        a3.loadedDataMap.put(a, a2);
        a3.loadedDataList.add(a2);
    }
}

