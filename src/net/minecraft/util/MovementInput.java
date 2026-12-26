/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.util;

public class MovementInput {
    public boolean jump;
    public float moveStrafe;
    public boolean sneak;
    public float moveForward;

    public static String method163(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = (3 ^ 5) << 4 ^ 1;
        int n4 = n2;
        int n5 = 3 ^ 5;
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

    public void updatePlayerMoveState() {
        MovementInput a;
        ((Object)a)();
    }
}

