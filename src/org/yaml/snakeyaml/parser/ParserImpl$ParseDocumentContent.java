/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.parser;

import net.minecraft.client.renderer.block.model.ModelBlock$1;
import org.yaml.snakeyaml.events.Event;
import org.yaml.snakeyaml.events.SequenceEndEvent;
import org.yaml.snakeyaml.parser.ParserImpl;
import org.yaml.snakeyaml.parser.ParserImpl$ParseFlowSequenceEntry;
import org.yaml.snakeyaml.parser.Production;
import org.yaml.snakeyaml.tokens.Token;

public class ParserImpl$ParseDocumentContent
implements Production {
    public final ParserImpl this$0;

    private ParserImpl$ParseDocumentContent(ParserImpl parserImpl) {
        ParserImpl$ParseDocumentContent a;
        a.this$0 = parserImpl;
    }

    public Event produce() {
        ParserImpl$ParseDocumentContent a;
        ParserImpl.access$102(a.this$0, new ParserImpl$ParseFlowSequenceEntry(a.this$0, false));
        Token a2 = a.this$0.scanner.peekToken();
        return new SequenceEndEvent(a2.getStartMark(), a2.getEndMark());
    }

    public ParserImpl$ParseDocumentContent(ParserImpl a, ModelBlock$1 a2) {
        a3(a);
        ParserImpl$ParseDocumentContent a3;
    }
}

