/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.emitter;

import java.io.IOException;
import org.yaml.snakeyaml.emitter.Emitter;
import org.yaml.snakeyaml.emitter.EmitterState;
import org.yaml.snakeyaml.events.MappingEndEvent;

public class Emitter$ExpectBlockSequenceItem
implements EmitterState {
    private boolean first;
    public final Emitter this$0;

    public Emitter$ExpectBlockSequenceItem(Emitter emitter, boolean bl) {
        Emitter$ExpectBlockSequenceItem a;
        a.this$0 = emitter;
        a.first = bl;
    }

    public void expect() throws IOException {
        Emitter$ExpectBlockSequenceItem a;
        if (!a.first && Emitter.access$100(a.this$0) instanceof MappingEndEvent) {
            Emitter$ExpectBlockSequenceItem emitter$ExpectBlockSequenceItem = a;
            Emitter.access$1802(emitter$ExpectBlockSequenceItem.this$0, (Integer)Emitter.access$1900(emitter$ExpectBlockSequenceItem.this$0).pop());
            Emitter$ExpectBlockSequenceItem emitter$ExpectBlockSequenceItem2 = a;
            Emitter.access$202(emitter$ExpectBlockSequenceItem2.this$0, (EmitterState)Emitter.access$1500(emitter$ExpectBlockSequenceItem2.this$0).pop());
            return;
        }
        Emitter$ExpectBlockSequenceItem emitter$ExpectBlockSequenceItem = a;
        emitter$ExpectBlockSequenceItem.this$0.expectScalar();
        Emitter$ExpectBlockSequenceItem emitter$ExpectBlockSequenceItem3 = a;
        Emitter.access$3300(emitter$ExpectBlockSequenceItem.this$0, Emitter.access$2100(emitter$ExpectBlockSequenceItem3.this$0));
        emitter$ExpectBlockSequenceItem3.this$0.writeIndicator("-", true, false, true);
        Emitter.access$1500(emitter$ExpectBlockSequenceItem.this$0).push(new Emitter$ExpectBlockSequenceItem(a.this$0, false));
        Emitter.access$1600(emitter$ExpectBlockSequenceItem.this$0, false, false, false);
    }
}

