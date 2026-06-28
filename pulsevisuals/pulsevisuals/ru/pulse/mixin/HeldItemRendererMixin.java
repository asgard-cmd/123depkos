package ru.pulse.mixin;

import net.minecraft.class_1268;
import net.minecraft.class_1306;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1764;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1839;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_742;
import net.minecraft.class_759;
import net.minecraft.class_7833;
import net.minecraft.class_811;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pulse.config.ConfigState;
import pulse.modules.visuals.CustomHand;
import pulse.module.ModuleRegistry;

@Mixin({class_759.class})
public abstract class HeldItemRendererMixin {

    @Shadow
    @Final
    private class_310 field_4050;

    @Shadow
    private class_1799 field_4048;

    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$net$minecraft$item$consume$UseAction = new int[class_1839.values().length];

        static {
            try {
                $SwitchMap$net$minecraft$item$consume$UseAction[class_1839.field_8952.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$net$minecraft$item$consume$UseAction[class_1839.field_8950.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$net$minecraft$item$consume$UseAction[class_1839.field_8946.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$net$minecraft$item$consume$UseAction[class_1839.field_8949.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$net$minecraft$item$consume$UseAction[class_1839.field_8953.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                $SwitchMap$net$minecraft$item$consume$UseAction[class_1839.field_8951.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                $SwitchMap$net$minecraft$item$consume$UseAction[class_1839.field_42717.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
        }
    }

    @Shadow
    public abstract void method_3233(class_1309 class_1309Var, class_1799 class_1799Var, class_811 class_811Var, boolean z, class_4587 class_4587Var, class_4597 class_4597Var, int i);

    @Shadow
    protected abstract void method_3219(class_4587 class_4587Var, class_4597 class_4597Var, int i, float f, float f2, class_1306 class_1306Var);

    @Shadow
    protected abstract void method_3222(class_4587 class_4587Var, class_4597 class_4597Var, int i, float f, class_1306 class_1306Var, float f2, class_1799 class_1799Var);

    @Shadow
    protected abstract void method_3231(class_4587 class_4587Var, class_4597 class_4597Var, int i, float f, float f2, float f3);

    @Shadow
    protected abstract void method_3218(class_4587 class_4587Var, float f, class_1306 class_1306Var, class_1799 class_1799Var, class_1657 class_1657Var);

    @Shadow
    private void method_3217(class_4587 class_4587Var, class_1306 class_1306Var, float f) {
    }

    @Shadow
    private void method_3224(class_4587 class_4587Var, class_1306 class_1306Var, float f) {
    }

    @Inject(method = {"method_3217"}, at = {@At("HEAD")}, cancellable = true)
    private void applySwingOffset_tr(class_4587 class_4587Var, class_1306 class_1306Var, float f, CallbackInfo callbackInfo) {
        CustomHand customHand = ModuleRegistry.CUSTOM_HAND;
        if (customHand.k() && customHand.hasCustomSwingAnimation()) {
            int i = class_1306Var == class_1306.field_6183 ? 1 : -1;
            float fA = customHand.swingStrength.a() * 10.0f;
            class_4587Var.method_22907(class_7833.field_40716.rotationDegrees(i * (45.0f + (class_3532.method_15374(f * f * 3.1415927f) * ((-fA) / 4.0f)))));
            float fMethod_15374 = class_3532.method_15374(class_3532.method_15355(f) * 3.1415927f);
            class_4587Var.method_22907(class_7833.field_40718.rotationDegrees(i * fMethod_15374 * (-(fA / 4.0f))));
            class_4587Var.method_22907(class_7833.field_40714.rotationDegrees(fMethod_15374 * (-fA)));
            class_4587Var.method_22907(class_7833.field_40716.rotationDegrees(i * (-45.0f)));
        } else {
            int i2 = class_1306Var == class_1306.field_6183 ? 1 : -1;
            class_4587Var.method_22907(class_7833.field_40716.rotationDegrees(i2 * (45.0f + (class_3532.method_15374(f * f * 3.1415927f) * (-20.0f)))));
            float fMethod_153742 = class_3532.method_15374(class_3532.method_15355(f) * 3.1415927f);
            class_4587Var.method_22907(class_7833.field_40718.rotationDegrees(i2 * fMethod_153742 * (-20.0f)));
            class_4587Var.method_22907(class_7833.field_40714.rotationDegrees(fMethod_153742 * (-80.0f)));
            class_4587Var.method_22907(class_7833.field_40716.rotationDegrees(i2 * (-45.0f)));
        }
        callbackInfo.cancel();
    }

    @Inject(method = {"method_3224"}, at = {@At("HEAD")}, cancellable = true)
    private void applyEquipOffset_tr(class_4587 class_4587Var, class_1306 class_1306Var, float f, CallbackInfo callbackInfo) {
        float fA;
        float fA2;
        float fA3;
        float fA4;
        CustomHand customHand = ModuleRegistry.CUSTOM_HAND;
        int i = class_1306Var == class_1306.field_6183 ? 1 : -1;
        if (customHand.k()) {
            if (class_1306Var == this.field_4050.field_1690.method_42552().method_41753()) {
                fA = customHand.mainHandScale.a();
                fA2 = customHand.mainHandOffsetX.a();
                fA3 = customHand.mainHandOffsetY.a();
                fA4 = customHand.mainHandOffsetZ.a();
            } else {
                fA = customHand.offHandScale.a();
                fA2 = customHand.offHandOffsetX.a();
                fA3 = customHand.offHandOffsetY.a();
                fA4 = customHand.offHandOffsetZ.a();
            }
            float f2 = i * 0.56f;
            float f3 = (!customHand.isNoAnimationMode() && customHand.hasCustomSwingAnimation()) ? 0.0f : -0.6f;
            class_4587Var.method_46416(f2, (-0.52f) + (f * f3), -0.72f);
            class_4587Var.method_22905(fA, fA, fA);
            class_4587Var.method_46416(fA2, fA3, fA4);
        } else {
            class_4587Var.method_46416(i * 0.56f, (-0.52f) + (f * (-0.6f)), -0.72f);
        }
        callbackInfo.cancel();
    }

    @Inject(method = {"method_3228"}, at = {@At("HEAD")}, cancellable = true)
    private void renderFirstPersonItem(class_742 class_742Var, float f, float f2, class_1268 class_1268Var, float f3, class_1799 class_1799Var, float f4, class_4587 class_4587Var, class_4597 class_4597Var, int i, CallbackInfo callbackInfo) {
        if (class_742Var.method_31550()) {
            callbackInfo.cancel();
            return;
        }
        boolean z = class_1268Var == class_1268.field_5808;
        class_1306 class_1306VarMethod_6068 = z ? class_742Var.method_6068() : class_742Var.method_6068().method_5928();
        CustomHand customHand = ModuleRegistry.CUSTOM_HAND;
        class_4587Var.method_22903();
        if (class_1799Var.method_7960()) {
            if (z && !class_742Var.method_5767()) {
                method_3219(class_4587Var, class_4597Var, i, f4, f3, class_1306VarMethod_6068);
            }
        } else if (class_1799Var.method_31574(class_1802.field_8204)) {
            if (z && this.field_4048.method_7960()) {
                method_3231(class_4587Var, class_4597Var, i, f2, f4, f3);
            } else {
                method_3222(class_4587Var, class_4597Var, i, f4, class_1306VarMethod_6068, f3, class_1799Var);
            }
        } else if (class_1799Var.method_31574(class_1802.field_8399)) {
            boolean zMethod_7781 = class_1764.method_7781(class_1799Var);
            boolean z2 = class_1306VarMethod_6068 == class_1306.field_6183;
            int i2 = z2 ? 1 : -1;
            if (class_742Var.method_6115() && class_742Var.method_6014() > 0 && class_742Var.method_6058() == class_1268Var) {
                method_3224(class_4587Var, class_1306VarMethod_6068, f4);
                class_4587Var.method_46416(i2 * (-0.4785682f), -0.094387f, 0.05731531f);
                class_4587Var.method_22907(class_7833.field_40714.rotationDegrees(-11.935f));
                class_4587Var.method_22907(class_7833.field_40716.rotationDegrees(i2 * 65.3f));
                class_4587Var.method_22907(class_7833.field_40718.rotationDegrees(i2 * (-9.785f)));
                float fMethod_7935 = class_1799Var.method_7935(class_742Var) - ((class_742Var.method_6014() - f) + 1.0f);
                float fMethod_7775 = fMethod_7935 / class_1764.method_7775(class_1799Var, class_742Var);
                if (fMethod_7775 > 1.0f) {
                    fMethod_7775 = 1.0f;
                }
                if (fMethod_7775 > 0.1f) {
                    float fMethod_15374 = class_3532.method_15374((fMethod_7935 - 0.1f) * 1.3f) * (fMethod_7775 - 0.1f);
                    class_4587Var.method_46416(fMethod_15374 * 0.0f, fMethod_15374 * 0.004f, fMethod_15374 * 0.0f);
                }
                class_4587Var.method_46416(fMethod_7775 * 0.0f, fMethod_7775 * 0.0f, fMethod_7775 * 0.04f);
                class_4587Var.method_22905(1.0f, 1.0f, 1.0f + (fMethod_7775 * 0.2f));
                class_4587Var.method_22907(class_7833.field_40715.rotationDegrees(i2 * 45.0f));
            } else {
                class_4587Var.method_46416(i2 * (-0.4f) * class_3532.method_15374(class_3532.method_15355(f3) * 3.1415927f), 0.2f * class_3532.method_15374(class_3532.method_15355(f3) * 6.2831855f), (-0.2f) * class_3532.method_15374(f3 * 3.1415927f));
                method_3224(class_4587Var, class_1306VarMethod_6068, f4);
                method_3217(class_4587Var, class_1306VarMethod_6068, f3);
                if (zMethod_7781 && f3 < 0.001f && z) {
                    class_4587Var.method_46416(i2 * (-0.641864f), 0.0f, 0.0f);
                    class_4587Var.method_22907(class_7833.field_40716.rotationDegrees(i2 * 10.0f));
                }
            }
            method_3233(class_742Var, class_1799Var, z2 ? class_811.field_4322 : class_811.field_4321, !z2, class_4587Var, class_4597Var, i);
        } else {
            boolean z3 = class_1306VarMethod_6068 == class_1306.field_6183;
            if (class_742Var.method_6115() && class_742Var.method_6014() > 0 && class_742Var.method_6058() == class_1268Var) {
                int i3 = z3 ? 1 : -1;
                switch (AnonymousClass1.$SwitchMap$net$minecraft$item$consume$UseAction[class_1799Var.method_7976().ordinal()]) {
                    case ConfigState.a /* 1 */:
                        method_3224(class_4587Var, class_1306VarMethod_6068, f4);
                        break;
                    case 2:
                    case 3:
                        method_3218(class_4587Var, f, class_1306VarMethod_6068, class_1799Var, class_742Var);
                        method_3224(class_4587Var, class_1306VarMethod_6068, f4);
                        break;
                    case 4:
                        method_3224(class_4587Var, class_1306VarMethod_6068, f4);
                        break;
                    case 5:
                        method_3224(class_4587Var, class_1306VarMethod_6068, f4);
                        class_4587Var.method_46416(i3 * (-0.2785682f), 0.18344387f, 0.15731531f);
                        class_4587Var.method_22907(class_7833.field_40714.rotationDegrees(-13.935f));
                        class_4587Var.method_22907(class_7833.field_40716.rotationDegrees(i3 * 35.3f));
                        class_4587Var.method_22907(class_7833.field_40718.rotationDegrees(i3 * (-9.785f)));
                        float fMethod_79352 = class_1799Var.method_7935(class_742Var) - ((class_742Var.method_6014() - f) + 1.0f);
                        float f5 = fMethod_79352 / 20.0f;
                        float f6 = ((f5 * f5) + (f5 * 2.0f)) / 3.0f;
                        if (f6 > 1.0f) {
                            f6 = 1.0f;
                        }
                        if (f6 > 0.1f) {
                            float fMethod_153742 = class_3532.method_15374((fMethod_79352 - 0.1f) * 1.3f) * (f6 - 0.1f);
                            class_4587Var.method_46416(fMethod_153742 * 0.0f, fMethod_153742 * 0.004f, fMethod_153742 * 0.0f);
                        }
                        class_4587Var.method_46416(f6 * 0.0f, f6 * 0.0f, f6 * 0.04f);
                        class_4587Var.method_22905(1.0f, 1.0f, 1.0f + (f6 * 0.2f));
                        class_4587Var.method_22907(class_7833.field_40715.rotationDegrees(i3 * 45.0f));
                        break;
                    case 6:
                        method_3224(class_4587Var, class_1306VarMethod_6068, f4);
                        class_4587Var.method_46416(i3 * (-0.5f), 0.7f, 0.1f);
                        class_4587Var.method_22907(class_7833.field_40714.rotationDegrees(-55.0f));
                        class_4587Var.method_22907(class_7833.field_40716.rotationDegrees(i3 * 35.3f));
                        class_4587Var.method_22907(class_7833.field_40718.rotationDegrees(i3 * (-9.785f)));
                        float fMethod_79353 = class_1799Var.method_7935(class_742Var) - ((class_742Var.method_6014() - f) + 1.0f);
                        float f7 = fMethod_79353 / 10.0f;
                        if (f7 > 1.0f) {
                            f7 = 1.0f;
                        }
                        if (f7 > 0.1f) {
                            float fMethod_153743 = class_3532.method_15374((fMethod_79353 - 0.1f) * 1.3f) * (f7 - 0.1f);
                            class_4587Var.method_46416(fMethod_153743 * 0.0f, fMethod_153743 * 0.004f, fMethod_153743 * 0.0f);
                        }
                        class_4587Var.method_46416(0.0f, 0.0f, f7 * 0.2f);
                        class_4587Var.method_22905(1.0f, 1.0f, 1.0f + (f7 * 0.2f));
                        class_4587Var.method_22907(class_7833.field_40715.rotationDegrees(i3 * 45.0f));
                        break;
                }
            } else if (class_742Var.method_6123()) {
                method_3224(class_4587Var, class_1306VarMethod_6068, f4);
                int i4 = z3 ? 1 : -1;
                class_4587Var.method_46416(i4 * (-0.4f), 0.8f, 0.3f);
                class_4587Var.method_22907(class_7833.field_40716.rotationDegrees(i4 * 65.0f));
                class_4587Var.method_22907(class_7833.field_40718.rotationDegrees(i4 * (-85.0f)));
            } else {
                float fMethod_153744 = (-0.4f) * class_3532.method_15374(class_3532.method_15355(f3) * 3.1415927f);
                float fMethod_153745 = 0.2f * class_3532.method_15374(class_3532.method_15355(f3) * 6.2831855f);
                float fMethod_153746 = (-0.2f) * class_3532.method_15374(f3 * 3.1415927f);
                int i5 = z3 ? 1 : -1;
                if (customHand == null || !customHand.k() || customHand.isNoAnimationMode()) {
                    class_4587Var.method_46416(i5 * fMethod_153744, fMethod_153745, fMethod_153746);
                }
                method_3224(class_4587Var, class_1306VarMethod_6068, f4);
                boolean z4 = class_1268Var == class_1268.field_5808;
                if (customHand != null && customHand.k() && z4 && !customHand.isNoAnimationMode() && customHand.hasCustomSwingAnimation()) {
                    customHand.applyCustomSwing(class_4587Var, f3, () -> {
                        method_3217(class_4587Var, class_1306VarMethod_6068, f3);
                    }, class_1306VarMethod_6068 == class_1306.field_6182);
                } else {
                    method_3217(class_4587Var, class_1306VarMethod_6068, f3);
                }
            }
            method_3233(class_742Var, class_1799Var, z3 ? class_811.field_4322 : class_811.field_4321, !z3, class_4587Var, class_4597Var, i);
        }
        class_4587Var.method_22909();
        callbackInfo.cancel();
    }
}
