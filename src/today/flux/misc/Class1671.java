/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

import java.util.Arrays;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityChest;
import net.minecraft.tileentity.TileEntityEnderChest;
import today.flux.utility.Wrapper;

public class Class1671 {
    public static List method1616() {
        return Arrays.asList(Wrapper.mc.theWorld.tickableTileEntities.stream().filter(Class1671::method1637).map(Class1671::method1636).toArray(Class1671::method1633));
    }

    public static String method1617(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getMethodName()).insert(0, stackTraceElement.getClassName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = 1;
        int cfr_ignored_0 = (2 ^ 5) << 4 ^ (3 << 2 ^ 1);
        int n5 = 5 << 4 ^ 3 << 1;
        int n6 = n = string.length() - 1;
        int n7 = n3;
        String string2 = string;
        while (n7 >= 0) {
            int n8 = n3--;
            cArray[n8] = (char)(n5 ^ (a.charAt(n8) ^ string2.charAt(n)));
            if (n3 < 0) break;
            int n9 = n3--;
            char c = cArray[n9] = (char)(n4 ^ (a.charAt(n9) ^ string2.charAt(n)));
            if (--n < 0) {
                n = n6;
            }
            n7 = n3;
        }
        return new String(cArray);
    }

    private static boolean method1618(Entity a) {
        return a instanceof EntityLivingBase;
    }

    public static List method1619() {
        return Arrays.asList(Wrapper.mc.theWorld.tickableTileEntities.stream().filter(Class1671::method1626).map(Class1671::method1630).toArray(Class1671::method1635));
    }

    private static EntityLivingBase method1620(Entity a) {
        return (EntityLivingBase)a;
    }

    private static boolean method1621(Entity a) {
        if (a != Wrapper.mc.thePlayer) {
            return true;
        }
        return false;
    }

    public static List method1622() {
        return Arrays.asList(Wrapper.mc.theWorld.playerEntities.stream().filter(Class1671::method1618).filter(Class1671::method1624).map(Class1671::method1620).toArray(Class1671::method1638));
    }

    public Class1671() {
        Class1671 a;
    }

    private static EntityPlayer[] method1623(int a) {
        return new EntityPlayer[a];
    }

    private static boolean method1624(Entity a) {
        if (a != Wrapper.mc.thePlayer) {
            return true;
        }
        return false;
    }

    public static List method1625() {
        return Arrays.asList(Wrapper.mc.theWorld.playerEntities.stream().filter(Class1671::method1627).toArray(Class1671::method1629));
    }

    private static boolean method1626(TileEntity a) {
        return a instanceof TileEntityChest;
    }

    private static boolean method1627(Entity a) {
        if (a != Wrapper.mc.thePlayer) {
            return true;
        }
        return false;
    }

    public static List method1628() {
        return Arrays.asList(Wrapper.mc.theWorld.playerEntities.stream().filter(Class1671::method1631).filter(Class1671::method1621).map(Class1671::method1632).toArray(Class1671::method1623));
    }

    private static Entity[] method1629(int a) {
        return new Entity[a];
    }

    private static TileEntityChest method1630(TileEntity a) {
        return (TileEntityChest)a;
    }

    private static boolean method1631(Entity a) {
        return a instanceof EntityPlayer;
    }

    private static EntityPlayer method1632(Entity a) {
        return (EntityPlayer)a;
    }

    private static TileEntityEnderChest[] method1633(int a) {
        return new TileEntityEnderChest[a];
    }

    public static List method1634() {
        return Wrapper.mc.theWorld.tickableTileEntities;
    }

    private static TileEntityChest[] method1635(int a) {
        return new TileEntityChest[a];
    }

    private static TileEntityEnderChest method1636(TileEntity a) {
        return (TileEntityEnderChest)a;
    }

    private static boolean method1637(TileEntity a) {
        return a instanceof TileEntityEnderChest;
    }

    private static EntityLivingBase[] method1638(int a) {
        return new EntityLivingBase[a];
    }
}

