/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Random;
import today.flux.misc.Class2438;

public class Class1582 {
    private static final Random random = new Random();

    public static int method1474(int a, int a2) {
        return (a + a2) / 2;
    }

    /*
     * WARNING - void declaration
     */
    public static int method1475(int n, int n2) {
        void a;
        int a2;
        int n3 = a2;
        return n3 + random.nextInt((int)(a - n3 + true));
    }

    public static double method1476(double a, int a2) {
        if (a2 < 0) {
            throw new IllegalArgumentException();
        }
        BigDecimal a3 = new BigDecimal(a);
        a3 = a3.setScale(a2, RoundingMode.HALF_UP);
        return a3.doubleValue();
    }

    public static double method1477(double a, double a2) {
        double d = a - a2;
        return Math.sqrt(d * d);
    }

    /*
     * WARNING - void declaration
     */
    public static float method1478(String string, String string2) {
        int a;
        void a2;
        String a3;
        String string3 = string2;
        String string4 = a3;
        int a4 = Math.min(string.length(), string3.length()) / 2 + Math.min(string4.length(), a2.length()) % 2;
        StringBuffer a5 = Class1582.method1493(string4, string3, a4);
        StringBuffer a6 = Class1582.method1493((String)a2, a3, a4);
        if (a5.length() == 0 || a6.length() == 0) {
            return 0.0f;
        }
        if (a5.length() != a6.length()) {
            return 0.0f;
        }
        int a7 = 0;
        int a8 = a5.length();
        int n = a = 0;
        while (n < a8) {
            if (a5.charAt(a) != a6.charAt(a)) {
                ++a7;
            }
            n = ++a;
        }
        return (float)(a5.length() / a3.length() + a6.length() / a2.length() + (a5.length() - (a7 /= 2)) / a5.length()) / 3.0f;
    }

    public static boolean method1479(float a, float a2, Class2438 a3) {
        if (a > a3.getFloatValue() && a < a3.getFloatValue() + a3.getFloatValue4() && a2 > a3.getFloatValue3() && a2 < a3.getFloatValue3() + a3.getFloatValue2()) {
            return true;
        }
        return false;
    }

    public static double method1480(double a, int a2) {
        if (a2 < 0) {
            throw new IllegalArgumentException();
        }
        BigDecimal a3 = new BigDecimal(a);
        a3 = a3.setScale(a2, RoundingMode.HALF_UP);
        return a3.doubleValue();
    }

    public static int method1481(int a, int a2) {
        return new Random().nextInt(a2 - a + 1) + a;
    }

    public static double method1482(double a, int a2) {
        if (a2 < 0) {
            throw new IllegalArgumentException();
        }
        BigDecimal a3 = new BigDecimal(a);
        a3 = a3.setScale(a2, RoundingMode.HALF_UP);
        return a3.doubleValue();
    }

    public static boolean method1483(String a) {
        boolean bl;
        try {
            Integer.parseInt(a);
            bl = true;
        }
        catch (NumberFormatException a2) {
            a2.printStackTrace();
            return false;
        }
        return bl;
    }

    public static Random method1484() {
        return random;
    }

    public static float method1485() {
        return random.nextFloat();
    }

    public static boolean method1486(String a) {
        boolean bl;
        try {
            Float.parseFloat(a);
            bl = true;
        }
        catch (NumberFormatException a2) {
            a2.printStackTrace();
            return false;
        }
        return bl;
    }

    public static float method1487(float a, float a2, float a3, float a4, float a5) {
        return (a - a2) / (a3 - a2) * (a5 - a4) + a4;
    }

    public static boolean method1488(float a, float a2, float a3, float a4, float a5, float a6) {
        if (a > a3 && a < a5 && a2 > a4 && a2 < a6) {
            return true;
        }
        return false;
    }

    public static int method1489(int a, int a2) {
        return new Random().nextInt(a2 - a + 1) + a;
    }

    public static int method1490(int a) {
        return random.nextInt(a);
    }

    public static boolean method1491(String a) {
        boolean bl;
        try {
            Long.parseLong(a);
            bl = true;
        }
        catch (NumberFormatException a2) {
            a2.printStackTrace();
            return false;
        }
        return bl;
    }

    public Class1582() {
        Class1582 a;
    }

    public static boolean method1492(String a) {
        boolean bl;
        try {
            Double.parseDouble(a);
            bl = true;
        }
        catch (NumberFormatException a2) {
            a2.printStackTrace();
            return false;
        }
        return bl;
    }

    /*
     * WARNING - void declaration
     */
    private static StringBuffer method1493(String a, String a2, int a3) {
        int a4;
        StringBuffer a5 = new StringBuffer();
        StringBuffer stringBuffer = new StringBuffer(a2);
        int a6 = a.length();
        int a7 = a2.length();
        int n = a4 = 0;
        while (n < a6) {
            char a8 = a.charAt(a4);
            boolean a9 = false;
            int a10 = Math.max(0, a4 - a3);
            boolean bl = a9;
            while (!bl) {
                void a11;
                if (a10 >= Math.min(a4 + a3, a7 - 1)) break;
                if (a11.charAt(a10) == a8) {
                    a9 = true;
                    a5.append(a8);
                    a11.setCharAt(a10, '\u0000');
                }
                ++a10;
                bl = a9;
            }
            n = ++a4;
        }
        return a5;
    }

    public static float method1494(float a, float a2, float a3) {
        if (a < a2) {
            return a2;
        }
        if (a > a3) {
            return a3;
        }
        return a;
    }
}

