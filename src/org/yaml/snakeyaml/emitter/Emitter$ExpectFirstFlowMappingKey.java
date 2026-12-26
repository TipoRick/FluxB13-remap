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

public class Emitter$ExpectFirstFlowMappingKey
implements EmitterState {
    public final Emitter this$0;

    private Emitter$ExpectFirstFlowMappingKey(Emitter emitter) {
        Emitter$ExpectFirstFlowMappingKey a;
        a.this$0 = emitter;
    }

    public void expect() throws IOException {
        Emitter$ExpectFirstFlowMappingKey a;
        if (Emitter.access$100(a.this$0) instanceof SequenceEndEvent) {
            Emitter$ExpectFirstFlowMappingKey emitter$ExpectFirstFlowMappingKey = a;
            Emitter.access$1802(emitter$ExpectFirstFlowMappingKey.this$0, (Integer)Emitter.access$1900(emitter$ExpectFirstFlowMappingKey.this$0).pop());
            Emitter.access$2010(a.this$0);
            a.this$0.writeIndicator("}", false, false, false);
            Emitter$ExpectFirstFlowMappingKey emitter$ExpectFirstFlowMappingKey2 = a;
            Emitter.access$202(emitter$ExpectFirstFlowMappingKey2.this$0, (EmitterState)Emitter.access$1500(emitter$ExpectFirstFlowMappingKey2.this$0).pop());
            return;
        }
        if (Emitter.access$2400(a.this$0).booleanValue() || Emitter.access$3200(a.this$0) > Emitter.access$2200(a.this$0) && Emitter.access$1100(a.this$0) || Emitter.access$1000(a.this$0).booleanValue()) {
            a.this$0.expectScalar();
        }
        if (!Emitter.access$2400(a.this$0).booleanValue() && Emitter.access$2700(a.this$0)) {
            Emitter$ExpectFirstFlowMappingKey emitter$ExpectFirstFlowMappingKey = a;
            Emitter.access$1500(emitter$ExpectFirstFlowMappingKey.this$0).push(new Emitter$ExpectBlockMappingSimpleValue(a.this$0, null));
            Emitter.access$1600(emitter$ExpectFirstFlowMappingKey.this$0, false, true, true);
            return;
        }
        Emitter$ExpectFirstFlowMappingKey emitter$ExpectFirstFlowMappingKey = a;
        emitter$ExpectFirstFlowMappingKey.this$0.writeIndicator("?", true, false, false);
        Emitter.access$1500(emitter$ExpectFirstFlowMappingKey.this$0).push(new Emitter$ExpectFlowMappingValue(a.this$0, null));
        Emitter.access$1600(emitter$ExpectFirstFlowMappingKey.this$0, false, true, false);
    }

    public Emitter$ExpectFirstFlowMappingKey(Emitter a, TileEntityBannerRenderer$1 a2) {
        a3(a);
        Emitter$ExpectFirstFlowMappingKey a3;
    }
}

