/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.parser;

import net.minecraft.client.renderer.block.model.ModelBlock$1;
import org.yaml.snakeyaml.error.Mark;
import org.yaml.snakeyaml.events.DocumentStartEvent;
import org.yaml.snakeyaml.events.Event;
import org.yaml.snakeyaml.parser.ParserImpl;
import org.yaml.snakeyaml.parser.ParserImpl$ParseBlockMappingValue;
import org.yaml.snakeyaml.parser.ParserImpl$ParseDocumentStart;
import org.yaml.snakeyaml.parser.ParserImpl$ParseFlowSequenceEntryMappingKey;
import org.yaml.snakeyaml.parser.Production;
import org.yaml.snakeyaml.parser.VersionTagsTuple;
import org.yaml.snakeyaml.tokens.Token;
import org.yaml.snakeyaml.tokens.Token$ID;

public class ParserImpl$ParseBlockNode
implements Production {
    public final ParserImpl this$0;

    public ParserImpl$ParseBlockNode(ParserImpl a, ModelBlock$1 a2) {
        a3(a);
        ParserImpl$ParseBlockNode a3;
    }

    public Event produce() {
        ParserImpl$ParseBlockNode a;
        Token$ID[] token$IDArray = new Token$ID[3];
        token$IDArray[0] = Token$ID.Scalar;
        token$IDArray[1] = Token$ID.FlowSequenceEnd;
        token$IDArray[2] = Token$ID.StreamStart;
        if (!a.this$0.scanner.checkToken(token$IDArray)) {
            Mark a2;
            ParserImpl.access$302(a.this$0, new VersionTagsTuple(null, ParserImpl.access$400()));
            ParserImpl$ParseBlockNode parserImpl$ParseBlockNode = a;
            Token a3 = parserImpl$ParseBlockNode.this$0.scanner.peekToken();
            Mark a4 = a2 = a3.getStartMark();
            DocumentStartEvent a5 = new DocumentStartEvent(a2, a4, false, null, null);
            ParserImpl.access$1100(parserImpl$ParseBlockNode.this$0).push(new ParserImpl$ParseFlowSequenceEntryMappingKey(a.this$0, null));
            ParserImpl.access$102(parserImpl$ParseBlockNode.this$0, new ParserImpl$ParseBlockMappingValue(a.this$0, null));
            return a5;
        }
        ParserImpl$ParseDocumentStart a6 = new ParserImpl$ParseDocumentStart(a.this$0, null);
        return a6.produce();
    }

    private ParserImpl$ParseBlockNode(ParserImpl parserImpl) {
        ParserImpl$ParseBlockNode a;
        a.this$0 = parserImpl;
    }
}

