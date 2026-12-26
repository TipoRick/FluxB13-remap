/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.emitter;

import java.io.IOException;
import net.minecraft.client.renderer.tileentity.TileEntityBannerRenderer$1;
import org.yaml.snakeyaml.emitter.Emitter;
import org.yaml.snakeyaml.emitter.Emitter$ExpectDocumentEnd;
import org.yaml.snakeyaml.emitter.EmitterState;

public class Emitter$ExpectFirstBlockMappingKey
implements EmitterState {
    public final Emitter this$0;

    public Emitter$ExpectFirstBlockMappingKey(Emitter a, TileEntityBannerRenderer$1 a2) {
        a3(a);
        Emitter$ExpectFirstBlockMappingKey a3;
    }

    private Emitter$ExpectFirstBlockMappingKey(Emitter emitter) {
        Emitter$ExpectFirstBlockMappingKey a;
        a.this$0 = emitter;
    }

    public void expect() throws IOException {
        Emitter$ExpectFirstBlockMappingKey a;
        Emitter$ExpectFirstBlockMappingKey emitter$ExpectFirstBlockMappingKey = a;
        Emitter.access$1500(emitter$ExpectFirstBlockMappingKey.this$0).push(new Emitter$ExpectDocumentEnd(a.this$0, null));
        Emitter.access$1600(emitter$ExpectFirstBlockMappingKey.this$0, true, false, false);
    }
}

