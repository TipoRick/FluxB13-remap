/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.properties.PropertyMap
 */
package net.minecraft.client.main;

import com.mojang.authlib.properties.PropertyMap;
import java.net.Proxy;
import net.minecraft.util.Session;

public class GameConfiguration$UserInformation {
    public final PropertyMap userProperties;
    public final PropertyMap field_181172_c;
    public final Session session;
    public final Proxy proxy;

    /*
     * WARNING - void declaration
     */
    public GameConfiguration$UserInformation(Session session, PropertyMap propertyMap, PropertyMap propertyMap2, Proxy proxy) {
        void a;
        void a2;
        void a3;
        GameConfiguration$UserInformation a4;
        GameConfiguration$UserInformation gameConfiguration$UserInformation = a4;
        GameConfiguration$UserInformation gameConfiguration$UserInformation2 = a4;
        gameConfiguration$UserInformation2.session = a3;
        gameConfiguration$UserInformation2.field_181172_c = a2;
        gameConfiguration$UserInformation.userProperties = a;
        gameConfiguration$UserInformation.proxy = proxy;
    }
}

