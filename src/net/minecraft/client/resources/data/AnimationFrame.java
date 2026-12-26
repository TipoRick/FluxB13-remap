/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.resources.data;

public class AnimationFrame {
    private final int frameIndex;
    private final int frameTime;

    public int getFrameTime() {
        AnimationFrame a;
        return a.frameIndex;
    }

    public boolean hasNoTime() {
        AnimationFrame a;
        if (a.frameTime == -1) {
            return true;
        }
        return false;
    }

    public AnimationFrame(int a) {
        a2(a, -1);
        AnimationFrame a2;
    }

    public int getFrameIndex() {
        AnimationFrame a;
        return a.frameTime;
    }

    public static String method3211(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getMethodName()).append(stackTraceElement.getClassName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = 5 << 4 ^ 4 << 1;
        int cfr_ignored_0 = 4 << 4 ^ (2 ^ 5) << 1;
        int n5 = 5 << 4 ^ (3 ^ 5) << 1;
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
    public AnimationFrame(int n, int n2) {
        void a;
        AnimationFrame a2;
        AnimationFrame animationFrame = a2;
        animationFrame.frameIndex = a;
        animationFrame.frameTime = n2;
    }
}

