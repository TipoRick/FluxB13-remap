/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonDeserializationContext
 *  com.google.gson.JsonDeserializer
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParseException
 *  org.lwjgl.util.vector.Vector3f
 */
package net.minecraft.client.renderer.block.model;

import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import java.lang.reflect.Type;
import net.minecraft.client.renderer.block.model.ItemTransformVec3f;
import net.minecraft.util.JsonUtils;
import net.minecraft.util.MathHelper;
import org.lwjgl.util.vector.Vector3f;

public class ItemTransformVec3f$Deserializer
implements JsonDeserializer {
    private static final Vector3f ROTATION_DEFAULT;
    private static final Vector3f TRANSLATION_DEFAULT;
    private static final Vector3f SCALE_DEFAULT;

    public ItemTransformVec3f deserialize(JsonElement a, Type a2, JsonDeserializationContext a3) throws JsonParseException {
        ItemTransformVec3f$Deserializer a4;
        JsonObject a5 = a.getAsJsonObject();
        ItemTransformVec3f$Deserializer itemTransformVec3f$Deserializer = a4;
        Vector3f a6 = itemTransformVec3f$Deserializer.parseVector3f(a5, "rotation", ROTATION_DEFAULT);
        Vector3f a7 = itemTransformVec3f$Deserializer.parseVector3f(a5, "translation", TRANSLATION_DEFAULT);
        a7.scale(0.0625f);
        Vector3f vector3f = a7;
        vector3f.x = MathHelper.clamp_float(vector3f.x, -1.5f, 1.5f);
        vector3f.y = MathHelper.clamp_float(vector3f.y, -1.5f, 1.5f);
        vector3f.z = MathHelper.clamp_float(vector3f.z, -1.5f, 1.5f);
        Vector3f a8 = a4.parseVector3f(a5, "scale", SCALE_DEFAULT);
        a8.x = MathHelper.clamp_float(a8.x, -4.0f, 4.0f);
        a8.y = MathHelper.clamp_float(a8.y, -4.0f, 4.0f);
        a8.z = MathHelper.clamp_float(a8.z, -4.0f, 4.0f);
        return new ItemTransformVec3f(a6, a7, a8);
    }

    private Vector3f parseVector3f(JsonObject a, String a2, Vector3f a3) {
        int a4;
        if (!a.has(a2)) {
            return a3;
        }
        JsonArray a5 = JsonUtils.getJsonArray(a, a2);
        if (a5.size() != 3) {
            throw new JsonParseException(new StringBuilder().insert(0, "Expected 3 ").append(a2).append(" values, found: ").append(a5.size()).toString());
        }
        float[] a6 = new float[3];
        int n = a4 = 0;
        while (n < a6.length) {
            int n2 = a4;
            float f = JsonUtils.getFloat(a5.get(a4), new StringBuilder().insert(0, a2).append("[").append(n2).append("]").toString());
            a6[n2] = f;
            n = ++a4;
        }
        return new Vector3f(a6[0], a6[1], a6[2]);
    }

    public static ItemTransformVec3f$Deserializer() {
        ROTATION_DEFAULT = new Vector3f(0.0f, 0.0f, 0.0f);
        TRANSLATION_DEFAULT = new Vector3f(0.0f, 0.0f, 0.0f);
        SCALE_DEFAULT = new Vector3f(1.0f, 1.0f, 1.0f);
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
}

