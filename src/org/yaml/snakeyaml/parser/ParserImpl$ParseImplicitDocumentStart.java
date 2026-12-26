/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.parser;

import net.minecraft.client.renderer.block.model.ModelBlock$1;
import org.yaml.snakeyaml.events.Event;
import org.yaml.snakeyaml.parser.ParserImpl;
import org.yaml.snakeyaml.parser.ParserImpl$ParseFlowSequenceEntry;
import org.yaml.snakeyaml.parser.Production;
import org.yaml.snakeyaml.tokens.Token;

public class ParserImpl$ParseImplicitDocumentStart
implements Production {
    public final ParserImpl this$0;

    public Event produce() {
        ParserImpl$ParseImplicitDocumentStart a;
        ParserImpl$ParseImplicitDocumentStart parserImpl$ParseImplicitDocumentStart = a;
        Token a2 = parserImpl$ParseImplicitDocumentStart.this$0.scanner.getToken();
        ParserImpl.access$600(parserImpl$ParseImplicitDocumentStart.this$0).push(a2.getStartMark());
        return new ParserImpl$ParseFlowSequenceEntry(a.this$0, true).produce();
    }

    private ParserImpl$ParseImplicitDocumentStart(ParserImpl parserImpl) {
        ParserImpl$ParseImplicitDocumentStart a;
        a.this$0 = parserImpl;
    }

    public ParserImpl$ParseImplicitDocumentStart(ParserImpl a, ModelBlock$1 a2) {
        a3(a);
        ParserImpl$ParseImplicitDocumentStart a3;
    }
}

