/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.util.vector.Vector3f
 */
package net.minecraft.client.renderer.block.model;

import net.minecraft.util.EnumFacing$Axis;
import org.lwjgl.util.vector.Vector3f;

public class BlockPartRotation {
    public final Vector3f origin;
    public final EnumFacing$Axis axis;
    public final float angle;
    public final boolean rescale;

    public static String method103(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getMethodName()).append(stackTraceElement.getClassName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = (2 ^ 5) << 3 ^ 2;
        int cfr_ignored_0 = (2 ^ 5) << 4 ^ 4 << 1;
        int n5 = (2 ^ 5) << 3 ^ 4;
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
    public BlockPartRotation(Vector3f vector3f, EnumFacing$Axis enumFacing$Axis, float f, boolean bl) {
        void a;
        void a2;
        void a3;
        BlockPartRotation a4;
        BlockPartRotation blockPartRotation = a4;
        BlockPartRotation blockPartRotation2 = a4;
        blockPartRotation2.origin = a3;
        blockPartRotation2.axis = a2;
        blockPartRotation.angle = a;
        blockPartRotation.rescale = bl;
    }
}

