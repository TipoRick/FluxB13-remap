/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.culling;

public class ClippingHelper {
    public float[][] frustum = new float[6][4];
    public float[] projectionMatrix;
    public float[] modelviewMatrix;
    public float[] clippingMatrix;

    public static String method2027(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getMethodName()).insert(0, stackTraceElement.getClassName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = (3 ^ 5) << 3 ^ (2 ^ 5);
        int cfr_ignored_0 = 5 << 4 ^ (3 << 2 ^ 1);
        int n5 = 5;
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

    public ClippingHelper() {
        ClippingHelper a;
        ClippingHelper clippingHelper = a;
        a.modelviewMatrix = new float[16];
        clippingHelper.projectionMatrix = new float[16];
        clippingHelper.clippingMatrix = new float[16];
    }

    public boolean isBoxInFrustum(double a, double a2, double a3, double a4, double a5, double a6) {
        int a7;
        float a8 = (float)a;
        float a9 = (float)a2;
        float a10 = (float)a3;
        float a11 = (float)a4;
        float a12 = (float)a5;
        float a13 = (float)a6;
        int n = a7 = 0;
        while (true) {
            float[] fArray;
            ClippingHelper a14;
            if (n >= 6) break;
            ClippingHelper clippingHelper = a14;
            float[] a15 = clippingHelper.frustum[a7];
            if (clippingHelper.method2028(fArray, a8, a9, a10) <= 0.0f && a14.method2028(a15, a11, a9, a10) <= 0.0f && a14.method2028(a15, a8, a12, a10) <= 0.0f && a14.method2028(a15, a11, a12, a10) <= 0.0f && a14.method2028(a15, a8, a9, a13) <= 0.0f && a14.method2028(a15, a11, a9, a13) <= 0.0f && a14.method2028(a15, a8, a12, a13) <= 0.0f && a14.method2028(a15, a11, a12, a13) <= 0.0f) {
                return false;
            }
            n = ++a7;
        }
        return true;
    }

    private float method2028(float[] a, float a2, float a3, float a4) {
        return a[0] * a2 + a[1] * a3 + a[2] * a4 + a[3];
    }
}

