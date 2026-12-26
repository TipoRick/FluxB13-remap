/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.block.model;

public class BlockFaceUV {
    public final int rotation;
    public float[] uvs;

    public int func_178347_d(int a) {
        BlockFaceUV a2;
        return (a + (4 - a2.rotation / 90)) % 4;
    }

    private int func_178345_c(int a) {
        BlockFaceUV a2;
        return (a + a2.rotation / 90) % 4;
    }

    public float func_178348_a(int a) {
        BlockFaceUV a2;
        if (a2.uvs == null) {
            throw new NullPointerException("uvs");
        }
        int a3 = a2.func_178345_c(a);
        if (a3 != 0) {
            if (a3 != 1) {
                return a2.uvs[2];
            }
        }
        return a2.uvs[0];
    }

    public void setUvs(float[] a) {
        BlockFaceUV a2;
        if (a2.uvs == null) {
            a2.uvs = a;
        }
    }

    /*
     * WARNING - void declaration
     */
    public BlockFaceUV(float[] fArray, int n) {
        void a;
        BlockFaceUV a2;
        BlockFaceUV blockFaceUV = a2;
        blockFaceUV.uvs = a;
        blockFaceUV.rotation = n;
    }

    public static String method2281(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getClassName()).insert(0, stackTraceElement.getMethodName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = 4 << 4 ^ 1;
        int cfr_ignored_0 = 4 << 3 ^ 5;
        int n5 = (3 ^ 5) << 3 ^ (2 ^ 5);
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

    public float func_178346_b(int a) {
        BlockFaceUV a2;
        if (a2.uvs == null) {
            throw new NullPointerException("uvs");
        }
        int a3 = a2.func_178345_c(a);
        if (a3 != 0) {
            if (a3 != 3) {
                return a2.uvs[3];
            }
        }
        return a2.uvs[1];
    }
}

