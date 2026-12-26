/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.util;

public class FrameTimer {
    private int field_181753_b;
    private int field_181754_c;
    private final long[] field_181752_a = new long[240];
    private int field_181755_d;

    public static String method369(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getMethodName()).insert(0, stackTraceElement.getClassName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = (2 ^ 5) << 4 ^ 5;
        int cfr_ignored_0 = 1 << 3;
        int n5 = (3 ^ 5) << 4 ^ 3;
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
     * WARNING - void declaration
     */
    public void func_181747_a(long l) {
        void a;
        FrameTimer a2;
        FrameTimer frameTimer = this;
        FrameTimer frameTimer2 = a2;
        frameTimer.field_181752_a[frameTimer2.field_181753_b] = a;
        ++frameTimer.field_181753_b;
        if (frameTimer2.field_181753_b == 240) {
            a2.field_181753_b = 0;
        }
        if (a2.field_181754_c < 240) {
            a2.field_181755_d = 0;
            ++a2.field_181754_c;
            return;
        }
        FrameTimer frameTimer3 = a2;
        frameTimer3.field_181755_d = frameTimer3.func_181751_b(frameTimer3.field_181753_b + 1);
    }

    public int func_181749_a() {
        FrameTimer a;
        return a.field_181753_b;
    }

    public int func_181748_a(long a, int a2) {
        return (int)((double)a / 1.6666666E7 * (double)a2);
    }

    public int func_181751_b(int a) {
        return a % 240;
    }

    public FrameTimer() {
        FrameTimer a;
    }

    public long[] func_181746_c() {
        FrameTimer a;
        return a.field_181752_a;
    }

    public int func_181750_b() {
        FrameTimer a;
        return a.field_181755_d;
    }
}

