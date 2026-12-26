/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.lwjgl.opengl.GL11
 */
package net.minecraft.client.renderer;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.nio.ShortBuffer;
import java.util.Arrays;
import java.util.BitSet;
import net.minecraft.client.renderer.GLAllocation;
import net.minecraft.client.renderer.WorldRenderer$1;
import net.minecraft.client.renderer.WorldRenderer$2;
import net.minecraft.client.renderer.WorldRenderer$State;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraft.client.renderer.vertex.VertexFormatElement;
import net.minecraft.client.renderer.vertex.VertexFormatElement$EnumUsage;
import net.minecraft.util.EnumWorldBlockLayer;
import net.minecraft.util.MathHelper;
import org.apache.logging.log4j.LogManager;
import org.lwjgl.opengl.GL11;
import today.flux.misc.Class655;
import today.flux.utility.SystemInfo;

public class WorldRenderer {
    private ByteBuffer byteBuffer;
    private TextureAtlasSprite[] array;
    private VertexFormat vertexFormat;
    private IntBuffer rawIntBuffer;
    private boolean noColor;
    private int vertexCount;
    private TextureAtlasSprite textureAtlasSprite;
    private int vertexFormatIndex;
    private boolean[] array2;
    private boolean isDrawing;
    private EnumWorldBlockLayer enumWorldBlockLayer;
    private double xOffset;
    private double yOffset;
    private double zOffset;
    private int drawMode;
    private ShortBuffer rawShortBuffer;
    private FloatBuffer rawFloatBuffer;
    private VertexFormatElement vertexFormatElement;

    /*
     * WARNING - void declaration
     */
    public void setVertexState(WorldRenderer$State worldRenderer$State) {
        void a;
        WorldRenderer a2;
        WorldRenderer worldRenderer = a2;
        worldRenderer.rawIntBuffer.clear();
        worldRenderer.putColor4(worldRenderer$State.getRawBuffer().length);
        void v1 = a;
        a2.rawIntBuffer.put(v1.getRawBuffer());
        a2.drawMode = a.getVertexCount();
        WorldRenderer worldRenderer2 = a2;
        worldRenderer2.vertexFormat = new VertexFormat(a.getVertexFormat());
        if (WorldRenderer$State.getArray((WorldRenderer$State)v1) != null) {
            if (a2.array == null) {
                a2.array = new TextureAtlasSprite[a2.getVertexCount()];
            }
            TextureAtlasSprite[] a3 = WorldRenderer$State.getArray((WorldRenderer$State)a);
            System.arraycopy(a3, 0, a2.array, 0, a3.length);
            return;
        }
        a2.array = null;
    }

    /*
     * WARNING - void declaration
     */
    public void putPosition(double d, double d2, double d3) {
        void a;
        void a2;
        WorldRenderer a3;
        WorldRenderer worldRenderer = a3;
        a3.zOffset = a2;
        worldRenderer.xOffset = a;
        worldRenderer.yOffset = d3;
    }

    private static float func_181665_a(FloatBuffer a, float a2, float a3, float a4, int a5, int a6) {
        FloatBuffer floatBuffer = a;
        float a7 = floatBuffer.get(a6 + a5 * 0 + 0);
        float a8 = floatBuffer.get(a6 + a5 * 0 + 1);
        float a9 = floatBuffer.get(a6 + a5 * 0 + 2);
        float a10 = floatBuffer.get(a6 + a5 * 1 + 0);
        float a11 = floatBuffer.get(a6 + a5 * 1 + 1);
        float a12 = floatBuffer.get(a6 + a5 * 1 + 2);
        float a13 = floatBuffer.get(a6 + a5 * 2 + 0);
        float a14 = floatBuffer.get(a6 + a5 * 2 + 1);
        float a15 = floatBuffer.get(a6 + a5 * 2 + 2);
        float a16 = floatBuffer.get(a6 + a5 * 3 + 0);
        float a17 = floatBuffer.get(a6 + a5 * 3 + 1);
        float a18 = floatBuffer.get(a6 + a5 * 3 + 2);
        float a19 = (a7 + a10 + a13 + a16) * 0.25f - a2;
        float a20 = (a8 + a11 + a14 + a17) * 0.25f - a3;
        float a21 = (a9 + a12 + a15 + a18) * 0.25f - a4;
        float f = a19;
        float f2 = a20;
        float f3 = a21;
        return f * f + f2 * f2 + f3 * f3;
    }

    public WorldRenderer tex(double a, double a2) {
        WorldRenderer worldRenderer;
        WorldRenderer a3;
        if (a3.textureAtlasSprite != null && a3.array != null) {
            WorldRenderer worldRenderer2 = a3;
            a = worldRenderer2.textureAtlasSprite.method3189((float)a);
            a2 = worldRenderer2.textureAtlasSprite.method3196((float)a2);
            worldRenderer2.array[a3.drawMode / 4] = a3.textureAtlasSprite;
        }
        WorldRenderer worldRenderer3 = a3;
        WorldRenderer worldRenderer4 = a3;
        int a4 = worldRenderer3.drawMode * worldRenderer3.vertexFormat.getNextOffset() + worldRenderer4.vertexFormat.func_181720_d(worldRenderer4.vertexCount);
        switch (WorldRenderer$2.field_181661_a[a3.vertexFormatElement.getType().ordinal()]) {
            case 1: {
                WorldRenderer worldRenderer5 = a3;
                while (false) {
                }
                worldRenderer = worldRenderer5;
                worldRenderer5.byteBuffer.putFloat(a4, (float)a);
                a3.byteBuffer.putFloat(a4 + 4, (float)a2);
                break;
            }
            case 2: 
            case 3: {
                WorldRenderer worldRenderer6 = a3;
                worldRenderer = worldRenderer6;
                worldRenderer6.byteBuffer.putInt(a4, (int)a);
                a3.byteBuffer.putInt(a4 + 4, (int)a2);
                break;
            }
            case 4: 
            case 5: {
                WorldRenderer worldRenderer7 = a3;
                worldRenderer = worldRenderer7;
                worldRenderer7.byteBuffer.putShort(a4, (short)a2);
                a3.byteBuffer.putShort(a4 + 2, (short)a);
                break;
            }
            case 6: 
            case 7: {
                a3.byteBuffer.put(a4, (byte)a2);
                a3.byteBuffer.put(a4 + 1, (byte)a);
            }
            default: {
                worldRenderer = a3;
            }
        }
        worldRenderer.finishDrawing();
        return a3;
    }

    public void sortVertexData(float a, float a2, float a3) {
        int a4;
        int a5;
        int a6;
        int a7;
        int a8;
        WorldRenderer a9;
        int a10 = a9.drawMode / 4;
        float[] a11 = new float[a10];
        int n = a8 = 0;
        while (n < a10) {
            int n2 = a8;
            float f = WorldRenderer.func_181665_a(a9.rawFloatBuffer, (float)((double)a + a9.zOffset), (float)((double)a2 + a9.xOffset), (float)((double)a3 + a9.yOffset), a9.vertexFormat.getNormalOffset(), a8 * a9.vertexFormat.getNextOffset());
            a11[n2] = f;
            n = ++a8;
        }
        Integer[] a22 = new Integer[a10];
        int n3 = a7 = 0;
        while (n3 < a22.length) {
            int n4 = a7++;
            a22[n4] = n4;
            n3 = a7;
        }
        Arrays.sort(a22, new WorldRenderer$1(a9, a11));
        BitSet a32 = new BitSet();
        int a12 = a9.vertexFormat.getNextOffset();
        int[] a13 = new int[a12];
        int a14 = 0;
        BitSet bitSet = a32;
        while ((a14 = bitSet.nextClearBit(a14)) < a22.length) {
            a6 = a22[a14];
            if (a6 != a14) {
                a9.rawIntBuffer.limit(a6 * a12 + a12);
                a9.rawIntBuffer.position(a6 * a12);
                a9.rawIntBuffer.get(a13);
                a5 = a6;
                int n5 = a22[a6];
                int n6 = a5;
                while (n6 != a14) {
                    a9.rawIntBuffer.limit((int)(a4 * a12 + a12));
                    a9.rawIntBuffer.position(a4 * a12);
                    WorldRenderer worldRenderer = a9;
                    IntBuffer a15 = worldRenderer.rawIntBuffer.slice();
                    worldRenderer.rawIntBuffer.limit(a5 * a12 + a12);
                    a9.rawIntBuffer.position(a5 * a12);
                    a9.rawIntBuffer.put(a15);
                    a32.set(a5);
                    a5 = a4;
                    a4 = a22[a4];
                    n6 = a5;
                }
                a9.rawIntBuffer.limit(a14 * a12 + a12);
                a9.rawIntBuffer.position(a14 * a12);
                a9.rawIntBuffer.put(a13);
            }
            BitSet bitSet2 = a32;
            bitSet = bitSet2;
            bitSet2.set(a14++);
        }
        if (a9.array != null) {
            TextureAtlasSprite[] a16 = new TextureAtlasSprite[a9.drawMode / 4];
            a6 = a9.vertexFormat.getNormalOffset() / 4 * 4;
            int n7 = a5 = 0;
            while (n7 < a22.length) {
                a4 = a22[a5];
                a16[a5++] = a9.array[a4];
                n7 = a5;
            }
            System.arraycopy(a16, 0, a9.array, 0, a16.length);
        }
    }

    public void putColorMultiplier(float a, float a2, float a3, int a4) {
        WorldRenderer a5;
        WorldRenderer worldRenderer = a5;
        int a6 = worldRenderer.getColorIndex(a4);
        int a7 = MathHelper.clamp_int((int)(a * 255.0f), 0, 255);
        int a8 = MathHelper.clamp_int((int)(a2 * 255.0f), 0, 255);
        int a9 = MathHelper.clamp_int((int)(a3 * 255.0f), 0, 255);
        worldRenderer.putColorRGBA(a6, a7, a8, a9, 255);
    }

    private int method154(TextureAtlasSprite a, int a2) {
        int a3;
        WorldRenderer a4;
        GL11.glBindTexture((int)3553, (int)a.intValue4);
        int a5 = -1;
        int a6 = -1;
        int a7 = a4.drawMode / 4;
        int n = a3 = a2;
        while (n < a7) {
            if (a4.array[a3] == a) {
                if (a6 < 0) {
                    a6 = a3;
                }
            } else if (a6 >= 0) {
                WorldRenderer worldRenderer = a4;
                worldRenderer.method162(a6, a3);
                if (worldRenderer.enumWorldBlockLayer == EnumWorldBlockLayer.TRANSLUCENT) {
                    return a3;
                }
                a6 = -1;
                if (a5 < 0) {
                    a5 = a3;
                }
            }
            n = ++a3;
        }
        if (a6 >= 0) {
            a4.method162(a6, a7);
        }
        if (a5 < 0) {
            a5 = a7;
        }
        return a5;
    }

    public boolean method155() {
        WorldRenderer a;
        if (a.array != null) {
            return true;
        }
        return false;
    }

    public WorldRenderer(int a) {
        WorldRenderer a2;
        WorldRenderer worldRenderer = a2;
        WorldRenderer worldRenderer2 = a2;
        a2.enumWorldBlockLayer = null;
        worldRenderer2.array2 = new boolean[256];
        worldRenderer2.array = null;
        a2.textureAtlasSprite = null;
        worldRenderer.byteBuffer = GLAllocation.createDirectByteBuffer(a * 4);
        worldRenderer.rawIntBuffer = a2.byteBuffer.asIntBuffer();
        worldRenderer.rawShortBuffer = worldRenderer.byteBuffer.asShortBuffer();
        worldRenderer.rawFloatBuffer = worldRenderer.byteBuffer.asFloatBuffer();
    }

    public VertexFormat getVertexFormat() {
        WorldRenderer a;
        return a.vertexFormat;
    }

    public WorldRenderer$State getVertexState() {
        WorldRenderer a;
        WorldRenderer worldRenderer = a;
        this.rawIntBuffer.rewind();
        int a2 = worldRenderer.getBufferSize();
        worldRenderer.rawIntBuffer.limit(a2);
        int[] a3 = new int[a2];
        a.rawIntBuffer.get(a3);
        WorldRenderer worldRenderer2 = a;
        worldRenderer2.rawIntBuffer.limit(worldRenderer2.rawIntBuffer.capacity());
        a.rawIntBuffer.position(a2);
        TextureAtlasSprite[] a4 = null;
        if (worldRenderer.array != null) {
            int a5 = a.drawMode / 4;
            a4 = new TextureAtlasSprite[a5];
            System.arraycopy(a.array, 0, a4, 0, a5);
        }
        int[] nArray = a3;
        return new WorldRenderer$State(a, a3, new VertexFormat(a.vertexFormat), a4);
    }

    private int getBufferSize() {
        WorldRenderer a;
        WorldRenderer worldRenderer = a;
        return worldRenderer.drawMode * worldRenderer.vertexFormat.getNormalOffset();
    }

    public WorldRenderer lightmap(int a, int a2) {
        WorldRenderer worldRenderer;
        WorldRenderer a3;
        WorldRenderer worldRenderer2 = a3;
        WorldRenderer worldRenderer3 = a3;
        int a4 = worldRenderer2.drawMode * worldRenderer2.vertexFormat.getNextOffset() + worldRenderer3.vertexFormat.func_181720_d(worldRenderer3.vertexCount);
        switch (WorldRenderer$2.field_181661_a[a3.vertexFormatElement.getType().ordinal()]) {
            case 1: {
                WorldRenderer worldRenderer4 = a3;
                while (false) {
                }
                worldRenderer = worldRenderer4;
                worldRenderer4.byteBuffer.putFloat(a4, a);
                a3.byteBuffer.putFloat(a4 + 4, a2);
                break;
            }
            case 2: 
            case 3: {
                WorldRenderer worldRenderer5 = a3;
                worldRenderer = worldRenderer5;
                worldRenderer5.byteBuffer.putInt(a4, a);
                a3.byteBuffer.putInt(a4 + 4, a2);
                break;
            }
            case 4: 
            case 5: {
                WorldRenderer worldRenderer6 = a3;
                worldRenderer = worldRenderer6;
                worldRenderer6.byteBuffer.putShort(a4, (short)a2);
                a3.byteBuffer.putShort(a4 + 2, (short)a);
                break;
            }
            case 6: 
            case 7: {
                a3.byteBuffer.put(a4, (byte)a2);
                a3.byteBuffer.put(a4 + 1, (byte)a);
            }
            default: {
                worldRenderer = a3;
            }
        }
        worldRenderer.finishDrawing();
        return a3;
    }

    public void method156(TextureAtlasSprite a) {
        WorldRenderer a2;
        if (a2.array != null) {
            WorldRenderer worldRenderer = a2;
            int a3 = worldRenderer.drawMode / 4;
            worldRenderer.array[a3 - 1] = a;
        }
    }

    private int getColorIndex(int a) {
        WorldRenderer a2;
        return ((a2.drawMode - a) * a2.vertexFormat.getNextOffset() + a2.vertexFormat.getColorOffset()) / 4;
    }

    public WorldRenderer color(float a, float a2, float a3, float a4) {
        WorldRenderer a5;
        return a5.color((int)(a * 255.0f), (int)(a2 * 255.0f), (int)(a3 * 255.0f), (int)(a4 * 255.0f));
    }

    public WorldRenderer pos(double a, double a2, double a3) {
        WorldRenderer worldRenderer;
        WorldRenderer a4;
        WorldRenderer worldRenderer2 = a4;
        WorldRenderer worldRenderer3 = a4;
        int a5 = worldRenderer2.drawMode * worldRenderer2.vertexFormat.getNextOffset() + worldRenderer3.vertexFormat.func_181720_d(worldRenderer3.vertexCount);
        switch (WorldRenderer$2.field_181661_a[a4.vertexFormatElement.getType().ordinal()]) {
            case 1: {
                WorldRenderer worldRenderer4 = a4;
                while (false) {
                }
                worldRenderer = worldRenderer4;
                worldRenderer4.byteBuffer.putFloat(a5, (float)(a + a4.zOffset));
                a4.byteBuffer.putFloat(a5 + 4, (float)(a2 + a4.xOffset));
                a4.byteBuffer.putFloat(a5 + 8, (float)(a3 + a4.yOffset));
                break;
            }
            case 2: 
            case 3: {
                WorldRenderer worldRenderer5 = a4;
                worldRenderer = worldRenderer5;
                worldRenderer5.byteBuffer.putInt(a5, Float.floatToRawIntBits((float)(a + a4.zOffset)));
                a4.byteBuffer.putInt(a5 + 4, Float.floatToRawIntBits((float)(a2 + a4.xOffset)));
                a4.byteBuffer.putInt(a5 + 8, Float.floatToRawIntBits((float)(a3 + a4.yOffset)));
                break;
            }
            case 4: 
            case 5: {
                WorldRenderer worldRenderer6 = a4;
                worldRenderer = worldRenderer6;
                worldRenderer6.byteBuffer.putShort(a5, (short)(a + a4.zOffset));
                a4.byteBuffer.putShort(a5 + 2, (short)(a2 + a4.xOffset));
                a4.byteBuffer.putShort(a5 + 4, (short)(a3 + a4.yOffset));
                break;
            }
            case 6: 
            case 7: {
                a4.byteBuffer.put(a5, (byte)(a + a4.zOffset));
                a4.byteBuffer.put(a5 + 1, (byte)(a2 + a4.xOffset));
                a4.byteBuffer.put(a5 + 2, (byte)(a3 + a4.yOffset));
            }
            default: {
                worldRenderer = a4;
            }
        }
        worldRenderer.finishDrawing();
        return a4;
    }

    private int getVertexCount() {
        WorldRenderer a;
        return a.rawIntBuffer.capacity() * 4 / (a.vertexFormat.getNormalOffset() * 4);
    }

    public static String method157(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getMethodName()).insert(0, stackTraceElement.getClassName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = 1;
        int cfr_ignored_0 = (3 ^ 5) << 4 ^ (3 << 2 ^ 3);
        int n5 = (2 ^ 5) << 4 ^ 3;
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

    public void setEnumWorldBlockLayer(EnumWorldBlockLayer a) {
        a.enumWorldBlockLayer = a;
    }

    public void reset() {
        WorldRenderer a;
        if (a.array != null) {
            int a2;
            int a3 = SystemInfo.method2588().getTextureMapBlocks().method1971();
            if (a.array2.length <= a3) {
                a.array2 = new boolean[a3 + 1];
            }
            Arrays.fill(a.array2, 0 != 0);
            int a4 = 0;
            int a5 = -1;
            int a6 = a.drawMode / 4;
            int n = a2 = 0;
            while (n < a6) {
                int a7;
                TextureAtlasSprite a8 = a.array[a2];
                if (a8 != null && !a.array2[a7 = a8.getOriginX()]) {
                    if (a8 == Class655.textureAtlasSprite14) {
                        if (a5 < 0) {
                            a5 = a2;
                        }
                    } else {
                        WorldRenderer worldRenderer = a;
                        ++a4;
                        a2 = worldRenderer.method154(a8, a2) - 1;
                        if (worldRenderer.enumWorldBlockLayer != EnumWorldBlockLayer.TRANSLUCENT) {
                            a.array2[a7] = true;
                        }
                    }
                }
                n = ++a2;
            }
            if (a5 >= 0) {
                ++a4;
                a.method154(Class655.textureAtlasSprite14, a5);
            }
            if (a4 > 0) {
                // empty if block
            }
        }
    }

    public void growBuffer(int a) {
        int a2;
        int n = a2 = 0;
        while (true) {
            WorldRenderer a3;
            if (n >= 4) break;
            int n2 = a2++;
            a3.putColor(a, n2 + 1);
            n = a2;
        }
    }

    private void putColor(int a, int a2) {
        WorldRenderer a3;
        WorldRenderer worldRenderer = a3;
        int a4 = worldRenderer.getColorIndex(a2);
        int a5 = a >> 16 & 0xFF;
        int a6 = a >> 8 & 0xFF;
        int a7 = a & 0xFF;
        int a8 = a >> 24 & 0xFF;
        worldRenderer.putColorRGBA(a4, a5, a6, a7, a8);
    }

    public void noColor() {
        WorldRenderer a;
        WorldRenderer worldRenderer = a;
        ++worldRenderer.drawMode;
        worldRenderer.putColor4(worldRenderer.vertexFormat.getNormalOffset());
    }

    private void putColorRGBA(int a, int a2, int a3, int a4, int a5) {
        WorldRenderer a6;
        if (ByteOrder.nativeOrder() == ByteOrder.LITTLE_ENDIAN) {
            a6.rawIntBuffer.put(a, a5 << 24 | a4 << 16 | a3 << 8 | a2);
            return;
        }
        a6.rawIntBuffer.put(a, a2 << 24 | a3 << 16 | a4 << 8 | a5);
    }

    /*
     * WARNING - void declaration
     */
    public void putNormal(float a, float a2, float a3) {
        void a4;
        WorldRenderer a5;
        int a6 = (byte)(a * 127.0f) & 0xFF;
        int a7 = (byte)(a2 * 127.0f) & 0xFF;
        int a8 = (byte)(a3 * 127.0f) & 0xFF;
        int n = a6 | a7 << 8 | a8 << 16;
        WorldRenderer worldRenderer = a5;
        int a9 = worldRenderer.vertexFormat.getNextOffset() >> 2;
        WorldRenderer worldRenderer2 = a5;
        int a10 = (worldRenderer.drawMode - 4) * a9 + worldRenderer2.vertexFormat.func_181719_f() / 4;
        worldRenderer2.rawIntBuffer.put(a10, (int)a4);
        a5.rawIntBuffer.put(a10 + a9, (int)a4);
        a5.rawIntBuffer.put(a10 + a9 * 2, (int)a4);
        a5.rawIntBuffer.put(a10 + a9 * 3, (int)a4);
    }

    public void putColorRGB_F4(float a, float a2, float a3) {
        int a4;
        int n = a4 = 0;
        while (true) {
            WorldRenderer a5;
            if (n >= 4) break;
            int n2 = a4++;
            a5.putColorMultiplier(a, a2, a3, n2 + 1);
            n = a4;
        }
    }

    public WorldRenderer color(int a, int a2, int a3, int a4) {
        WorldRenderer worldRenderer;
        WorldRenderer a5;
        if (a5.noColor) {
            return a5;
        }
        WorldRenderer worldRenderer2 = a5;
        WorldRenderer worldRenderer3 = a5;
        int a6 = worldRenderer2.drawMode * worldRenderer2.vertexFormat.getNextOffset() + worldRenderer3.vertexFormat.func_181720_d(worldRenderer3.vertexCount);
        switch (WorldRenderer$2.field_181661_a[a5.vertexFormatElement.getType().ordinal()]) {
            case 1: {
                WorldRenderer worldRenderer4 = a5;
                while (false) {
                }
                worldRenderer = worldRenderer4;
                worldRenderer4.byteBuffer.putFloat(a6, (float)a / 255.0f);
                a5.byteBuffer.putFloat(a6 + 4, (float)a2 / 255.0f);
                a5.byteBuffer.putFloat(a6 + 8, (float)a3 / 255.0f);
                a5.byteBuffer.putFloat(a6 + 12, (float)a4 / 255.0f);
                break;
            }
            case 2: 
            case 3: {
                WorldRenderer worldRenderer5 = a5;
                worldRenderer = worldRenderer5;
                worldRenderer5.byteBuffer.putFloat(a6, a);
                a5.byteBuffer.putFloat(a6 + 4, a2);
                a5.byteBuffer.putFloat(a6 + 8, a3);
                a5.byteBuffer.putFloat(a6 + 12, a4);
                break;
            }
            case 4: 
            case 5: {
                WorldRenderer worldRenderer6 = a5;
                worldRenderer = worldRenderer6;
                worldRenderer6.byteBuffer.putShort(a6, (short)a);
                a5.byteBuffer.putShort(a6 + 2, (short)a2);
                a5.byteBuffer.putShort(a6 + 4, (short)a3);
                a5.byteBuffer.putShort(a6 + 6, (short)a4);
                break;
            }
            case 6: 
            case 7: {
                if (ByteOrder.nativeOrder() == ByteOrder.LITTLE_ENDIAN) {
                    ByteBuffer byteBuffer = a5.byteBuffer.put(a6, (byte)a);
                    WorldRenderer worldRenderer7 = a5;
                    a5.byteBuffer.put(a6 + 1, (byte)a2);
                    worldRenderer = worldRenderer7;
                    worldRenderer7.byteBuffer.put(a6 + 2, (byte)a3);
                    a5.byteBuffer.put(a6 + 3, (byte)a4);
                    break;
                }
                a5.byteBuffer.put(a6, (byte)a4);
                a5.byteBuffer.put(a6 + 1, (byte)a3);
                a5.byteBuffer.put(a6 + 2, (byte)a2);
                a5.byteBuffer.put(a6 + 3, (byte)a);
            }
            default: {
                worldRenderer = a5;
            }
        }
        worldRenderer.finishDrawing();
        return a5;
    }

    public void begin(int a, VertexFormat a2) {
        WorldRenderer a3;
        if (a3.isDrawing) {
            throw new IllegalStateException("Already building!");
        }
        WorldRenderer worldRenderer = a3;
        a3.isDrawing = true;
        a3.method161();
        a3.vertexFormatIndex = a;
        a3.vertexFormat = a2;
        worldRenderer.vertexFormatElement = a3.vertexFormat.getElement(a3.vertexCount);
        worldRenderer.noColor = false;
        a3.byteBuffer.limit(a3.byteBuffer.capacity());
        if (SystemInfo.method2601()) {
            if (a3.enumWorldBlockLayer != null && a3.array == null) {
                a3.array = new TextureAtlasSprite[a3.getVertexCount()];
                return;
            }
        } else {
            a3.array = null;
        }
    }

    public int getDrawMode() {
        WorldRenderer a;
        return a.drawMode;
    }

    public void endVertex() {
        a.noColor = true;
    }

    public WorldRenderer normal(float a, float a2, float a3) {
        WorldRenderer worldRenderer;
        WorldRenderer a4;
        WorldRenderer worldRenderer2 = a4;
        WorldRenderer worldRenderer3 = a4;
        int a5 = worldRenderer2.drawMode * worldRenderer2.vertexFormat.getNextOffset() + worldRenderer3.vertexFormat.func_181720_d(worldRenderer3.vertexCount);
        switch (WorldRenderer$2.field_181661_a[a4.vertexFormatElement.getType().ordinal()]) {
            case 1: {
                WorldRenderer worldRenderer4 = a4;
                while (false) {
                }
                worldRenderer = worldRenderer4;
                worldRenderer4.byteBuffer.putFloat(a5, a);
                a4.byteBuffer.putFloat(a5 + 4, a2);
                a4.byteBuffer.putFloat(a5 + 8, a3);
                break;
            }
            case 2: 
            case 3: {
                WorldRenderer worldRenderer5 = a4;
                worldRenderer = worldRenderer5;
                worldRenderer5.byteBuffer.putInt(a5, (int)a);
                a4.byteBuffer.putInt(a5 + 4, (int)a2);
                a4.byteBuffer.putInt(a5 + 8, (int)a3);
                break;
            }
            case 4: 
            case 5: {
                WorldRenderer worldRenderer6 = a4;
                worldRenderer = worldRenderer6;
                worldRenderer6.byteBuffer.putShort(a5, (short)((int)a * Short.MAX_VALUE & 0xFFFF));
                a4.byteBuffer.putShort(a5 + 2, (short)((int)a2 * Short.MAX_VALUE & 0xFFFF));
                a4.byteBuffer.putShort(a5 + 4, (short)((int)a3 * Short.MAX_VALUE & 0xFFFF));
                break;
            }
            case 6: 
            case 7: {
                a4.byteBuffer.put(a5, (byte)((int)a * 127 & 0xFF));
                a4.byteBuffer.put(a5 + 1, (byte)((int)a2 * 127 & 0xFF));
                a4.byteBuffer.put(a5 + 2, (byte)((int)a3 * 127 & 0xFF));
            }
            default: {
                worldRenderer = a4;
            }
        }
        worldRenderer.finishDrawing();
        return a4;
    }

    public void method159(TextureAtlasSprite a) {
        WorldRenderer a2;
        if (a2.array != null) {
            a2.textureAtlasSprite = a;
        }
    }

    public ByteBuffer getByteBuffer() {
        WorldRenderer a;
        return a.byteBuffer;
    }

    /*
     * WARNING - void declaration
     */
    public void putBrightness4(int n, int n2, int n3, int n4) {
        void a;
        void a2;
        void a3;
        void a4;
        WorldRenderer a5;
        WorldRenderer worldRenderer = this;
        WorldRenderer worldRenderer2 = a5;
        int a6 = (worldRenderer.drawMode - 4) * worldRenderer2.vertexFormat.getNormalOffset() + a5.vertexFormat.getUvOffsetById(1) / 4;
        int a7 = worldRenderer.vertexFormat.getNextOffset() >> 2;
        worldRenderer2.rawIntBuffer.put(a6, (int)a4);
        a5.rawIntBuffer.put(a6 + a7, (int)a3);
        a5.rawIntBuffer.put(a6 + a7 * 2, (int)a2);
        a5.rawIntBuffer.put(a6 + a7 * 3, (int)a);
    }

    public void nextVertexFormatIndex() {
        WorldRenderer a;
        if (!a.isDrawing) {
            throw new IllegalStateException("Not building!");
        }
        a.isDrawing = false;
        a.byteBuffer.position(0);
        a.byteBuffer.limit(a.getBufferSize() * 4);
    }

    private void finishDrawing() {
        WorldRenderer a;
        WorldRenderer worldRenderer = a;
        ++worldRenderer.vertexCount;
        WorldRenderer worldRenderer2 = a;
        worldRenderer.vertexCount %= worldRenderer2.vertexFormat.hashCode();
        worldRenderer.vertexFormatElement = worldRenderer2.vertexFormat.getElement(a.vertexCount);
        if (worldRenderer.vertexFormatElement.getUsage() == VertexFormatElement$EnumUsage.POSITION) {
            a.finishDrawing();
        }
    }

    public void setTranslation(double a, double a2, double a3) {
        int a4;
        WorldRenderer a5;
        WorldRenderer worldRenderer = a5;
        int a6 = worldRenderer.vertexFormat.getNormalOffset();
        int a7 = (worldRenderer.drawMode - 4) * a6;
        int n = a4 = 0;
        while (true) {
            if (n >= 4) break;
            int a8 = a7 + a4 * a6;
            int a9 = a8 + 1;
            int a10 = a9 + 1;
            int n2 = a8;
            a5.rawIntBuffer.put(n2, Float.floatToRawIntBits((float)(a + a5.zOffset) + Float.intBitsToFloat(a5.rawIntBuffer.get(n2))));
            int n3 = a9;
            a5.rawIntBuffer.put(n3, Float.floatToRawIntBits((float)(a2 + a5.xOffset) + Float.intBitsToFloat(a5.rawIntBuffer.get(n3))));
            int n4 = a10;
            a5.rawIntBuffer.put(n4, Float.floatToRawIntBits((float)(a3 + a5.yOffset) + Float.intBitsToFloat(a5.rawIntBuffer.get(n4))));
            n = ++a4;
        }
    }

    public int getVertexFormatIndex() {
        WorldRenderer a;
        return a.vertexFormatIndex;
    }

    public void method161() {
        WorldRenderer a;
        WorldRenderer worldRenderer = a;
        WorldRenderer worldRenderer2 = a;
        worldRenderer2.drawMode = 0;
        worldRenderer2.vertexFormatElement = null;
        worldRenderer.vertexCount = 0;
        worldRenderer.textureAtlasSprite = null;
    }

    private void putColor4(int a) {
        WorldRenderer a2;
        if (a > a2.rawIntBuffer.remaining()) {
            WorldRenderer worldRenderer = a2;
            int a3 = worldRenderer.byteBuffer.capacity();
            int a4 = a3 % 0x200000;
            WorldRenderer worldRenderer2 = a2;
            int a5 = a4 + (((worldRenderer2.rawIntBuffer.position() + a) * 4 - a4) / 0x200000 + 1) * 0x200000;
            LogManager.getLogger().warn(new StringBuilder().insert(0, "Needed to grow BufferBuilder buffer: Old size ").append(a3).append(" bytes, new size ").append(a5).append(" bytes.").toString());
            int a6 = worldRenderer.rawIntBuffer.position();
            ByteBuffer a7 = GLAllocation.createDirectByteBuffer(a5);
            worldRenderer2.byteBuffer.position(0);
            a7.put(a2.byteBuffer);
            a7.rewind();
            WorldRenderer worldRenderer3 = a2;
            worldRenderer3.byteBuffer = a7;
            worldRenderer3.rawFloatBuffer = worldRenderer3.byteBuffer.asFloatBuffer().asReadOnlyBuffer();
            worldRenderer3.rawIntBuffer = worldRenderer3.byteBuffer.asIntBuffer();
            worldRenderer3.rawIntBuffer.position(a6);
            WorldRenderer worldRenderer4 = a2;
            worldRenderer4.rawShortBuffer = worldRenderer4.byteBuffer.asShortBuffer();
            worldRenderer4.rawShortBuffer.position(a6 << 1);
            if (worldRenderer.array != null) {
                WorldRenderer worldRenderer5 = a2;
                TextureAtlasSprite[] a8 = worldRenderer5.array;
                worldRenderer5.array = new TextureAtlasSprite[worldRenderer5.getVertexCount()];
                System.arraycopy(a8, 0, a2.array, 0, Math.min(a8.length, a2.array.length));
            }
        }
    }

    /*
     * Unable to fully structure code
     */
    public void putColorRGB_F(float a, float a, float a, int a) {
        v0 = a;
        a = v0.getColorIndex(a);
        a = -1;
        if (v0.noColor) ** GOTO lbl51
        a = a.rawIntBuffer.get(a);
        if (ByteOrder.nativeOrder() == ByteOrder.LITTLE_ENDIAN) {
            a = (int)((float)(a & 255) * a);
            a = (int)((float)(a >> 8 & 255) * a);
            a = (int)((float)(a >> 16 & 255) * a);
            a &= -16777216;
            a = a | a << 16 | a << 8 | a;
            v1 = a;
        } else {
            a = (int)((float)(a >> 24 & 255) * a);
            a = (int)((float)(a >> 16 & 255) * a);
            a = (int)((float)(a >> 8 & 255) * a);
            a &= 255;
            a = a | a << 24 | a << 16 | a << 8;
lbl51:
            // 2 sources

            v1 = a;
        }
        v1.rawIntBuffer.put(a, a);
    }

    private void method162(int a, int a2) {
        int a3 = a2 - a;
        if (a3 > 0) {
            WorldRenderer a4;
            int a5 = a * 4;
            int a6 = a3 * 4;
            GL11.glDrawArrays((int)a4.vertexFormatIndex, (int)a5, (int)a6);
        }
    }

    public void addVertexData(int[] a) {
        WorldRenderer a2;
        a2.putColor4(a.length);
        WorldRenderer worldRenderer = a2;
        a2.rawIntBuffer.position(a2.getBufferSize());
        worldRenderer.rawIntBuffer.put(a);
        worldRenderer.drawMode += a.length / a2.vertexFormat.getNormalOffset();
    }
}

