/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.tileentity;

public class TileEntityBeacon$BeamSegment {
    private final float[] colors;
    private int height;

    public float[] getColors() {
        TileEntityBeacon$BeamSegment a;
        return a.colors;
    }

    public void incrementHeight() {
        TileEntityBeacon$BeamSegment a;
        ++a.height;
    }

    public int getHeight() {
        TileEntityBeacon$BeamSegment a;
        return a.height;
    }

    /*
     * WARNING - void declaration
     */
    public TileEntityBeacon$BeamSegment(float[] fArray) {
        void a;
        TileEntityBeacon$BeamSegment a2;
        TileEntityBeacon$BeamSegment tileEntityBeacon$BeamSegment = a2;
        tileEntityBeacon$BeamSegment.colors = a;
        tileEntityBeacon$BeamSegment.height = 1;
    }
}

