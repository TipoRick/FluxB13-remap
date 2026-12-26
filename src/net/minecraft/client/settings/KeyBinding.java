/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Sets
 */
package net.minecraft.client.settings;

import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.IntHashMap;

public class KeyBinding
implements Comparable {
    private int keyCodeDefault;
    private static final Set keybindSet;
    private final String keyDescription;
    public boolean pressed;
    private final String keyCategory;
    private static final List keybindArray;
    private final int keyCode;
    private int pressTime;
    private static final IntHashMap hash;

    public void onTick(int a) {
        a.pressTime = a;
    }

    public int getKeyCodeDefault() {
        KeyBinding a;
        return a.keyCode;
    }

    public static void unPressAllKeys() {
        Iterator iterator;
        Iterator iterator2 = iterator = keybindArray.iterator();
        while (iterator2.hasNext()) {
            ((KeyBinding)iterator.next()).resetKeyBindingArrayAndHash();
            iterator2 = iterator;
        }
    }

    public static void setKeyCode(int a) {
        KeyBinding a2;
        if (a != 0 && (a2 = (KeyBinding)hash.lookup(a)) != null) {
            ++a2.keyCodeDefault;
        }
    }

    public static void setKeyBindState(int a, boolean a2) {
        KeyBinding a3;
        if (a != 0 && (a3 = (KeyBinding)hash.lookup(a)) != null) {
            a3.pressed = a2;
        }
    }

    public static Set getKeybinds() {
        return keybindSet;
    }

    public int getKeyCode() {
        KeyBinding a;
        return a.pressTime;
    }

    public boolean isKeyDown() {
        KeyBinding a;
        return a.pressed;
    }

    private void resetKeyBindingArrayAndHash() {
        KeyBinding a;
        KeyBinding keyBinding = a;
        keyBinding.keyCodeDefault = 0;
        keyBinding.pressed = false;
    }

    public String getKeyCategory() {
        KeyBinding a;
        return a.keyCategory;
    }

    public static void unpressKey() {
        keybindArray = Lists.newArrayList();
        hash = new IntHashMap();
        keybindSet = Sets.newHashSet();
    }

    public String getKeyDescription() {
        KeyBinding a;
        return a.keyDescription;
    }

    public int compareTo(KeyBinding a) {
        KeyBinding a2;
        int a3 = I18n.format(a2.keyCategory, new Object[0]).compareTo(I18n.format(a.keyCategory, new Object[0]));
        if (a3 == 0) {
            a3 = I18n.format(a2.keyDescription, new Object[0]).compareTo(I18n.format(a.keyDescription, new Object[0]));
        }
        return a3;
    }

    public boolean isPressed() {
        KeyBinding a;
        if (a.keyCodeDefault == 0) {
            return false;
        }
        --a.keyCodeDefault;
        return true;
    }

    public void setPressed(boolean a) {
        a.pressed = a;
    }

    static {
        Iterator iterator;
        hash.clearMap();
        Iterator iterator2 = iterator = keybindArray.iterator();
        while (iterator2.hasNext()) {
            KeyBinding a = (KeyBinding)iterator.next();
            hash.addKey(a.pressTime, a);
            iterator2 = iterator;
        }
    }

    /*
     * WARNING - void declaration
     */
    public KeyBinding(String string, int n, String string2) {
        void a;
        void a2;
        void a3;
        KeyBinding a4;
        KeyBinding keyBinding = a4;
        a4.keyDescription = a3;
        keyBinding.keyCode = a4.pressTime = a2;
        keyBinding.keyCategory = string2;
        keybindArray.add(a4);
        hash.addKey((int)a2, a4);
        keybindSet.add(a);
    }
}

