/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.emitter;

import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.TreeSet;
import org.yaml.snakeyaml.emitter.Emitter;
import org.yaml.snakeyaml.emitter.Emitter$ExpectFirstBlockMappingKey;
import org.yaml.snakeyaml.emitter.Emitter$ExpectNothing;
import org.yaml.snakeyaml.emitter.EmitterState;
import org.yaml.snakeyaml.events.DocumentStartEvent;
import org.yaml.snakeyaml.events.StreamStartEvent;
import org.yaml.snakeyaml.serializer.SerializerException;

public class Emitter$ExpectDocumentStart
implements EmitterState {
    public final Emitter this$0;
    private boolean first;

    public Emitter$ExpectDocumentStart(Emitter emitter, boolean bl) {
        Emitter$ExpectDocumentStart a;
        a.this$0 = emitter;
        a.first = bl;
    }

    public void expect() throws IOException {
        Emitter$ExpectDocumentStart a;
        if (Emitter.access$100(a.this$0) instanceof DocumentStartEvent) {
            Object a2;
            DocumentStartEvent a3 = (DocumentStartEvent)Emitter.access$100(a.this$0);
            if ((a3.getVersion() != null || a3.getTags() != null) && Emitter.access$400(a.this$0)) {
                Emitter$ExpectDocumentStart emitter$ExpectDocumentStart = a;
                emitter$ExpectDocumentStart.this$0.writeIndicator("...", true, false, false);
                emitter$ExpectDocumentStart.this$0.expectScalar();
            }
            if (a3.getVersion() != null) {
                Emitter$ExpectDocumentStart emitter$ExpectDocumentStart = a;
                a2 = Emitter.access$500(emitter$ExpectDocumentStart.this$0, a3.getVersion());
                emitter$ExpectDocumentStart.this$0.processAnchor((String)a2);
            }
            Emitter.access$602(a.this$0, new LinkedHashMap(Emitter.access$700()));
            if (a3.getTags() != null) {
                Iterator a4;
                a2 = new TreeSet(a3.getTags().keySet());
                Iterator iterator = a4 = a2.iterator();
                while (iterator.hasNext()) {
                    String a5 = (String)a4.next();
                    String a6 = (String)a3.getTags().get(a5);
                    Emitter.access$600(a.this$0).put(a6, a5);
                    Emitter$ExpectDocumentStart emitter$ExpectDocumentStart = a;
                    String a7 = Emitter.access$800(emitter$ExpectDocumentStart.this$0, a5);
                    String a8 = Emitter.access$900(emitter$ExpectDocumentStart.this$0, a6);
                    emitter$ExpectDocumentStart.this$0.writeTagDirective(a7, a8);
                    iterator = a4;
                }
            }
            boolean a9 = !(!a.first || a3.getExplicit() || Emitter.access$2400(a.this$0).booleanValue() || a3.getVersion() != null || a3.getTags() != null && !a3.getTags().isEmpty() || Emitter.access$2300(a.this$0));
            if (!a9) {
                Emitter$ExpectDocumentStart emitter$ExpectDocumentStart = a;
                emitter$ExpectDocumentStart.this$0.expectScalar();
                emitter$ExpectDocumentStart.this$0.writeIndicator("---", true, false, false);
                if (Emitter.access$2400(emitter$ExpectDocumentStart.this$0).booleanValue()) {
                    a.this$0.expectScalar();
                }
            }
            Emitter.access$202(a.this$0, new Emitter$ExpectFirstBlockMappingKey(a.this$0, null));
            return;
        }
        if (Emitter.access$100(a.this$0) instanceof StreamStartEvent) {
            Emitter$ExpectDocumentStart emitter$ExpectDocumentStart = a;
            emitter$ExpectDocumentStart.this$0.expectAlias();
            Emitter.access$202(emitter$ExpectDocumentStart.this$0, new Emitter$ExpectNothing(a.this$0, null));
            return;
        }
        throw new SerializerException(new StringBuilder().insert(0, "expected DocumentStartEvent, but got ").append(Emitter.access$100(a.this$0)).toString());
    }
}

