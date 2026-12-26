/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

import java.io.IOException;
import net.minecraft.client.renderer.tileentity.TileEntityBannerRenderer$1;
import org.yaml.snakeyaml.emitter.Emitter;
import org.yaml.snakeyaml.emitter.Emitter$ExpectBlockMappingKey;
import org.yaml.snakeyaml.emitter.EmitterState;

public class Class1315
implements EmitterState {
    public final Emitter emitter;

    private Class1315(Emitter emitter) {
        Class1315 a;
        a.emitter = emitter;
    }

    public void method760() throws IOException {
        Class1315 a;
        Class1315 class1315 = a;
        class1315.emitter.expectScalar();
        class1315.emitter.writeIndicator(":", true, false, true);
        Emitter.access$1500(class1315.emitter).push(new Emitter$ExpectBlockMappingKey(a.emitter, false));
        Emitter.access$1600(class1315.emitter, false, true, false);
    }

    public Class1315(Emitter a, TileEntityBannerRenderer$1 a2) {
        a3(a);
        Class1315 a3;
    }
}

