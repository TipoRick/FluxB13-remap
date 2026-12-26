/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.parser;

import net.minecraft.client.renderer.block.model.ModelBlock$1;
import org.yaml.snakeyaml.error.Mark;
import org.yaml.snakeyaml.events.DocumentEndEvent;
import org.yaml.snakeyaml.events.Event;
import org.yaml.snakeyaml.parser.ParserImpl;
import org.yaml.snakeyaml.parser.ParserImpl$ParseDocumentStart;
import org.yaml.snakeyaml.parser.Production;
import org.yaml.snakeyaml.tokens.Token;
import org.yaml.snakeyaml.tokens.Token$ID;

public class ParserImpl$ParseFlowSequenceEntryMappingKey
implements Production {
    public final ParserImpl this$0;

    private ParserImpl$ParseFlowSequenceEntryMappingKey(ParserImpl parserImpl) {
        ParserImpl$ParseFlowSequenceEntryMappingKey a;
        a.this$0 = parserImpl;
    }

    public Event produce() {
        Mark a;
        ParserImpl$ParseFlowSequenceEntryMappingKey a2;
        ParserImpl$ParseFlowSequenceEntryMappingKey parserImpl$ParseFlowSequenceEntryMappingKey = a2;
        Token a3 = parserImpl$ParseFlowSequenceEntryMappingKey.this$0.scanner.peekToken();
        Mark a4 = a = a3.getStartMark();
        boolean a5 = false;
        Token$ID[] token$IDArray = new Token$ID[1];
        token$IDArray[0] = Token$ID.Alias;
        if (parserImpl$ParseFlowSequenceEntryMappingKey.this$0.scanner.checkToken(token$IDArray)) {
            a3 = a2.this$0.scanner.getToken();
            a4 = a3.getEndMark();
            a5 = true;
        }
        DocumentEndEvent documentEndEvent = new DocumentEndEvent(a, a4, a5);
        ParserImpl.access$102(a2.this$0, new ParserImpl$ParseDocumentStart(a2.this$0, null));
        return documentEndEvent;
    }

    public ParserImpl$ParseFlowSequenceEntryMappingKey(ParserImpl a, ModelBlock$1 a2) {
        a3(a);
        ParserImpl$ParseFlowSequenceEntryMappingKey a3;
    }
}

