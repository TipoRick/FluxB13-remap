/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.command;

import java.util.List;
import net.minecraft.block.state.IBlockState;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.CommandResultStats$Type;
import net.minecraft.command.ICommand;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.WrongUsageException;
import net.minecraft.init.Blocks;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.BlockPos;
import net.minecraft.util.BlockPos$MutableBlockPos;
import net.minecraft.world.World;
import net.minecraft.world.gen.structure.StructureBoundingBox;

public class CommandCompare
extends CommandBase {
    /*
     * WARNING - void declaration
     */
    @Override
    public void processCommand(ICommandSender a, String[] a2) throws CommandException {
        if (a2.length < 9) {
            throw new WrongUsageException("commands.compare.usage", new Object[0]);
        }
        ICommandSender iCommandSender = a;
        ICommandSender iCommandSender2 = a;
        iCommandSender2.setCommandStat(CommandResultStats$Type.SUCCESS_COUNT, 0);
        BlockPos a3 = CommandCompare.parseBlockPos(iCommandSender2, a2, 0, false);
        BlockPos a4 = CommandCompare.parseBlockPos(iCommandSender, a2, 3, false);
        BlockPos a5 = CommandCompare.parseBlockPos(iCommandSender, a2, 6, false);
        StructureBoundingBox a6 = new StructureBoundingBox(a3, a4);
        BlockPos blockPos = a5;
        StructureBoundingBox a7 = new StructureBoundingBox(blockPos, blockPos.crossProduct(a6.func_175896_b()));
        int a8 = a6.getZSize() * a6.getXSize() * a6.getYSize();
        if (a8 > 524288) {
            Object[] objectArray = new Object[2];
            objectArray[0] = a8;
            objectArray[1] = 524288;
            throw new CommandException("commands.compare.tooManyBlocks", objectArray);
        }
        if (a6.maxZ >= 0) {
            if (a6.minY < 256 && a7.maxZ >= 0) {
                if (a7.minY < 256) {
                    World a9 = a.getEntityWorld();
                    if (a9.isAreaLoaded(a6) && a9.isAreaLoaded(a7)) {
                        CommandCompare a10;
                        int a11;
                        boolean a12 = false;
                        if (a2.length > 9) {
                            if (a2[9].equals("masked")) {
                                a12 = true;
                            }
                        }
                        a8 = 0;
                        BlockPos a13 = new BlockPos(a7.maxY - a6.maxY, a7.maxZ - a6.maxZ, a7.minZ - a6.minZ);
                        BlockPos$MutableBlockPos a14 = new BlockPos$MutableBlockPos();
                        BlockPos$MutableBlockPos a15 = new BlockPos$MutableBlockPos();
                        int n = a11 = a6.minZ;
                        while (n <= a6.maxX) {
                            int n2 = a6.maxZ;
                            while (n2 <= a6.minY) {
                                int a16;
                                int n3 = a6.maxY;
                                while (n3 <= a6.minX) {
                                    void a17;
                                    int a18;
                                    a14.set(a18, a16, a11);
                                    a15.set(a18 + a13.getY(), a16 + a13.getX(), a11 + a13.getZ());
                                    boolean a19 = false;
                                    IBlockState iBlockState = a9.getBlockState(a14);
                                    if (!a12 || a17.getBlock() != Blocks.obsidian) {
                                        if (a17 == a9.getBlockState(a15)) {
                                            World world = a9;
                                            TileEntity a20 = world.getTileEntity(a14);
                                            TileEntity a21 = world.getTileEntity(a15);
                                            if (a20 != null && a21 != null) {
                                                NBTTagCompound a22;
                                                NBTTagCompound a23;
                                                NBTTagCompound nBTTagCompound = a23 = new NBTTagCompound();
                                                a20.readFromNBT(nBTTagCompound);
                                                NBTTagCompound nBTTagCompound2 = a23;
                                                nBTTagCompound2.removeTag("x");
                                                nBTTagCompound2.removeTag("y");
                                                nBTTagCompound.removeTag("z");
                                                NBTTagCompound nBTTagCompound3 = a22 = new NBTTagCompound();
                                                a21.readFromNBT(nBTTagCompound3);
                                                NBTTagCompound nBTTagCompound4 = a22;
                                                nBTTagCompound4.removeTag("x");
                                                nBTTagCompound4.removeTag("y");
                                                nBTTagCompound3.removeTag("z");
                                                if (!nBTTagCompound.equals(nBTTagCompound3)) {
                                                    a19 = true;
                                                }
                                            } else if (a20 != null) {
                                                a19 = true;
                                            }
                                        } else {
                                            a19 = true;
                                        }
                                        ++a8;
                                        if (a19) {
                                            throw new CommandException("commands.compare.failed", new Object[0]);
                                        }
                                    }
                                    n3 = ++a18;
                                }
                                n2 = ++a16;
                            }
                            n = ++a11;
                        }
                        a.setCommandStat(CommandResultStats$Type.SUCCESS_COUNT, a8);
                        Object[] objectArray = new Object[1];
                        objectArray[0] = a8;
                        CommandCompare.notifyOperators(a, (ICommand)a10, "commands.compare.success", objectArray);
                        return;
                    }
                    throw new CommandException("commands.compare.outOfWorld", new Object[0]);
                }
            }
        }
        throw new CommandException("commands.compare.outOfWorld", new Object[0]);
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 2;
    }

    @Override
    public List addTabCompletionOptions(ICommandSender a, String[] a2, BlockPos a3) {
        if (a2.length > 0) {
            if (a2.length <= 3) {
                return CommandCompare.func_181043_b(a2, 0, a3);
            }
        }
        if (a2.length > 3) {
            if (a2.length <= 6) {
                return CommandCompare.func_181043_b(a2, 3, a3);
            }
        }
        if (a2.length > 6) {
            if (a2.length <= 9) {
                return CommandCompare.func_181043_b(a2, 6, a3);
            }
        }
        if (a2.length == 10) {
            String[] stringArray = new String[2];
            stringArray[0] = "masked";
            stringArray[1] = "all";
            return CommandCompare.getListOfStringsMatchingLastWord(a2, stringArray);
        }
        return null;
    }

    public CommandCompare() {
        CommandCompare a;
    }

    @Override
    public String getCommandUsage(ICommandSender a) {
        return "commands.compare.usage";
    }

    @Override
    public String getCommandName() {
        return "testforblocks";
    }
}

