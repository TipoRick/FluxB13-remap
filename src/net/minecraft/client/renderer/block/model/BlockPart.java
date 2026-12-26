/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.util.vector.Vector3f
 */
package net.minecraft.client.renderer.block.model;

import java.util.Iterator;
import java.util.Map;
import net.minecraft.client.renderer.block.model.BlockPart$1;
import net.minecraft.client.renderer.block.model.BlockPartFace;
import net.minecraft.client.renderer.block.model.BlockPartRotation;
import net.minecraft.util.EnumFacing;
import org.lwjgl.util.vector.Vector3f;

public class BlockPart {
    public final Map mapFaces;
    public final boolean shade;
    public final BlockPartRotation partRotation;
    public final Vector3f positionFrom;
    public final Vector3f positionTo;

    /*
     * WARNING - void declaration
     */
    public BlockPart(Vector3f vector3f, Vector3f vector3f2, Map map, BlockPartRotation blockPartRotation, boolean bl) {
        void a;
        void a2;
        void a3;
        void a4;
        BlockPart a5;
        BlockPart blockPart = a5;
        a5.positionTo = a4;
        blockPart.positionFrom = a3;
        blockPart.mapFaces = a2;
        a5.partRotation = a;
        a5.shade = bl;
        a5.setDefaultUvs();
    }

    public static String method2183(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = (2 ^ 5) << 4 ^ 2 << 1;
        int cfr_ignored_0 = 2 << 3 ^ 5;
        int n4 = n2;
        int n5 = (2 ^ 5) << 3;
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

    /*
     * Enabled aggressive block sorting
     */
    private float[] getFaceUvs(EnumFacing a) {
        switch (BlockPart$1.field_178234_a[a.ordinal()]) {
            case 1: 
            case 2: {
                BlockPart a2;
                float[] fArray = new float[4];
                fArray[0] = a2.positionTo.x;
                fArray[1] = a2.positionTo.z;
                fArray[2] = a2.positionFrom.x;
                fArray[3] = a2.positionFrom.z;
                float[] a3 = fArray;
                return fArray;
            }
            case 3: 
            case 4: {
                BlockPart a2;
                float[] fArray = new float[4];
                fArray[0] = a2.positionTo.x;
                fArray[1] = 16.0f - a2.positionFrom.y;
                fArray[2] = a2.positionFrom.x;
                fArray[3] = 16.0f - a2.positionTo.y;
                float[] a4 = fArray;
                return fArray;
            }
            case 5: 
            case 6: {
                BlockPart a2;
                float[] fArray = new float[4];
                fArray[0] = a2.positionTo.z;
                fArray[1] = 16.0f - a2.positionFrom.y;
                fArray[2] = a2.positionFrom.z;
                fArray[3] = 16.0f - a2.positionTo.y;
                float[] a5 = fArray;
                return fArray;
            }
        }
        throw new NullPointerException();
    }

    private void setDefaultUvs() {
        BlockPart a;
        Iterator iterator;
        Iterator iterator2 = iterator = a.mapFaces.entrySet().iterator();
        while (iterator2.hasNext()) {
            Map.Entry a2 = iterator.next();
            float[] a3 = a.getFaceUvs((EnumFacing)a2.getKey());
            ((BlockPartFace)a2.getValue()).blockFaceUV.setUvs(a3);
            iterator2 = iterator;
        }
    }
}

