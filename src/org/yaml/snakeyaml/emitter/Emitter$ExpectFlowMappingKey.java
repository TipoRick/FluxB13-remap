/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.emitter;

import java.io.IOException;
import net.minecraft.client.renderer.tileentity.TileEntityBannerRenderer$1;
import org.yaml.snakeyaml.emitter.Emitter;
import org.yaml.snakeyaml.emitter.Emitter$ExpectBlockMappingSimpleValue;
import org.yaml.snakeyaml.emitter.Emitter$ExpectFlowMappingValue;
import org.yaml.snakeyaml.emitter.EmitterState;
import org.yaml.snakeyaml.events.SequenceEndEvent;

public class Emitter$ExpectFlowMappingKey
implements EmitterState {
    public final Emitter this$0;

    public void expect() throws IOException {
        Emitter$ExpectFlowMappingKey a;
        if (Emitter.access$100(a.this$0) instanceof SequenceEndEvent) {
            Emitter$ExpectFlowMappingKey emitter$ExpectFlowMappingKey = a;
            Emitter.access$1802(emitter$ExpectFlowMappingKey.this$0, (Integer)Emitter.access$1900(emitter$ExpectFlowMappingKey.this$0).pop());
            Emitter.access$2010(a.this$0);
            if (Emitter.access$2400(a.this$0).booleanValue()) {
                Emitter$ExpectFlowMappingKey emitter$ExpectFlowMappingKey2 = a;
                emitter$ExpectFlowMappingKey2.this$0.writeIndicator(",", false, false, false);
                emitter$ExpectFlowMappingKey2.this$0.expectScalar();
            }
            if (Emitter.access$1000(a.this$0).booleanValue()) {
                a.this$0.expectScalar();
            }
            Emitter$ExpectFlowMappingKey emitter$ExpectFlowMappingKey3 = a;
            emitter$ExpectFlowMappingKey3.this$0.writeIndicator("}", false, false, false);
            Emitter.access$202(emitter$ExpectFlowMappingKey3.this$0, (EmitterState)Emitter.access$1500(a.this$0).pop());
            return;
        }
        Emitter$ExpectFlowMappingKey emitter$ExpectFlowMappingKey = a;
        emitter$ExpectFlowMappingKey.this$0.writeIndicator(",", false, false, false);
        if (Emitter.access$2400(emitter$ExpectFlowMappingKey.this$0).booleanValue() || Emitter.access$3200(a.this$0) > Emitter.access$2200(a.this$0) && Emitter.access$1100(a.this$0) || Emitter.access$1000(a.this$0).booleanValue()) {
            a.this$0.expectScalar();
        }
        if (!Emitter.access$2400(a.this$0).booleanValue() && Emitter.access$2700(a.this$0)) {
            Emitter$ExpectFlowMappingKey emitter$ExpectFlowMappingKey4 = a;
            Emitter.access$1500(emitter$ExpectFlowMappingKey4.this$0).push(new Emitter$ExpectBlockMappingSimpleValue(a.this$0, null));
            Emitter.access$1600(emitter$ExpectFlowMappingKey4.this$0, false, true, true);
            return;
        }
        Emitter$ExpectFlowMappingKey emitter$ExpectFlowMappingKey5 = a;
        emitter$ExpectFlowMappingKey5.this$0.writeIndicator("?", true, false, false);
        Emitter.access$1500(emitter$ExpectFlowMappingKey5.this$0).push(new Emitter$ExpectFlowMappingValue(a.this$0, null));
        Emitter.access$1600(emitter$ExpectFlowMappingKey5.this$0, false, true, false);
    }

    public Emitter$ExpectFlowMappingKey(Emitter a, TileEntityBannerRenderer$1 a2) {
        a3(a);
        Emitter$ExpectFlowMappingKey a3;
    }

    private Emitter$ExpectFlowMappingKey(Emitter emitter) {
        Emitter$ExpectFlowMappingKey a;
        a.this$0 = emitter;
    }
}

