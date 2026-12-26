/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package net.minecraft.client.audio;

import com.google.common.collect.Lists;
import java.util.List;
import net.minecraft.client.audio.SoundCategory;

public class SoundList {
    private SoundCategory category;
    private boolean replaceExisting;
    private final List soundList = Lists.newArrayList();

    public SoundList() {
        SoundList a;
    }

    public boolean canReplaceExisting() {
        SoundList a;
        return a.replaceExisting;
    }

    public SoundCategory getSoundCategory() {
        SoundList a;
        return a.category;
    }

    public static String method104(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getClassName()).insert(0, stackTraceElement.getMethodName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = (2 ^ 5) << 4 ^ 1 << 1;
        int n5 = (3 ^ 5) << 4 ^ (2 ^ 5);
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

    public void setReplaceExisting(boolean a) {
        a.replaceExisting = a;
    }

    public void setSoundCategory(SoundCategory a) {
        a.category = a;
    }

    public List getSoundList() {
        SoundList a;
        return a.soundList;
    }
}

