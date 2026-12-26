/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.emitter;

import java.io.IOException;
import org.yaml.snakeyaml.emitter.Emitter;
import org.yaml.snakeyaml.emitter.Emitter$ExpectFlowMappingSimpleValue;
import org.yaml.snakeyaml.emitter.EmitterState;
import org.yaml.snakeyaml.events.SequenceEndEvent;
import today.flux.misc.Class1315;

public class Emitter$ExpectBlockMappingKey
implements EmitterState {
    public final Emitter this$0;
    private boolean first;

    public Emitter$ExpectBlockMappingKey(Emitter emitter, boolean bl) {
        Emitter$ExpectBlockMappingKey a;
        a.this$0 = emitter;
        a.first = bl;
    }

    public void expect() throws IOException {
        Emitter$ExpectBlockMappingKey a;
        if (!a.first && Emitter.access$100(a.this$0) instanceof SequenceEndEvent) {
            Emitter$ExpectBlockMappingKey emitter$ExpectBlockMappingKey = a;
            Emitter.access$1802(emitter$ExpectBlockMappingKey.this$0, (Integer)Emitter.access$1900(emitter$ExpectBlockMappingKey.this$0).pop());
            Emitter$ExpectBlockMappingKey emitter$ExpectBlockMappingKey2 = a;
            Emitter.access$202(emitter$ExpectBlockMappingKey2.this$0, (EmitterState)Emitter.access$1500(emitter$ExpectBlockMappingKey2.this$0).pop());
            return;
        }
        Emitter$ExpectBlockMappingKey emitter$ExpectBlockMappingKey = a;
        emitter$ExpectBlockMappingKey.this$0.expectScalar();
        if (Emitter.access$2700(emitter$ExpectBlockMappingKey.this$0)) {
            Emitter$ExpectBlockMappingKey emitter$ExpectBlockMappingKey3 = a;
            Emitter.access$1500(emitter$ExpectBlockMappingKey3.this$0).push(new Emitter$ExpectFlowMappingSimpleValue(a.this$0, null));
            Emitter.access$1600(emitter$ExpectBlockMappingKey3.this$0, false, true, true);
            return;
        }
        Emitter$ExpectBlockMappingKey emitter$ExpectBlockMappingKey4 = a;
        emitter$ExpectBlockMappingKey4.this$0.writeIndicator("?", true, false, true);
        Emitter.access$1500(emitter$ExpectBlockMappingKey4.this$0).push(new Class1315(a.this$0, null));
        Emitter.access$1600(emitter$ExpectBlockMappingKey4.this$0, false, true, false);
    }
}

