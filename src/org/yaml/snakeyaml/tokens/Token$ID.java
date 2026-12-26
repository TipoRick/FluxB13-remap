/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.tokens;

public final class Token$ID
extends Enum {
    public static final /* enum */ Token$ID Alias;
    private static final Token$ID[] $VALUES;
    public static final /* enum */ Token$ID Anchor;
    public static final /* enum */ Token$ID BlockEnd;
    public static final /* enum */ Token$ID BlockEntry;
    public static final /* enum */ Token$ID BlockMappingStart;
    public static final /* enum */ Token$ID BlockSequenceStart;
    public static final /* enum */ Token$ID Directive;
    public static final /* enum */ Token$ID DocumentEnd;
    public static final /* enum */ Token$ID DocumentStart;
    public static final /* enum */ Token$ID FlowEntry;
    public static final /* enum */ Token$ID FlowMappingEnd;
    public static final /* enum */ Token$ID FlowMappingStart;
    public static final /* enum */ Token$ID FlowSequenceEnd;
    public static final /* enum */ Token$ID FlowSequenceStart;
    public static final /* enum */ Token$ID Key;
    public static final /* enum */ Token$ID Scalar;
    public static final /* enum */ Token$ID StreamEnd;
    public static final /* enum */ Token$ID StreamStart;
    public static final /* enum */ Token$ID Tag;
    public static final /* enum */ Token$ID Value;
    public static final /* enum */ Token$ID Whitespace;
    public static final /* enum */ Token$ID Comment;
    public static final /* enum */ Token$ID Error;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private Token$ID() {
        void var2_-1;
        void var1_-1;
        Token$ID a;
    }

    public static Token$ID valueOf(String a) {
        return Enum.valueOf(Token$ID.class, a);
    }

    public static Token$ID[] values() {
        return (Token$ID[])$VALUES.clone();
    }

    static {
        StreamEnd = new Token$ID("Alias", 0);
        Comment = new Token$ID("Anchor", 1);
        DocumentEnd = new Token$ID("BlockEnd", 2);
        BlockEnd = new Token$ID("BlockEntry", 3);
        Whitespace = new Token$ID("BlockMappingStart", 4);
        BlockEntry = new Token$ID("BlockSequenceStart", 5);
        Scalar = new Token$ID("Directive", 6);
        Alias = new Token$ID("DocumentEnd", 7);
        FlowSequenceEnd = new Token$ID("DocumentStart", 8);
        BlockSequenceStart = new Token$ID("FlowEntry", 9);
        FlowSequenceStart = new Token$ID("FlowMappingEnd", 10);
        Anchor = new Token$ID("FlowMappingStart", 11);
        FlowEntry = new Token$ID("FlowSequenceEnd", 12);
        Tag = new Token$ID("FlowSequenceStart", 13);
        Directive = new Token$ID("Key", 14);
        BlockMappingStart = new Token$ID("Scalar", 15);
        StreamStart = new Token$ID("StreamEnd", 16);
        FlowMappingStart = new Token$ID("StreamStart", 17);
        Error = new Token$ID("Tag", 18);
        Value = new Token$ID("Value", 19);
        Key = new Token$ID("Whitespace", 20);
        FlowMappingEnd = new Token$ID("Comment", 21);
        DocumentStart = new Token$ID("Error", 22);
        Token$ID[] token$IDArray = new Token$ID[23];
        token$IDArray[0] = StreamEnd;
        token$IDArray[1] = Comment;
        token$IDArray[2] = DocumentEnd;
        token$IDArray[3] = BlockEnd;
        token$IDArray[4] = Whitespace;
        token$IDArray[5] = BlockEntry;
        token$IDArray[6] = Scalar;
        token$IDArray[7] = Alias;
        token$IDArray[8] = FlowSequenceEnd;
        token$IDArray[9] = BlockSequenceStart;
        token$IDArray[10] = FlowSequenceStart;
        token$IDArray[11] = Anchor;
        token$IDArray[12] = FlowEntry;
        token$IDArray[13] = Tag;
        token$IDArray[14] = Directive;
        token$IDArray[15] = BlockMappingStart;
        token$IDArray[16] = StreamStart;
        token$IDArray[17] = FlowMappingStart;
        token$IDArray[18] = Error;
        token$IDArray[19] = Value;
        token$IDArray[20] = Key;
        token$IDArray[21] = FlowMappingEnd;
        token$IDArray[22] = DocumentStart;
        $VALUES = token$IDArray;
    }
}

