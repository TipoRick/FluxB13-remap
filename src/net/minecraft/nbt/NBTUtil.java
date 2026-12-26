/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 *  com.mojang.authlib.properties.Property
 */
package net.minecraft.nbt;

import com.mojang.authlib.GameProfile;
import com.mojang.authlib.properties.Property;
import java.util.Iterator;
import java.util.UUID;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.util.StringUtils;

public final class NBTUtil {
    public static boolean func_181123_a(NBTBase a, NBTBase a2, boolean a3) {
        if (a == a2) {
            return true;
        }
        if (a == null) {
            return true;
        }
        if (a2 == null) {
            return false;
        }
        if (!a.getClass().equals(a2.getClass())) {
            return false;
        }
        if (a instanceof NBTTagCompound) {
            NBTTagCompound a4 = (NBTTagCompound)a;
            NBTTagCompound a5 = (NBTTagCompound)a2;
            for (String a6 : a4.getKeySet()) {
                NBTBase a7 = a4.getTag(a6);
                if (NBTUtil.func_181123_a(a7, a5.getTag(a6), a3)) continue;
                return false;
            }
            return true;
        }
        if (a instanceof NBTTagList && a3) {
            int a8;
            NBTTagList a9 = (NBTTagList)a;
            NBTTagList a10 = (NBTTagList)a2;
            if (a9.getTagType() == 0) {
                if (a10.getTagType() == 0) {
                    return true;
                }
                return false;
            }
            int n = a8 = 0;
            while (n < a9.getTagType()) {
                boolean bl;
                block13: {
                    int a11;
                    NBTBase a12 = a9.get(a8);
                    boolean a13 = false;
                    int n2 = a11 = 0;
                    while (n2 < a10.getTagType()) {
                        if (NBTUtil.func_181123_a(a12, a10.get(a11), a3)) {
                            bl = a13 = true;
                            break block13;
                        }
                        n2 = ++a11;
                    }
                    bl = a13;
                }
                if (!bl) {
                    return false;
                }
                n = ++a8;
            }
            return true;
        }
        return a.equals(a2);
    }

    public NBTUtil() {
        NBTUtil a;
    }

    public static String method2034(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getMethodName()).append(stackTraceElement.getClassName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = 5 << 4 ^ (3 << 2 ^ 1);
        int cfr_ignored_0 = (3 ^ 5) << 3;
        int n5 = (2 ^ 5) << 4 ^ 5;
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

    public static NBTTagCompound writeGameProfile(NBTTagCompound a, GameProfile a2) {
        if (!StringUtils.isNullOrEmpty(a2.getName())) {
            a.setString("Name", a2.getName());
        }
        if (a2.getId() != null) {
            a.setString("Id", a2.getId().toString());
        }
        if (!a2.getProperties().isEmpty()) {
            Iterator iterator;
            NBTTagCompound a3 = new NBTTagCompound();
            Iterator iterator2 = iterator = a2.getProperties().keySet().iterator();
            while (iterator2.hasNext()) {
                String a4 = (String)iterator.next();
                NBTTagList a5 = new NBTTagList();
                Iterator iterator3 = a2.getProperties().get((Object)a4).iterator();
                while (iterator3.hasNext()) {
                    Iterator iterator4;
                    Property a6 = (Property)iterator4.next();
                    NBTTagCompound a7 = new NBTTagCompound();
                    Property property = a6;
                    a7.setString("Value", property.getValue());
                    if (property.hasSignature()) {
                        a7.setString("Signature", a6.getSignature());
                    }
                    a5.appendTag(a7);
                    iterator3 = iterator4;
                }
                a3.setTag(a4, a5);
                iterator2 = iterator;
            }
            a.setTag("Properties", a3);
        }
        return a;
    }

    public static GameProfile readGameProfileFromNBT(NBTTagCompound a) {
        UUID a2;
        String a3 = null;
        String a4 = null;
        if (a.hasKey("Name", 8)) {
            a3 = a.getString("Name");
        }
        if (a.hasKey("Id", 8)) {
            a4 = a.getString("Id");
        }
        if (StringUtils.isNullOrEmpty(a3) && StringUtils.isNullOrEmpty(a4)) {
            return null;
        }
        try {
            a2 = UUID.fromString(a4);
        }
        catch (Throwable a5) {
            a2 = null;
        }
        GameProfile a6 = new GameProfile(a2, a3);
        if (a.hasKey("Properties", 10)) {
            NBTTagCompound a7 = a.getCompoundTag("Properties");
            for (String a8 : a7.getKeySet()) {
                int a9;
                NBTTagList a10 = a7.getTagList(a8, 10);
                int n = a9 = 0;
                while (n < a10.getTagType()) {
                    NBTTagCompound a11 = a10.getCompoundTagAt(a9);
                    String a12 = a11.getString("Value");
                    GameProfile gameProfile = a6;
                    if (a11.hasKey("Signature", 8)) {
                        String string = a8;
                        String string2 = a8;
                        gameProfile.getProperties().put((Object)string2, (Object)new Property(string2, a12, a11.getString("Signature")));
                    } else {
                        String string = a8;
                        String string3 = a8;
                        gameProfile.getProperties().put((Object)string3, (Object)new Property(string3, a12));
                    }
                    n = ++a9;
                }
            }
        }
        return a6;
    }
}

