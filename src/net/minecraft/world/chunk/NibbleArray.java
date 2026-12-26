/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.chunk;

public class NibbleArray {
    private final byte[] data;

    public byte[] getData() {
        NibbleArray a;
        return a.data;
    }

    private int getFromIndex(int a) {
        return a >> 1;
    }

    public void set(int a, int a2, int a3, int a4) {
        NibbleArray a5;
        NibbleArray nibbleArray = a5;
        nibbleArray.setIndex(nibbleArray.getCoordinateIndex(a, a2, a3), a4);
    }

    public void setIndex(int a, int a2) {
        NibbleArray a3;
        NibbleArray nibbleArray = a3;
        int a4 = nibbleArray.getFromIndex(a);
        if (nibbleArray.isLowerNibble(a)) {
            NibbleArray nibbleArray2 = a3;
            int n = a4;
            nibbleArray2.data[n] = (byte)(nibbleArray2.data[n] & 0xF0 | a2 & 0xF);
            return;
        }
        NibbleArray nibbleArray3 = a3;
        int n = a4;
        nibbleArray3.data[n] = (byte)(nibbleArray3.data[n] & 0xF | (a2 & 0xF) << 4);
    }

    public int getNibbleIndex(int a) {
        NibbleArray a2;
        NibbleArray nibbleArray = a2;
        int a3 = nibbleArray.getFromIndex(a);
        if (nibbleArray.isLowerNibble(a)) {
            return a2.data[a3] & 0xF;
        }
        return a2.data[a3] >> 4 & 0xF;
    }

    public static String method2090(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getMethodName()).append(stackTraceElement.getClassName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = 1 << 3 ^ 3;
        int cfr_ignored_0 = (2 ^ 5) << 3 ^ 5;
        int n5 = 5 << 3;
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

    public int get(int a, int a2, int a3) {
        NibbleArray a4;
        NibbleArray nibbleArray = a4;
        return nibbleArray.getNibbleIndex(nibbleArray.getCoordinateIndex(a, a2, a3));
    }

    public NibbleArray() {
        NibbleArray a;
        a.data = new byte[2048];
    }

    public NibbleArray(byte[] a) {
        NibbleArray a2;
        a2.data = a;
        if (a.length != 2048) {
            throw new IllegalArgumentException(new StringBuilder().insert(0, "ChunkNibbleArrays should be 2048 bytes not: ").append(a.length).toString());
        }
    }

    private boolean isLowerNibble(int a) {
        if ((a & 1) == 0) {
            return true;
        }
        return false;
    }

    private int getCoordinateIndex(int a, int a2, int a3) {
        return a2 << 8 | a3 << 4 | a;
    }
}

