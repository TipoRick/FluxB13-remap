/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.Gson
 *  com.google.gson.GsonBuilder
 *  com.google.gson.TypeAdapterFactory
 */
package net.minecraft.network.status.server;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.TypeAdapterFactory;
import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.ServerStatusResponse;
import net.minecraft.network.ServerStatusResponse$MinecraftProtocolVersionIdentifier;
import net.minecraft.network.ServerStatusResponse$MinecraftProtocolVersionIdentifier$Serializer;
import net.minecraft.network.ServerStatusResponse$PlayerCountData;
import net.minecraft.network.ServerStatusResponse$PlayerCountData$Serializer;
import net.minecraft.network.ServerStatusResponse$Serializer;
import net.minecraft.network.status.INetHandlerStatusClient;
import net.minecraft.util.ChatStyle;
import net.minecraft.util.ChatStyle$Serializer;
import net.minecraft.util.EnumTypeAdapterFactory;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.IChatComponent$Serializer;

public class S00PacketServerInfo
implements Packet {
    private static final Gson GSON;
    private ServerStatusResponse response;

    public ServerStatusResponse getResponse() {
        S00PacketServerInfo a;
        return a.response;
    }

    public static S00PacketServerInfo() {
        IChatComponent$Serializer iChatComponent$Serializer;
        GsonBuilder gsonBuilder = new GsonBuilder().registerTypeAdapter(ServerStatusResponse$MinecraftProtocolVersionIdentifier.class, (Object)new ServerStatusResponse$MinecraftProtocolVersionIdentifier$Serializer()).registerTypeAdapter(ServerStatusResponse$PlayerCountData.class, (Object)new ServerStatusResponse$PlayerCountData$Serializer()).registerTypeAdapter(ServerStatusResponse.class, (Object)new ServerStatusResponse$Serializer());
        iChatComponent$Serializer.<clinit>();
        GSON = gsonBuilder.registerTypeHierarchyAdapter(IChatComponent.class, (Object)iChatComponent$Serializer).registerTypeHierarchyAdapter(ChatStyle.class, (Object)new ChatStyle$Serializer()).registerTypeAdapterFactory((TypeAdapterFactory)new EnumTypeAdapterFactory()).create();
    }

    @Override
    public void readPacketData(PacketBuffer a) throws IOException {
        a.response = (ServerStatusResponse)GSON.fromJson(a.readStringFromBuffer(Short.MAX_VALUE), ServerStatusResponse.class);
    }

    @Override
    public void writePacketData(PacketBuffer a) throws IOException {
        S00PacketServerInfo a2;
        a.writeString(GSON.toJson((Object)a2.response));
    }

    public S00PacketServerInfo(ServerStatusResponse serverStatusResponse) {
        S00PacketServerInfo a;
        a.response = serverStatusResponse;
    }

    /*
     * Exception decompiling
     */
    static {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * java.lang.IllegalStateException: Invisible function parameters on a non-constructor (or reads of uninitialised local variables).
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.assignSSAIdentifiers(Op02WithProcessedDataAndRefs.java:1631)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.discoverStorageLiveness(Op02WithProcessedDataAndRefs.java:1871)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:461)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    public void processPacket(INetHandlerStatusClient a) {
        S00PacketServerInfo a2;
        a.handleServerInfo(a2);
    }
}

