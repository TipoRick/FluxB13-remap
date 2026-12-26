/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

import java.util.Objects;
import net.minecraft.block.Block;
import net.minecraft.block.BlockAir;
import net.minecraft.block.BlockLadder;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.BlockStairs;
import net.minecraft.block.BlockVine;
import net.minecraft.block.material.Material;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityOtherPlayerMP;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3;
import today.flux.utility.Wrapper;

public class Class1393 {
    private EntityOtherPlayerMP entityOtherPlayerMP;

    public static float[] method861(double a, double a2, double a3) {
        double a4 = a - Wrapper.mc.thePlayer.statWriter + 0.5;
        double a5 = a3 - Wrapper.mc.thePlayer.limbSwingAmount + 0.5;
        double a6 = a2 - (Wrapper.mc.thePlayer.renderOffsetY + (double)Wrapper.mc.thePlayer.getAbsorptionAmount() - 1.0);
        double d = a4;
        double d2 = a5;
        double a7 = MathHelper.sqrt_double(d * d + d2 * d2);
        float a8 = (float)(Math.atan2(a5, a4) * 180.0 / Math.PI) - 90.0f;
        float[] fArray = new float[2];
        fArray[0] = a8;
        fArray[1] = (float)(-Math.atan2(a6, a7) * 180.0 / Math.PI);
        return fArray;
    }

    public static Block method862(Entity a, double a2) {
        int a3;
        if (a == null) {
            return null;
        }
        Entity entity = a;
        int a4 = (int)entity.getEntityBoundingBox().expand((double)0.0, (double)a2, (double)0.0).minZ;
        int n = a3 = MathHelper.floor_double(entity.getEntityBoundingBox().maxZ);
        while (true) {
            if (n >= MathHelper.floor_double(a.getEntityBoundingBox().minX) + 1) break;
            int a5 = MathHelper.floor_double(a.getEntityBoundingBox().maxX);
            if (a5 < MathHelper.floor_double(a.getEntityBoundingBox().maxY) + 1) {
                return Wrapper.mc.theWorld.getBlockState(new BlockPos(a3, a4, a5)).getBlock();
            }
            n = ++a3;
        }
        return null;
    }

    public static double method863() {
        double a;
        double a2 = 0.0;
        double d = a = Wrapper.mc.thePlayer.renderOffsetY;
        while (d > 0.0) {
            Block a3 = Class1393.method867(new BlockPos((double)Wrapper.mc.thePlayer.statWriter, a, Wrapper.mc.thePlayer.limbSwingAmount));
            if (a3.getMaterial() != Material.clay && a3.getEnableStats() && a3.hasComparatorInputOverride()) {
                a2 = a;
                break;
            }
            if (a < 0.0) break;
            d = a - 1.0;
        }
        a = Wrapper.mc.thePlayer.renderOffsetY - a2 - 1.0;
        return a;
    }

    public static Block method864(BlockPos a) {
        return Wrapper.mc.theWorld.getBlockState(a).getBlock();
    }

    public static boolean method865() {
        int a;
        int n = a = MathHelper.floor_double(Minecraft.getMinecraft().thePlayer.getEntityBoundingBox().maxZ);
        while (true) {
            if (n >= MathHelper.floor_double(Minecraft.getMinecraft().thePlayer.getEntityBoundingBox().minX) + 1) break;
            int n2 = MathHelper.floor_double(Minecraft.getMinecraft().thePlayer.getEntityBoundingBox().minZ);
            while (true) {
                int a2;
                if (n2 >= MathHelper.floor_double(Minecraft.getMinecraft().thePlayer.getEntityBoundingBox().minY) + 1) break;
                int n3 = MathHelper.floor_double(Minecraft.getMinecraft().thePlayer.getEntityBoundingBox().maxX);
                while (true) {
                    AxisAlignedBB a3;
                    int a4;
                    if (n3 >= MathHelper.floor_double(Minecraft.getMinecraft().thePlayer.getEntityBoundingBox().maxY) + 1) break;
                    Block a5 = Minecraft.getMinecraft().theWorld.getBlockState(new BlockPos(a, a2, a4)).getBlock();
                    if (a5 != null && !(a5 instanceof BlockAir) && (a3 = a5.getCollisionBoundingBox(Minecraft.getMinecraft().theWorld, new BlockPos(a, a2, a4), Minecraft.getMinecraft().theWorld.getBlockState(new BlockPos(a, a2, a4)))) != null && Minecraft.getMinecraft().thePlayer.getEntityBoundingBox().intersectsWith(a3)) {
                        return true;
                    }
                    n3 = ++a4;
                }
                n2 = ++a2;
            }
            n = ++a;
        }
        return false;
    }

    public Class1393() {
        Class1393 a;
    }

    public static void method866(BlockPos a, EnumFacing a2) {
        ItemStack a3 = Wrapper.mc.thePlayer.inventory.getItemStack();
        if (a3 == null) {
            return;
        }
        Wrapper.mc.playerController.onPlayerRightClick(Wrapper.mc.thePlayer, Wrapper.mc.theWorld, a3, a, a2, new Vec3(a.getY(), a.getX(), a.getZ()));
    }

    public static Block method867(BlockPos a) {
        return Minecraft.getMinecraft().theWorld.getBlockState(a).getBlock();
    }

    public static boolean method868() {
        return Wrapper.mc.theWorld.handleMaterialAcceleration(Wrapper.mc.thePlayer.getEntityBoundingBox().offset(0.0, -0.4f, 0.0).addCoord(0.001, 0.001, 0.001), Material.coral, Wrapper.mc.thePlayer);
    }

    public static boolean method869() {
        int a;
        AxisAlignedBB axisAlignedBB = Minecraft.getMinecraft().thePlayer.getEntityBoundingBox().addCoord(0.001, 0.001, 0.001);
        int a2 = MathHelper.floor_double(axisAlignedBB.maxZ);
        int a3 = MathHelper.floor_double(axisAlignedBB.minX + 1.0);
        int a4 = MathHelper.floor_double(axisAlignedBB.minZ);
        int a5 = MathHelper.floor_double(axisAlignedBB.minY + 1.0);
        int a6 = MathHelper.floor_double(axisAlignedBB.maxX);
        int a7 = MathHelper.floor_double(axisAlignedBB.maxY + 1.0);
        int n = a = a2;
        while (n < a3) {
            int n2 = a4;
            while (n2 < a5) {
                int a8;
                int n3 = a6;
                while (n3 < a7) {
                    int a9;
                    BlockPos a10 = new BlockPos(a, a8, a9);
                    if (Minecraft.getMinecraft().theWorld.getBlockState(a10).getBlock() instanceof BlockLiquid) {
                        return true;
                    }
                    n3 = ++a9;
                }
                n2 = ++a8;
            }
            n = ++a;
        }
        return false;
    }

    public static boolean method870() {
        int a;
        boolean a2 = false;
        int a3 = (int)Wrapper.mc.thePlayer.getEntityBoundingBox().expand((double)0.0, (double)1.0, (double)0.0).minZ;
        int n = a = MathHelper.floor_double(Wrapper.mc.thePlayer.getEntityBoundingBox().maxZ);
        while (true) {
            if (n >= MathHelper.floor_double(Wrapper.mc.thePlayer.getEntityBoundingBox().minX) + 1) break;
            int n2 = MathHelper.floor_double(Wrapper.mc.thePlayer.getEntityBoundingBox().maxX);
            while (true) {
                int a4;
                if (n2 >= MathHelper.floor_double(Wrapper.mc.thePlayer.getEntityBoundingBox().maxY) + 1) break;
                Block a5 = Wrapper.mc.theWorld.getBlockState(new BlockPos(a, a3, a4)).getBlock();
                if (Objects.nonNull(a5) && !(a5 instanceof BlockAir)) {
                    if (!(a5 instanceof BlockLadder) && !(a5 instanceof BlockVine)) {
                        return false;
                    }
                    a2 = true;
                }
                n2 = ++a4;
            }
            n = ++a;
        }
        if (a2 || Wrapper.mc.thePlayer.isEntityAlive()) {
            return true;
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    public static Block method871(EntityPlayer entityPlayer, float f, float f2) {
        void a;
        void a2;
        EntityPlayer a3;
        EntityPlayer entityPlayer2 = a3;
        double a4 = entityPlayer.movedDistance + entityPlayer2.flyToggleTimer * (double)a2;
        double a5 = entityPlayer2.limbSwingAmount + a3.prevPosX * (double)a;
        return Class1393.method864(new BlockPos(a4, a3.renderOffsetY, a5));
    }

    public static boolean method872() {
        int a;
        AxisAlignedBB axisAlignedBB = Minecraft.getMinecraft().thePlayer.getEntityBoundingBox().expand(0.0, -0.1, 0.0).addCoord(0.001, 0.0, 0.001);
        int a2 = MathHelper.floor_double(axisAlignedBB.maxZ);
        int a3 = MathHelper.floor_double(axisAlignedBB.minX + 1.0);
        int a4 = MathHelper.floor_double(axisAlignedBB.minZ);
        int a5 = MathHelper.floor_double(axisAlignedBB.minY + 1.0);
        int a6 = MathHelper.floor_double(axisAlignedBB.maxX);
        int a7 = MathHelper.floor_double(axisAlignedBB.maxY + 1.0);
        boolean a8 = false;
        int n = a = a4;
        while (n < a5) {
            int n2 = a2;
            while (n2 < a3) {
                int a9;
                int n3 = a6;
                while (n3 < a7) {
                    int a10;
                    Block a11 = Minecraft.getMinecraft().theWorld.getBlockState(new BlockPos(a9, a, a10)).getBlock();
                    if (a11 instanceof BlockLiquid) {
                        a8 = true;
                    }
                    if (!(a11 instanceof BlockLiquid) && a11.getCollisionBoundingBox(Wrapper.mc.theWorld, new BlockPos(a9, a, a10), Minecraft.getMinecraft().theWorld.getBlockState(new BlockPos(a9, a, a10))) != null) {
                        return false;
                    }
                    n3 = ++a10;
                }
                n2 = ++a9;
            }
            n = ++a;
        }
        return a8;
    }

    public static Block method873(EntityPlayer a, double a2) {
        return Class1393.method867(new BlockPos(a.movedDistance, a.renderOffsetY - a2, a.limbSwingAmount));
    }

    public static Block method874(double a, double a2, double a3) {
        return Minecraft.getMinecraft().theWorld.getBlockState(new BlockPos(a, a2, a3)).getBlock();
    }

    public static boolean method875() {
        int a;
        AxisAlignedBB axisAlignedBB = Minecraft.getMinecraft().thePlayer.getEntityBoundingBox().addCoord(0.0, 0.001, 0.0);
        int a2 = MathHelper.floor_double(axisAlignedBB.minZ);
        int a3 = MathHelper.floor_double(axisAlignedBB.minY + 1.0);
        int n = a = a2;
        while (n < a3) {
            BlockPos a4 = new BlockPos((double)Wrapper.mc.thePlayer.statWriter, (double)a, Wrapper.mc.thePlayer.limbSwingAmount);
            if (Minecraft.getMinecraft().theWorld.getBlockState(a4).getBlock().canProvidePower()) {
                return true;
            }
            n = ++a;
        }
        return false;
    }

    public static boolean method876() {
        boolean a = false;
        if (Class1393.method881(Wrapper.mc.thePlayer, 0.31f, 0.0, 0.31f) instanceof BlockStairs || Class1393.method881(Wrapper.mc.thePlayer, -0.31f, 0.0, -0.31f) instanceof BlockStairs || Class1393.method881(Wrapper.mc.thePlayer, 0.31f, 0.0, -0.31f) instanceof BlockStairs || Class1393.method881(Wrapper.mc.thePlayer, -0.31f, 0.0, 0.31f) instanceof BlockStairs || Class1393.method871(Wrapper.mc.thePlayer, 1.05f, 1.05f) instanceof BlockStairs) {
            a = true;
        }
        return a;
    }

    public static boolean method877() {
        EntityPlayerSP a = Wrapper.method2415();
        double a2 = a.getEntityBoundingBox().expand((double)0.0, (double)-0.01, (double)0.0).minZ;
        Block a3 = Wrapper.mc.theWorld.getBlockState(new BlockPos(a.lastTickPosX, a2, a.posZ)).getBlock();
        if (a3 != null && !(a3 instanceof BlockAir) && !(a3 instanceof BlockLiquid)) {
            return a.isCollidedHorizontally;
        }
        return false;
    }

    public static String method878(Block a) {
        if (a == Blocks.obsidian) {
            return null;
        }
        Item a2 = Item.getItemFromBlock(a);
        ItemStack a3 = a2 != null ? new ItemStack(Item.setUnlocalizedName(a.getLocalizedName()), 1, 0) : null;
        String a4 = a3 == null ? a.getUnlocalizedName() : a2.getPotionEffect(a3);
        if (a4.length() > 5) {
            if (a4.substring(0, 5).equals("tile.")) {
                return a.getLocalizedName();
            }
        }
        return a4;
    }

    private static float[] method879(Entity a) {
        Entity entity = a;
        double a2 = entity.lastTickPosX - Wrapper.mc.thePlayer.statWriter;
        double a3 = entity.motionY - (Wrapper.mc.thePlayer.renderOffsetY + (double)Wrapper.mc.thePlayer.getAbsorptionAmount());
        double a4 = entity.posZ - Wrapper.mc.thePlayer.limbSwingAmount;
        double d = a2;
        double d2 = a4;
        double a5 = MathHelper.sqrt_double(d * d + d2 * d2);
        float a6 = (float)(Math.atan2(a4, a2) * 180.0 / Math.PI) - 90.0f;
        float a7 = (float)(-(Math.atan2(a3, a5) * 180.0 / Math.PI));
        float[] fArray = new float[2];
        fArray[0] = a6;
        fArray[1] = a7;
        return fArray;
    }

    public static boolean method880() {
        boolean a = false;
        if (Class1393.method881(Wrapper.mc.thePlayer, 0.3f, 0.1f, 0.3f).getMaterial().blocksLight() && Class1393.method881(Wrapper.mc.thePlayer, -0.3f, 0.1f, -0.3f).getMaterial().blocksLight() && (Integer)Wrapper.mc.theWorld.getBlockState(new BlockPos((double)(Wrapper.mc.thePlayer.statWriter - 0.3), Wrapper.mc.thePlayer.renderOffsetY - 0.1, Wrapper.mc.thePlayer.limbSwingAmount - 0.3)).getValue(BlockLiquid.LEVEL) == 0 && (Integer)Wrapper.mc.theWorld.getBlockState(new BlockPos((double)(Wrapper.mc.thePlayer.statWriter + 0.3), Wrapper.mc.thePlayer.renderOffsetY - 0.1, Wrapper.mc.thePlayer.limbSwingAmount + 0.3)).getValue(BlockLiquid.LEVEL) == 0) {
            a = true;
        }
        return a;
    }

    public static Block method881(EntityPlayer a, double a2, double a3, double a4) {
        return Class1393.method867(new BlockPos(a.movedDistance - a2, a.renderOffsetY - a3, a.limbSwingAmount - a4));
    }

    public static String method882(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        char c = '\u0001';
        int cfr_ignored_0 = (3 ^ 5) << 4 ^ (2 ^ 5) << 1;
        int n3 = n2;
        int n4 = 4 << 4 ^ (2 << 2 ^ 1);
        while (n3 >= 0) {
            int n5 = n2--;
            cArray[n5] = (char)(a.charAt(n5) ^ n4);
            if (n2 < 0) break;
            int n6 = n2--;
            cArray[n6] = (char)(a.charAt(n6) ^ c);
            n3 = n2;
        }
        return new String(cArray);
    }
}

