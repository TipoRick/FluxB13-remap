/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.emitter;

import java.io.IOException;
import net.minecraft.client.renderer.tileentity.TileEntityBannerRenderer$1;
import org.yaml.snakeyaml.emitter.Emitter;
import org.yaml.snakeyaml.emitter.Emitter$ExpectBlockMappingKey;
import org.yaml.snakeyaml.emitter.EmitterState;

public class Emitter$ExpectFirstBlockSequenceItem
implements EmitterState {
    public final Emitter this$0;

    private Emitter$ExpectFirstBlockSequenceItem(Emitter emitter) {
        Emitter$ExpectFirstBlockSequenceItem a;
        a.this$0 = emitter;
    }

    public Emitter$ExpectFirstBlockSequenceItem(Emitter a, TileEntityBannerRenderer$1 a2) {
        a3(a);
        Emitter$ExpectFirstBlockSequenceItem a3;
    }

    public void expect() throws IOException {
        Emitter$ExpectFirstBlockSequenceItem a;
        new Emitter$ExpectBlockMappingKey(a.this$0, true).expect();
    }
}

