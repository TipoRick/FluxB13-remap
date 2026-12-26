/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.emitter;

import java.io.IOException;
import net.minecraft.client.renderer.tileentity.TileEntityBannerRenderer$1;
import org.yaml.snakeyaml.emitter.Emitter;
import org.yaml.snakeyaml.emitter.Emitter$ExpectFlowMappingKey;
import org.yaml.snakeyaml.emitter.EmitterState;

public class Emitter$ExpectBlockMappingSimpleValue
implements EmitterState {
    public final Emitter this$0;

    public Emitter$ExpectBlockMappingSimpleValue(Emitter a, TileEntityBannerRenderer$1 a2) {
        a3(a);
        Emitter$ExpectBlockMappingSimpleValue a3;
    }

    public void expect() throws IOException {
        Emitter$ExpectBlockMappingSimpleValue a;
        Emitter$ExpectBlockMappingSimpleValue emitter$ExpectBlockMappingSimpleValue = a;
        emitter$ExpectBlockMappingSimpleValue.this$0.writeIndicator(":", false, false, false);
        Emitter.access$1500(emitter$ExpectBlockMappingSimpleValue.this$0).push(new Emitter$ExpectFlowMappingKey(a.this$0, null));
        Emitter.access$1600(emitter$ExpectBlockMappingSimpleValue.this$0, false, true, false);
    }

    private Emitter$ExpectBlockMappingSimpleValue(Emitter emitter) {
        Emitter$ExpectBlockMappingSimpleValue a;
        a.this$0 = emitter;
    }
}

