/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonSyntaxException
 *  org.lwjgl.util.vector.Matrix4f
 */
package net.minecraft.client.shader;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSyntaxException;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.shader.Framebuffer;
import net.minecraft.client.shader.Shader;
import net.minecraft.client.shader.ShaderUniform;
import net.minecraft.client.util.JsonException;
import net.minecraft.util.JsonUtils;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.util.vector.Matrix4f;

public class ShaderGroup {
    private int mainFramebufferWidth;
    private int mainFramebufferHeight;
    private String shaderGroupName;
    private final List listShaders;
    private IResourceManager resourceManager;
    private float field_148036_j;
    private float field_148037_k;
    private Matrix4f projectionMatrix;
    private final Map mapFramebuffers;
    private Framebuffer mainFramebuffer;
    private final List listFramebuffers;

    public void createBindFramebuffers(int a, int a2) {
        Framebuffer a3;
        Iterator iterator;
        ShaderGroup a4;
        ShaderGroup shaderGroup = a4;
        shaderGroup.mainFramebufferHeight = shaderGroup.mainFramebuffer.framebufferHeight;
        shaderGroup.mainFramebufferWidth = shaderGroup.mainFramebuffer.framebufferObject;
        shaderGroup.deleteShaderGroup();
        Iterator iterator2 = iterator = shaderGroup.listFramebuffers.iterator();
        while (iterator2.hasNext()) {
            Shader shader = (Shader)iterator.next();
            iterator2 = iterator;
            ((Shader)((Object)a3)).setProjectionMatrix(a4.projectionMatrix);
        }
        iterator = a4.listShaders.iterator();
        Iterator iterator3 = iterator;
        while (iterator3.hasNext()) {
            a3 = (Framebuffer)iterator.next();
            iterator3 = iterator;
            a3.createFramebuffer(a, a2);
        }
    }

    /*
     * Exception decompiling
     */
    private void parsePass(TextureManager a, JsonElement a) throws JsonException, IOException {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Started 2 blocks at once
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.getStartingBlocks(Op04StructuredStatement.java:412)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:487)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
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

    /*
     * WARNING - void declaration
     */
    public ShaderGroup(TextureManager textureManager, IResourceManager iResourceManager, Framebuffer framebuffer, ResourceLocation resourceLocation) throws JsonException, IOException, JsonSyntaxException {
        void a;
        void a2;
        void a3;
        ShaderGroup a4;
        ShaderGroup shaderGroup = a4;
        ShaderGroup shaderGroup2 = a4;
        void v2 = a3;
        ShaderGroup shaderGroup3 = a4;
        ShaderGroup shaderGroup4 = a4;
        a4.listFramebuffers = Lists.newArrayList();
        a4.mapFramebuffers = Maps.newHashMap();
        a4.listShaders = Lists.newArrayList();
        shaderGroup4.resourceManager = a2;
        shaderGroup4.mainFramebuffer = a3;
        shaderGroup3.field_148036_j = 0.0f;
        shaderGroup3.field_148037_k = 0.0f;
        a4.mainFramebufferHeight = v2.depthBuffer;
        shaderGroup2.mainFramebufferWidth = v2.framebufferTextureWidth;
        shaderGroup2.shaderGroupName = a.getResourcePath();
        shaderGroup.deleteShaderGroup();
        shaderGroup.parseGroup(textureManager, (ResourceLocation)a);
    }

    public void loadShaderGroup(float a) {
        Iterator iterator;
        ShaderGroup shaderGroup;
        ShaderGroup a2;
        if (a < a2.field_148037_k) {
            ShaderGroup shaderGroup2 = a2;
            shaderGroup = shaderGroup2;
            shaderGroup2.field_148036_j += 1.0f - a2.field_148037_k;
            shaderGroup2.field_148036_j += a;
        } else {
            ShaderGroup shaderGroup3 = a2;
            shaderGroup = shaderGroup3;
            shaderGroup3.field_148036_j += a - a2.field_148037_k;
        }
        shaderGroup.field_148037_k = a;
        ShaderGroup shaderGroup4 = a2;
        while (shaderGroup4.field_148036_j > 20.0f) {
            ShaderGroup shaderGroup5 = a2;
            shaderGroup4 = shaderGroup5;
            shaderGroup5.field_148036_j -= 20.0f;
        }
        Iterator iterator2 = iterator = a2.listFramebuffers.iterator();
        while (iterator2.hasNext()) {
            ((Shader)iterator.next()).loadShader(a2.field_148036_j / 20.0f);
            iterator2 = iterator;
        }
    }

    private Framebuffer getFramebufferRaw(String a) {
        ShaderGroup a2;
        if (a == null) {
            return null;
        }
        if (a.equals("minecraft:main")) {
            return a2.mainFramebuffer;
        }
        return (Framebuffer)a2.mapFramebuffers.get(a);
    }

    private void initTarget(JsonElement a) throws JsonException {
        ShaderGroup a2;
        if (JsonUtils.isString(a)) {
            ShaderGroup shaderGroup = a2;
            shaderGroup.addFramebuffer(a.getAsString(), a2.mainFramebufferHeight, shaderGroup.mainFramebufferWidth);
            return;
        }
        JsonObject jsonObject = JsonUtils.getJsonObject(a, "target");
        String a3 = JsonUtils.getString(jsonObject, "name");
        int a4 = JsonUtils.getInt(jsonObject, "width", a2.mainFramebufferHeight);
        int a5 = JsonUtils.getInt(jsonObject, "height", a2.mainFramebufferWidth);
        if (a2.mapFramebuffers.containsKey(a3)) {
            JsonException jsonException;
            jsonException.func_151380_a(new StringBuilder().insert(0, a3).append(" is already defined").toString());
            throw jsonException;
        }
        a2.addFramebuffer(a3, a4, a5);
    }

    private void deleteShaderGroup() {
        ShaderGroup a;
        a.projectionMatrix = new Matrix4f();
        a.projectionMatrix.setIdentity();
        ShaderGroup shaderGroup = a;
        shaderGroup.projectionMatrix.m00 = 2.0f / (float)a.mainFramebuffer.framebufferHeight;
        shaderGroup.projectionMatrix.m11 = 2.0f / (float)(-a.mainFramebuffer.framebufferObject);
        a.projectionMatrix.m22 = -0.0020001999f;
        shaderGroup.projectionMatrix.m33 = 1.0f;
        shaderGroup.projectionMatrix.m03 = -1.0f;
        shaderGroup.projectionMatrix.m13 = 1.0f;
        shaderGroup.projectionMatrix.m23 = -1.0001999f;
    }

    public Shader addShader(String a, Framebuffer a2, Framebuffer a3) throws JsonException, IOException {
        ShaderGroup a4;
        Shader a5 = new Shader(a4.resourceManager, a, a2, a3);
        ShaderGroup shaderGroup = a4;
        Shader shader = a5;
        shaderGroup.listFramebuffers.add(shaderGroup.listFramebuffers.size(), shader);
        return shader;
    }

    /*
     * WARNING - void declaration
     */
    public void addFramebuffer(String a, int a2, int a3) {
        ShaderGroup a4;
        void a5;
        Framebuffer framebuffer = new Framebuffer(a2, a3, true);
        a5.setFramebufferColor(0.0f, 0.0f, 0.0f, 0.0f);
        a4.mapFramebuffers.put(a, a5);
        if (a2 == a4.mainFramebufferHeight && a3 == a4.mainFramebufferWidth) {
            a4.listShaders.add(a5);
        }
    }

    /*
     * Exception decompiling
     */
    public void parseGroup(TextureManager a, ResourceLocation a) throws JsonException, IOException, JsonSyntaxException {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [6[CATCHBLOCK]], but top level block is 2[TRYBLOCK]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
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

    public Framebuffer getFramebuffer(String a) {
        ShaderGroup a2;
        return (Framebuffer)a2.mapFramebuffers.get(a);
    }

    public static String method3217(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getClassName()).insert(0, stackTraceElement.getMethodName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = (2 ^ 5) << 4 ^ 3;
        int cfr_ignored_0 = 5 << 4 ^ (2 << 2 ^ 1);
        int n5 = 4 << 4 ^ (2 << 2 ^ 1);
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

    public final String getShaderGroupName() {
        ShaderGroup a;
        return a.shaderGroupName;
    }

    public void resetProjectionMatrix() {
        Object a;
        ShaderGroup a2;
        Iterator<Object> iterator = a2.mapFramebuffers.values().iterator();
        Iterator<Object> iterator2 = iterator;
        while (iterator2.hasNext()) {
            a = (Framebuffer)iterator.next();
            iterator2 = iterator;
            ((Framebuffer)a).unbindFramebufferTexture();
        }
        iterator = a2.listFramebuffers.iterator();
        Iterator<Object> iterator3 = iterator;
        while (iterator3.hasNext()) {
            a = (Shader)iterator.next();
            iterator3 = iterator;
            ((Shader)a).deleteShader();
        }
        a2.listFramebuffers.clear();
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void initUniform(JsonElement a) throws JsonException {
        Iterator iterator;
        ShaderGroup a2;
        JsonObject a3 = JsonUtils.getJsonObject(a, "uniform");
        String a4 = JsonUtils.getString(a3, "name");
        ShaderGroup shaderGroup = a2;
        ShaderUniform a5 = ((Shader)shaderGroup.listFramebuffers.get(shaderGroup.listFramebuffers.size() - 1)).getShaderManager().getShaderUniform(a4);
        if (a5 == null) {
            JsonException jsonException;
            jsonException.func_151380_a(new StringBuilder().insert(0, "Uniform '").append(a4).append("' does not exist").toString());
            throw jsonException;
        }
        float[] a6 = new float[4];
        int a7 = 0;
        Iterator iterator2 = iterator = JsonUtils.getJsonArray(a3, "values").iterator();
        while (iterator2.hasNext()) {
            JsonElement a8 = (JsonElement)iterator.next();
            try {
                a6[a7] = JsonUtils.getFloat(a8, "value");
            }
            catch (Exception a9) {
                void a10;
                JsonException jsonException = JsonException.func_151379_a(a9);
                void v3 = a10;
                v3.func_151381_b("values[" + a7 + "]");
                throw v3;
            }
            ++a7;
            iterator2 = iterator;
        }
        switch (a7) {
            default: {
                return;
            }
            case 1: {
                a5.set(a6[0]);
                return;
            }
            case 2: {
                a5.set(a6[0], a6[1]);
                return;
            }
            case 3: {
                a5.set(a6[0], a6[1], a6[2]);
                return;
            }
            case 4: 
        }
        a5.func_148092_b(a6[0], a6[1], a6[2], a6[3]);
    }
}

