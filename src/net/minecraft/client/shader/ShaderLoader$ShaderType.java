/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 */
package net.minecraft.client.shader;

import com.google.common.collect.Maps;
import java.util.Map;
import net.minecraft.client.renderer.OpenGlHelper;

public final class ShaderLoader$ShaderType
extends Enum {
    public static final /* enum */ ShaderLoader$ShaderType VERTEX = new ShaderLoader$ShaderType("VERTEX", 0, "vertex", ".vsh", OpenGlHelper.GL_SOURCE0_RGB);
    private final String shaderName;
    public static final /* enum */ ShaderLoader$ShaderType FRAGMENT = new ShaderLoader$ShaderType("FRAGMENT", 1, "fragment", ".fsh", OpenGlHelper.GL_SOURCE2_RGB);
    private static final ShaderLoader$ShaderType[] $VALUES;
    private final String shaderExtension;
    private final Map loadedShaders;
    private final int shaderMode;

    public static ShaderLoader$ShaderType valueOf(String a) {
        return Enum.valueOf(ShaderLoader$ShaderType.class, a);
    }

    public String getShaderName() {
        ShaderLoader$ShaderType a;
        return a.shaderName;
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private ShaderLoader$ShaderType(int n) {
        void var5_3;
        void a;
        void a2;
        void var2_-1;
        void var1_-1;
        ShaderLoader$ShaderType a3;
        ShaderLoader$ShaderType shaderLoader$ShaderType = a3;
        a3.loadedShaders = Maps.newHashMap();
        a3.shaderName = a2;
        shaderLoader$ShaderType.shaderExtension = a;
        shaderLoader$ShaderType.shaderMode = var5_3;
    }

    public String getShaderExtension() {
        ShaderLoader$ShaderType a;
        return a.shaderExtension;
    }

    static {
        ShaderLoader$ShaderType[] shaderLoader$ShaderTypeArray = new ShaderLoader$ShaderType[2];
        shaderLoader$ShaderTypeArray[0] = VERTEX;
        shaderLoader$ShaderTypeArray[1] = FRAGMENT;
        $VALUES = shaderLoader$ShaderTypeArray;
    }

    public int getShaderMode() {
        ShaderLoader$ShaderType a;
        return a.shaderMode;
    }

    public static ShaderLoader$ShaderType[] values() {
        return (ShaderLoader$ShaderType[])$VALUES.clone();
    }

    public Map getLoadedShaders() {
        ShaderLoader$ShaderType a;
        return a.loadedShaders;
    }
}

