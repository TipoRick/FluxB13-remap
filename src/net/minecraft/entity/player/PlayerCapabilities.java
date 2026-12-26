/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.player;

import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;

public class PlayerCapabilities {
    public boolean disableDamage;
    public boolean isFlying;
    public boolean allowFlying;
    public boolean isCreativeMode;
    public boolean allowEdit;
    private float flySpeed;
    private float walkSpeed;

    public float getFlySpeed() {
        PlayerCapabilities a;
        return a.flySpeed;
    }

    public void setFlySpeed(float a) {
        a.flySpeed = a;
    }

    public PlayerCapabilities() {
        PlayerCapabilities a;
        PlayerCapabilities playerCapabilities = a;
        a.allowEdit = true;
        playerCapabilities.flySpeed = 0.05f;
        playerCapabilities.walkSpeed = 0.1f;
    }

    /*
     * WARNING - void declaration
     */
    public void writeCapabilitiesToNBT(NBTTagCompound a) {
        if (a.hasKey("abilities", 10)) {
            PlayerCapabilities a2;
            void a3;
            NBTTagCompound nBTTagCompound = a.getCompoundTag("abilities");
            void v0 = a3;
            PlayerCapabilities playerCapabilities = a2;
            void v2 = a3;
            a2.allowFlying = v2.getBoolean("invulnerable");
            playerCapabilities.disableDamage = v2.getBoolean("flying");
            playerCapabilities.isFlying = a3.getBoolean("mayfly");
            a2.isCreativeMode = v0.getBoolean("instabuild");
            if (v0.hasKey("flySpeed", 99)) {
                PlayerCapabilities playerCapabilities2 = a2;
                playerCapabilities2.flySpeed = a3.getFloat("flySpeed");
                playerCapabilities2.walkSpeed = a3.getFloat("walkSpeed");
            }
            if (a3.hasKey("mayBuild", 1)) {
                a2.allowEdit = a3.getBoolean("mayBuild");
            }
        }
    }

    public static String method1802(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = 5 << 3 ^ (3 ^ 5);
        int cfr_ignored_0 = (2 ^ 5) << 4 ^ (2 ^ 5);
        int n4 = n2;
        int n5 = 5 << 4 ^ (3 << 2 ^ 3);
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

    /*
     * WARNING - void declaration
     */
    public void readCapabilitiesFromNBT(NBTTagCompound a) {
        PlayerCapabilities a2;
        void a3;
        NBTTagCompound nBTTagCompound = new NBTTagCompound();
        void v0 = a3;
        void v1 = a3;
        void v2 = a3;
        a3.setBoolean("invulnerable", a2.allowFlying);
        v2.setBoolean("flying", a2.disableDamage);
        v2.setBoolean("mayfly", a2.isFlying);
        v1.setBoolean("instabuild", a2.isCreativeMode);
        v1.setBoolean("mayBuild", a2.allowEdit);
        v0.setFloat("flySpeed", a2.flySpeed);
        v0.setFloat("walkSpeed", a2.walkSpeed);
        a.setTag("abilities", (NBTBase)a3);
    }

    public float getWalkSpeed() {
        PlayerCapabilities a;
        return a.walkSpeed;
    }

    public void setPlayerWalkSpeed(float a) {
        a.walkSpeed = a;
    }
}

