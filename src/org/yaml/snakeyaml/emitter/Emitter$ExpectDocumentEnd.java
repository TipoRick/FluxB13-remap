/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.emitter;

import java.io.IOException;
import net.minecraft.client.renderer.tileentity.TileEntityBannerRenderer$1;
import org.yaml.snakeyaml.emitter.Emitter;
import org.yaml.snakeyaml.emitter.Emitter$ExpectDocumentStart;
import org.yaml.snakeyaml.emitter.EmitterState;
import org.yaml.snakeyaml.events.DocumentEndEvent;
import org.yaml.snakeyaml.serializer.SerializerException;

public class Emitter$ExpectDocumentEnd
implements EmitterState {
    public final Emitter this$0;

    private Emitter$ExpectDocumentEnd(Emitter emitter) {
        Emitter$ExpectDocumentEnd a;
        a.this$0 = emitter;
    }

    public Emitter$ExpectDocumentEnd(Emitter a, TileEntityBannerRenderer$1 a2) {
        a3(a);
        Emitter$ExpectDocumentEnd a3;
    }

    public void expect() throws IOException {
        Emitter$ExpectDocumentEnd a;
        if (Emitter.access$100(a.this$0) instanceof DocumentEndEvent) {
            Emitter$ExpectDocumentEnd emitter$ExpectDocumentEnd = a;
            emitter$ExpectDocumentEnd.this$0.expectScalar();
            if (((DocumentEndEvent)Emitter.access$100(emitter$ExpectDocumentEnd.this$0)).getExplicit()) {
                Emitter$ExpectDocumentEnd emitter$ExpectDocumentEnd2 = a;
                emitter$ExpectDocumentEnd2.this$0.writeIndicator("...", true, false, false);
                emitter$ExpectDocumentEnd2.this$0.expectScalar();
            }
            Emitter$ExpectDocumentEnd emitter$ExpectDocumentEnd3 = a;
            emitter$ExpectDocumentEnd3.this$0.processScalar();
            Emitter.access$202(emitter$ExpectDocumentEnd3.this$0, new Emitter$ExpectDocumentStart(a.this$0, false));
            return;
        }
        throw new SerializerException(new StringBuilder().insert(0, "expected DocumentEndEvent, but got ").append(Emitter.access$100(a.this$0)).toString());
    }
}

