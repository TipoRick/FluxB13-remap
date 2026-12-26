/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.lwjgl.BufferUtils
 *  org.lwjgl.util.vector.Matrix4f
 */
package net.minecraft.client.shader;

import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.shader.ShaderManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.BufferUtils;
import org.lwjgl.util.vector.Matrix4f;

public class ShaderUniform {
    private final IntBuffer uniformIntBuffer;
    private final ShaderManager shaderManager;
    private boolean dirty;
    private final String shaderName;
    private int uniformLocation;
    private final int uniformCount;
    private final FloatBuffer uniformFloatBuffer;
    private static final Logger logger;
    private final int uniformType;

    public void set(Matrix4f a) {
        ShaderUniform a2;
        Matrix4f matrix4f = a;
        Matrix4f matrix4f2 = a;
        Matrix4f matrix4f3 = a;
        Matrix4f matrix4f4 = a;
        Matrix4f matrix4f5 = a;
        Matrix4f matrix4f6 = a;
        Matrix4f matrix4f7 = a;
        Matrix4f matrix4f8 = a;
        a2.set(matrix4f.m00, matrix4f.m01, matrix4f2.m02, matrix4f2.m03, matrix4f3.m10, matrix4f3.m11, matrix4f4.m12, matrix4f4.m13, matrix4f5.m20, matrix4f5.m21, matrix4f6.m22, matrix4f6.m23, matrix4f7.m30, matrix4f7.m31, matrix4f8.m32, matrix4f8.m33);
    }

    /*
     * Enabled aggressive block sorting
     */
    private void markDirty() {
        ShaderUniform a;
        switch (a.uniformCount) {
            case 8: {
                OpenGlHelper.glUniformMatrix4(a.uniformLocation, true, a.uniformFloatBuffer);
                return;
            }
            case 9: {
                OpenGlHelper.glUniformMatrix2(a.uniformLocation, true, a.uniformFloatBuffer);
                return;
            }
            case 10: {
                OpenGlHelper.glUniformMatrix3(a.uniformLocation, true, a.uniformFloatBuffer);
                return;
            }
        }
    }

    /*
     * WARNING - void declaration
     */
    public ShaderUniform(String string, int n, int n2, ShaderManager shaderManager) {
        ShaderUniform shaderUniform;
        void a;
        void a2;
        void a3;
        void a4;
        ShaderUniform a5;
        ShaderUniform shaderUniform2 = a5;
        ShaderUniform shaderUniform3 = a5;
        shaderUniform3.shaderName = a4;
        shaderUniform3.uniformType = a3;
        shaderUniform2.uniformCount = a2;
        shaderUniform2.shaderManager = a;
        if (n <= 3) {
            shaderUniform = a5;
            a5.uniformIntBuffer = BufferUtils.createIntBuffer((int)a3);
            a5.uniformFloatBuffer = null;
        } else {
            shaderUniform = a5;
            ShaderUniform shaderUniform4 = a5;
            shaderUniform4.uniformIntBuffer = null;
            shaderUniform4.uniformFloatBuffer = BufferUtils.createFloatBuffer((int)a3);
        }
        shaderUniform.uniformLocation = -1;
        a5.uploadFloatMatrix();
    }

    public static void upload() {
        logger = LogManager.getLogger();
    }

    public void set(float a, float a2) {
        ShaderUniform a3;
        a3.uniformFloatBuffer.position(0);
        a3.uniformFloatBuffer.put(0, a);
        a3.uniformFloatBuffer.put(1, a2);
        a3.uploadFloatMatrix();
    }

    private void uploadInt() {
        ShaderUniform a;
        switch (a.uniformCount) {
            case 0: {
                ShaderUniform shaderUniform = a;
                while (false) {
                }
                OpenGlHelper.glUniform2(shaderUniform.uniformLocation, shaderUniform.uniformIntBuffer);
                return;
            }
            case 1: {
                ShaderUniform shaderUniform = a;
                OpenGlHelper.glUniform1(shaderUniform.uniformLocation, shaderUniform.uniformIntBuffer);
                return;
            }
            case 2: {
                ShaderUniform shaderUniform = a;
                OpenGlHelper.glUniform4(shaderUniform.uniformLocation, shaderUniform.uniformIntBuffer);
                return;
            }
            case 3: {
                ShaderUniform shaderUniform = a;
                OpenGlHelper.glUniform3(shaderUniform.uniformLocation, shaderUniform.uniformIntBuffer);
                return;
            }
        }
        logger.warn(new StringBuilder().insert(0, "Uniform.upload called, but count value (").append(a.uniformType).append(") is  not in the range of 1 to 4. Ignoring.").toString());
    }

    public void set(float a, float a2, float a3, float a4) {
        ShaderUniform a5;
        ShaderUniform shaderUniform = a5;
        shaderUniform.uniformFloatBuffer.position(0);
        if (shaderUniform.uniformCount >= 4) {
            a5.uniformFloatBuffer.put(0, a);
        }
        if (a5.uniformCount >= 5) {
            a5.uniformFloatBuffer.put(1, a2);
        }
        if (a5.uniformCount >= 6) {
            a5.uniformFloatBuffer.put(2, a3);
        }
        if (a5.uniformCount >= 7) {
            a5.uniformFloatBuffer.put(3, a4);
        }
        a5.uploadFloatMatrix();
    }

    public static int parseType(String a) {
        int a2 = -1;
        if (a.equals("int")) {
            a2 = 0;
            return 0;
        }
        if (a.equals("float")) {
            a2 = 4;
            return 4;
        }
        if (a.startsWith("matrix")) {
            if (a.endsWith("2x2")) {
                a2 = 8;
                return 8;
            }
            if (a.endsWith("3x3")) {
                a2 = 9;
                return 9;
            }
            if (a.endsWith("4x4")) {
                a2 = 10;
            }
        }
        return a2;
    }

    public void set(float a) {
        ShaderUniform a2;
        a2.uniformFloatBuffer.position(0);
        a2.uniformFloatBuffer.put(0, a);
        a2.uploadFloatMatrix();
    }

    public void uploadFloat() {
        ShaderUniform a;
        if (!a.dirty) {
            // empty if block
        }
        a.dirty = false;
        if (a.uniformCount <= 3) {
            a.uploadInt();
            return;
        }
        if (a.uniformCount <= 7) {
            a.<clinit>();
            return;
        }
        if (a.uniformCount > 10) {
            logger.warn(new StringBuilder().insert(0, "Uniform.upload called, but type value (").append(a.uniformCount).append(") is not a valid type. Ignoring.").toString());
            return;
        }
        a.markDirty();
    }

    public void setUniformLocation(int a) {
        a.uniformLocation = a;
    }

    public String getShaderName() {
        ShaderUniform a;
        return a.shaderName;
    }

    public void set(int a, int a2, int a3, int a4) {
        ShaderUniform a5;
        ShaderUniform shaderUniform = a5;
        shaderUniform.uniformIntBuffer.position(0);
        if (shaderUniform.uniformCount >= 0) {
            a5.uniformIntBuffer.put(0, a);
        }
        if (a5.uniformCount >= 1) {
            a5.uniformIntBuffer.put(1, a2);
        }
        if (a5.uniformCount >= 2) {
            a5.uniformIntBuffer.put(2, a3);
        }
        if (a5.uniformCount >= 3) {
            a5.uniformIntBuffer.put(3, a4);
        }
        a5.uploadFloatMatrix();
    }

    private void uploadFloatMatrix() {
        ShaderUniform a;
        a.dirty = true;
        if (a.shaderManager != null) {
            a.shaderManager.<clinit>();
        }
    }

    public void set(float a, float a2, float a3) {
        ShaderUniform a4;
        a4.uniformFloatBuffer.position(0);
        a4.uniformFloatBuffer.put(0, a);
        a4.uniformFloatBuffer.put(1, a2);
        a4.uniformFloatBuffer.put(2, a3);
        a4.uploadFloatMatrix();
    }

    public void set(float[] a) {
        ShaderUniform a2;
        if (a.length < a2.uniformType) {
            logger.warn(new StringBuilder().insert(0, "Uniform.set called with a too-small value array (expected ").append(a2.uniformType).append(", got ").append(a.length).append("). Ignoring.").toString());
            return;
        }
        a2.uniformFloatBuffer.position(0);
        a2.uniformFloatBuffer.put(a);
        a2.uniformFloatBuffer.position(0);
        a2.uploadFloatMatrix();
    }

    public void func_148092_b(float a, float a2, float a3, float a4) {
        ShaderUniform a5;
        a5.uniformFloatBuffer.position(0);
        a5.uniformFloatBuffer.put(a);
        a5.uniformFloatBuffer.put(a2);
        a5.uniformFloatBuffer.put(a3);
        a5.uniformFloatBuffer.put(a4);
        a5.uniformFloatBuffer.flip();
        a5.uploadFloatMatrix();
    }

    /*
     * Exception decompiling
     */
    static {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * java.lang.IllegalStateException: Invisible function parameters on a non-constructor (or reads of uninitialised local variables).
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.assignSSAIdentifiers(Op02WithProcessedDataAndRefs.java:1631)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.discoverStorageLiveness(Op02WithProcessedDataAndRefs.java:1871)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:461)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    public void set(float a, float a2, float a3, float a4, float a5, float a6, float a7, float a8, float a9, float a10, float a11, float a12, float a13, float a14, float a15, float a16) {
        ShaderUniform a17;
        a17.uniformFloatBuffer.position(0);
        a17.uniformFloatBuffer.put(0, a);
        a17.uniformFloatBuffer.put(1, a2);
        a17.uniformFloatBuffer.put(2, a3);
        a17.uniformFloatBuffer.put(3, a4);
        a17.uniformFloatBuffer.put(4, a5);
        a17.uniformFloatBuffer.put(5, a6);
        a17.uniformFloatBuffer.put(6, a7);
        a17.uniformFloatBuffer.put(7, a8);
        a17.uniformFloatBuffer.put(8, a9);
        a17.uniformFloatBuffer.put(9, a10);
        a17.uniformFloatBuffer.put(10, a11);
        a17.uniformFloatBuffer.put(11, a12);
        a17.uniformFloatBuffer.put(12, a13);
        a17.uniformFloatBuffer.put(13, a14);
        a17.uniformFloatBuffer.put(14, a15);
        a17.uniformFloatBuffer.put(15, a16);
        a17.uploadFloatMatrix();
    }
}

