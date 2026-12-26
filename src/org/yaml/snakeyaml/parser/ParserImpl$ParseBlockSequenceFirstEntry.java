/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.parser;

import net.minecraft.client.renderer.block.model.ModelBlock$1;
import org.yaml.snakeyaml.events.Event;
import org.yaml.snakeyaml.parser.ParserImpl;
import org.yaml.snakeyaml.parser.ParserImpl$ParseDocumentEnd;
import org.yaml.snakeyaml.parser.Production;
import org.yaml.snakeyaml.tokens.Token;
import org.yaml.snakeyaml.tokens.Token$ID;

public class ParserImpl$ParseBlockSequenceFirstEntry
implements Production {
    public final ParserImpl this$0;

    private ParserImpl$ParseBlockSequenceFirstEntry(ParserImpl parserImpl) {
        ParserImpl$ParseBlockSequenceFirstEntry a;
        a.this$0 = parserImpl;
    }

    public ParserImpl$ParseBlockSequenceFirstEntry(ParserImpl a, ModelBlock$1 a2) {
        a3(a);
        ParserImpl$ParseBlockSequenceFirstEntry a3;
    }

    public Event produce() {
        ParserImpl$ParseBlockSequenceFirstEntry a;
        ParserImpl$ParseBlockSequenceFirstEntry parserImpl$ParseBlockSequenceFirstEntry = a;
        Token a2 = parserImpl$ParseBlockSequenceFirstEntry.this$0.scanner.getToken();
        Token$ID[] token$IDArray = new Token$ID[3];
        token$IDArray[0] = Token$ID.Value;
        token$IDArray[1] = Token$ID.BlockSequenceStart;
        token$IDArray[2] = Token$ID.FlowEntry;
        if (!parserImpl$ParseBlockSequenceFirstEntry.this$0.scanner.checkToken(token$IDArray)) {
            ParserImpl$ParseBlockSequenceFirstEntry parserImpl$ParseBlockSequenceFirstEntry2 = a;
            ParserImpl.access$1100(parserImpl$ParseBlockSequenceFirstEntry2.this$0).push(new ParserImpl$ParseDocumentEnd(a.this$0, null));
            return ParserImpl.access$2200(parserImpl$ParseBlockSequenceFirstEntry2.this$0);
        }
        ParserImpl$ParseBlockSequenceFirstEntry parserImpl$ParseBlockSequenceFirstEntry3 = a;
        ParserImpl.access$102(parserImpl$ParseBlockSequenceFirstEntry3.this$0, new ParserImpl$ParseDocumentEnd(a.this$0, null));
        return ParserImpl.access$1200(parserImpl$ParseBlockSequenceFirstEntry3.this$0, a2.getEndMark());
    }
}

