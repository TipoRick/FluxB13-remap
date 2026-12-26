/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.culling;

import net.minecraft.client.renderer.culling.ClippingHelper;
import net.minecraft.client.renderer.culling.ClippingHelperImpl;
import net.minecraft.client.renderer.culling.ICamera;
import net.minecraft.util.AxisAlignedBB;

public class Frustum
implements ICamera {
    private double xPosition;
    private double yPosition;
    private double zPosition;
    private ClippingHelper clippingHelper;

    @Override
    public boolean isBoundingBoxInFrustum(AxisAlignedBB a) {
        Frustum a2;
        return a2.isBoxInFrustum(a.maxZ, a.minZ, a.maxX, a.minX, a.minY, a.maxY);
    }

    public boolean isBoxInFrustum(double a, double a2, double a3, double a4, double a5, double a6) {
        Frustum a7;
        return a7.clippingHelper.isBoxInFrustum(a - a7.xPosition, a2 - a7.yPosition, a3 - a7.zPosition, a4 - a7.xPosition, a5 - a7.yPosition, a6 - a7.zPosition);
    }

    public Frustum(ClippingHelper clippingHelper) {
        Frustum a;
        a.clippingHelper = clippingHelper;
    }

    public Frustum() {
        a(ClippingHelperImpl.getInstance());
        Frustum a;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void setPosition(double d, double d2, double d3) {
        void a;
        void a2;
        Frustum a3;
        Frustum frustum = a3;
        a3.xPosition = a2;
        frustum.yPosition = a;
        frustum.zPosition = d3;
    }
}

