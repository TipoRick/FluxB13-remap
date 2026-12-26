/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.io.IOUtils
 */
package today.flux.misc;

import java.io.InputStream;
import net.minecraft.client.resources.IResource;
import net.minecraft.client.resources.data.IMetadataSerializer$1;
import net.minecraft.util.ResourceLocation;
import org.apache.commons.io.IOUtils;

public class Class1329
implements IResource {
    public InputStream method2376() {
        double a = 0.7124999999999999;
        Object[] objectArray = new Object[3];
        objectArray[0] = a;
        objectArray[1] = a;
        objectArray[2] = a;
        return IOUtils.toInputStream((String)String.format("{\"targets\":[\"swap\",\"previous\"],\"passes\":[{\"name\":\"phosphor\",\"intarget\":\"minecraft:main\",\"outtarget\":\"swap\",\"auxtargets\":[{\"name\":\"PrevSampler\",\"id\":\"previous\"}],\"uniforms\":[{\"name\":\"Phosphor\",\"values\":[%.2f, %.2f, %.2f]}]},{\"name\":\"blit\",\"intarget\":\"swap\",\"outtarget\":\"previous\"},{\"name\":\"blit\",\"intarget\":\"swap\",\"outtarget\":\"minecraft:main\"}]}", objectArray));
    }

    public ResourceLocation method2377() {
        return null;
    }

    public IMetadataSerializer$1 method2378(String a) {
        return null;
    }

    public boolean method2379() {
        return false;
    }

    public Class1329() {
        Class1329 a;
    }

    public String method2380() {
        return null;
    }
}

