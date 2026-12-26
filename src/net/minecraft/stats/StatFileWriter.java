/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 */
package net.minecraft.stats;

import com.google.common.collect.Maps;
import java.util.Map;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.stats.Achievement;
import net.minecraft.stats.StatBase;
import net.minecraft.util.IJsonSerializable;
import net.minecraft.util.TupleIntJsonSerializable;

public class StatFileWriter {
    public final Map statsData = Maps.newConcurrentMap();

    public void increaseStat(EntityPlayer a, StatBase a2, int a3) {
        StatFileWriter a4;
        if (!a2.isAchievement() || a4.canUnlockAchievement((Achievement)a2)) {
            StatBase statBase = a2;
            a4.unlockAchievement(a, statBase, a4.readStat(statBase) + a3);
        }
    }

    public int readStat(StatBase a) {
        StatFileWriter a2;
        TupleIntJsonSerializable a3 = (TupleIntJsonSerializable)a2.statsData.get(a);
        if (a3 == null) {
            return 0;
        }
        return a3.getIntegerValue();
    }

    public boolean hasAchievementUnlocked(Achievement a) {
        StatFileWriter a2;
        if (a2.readStat(a) > 0) {
            return true;
        }
        return false;
    }

    public boolean canUnlockAchievement(Achievement a) {
        StatFileWriter a2;
        if (a.parentAchievement == null || a2.hasAchievementUnlocked(a.parentAchievement)) {
            return true;
        }
        return false;
    }

    public IJsonSerializable func_150872_a(StatBase a, IJsonSerializable a2) {
        StatFileWriter a3;
        TupleIntJsonSerializable a4 = (TupleIntJsonSerializable)a3.statsData.get(a);
        if (a4 == null) {
            a4 = new TupleIntJsonSerializable();
            a3.statsData.put(a, a4);
        }
        a4.setJsonSerializableValue(a2);
        return a2;
    }

    public IJsonSerializable func_150870_b(StatBase a) {
        StatFileWriter a2;
        TupleIntJsonSerializable a3 = (TupleIntJsonSerializable)a2.statsData.get(a);
        if (a3 != null) {
            return a3.getJsonSerializableValue();
        }
        return null;
    }

    public int func_150874_c(Achievement a) {
        Achievement a2;
        StatFileWriter a3;
        if (a3.hasAchievementUnlocked(a)) {
            return 0;
        }
        int a4 = 0;
        Achievement achievement = a2 = a.parentAchievement;
        while (achievement != null && !a3.hasAchievementUnlocked(a2)) {
            ++a4;
            achievement = a2 = a2.parentAchievement;
        }
        return a4;
    }

    public static String method2123(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getClassName()).insert(0, stackTraceElement.getMethodName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = (3 ^ 5) << 4 ^ 3;
        int cfr_ignored_0 = (2 ^ 5) << 4 ^ (3 ^ 5) << 1;
        int n5 = 2;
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

    public StatFileWriter() {
        StatFileWriter a;
    }

    public void unlockAchievement(EntityPlayer a, StatBase a2, int a3) {
        StatFileWriter a4;
        TupleIntJsonSerializable a5 = (TupleIntJsonSerializable)a4.statsData.get(a2);
        if (a5 == null) {
            a5 = new TupleIntJsonSerializable();
            a4.statsData.put(a2, a5);
        }
        a5.setIntegerValue(a3);
    }
}

