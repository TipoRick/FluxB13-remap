/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.io.IOUtils
 *  org.apache.commons.lang3.StringUtils
 *  org.lwjgl.BufferUtils
 */
package net.minecraft.client.shader;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.shader.ShaderLoader$ShaderType;
import net.minecraft.client.shader.ShaderManager;
import net.minecraft.client.util.JsonException;
import net.minecraft.util.ResourceLocation;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;
import org.lwjgl.BufferUtils;

public class ShaderLoader {
    private final ShaderLoader$ShaderType shaderType;
    private int shader;
    private int shaderAttachCount;
    private final String shaderFilename;

    public static ShaderLoader loadShader(IResourceManager a, ShaderLoader$ShaderType a2, String a3) throws IOException {
        ShaderLoader a4 = (ShaderLoader)a2.getLoadedShaders().get(a3);
        if (a4 == null) {
            ResourceLocation a5 = new ResourceLocation(new StringBuilder().insert(0, "shaders/program/").append(a3).append(a2.getShaderExtension()).toString());
            byte[] a6 = ShaderLoader.toByteArray(new BufferedInputStream(a.getResource(a5).getInputStream()));
            ByteBuffer a7 = BufferUtils.createByteBuffer((int)a6.length);
            a7.put(a6);
            a7.position(0);
            int a8 = OpenGlHelper.glCreateShader(a2.getShaderMode());
            OpenGlHelper.glShaderSource(a8, a7);
            OpenGlHelper.glDeleteShader(a8);
            if (OpenGlHelper.glGetProgrami(a8, OpenGlHelper.GL_OPERAND0_ALPHA) == 0) {
                JsonException jsonException;
                String a9 = StringUtils.trim((String)OpenGlHelper.glGetProgramInfoLog(a8, 32768));
                jsonException.func_151380_a(new StringBuilder().insert(0, "Couldn't compile ").append(a2.getShaderName()).append(" program: ").append(a9).toString());
                jsonException = new JsonException(a5.getResourceDomain());
                throw jsonException;
            }
            a4 = new ShaderLoader(a2, a8, a3);
            a2.getLoadedShaders().put(a3, a4);
        }
        return a4;
    }

    public void attachShader(ShaderManager shaderManager) {
        ShaderLoader a;
        ++a.shader;
        OpenGlHelper.glAttachShader(shaderManager.getProgram(), a.shaderAttachCount);
    }

    public void deleteShader(ShaderManager a) {
        ShaderLoader a2;
        ShaderLoader shaderLoader = a2;
        --shaderLoader.shader;
        if (shaderLoader.shader <= 0) {
            ShaderLoader shaderLoader2 = a2;
            OpenGlHelper.glLinkProgram(shaderLoader2.shaderAttachCount);
            shaderLoader2.shaderType.getLoadedShaders().remove(a2.shaderFilename);
        }
    }

    public static byte[] toByteArray(BufferedInputStream a) throws IOException {
        try {
            byte[] a2 = IOUtils.toByteArray((InputStream)a);
            return a2;
        }
        finally {
            a.close();
        }
    }

    public String getShaderFilename() {
        ShaderLoader a;
        return a.shaderFilename;
    }

    /*
     * WARNING - void declaration
     */
    private ShaderLoader(ShaderLoader$ShaderType shaderLoader$ShaderType, int n, String string) {
        void a;
        void a2;
        ShaderLoader a3;
        ShaderLoader shaderLoader = a3;
        ShaderLoader shaderLoader2 = a3;
        shaderLoader2.shader = 0;
        shaderLoader2.shaderType = a2;
        shaderLoader.shaderAttachCount = a;
        shaderLoader.shaderFilename = string;
    }

    public static String method2758(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = (2 ^ 5) << 4 ^ (2 ^ 5);
        int cfr_ignored_0 = (3 ^ 5) << 4 ^ (3 << 2 ^ 1);
        int n4 = n2;
        int n5 = 3 << 3 ^ 2;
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
}

