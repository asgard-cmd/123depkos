package ru.pulse.mixin;

import net.minecraft.class_1713;
import net.minecraft.class_1735;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_4587;
import net.minecraft.class_465;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.glfw.GLFW;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pulse.inventory.CooldownInfo;
import pulse.modules.utilities.Cooldowns;
import pulse.util.ElapsedTimer;
import pulse.modules.utilities.FastSwap;
import pulse.util.KeyNameFormatter;
import pulse.module.ModuleRegistry;

@Mixin({class_465.class})
public class HandledScreenMixin {

    @Shadow
    protected int field_2776;

    @Shadow
    protected int field_2800;

    @Shadow
    @Nullable
    protected class_1735 field_2787;

    @Unique
    private ElapsedTimer scrollTime;

    @Unique
    private ElapsedTimer getScrollTime() {
        if (this.scrollTime == null) {
            this.scrollTime = new ElapsedTimer();
        }
        return this.scrollTime;
    }

    @Inject(method = {"method_25394"}, at = {@At("TAIL")})
    private void renderItemBindsOverlay(class_332 class_332Var, int i, int i2, float f, CallbackInfo callbackInfo) {
        int iCeil;
        int i3;
        class_465 class_465Var = (class_465) this;
        FastSwap fastSwap = ModuleRegistry.FAST_SWAP;
        boolean z = fastSwap != null && fastSwap.E().k().booleanValue() && fastSwap.k();
        Cooldowns cooldowns = ModuleRegistry.COOLDOWNS;
        class_327 class_327Var = class_310.method_1551().field_1772;
        for (class_1735 class_1735Var : class_465Var.method_17577().field_7761) {
            class_1799 class_1799VarMethod_7677 = class_1735Var.method_7677();
            if (!class_1799VarMethod_7677.method_7960()) {
                int key = getKey(class_1799VarMethod_7677, fastSwap);
                boolean z2 = cooldowns != null && cooldowns.k() && cooldowns.n() && hasAnyCooldown(class_1799VarMethod_7677, cooldowns);
                boolean z3 = (key == -1 || key == 0) ? false : true;
                if (z2 || z3) {
                    int i4 = class_1735Var.field_7873 + this.field_2776;
                    int i5 = class_1735Var.field_7872 + this.field_2800;
                    if (z3 && !z2 && z) {
                        class_4587 class_4587VarMethod_51448 = class_332Var.method_51448();
                        class_4587VarMethod_51448.method_22903();
                        class_4587VarMethod_51448.method_46416(0.0f, 0.0f, 300.0f);
                        String strA = KeyNameFormatter.a(key);
                        float fMin = Math.min(1.0f, 14.0f / class_327Var.method_1727(strA)) * fastSwap.F().k().floatValue();
                        class_4587VarMethod_51448.method_22905(fMin, fMin, 1.0f);
                        class_332Var.method_51433(class_327Var, strA, (int) ((i4 + 0.5f) / fMin), (int) ((i5 + 0.5f) / fMin), 16777215, true);
                        class_4587VarMethod_51448.method_22909();
                    }
                    if (z2) {
                        CooldownInfo.ItemCooldownSnapshot itemCooldownSnapshotA = CooldownInfo.a(class_310.method_1551().field_1724.method_7357(), class_1799VarMethod_7677.method_7909());
                        if (Cooldowns.a(class_1799VarMethod_7677) && cooldowns.b(class_1799VarMethod_7677.method_7909())) {
                            float fA = cooldowns.a(class_1799VarMethod_7677.method_7909());
                            iCeil = (int) Math.ceil(((double) fA) * 18.5d);
                            i3 = fA <= 0.33f ? 65280 : fA <= 0.66f ? 16776960 : 16711680;
                        } else {
                            iCeil = (int) Math.ceil(itemCooldownSnapshotA.b());
                            float fC = itemCooldownSnapshotA.c();
                            i3 = fC <= 0.33f ? 65280 : fC <= 0.66f ? 16776960 : 16711680;
                        }
                        int i6 = i3;
                        class_4587 class_4587VarMethod_514482 = class_332Var.method_51448();
                        class_4587VarMethod_514482.method_22903();
                        class_4587VarMethod_514482.method_46416(0.0f, 0.0f, 300.0f);
                        String strValueOf = String.valueOf(iCeil);
                        float fMin2 = Math.min(1.0f, 14.0f / class_327Var.method_1727(strValueOf)) * cooldowns.q().k().floatValue();
                        class_4587VarMethod_514482.method_22905(fMin2, fMin2, 1.0f);
                        class_332Var.method_51433(class_327Var, strValueOf, (int) ((i4 + 0.5f) / fMin2), (int) ((i5 + 0.5f) / fMin2), i6, true);
                        class_4587VarMethod_514482.method_22909();
                    }
                }
            }
        }
        handleItemScroller();
    }

    @Unique
    private void handleItemScroller() {
        if (ModuleRegistry.ITEM_SCROLLER.k()) {
            class_310 class_310VarMethod_1551 = class_310.method_1551();
            if (class_310VarMethod_1551.field_1724 == null || class_310VarMethod_1551.field_1755 == null || this.field_2787 == null || !this.field_2787.method_7681() || this.field_2787.method_7677().method_7909() == class_1802.field_8162) {
                return;
            }
            long jMethod_4490 = class_310VarMethod_1551.method_22683().method_4490();
            boolean z = GLFW.glfwGetMouseButton(jMethod_4490, 0) == 1;
            boolean z2 = GLFW.glfwGetKey(jMethod_4490, 340) == 1;
            if (z && z2) {
                if (getScrollTime().a(ModuleRegistry.ITEM_SCROLLER.delay.k().longValue())) {
                    class_310VarMethod_1551.field_1761.method_2906(((class_465) this).method_17577().field_7763, this.field_2787.field_7874, 0, class_1713.field_7794, class_310VarMethod_1551.field_1724);
                    getScrollTime().b();
                }
            }
        }
    }

    @Unique
    private boolean hasAnyCooldown(class_1799 class_1799Var, Cooldowns cooldowns) {
        return CooldownInfo.a(class_310.method_1551().field_1724.method_7357(), class_1799Var.method_7909()).a() || (Cooldowns.a(class_1799Var) && cooldowns.b(class_1799Var.method_7909()));
    }

    @Unique
    private int getKey(class_1799 class_1799Var, FastSwap fastSwap) {
        if (fastSwap == null) {
            return -1;
        }
        class_1792 class_1792VarMethod_7909 = class_1799Var.method_7909();
        if (class_1792VarMethod_7909 == class_1802.field_22021) {
            return getKeyOrDefault(fastSwap.q().a());
        }
        if (class_1792VarMethod_7909 == class_1802.field_8551) {
            return getKeyOrDefault(fastSwap.r().a());
        }
        if (class_1792VarMethod_7909 == class_1802.field_8449) {
            int iA = fastSwap.s().a();
            return iA > 0 ? iA : getKeyOrDefault(fastSwap.y().a());
        }
        if (class_1792VarMethod_7909 == class_1802.field_8479) {
            return getKeyOrDefault(fastSwap.t().a());
        }
        if (class_1792VarMethod_7909 == class_1802.field_8233) {
            return getKeyOrDefault(fastSwap.n().a());
        }
        if (class_1792VarMethod_7909 == class_1802.field_8634) {
            return getKeyOrDefault(fastSwap.o().a());
        }
        if (class_1792VarMethod_7909 == class_1802.field_8574 && fastSwap.a(class_1799Var)) {
            return getKeyOrDefault(fastSwap.p().a());
        }
        if (class_1792VarMethod_7909 == class_1802.field_8137) {
            return getKeyOrDefault(fastSwap.u().a());
        }
        if (class_1792VarMethod_7909 == class_1802.field_8777) {
            return getKeyOrDefault(fastSwap.v().a());
        }
        if (class_1792VarMethod_7909 == class_1802.field_8161) {
            return getKeyOrDefault(fastSwap.w().a());
        }
        if (class_1792VarMethod_7909 == class_1802.field_8786) {
            return getKeyOrDefault(fastSwap.x().a());
        }
        if (class_1792VarMethod_7909 == class_1802.field_8450) {
            return getKeyOrDefault(fastSwap.z().a());
        }
        return -1;
    }

    @Unique
    private int getKeyOrDefault(int i) {
        if (i <= 0) {
            return -1;
        }
        return i;
    }
}
