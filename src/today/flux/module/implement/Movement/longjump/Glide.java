/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Movement.longjump;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.client.Minecraft;
import today.flux.event.MoveEvent;
import today.flux.event.UpdateEvent;
import today.flux.misc.Class1582;
import today.flux.misc.Class2798;
import today.flux.module.SubModule;
import today.flux.module.implement.Movement.LongJump;
import today.flux.utility.Wrapper;

public class Glide
extends SubModule {
    private boolean flag;
    private double doubleValue;
    private double doubleValue2;
    private int intValue;
    private double doubleValue3;

    public Glide() {
        Glide a;
        Glide glide = a;
        super("Glide", "LongJump");
        a.doubleValue3 = 4.0;
        glide.intValue = 1;
        glide.doubleValue = 0.1873;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @EventTarget
    public void onEvent137(MoveEvent a) {
        block21: {
            block20: {
                if (Class1582.method1476(a.intValue.thePlayer.renderOffsetY - (double)((int)a.intValue.thePlayer.renderOffsetY), 3) == Class1582.method1476(0.41, 3)) {
                    a.intValue.thePlayer.mc = (Minecraft)0.0;
                }
                if (a.intValue.thePlayer.chasingPosX < 0.0f && a.intValue.thePlayer.landMovementFactor < 0.0f) {
                    a.intValue = 1;
                }
                if (Class1582.method1480(a.intValue.thePlayer.renderOffsetY - (double)((int)a.intValue.thePlayer.renderOffsetY), 3) == Class1582.method1480(0.943, 3)) {
                    a.intValue.thePlayer.mc = (Minecraft)0.0;
                }
                if (a.intValue == 1 && (a.intValue.thePlayer.landMovementFactor != 0.0f || a.intValue.thePlayer.chasingPosX != 0.0f) && a.intValue.thePlayer.sprintingTicksLeft != 0) {
                    v0 = a;
                    v1 = v0;
                    v0.intValue = 2;
                    a.doubleValue = v0.doubleValue3 * a.method3246() - 0.01;
                } else if (a.intValue == 2) {
                    v2 = a;
                    v1 = v2;
                    v3 = a;
                    v3.intValue = 3;
                    v3.intValue.thePlayer.mc = (Minecraft)0.399;
                    a.doubleValue3 = 0.399;
                    v2.doubleValue *= 2.149802;
                    v2.flag = true;
                } else if (a.intValue == 3) {
                    v1 = a;
                    a.intValue = 4;
                    a = 0.66 * (a.doubleValue2 - a.method3246());
                    a.doubleValue = a.doubleValue2 - a;
                } else {
                    if (a.intValue == 4) {
                        v4 = a;
                        a.doubleValue = v4.doubleValue2 - a.doubleValue2 / 159.0;
                        if (v4.intValue.theWorld.getEntitiesWithinAABBExcludingEntity(a.intValue.thePlayer, a.intValue.thePlayer.getEntityBoundingBox().expand(0.0, (double)a.intValue.thePlayer.mc, 0.0)).size() > 0 || a.intValue.thePlayer.sprintingTicksLeft != 0) {
                            a.intValue = 1;
                            if (LongJump.autoToggle.getValue().booleanValue() && a.flag) {
                                Class2798.longJump.toggle();
                            }
                        }
                        if (a.doubleValue3 < 0.0) {
                            a.doubleValue3 *= 0.5;
                        }
                    }
                    v1 = a;
                }
                v1.doubleValue = Math.max(a.doubleValue, a.method3246());
                v5 = a;
                a = v5.intValue.thePlayer.movementInput.moveStrafe;
                a = v5.intValue.thePlayer.movementInput.moveForward;
                a = v5.intValue.thePlayer.clientBrand;
                if (a != 0.0f || a != 0.0f) break block20;
                v6 = a;
                v7 = a;
                v7.doubleValue = 0.0;
                v7.doubleValue2 = 0.0;
                break block21;
            }
            if (a == 0.0f) ** GOTO lbl89
            if (a >= 1.0f) {
                a += (float)(a > 0.0f ? -45 : 45);
                a = 0.0f;
                v8 = a;
            } else {
                if (a <= -1.0f) {
                    a += (float)(a > 0.0f ? 45 : -45);
                    a = 0.0f;
                }
                v8 = a;
            }
            if (v8 > 0.0f) {
                a = 1.0f;
                v6 = a;
            } else {
                if (a < 0.0f) {
                    a = -1.0f;
                }
lbl89:
                // 4 sources

                v6 = a;
            }
        }
        a = Math.cos(Math.toRadians((double)(v6 + 90.0f)));
        a = Math.sin(Math.toRadians((double)(a + 90.0f)));
        v9 = a;
        a.doubleValue = (double)a * a.doubleValue * a + (double)a * a.doubleValue * a;
        a.doubleValue2 = (double)v9 * a.doubleValue * a - (double)a * a.doubleValue * a;
        if (v9 == 0.0f && a == 0.0f) {
            v10 = a;
            v10.doubleValue = 0.0;
            v10.doubleValue2 = 0.0;
        }
    }

    public void method3243() {
        Glide a;
        Wrapper.timer.renderPartialTicks = 1.0f;
        Glide glide = a;
        glide.doubleValue = a.method3246();
        glide.doubleValue2 = 0.0;
        a.intValue = 4;
        a.flag = false;
        super.unregister();
    }

    public void method3244() {
        Glide a;
        super.register();
    }

    @EventTarget
    public void onEvent1669(UpdateEvent updateEvent) {
        Glide a;
        Glide glide = this;
        reference var2_2 = glide.intValue.thePlayer.statWriter - this.intValue.thePlayer.inventoryContainer;
        double a3 = glide.intValue.thePlayer.limbSwingAmount - a.intValue.thePlayer.landMovementFactor;
        reference v1 = var2_2;
        double d = a3;
        a.doubleValue2 = Math.sqrt((double)(v1 * v1 + d * d));
    }

    private double method3246() {
        return 0.1873;
    }
}

