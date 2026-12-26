/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.ARBFramebufferObject
 *  org.lwjgl.opengl.ARBMultitexture
 *  org.lwjgl.opengl.ARBShaderObjects
 *  org.lwjgl.opengl.ARBVertexBufferObject
 *  org.lwjgl.opengl.ARBVertexShader
 *  org.lwjgl.opengl.EXTBlendFuncSeparate
 *  org.lwjgl.opengl.EXTFramebufferObject
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.opengl.GL13
 *  org.lwjgl.opengl.GL14
 *  org.lwjgl.opengl.GL15
 *  org.lwjgl.opengl.GL20
 *  org.lwjgl.opengl.GL30
 *  org.lwjgl.opengl.GLContext
 *  oshi.SystemInfo
 */
package net.minecraft.client.renderer;

import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.settings.GameSettings$Options;
import org.lwjgl.opengl.ARBFramebufferObject;
import org.lwjgl.opengl.ARBMultitexture;
import org.lwjgl.opengl.ARBShaderObjects;
import org.lwjgl.opengl.ARBVertexBufferObject;
import org.lwjgl.opengl.ARBVertexShader;
import org.lwjgl.opengl.EXTBlendFuncSeparate;
import org.lwjgl.opengl.EXTFramebufferObject;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL13;
import org.lwjgl.opengl.GL14;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;
import org.lwjgl.opengl.GLContext;
import today.flux.utility.SystemInfo;

public class OpenGlHelper {
    public static int GL_FRAMEBUFFER;
    public static int GL_RENDERBUFFER;
    public static int GL_COLOR_ATTACHMENT0;
    public static int GL_DEPTH_ATTACHMENT;
    public static int GL_FRAMEBUFFER_COMPLETE;
    public static int GL_FB_INCOMPLETE_ATTACHMENT;
    public static int GL_FB_INCOMPLETE_MISS_ATTACH;
    public static int GL_FB_INCOMPLETE_DRAW_BUFFER;
    public static boolean nvidia;
    public static int GL_FB_INCOMPLETE_READ_BUFFER;
    public static int framebufferType;
    private static boolean ati;
    public static int GL_LINK_STATUS;
    public static int GL_COMPILE_STATUS;
    public static int GL_VERTEX_SHADER;
    public static boolean framebufferSupported;
    public static int GL_FRAGMENT_SHADER;
    public static int defaultTexUnit;
    private static boolean shadersAvailable;
    public static int lightmapTexUnit;
    public static int GL_TEXTURE2;
    private static int GL_COMBINE;
    private static boolean arbShaders;
    public static int GL_INTERPOLATE;
    public static int GL_PRIMARY_COLOR;
    public static int GL_CONSTANT;
    private static boolean arbMultitexture;
    public static int GL_PREVIOUS;
    public static int GL_COMBINE_RGB;
    public static int GL_SOURCE0_RGB;
    public static int GL_SOURCE1_RGB;
    public static boolean arbTextureEnvCombine;
    public static int GL_SOURCE2_RGB;
    private static boolean openGL14;
    public static int GL_OPERAND0_RGB;
    public static int GL_OPERAND1_RGB;
    public static int GL_OPERAND2_RGB;
    private static String logText;
    public static int GL_COMBINE_ALPHA;
    public static float floatValue;
    public static int GL_SOURCE0_ALPHA;
    public static boolean extBlendFuncSeparate;
    public static boolean openGL21;
    public static int GL_SOURCE1_ALPHA;
    public static int GL_SOURCE2_ALPHA;
    public static int GL_OPERAND0_ALPHA;
    public static boolean shadersSupported;
    public static boolean vboSupported;
    public static int GL_OPERAND1_ALPHA;
    public static float floatValue2;
    private static boolean vboSupportedAti;
    public static int GL_OPERAND2_ALPHA;
    public static int GL_ARRAY_BUFFER;
    private static String cpu;
    public static boolean arbVbo;
    public static int GL_STATIC_DRAW;

    public void initializeTextures() {
        OpenGlHelper a;
        a();
    }

    public static void setLightmapTextureCoords(int a, float a2, float a3) {
        int n;
        if (shadersAvailable) {
            ARBMultitexture.glMultiTexCoord2fARB((int)a, (float)a2, (float)a3);
            n = a;
        } else {
            GL13.glMultiTexCoord2f((int)a, (float)a2, (float)a3);
            n = a;
        }
        if (n == GL_FB_INCOMPLETE_READ_BUFFER) {
            floatValue = a2;
            floatValue2 = a3;
        }
    }

    public static void glDeleteShader(int a) {
        if (ati) {
            ARBShaderObjects.glCompileShaderARB((int)a);
            return;
        }
        GL20.glCompileShader((int)a);
    }

    public static boolean areShadersSupported() {
        if (SystemInfo.method2601()) {
            return false;
        }
        if (nvidia && Minecraft.getMinecraft().gameSettings.anaglyph) {
            return true;
        }
        return false;
    }

    public static String getLogText() {
        return cpu;
    }

    /*
     * Enabled aggressive block sorting
     */
    public static void glRenderbufferStorage(int a, int a2, int a3, int a4) {
        if (!arbVbo) return;
        switch (GL_COMBINE) {
            case 0: {
                GL30.glRenderbufferStorage((int)a, (int)a2, (int)a3, (int)a4);
                return;
            }
            case 1: {
                ARBFramebufferObject.glRenderbufferStorage((int)a, (int)a2, (int)a3, (int)a4);
                return;
            }
            case 2: {
                EXTFramebufferObject.glRenderbufferStorageEXT((int)a, (int)a2, (int)a3, (int)a4);
                return;
            }
        }
    }

    public static void glUniform1(int a, IntBuffer a2) {
        if (ati) {
            ARBShaderObjects.glUniform2ARB((int)a, (IntBuffer)a2);
            return;
        }
        GL20.glUniform2((int)a, (IntBuffer)a2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public static void glFramebufferRenderbuffer(int a, int a2, int a3, int a4) {
        if (!arbVbo) return;
        switch (GL_COMBINE) {
            case 0: {
                GL30.glFramebufferRenderbuffer((int)a, (int)a2, (int)a3, (int)a4);
                return;
            }
            case 1: {
                ARBFramebufferObject.glFramebufferRenderbuffer((int)a, (int)a2, (int)a3, (int)a4);
                return;
            }
            case 2: {
                EXTFramebufferObject.glFramebufferRenderbufferEXT((int)a, (int)a2, (int)a3, (int)a4);
                return;
            }
        }
    }

    public static void glAttachShader(int a, int a2) {
        if (ati) {
            ARBShaderObjects.glAttachObjectARB((int)a, (int)a2);
            return;
        }
        GL20.glAttachShader((int)a, (int)a2);
    }

    public static void glUniform1(int a, FloatBuffer a2) {
        if (ati) {
            ARBShaderObjects.glUniform2ARB((int)a, (FloatBuffer)a2);
            return;
        }
        GL20.glUniform2((int)a, (FloatBuffer)a2);
    }

    public static int glCreateProgram() {
        if (!arbVbo) {
            return -1;
        }
        switch (GL_COMBINE) {
            case 0: {
                int n = GL30.glGenRenderbuffers();
                while (false) {
                }
                return n;
            }
            case 1: {
                return ARBFramebufferObject.glGenRenderbuffers();
            }
            case 2: {
                return EXTFramebufferObject.glGenRenderbuffersEXT();
            }
        }
        return -1;
    }

    public static int glGenBuffers() {
        if (ati) {
            return ARBShaderObjects.glCreateProgramObjectARB();
        }
        return GL20.glCreateProgram();
    }

    public static String glGetShaderInfoLog(int a, int a2) {
        if (ati) {
            return ARBShaderObjects.glGetInfoLogARB((int)a, (int)a2);
        }
        return GL20.glGetProgramInfoLog((int)a, (int)a2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public static void glUniform1i(int a, int a2) {
        if (!arbVbo) return;
        switch (GL_COMBINE) {
            case 0: {
                GL30.glBindFramebuffer((int)a, (int)a2);
                return;
            }
            case 1: {
                ARBFramebufferObject.glBindFramebuffer((int)a, (int)a2);
                return;
            }
            case 2: {
                EXTFramebufferObject.glBindFramebufferEXT((int)a, (int)a2);
                return;
            }
        }
    }

    public static void glUniform2(int a, FloatBuffer a2) {
        if (ati) {
            ARBShaderObjects.glUniform4ARB((int)a, (FloatBuffer)a2);
            return;
        }
        GL20.glUniform4((int)a, (FloatBuffer)a2);
    }

    public static void glUniform2(int a, IntBuffer a2) {
        if (ati) {
            ARBShaderObjects.glUniform1ARB((int)a, (IntBuffer)a2);
            return;
        }
        GL20.glUniform1((int)a, (IntBuffer)a2);
    }

    public static boolean useVbo() {
        return shadersSupported;
    }

    public static boolean isFramebufferEnabled() {
        if (SystemInfo.method2530()) {
            return false;
        }
        if (SystemInfo.method2584() > 0) {
            return false;
        }
        if (arbVbo && Minecraft.getMinecraft().gameSettings.flag14) {
            return true;
        }
        return false;
    }

    public static void glBindBuffer(int a, int a2) {
        if (arbShaders) {
            ARBVertexBufferObject.glBindBufferARB((int)a, (int)a2);
            return;
        }
        GL15.glBindBuffer((int)a, (int)a2);
    }

    public static void glCompileShader(int a) {
        if (ati) {
            ARBShaderObjects.glDeleteObjectARB((int)a);
            return;
        }
        GL20.glDeleteProgram((int)a);
    }

    public static void glUseProgram(int a) {
        if (ati) {
            ARBShaderObjects.glUseProgramObjectARB((int)a);
            return;
        }
        GL20.glUseProgram((int)a);
    }

    public static void glUniform3(int a, FloatBuffer a2) {
        if (ati) {
            ARBShaderObjects.glUniform3ARB((int)a, (FloatBuffer)a2);
            return;
        }
        GL20.glUniform3((int)a, (FloatBuffer)a2);
    }

    public static void glUniform4(int a, FloatBuffer a2) {
        if (ati) {
            ARBShaderObjects.glUniform1ARB((int)a, (FloatBuffer)a2);
            return;
        }
        GL20.glUniform1((int)a, (FloatBuffer)a2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public static void glDeleteProgram(int a) {
        if (!arbVbo) return;
        switch (GL_COMBINE) {
            case 0: {
                GL30.glDeleteRenderbuffers((int)a);
                return;
            }
            case 1: {
                ARBFramebufferObject.glDeleteRenderbuffers((int)a);
                return;
            }
            case 2: {
                EXTFramebufferObject.glDeleteRenderbuffersEXT((int)a);
                return;
            }
        }
    }

    public static void glLinkProgram(int a) {
        if (ati) {
            ARBShaderObjects.glDeleteObjectARB((int)a);
            return;
        }
        GL20.glDeleteShader((int)a);
    }

    public static void glDeleteBuffers(int a) {
        if (shadersAvailable) {
            ARBMultitexture.glClientActiveTextureARB((int)a);
            return;
        }
        GL13.glClientActiveTexture((int)a);
    }

    public static String getCpu() {
        if (logText == null) {
            return "<unknown>";
        }
        return logText;
    }

    public static int glGenFramebuffers() {
        if (!arbVbo) {
            return -1;
        }
        switch (GL_COMBINE) {
            case 0: {
                int n = GL30.glGenFramebuffers();
                while (false) {
                }
                return n;
            }
            case 1: {
                return ARBFramebufferObject.glGenFramebuffers();
            }
            case 2: {
                return EXTFramebufferObject.glGenFramebuffersEXT();
            }
        }
        return -1;
    }

    public static void glDeleteRenderbuffers(int a) {
        if (arbShaders) {
            ARBVertexBufferObject.glDeleteBuffersARB((int)a);
            return;
        }
        GL15.glDeleteBuffers((int)a);
    }

    public static String glGetProgramInfoLog(int a, int a2) {
        if (ati) {
            return ARBShaderObjects.glGetInfoLogARB((int)a, (int)a2);
        }
        return GL20.glGetShaderInfoLog((int)a, (int)a2);
    }

    public static void glDeleteFramebuffers(int a) {
        if (ati) {
            ARBShaderObjects.glLinkProgramARB((int)a);
            return;
        }
        GL20.glLinkProgram((int)a);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block17: {
            block19: {
                block15: {
                    block18: {
                        block16: {
                            SystemInfo.method2582();
                            a = GLContext.getCapabilities();
                            OpenGlHelper.shadersAvailable = a.GL_ARB_multitexture && !a.OpenGL13;
                            OpenGlHelper.vboSupportedAti = a.GL_ARB_texture_env_combine && !a.OpenGL13;
                            if (OpenGlHelper.shadersAvailable) {
                                v0 = new StringBuilder();
                                OpenGlHelper.cpu = v0.insert(0, OpenGlHelper.cpu).append("Using ARB_multitexture.\n").toString();
                                OpenGlHelper.GL_OPERAND2_RGB = 33984;
                                OpenGlHelper.GL_FB_INCOMPLETE_READ_BUFFER = 33985;
                                OpenGlHelper.GL_SOURCE2_ALPHA = 33986;
                            } else {
                                v0 = new StringBuilder();
                                OpenGlHelper.cpu = v0.insert(0, OpenGlHelper.cpu).append("Using GL 1.3 multitexturing.\n").toString();
                                OpenGlHelper.GL_OPERAND2_RGB = 33984;
                                OpenGlHelper.GL_FB_INCOMPLETE_READ_BUFFER = 33985;
                                OpenGlHelper.GL_SOURCE2_ALPHA = 33986;
                            }
                            if (OpenGlHelper.vboSupportedAti) {
                                v1 = new StringBuilder();
                                OpenGlHelper.cpu = v1.insert(0, OpenGlHelper.cpu).append("Using ARB_texture_env_combine.\n").toString();
                                OpenGlHelper.GL_OPERAND1_ALPHA = 34160;
                                OpenGlHelper.GL_OPERAND2_ALPHA = 34165;
                                OpenGlHelper.GL_TEXTURE2 = 34167;
                                OpenGlHelper.GL_SOURCE1_RGB = 34166;
                                OpenGlHelper.GL_FB_INCOMPLETE_MISS_ATTACH = 34168;
                                OpenGlHelper.GL_RENDERBUFFER = 34161;
                                OpenGlHelper.GL_COLOR_ATTACHMENT0 = 34176;
                                OpenGlHelper.GL_STATIC_DRAW = 34177;
                                OpenGlHelper.GL_FB_INCOMPLETE_ATTACHMENT = 34178;
                                OpenGlHelper.lightmapTexUnit = 34192;
                                OpenGlHelper.defaultTexUnit = 34193;
                                OpenGlHelper.GL_OPERAND1_RGB = 34194;
                                OpenGlHelper.GL_FRAMEBUFFER_COMPLETE = 34162;
                                OpenGlHelper.GL_COMPILE_STATUS = 34184;
                                OpenGlHelper.framebufferType = 34185;
                                OpenGlHelper.GL_OPERAND0_RGB = 34186;
                                OpenGlHelper.GL_VERTEX_SHADER = 34200;
                                OpenGlHelper.GL_CONSTANT = 34201;
                                OpenGlHelper.GL_FRAGMENT_SHADER = 34202;
                                v2 = a;
                            } else {
                                v1 = new StringBuilder();
                                OpenGlHelper.cpu = v1.insert(0, OpenGlHelper.cpu).append("Using GL 1.3 texture combiners.\n").toString();
                                OpenGlHelper.GL_OPERAND1_ALPHA = 34160;
                                OpenGlHelper.GL_OPERAND2_ALPHA = 34165;
                                OpenGlHelper.GL_TEXTURE2 = 34167;
                                OpenGlHelper.GL_SOURCE1_RGB = 34166;
                                OpenGlHelper.GL_FB_INCOMPLETE_MISS_ATTACH = 34168;
                                OpenGlHelper.GL_RENDERBUFFER = 34161;
                                OpenGlHelper.GL_COLOR_ATTACHMENT0 = 34176;
                                OpenGlHelper.GL_STATIC_DRAW = 34177;
                                OpenGlHelper.GL_FB_INCOMPLETE_ATTACHMENT = 34178;
                                OpenGlHelper.lightmapTexUnit = 34192;
                                OpenGlHelper.defaultTexUnit = 34193;
                                OpenGlHelper.GL_OPERAND1_RGB = 34194;
                                OpenGlHelper.GL_FRAMEBUFFER_COMPLETE = 34162;
                                OpenGlHelper.GL_COMPILE_STATUS = 34184;
                                OpenGlHelper.framebufferType = 34185;
                                OpenGlHelper.GL_OPERAND0_RGB = 34186;
                                OpenGlHelper.GL_VERTEX_SHADER = 34200;
                                OpenGlHelper.GL_CONSTANT = 34201;
                                OpenGlHelper.GL_FRAGMENT_SHADER = 34202;
                                v2 = a;
                            }
                            OpenGlHelper.extBlendFuncSeparate = v2.GL_EXT_blend_func_separate && !a.OpenGL14;
                            OpenGlHelper.openGL14 = a.OpenGL14 || a.GL_EXT_blend_func_separate;
                            OpenGlHelper.arbVbo = OpenGlHelper.openGL14 && (a.GL_ARB_framebuffer_object || a.GL_EXT_framebuffer_object || a.OpenGL30);
                            if (!OpenGlHelper.arbVbo) break block15;
                            OpenGlHelper.cpu = new StringBuilder().insert(0, OpenGlHelper.cpu).append("Using framebuffer objects because ").toString();
                            if (!a.OpenGL30) break block16;
                            OpenGlHelper.cpu = new StringBuilder().insert(0, OpenGlHelper.cpu).append("OpenGL 3.0 is supported and separate blending is supported.\n").toString();
                            OpenGlHelper.GL_COMBINE = 0;
                            OpenGlHelper.GL_PREVIOUS = 36160;
                            OpenGlHelper.GL_FRAMEBUFFER = 36161;
                            OpenGlHelper.GL_SOURCE0_ALPHA = 36064;
                            OpenGlHelper.GL_DEPTH_ATTACHMENT = 36096;
                            OpenGlHelper.GL_INTERPOLATE = 36053;
                            OpenGlHelper.GL_COMBINE_RGB = 36054;
                            OpenGlHelper.GL_COMBINE_ALPHA = 36055;
                            OpenGlHelper.GL_ARRAY_BUFFER = 36059;
                            OpenGlHelper.GL_SOURCE1_ALPHA = 36060;
                            v3 = a;
                            break block17;
                        }
                        if (!a.GL_ARB_framebuffer_object) break block18;
                        OpenGlHelper.cpu = new StringBuilder().insert(0, OpenGlHelper.cpu).append("ARB_framebuffer_object is supported and separate blending is supported.\n").toString();
                        OpenGlHelper.GL_COMBINE = 1;
                        OpenGlHelper.GL_PREVIOUS = 36160;
                        OpenGlHelper.GL_FRAMEBUFFER = 36161;
                        OpenGlHelper.GL_SOURCE0_ALPHA = 36064;
                        OpenGlHelper.GL_DEPTH_ATTACHMENT = 36096;
                        OpenGlHelper.GL_INTERPOLATE = 36053;
                        OpenGlHelper.GL_COMBINE_ALPHA = 36055;
                        OpenGlHelper.GL_COMBINE_RGB = 36054;
                        OpenGlHelper.GL_ARRAY_BUFFER = 36059;
                        OpenGlHelper.GL_SOURCE1_ALPHA = 36060;
                        v3 = a;
                        break block17;
                    }
                    if (!a.GL_EXT_framebuffer_object) break block19;
                    OpenGlHelper.cpu = new StringBuilder().insert(0, OpenGlHelper.cpu).append("EXT_framebuffer_object is supported.\n").toString();
                    OpenGlHelper.GL_COMBINE = 2;
                    OpenGlHelper.GL_PREVIOUS = 36160;
                    OpenGlHelper.GL_FRAMEBUFFER = 36161;
                    OpenGlHelper.GL_SOURCE0_ALPHA = 36064;
                    OpenGlHelper.GL_DEPTH_ATTACHMENT = 36096;
                    OpenGlHelper.GL_INTERPOLATE = 36053;
                    OpenGlHelper.GL_COMBINE_ALPHA = 36055;
                    OpenGlHelper.GL_COMBINE_RGB = 36054;
                    OpenGlHelper.GL_ARRAY_BUFFER = 36059;
                    OpenGlHelper.GL_SOURCE1_ALPHA = 36060;
                    v3 = a;
                    break block17;
                }
                OpenGlHelper.cpu = new StringBuilder().insert(0, OpenGlHelper.cpu).append("Not using framebuffer objects because ").toString();
                OpenGlHelper.cpu = new StringBuilder().insert(0, OpenGlHelper.cpu).append("OpenGL 1.4 is ").append(a.OpenGL14 != false ? "" : "not ").append("supported, ").toString();
                OpenGlHelper.cpu = new StringBuilder().insert(0, OpenGlHelper.cpu).append("EXT_blend_func_separate is ").append(a.GL_EXT_blend_func_separate != false ? "" : "not ").append("supported, ").toString();
                OpenGlHelper.cpu = new StringBuilder().insert(0, OpenGlHelper.cpu).append("OpenGL 3.0 is ").append(a.OpenGL30 != false ? "" : "not ").append("supported, ").toString();
                OpenGlHelper.cpu = new StringBuilder().insert(0, OpenGlHelper.cpu).append("ARB_framebuffer_object is ").append(a.GL_ARB_framebuffer_object != false ? "" : "not ").append("supported, and ").toString();
                OpenGlHelper.cpu = new StringBuilder().insert(0, OpenGlHelper.cpu).append("EXT_framebuffer_object is ").append(a.GL_EXT_framebuffer_object != false ? "" : "not ").append("supported.\n").toString();
            }
            v3 = a;
        }
        OpenGlHelper.framebufferSupported = v3.OpenGL21;
        OpenGlHelper.arbMultitexture = OpenGlHelper.framebufferSupported || a.GL_ARB_vertex_shader && a.GL_ARB_fragment_shader && a.GL_ARB_shader_objects;
        OpenGlHelper.cpu = new StringBuilder().insert(0, OpenGlHelper.cpu).append("Shaders are ").append(OpenGlHelper.arbMultitexture != false ? "" : "not ").append("available because ").toString();
        if (OpenGlHelper.arbMultitexture) {
            if (a.OpenGL21) {
                v4 = new StringBuilder();
                OpenGlHelper.cpu = v4.insert(0, OpenGlHelper.cpu).append("OpenGL 2.1 is supported.\n").toString();
                OpenGlHelper.ati = false;
                OpenGlHelper.GL_FB_INCOMPLETE_DRAW_BUFFER = 35714;
                OpenGlHelper.GL_OPERAND0_ALPHA = 35713;
                OpenGlHelper.GL_SOURCE0_RGB = 35633;
                OpenGlHelper.GL_SOURCE2_RGB = 35632;
            } else {
                v4 = new StringBuilder();
                OpenGlHelper.cpu = v4.insert(0, OpenGlHelper.cpu).append("ARB_shader_objects, ARB_vertex_shader, and ARB_fragment_shader are supported.\n").toString();
                OpenGlHelper.ati = true;
                OpenGlHelper.GL_FB_INCOMPLETE_DRAW_BUFFER = 35714;
                OpenGlHelper.GL_OPERAND0_ALPHA = 35713;
                OpenGlHelper.GL_SOURCE0_RGB = 35633;
                OpenGlHelper.GL_SOURCE2_RGB = 35632;
            }
        } else {
            OpenGlHelper.cpu = new StringBuilder().insert(0, OpenGlHelper.cpu).append("OpenGL 2.1 is ").append(a.OpenGL21 != false ? "" : "not ").append("supported, ").toString();
            OpenGlHelper.cpu = new StringBuilder().insert(0, OpenGlHelper.cpu).append("ARB_shader_objects is ").append(a.GL_ARB_shader_objects != false ? "" : "not ").append("supported, ").toString();
            OpenGlHelper.cpu = new StringBuilder().insert(0, OpenGlHelper.cpu).append("ARB_vertex_shader is ").append(a.GL_ARB_vertex_shader != false ? "" : "not ").append("supported, and ").toString();
            OpenGlHelper.cpu = new StringBuilder().insert(0, OpenGlHelper.cpu).append("ARB_fragment_shader is ").append(a.GL_ARB_fragment_shader != false ? "" : "not ").append("supported.\n").toString();
        }
        OpenGlHelper.shadersSupported = OpenGlHelper.arbVbo && OpenGlHelper.arbMultitexture;
        a = GL11.glGetString((int)7936).toLowerCase();
        OpenGlHelper.openGL21 = a.contains("nvidia");
        OpenGlHelper.arbShaders = !a.OpenGL15 && a.GL_ARB_vertex_buffer_object;
        OpenGlHelper.nvidia = a.OpenGL15 || OpenGlHelper.arbShaders;
        OpenGlHelper.cpu = new StringBuilder().insert(0, OpenGlHelper.cpu).append("VBOs are ").append(OpenGlHelper.nvidia != false ? "" : "not ").append("available because ").toString();
        if (!OpenGlHelper.nvidia) ** GOTO lbl177
        if (OpenGlHelper.arbShaders) {
            v5 = new StringBuilder();
            OpenGlHelper.cpu = v5.insert(0, OpenGlHelper.cpu).append("ARB_vertex_buffer_object is supported.\n").toString();
            OpenGlHelper.GL_PRIMARY_COLOR = 35044;
            OpenGlHelper.GL_LINK_STATUS = 34962;
            v6 = a;
        } else {
            v5 = new StringBuilder();
            OpenGlHelper.cpu = v5.insert(0, OpenGlHelper.cpu).append("OpenGL 1.5 is supported.\n").toString();
            OpenGlHelper.GL_PRIMARY_COLOR = 35044;
            OpenGlHelper.GL_LINK_STATUS = 34962;
lbl177:
            // 2 sources

            v6 = a;
        }
        OpenGlHelper.vboSupported = v6.contains("ati");
        if (OpenGlHelper.vboSupported) {
            if (OpenGlHelper.nvidia) {
                OpenGlHelper.arbTextureEnvCombine = true;
            } else {
                GameSettings$Options.GAMMA.setValueMax(16.0f);
            }
        }
        try {
            a = new oshi.SystemInfo().getHardware().getProcessors();
            v7 = new Object[2];
            v7[0] = a.length;
            v7[1] = a[0];
            OpenGlHelper.logText = String.format("%dx %s", v7).replaceAll("\\s+", " ");
        }
        catch (Throwable a) {}
    }

    public static int glGetUniformLocation(int a, CharSequence a2) {
        if (ati) {
            return ARBVertexShader.glGetAttribLocationARB((int)a, (CharSequence)a2);
        }
        return GL20.glGetAttribLocation((int)a, (CharSequence)a2);
    }

    public static void glBufferData(int a, ByteBuffer a2, int a3) {
        if (arbShaders) {
            ARBVertexBufferObject.glBufferDataARB((int)a, (ByteBuffer)a2, (int)a3);
            return;
        }
        GL15.glBufferData((int)a, (ByteBuffer)a2, (int)a3);
    }

    /*
     * Enabled aggressive block sorting
     */
    public static void glFramebufferTexture2D(int a, int a2, int a3, int a4, int a5) {
        if (!arbVbo) return;
        switch (GL_COMBINE) {
            case 0: {
                GL30.glFramebufferTexture2D((int)a, (int)a2, (int)a3, (int)a4, (int)a5);
                return;
            }
            case 1: {
                ARBFramebufferObject.glFramebufferTexture2D((int)a, (int)a2, (int)a3, (int)a4, (int)a5);
                return;
            }
            case 2: {
                EXTFramebufferObject.glFramebufferTexture2DEXT((int)a, (int)a2, (int)a3, (int)a4, (int)a5);
                return;
            }
        }
    }

    public static int glCreateShader(int a) {
        if (ati) {
            return ARBShaderObjects.glCreateShaderObjectARB((int)a);
        }
        return GL20.glCreateShader((int)a);
    }

    public static void glBindFramebuffer(int a, int a2) {
        if (ati) {
            ARBShaderObjects.glUniform1iARB((int)a, (int)a2);
            return;
        }
        GL20.glUniform1i((int)a, (int)a2);
    }

    static {
        cpu = "";
        floatValue = 0.0f;
        floatValue2 = 0.0f;
    }

    public static void glUniformMatrix2(int a, boolean a2, FloatBuffer a3) {
        if (ati) {
            ARBShaderObjects.glUniformMatrix3ARB((int)a, (boolean)a2, (FloatBuffer)a3);
            return;
        }
        GL20.glUniformMatrix3((int)a, (boolean)a2, (FloatBuffer)a3);
    }

    public static int glGetProgrami(int a, int a2) {
        if (ati) {
            return ARBShaderObjects.glGetObjectParameteriARB((int)a, (int)a2);
        }
        return GL20.glGetShaderi((int)a, (int)a2);
    }

    public static int glGenRenderbuffers() {
        if (arbShaders) {
            return ARBVertexBufferObject.glGenBuffersARB();
        }
        return GL15.glGenBuffers();
    }

    public static int glGetShaderi(int a, int a2) {
        if (ati) {
            return ARBShaderObjects.glGetObjectParameteriARB((int)a, (int)a2);
        }
        return GL20.glGetProgrami((int)a, (int)a2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public static void glBindRenderbuffer(int a, int a2) {
        if (!arbVbo) return;
        switch (GL_COMBINE) {
            case 0: {
                GL30.glBindRenderbuffer((int)a, (int)a2);
                return;
            }
            case 1: {
                ARBFramebufferObject.glBindRenderbuffer((int)a, (int)a2);
                return;
            }
            case 2: {
                EXTFramebufferObject.glBindRenderbufferEXT((int)a, (int)a2);
                return;
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    public static int glCheckFramebufferStatus(int a) {
        if (!arbVbo) {
            return -1;
        }
        switch (GL_COMBINE) {
            case 0: {
                return GL30.glCheckFramebufferStatus((int)a);
            }
            case 1: {
                return ARBFramebufferObject.glCheckFramebufferStatus((int)a);
            }
            case 2: {
                return EXTFramebufferObject.glCheckFramebufferStatusEXT((int)a);
            }
        }
        return -1;
    }

    public static void glBlendFunc(int a, int a2, int a3, int a4) {
        if (openGL14) {
            if (extBlendFuncSeparate) {
                EXTBlendFuncSeparate.glBlendFuncSeparateEXT((int)a, (int)a2, (int)a3, (int)a4);
                return;
            }
            GL14.glBlendFuncSeparate((int)a, (int)a2, (int)a3, (int)a4);
            return;
        }
        GL11.glBlendFunc((int)a, (int)a2);
    }

    public static void glShaderSource(int a, ByteBuffer a2) {
        if (ati) {
            ARBShaderObjects.glShaderSourceARB((int)a, (ByteBuffer)a2);
            return;
        }
        GL20.glShaderSource((int)a, (ByteBuffer)a2);
    }

    public static void glUniform3(int a, IntBuffer a2) {
        if (ati) {
            ARBShaderObjects.glUniform4ARB((int)a, (IntBuffer)a2);
            return;
        }
        GL20.glUniform4((int)a, (IntBuffer)a2);
    }

    public static void glUniform4(int a, IntBuffer a2) {
        if (ati) {
            ARBShaderObjects.glUniform3ARB((int)a, (IntBuffer)a2);
            return;
        }
        GL20.glUniform3((int)a, (IntBuffer)a2);
    }

    public static void setActiveTexture(int a) {
        if (shadersAvailable) {
            ARBMultitexture.glActiveTextureARB((int)a);
            return;
        }
        GL13.glActiveTexture((int)a);
    }

    public static void glUniformMatrix3(int a, boolean a2, FloatBuffer a3) {
        if (ati) {
            ARBShaderObjects.glUniformMatrix4ARB((int)a, (boolean)a2, (FloatBuffer)a3);
            return;
        }
        GL20.glUniformMatrix4((int)a, (boolean)a2, (FloatBuffer)a3);
    }

    public static int glGetAttribLocation(int a, CharSequence a2) {
        if (ati) {
            return ARBShaderObjects.glGetUniformLocationARB((int)a, (CharSequence)a2);
        }
        return GL20.glGetUniformLocation((int)a, (CharSequence)a2);
    }

    public static void glUniformMatrix4(int a, boolean a2, FloatBuffer a3) {
        if (ati) {
            ARBShaderObjects.glUniformMatrix2ARB((int)a, (boolean)a2, (FloatBuffer)a3);
            return;
        }
        GL20.glUniformMatrix2((int)a, (boolean)a2, (FloatBuffer)a3);
    }

    /*
     * Enabled aggressive block sorting
     */
    public static void setClientActiveTexture(int a) {
        if (!arbVbo) return;
        switch (GL_COMBINE) {
            case 0: {
                GL30.glDeleteFramebuffers((int)a);
                return;
            }
            case 1: {
                ARBFramebufferObject.glDeleteFramebuffers((int)a);
                return;
            }
            case 2: {
                EXTFramebufferObject.glDeleteFramebuffersEXT((int)a);
                return;
            }
        }
    }
}

