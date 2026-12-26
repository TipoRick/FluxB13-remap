/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.parser;

import net.minecraft.client.renderer.block.model.ModelBlock$1;
import org.yaml.snakeyaml.error.Mark;
import org.yaml.snakeyaml.error.YAMLException;
import org.yaml.snakeyaml.events.DocumentStartEvent;
import org.yaml.snakeyaml.events.Event;
import org.yaml.snakeyaml.events.StreamStartEvent;
import org.yaml.snakeyaml.parser.ParserException;
import org.yaml.snakeyaml.parser.ParserImpl;
import org.yaml.snakeyaml.parser.ParserImpl$ParseFlowSequenceEntryMappingKey;
import org.yaml.snakeyaml.parser.Production;
import org.yaml.snakeyaml.parser.VersionTagsTuple;
import org.yaml.snakeyaml.tokens.FlowSequenceEndToken;
import org.yaml.snakeyaml.tokens.Token;
import org.yaml.snakeyaml.tokens.Token$ID;
import today.flux.misc.Class1194;

public class ParserImpl$ParseDocumentStart
implements Production {
    public final ParserImpl this$0;

    private ParserImpl$ParseDocumentStart(ParserImpl parserImpl) {
        ParserImpl$ParseDocumentStart a;
        a.this$0 = parserImpl;
    }

    public ParserImpl$ParseDocumentStart(ParserImpl a, ModelBlock$1 a2) {
        a3(a);
        ParserImpl$ParseDocumentStart a3;
    }

    public Event produce() {
        ParserImpl$ParseDocumentStart a;
        ParserImpl$ParseDocumentStart parserImpl$ParseDocumentStart = a;
        while (true) {
            Token$ID[] token$IDArray = new Token$ID[1];
            token$IDArray[0] = Token$ID.Alias;
            if (!parserImpl$ParseDocumentStart.this$0.scanner.checkToken(token$IDArray)) break;
            ParserImpl$ParseDocumentStart parserImpl$ParseDocumentStart2 = a;
            parserImpl$ParseDocumentStart = parserImpl$ParseDocumentStart2;
            parserImpl$ParseDocumentStart2.this$0.scanner.getToken();
        }
        Token$ID[] token$IDArray = new Token$ID[1];
        token$IDArray[0] = Token$ID.StreamStart;
        if (!a.this$0.scanner.checkToken(token$IDArray)) {
            ParserImpl$ParseDocumentStart parserImpl$ParseDocumentStart3 = a;
            Token a2 = parserImpl$ParseDocumentStart3.this$0.scanner.peekToken();
            Mark a3 = a2.getStartMark();
            VersionTagsTuple a4 = ParserImpl.access$900(parserImpl$ParseDocumentStart3.this$0);
            Token$ID[] token$IDArray2 = new Token$ID[1];
            token$IDArray2[0] = Token$ID.FlowSequenceEnd;
            if (!parserImpl$ParseDocumentStart3.this$0.scanner.checkToken(token$IDArray2)) {
                throw new ParserException(null, null, "expected '<document start>', but found " + (Object)((Object)a.this$0.scanner.peekToken().getTokenId()), a.this$0.scanner.peekToken().getStartMark());
            }
            ParserImpl$ParseDocumentStart parserImpl$ParseDocumentStart4 = a;
            a2 = parserImpl$ParseDocumentStart4.this$0.scanner.getToken();
            Mark a5 = a2.getEndMark();
            DocumentStartEvent a6 = new DocumentStartEvent(a3, a5, true, a4.getVersion(), a4.getTags());
            ParserImpl.access$1100(parserImpl$ParseDocumentStart4.this$0).push(new ParserImpl$ParseFlowSequenceEntryMappingKey(a.this$0, null));
            ParserImpl.access$102(parserImpl$ParseDocumentStart4.this$0, new Class1194(a.this$0, null));
            return a6;
        }
        FlowSequenceEndToken a7 = (FlowSequenceEndToken)a.this$0.scanner.getToken();
        StreamStartEvent a8 = new StreamStartEvent(a7.getStartMark(), a7.getEndMark());
        if (!ParserImpl.access$1100(a.this$0).isEmpty()) {
            throw new YAMLException(new StringBuilder().insert(0, "Unexpected end of stream. States left: ").append(ParserImpl.access$1100(a.this$0)).toString());
        }
        if (!ParserImpl.access$600(a.this$0).isEmpty()) {
            throw new YAMLException(new StringBuilder().insert(0, "Unexpected end of stream. Marks left: ").append(ParserImpl.access$600(a.this$0)).toString());
        }
        ParserImpl.access$102(a.this$0, null);
        return a8;
    }
}

