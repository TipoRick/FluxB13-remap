/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.emitter;

import java.io.IOException;
import net.minecraft.client.renderer.tileentity.TileEntityBannerRenderer$1;
import org.yaml.snakeyaml.emitter.Emitter;
import org.yaml.snakeyaml.emitter.EmitterState;
import org.yaml.snakeyaml.serializer.SerializerException;

public class Emitter$ExpectNothing
implements EmitterState {
    public final Emitter this$0;

    private Emitter$ExpectNothing(Emitter emitter) {
        Emitter$ExpectNothing a;
        a.this$0 = emitter;
    }

    public Emitter$ExpectNothing(Emitter a, TileEntityBannerRenderer$1 a2) {
        a3(a);
        Emitter$ExpectNothing a3;
    }

    public void expect() throws IOException {
        Emitter$ExpectNothing a;
        throw new SerializerException(new StringBuilder().insert(0, "expecting nothing, but got ").append(Emitter.access$100(a.this$0)).toString());
    }
}

