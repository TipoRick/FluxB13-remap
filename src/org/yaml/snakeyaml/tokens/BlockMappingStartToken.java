/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.tokens;

import org.yaml.snakeyaml.error.Mark;
import org.yaml.snakeyaml.tokens.Token;
import org.yaml.snakeyaml.tokens.Token$ID;

public class BlockMappingStartToken
extends Token {
    public BlockMappingStartToken(Mark a, Mark a2) {
        super(a, a2);
        BlockMappingStartToken a3;
    }

    public Token$ID getTokenId() {
        return Token$ID.FlowMappingEnd;
    }
}

