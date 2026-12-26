/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer;

import net.minecraft.client.renderer.EnumFaceDirection$Constants;
import net.minecraft.client.renderer.EnumFaceDirection$VertexInformation;
import net.minecraft.util.EnumFacing;

public final class EnumFaceDirection
extends Enum {
    private static final EnumFaceDirection[] facings;
    public static final /* enum */ EnumFaceDirection DOWN;
    public static final /* enum */ EnumFaceDirection UP;
    public static final /* enum */ EnumFaceDirection NORTH;
    public static final /* enum */ EnumFaceDirection SOUTH;
    private final EnumFaceDirection$VertexInformation[] vertexInfos;
    private static final EnumFaceDirection[] $VALUES;
    public static final /* enum */ EnumFaceDirection WEST;
    public static final /* enum */ EnumFaceDirection EAST;

    public EnumFaceDirection$VertexInformation func_179025_a(int a) {
        EnumFaceDirection a2;
        return a2.vertexInfos[a];
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private EnumFaceDirection() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        EnumFaceDirection a;
        a.vertexInfos = var3_2;
    }

    public static EnumFaceDirection getFacing(EnumFacing a) {
        return facings[a.getFrontOffsetY()];
    }

    public static EnumFaceDirection[] values() {
        return (EnumFaceDirection[])$VALUES.clone();
    }

    static {
        EnumFaceDirection$VertexInformation[] enumFaceDirection$VertexInformationArray = new EnumFaceDirection$VertexInformation[4];
        enumFaceDirection$VertexInformationArray[0] = new EnumFaceDirection$VertexInformation(EnumFaceDirection$Constants.EAST_INDEX, EnumFaceDirection$Constants.DOWN_INDEX, EnumFaceDirection$Constants.UP_INDEX, null);
        enumFaceDirection$VertexInformationArray[1] = new EnumFaceDirection$VertexInformation(EnumFaceDirection$Constants.EAST_INDEX, EnumFaceDirection$Constants.DOWN_INDEX, EnumFaceDirection$Constants.SOUTH_INDEX, null);
        enumFaceDirection$VertexInformationArray[2] = new EnumFaceDirection$VertexInformation(EnumFaceDirection$Constants.NORTH_INDEX, EnumFaceDirection$Constants.DOWN_INDEX, EnumFaceDirection$Constants.SOUTH_INDEX, null);
        enumFaceDirection$VertexInformationArray[3] = new EnumFaceDirection$VertexInformation(EnumFaceDirection$Constants.NORTH_INDEX, EnumFaceDirection$Constants.DOWN_INDEX, EnumFaceDirection$Constants.UP_INDEX, null);
        WEST = new EnumFaceDirection("DOWN", 0, enumFaceDirection$VertexInformationArray);
        EnumFaceDirection$VertexInformation[] enumFaceDirection$VertexInformationArray2 = new EnumFaceDirection$VertexInformation[4];
        enumFaceDirection$VertexInformationArray2[0] = new EnumFaceDirection$VertexInformation(EnumFaceDirection$Constants.EAST_INDEX, EnumFaceDirection$Constants.WEST_INDEX, EnumFaceDirection$Constants.SOUTH_INDEX, null);
        enumFaceDirection$VertexInformationArray2[1] = new EnumFaceDirection$VertexInformation(EnumFaceDirection$Constants.EAST_INDEX, EnumFaceDirection$Constants.WEST_INDEX, EnumFaceDirection$Constants.UP_INDEX, null);
        enumFaceDirection$VertexInformationArray2[2] = new EnumFaceDirection$VertexInformation(EnumFaceDirection$Constants.NORTH_INDEX, EnumFaceDirection$Constants.WEST_INDEX, EnumFaceDirection$Constants.UP_INDEX, null);
        enumFaceDirection$VertexInformationArray2[3] = new EnumFaceDirection$VertexInformation(EnumFaceDirection$Constants.NORTH_INDEX, EnumFaceDirection$Constants.WEST_INDEX, EnumFaceDirection$Constants.SOUTH_INDEX, null);
        DOWN = new EnumFaceDirection("UP", 1, enumFaceDirection$VertexInformationArray2);
        EnumFaceDirection$VertexInformation[] enumFaceDirection$VertexInformationArray3 = new EnumFaceDirection$VertexInformation[4];
        enumFaceDirection$VertexInformationArray3[0] = new EnumFaceDirection$VertexInformation(EnumFaceDirection$Constants.NORTH_INDEX, EnumFaceDirection$Constants.WEST_INDEX, EnumFaceDirection$Constants.SOUTH_INDEX, null);
        enumFaceDirection$VertexInformationArray3[1] = new EnumFaceDirection$VertexInformation(EnumFaceDirection$Constants.NORTH_INDEX, EnumFaceDirection$Constants.DOWN_INDEX, EnumFaceDirection$Constants.SOUTH_INDEX, null);
        enumFaceDirection$VertexInformationArray3[2] = new EnumFaceDirection$VertexInformation(EnumFaceDirection$Constants.EAST_INDEX, EnumFaceDirection$Constants.DOWN_INDEX, EnumFaceDirection$Constants.SOUTH_INDEX, null);
        enumFaceDirection$VertexInformationArray3[3] = new EnumFaceDirection$VertexInformation(EnumFaceDirection$Constants.EAST_INDEX, EnumFaceDirection$Constants.WEST_INDEX, EnumFaceDirection$Constants.SOUTH_INDEX, null);
        SOUTH = new EnumFaceDirection("NORTH", 2, enumFaceDirection$VertexInformationArray3);
        EnumFaceDirection$VertexInformation[] enumFaceDirection$VertexInformationArray4 = new EnumFaceDirection$VertexInformation[4];
        enumFaceDirection$VertexInformationArray4[0] = new EnumFaceDirection$VertexInformation(EnumFaceDirection$Constants.EAST_INDEX, EnumFaceDirection$Constants.WEST_INDEX, EnumFaceDirection$Constants.UP_INDEX, null);
        enumFaceDirection$VertexInformationArray4[1] = new EnumFaceDirection$VertexInformation(EnumFaceDirection$Constants.EAST_INDEX, EnumFaceDirection$Constants.DOWN_INDEX, EnumFaceDirection$Constants.UP_INDEX, null);
        enumFaceDirection$VertexInformationArray4[2] = new EnumFaceDirection$VertexInformation(EnumFaceDirection$Constants.NORTH_INDEX, EnumFaceDirection$Constants.DOWN_INDEX, EnumFaceDirection$Constants.UP_INDEX, null);
        enumFaceDirection$VertexInformationArray4[3] = new EnumFaceDirection$VertexInformation(EnumFaceDirection$Constants.NORTH_INDEX, EnumFaceDirection$Constants.WEST_INDEX, EnumFaceDirection$Constants.UP_INDEX, null);
        EAST = new EnumFaceDirection("SOUTH", 3, enumFaceDirection$VertexInformationArray4);
        EnumFaceDirection$VertexInformation[] enumFaceDirection$VertexInformationArray5 = new EnumFaceDirection$VertexInformation[4];
        enumFaceDirection$VertexInformationArray5[0] = new EnumFaceDirection$VertexInformation(EnumFaceDirection$Constants.EAST_INDEX, EnumFaceDirection$Constants.WEST_INDEX, EnumFaceDirection$Constants.SOUTH_INDEX, null);
        enumFaceDirection$VertexInformationArray5[1] = new EnumFaceDirection$VertexInformation(EnumFaceDirection$Constants.EAST_INDEX, EnumFaceDirection$Constants.DOWN_INDEX, EnumFaceDirection$Constants.SOUTH_INDEX, null);
        enumFaceDirection$VertexInformationArray5[2] = new EnumFaceDirection$VertexInformation(EnumFaceDirection$Constants.EAST_INDEX, EnumFaceDirection$Constants.DOWN_INDEX, EnumFaceDirection$Constants.UP_INDEX, null);
        enumFaceDirection$VertexInformationArray5[3] = new EnumFaceDirection$VertexInformation(EnumFaceDirection$Constants.EAST_INDEX, EnumFaceDirection$Constants.WEST_INDEX, EnumFaceDirection$Constants.UP_INDEX, null);
        UP = new EnumFaceDirection("WEST", 4, enumFaceDirection$VertexInformationArray5);
        EnumFaceDirection$VertexInformation[] enumFaceDirection$VertexInformationArray6 = new EnumFaceDirection$VertexInformation[4];
        enumFaceDirection$VertexInformationArray6[0] = new EnumFaceDirection$VertexInformation(EnumFaceDirection$Constants.NORTH_INDEX, EnumFaceDirection$Constants.WEST_INDEX, EnumFaceDirection$Constants.UP_INDEX, null);
        enumFaceDirection$VertexInformationArray6[1] = new EnumFaceDirection$VertexInformation(EnumFaceDirection$Constants.NORTH_INDEX, EnumFaceDirection$Constants.DOWN_INDEX, EnumFaceDirection$Constants.UP_INDEX, null);
        enumFaceDirection$VertexInformationArray6[2] = new EnumFaceDirection$VertexInformation(EnumFaceDirection$Constants.NORTH_INDEX, EnumFaceDirection$Constants.DOWN_INDEX, EnumFaceDirection$Constants.SOUTH_INDEX, null);
        enumFaceDirection$VertexInformationArray6[3] = new EnumFaceDirection$VertexInformation(EnumFaceDirection$Constants.NORTH_INDEX, EnumFaceDirection$Constants.WEST_INDEX, EnumFaceDirection$Constants.SOUTH_INDEX, null);
        NORTH = new EnumFaceDirection("EAST", 5, enumFaceDirection$VertexInformationArray6);
        EnumFaceDirection[] enumFaceDirectionArray = new EnumFaceDirection[6];
        enumFaceDirectionArray[0] = WEST;
        enumFaceDirectionArray[1] = DOWN;
        enumFaceDirectionArray[2] = SOUTH;
        enumFaceDirectionArray[3] = EAST;
        enumFaceDirectionArray[4] = UP;
        enumFaceDirectionArray[5] = NORTH;
        $VALUES = enumFaceDirectionArray;
        facings = new EnumFaceDirection[6];
        EnumFaceDirection.facings[EnumFaceDirection$Constants.DOWN_INDEX] = WEST;
        EnumFaceDirection.facings[EnumFaceDirection$Constants.WEST_INDEX] = DOWN;
        EnumFaceDirection.facings[EnumFaceDirection$Constants.SOUTH_INDEX] = SOUTH;
        EnumFaceDirection.facings[EnumFaceDirection$Constants.UP_INDEX] = EAST;
        EnumFaceDirection.facings[EnumFaceDirection$Constants.EAST_INDEX] = UP;
        EnumFaceDirection.facings[EnumFaceDirection$Constants.NORTH_INDEX] = NORTH;
    }

    public static EnumFaceDirection valueOf(String a) {
        return Enum.valueOf(EnumFaceDirection.class, a);
    }
}

