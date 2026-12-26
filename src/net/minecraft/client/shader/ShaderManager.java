/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Charsets
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParser
 *  org.apache.commons.io.IOUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.minecraft.client.shader;

import com.google.common.base.Charsets;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.texture.ITextureObject;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.shader.Framebuffer;
import net.minecraft.client.shader.ShaderDefault;
import net.minecraft.client.shader.ShaderLinkHelper;
import net.minecraft.client.shader.ShaderLoader;
import net.minecraft.client.shader.ShaderLoader$ShaderType;
import net.minecraft.client.shader.ShaderUniform;
import net.minecraft.client.util.JsonBlendingMode;
import net.minecraft.client.util.JsonException;
import net.minecraft.util.JsonUtils;
import net.minecraft.util.ResourceLocation;
import org.apache.commons.io.IOUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ShaderManager {
    private static ShaderManager staticShaderManager;
    private static boolean field_148000_e;
    private final JsonBlendingMode field_148016_p;
    private final ShaderLoader vertexShaderLoader;
    private final Map shaderSamplers;
    private final List samplerNames;
    private static final Logger logger;
    private final List shaderSamplerLocations;
    private final ShaderLoader fragmentShaderLoader;
    private final Map mappedShaderUniforms = Maps.newHashMap();
    private static int currentProgram;
    private final List shaderUniforms;
    private final List shaderUniformLocations;
    private final int program;
    private final boolean useFaceCulling;
    private static final ShaderDefault defaultShaderUniform;
    private final List attribLocations;
    private final List attributes = Lists.newArrayList();
    private final String programFilename;
    private boolean isDirty;

    public void addSamplerTexture(String a, Object a2) {
        ShaderManager a3;
        if (a3.mappedShaderUniforms.containsKey(a)) {
            a3.mappedShaderUniforms.remove(a);
        }
        a3.mappedShaderUniforms.put(a, a2);
        a3.<clinit>();
    }

    /*
     * Unable to fully structure code
     */
    private void parseSampler(JsonElement a) throws JsonException {
        v0 = JsonUtils.getJsonObject(a, "uniform");
        a = JsonUtils.getString(v0, "name");
        a = ShaderUniform.parseType(JsonUtils.getString(v0, "type"));
        a = JsonUtils.getInt(v0, "count");
        a = new float[Math.max(a, 16)];
        a = JsonUtils.getJsonArray(v0, "values");
        if (a.size() != a) {
            if (a.size() > 1) {
                v1.func_151380_a(new StringBuilder().insert(0, "Invalid amount of values specified (expected ").append(a).append(", found ").append(a.size()).append(")").toString());
                throw v1;
            }
        }
        a = 0;
        v2 = var9_8 = a.iterator();
        while (v2.hasNext()) {
            a = (JsonElement)var9_8.next();
            try {
                a[a] = JsonUtils.getFloat((JsonElement)a, "value");
            }
            catch (Exception a) {
                var12_12 = JsonException.func_151379_a(a);
                v3 = a;
                v3.func_151381_b("values[" + a + "]");
                throw v3;
            }
            ++a;
            v2 = var9_8;
        }
        if (a > 1) {
            if (a.size() == 1) {
                v4 = a;
                while (v4 < a) {
                    a[++a] = a[0];
                    v4 = a;
                }
            }
        }
        if (a <= 1) ** GOTO lbl-1000
        if (a > 4) ** GOTO lbl-1000
        if (a < 8) {
            v5 = a - 1;
        } else lbl-1000:
        // 3 sources

        {
            v5 = 0;
        }
        a = v5;
        a = new ShaderUniform(a, a + a, a, a);
        if (a <= 3) {
            v6 = a;
            a.set((int)a[0], (int)a[1], (int)a[2], (int)a[3]);
        } else if (a <= 7) {
            v6 = a;
            a.set(a[0], a[1], a[2], a[3]);
        } else {
            a.set(a);
            v6 = a;
        }
        v6.attribLocations.add(a);
    }

    public ShaderUniform getShaderUniform(String a) {
        ShaderManager a2;
        if (a2.shaderSamplers.containsKey(a)) {
            return (ShaderUniform)a2.shaderSamplers.get(a);
        }
        return null;
    }

    private void parseUniform(JsonElement a) throws JsonException {
        ShaderManager a2;
        JsonObject jsonObject = JsonUtils.getJsonObject(a, "sampler");
        String a3 = JsonUtils.getString(jsonObject, "name");
        if (!JsonUtils.isJsonArray(jsonObject, "file")) {
            a2.mappedShaderUniforms.put(a3, null);
            a2.attributes.add(a3);
            return;
        }
        a2.attributes.add(a3);
    }

    public void deleteShader() {
        ShaderManager a;
        int a2;
        OpenGlHelper.glUseProgram(0);
        currentProgram = -1;
        staticShaderManager = null;
        field_148000_e = true;
        int n = a2 = 0;
        while (n < a.shaderUniformLocations.size()) {
            ShaderManager shaderManager = a;
            if (shaderManager.mappedShaderUniforms.get(shaderManager.attributes.get(a2)) != null) {
                GlStateManager.shadeModel(OpenGlHelper.GL_OPERAND2_RGB + a2);
                GlStateManager.disableLight(0);
            }
            n = ++a2;
        }
    }

    /*
     * WARNING - void declaration
     */
    private void endShader() {
        void var2_3;
        Object a;
        ShaderManager a2;
        int a3 = 0;
        int a222 = 0;
        int n = a3;
        while (n < a2.attributes.size()) {
            a = (String)a2.attributes.get(a3);
            int a4 = OpenGlHelper.glGetAttribLocation(a2.program, (CharSequence)a);
            if (a4 == -1) {
                logger.warn(new StringBuilder().insert(0, "Shader ").append(a2.programFilename).append("could not find sampler named ").append((String)a).append(" in the specified shader program.").toString());
                a2.mappedShaderUniforms.remove(a);
                a2.attributes.remove(a222--);
            } else {
                a2.shaderUniformLocations.add(a4);
            }
            n = ++a3;
            ++a222;
        }
        Iterator a222 = a2.attribLocations.iterator();
        while (var2_3.hasNext()) {
            a = (ShaderUniform)var2_3.next();
            String a5 = ((ShaderUniform)a).getShaderName();
            int a6 = OpenGlHelper.glGetAttribLocation(a2.program, a5);
            if (a6 == -1) {
                logger.warn(new StringBuilder().insert(0, "Could not find uniform named ").append(a5).append(" in the specified shader program.").toString());
                continue;
            }
            a2.shaderSamplerLocations.add(a6);
            ((ShaderUniform)a).setUniformLocation(a6);
            a2.shaderSamplers.put(a5, a);
        }
    }

    public ShaderUniform getShaderUniformOrDefault(String a) {
        ShaderManager a2;
        if (a2.shaderSamplers.containsKey(a)) {
            return (ShaderUniform)a2.shaderSamplers.get(a);
        }
        return defaultShaderUniform;
    }

    public ShaderLoader getVertexShaderLoader() {
        ShaderManager a;
        return a.vertexShaderLoader;
    }

    /*
     * WARNING - void declaration
     */
    public ShaderManager(IResourceManager a, String a2) throws JsonException, IOException {
        Object a3;
        ShaderManager a4;
        a4.shaderUniformLocations = Lists.newArrayList();
        a4.attribLocations = Lists.newArrayList();
        a4.shaderSamplerLocations = Lists.newArrayList();
        a4.shaderSamplers = Maps.newHashMap();
        JsonParser a5 = new JsonParser();
        ResourceLocation a6 = new ResourceLocation(new StringBuilder().insert(0, "shaders/program/").append(a2).append(".json").toString());
        a4.programFilename = a2;
        InputStream a7 = null;
        try {
            JsonArray a8;
            Object a92;
            JsonArray a10;
            Object a11;
            a7 = a.getResource(a6).getInputStream();
            JsonObject a12 = a5.parse(IOUtils.toString((InputStream)a7, (Charset)Charsets.UTF_8)).getAsJsonObject();
            a3 = JsonUtils.getString(a12, "vertex");
            String a13 = JsonUtils.getString(a12, "fragment");
            JsonArray a14 = JsonUtils.getJsonArray(a12, "samplers", null);
            if (a14 != null) {
                Iterator iterator;
                int a15 = 0;
                Iterator iterator2 = iterator = a14.iterator();
                while (iterator2.hasNext()) {
                    a11 = (JsonElement)iterator.next();
                    try {
                        a4.parseUniform((JsonElement)a11);
                    }
                    catch (Exception a16) {
                        void a17;
                        JsonException jsonException = JsonException.func_151379_a(a16);
                        void v1 = a17;
                        v1.func_151381_b("samplers[" + a15 + "]");
                        throw v1;
                    }
                    ++a15;
                    iterator2 = iterator;
                }
            }
            if ((a10 = JsonUtils.getJsonArray(a12, "attributes", null)) != null) {
                int a18 = 0;
                JsonArray jsonArray = a10;
                a4.shaderUniforms = Lists.newArrayListWithCapacity((int)a10.size());
                a4.samplerNames = Lists.newArrayListWithCapacity((int)jsonArray.size());
                a11 = jsonArray.iterator();
                Iterator iterator = a11;
                while (iterator.hasNext()) {
                    a92 = (JsonElement)a11.next();
                    try {
                        a4.samplerNames.add(JsonUtils.getString((JsonElement)a92, "attribute"));
                    }
                    catch (Exception a19) {
                        void a20;
                        JsonException jsonException = JsonException.func_151379_a(a19);
                        void v4 = a20;
                        v4.func_151381_b("attributes[" + a18 + "]");
                        throw v4;
                    }
                    ++a18;
                    iterator = a11;
                }
            } else {
                a4.shaderUniforms = null;
                a4.samplerNames = null;
            }
            if ((a8 = JsonUtils.getJsonArray(a12, "uniforms", null)) != null) {
                int a21 = 0;
                Object object = a92 = a8.iterator();
                while (object.hasNext()) {
                    JsonElement a22 = (JsonElement)a92.next();
                    try {
                        a4.parseSampler(a22);
                    }
                    catch (Exception a23) {
                        void a24;
                        JsonException jsonException = JsonException.func_151379_a(a23);
                        void v6 = a24;
                        v6.func_151381_b("uniforms[" + a21 + "]");
                        throw v6;
                    }
                    ++a21;
                    object = a92;
                }
            }
            a4.field_148016_p = JsonBlendingMode.func_148110_a(JsonUtils.getJsonObject(a12, "blend", null));
            ShaderManager shaderManager = a4;
            a4.useFaceCulling = JsonUtils.getBoolean(a12, "cull", true);
            shaderManager.fragmentShaderLoader = ShaderLoader.loadShader(a, ShaderLoader$ShaderType.VERTEX, (String)a3);
            shaderManager.vertexShaderLoader = ShaderLoader.loadShader(a, ShaderLoader$ShaderType.FRAGMENT, a13);
            a4.program = ShaderLinkHelper.getStaticShaderLinkHelper().createProgram();
            ShaderManager shaderManager2 = a4;
            ShaderLinkHelper.getStaticShaderLinkHelper().linkProgram(shaderManager2);
            shaderManager2.endShader();
            if (a4.samplerNames != null) {
                for (Object a92 : a4.samplerNames) {
                    ShaderManager shaderManager3 = a4;
                    int a25 = OpenGlHelper.glGetUniformLocation(shaderManager3.program, (CharSequence)a92);
                    shaderManager3.shaderUniforms.add(a25);
                }
            }
        }
        catch (Exception a26) {
            a3 = JsonException.func_151379_a(a26);
            ((JsonException)a3)(a6.getResourceDomain());
            throw a3;
        }
        finally {
            IOUtils.closeQuietly((InputStream)a7);
        }
        a4.<clinit>();
    }

    public static void useShader() {
        logger = LogManager.getLogger();
        defaultShaderUniform = new ShaderDefault();
        staticShaderManager = null;
        currentProgram = -1;
        field_148000_e = true;
    }

    public void markDirty() {
        Iterator iterator;
        ShaderUniform a;
        int a2;
        ShaderManager a3;
        ShaderManager shaderManager = a3;
        shaderManager.isDirty = false;
        staticShaderManager = shaderManager;
        shaderManager.field_148016_p.func_148109_a();
        if (shaderManager.program != currentProgram) {
            ShaderManager shaderManager2 = a3;
            OpenGlHelper.glUseProgram(shaderManager2.program);
            currentProgram = shaderManager2.program;
        }
        if (a3.useFaceCulling) {
            GlStateManager.disableFog();
        } else {
            GlStateManager.enableDepth();
        }
        int n = a2 = 0;
        while (n < a3.shaderUniformLocations.size()) {
            ShaderManager shaderManager3 = a3;
            if (shaderManager3.mappedShaderUniforms.get(shaderManager3.attributes.get(a2)) != null) {
                int n2;
                GlStateManager.shadeModel(OpenGlHelper.GL_OPERAND2_RGB + a2);
                GlStateManager.disableNormalize();
                ShaderManager shaderManager4 = a3;
                a = shaderManager4.mappedShaderUniforms.get(shaderManager4.attributes.get(a2));
                int a4 = -1;
                if (a instanceof Framebuffer) {
                    n2 = a4 = ((Framebuffer)((Object)a)).framebufferFilter;
                } else {
                    ShaderUniform shaderUniform = a;
                    if (a instanceof ITextureObject) {
                        n2 = a4 = ((ITextureObject)((Object)shaderUniform)).getGlTextureId();
                    } else {
                        if (shaderUniform instanceof Integer) {
                            a4 = (Integer)((Object)a);
                        }
                        n2 = a4;
                    }
                }
                if (n2 != -1) {
                    GlStateManager.disableLight(a4);
                    ShaderManager shaderManager5 = a3;
                    OpenGlHelper.glBindFramebuffer(OpenGlHelper.glGetAttribLocation(shaderManager5.program, (CharSequence)shaderManager5.attributes.get(a2)), a2);
                }
            }
            n = ++a2;
        }
        Iterator iterator2 = iterator = a3.attribLocations.iterator();
        while (iterator2.hasNext()) {
            a = (ShaderUniform)iterator.next();
            iterator2 = iterator;
            a.uploadFloat();
        }
    }

    public void setupUniforms() {
        ShaderManager a;
        ShaderLinkHelper.getStaticShaderLinkHelper().deleteShader(a);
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

    public int getProgram() {
        ShaderManager a;
        return a.program;
    }

    public ShaderLoader getFragmentShaderLoader() {
        ShaderManager a;
        return a.fragmentShaderLoader;
    }
}

