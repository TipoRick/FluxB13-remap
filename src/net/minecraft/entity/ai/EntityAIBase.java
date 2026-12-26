/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.ai;

public abstract class EntityAIBase {
    private int mutexBits;

    public void setMutexBits(int a) {
        a.mutexBits = a;
    }

    public abstract boolean shouldExecute();

    public static String method1818(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getClassName()).append(stackTraceElement.getMethodName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = (3 ^ 5) << 3;
        int cfr_ignored_0 = (2 ^ 5) << 4 ^ (2 << 2 ^ 1);
        int n5 = (2 ^ 5) << 4 ^ 3 << 1;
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

    public boolean continueExecuting() {
        return true;
    }

    public void startExecuting() {
    }

    public boolean isInterruptible() {
        EntityAIBase a;
        return a.shouldExecute();
    }

    public void resetTask() {
        EntityAIBase a;
        a();
    }

    public int getMutexBits() {
        EntityAIBase a;
        return a.mutexBits;
    }

    public void updateTask() {
    }
}

