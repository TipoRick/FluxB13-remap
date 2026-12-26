/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package net.minecraft.tileentity;

import com.google.common.collect.Lists;
import java.util.Iterator;
import java.util.List;
import net.minecraft.client.renderer.texture.ITickable;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.init.Items;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.ContainerBeacon;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S35PacketUpdateTileEntity;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.tileentity.TileEntityLockable;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MovementInput;

public class TileEntityBeacon
extends TileEntityLockable
implements ITickable,
IInventory {
    private float field_146014_j;
    private ItemStack payment;
    private int levels;
    private String customName;
    private int primaryEffect;
    private long beamRenderCounter;
    private boolean isComplete;
    public static final Potion[][] effectsList;
    private final List beamSegments;
    private int secondaryEffect;

    private int func_183001_h(int a) {
        if (a >= 0 && a < Potion.potionTypes.length && Potion.potionTypes[a] != null) {
            Potion a2 = Potion.potionTypes[a];
            if (a2 != Potion.harm && a2 != Potion.healthBoost && a2 != Potion.moveSpeed && a2 != Potion.heal && a2 != Potion.waterBreathing && a2 != Potion.regeneration) {
                return 0;
            }
            return a;
        }
        return 0;
    }

    @Override
    public boolean isUseableByPlayer(EntityPlayer a) {
        TileEntityBeacon a2;
        TileEntityBeacon tileEntityBeacon = a2;
        if (tileEntityBeacon.secondaryEffect.getTileEntity((BlockPos)tileEntityBeacon.isComplete) != a2) {
            return false;
        }
        if (a.getDistanceSq((double)a2.isComplete.getY() + 0.5, (double)a2.isComplete.getX() + 0.5, (double)a2.isComplete.getZ() + 0.5) <= 64.0) {
            return true;
        }
        return false;
    }

    public TileEntityBeacon() {
        TileEntityBeacon a;
        TileEntityBeacon tileEntityBeacon = a;
        tileEntityBeacon.<clinit>();
        tileEntityBeacon.clear();
    }

    @Override
    public Packet getDescriptionPacket() {
        TileEntityBeacon a;
        NBTTagCompound a2 = new NBTTagCompound();
        a.writeToNBT(a2);
        return new S35PacketUpdateTileEntity((BlockPos)a.isComplete, 3, a2);
    }

    @Override
    public void setInventorySlotContents(int a, ItemStack a2) {
        if (a == 0) {
            a.payment = a2;
        }
    }

    @Override
    public String getName() {
        return "minecraft:beacon";
    }

    public void update() {
        TileEntityBeacon a;
        a();
        a.beamSegments = Lists.newArrayList();
        a.primaryEffect = -1;
    }

    @Override
    public void openInventory(EntityPlayer a) {
    }

    public static void updateBeacon() {
        Potion[][] potionArrayArray = new Potion[4][];
        Potion[] potionArray = new Potion[2];
        potionArray[0] = Potion.harm;
        potionArray[1] = Potion.healthBoost;
        potionArrayArray[0] = potionArray;
        Potion[] potionArray2 = new Potion[2];
        potionArray2[0] = Potion.moveSpeed;
        potionArray2[1] = Potion.heal;
        potionArrayArray[1] = potionArray2;
        Potion[] potionArray3 = new Potion[1];
        potionArray3[0] = Potion.waterBreathing;
        potionArrayArray[2] = potionArray3;
        Potion[] potionArray4 = new Potion[1];
        potionArray4[0] = Potion.regeneration;
        potionArrayArray[3] = potionArray4;
        effectsList = potionArrayArray;
    }

    @Override
    public ItemStack getStackInSlot(int a) {
        if (a == 0) {
            TileEntityBeacon a2;
            return a2.payment;
        }
        return null;
    }

    @Override
    public ItemStack decrStackSize(int a, int a2) {
        TileEntityBeacon a3;
        if (a == 0 && a3.payment != null) {
            if (a2 >= a3.payment.itemDamage) {
                ItemStack a4 = a3.payment;
                a3.payment = null;
                return a4;
            }
            a3.payment.itemDamage -= a2;
            return new ItemStack(a3.payment.getItem(), a2, a3.payment.getMetadata());
        }
        return null;
    }

    /*
     * Enabled aggressive block sorting
     */
    @Override
    public void setField(int a, int a2) {
        switch (a) {
            case 0: {
                a3.primaryEffect = a2;
                return;
            }
            case 1: {
                TileEntityBeacon a3;
                a3.levels = a3.func_183001_h(a2);
                return;
            }
            case 2: {
                TileEntityBeacon a3;
                a3.secondaryEffect = a3.func_183001_h(a2);
                return;
            }
        }
    }

    @Override
    public boolean receiveClientEvent(int a, int a2) {
        TileEntityBeacon a3;
        if (a == 1) {
            a3();
            return true;
        }
        return super.receiveClientEvent(a, a2);
    }

    @Override
    public int getSizeInventory() {
        return 1;
    }

    public void addEffectsToPlayers() {
        a.payment = null;
    }

    @Override
    public Container createContainer(InventoryPlayer a, EntityPlayer a2) {
        TileEntityBeacon a3;
        return new ContainerBeacon(a, a3);
    }

    @Override
    public int getInventoryStackLimit() {
        return 3;
    }

    /*
     * Enabled aggressive block sorting
     */
    @Override
    public int getField(int a) {
        switch (a) {
            case 0: {
                TileEntityBeacon a2;
                return a2.primaryEffect;
            }
            case 1: {
                TileEntityBeacon a2;
                return a2.levels;
            }
            case 2: {
                TileEntityBeacon a2;
                return a2.secondaryEffect;
            }
        }
        return 0;
    }

    public void updateSegmentColors() {
        TileEntityBeacon a;
        if (a.secondaryEffect.getTotalWorldTime() % 80L == 0L) {
            a();
        }
    }

    @Override
    private void clear() {
        TileEntityBeacon a;
        if (a.isComplete && a.primaryEffect > 0 && !a.secondaryEffect.scheduledUpdatesAreImmediate && a.levels > 0) {
            EntityPlayer a2;
            Iterator iterator;
            TileEntityBeacon tileEntityBeacon = a;
            double a3 = tileEntityBeacon.primaryEffect * 10 + 10;
            int a4 = 0;
            if (tileEntityBeacon.primaryEffect >= 4) {
                TileEntityBeacon tileEntityBeacon2 = a;
                if (tileEntityBeacon2.levels == tileEntityBeacon2.secondaryEffect) {
                    a4 = 1;
                }
            }
            TileEntityBeacon tileEntityBeacon3 = a;
            int a5 = tileEntityBeacon3.isComplete.getY();
            int a6 = tileEntityBeacon3.isComplete.getX();
            int a7 = tileEntityBeacon3.isComplete.getZ();
            double d = a3;
            AxisAlignedBB a8 = new AxisAlignedBB(a5, a6, a7, a5 + 1, a6 + 1, a7 + 1).offset(d, d, d).contract(0.0, a.secondaryEffect.getLastLightningBolt(), 0.0);
            List a9 = tileEntityBeacon3.secondaryEffect.getEntitiesWithinAABB(EntityPlayer.class, a8);
            Iterator iterator2 = iterator = a9.iterator();
            while (iterator2.hasNext()) {
                EntityPlayer entityPlayer = (EntityPlayer)iterator.next();
                iterator2 = iterator;
                a2.onFinishedPotionEffect(new PotionEffect(a.levels, 180, a4, true, true));
            }
            if (a.primaryEffect >= 4) {
                TileEntityBeacon tileEntityBeacon4 = a;
                if (tileEntityBeacon4.levels != tileEntityBeacon4.secondaryEffect && a.secondaryEffect > 0) {
                    iterator = a9.iterator();
                    Iterator iterator3 = iterator;
                    while (iterator3.hasNext()) {
                        a2 = (EntityPlayer)iterator.next();
                        iterator3 = iterator;
                        a2.onFinishedPotionEffect(new PotionEffect(a.secondaryEffect, 180, 0, true, true));
                    }
                }
            }
        }
    }

    public float shouldBeamRender() {
        TileEntityBeacon a;
        if (!a.isComplete) {
            return 0.0f;
        }
        TileEntityBeacon tileEntityBeacon = a;
        int a2 = (int)(a.secondaryEffect.getTotalWorldTime() - tileEntityBeacon.beamRenderCounter);
        a.beamRenderCounter = tileEntityBeacon.secondaryEffect.getTotalWorldTime();
        if (a2 > 1) {
            TileEntityBeacon tileEntityBeacon2 = a;
            tileEntityBeacon2.field_146014_j -= (float)a2 / 40.0f;
            if (tileEntityBeacon2.field_146014_j < 0.0f) {
                a.field_146014_j = 0.0f;
            }
        }
        TileEntityBeacon tileEntityBeacon3 = a;
        tileEntityBeacon3.field_146014_j += 0.025f;
        if (tileEntityBeacon3.field_146014_j > 1.0f) {
            a.field_146014_j = 1.0f;
        }
        return a.field_146014_j;
    }

    @Override
    public String getGuiID() {
        TileEntityBeacon a;
        if (a.hasCustomName()) {
            return a.customName;
        }
        return MovementInput.method163("\u0002i\u000fr\u0000o\u000fc\u0013(\u0003c\u0000e\u000eh");
    }

    public List getBeamSegments() {
        TileEntityBeacon a;
        return a.beamSegments;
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

    @Override
    public void closeInventory(EntityPlayer a) {
    }

    public void setName(String a) {
        a.customName = a;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void readFromNBT(NBTTagCompound nBTTagCompound) {
        void a;
        TileEntityBeacon a2;
        TileEntityBeacon tileEntityBeacon = a2;
        TileEntityBeacon tileEntityBeacon2 = a2;
        super.readFromNBT((NBTTagCompound)a);
        a2.levels = tileEntityBeacon2.func_183001_h(a.getInteger("Primary"));
        tileEntityBeacon.secondaryEffect = a2.func_183001_h(a.getInteger(MovementInput.method163("U\u0004e\u000eh\u0005g\u0013\u007f")));
        tileEntityBeacon.primaryEffect = nBTTagCompound.getInteger("Levels");
    }

    @Override
    public boolean isItemValidForSlot(int a, ItemStack a2) {
        if (a2.getItem() == Items.iron_sword || a2.getItem() == Items.blaze_powder || a2.getItem() == Items.record_13 || a2.getItem() == Items.magma_cream) {
            return true;
        }
        return false;
    }

    @Override
    public ItemStack removeStackFromSlot(int a) {
        TileEntityBeacon a2;
        if (a == 0 && a2.payment != null) {
            ItemStack a3 = a2.payment;
            a2.payment = null;
            return a3;
        }
        return null;
    }

    @Override
    public int getFieldCount() {
        return 1;
    }

    @Override
    public double getMaxRenderDistanceSquared() {
        return 65536.0;
    }

    @Override
    public void writeToNBT(NBTTagCompound a) {
        TileEntityBeacon a2;
        NBTTagCompound nBTTagCompound = a;
        super.writeToNBT(nBTTagCompound);
        a.setInteger(MovementInput.method163("V\u0013o\fg\u0013\u007f"), a2.levels);
        nBTTagCompound.setInteger("Secondary", a2.secondaryEffect);
        nBTTagCompound.setInteger(MovementInput.method163("-c\u0017c\ru"), a2.primaryEffect);
    }

    @Override
    public boolean hasCustomName() {
        TileEntityBeacon a;
        if (a.customName != null && a.customName.length() > 0) {
            return true;
        }
        return false;
    }
}

