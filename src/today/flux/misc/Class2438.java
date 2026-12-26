/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

public class Class2438 {
    private float floatValue;
    private float floatValue2;
    private float floatValue3;
    private float floatValue4;

    public static String method1932(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = (2 ^ 5) << 4 ^ 3;
        int cfr_ignored_0 = 4 << 4;
        int n4 = n2;
        int n5 = (3 ^ 5) << 4 ^ 1;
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

    public boolean method1933(Object a) {
        Class2438 a2;
        if (a == a2) {
            return true;
        }
        if (!(a instanceof Class2438)) {
            return false;
        }
        Class2438 a3 = (Class2438)a;
        if (!a3.method1942(a2)) {
            return false;
        }
        if (Float.compare(a2.getFloatValue(), a3.getFloatValue()) != 0) {
            return false;
        }
        if (Float.compare(a2.getFloatValue3(), a3.getFloatValue3()) != 0) {
            return false;
        }
        if (Float.compare(a2.getFloatValue4(), a3.getFloatValue4()) != 0) {
            return false;
        }
        if (Float.compare(a2.getFloatValue2(), a3.getFloatValue2()) != 0) {
            return false;
        }
        return true;
    }

    public int method1934() {
        Class2438 a;
        int a2 = 59;
        int a3 = 1;
        a3 = 1 * 59 + Float.floatToIntBits(a.getFloatValue());
        a3 = a3 * 59 + Float.floatToIntBits(a.getFloatValue3());
        a3 = a3 * 59 + Float.floatToIntBits(a.getFloatValue4());
        a3 = a3 * 59 + Float.floatToIntBits(a.getFloatValue2());
        return a3;
    }

    public void setFloatValue2(float a) {
        a.floatValue2 = a;
    }

    public float getFloatValue2() {
        Class2438 a;
        return a.floatValue2;
    }

    public void setFloatValue(float a) {
        a.floatValue = a;
    }

    public float getFloatValue() {
        Class2438 a;
        return a.floatValue;
    }

    public Class2438() {
        Class2438 a;
    }

    /*
     * WARNING - void declaration
     */
    public Class2438(float f, float f2, float f3, float f4) {
        void a;
        void a2;
        void a3;
        Class2438 a4;
        Class2438 class2438 = a4;
        Class2438 class24382 = a4;
        class24382.floatValue = a3;
        class24382.floatValue3 = a2;
        class2438.floatValue4 = a;
        class2438.floatValue2 = f4;
    }

    public float getFloatValue3() {
        Class2438 a;
        return a.floatValue3;
    }

    public void setFloatValue4(float a) {
        a.floatValue4 = a;
    }

    public void setFloatValue3(float a) {
        a.floatValue3 = a;
    }

    public boolean method1942(Object a) {
        return a instanceof Class2438;
    }

    public float getFloatValue4() {
        Class2438 a;
        return a.floatValue4;
    }

    public String method1944() {
        Class2438 a;
        return new StringBuilder().insert(0, "Rect(x=").append(a.getFloatValue()).append(", y=").append(a.getFloatValue3()).append(", width=").append(a.getFloatValue4()).append(", height=").append(a.getFloatValue2()).append(")").toString();
    }
}

