/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 */
package today.flux.misc;

import net.minecraft.block.Block;
import org.lwjgl.opengl.GL11;
import today.flux.utility.Wrapper;

@Deprecated
public class Class1360 {
    public static String method821(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = (3 ^ 5) << 4 ^ 1;
        int cfr_ignored_0 = (3 ^ 5) << 3 ^ (2 ^ 5);
        int n4 = n2;
        int n5 = 5 << 4 ^ 3;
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

    public Class1360() {
        Class1360 a;
    }

    public static void method822() {
        GL11.glDisable((int)3042);
        GL11.glEnable((int)3553);
        GL11.glDisable((int)2848);
        GL11.glDisable((int)3042);
        GL11.glEnable((int)2929);
    }

    public static void method823() {
        GL11.glEnable((int)3042);
        GL11.glEnable((int)3042);
        GL11.glBlendFunc((int)770, (int)771);
        GL11.glEnable((int)2848);
        GL11.glDisable((int)3553);
        GL11.glDisable((int)2929);
        Wrapper.mc.entityRenderer.renderHand(Wrapper.timer.elapsedPartialTicks, 0);
    }

    /*
     * Enabled aggressive block sorting
     */
    public static int method824(Block a) {
        int n;
        int a2;
        switch (Block.getIdFromBlock(a)) {
            case 14: 
            case 41: {
                n = a2 = -1711477173;
                break;
            }
            case 15: 
            case 42: {
                n = a2 = -1715420992;
                break;
            }
            case 16: 
            case 173: {
                n = a2 = -1724434633;
                break;
            }
            case 21: 
            case 22: {
                n = a2 = -1726527803;
                break;
            }
            case 49: {
                n = a2 = -1724108714;
                break;
            }
            case 52: {
                n = a2 = 805728308;
                break;
            }
            case 54: 
            case 146: {
                n = a2 = -1711292672;
                break;
            }
            case 56: 
            case 57: 
            case 138: {
                n = a2 = -1721897739;
                break;
            }
            case 61: 
            case 62: {
                n = a2 = -1711395081;
                break;
            }
            case 73: 
            case 74: 
            case 152: {
                n = a2 = -1711341568;
                break;
            }
            case 89: {
                n = a2 = -1712594866;
                break;
            }
            case 129: 
            case 133: {
                n = a2 = -1726489246;
                break;
            }
            case 130: {
                n = a2 = -1713438249;
                break;
            }
            default: {
                n = a2 = -1711276033;
            }
        }
        if (n == 0) {
            return 806752583;
        }
        return a2;
    }

    public void method825(double a, double a2, double a3) {
        Wrapper.mc.entityRenderer.renderHand(Wrapper.timer.elapsedPartialTicks, 0);
        GL11.glBegin((int)4);
        GL11.glVertex3d((double)(a + 0.5), (double)(a2 += 1.0), (double)a3);
        GL11.glVertex3d((double)a, (double)(a2 + 1.0), (double)a3);
        GL11.glVertex3d((double)a, (double)a2, (double)(a3 + 0.5));
        GL11.glEnd();
        GL11.glBegin((int)4);
        GL11.glVertex3d((double)a, (double)a2, (double)(a3 + 0.5));
        GL11.glVertex3d((double)a, (double)(a2 + 1.0), (double)a3);
        GL11.glVertex3d((double)(a + 0.5), (double)a2, (double)a3);
        GL11.glEnd();
        GL11.glBegin((int)4);
        GL11.glVertex3d((double)a, (double)a2, (double)(a3 - 0.5));
        GL11.glVertex3d((double)a, (double)(a2 + 1.0), (double)a3);
        GL11.glVertex3d((double)(a - 0.5), (double)a2, (double)a3);
        GL11.glEnd();
        GL11.glBegin((int)4);
        GL11.glVertex3d((double)(a - 0.5), (double)a2, (double)a3);
        GL11.glVertex3d((double)a, (double)(a2 + 1.0), (double)a3);
        GL11.glVertex3d((double)a, (double)a2, (double)(a3 - 0.5));
        GL11.glEnd();
        GL11.glBegin((int)4);
        GL11.glVertex3d((double)(a + 0.5), (double)a2, (double)a3);
        GL11.glVertex3d((double)a, (double)(a2 - 1.0), (double)a3);
        GL11.glVertex3d((double)a, (double)a2, (double)(a3 + 0.5));
        GL11.glEnd();
        GL11.glBegin((int)4);
        GL11.glVertex3d((double)a, (double)a2, (double)(a3 + 0.5));
        GL11.glVertex3d((double)a, (double)(a2 - 1.0), (double)a3);
        GL11.glVertex3d((double)(a + 0.5), (double)a2, (double)a3);
        GL11.glEnd();
        GL11.glBegin((int)4);
        GL11.glVertex3d((double)a, (double)a2, (double)(a3 - 0.5));
        GL11.glVertex3d((double)a, (double)(a2 - 1.0), (double)a3);
        GL11.glVertex3d((double)(a - 0.5), (double)a2, (double)a3);
        GL11.glEnd();
        GL11.glBegin((int)4);
        GL11.glVertex3d((double)(a - 0.5), (double)a2, (double)a3);
        GL11.glVertex3d((double)a, (double)(a2 - 1.0), (double)a3);
        GL11.glVertex3d((double)a, (double)a2, (double)(a3 - 0.5));
        GL11.glEnd();
        GL11.glBegin((int)4);
        GL11.glVertex3d((double)a, (double)a2, (double)(a3 - 0.5));
        GL11.glVertex3d((double)a, (double)(a2 + 1.0), (double)a3);
        GL11.glVertex3d((double)(a + 0.5), (double)a2, (double)a3);
        GL11.glEnd();
        GL11.glBegin((int)4);
        GL11.glVertex3d((double)(a + 0.5), (double)a2, (double)a3);
        GL11.glVertex3d((double)a, (double)(a2 + 1.0), (double)a3);
        GL11.glVertex3d((double)a, (double)a2, (double)(a3 - 0.5));
        GL11.glEnd();
        GL11.glBegin((int)4);
        GL11.glVertex3d((double)a, (double)a2, (double)(a3 + 0.5));
        GL11.glVertex3d((double)a, (double)(a2 + 1.0), (double)a3);
        GL11.glVertex3d((double)(a - 0.5), (double)a2, (double)a3);
        GL11.glEnd();
        GL11.glBegin((int)4);
        GL11.glVertex3d((double)(a - 0.5), (double)a2, (double)a3);
        GL11.glVertex3d((double)a, (double)(a2 + 1.0), (double)a3);
        GL11.glVertex3d((double)a, (double)a2, (double)(a3 + 0.5));
        GL11.glEnd();
        GL11.glBegin((int)4);
        GL11.glVertex3d((double)a, (double)a2, (double)(a3 - 0.5));
        GL11.glVertex3d((double)a, (double)(a2 - 1.0), (double)a3);
        GL11.glVertex3d((double)(a + 0.5), (double)a2, (double)a3);
        GL11.glEnd();
        GL11.glBegin((int)4);
        GL11.glVertex3d((double)(a + 0.5), (double)a2, (double)a3);
        GL11.glVertex3d((double)a, (double)(a2 - 1.0), (double)a3);
        GL11.glVertex3d((double)a, (double)a2, (double)(a3 - 0.5));
        GL11.glEnd();
        GL11.glBegin((int)4);
        GL11.glVertex3d((double)a, (double)a2, (double)(a3 + 0.5));
        GL11.glVertex3d((double)a, (double)(a2 - 1.0), (double)a3);
        GL11.glVertex3d((double)(a - 0.5), (double)a2, (double)a3);
        GL11.glEnd();
        GL11.glBegin((int)4);
        GL11.glVertex3d((double)(a - 0.5), (double)a2, (double)a3);
        GL11.glVertex3d((double)a, (double)(a2 - 1.0), (double)a3);
        GL11.glVertex3d((double)a, (double)a2, (double)(a3 + 0.5));
        GL11.glEnd();
    }
}

