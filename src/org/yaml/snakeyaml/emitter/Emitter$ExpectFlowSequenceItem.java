/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.emitter;

import java.io.IOException;
import net.minecraft.client.renderer.tileentity.TileEntityBannerRenderer$1;
import org.yaml.snakeyaml.emitter.Emitter;
import org.yaml.snakeyaml.emitter.EmitterState;
import org.yaml.snakeyaml.events.MappingEndEvent;

public class Emitter$ExpectFlowSequenceItem
implements EmitterState {
    public final Emitter this$0;

    public void expect() throws IOException {
        Emitter$ExpectFlowSequenceItem a;
        if (Emitter.access$100(a.this$0) instanceof MappingEndEvent) {
            Emitter$ExpectFlowSequenceItem emitter$ExpectFlowSequenceItem = a;
            Emitter.access$1802(emitter$ExpectFlowSequenceItem.this$0, (Integer)Emitter.access$1900(emitter$ExpectFlowSequenceItem.this$0).pop());
            Emitter.access$2010(a.this$0);
            if (Emitter.access$2400(a.this$0).booleanValue()) {
                Emitter$ExpectFlowSequenceItem emitter$ExpectFlowSequenceItem2 = a;
                emitter$ExpectFlowSequenceItem2.this$0.writeIndicator(",", false, false, false);
                emitter$ExpectFlowSequenceItem2.this$0.expectScalar();
            }
            Emitter$ExpectFlowSequenceItem emitter$ExpectFlowSequenceItem3 = a;
            emitter$ExpectFlowSequenceItem3.this$0.writeIndicator("]", false, false, false);
            if (Emitter.access$1000(emitter$ExpectFlowSequenceItem3.this$0).booleanValue()) {
                a.this$0.expectScalar();
            }
            Emitter$ExpectFlowSequenceItem emitter$ExpectFlowSequenceItem4 = a;
            Emitter.access$202(emitter$ExpectFlowSequenceItem4.this$0, (EmitterState)Emitter.access$1500(emitter$ExpectFlowSequenceItem4.this$0).pop());
            return;
        }
        Emitter$ExpectFlowSequenceItem emitter$ExpectFlowSequenceItem = a;
        emitter$ExpectFlowSequenceItem.this$0.writeIndicator(",", false, false, false);
        if (Emitter.access$2400(emitter$ExpectFlowSequenceItem.this$0).booleanValue() || Emitter.access$3200(a.this$0) > Emitter.access$2200(a.this$0) && Emitter.access$1100(a.this$0) || Emitter.access$1000(a.this$0).booleanValue()) {
            a.this$0.expectScalar();
        }
        Emitter$ExpectFlowSequenceItem emitter$ExpectFlowSequenceItem5 = a;
        Emitter.access$1500(emitter$ExpectFlowSequenceItem5.this$0).push(new Emitter$ExpectFlowSequenceItem(a.this$0));
        Emitter.access$1600(emitter$ExpectFlowSequenceItem5.this$0, false, false, false);
    }

    private Emitter$ExpectFlowSequenceItem(Emitter emitter) {
        Emitter$ExpectFlowSequenceItem a;
        a.this$0 = emitter;
    }

    public Emitter$ExpectFlowSequenceItem(Emitter a, TileEntityBannerRenderer$1 a2) {
        a3(a);
        Emitter$ExpectFlowSequenceItem a3;
    }
}

