/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package net.minecraft.realms;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.nbt.NBTException;
import net.minecraft.realms.RealmsLevelSummary;
import net.minecraft.util.IProgressUpdate;
import net.minecraft.world.storage.ISaveFormat;
import net.minecraft.world.storage.SaveFormatComparator;

public class RealmsAnvilLevelStorageSource {
    private ISaveFormat levelStorageSource;

    public boolean levelExists(String a) {
        RealmsAnvilLevelStorageSource a2;
        return a2.levelStorageSource.deleteWorldDirectory(a);
    }

    public boolean requiresConversion(String a) {
        RealmsAnvilLevelStorageSource a2;
        return a2.levelStorageSource.isOldMapFormat(a);
    }

    public boolean convertLevel(String a, IProgressUpdate a2) {
        RealmsAnvilLevelStorageSource a3;
        return a3.levelStorageSource.convertMapFormat(a, a2);
    }

    public String getName() {
        RealmsAnvilLevelStorageSource a;
        return a.levelStorageSource.getName();
    }

    /*
     * WARNING - void declaration
     */
    public List getLevelList() throws NBTException {
        RealmsAnvilLevelStorageSource a;
        Iterator iterator;
        ArrayList a2 = Lists.newArrayList();
        Iterator iterator2 = iterator = a.levelStorageSource.getSaveList().iterator();
        while (iterator2.hasNext()) {
            void a3;
            SaveFormatComparator saveFormatComparator = (SaveFormatComparator)iterator.next();
            iterator2 = iterator;
            a2.add(new RealmsLevelSummary((SaveFormatComparator)a3));
        }
        return a2;
    }

    public void renameLevel(String a, String a2) {
        RealmsAnvilLevelStorageSource a3;
        a3.levelStorageSource.renameWorld(a, a2);
    }

    public RealmsAnvilLevelStorageSource(ISaveFormat iSaveFormat) {
        RealmsAnvilLevelStorageSource a;
        a.levelStorageSource = iSaveFormat;
    }

    public boolean isNewLevelIdAcceptable(String a) {
        RealmsAnvilLevelStorageSource a2;
        return a2.levelStorageSource.canLoadWorld(a);
    }

    public void clearAll() {
        RealmsAnvilLevelStorageSource a;
        a.levelStorageSource.flushCache();
    }

    public boolean deleteLevel(String a) {
        RealmsAnvilLevelStorageSource a2;
        return a2.levelStorageSource.func_154334_a(a);
    }

    public boolean isConvertible(String a) {
        RealmsAnvilLevelStorageSource a2;
        return a2.levelStorageSource.func_154335_d(a);
    }

    public static String method54(String string) {
        String a;
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = 5 << 3 ^ (3 ^ 5);
        int cfr_ignored_0 = (3 ^ 5) << 4 ^ (2 << 2 ^ 3);
        int n4 = n2;
        int n5 = 4;
        while (n4 >= 0) {
            int n6 = n2--;
            cArray[n6] = (char)(a.charAt(n6) ^ n5);
            if (n2 < 0) break;
            int n7 = n2--;
            cArray[n7] = (char)(a.charAt(n7) ^ n3);
            n4 = n2;
        }
        return new String(cArray);
    }
}

