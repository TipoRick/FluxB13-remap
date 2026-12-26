/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.util.vector.Vector3f
 */
package today.flux.misc;

import java.util.ArrayList;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.block.model.BlockFaceUV;
import net.minecraft.client.renderer.block.model.BlockPartFace;
import net.minecraft.client.renderer.block.model.BlockPartRotation;
import net.minecraft.client.renderer.block.model.FaceBakery;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.IBakedModel;
import net.minecraft.client.resources.model.ModelRotation;
import net.minecraft.client.resources.model.SimpleBakedModel;
import net.minecraft.util.EnumFacing;
import org.lwjgl.util.vector.Vector3f;
import today.flux.utility.SystemInfo;

public class Class1369 {
    public Class1369() {
        Class1369 a;
    }

    public static IBakedModel method832(String a, int a2) {
        return Class1369.method833(SystemInfo.method2588().getTextureMapBlocks().method1981(a), a2);
    }

    public static IBakedModel method833(TextureAtlasSprite a, int a2) {
        int a3;
        ArrayList a4 = new ArrayList();
        EnumFacing[] a5 = EnumFacing.values();
        ArrayList a6 = new ArrayList(a5.length);
        int n = a3 = 0;
        while (n < a5.length) {
            EnumFacing a7 = a5[a3];
            ArrayList<BakedQuad> a8 = new ArrayList<BakedQuad>();
            a8.add(Class1369.method835(a7, a, a2));
            a6.add(a8);
            n = ++a3;
        }
        SimpleBakedModel a22 = new SimpleBakedModel(a4, a6, true, true, a, ItemCameraTransforms.DEFAULT);
        return a22;
    }

    public static String method834(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = 5 << 4 ^ 4 << 1;
        int cfr_ignored_0 = 5 << 3 ^ 4;
        int n4 = n2;
        int n5 = 5 << 4 ^ 5;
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

    private static BakedQuad method835(EnumFacing a, TextureAtlasSprite a2, int a3) {
        Vector3f a4 = new Vector3f(0.0f, 0.0f, 0.0f);
        Vector3f a5 = new Vector3f(16.0f, 16.0f, 16.0f);
        float[] fArray = new float[4];
        fArray[0] = 0.0f;
        fArray[1] = 0.0f;
        fArray[2] = 16.0f;
        fArray[3] = 16.0f;
        BlockFaceUV a6 = new BlockFaceUV(fArray, 0);
        EnumFacing enumFacing = a;
        BlockPartFace a7 = new BlockPartFace(enumFacing, a3, "#" + enumFacing.getName(), a6);
        ModelRotation a8 = ModelRotation.X90_Y0;
        BlockPartRotation a9 = null;
        boolean a10 = false;
        boolean a11 = true;
        return new FaceBakery().makeBakedQuad(a4, a5, a7, a2, a, a8, a9, a10, a11);
    }
}

