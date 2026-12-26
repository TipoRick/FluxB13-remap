/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.minecraft.MinecraftProfileTexture
 *  com.mojang.authlib.minecraft.MinecraftProfileTexture$Type
 */
package net.minecraft.client.network;

import com.mojang.authlib.minecraft.MinecraftProfileTexture;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.client.resources.SkinManager$SkinAvailableCallback;
import net.minecraft.util.MovementInput;
import net.minecraft.util.ResourceLocation;

public class NetworkPlayerInfo$1
implements SkinManager$SkinAvailableCallback {
    public final NetworkPlayerInfo field_177224_a;

    public NetworkPlayerInfo$1(NetworkPlayerInfo a) {
        NetworkPlayerInfo$1 a2;
        a2.field_177224_a = a;
    }

    @Override
    public void skinAvailable(MinecraftProfileTexture.Type a, ResourceLocation a2, MinecraftProfileTexture a3) {
        switch (a) {
            case SKIN: {
                NetworkPlayerInfo$1 a4;
                NetworkPlayerInfo$1 networkPlayerInfo$1 = a4;
                while (false) {
                }
                NetworkPlayerInfo.access$202(networkPlayerInfo$1.field_177224_a, a2);
                NetworkPlayerInfo.access$102(a4.field_177224_a, a3.getMetadata(MovementInput.method163("k\u000eb\u0004j")));
                if (NetworkPlayerInfo.access$100(networkPlayerInfo$1.field_177224_a) != null) break;
                NetworkPlayerInfo.access$102(a4.field_177224_a, MovementInput.method163("b\u0004`\u0000s\rr"));
                return;
            }
            case CAPE: {
                NetworkPlayerInfo$1 a4;
                NetworkPlayerInfo.access$002(a4.field_177224_a, a2);
            }
        }
    }
}

