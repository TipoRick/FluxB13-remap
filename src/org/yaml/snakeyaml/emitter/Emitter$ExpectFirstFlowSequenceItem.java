/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.emitter;

import java.io.IOException;
import net.minecraft.client.renderer.tileentity.TileEntityBannerRenderer$1;
import org.yaml.snakeyaml.emitter.Emitter;
import org.yaml.snakeyaml.emitter.Emitter$ExpectFlowSequenceItem;
import org.yaml.snakeyaml.emitter.EmitterState;
import org.yaml.snakeyaml.events.MappingEndEvent;

public class Emitter$ExpectFirstFlowSequenceItem
implements EmitterState {
    public final Emitter this$0;

    public void expect() throws IOException {
        Emitter$ExpectFirstFlowSequenceItem a;
        if (Emitter.access$100(a.this$0) instanceof MappingEndEvent) {
            Emitter$ExpectFirstFlowSequenceItem emitter$ExpectFirstFlowSequenceItem = a;
            Emitter.access$1802(emitter$ExpectFirstFlowSequenceItem.this$0, (Integer)Emitter.access$1900(emitter$ExpectFirstFlowSequenceItem.this$0).pop());
            Emitter.access$2010(a.this$0);
            a.this$0.writeIndicator("]", false, false, false);
            Emitter$ExpectFirstFlowSequenceItem emitter$ExpectFirstFlowSequenceItem2 = a;
            Emitter.access$202(emitter$ExpectFirstFlowSequenceItem2.this$0, (EmitterState)Emitter.access$1500(emitter$ExpectFirstFlowSequenceItem2.this$0).pop());
            return;
        }
        if (Emitter.access$2400(a.this$0).booleanValue() || Emitter.access$3200(a.this$0) > Emitter.access$2200(a.this$0) && Emitter.access$1100(a.this$0) || Emitter.access$1000(a.this$0).booleanValue()) {
            a.this$0.expectScalar();
        }
        Emitter$ExpectFirstFlowSequenceItem emitter$ExpectFirstFlowSequenceItem = a;
        Emitter.access$1500(emitter$ExpectFirstFlowSequenceItem.this$0).push(new Emitter$ExpectFlowSequenceItem(a.this$0, null));
        Emitter.access$1600(emitter$ExpectFirstFlowSequenceItem.this$0, false, false, false);
    }

    public Emitter$ExpectFirstFlowSequenceItem(Emitter a, TileEntityBannerRenderer$1 a2) {
        a3(a);
        Emitter$ExpectFirstFlowSequenceItem a3;
    }

    private Emitter$ExpectFirstFlowSequenceItem(Emitter emitter) {
        Emitter$ExpectFirstFlowSequenceItem a;
        a.this$0 = emitter;
    }
}

