/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.emitter;

import java.io.IOException;
import net.minecraft.client.renderer.tileentity.TileEntityBannerRenderer$1;
import org.yaml.snakeyaml.emitter.Emitter;
import org.yaml.snakeyaml.emitter.Emitter$ExpectBlockMappingKey;
import org.yaml.snakeyaml.emitter.EmitterState;

public class Emitter$ExpectFlowMappingSimpleValue
implements EmitterState {
    public final Emitter this$0;

    private Emitter$ExpectFlowMappingSimpleValue(Emitter emitter) {
        Emitter$ExpectFlowMappingSimpleValue a;
        a.this$0 = emitter;
    }

    public Emitter$ExpectFlowMappingSimpleValue(Emitter a, TileEntityBannerRenderer$1 a2) {
        a3(a);
        Emitter$ExpectFlowMappingSimpleValue a3;
    }

    public void expect() throws IOException {
        Emitter$ExpectFlowMappingSimpleValue a;
        Emitter$ExpectFlowMappingSimpleValue emitter$ExpectFlowMappingSimpleValue = a;
        emitter$ExpectFlowMappingSimpleValue.this$0.writeIndicator(":", false, false, false);
        Emitter.access$1500(emitter$ExpectFlowMappingSimpleValue.this$0).push(new Emitter$ExpectBlockMappingKey(a.this$0, false));
        Emitter.access$1600(emitter$ExpectFlowMappingSimpleValue.this$0, false, true, false);
    }
}

