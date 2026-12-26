/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world;

import java.util.Iterator;
import java.util.Set;
import java.util.TreeMap;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.GameRules$Value;
import net.minecraft.world.GameRules$ValueType;

public class GameRules {
    private TreeMap theGameRules;

    public boolean getBoolean(String a) {
        GameRules a2;
        GameRules$Value a3 = (GameRules$Value)a2.theGameRules.get(a);
        if (a3 != null) {
            return a3.getBoolean();
        }
        return false;
    }

    public static String getString(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = 5 << 4 ^ 1;
        int cfr_ignored_0 = (3 ^ 5) << 4 ^ 2 << 1;
        int n4 = n2;
        int n5 = 4 << 4;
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

    public NBTTagCompound writeToNBT() {
        GameRules a;
        Iterator iterator;
        NBTTagCompound a2 = new NBTTagCompound();
        Iterator iterator2 = iterator = a.theGameRules.keySet().iterator();
        while (iterator2.hasNext()) {
            Object a3 = iterator.next();
            GameRules$Value a4 = (GameRules$Value)a.theGameRules.get(a3);
            a2.setString((String)a3, a4.getString());
            iterator2 = iterator;
        }
        return a2;
    }

    public boolean hasRule(String a) {
        GameRules a2;
        return a2.theGameRules.containsKey(a);
    }

    /*
     * WARNING - void declaration
     */
    public void readFromNBT(NBTTagCompound a) {
        Iterator iterator;
        Iterator iterator2 = iterator = a.getKeySet().iterator();
        while (iterator2.hasNext()) {
            void a2;
            GameRules a3;
            String a4 = (String)iterator.next();
            String string = a.getString(a4);
            iterator2 = iterator;
            a3.setOrCreateGameRule(a4, (String)a2);
        }
    }

    public void addGameRule(String a, String a2, GameRules$ValueType a3) {
        GameRules a4;
        a4.theGameRules.put(a, new GameRules$Value(a2, a3));
    }

    public int getInt(String a) {
        GameRules a2;
        GameRules$Value a3 = (GameRules$Value)a2.theGameRules.get(a);
        if (a3 != null) {
            return a3.getInt();
        }
        return 0;
    }

    public String method3221(String a) {
        GameRules a2;
        GameRules$Value a3 = (GameRules$Value)a2.theGameRules.get(a);
        if (a3 != null) {
            return a3.getString();
        }
        return "";
    }

    public String[] getRules() {
        GameRules a;
        Set set = a.theGameRules.keySet();
        return set.toArray(new String[set.size()]);
    }

    public GameRules() {
        GameRules a;
        GameRules gameRules = a;
        GameRules gameRules2 = a;
        GameRules gameRules3 = a;
        GameRules gameRules4 = a;
        GameRules gameRules5 = a;
        GameRules gameRules6 = a;
        GameRules gameRules7 = a;
        GameRules gameRules8 = a;
        GameRules gameRules9 = a;
        gameRules8.theGameRules = new TreeMap();
        gameRules8.addGameRule("doFireTick", "true", GameRules$ValueType.NUMERICAL_VALUE);
        gameRules7.addGameRule("mobGriefing", "true", GameRules$ValueType.NUMERICAL_VALUE);
        gameRules7.addGameRule("keepInventory", "false", GameRules$ValueType.NUMERICAL_VALUE);
        gameRules6.addGameRule("doMobSpawning", "true", GameRules$ValueType.NUMERICAL_VALUE);
        gameRules6.addGameRule("doMobLoot", "true", GameRules$ValueType.NUMERICAL_VALUE);
        gameRules5.addGameRule("doTileDrops", "true", GameRules$ValueType.NUMERICAL_VALUE);
        gameRules5.addGameRule("doEntityDrops", "true", GameRules$ValueType.NUMERICAL_VALUE);
        gameRules4.addGameRule("commandBlockOutput", "true", GameRules$ValueType.NUMERICAL_VALUE);
        gameRules4.addGameRule("naturalRegeneration", "true", GameRules$ValueType.NUMERICAL_VALUE);
        gameRules3.addGameRule("doDaylightCycle", "true", GameRules$ValueType.NUMERICAL_VALUE);
        gameRules3.addGameRule("logAdminCommands", "true", GameRules$ValueType.NUMERICAL_VALUE);
        gameRules2.addGameRule("showDeathMessages", "true", GameRules$ValueType.NUMERICAL_VALUE);
        gameRules2.addGameRule("randomTickSpeed", "3", GameRules$ValueType.ANY_VALUE);
        gameRules.addGameRule("sendCommandFeedback", "true", GameRules$ValueType.NUMERICAL_VALUE);
        gameRules.addGameRule("reducedDebugInfo", "false", GameRules$ValueType.NUMERICAL_VALUE);
    }

    public void setOrCreateGameRule(String a, String a2) {
        GameRules a3;
        GameRules$Value a4 = (GameRules$Value)a3.theGameRules.get(a);
        if (a4 != null) {
            a4.setValue(a2);
            return;
        }
        a3.addGameRule(a, a2, GameRules$ValueType.BOOLEAN_VALUE);
    }

    public boolean areSameType(String a, GameRules$ValueType a2) {
        GameRules a3;
        GameRules$Value a4 = (GameRules$Value)a3.theGameRules.get(a);
        if (a4 != null && (a4.getType() == a2 || a2 == GameRules$ValueType.BOOLEAN_VALUE)) {
            return true;
        }
        return false;
    }
}

