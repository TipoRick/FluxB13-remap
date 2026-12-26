/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.external.biz.base64Coder;

public class Base64Coder {
    private static char[] map1;
    private static byte[] map2;
    private static final String systemLineSeparator;

    public static byte[] decodeLines(String a) {
        int a2;
        char[] a3 = new char[a.length()];
        int a4 = 0;
        int n = a2 = 0;
        while (n < a.length()) {
            char a5 = a.charAt(a2);
            if (a5 != ' ') {
                if (a5 != '\r') {
                    if (a5 != '\n') {
                        if (a5 != '\t') {
                            a3[a4++] = a5;
                        }
                    }
                }
            }
            n = ++a2;
        }
        return Base64Coder.decode(a3, 0, a4);
    }

    public static String encodeString(String a) {
        return new String(Base64Coder.encode(a.getBytes()));
    }

    public static char[] encode(byte[] a, int a2) {
        return Base64Coder.encode(a, 0, a2);
    }

    public static byte[] decode(char[] cArray) {
        char[] a;
        return Base64Coder.decode(a, 0, a.length);
    }

    public static byte[] decode(String a) {
        return Base64Coder.decode(a.toCharArray());
    }

    public static String decodeString(String a) {
        return new String(Base64Coder.decode(a));
    }

    public static String encodeLines(byte[] byArray) {
        byte[] a;
        return Base64Coder.encodeLines(a, 0, a.length, 76, systemLineSeparator);
    }

    /*
     * WARNING - void declaration
     */
    public static byte[] decode(char[] a, int a2, int a3) {
        if (a3 % 4 != 0) {
            throw new IllegalArgumentException("Length of Base64 encoded input string is not a multiple of 4.");
        }
        int n = a3;
        while (n > 0) {
            if (a[a2 + a3 - 1] != '=') break;
            n = --a3;
        }
        int a4 = a3 * 3 / 4;
        byte[] a5 = new byte[a4];
        int a6 = a2;
        int a7 = a2 + a3;
        int a8 = 0;
        while (a6 < a7) {
            void a9;
            int a10;
            int a11;
            char a12;
            block13: {
                block12: {
                    int n2;
                    int n3;
                    a12 = a[a6];
                    char c = a[++a6];
                    if (++a6 < a7) {
                        n3 = a[a6];
                        ++a6;
                    } else {
                        n3 = 65;
                    }
                    a11 = n3;
                    if (a6 < a7) {
                        n2 = a[a6];
                        ++a6;
                    } else {
                        n2 = 65;
                    }
                    a10 = n2;
                    if (a12 > '\u007f') break block12;
                    if (a9 > 127) break block12;
                    if (a11 > 127) break block12;
                    if (a10 <= 127) break block13;
                }
                throw new IllegalArgumentException("Illegal character in Base64 encoded data.");
            }
            byte a13 = map2[a12];
            byte a14 = map2[a9];
            byte a15 = map2[a11];
            byte a16 = map2[a10];
            if (a13 < 0 || a14 < 0 || a15 < 0 || a16 < 0) {
                throw new IllegalArgumentException("Illegal character in Base64 encoded data.");
            }
            int a17 = a13 << 2 | a14 >>> 4;
            int a18 = (a14 & 0xF) << 4 | a15 >>> 2;
            int a19 = (a15 & 3) << 6 | a16;
            a5[a8++] = (byte)a17;
            if (a8 < a4) {
                a5[a8++] = (byte)a18;
            }
            if (a8 >= a4) continue;
            a5[a8++] = (byte)a19;
        }
        return a5;
    }

    static {
        int a;
        systemLineSeparator = System.getProperty("line.separator");
        map1 = new char[64];
        int a2 = 0;
        int n = a = 65;
        while (true) {
            if (n > 90) break;
            Base64Coder.map1[a2++] = a;
            n = a = (int)((char)(a + 1));
        }
        int n2 = a = 97;
        while (true) {
            if (n2 > 122) break;
            Base64Coder.map1[a2++] = a;
            n2 = a = (int)((char)(a + 1));
        }
        int n3 = a = 48;
        while (true) {
            if (n3 > 57) break;
            Base64Coder.map1[a2++] = a;
            n3 = a = (int)((char)(a + 1));
        }
        int n4 = a2++;
        Base64Coder.map1[n4] = 43;
        int n5 = a2++;
        Base64Coder.map1[n5] = 47;
        map2 = new byte[128];
        int n6 = a2 = 0;
        while (n6 < map2.length) {
            Base64Coder.map2[a2++] = -1;
            n6 = a2;
        }
        int n7 = a2 = 0;
        while (true) {
            if (n7 >= 64) break;
            char c = map1[a2];
            byte by = (byte)a2;
            Base64Coder.map2[c] = by;
            n7 = ++a2;
        }
    }

    public static char[] encode(byte[] byArray) {
        byte[] a;
        return Base64Coder.encode(a, 0, a.length);
    }

    public static char[] encode(byte[] a, int a2, int a3) {
        int a4 = (a3 * 4 + 2) / 3;
        char[] a5 = new char[(a3 + 2) / 3 * 4];
        int a6 = a2;
        int a7 = a2 + a3;
        int a8 = 0;
        int n = a6;
        while (n < a7) {
            int n2;
            int n3;
            byte by = a[a6];
            int a9 = by & 0xFF;
            if (++a6 < a7) {
                byte by2 = a[a6];
                ++a6;
                n3 = by2 & 0xFF;
            } else {
                n3 = 0;
            }
            int a10 = n3;
            if (a6 < a7) {
                byte by3 = a[a6];
                ++a6;
                n2 = by3 & 0xFF;
            } else {
                n2 = 0;
            }
            int a11 = n2;
            int a12 = a9 >>> 2;
            int a13 = (a9 & 3) << 4 | a10 >>> 4;
            int a14 = (a10 & 0xF) << 2 | a11 >>> 6;
            int a15 = a11 & 0x3F;
            char[] cArray = a5;
            cArray[a8++] = map1[a12];
            a5[a8++] = map1[a13];
            int n4 = a8;
            cArray[n4] = n4 < a4 ? map1[a14] : 61;
            int n5 = ++a8;
            a5[n5] = n5 < a4 ? map1[a15] : 61;
            n = a6;
            ++a8;
        }
        return a5;
    }

    private Base64Coder() {
        Base64Coder a;
    }

    public static String encodeLines(byte[] a, int a2, int a3, int a4, String a5) {
        int a6;
        int a7 = a4 * 3 / 4;
        if (a7 <= 0) {
            throw new IllegalArgumentException();
        }
        int a8 = (a3 + a7 - 1) / a7;
        int a9 = (a3 + 2) / 3 * 4 + a8 * a5.length();
        StringBuilder a10 = new StringBuilder(a9);
        int n = a6 = 0;
        while (n < a3) {
            int a11 = Math.min(a3 - a6, a7);
            a10.append(Base64Coder.encode(a, a2 + a6, a11));
            a10.append(a5);
            n = a6 += a11;
        }
        return a10.toString();
    }
}

