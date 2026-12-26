/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 *  org.lwjgl.util.vector.Matrix4f
 *  org.lwjgl.util.vector.Vector3f
 */
package net.minecraft.client.resources.model;

import com.google.common.collect.Maps;
import java.util.Map;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumFacing$Axis;
import net.minecraft.util.MathHelper;
import org.lwjgl.util.vector.Matrix4f;
import org.lwjgl.util.vector.Vector3f;

public final class ModelRotation
extends Enum {
    public static final /* enum */ ModelRotation X0_Y0;
    public static final /* enum */ ModelRotation X0_Y90;
    public static final /* enum */ ModelRotation X0_Y180;
    public static final /* enum */ ModelRotation X0_Y270;
    public static final /* enum */ ModelRotation X90_Y0;
    public static final /* enum */ ModelRotation X90_Y90;
    public static final /* enum */ ModelRotation X90_Y180;
    public static final /* enum */ ModelRotation X90_Y270;
    public static final /* enum */ ModelRotation X180_Y0;
    private static final Map mapRotations;
    public static final /* enum */ ModelRotation X180_Y90;
    private final int combinedXY;
    public static final /* enum */ ModelRotation X180_Y180;
    private final int quartersX;
    private final Matrix4f matrix4d;
    public static final /* enum */ ModelRotation X180_Y270;
    public static final /* enum */ ModelRotation X270_Y0;
    public static final /* enum */ ModelRotation X270_Y90;
    private static final ModelRotation[] $VALUES;
    public static final /* enum */ ModelRotation X270_Y180;
    public static final /* enum */ ModelRotation X270_Y270;
    private final int quartersY;

    public EnumFacing rotateFace(EnumFacing a) {
        ModelRotation a2;
        int a3;
        EnumFacing a4 = a;
        int n = a3 = 0;
        while (n < a2.combinedXY) {
            a4 = a4.rotateAround(EnumFacing$Axis.Y);
            n = ++a3;
        }
        if (a4.getAxis() != EnumFacing$Axis.Z) {
            int n2 = a3 = 0;
            while (n2 < a2.quartersY) {
                a4 = a4.rotateAround(EnumFacing$Axis.Z);
                n2 = ++a3;
            }
        }
        return a4;
    }

    public static ModelRotation[] values() {
        return (ModelRotation[])$VALUES.clone();
    }

    public int rotateVertex(EnumFacing a, int a2) {
        int a3;
        ModelRotation a4;
        int a5 = a2;
        if (a.getAxis() == EnumFacing$Axis.Y) {
            a5 = (a2 + a4.combinedXY) % 4;
        }
        EnumFacing a6 = a;
        int n = a3 = 0;
        while (n < a4.combinedXY) {
            a6 = a6.rotateAround(EnumFacing$Axis.Y);
            n = ++a3;
        }
        if (a6.getAxis() == EnumFacing$Axis.Z) {
            a5 = (a5 + a4.quartersY) % 4;
        }
        return a5;
    }

    public static ModelRotation getModelRotation(int a, int a2) {
        return (ModelRotation)((Object)mapRotations.get(ModelRotation.combineXY(MathHelper.bucketInt(a, 360), MathHelper.bucketInt(a2, 360))));
    }

    private static int combineXY(int a, int a2) {
        return a * 360 + a2;
    }

    /*
     * WARNING - void declaration
     */
    private ModelRotation() {
        void a;
        void a2;
        void var3_2;
        void var2_-1;
        void var1_-1;
        ModelRotation a3;
        a3.quartersX = ModelRotation.combineXY((int)var3_2, (int)a2);
        ModelRotation modelRotation = a3;
        a3.matrix4d = new Matrix4f();
        Matrix4f a4 = new Matrix4f();
        a4.setIdentity();
        Matrix4f matrix4f = a4;
        Matrix4f.rotate((float)((float)(-a) * ((float)Math.PI / 180)), (Vector3f)new Vector3f(1.0f, 0.0f, 0.0f), (Matrix4f)matrix4f, (Matrix4f)matrix4f);
        a3.combinedXY = MathHelper.abs_int((int)(a / 90));
        Matrix4f a5 = new Matrix4f();
        a5.setIdentity();
        Matrix4f matrix4f2 = a5;
        Matrix4f.rotate((float)((float)(-a2) * ((float)Math.PI / 180)), (Vector3f)new Vector3f(0.0f, 1.0f, 0.0f), (Matrix4f)matrix4f2, (Matrix4f)matrix4f2);
        a3.quartersY = MathHelper.abs_int((int)(a2 / 90));
        Matrix4f.mul((Matrix4f)a5, (Matrix4f)a4, (Matrix4f)a3.matrix4d);
    }

    static {
        int n;
        X90_Y0 = new ModelRotation("X0_Y0", 0, 0, 0);
        X90_Y180 = new ModelRotation("X0_Y90", 1, 0, 90);
        X180_Y0 = new ModelRotation("X0_Y180", 2, 0, 180);
        X180_Y180 = new ModelRotation("X0_Y270", 3, 0, 270);
        X270_Y90 = new ModelRotation("X90_Y0", 4, 90, 0);
        X180_Y270 = new ModelRotation("X90_Y90", 5, 90, 90);
        X0_Y90 = new ModelRotation("X90_Y180", 6, 90, 180);
        X270_Y180 = new ModelRotation("X90_Y270", 7, 90, 270);
        X0_Y270 = new ModelRotation("X180_Y0", 8, 180, 0);
        X0_Y0 = new ModelRotation("X180_Y90", 9, 180, 90);
        X270_Y0 = new ModelRotation("X180_Y180", 10, 180, 180);
        X270_Y270 = new ModelRotation("X180_Y270", 11, 180, 270);
        X90_Y270 = new ModelRotation("X270_Y0", 12, 270, 0);
        X90_Y90 = new ModelRotation("X270_Y90", 13, 270, 90);
        X180_Y90 = new ModelRotation("X270_Y180", 14, 270, 180);
        X0_Y180 = new ModelRotation("X270_Y270", 15, 270, 270);
        ModelRotation[] modelRotationArray = new ModelRotation[16];
        modelRotationArray[0] = X90_Y0;
        modelRotationArray[1] = X90_Y180;
        modelRotationArray[2] = X180_Y0;
        modelRotationArray[3] = X180_Y180;
        modelRotationArray[4] = X270_Y90;
        modelRotationArray[5] = X180_Y270;
        modelRotationArray[6] = X0_Y90;
        modelRotationArray[7] = X270_Y180;
        modelRotationArray[8] = X0_Y270;
        modelRotationArray[9] = X0_Y0;
        modelRotationArray[10] = X270_Y0;
        modelRotationArray[11] = X270_Y270;
        modelRotationArray[12] = X90_Y270;
        modelRotationArray[13] = X90_Y90;
        modelRotationArray[14] = X180_Y90;
        modelRotationArray[15] = X0_Y180;
        $VALUES = modelRotationArray;
        mapRotations = Maps.newHashMap();
        ModelRotation[] modelRotationArray2 = ModelRotation.values();
        int n2 = modelRotationArray2.length;
        int n3 = n = 0;
        while (n3 < n2) {
            ModelRotation a = modelRotationArray2[n];
            mapRotations.put(a.quartersX, a);
            n3 = ++n;
        }
    }

    public static ModelRotation valueOf(String a) {
        return Enum.valueOf(ModelRotation.class, a);
    }

    public Matrix4f getMatrix4d() {
        ModelRotation a;
        return a.matrix4d;
    }
}

