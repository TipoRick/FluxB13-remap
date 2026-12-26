/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.gui;

public interface IProgressMeter {
    public static final String[] lanSearchStates;

    public void doneLoading();

    static {
        String[] stringArray = new String[7];
        stringArray[0] = "oooooo";
        stringArray[1] = "Oooooo";
        stringArray[2] = "oOoooo";
        stringArray[3] = "ooOooo";
        stringArray[4] = "oooOoo";
        stringArray[5] = "ooooOo";
        stringArray[6] = "oooooO";
        lanSearchStates = stringArray;
    }
}

