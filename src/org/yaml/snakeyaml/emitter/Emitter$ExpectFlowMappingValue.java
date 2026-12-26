/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.emitter;

import java.io.IOException;
import net.minecraft.client.renderer.tileentity.TileEntityBannerRenderer$1;
import org.yaml.snakeyaml.emitter.Emitter;
import org.yaml.snakeyaml.emitter.Emitter$ExpectFlowMappingKey;
import org.yaml.snakeyaml.emitter.EmitterState;

public class Emitter$ExpectFlowMappingValue
implements EmitterState {
    public final Emitter this$0;

    public void expect() throws IOException {
        Emitter$ExpectFlowMappingValue a;
        if (Emitter.access$2400(a.this$0).booleanValue() || Emitter.access$3200(a.this$0) > Emitter.access$2200(a.this$0) || Emitter.access$1000(a.this$0).booleanValue()) {
            a.this$0.expectScalar();
        }
        Emitter$ExpectFlowMappingValue emitter$ExpectFlowMappingValue = a;
        emitter$ExpectFlowMappingValue.this$0.writeIndicator(":", true, false, false);
        Emitter.access$1500(emitter$ExpectFlowMappingValue.this$0).push(new Emitter$ExpectFlowMappingKey(a.this$0, null));
        Emitter.access$1600(emitter$ExpectFlowMappingValue.this$0, false, true, false);
    }

    public Emitter$ExpectFlowMappingValue(Emitter a, TileEntityBannerRenderer$1 a2) {
        a3(a);
        Emitter$ExpectFlowMappingValue a3;
    }

    private Emitter$ExpectFlowMappingValue(Emitter emitter) {
        Emitter$ExpectFlowMappingValue a;
        a.this$0 = emitter;
    }
}

