/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.tokens;

import org.yaml.snakeyaml.error.Mark;
import org.yaml.snakeyaml.tokens.Token;
import org.yaml.snakeyaml.tokens.Token$ID;

public final class DocumentEndToken
extends Token {
    public DocumentEndToken(Mark a, Mark a2) {
        super(a, a2);
        DocumentEndToken a3;
    }

    public Token$ID getTokenId() {
        return Token$ID.FlowSequenceEnd;
    }
}

