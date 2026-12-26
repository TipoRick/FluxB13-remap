/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.entity;

import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.MovingSoundMinecartRiding;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.gui.GuiCommandBlock;
import net.minecraft.client.gui.GuiEnchantment;
import net.minecraft.client.gui.GuiHopper;
import net.minecraft.client.gui.GuiMerchant;
import net.minecraft.client.gui.GuiRepair;
import net.minecraft.client.gui.GuiScreenBook;
import net.minecraft.client.gui.inventory.GuiBeacon;
import net.minecraft.client.gui.inventory.GuiBrewingStand;
import net.minecraft.client.gui.inventory.GuiChest;
import net.minecraft.client.gui.inventory.GuiCrafting;
import net.minecraft.client.gui.inventory.GuiDispenser;
import net.minecraft.client.gui.inventory.GuiEditSign;
import net.minecraft.client.gui.inventory.GuiFurnace;
import net.minecraft.client.gui.inventory.GuiScreenHorseInventory;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.command.server.CommandBlockLogic;
import net.minecraft.entity.Entity;
import net.minecraft.entity.IMerchant;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.item.EntityMinecart;
import net.minecraft.entity.passive.EntityHorse;
import net.minecraft.entity.player.PlayerCapabilities;
import net.minecraft.init.Items;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.network.play.client.C01PacketChatMessage;
import net.minecraft.network.play.client.C03PacketPlayer$C04PacketPlayerPosition;
import net.minecraft.network.play.client.C03PacketPlayer$C05PacketPlayerLook;
import net.minecraft.network.play.client.C03PacketPlayer$C06PacketPlayerPosLook;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.network.play.client.C07PacketPlayerDigging$Action;
import net.minecraft.network.play.client.C0APacketAnimation;
import net.minecraft.network.play.client.C0BPacketEntityAction;
import net.minecraft.network.play.client.C0BPacketEntityAction$Action;
import net.minecraft.network.play.client.C0CPacketInput;
import net.minecraft.network.play.client.C0DPacketCloseWindow;
import net.minecraft.network.play.client.C13PacketPlayerAbilities;
import net.minecraft.network.play.client.C16PacketClientStatus;
import net.minecraft.network.play.client.C16PacketClientStatus$EnumState;
import net.minecraft.potion.Potion;
import net.minecraft.stats.StatBase;
import net.minecraft.stats.StatFileWriter;
import net.minecraft.tileentity.TileEntitySign;
import net.minecraft.util.BlockPos;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.MovementInput;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.IInteractionObject;
import net.minecraft.world.World;
import org.yaml.snakeyaml.representer.SafeRepresenter$RepresentEnum;
import today.flux.event.ChatSendEvent;
import today.flux.event.PreUpdateEvent;
import today.flux.event.UpdateEvent;
import today.flux.misc.Class2798;
import today.flux.module.implement.Combat.KillAura;

public class EntityPlayerSP
extends AbstractClientPlayer {
    private boolean serverSneakState;
    public float lastReportedYaw;
    public float lastReportedPitch;
    public final NetHandlerPlayClient sendQueue;
    private float renderArmYaw;
    private double lastReportedPosX;
    public int positionUpdateTicks;
    private int sprintToggleTimer;
    private String clientBrand;
    public float renderArmPitch;
    private boolean serverSprintState;
    public float prevRenderArmYaw;
    public float prevRenderArmPitch;
    private double lastReportedPosY;
    private int sprintingTicksLeft;
    private double lastReportedPosZ;
    private boolean hasValidHealth;
    public Minecraft mc;
    public int horseJumpPowerCounter;
    private float horseJumpPower;
    private final StatFileWriter statWriter;
    public MovementInput movementInput;
    private float timeInPortal;
    public float prevTimeInPortal;

    @Override
    public boolean pushOutOfBlocks(double a, double a2, double a3) {
        EntityPlayerSP a4;
        if (a4.renderOffsetZ) {
            return false;
        }
        BlockPos a5 = new BlockPos(a, a2, a3);
        double a6 = a - (double)a5.getY();
        double a7 = a3 - (double)a5.getZ();
        if (!a4.isOpenBlockSpace(a5)) {
            int a8 = -1;
            double a9 = 9999.0;
            if (a4.isOpenBlockSpace(a5.down()) && a6 < a9) {
                a9 = a6;
                a8 = 0;
            }
            if (a4.isOpenBlockSpace(a5.west()) && 1.0 - a6 < a9) {
                a9 = 1.0 - a6;
                a8 = 1;
            }
            if (a4.isOpenBlockSpace(a5.north()) && a7 < a9) {
                a9 = a7;
                a8 = 4;
            }
            if (a4.isOpenBlockSpace(a5.south()) && 1.0 - a7 < a9) {
                a9 = 1.0 - a7;
                a8 = 5;
            }
            float a10 = 0.1f;
            if (a8 == 0) {
                a4.flyToggleTimer = -a10;
            }
            if (a8 == 1) {
                a4.flyToggleTimer = a10;
            }
            if (a8 == 4) {
                a4.prevPosX = -a10;
            }
            if (a8 == 5) {
                a4.prevPosX = a10;
            }
        }
        return false;
    }

    @Override
    public void heal(float a) {
    }

    @Override
    public void addStat(StatBase a, int a2) {
        if (a != null && a.isIndependent) {
            EntityPlayerSP a3;
            super.addStat(a, a2);
        }
    }

    @Override
    public void displayGUIBook(ItemStack a) {
        if (a.getItem() == Items.record_11) {
            EntityPlayerSP a2;
            a2.mc.displayGuiScreen(new GuiScreenBook(a2, a, true));
        }
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public void onUpdate() {
        block33: {
            block35: {
                block31: {
                    block34: {
                        block32: {
                            block30: {
                                block29: {
                                    block26: {
                                        block28: {
                                            block27: {
                                                block25: {
                                                    if (a.positionUpdateTicks > 0) {
                                                        v0 = a;
                                                        --v0.positionUpdateTicks;
                                                        if (v0.positionUpdateTicks == 0) {
                                                            a.setSprinting(false);
                                                        }
                                                    }
                                                    if (a.horseJumpPowerCounter > 0) {
                                                        --a.horseJumpPowerCounter;
                                                    }
                                                    v1 = a;
                                                    v1.prevTimeInPortal = v1.lastReportedPitch;
                                                    if (!v1.prevChasingPosX) break block25;
                                                    if (a.mc.currentScreen != null && !a.mc.currentScreen.isCtrlKeyDown()) {
                                                        a.mc.displayGuiScreen(null);
                                                    }
                                                    if (a.lastReportedPitch == 0.0f) {
                                                        a.mc.getSoundHandler().stopSound(PositionedSoundRecord.create(new ResourceLocation("portal.trigger"), a.lastXPSound.nextFloat() * 0.4f + 0.8f));
                                                    }
                                                    v2 = a;
                                                    v2.lastReportedPitch += 0.0125f;
                                                    if (v2.lastReportedPitch >= 1.0f) {
                                                        a.lastReportedPitch = 1.0f;
                                                    }
                                                    v3 = a;
                                                    a.prevChasingPosX = false;
                                                    break block26;
                                                }
                                                if (!a.isPotionActive(Potion.field_180148_B)) break block27;
                                                if (a.getActivePotionEffect(Potion.field_180148_B).getPotionID() <= 60) break block27;
                                                v4 = a;
                                                v4.lastReportedPitch += 0.006666667f;
                                                if (!(v4.lastReportedPitch > 1.0f)) break block28;
                                                v3 = a;
                                                a.lastReportedPitch = 1.0f;
                                                break block26;
                                            }
                                            if (a.lastReportedPitch > 0.0f) {
                                                a.lastReportedPitch -= 0.05f;
                                            }
                                            if (a.lastReportedPitch < 0.0f) {
                                                a.lastReportedPitch = 0.0f;
                                            }
                                        }
                                        v3 = a;
                                    }
                                    if (v3.hasReducedDebug > 0) {
                                        --a.hasReducedDebug;
                                    }
                                    v5 = a;
                                    a = v5.movementInput.jump;
                                    a = v5.movementInput.sneak;
                                    a = 0.8f;
                                    a = v5.movementInput.moveStrafe >= a;
                                    v6 = a;
                                    v6.movementInput();
                                    if ((v6.isPlayerFullyAsleep() || KillAura.flag2) && !a.isPushedByWater() && !Class2798.noSlow.isEnabled()) {
                                        v7 = a;
                                        v7.movementInput.moveForward *= 0.2f;
                                        v7.movementInput.moveStrafe *= 0.2f;
                                        if (!Class2798.sprint.isEnabled()) {
                                            a.horseJumpPowerCounter = 0;
                                        }
                                    }
                                    v8 = a;
                                    v9 = a;
                                    v9.pushOutOfBlocks((double)(v8.statWriter - (double)v9.inventory * 0.35), a.getEntityBoundingBox().minZ + 0.5, a.limbSwingAmount + (double)a.inventory * 0.35);
                                    v10 = a;
                                    v10.pushOutOfBlocks((double)(a.statWriter - (double)v10.inventory * 0.35), a.getEntityBoundingBox().minZ + 0.5, a.limbSwingAmount - (double)a.inventory * 0.35);
                                    v11 = a;
                                    v11.pushOutOfBlocks((double)(a.statWriter + (double)v11.inventory * 0.35), a.getEntityBoundingBox().minZ + 0.5, a.limbSwingAmount - (double)a.inventory * 0.35);
                                    v12 = a;
                                    v12.pushOutOfBlocks((double)(a.statWriter + (double)v12.inventory * 0.35), a.getEntityBoundingBox().minZ + 0.5, a.limbSwingAmount + (double)a.inventory * 0.35);
                                    a = (float)v8.getFoodStats().getPrevFoodLevel() > 6.0f || a.prevRenderArmPitch.isFlying;
                                    if (!a.xpCooldown || a || a || !(a.movementInput.moveStrafe >= a) || a.sendCommandFeedback() || !a || a.isPlayerFullyAsleep() || a.isPotionActive(Potion.blindness)) ** GOTO lbl90
                                    if (a.horseJumpPowerCounter <= 0 && !a.mc.gameSettings.keyBindStreamStartStop.isKeyDown()) {
                                        v13 = a;
                                        a.horseJumpPowerCounter = 7;
                                    } else {
                                        a.setSprinting(true);
lbl90:
                                        // 2 sources

                                        v13 = a;
                                    }
                                    if (!v13.sendCommandFeedback() && a.movementInput.moveStrafe >= a && a && !a.isPlayerFullyAsleep() && !a.isPotionActive(Potion.blindness) && a.mc.gameSettings.keyBindStreamStartStop.isKeyDown()) {
                                        a.setSprinting(true);
                                    }
                                    if (a.sendCommandFeedback() && (a.movementInput.moveStrafe < a || a.randomYawVelocity || !a)) {
                                        a.setSprinting(false);
                                    }
                                    if (!a.prevRenderArmPitch.isFlying) ** GOTO lbl122
                                    if (!a.mc.playerController.isSpectator()) break block29;
                                    if (a.prevRenderArmPitch.disableDamage) ** GOTO lbl122
                                    v14 = a;
                                    v15 = v14;
                                    v14.prevRenderArmPitch.disableDamage = true;
                                    v14.sendPlayerAbilities();
                                    break block30;
                                }
                                if (a || !a.movementInput.jump) ** GOTO lbl122
                                if (a.experienceLevel == 0) {
                                    a.experienceLevel = 7;
                                    v15 = a;
                                } else {
                                    a.prevRenderArmPitch.disableDamage = !a.prevRenderArmPitch.disableDamage;
                                    a.sendPlayerAbilities();
                                    a.experienceLevel = 0;
lbl122:
                                    // 4 sources

                                    v15 = a;
                                }
                            }
                            if (v15.prevRenderArmPitch.disableDamage && a.isCurrentViewEntity()) {
                                if (a.movementInput.sneak) {
                                    a.mc -= (double)(a.prevRenderArmPitch.getFlySpeed() * 3.0f);
                                }
                                if (a.movementInput.jump) {
                                    a.mc += (double)(a.prevRenderArmPitch.getFlySpeed() * 3.0f);
                                }
                            }
                            if (!a.isRidingHorse()) break block31;
                            if (a.sprintingTicksLeft < 0) {
                                v16 = a;
                                ++v16.sprintingTicksLeft;
                                if (v16.sprintingTicksLeft == 0) {
                                    a.horseJumpPower = 0.0f;
                                }
                            }
                            if (!a || a.movementInput.jump) break block32;
                            v17 = a;
                            v18 = v17;
                            v17.sprintingTicksLeft = -10;
                            v17.swingItem();
                            break block33;
                        }
                        if (a || !a.movementInput.jump) break block34;
                        v18 = a;
                        a.sprintingTicksLeft = 0;
                        a.horseJumpPower = 0.0f;
                        break block33;
                    }
                    if (!a) break block35;
                    v19 = a;
                    ++v19.sprintingTicksLeft;
                    if (v19.sprintingTicksLeft < 10) {
                        v20 = a;
                        v18 = v20;
                        v20.horseJumpPower = (float)v20.sprintingTicksLeft * 0.1f;
                    } else {
                        v18 = a;
                        a.horseJumpPower = 0.8f + 2.0f / (float)(a.sprintingTicksLeft - 9) * 0.1f;
                    }
                    break block33;
                }
                a.horseJumpPower = 0.0f;
            }
            v18 = a;
        }
        super.applyEntityAttributes();
        if (a.xpCooldown && a.prevRenderArmPitch.disableDamage && !a.mc.playerController.isSpectator()) {
            a.prevRenderArmPitch.disableDamage = false;
            a.sendPlayerAbilities();
        }
    }

    @Override
    public void addChatComponentMessage(IChatComponent a) {
        EntityPlayerSP a2;
        a2.mc.ingameGUI.getChatGUI().printChatMessage(a);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void setPlayerSPHealth(float a) {
        EntityPlayerSP a2;
        if (a2.serverSprintState) {
            float f;
            float a3 = a2.getSoundPitch() - a;
            if (f <= 0.0f) {
                a2.setAbsorptionAmount(a);
                if (!(a3 < 0.0f)) return;
                a2.openContainer = (int)(a2.horseJumpPower / 2);
                return;
            }
            EntityPlayerSP entityPlayerSP = a2;
            entityPlayerSP.sprintToggleTimer = (int)a3;
            entityPlayerSP.setAbsorptionAmount(entityPlayerSP.getSoundPitch());
            a2.openContainer = (int)entityPlayerSP.horseJumpPower;
            a2.damageEntity(DamageSource.starve, a3);
            a2.prevCameraYaw = 10;
            a2.playerInfo = 10;
            return;
        }
        a2.setAbsorptionAmount(a);
        a2.serverSprintState = true;
    }

    /*
     * WARNING - void declaration
     */
    public void setXPStats(float f, int n, int n2) {
        void a;
        void a2;
        EntityPlayerSP a3;
        EntityPlayerSP entityPlayerSP = a3;
        a3.renderOffsetZ = a2;
        entityPlayerSP.clientBrand = a;
        entityPlayerSP.flyToggleTimer = n2;
    }

    @Override
    public void displayGUIChest(IInventory a) {
        EntityPlayerSP a2;
        String a3;
        String string = a3 = a instanceof IInteractionObject ? ((IInteractionObject)((Object)a)).getGuiID() : "minecraft:container";
        if ("minecraft:chest".equals(a3)) {
            a2.mc.displayGuiScreen(new GuiChest(a2.inventory, a));
            return;
        }
        if ("minecraft:hopper".equals(a3)) {
            a2.mc.displayGuiScreen(new GuiHopper(a2.inventory, a));
            return;
        }
        if ("minecraft:furnace".equals(a3)) {
            a2.mc.displayGuiScreen(new GuiFurnace(a2.inventory, a));
            return;
        }
        if ("minecraft:brewing_stand".equals(a3)) {
            a2.mc.displayGuiScreen(new GuiBrewingStand(a2.inventory, a));
            return;
        }
        if ("minecraft:beacon".equals(a3)) {
            a2.mc.displayGuiScreen(new GuiBeacon(a2.inventory, a));
            return;
        }
        if (!"minecraft:dispenser".equals(a3) && !"minecraft:dropper".equals(a3)) {
            a2.mc.displayGuiScreen(new GuiChest(a2.inventory, a));
            return;
        }
        a2.mc.displayGuiScreen(new GuiDispenser(a2.inventory, a));
    }

    @Override
    public boolean isUser() {
        EntityPlayerSP a;
        boolean a2 = a.movementInput != null ? a.movementInput.sneak : false;
        if (a2 && !a.sleeping) {
            return true;
        }
        return false;
    }

    @Override
    public void damageEntity(DamageSource a, float a2) {
        EntityPlayerSP a3;
        if (!a3.isEntityInvulnerable(a)) {
            EntityPlayerSP entityPlayerSP = a3;
            entityPlayerSP.setAbsorptionAmount(entityPlayerSP.getSoundPitch() - a2);
        }
    }

    private boolean isOpenBlockSpace(BlockPos a) {
        EntityPlayerSP a2;
        if (!a2.worldObj.getBlockState(a).getBlock().func_181623_g() && !a2.worldObj.getBlockState(a.east()).getBlock().func_181623_g()) {
            return true;
        }
        return false;
    }

    public void onUpdateWalkingPlayer() {
        EntityPlayerSP a;
        a.sendQueue.addToSendQueue(new C16PacketClientStatus(C16PacketClientStatus$EnumState.PERFORM_RESPAWN));
    }

    @Override
    public void swingItem() {
        EntityPlayerSP a;
        EntityPlayerSP entityPlayerSP = a;
        a.sendQueue.addToSendQueue(new C0BPacketEntityAction(entityPlayerSP, C0BPacketEntityAction$Action.STOP_SLEEPING, (int)(entityPlayerSP.getHorseJumpPower() * 100.0f)));
    }

    @Override
    public boolean isServerWorld() {
        return true;
    }

    @Override
    public void respawnPlayer() {
        EntityPlayerSP a;
        if (a.worldObj.isWater(new BlockPos((double)a.statWriter, 0.0, a.limbSwingAmount))) {
            EntityPlayerSP entityPlayerSP = a;
            super.stopUsingItem();
            if (entityPlayerSP.isPushedByWater()) {
                EntityPlayerSP entityPlayerSP2 = a;
                EntityPlayerSP entityPlayerSP3 = a;
                entityPlayerSP2.sendQueue.addToSendQueue(new C03PacketPlayer$C05PacketPlayerLook((float)entityPlayerSP3.clientBrand, entityPlayerSP3.isJumping, a.xpCooldown));
                EntityPlayerSP entityPlayerSP4 = a;
                entityPlayerSP2.sendQueue.addToSendQueue(new C0CPacketInput(entityPlayerSP4.chasingPosX, entityPlayerSP4.landMovementFactor, a.movementInput.jump, a.movementInput.sneak));
                return;
            }
            a.onLivingUpdate();
        }
    }

    @Override
    public void closeScreen() {
        EntityPlayerSP a;
        EntityPlayerSP entityPlayerSP = a;
        entityPlayerSP.sendQueue.addToSendQueue(new C0DPacketCloseWindow(a.inventoryContainer.dragMode));
        entityPlayerSP.sendHorseJump();
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void setSprinting(boolean bl) {
        void a;
        EntityPlayerSP a2;
        super.setJumping((boolean)a);
        a2.positionUpdateTicks = bl ? 600 : 0;
    }

    public float getHorseJumpPower() {
        EntityPlayerSP a;
        return a.horseJumpPower;
    }

    @Override
    public boolean attackEntityFrom(DamageSource a, float a2) {
        return false;
    }

    @Override
    public boolean canCommandSenderUseCommand(int a, String a2) {
        if (a <= 0) {
            return true;
        }
        return false;
    }

    public void closeScreenAndDropStack() {
        EntityPlayerSP a;
        EntityPlayerSP entityPlayerSP = a;
        super.setBeenAttacked();
        entityPlayerSP.sendQueue.addToSendQueue(new C0APacketAnimation());
    }

    public StatFileWriter getStatFileWriter() {
        EntityPlayerSP a;
        return a.statWriter;
    }

    public boolean isRidingHorse() {
        EntityPlayerSP a;
        if (a.serverSneakState != null && a.serverSneakState instanceof EntityHorse && ((EntityHorse)a.serverSneakState).canWearArmor()) {
            return true;
        }
        return false;
    }

    @Override
    public void sendPlayerAbilities() {
        EntityPlayerSP a;
        a.sendQueue.addToSendQueue(new C13PacketPlayerAbilities((PlayerCapabilities)a.prevRenderArmPitch));
    }

    @Override
    public void addChatMessage(IChatComponent a) {
        EntityPlayerSP a2;
        a2.mc.ingameGUI.getChatGUI().printChatMessage(a);
    }

    public void sendHorseJump() {
        EntityPlayerSP a;
        a.inventory.setItemStack(null);
        EntityPlayerSP entityPlayerSP = a;
        super.entityInit();
        entityPlayerSP.mc.displayGuiScreen(null);
    }

    @Override
    public void displayGUIHorse(EntityHorse a, IInventory a2) {
        EntityPlayerSP a3;
        a3.mc.displayGuiScreen(new GuiScreenHorseInventory(a3.inventory, a2, a));
    }

    @Override
    public void mountEntity(Entity a) {
        EntityPlayerSP a2;
        a2.mc.effectRenderer.emitParticleAtEntity(a, EnumParticleTypes.SPELL_WITCH);
    }

    @Override
    public void openEditSign(TileEntitySign a) {
        EntityPlayerSP a2;
        a2.mc.displayGuiScreen(new GuiEditSign(a));
    }

    public void onCriticalHit(Entity a) {
        EntityPlayerSP a2;
        a2.mc.effectRenderer.emitParticleAtEntity(a, EnumParticleTypes.BARRIER);
    }

    /*
     * WARNING - void declaration
     */
    public EntityPlayerSP(Minecraft minecraft, World world, NetHandlerPlayClient netHandlerPlayClient, StatFileWriter statFileWriter) {
        void a;
        void a2;
        void a3;
        void a4;
        EntityPlayerSP a5;
        EntityPlayerSP entityPlayerSP = a5;
        EntityPlayerSP entityPlayerSP2 = a5;
        void v2 = a4;
        super((World)a3, v2.getGameProfile());
        entityPlayerSP2.sendQueue = v2;
        entityPlayerSP2.statWriter = a2;
        entityPlayerSP.mc = a;
        entityPlayerSP.experience = 0;
    }

    @Override
    public void onEnchantmentCritical(Entity a) {
        EntityPlayerSP a2;
        Entity entity = a;
        super.collideWithEntity(entity);
        if (entity instanceof EntityMinecart) {
            a2.mc.getSoundHandler().stopSound(new MovingSoundMinecartRiding(a2, (EntityMinecart)a));
        }
    }

    @Override
    public void displayVillagerTradeGui(IMerchant a) {
        EntityPlayerSP a2;
        a2.mc.displayGuiScreen(new GuiMerchant(a2.inventory, a, a2.worldObj));
    }

    @Override
    public EntityItem dropOneItem(boolean a) {
        EntityPlayerSP a2;
        C07PacketPlayerDigging$Action a3 = a ? C07PacketPlayerDigging$Action.STOP_DESTROY_BLOCK : C07PacketPlayerDigging$Action.DROP_ITEM;
        a2.sendQueue.addToSendQueue(new C07PacketPlayerDigging(a3, BlockPos.ORIGIN, EnumFacing.SOUTH));
        return null;
    }

    @Override
    public void playSound(String a, float a2, float a3) {
        EntityPlayerSP a4;
        EntityPlayerSP entityPlayerSP = a4;
        entityPlayerSP.worldObj.playSound((double)entityPlayerSP.statWriter, a4.renderOffsetY, a4.limbSwingAmount, a, a2, a3, false);
    }

    public void sendChatMessage(String a) {
        EntityPlayerSP a2;
        ChatSendEvent chatSendEvent = new ChatSendEvent(a);
        SafeRepresenter$RepresentEnum.method238(chatSendEvent);
        if (chatSendEvent.isCancelled()) {
            return;
        }
        a2.sendQueue.addToSendQueue(new C01PacketChatMessage(a));
    }

    public void sendHorseInventory() {
        EntityPlayerSP a;
        EntityPlayerSP entityPlayerSP = a;
        super.destroyCurrentEquippedItem();
        if (entityPlayerSP.isCurrentViewEntity()) {
            EntityPlayerSP entityPlayerSP2 = a;
            entityPlayerSP2.chasingPosX = entityPlayerSP2.movementInput.moveForward;
            entityPlayerSP2.landMovementFactor = entityPlayerSP2.movementInput.moveStrafe;
            entityPlayerSP2.isJumping = entityPlayerSP2.movementInput.jump;
            entityPlayerSP2.renderArmPitch = entityPlayerSP2.prevRenderArmYaw;
            entityPlayerSP2.prevRenderArmPitch = entityPlayerSP2.lastReportedYaw;
            EntityPlayerSP entityPlayerSP3 = a;
            entityPlayerSP2.lastReportedYaw = (float)((double)entityPlayerSP2.lastReportedYaw + (double)(entityPlayerSP3.isJumping - entityPlayerSP3.lastReportedYaw) * 0.5);
            EntityPlayerSP entityPlayerSP4 = a;
            entityPlayerSP2.prevRenderArmYaw = (float)((double)entityPlayerSP2.prevRenderArmYaw + (double)(entityPlayerSP4.clientBrand - entityPlayerSP4.prevRenderArmYaw) * 0.5);
        }
    }

    @Override
    public boolean isSneaking() {
        return true;
    }

    public String getClientBrand() {
        EntityPlayerSP a;
        return a.clientBrand;
    }

    @Override
    public void joinEntityItemWithWorld(EntityItem a) {
    }

    @Override
    public void openEditCommandBlock(CommandBlockLogic a) {
        EntityPlayerSP a2;
        a2.mc.displayGuiScreen(new GuiCommandBlock(a));
    }

    public boolean isCurrentViewEntity() {
        EntityPlayerSP a;
        if (a.mc.getRenderViewEntity() == a) {
            return true;
        }
        return false;
    }

    @Override
    public void displayGui(IInteractionObject a) {
        EntityPlayerSP a2;
        String a3 = a.getGuiID();
        if ("minecraft:crafting_table".equals(a3)) {
            EntityPlayerSP entityPlayerSP = a2;
            a2.mc.displayGuiScreen(new GuiCrafting(entityPlayerSP.inventory, entityPlayerSP.worldObj));
            return;
        }
        if ("minecraft:enchanting_table".equals(a3)) {
            EntityPlayerSP entityPlayerSP = a2;
            a2.mc.displayGuiScreen(new GuiEnchantment(entityPlayerSP.inventory, entityPlayerSP.worldObj, a));
            return;
        }
        if ("minecraft:anvil".equals(a3)) {
            EntityPlayerSP entityPlayerSP = a2;
            a2.mc.displayGuiScreen(new GuiRepair(entityPlayerSP.inventory, entityPlayerSP.worldObj));
        }
    }

    @Override
    public void updateEntityActionState() {
        EntityPlayerSP a;
        a.sendQueue.addToSendQueue(new C0BPacketEntityAction(a, C0BPacketEntityAction$Action.RIDING_JUMP));
    }

    public void setClientBrand(String a) {
        a.clientBrand = a;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Override
    public void onLivingUpdate() {
        block19: {
            v0 = a;
            a = new PreUpdateEvent((double)a.statWriter, a.getEntityBoundingBox().minZ, a.limbSwingAmount, (float)v0.clientBrand, v0.isJumping, a.xpCooldown);
            SafeRepresenter$RepresentEnum.method238(a);
            if (a.isCancelled()) {
                a = new UpdateEvent();
                SafeRepresenter$RepresentEnum.method238(a);
                return;
            }
            a = a.sendCommandFeedback();
            if (a != a.hasValidHealth) {
                if (a) {
                    v1 = a;
                    v2 = v1;
                    v1.sendQueue.addToSendQueue(new C0BPacketEntityAction(a, C0BPacketEntityAction$Action.STOP_SPRINTING));
                } else {
                    v3 = a;
                    v2 = v3;
                    v3.sendQueue.addToSendQueue(new C0BPacketEntityAction(a, C0BPacketEntityAction$Action.START_SPRINTING));
                }
                v2.hasValidHealth = a;
            }
            if ((a = a.isUser()) != a.serverSneakState) {
                v4 = a;
                if (a) {
                    v4.sendQueue.addToSendQueue(new C0BPacketEntityAction(a, C0BPacketEntityAction$Action.STOP_SNEAKING));
                    v5 = a;
                } else {
                    v4.sendQueue.addToSendQueue(new C0BPacketEntityAction(a, C0BPacketEntityAction$Action.START_SNEAKING));
                    v5 = a;
                }
                v5.serverSneakState = a;
            }
            if (!a.isCurrentViewEntity()) break block19;
            v6 = a;
            a = a.statWriter - a.lastReportedPosX;
            a = v6.doubleValue3 - a.lastReportedPosZ;
            a = a.limbSwingAmount - a.lastReportedPosY;
            a = a.getFloatValue() - a.timeInPortal;
            a = v6.getFloatValue2() - a.renderArmYaw;
            v7 = a;
            v8 = a;
            v9 = a;
            if (v7 * v7 + v8 * v8 + v9 * v9 > 9.0E-4) ** GOTO lbl-1000
            if (a.sprintToggleTimer >= 20) lbl-1000:
            // 2 sources

            {
                v10 = true;
            } else {
                v10 = false;
            }
            a = v10;
            a = a != 0.0 || a != 0.0;
            if (a.serverSneakState == null) {
                if (a && a) {
                    v11 = a;
                    v12 = v11;
                    v11.sendQueue.addToSendQueue(new C03PacketPlayer$C06PacketPlayerPosLook(a.doubleValue, a.doubleValue3, a.doubleValue2, a.getFloatValue(), a.getFloatValue2(), a.flag));
                } else if (a) {
                    v13 = a;
                    v12 = v13;
                    v13.sendQueue.addToSendQueue(new C03PacketPlayer$C04PacketPlayerPosition(a.doubleValue, a.doubleValue3, a.doubleValue2, a.flag));
                } else {
                    v14 = a;
                    if (a) {
                        v14.sendQueue.addToSendQueue(new C03PacketPlayer$C05PacketPlayerLook(a.getFloatValue(), a.getFloatValue2(), a.flag));
                        v12 = a;
                    } else {
                        v15 = v14.sendQueue;
                        v16.setMoving(a.flag);
                        v15.addToSendQueue(v16);
                        v12 = a;
                    }
                }
            } else {
                v12 = a;
                a.sendQueue.addToSendQueue(new C03PacketPlayer$C06PacketPlayerPosLook(a.flyToggleTimer, -999.0, a.prevPosX, a.getFloatValue(), a.getFloatValue2(), a.flag));
                a = false;
            }
            ++v12.sprintToggleTimer;
            if (a) {
                a.lastReportedPosX = (double)a.statWriter;
                a.lastReportedPosZ = a.doubleValue3;
                a.lastReportedPosY = a.limbSwingAmount;
                a.sprintToggleTimer = 0;
            }
            if (a) {
                v17 = a;
                v17.timeInPortal = (float)v17.clientBrand;
                v17.renderArmYaw = v17.isJumping;
            }
        }
        a = new UpdateEvent();
        SafeRepresenter$RepresentEnum.method238(a);
    }

    @Override
    public BlockPos getPosition() {
        EntityPlayerSP a;
        return new BlockPos((double)(a.statWriter + 0.5), a.renderOffsetY + 0.5, a.limbSwingAmount + 0.5);
    }
}

