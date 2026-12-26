/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.main;

import net.minecraft.client.main.GameConfiguration$DisplayInformation;
import net.minecraft.client.main.GameConfiguration$FolderInformation;
import net.minecraft.client.main.GameConfiguration$GameInformation;
import net.minecraft.client.main.GameConfiguration$ServerInformation;
import net.minecraft.client.main.GameConfiguration$UserInformation;

public class GameConfiguration {
    public final GameConfiguration$DisplayInformation displayInfo;
    public final GameConfiguration$ServerInformation serverInfo;
    public final GameConfiguration$UserInformation userInfo;
    public final GameConfiguration$FolderInformation folderInfo;
    public final GameConfiguration$GameInformation gameInfo;

    /*
     * WARNING - void declaration
     */
    public GameConfiguration(GameConfiguration$UserInformation gameConfiguration$UserInformation, GameConfiguration$DisplayInformation gameConfiguration$DisplayInformation, GameConfiguration$FolderInformation gameConfiguration$FolderInformation, GameConfiguration$GameInformation gameConfiguration$GameInformation, GameConfiguration$ServerInformation gameConfiguration$ServerInformation) {
        void a;
        void a2;
        void a3;
        void a4;
        GameConfiguration a5;
        GameConfiguration gameConfiguration = a5;
        GameConfiguration gameConfiguration2 = a5;
        a5.userInfo = a4;
        gameConfiguration2.displayInfo = a3;
        gameConfiguration2.folderInfo = a2;
        gameConfiguration.gameInfo = a;
        gameConfiguration.serverInfo = gameConfiguration$ServerInformation;
    }

    public static String method3173(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = 5 << 4 ^ (3 << 2 ^ 3);
        int cfr_ignored_0 = 4 << 4 ^ (3 << 2 ^ 3);
        int n4 = n2;
        int n5 = 4 << 4 ^ 4 << 1;
        while (n4 >= 0) {
            int n6 = n2--;
            cArray[n6] = (char)(a.charAt(n6) ^ n5);
            if (n2 < 0) break;
            int n7 = n2--;
            cArray[n7] = (char)(a.charAt(n7) ^ n3);
            n4 = n2;
        }
        return new String(cArray);
    }
}

