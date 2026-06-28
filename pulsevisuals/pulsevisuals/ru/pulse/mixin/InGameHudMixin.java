package ru.pulse.mixin;

import java.util.function.Function;
import net.minecraft.class_1306;
import net.minecraft.class_1657;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1921;
import net.minecraft.class_266;
import net.minecraft.class_269;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_329;
import net.minecraft.class_332;
import net.minecraft.class_355;
import net.minecraft.class_4587;
import net.minecraft.class_746;
import net.minecraft.class_8646;
import net.minecraft.class_9779;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pulse.modules.visuals.Animations;
import pulse.config.ConfigState;
import pulse.inventory.CooldownInfo;
import pulse.modules.utilities.Cooldowns;
import pulse.modules.visuals.Crosshair;
import pulse.events.EventBusService;
import pulse.modules.utilities.FastSwap;
import pulse.gui.core.GuiInput;
import pulse.animation.HotbarSelectionAnimation;
import pulse.hud.core.HudElementManager;
import pulse.events.HudRenderPostEvent;
import pulse.events.HudRenderPreEvent;
import pulse.util.KeyNameFormatter;
import pulse.animation.PlayerListScaleAnimation;
import pulse.modules.visuals.RenderTweaks;
import pulse.render.ScreenPoint;
import pulse.render.ScreenScale;
import pulse.module.ModuleRegistry;

@Mixin({class_329.class})
public abstract class InGameHudMixin {

    @Shadow
    @Final
    private static class_2960 field_45311;

    @Shadow
    @Final
    private class_310 field_2035;

    @Shadow
    @Final
    private class_355 field_2015;

    @Unique
    private int deferredHighlightY;

    @Unique
    private boolean deferHighlight = false;

    @Unique
    private boolean prevTabShown = false;

    @Shadow
    private void method_1762(class_332 class_332Var, int i, int i2, class_9779 class_9779Var, class_1657 class_1657Var, class_1799 class_1799Var, int i3) {
    }

    @Inject(method = {"method_1736"}, at = {@At("HEAD")}, cancellable = true)
    private void onRenderCrosshair(class_332 class_332Var, class_9779 class_9779Var, CallbackInfo callbackInfo) {
        Crosshair crosshair = ModuleRegistry.CROSSHAIR;
        if (crosshair == null || !crosshair.k()) {
            return;
        }
        callbackInfo.cancel();
    }

    @Unique
    private boolean isHotbarAnimationEnabled() {
        return ModuleRegistry.ANIMATIONS != null && ModuleRegistry.ANIMATIONS.k() && ModuleRegistry.ANIMATIONS.g.a();
    }

    @Inject(method = {"method_1759"}, at = {@At("HEAD")})
    private void onRenderHotbarHead(class_332 class_332Var, class_9779 class_9779Var, CallbackInfo callbackInfo) {
        if (!isHotbarAnimationEnabled() || this.field_2035.field_1724 == null) {
            return;
        }
        HotbarSelectionAnimation hotbarSelectionAnimationP = Animations.p();
        hotbarSelectionAnimationP.a(this.field_2035.field_1724.method_31548().field_7545, class_332Var.method_51421() / 2, (long) ModuleRegistry.ANIMATIONS.h.k().floatValue());
        hotbarSelectionAnimationP.a();
    }

    @Redirect(method = {"method_1759"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/class_332;method_52706(Ljava/util/function/Function;Lnet/minecraft/class_2960;IIII)V", ordinal = ConfigState.a))
    private void redirectHotbarSelection(class_332 class_332Var, Function<class_2960, class_1921> function, class_2960 class_2960Var, int i, int i2, int i3, int i4) {
        if (!isHotbarAnimationEnabled()) {
            class_332Var.method_52706(function, class_2960Var, i, i2, i3, i4);
        } else {
            this.deferredHighlightY = i2;
            this.deferHighlight = true;
        }
    }

    @Inject(method = {"method_1759"}, at = {@At("RETURN")})
    private void renderDeferredHighlight(class_332 class_332Var, class_9779 class_9779Var, CallbackInfo callbackInfo) {
        if (this.deferHighlight) {
            this.deferHighlight = false;
            int iRound = Math.round(Animations.p().b());
            class_332Var.method_51452();
            class_4587 class_4587VarMethod_51448 = class_332Var.method_51448();
            class_4587VarMethod_51448.method_22903();
            class_4587VarMethod_51448.method_46416(0.0f, 0.0f, 200.0f);
            class_332Var.method_52706(class_1921::method_62277, field_45311, iRound, this.deferredHighlightY, 24, 23);
            class_4587VarMethod_51448.method_22909();
        }
    }

    @Inject(method = {"method_1759"}, at = {@At("RETURN")})
    private void renderArmorHud(class_332 class_332Var, class_9779 class_9779Var, CallbackInfo callbackInfo) {
        class_746 class_746Var;
        if (!ModuleRegistry.ARMOR_HUD.k() || class_310.method_1551().field_1724 == null || (class_746Var = this.field_2035.field_1724) == null) {
            return;
        }
        int iMethod_51421 = class_332Var.method_51421() / 2;
        int i = (class_746Var.method_6068().method_5928() != class_1306.field_6183 || class_746Var.method_6079().method_7960()) ? 0 : 24;
        for (int i2 = 0; i2 < 4; i2++) {
            method_1762(class_332Var, iMethod_51421 + 92 + 10 + (i2 * 20) + 2 + i, (class_332Var.method_51443() - 16) - 3, class_9779Var, class_746Var, class_746Var.method_31548().method_7372(3 - i2), i2 + 1);
        }
    }

    @Inject(method = {"method_1757"}, at = {@At("HEAD")}, cancellable = true)
    private void onRenderScoreboardSidebar(class_332 class_332Var, class_266 class_266Var, CallbackInfo callbackInfo) {
        RenderTweaks renderTweaks = ModuleRegistry.RENDER_TWEAKS;
        if (renderTweaks == null || !renderTweaks.r()) {
            return;
        }
        callbackInfo.cancel();
    }

    @Inject(method = {"method_1753"}, at = {@At("HEAD")})
    private void onRenderPre(class_332 class_332Var, class_9779 class_9779Var, CallbackInfo callbackInfo) {
        ScreenPoint screenPointA = ScreenScale.a((int) GuiInput.e(), (int) GuiInput.f());
        EventBusService.EVENT_BUS.post(new HudRenderPreEvent(class_332Var.method_51448(), screenPointA.a(), screenPointA.b(), class_9779Var.method_60637(true)));
    }

    @Inject(method = {"method_1753"}, at = {@At("TAIL")})
    private void onRender(class_332 class_332Var, class_9779 class_9779Var, CallbackInfo callbackInfo) {
        ScreenPoint screenPointA = ScreenScale.a((int) GuiInput.e(), (int) GuiInput.f());
        ScreenScale.a(2.0d);
        EventBusService.EVENT_BUS.post(new HudRenderPostEvent(class_332Var.method_51448(), screenPointA.a(), screenPointA.b(), class_9779Var.method_60637(true)));
        ScreenScale.a();
        HudElementManager.a().a(class_332Var.method_51448());
        HudElementManager.a().b(class_332Var.method_51448());
    }

    @Inject(method = {"method_55804"}, at = {@At("HEAD")}, cancellable = true)
    private void onRenderPlayerList(class_332 class_332Var, class_9779 class_9779Var, CallbackInfo callbackInfo) {
        if (ModuleRegistry.ANIMATIONS == null || !ModuleRegistry.ANIMATIONS.k() || !ModuleRegistry.ANIMATIONS.a.a()) {
            this.prevTabShown = false;
            return;
        }
        callbackInfo.cancel();
        if (this.field_2035.field_1687 == null || this.field_2035.field_1724 == null) {
            return;
        }
        class_269 class_269VarMethod_8428 = this.field_2035.field_1687.method_8428();
        class_266 class_266VarMethod_1189 = class_269VarMethod_8428.method_1189(class_8646.field_45156);
        boolean z = this.field_2035.field_1690.field_1907.method_1434() && !(this.field_2035.method_1542() && this.field_2035.field_1724.field_3944.method_45732().size() <= 1 && class_266VarMethod_1189 == null);
        PlayerListScaleAnimation playerListScaleAnimationN = Animations.n();
        long jFloatValue = (long) ModuleRegistry.ANIMATIONS.b.k().floatValue();
        if (z && !this.prevTabShown) {
            playerListScaleAnimationN.a(jFloatValue);
        } else if (!z && this.prevTabShown) {
            playerListScaleAnimationN.b(jFloatValue);
        }
        this.prevTabShown = z;
        playerListScaleAnimationN.a();
        if (!(z || playerListScaleAnimationN.d())) {
            this.field_2015.method_1921(false);
            return;
        }
        this.field_2015.method_1921(true);
        float fB = playerListScaleAnimationN.b();
        if (fB < 0.001f) {
            this.field_2015.method_1921(false);
            return;
        }
        class_4587 class_4587VarMethod_51448 = class_332Var.method_51448();
        class_4587VarMethod_51448.method_22903();
        float fMethod_51421 = class_332Var.method_51421() / 2.0f;
        class_4587VarMethod_51448.method_46416(fMethod_51421, 0.0f, 0.0f);
        class_4587VarMethod_51448.method_22905(fB, fB, 1.0f);
        class_4587VarMethod_51448.method_46416(-fMethod_51421, 0.0f, 0.0f);
        this.field_2015.method_1919(class_332Var, class_332Var.method_51421(), class_269VarMethod_8428, class_266VarMethod_1189);
        class_4587VarMethod_51448.method_22909();
    }

    @Inject(method = {"method_1759"}, at = {@At("TAIL")})
    private void renderHotbarItemBinds(class_332 class_332Var, class_9779 class_9779Var, CallbackInfo callbackInfo) {
        int iCeil;
        int i;
        class_310 class_310VarMethod_1551 = class_310.method_1551();
        class_746 class_746Var = class_310VarMethod_1551.field_1724;
        if (class_746Var != null) {
            FastSwap fastSwap = ModuleRegistry.FAST_SWAP;
            boolean z = fastSwap != null && fastSwap.E().k().booleanValue() && fastSwap.k();
            Cooldowns cooldowns = ModuleRegistry.COOLDOWNS;
            boolean z2 = cooldowns != null && cooldowns.k() && cooldowns.n();
            class_327 class_327Var = class_310VarMethod_1551.field_1772;
            int iMethod_51421 = class_332Var.method_51421();
            int iMethod_51443 = class_332Var.method_51443();
            for (int i2 = 0; i2 < 9; i2++) {
                class_1799 class_1799VarMethod_5438 = class_746Var.method_31548().method_5438(i2);
                if (!class_1799VarMethod_5438.method_7960()) {
                    int key = getKey(class_1799VarMethod_5438, fastSwap);
                    boolean z3 = z2 && hasAnyCooldown(class_1799VarMethod_5438, cooldowns);
                    boolean z4 = (key == -1 || key == 0) ? false : true;
                    if (z3 || z4) {
                        int i3 = ((iMethod_51421 / 2) - 91) + (i2 * 20) + 2;
                        int i4 = (iMethod_51443 - 16) - 3;
                        if (z4 && !z3 && z) {
                            String strA = KeyNameFormatter.a(key);
                            float fMin = Math.min(1.0f, 14.0f / class_327Var.method_1727(strA)) * fastSwap.F().k().floatValue();
                            class_4587 class_4587VarMethod_51448 = class_332Var.method_51448();
                            class_4587VarMethod_51448.method_22903();
                            class_4587VarMethod_51448.method_46416(0.0f, 0.0f, 400.0f);
                            class_4587VarMethod_51448.method_22905(fMin, fMin, 1.0f);
                            class_332Var.method_51433(class_327Var, strA, (int) ((i3 + 2.0f) / fMin), (int) ((i4 + 1.0f) / fMin), 16777215, true);
                            class_4587VarMethod_51448.method_22909();
                        }
                        if (z3) {
                            CooldownInfo.ItemCooldownSnapshot itemCooldownSnapshotA = CooldownInfo.a(class_746Var.method_7357(), class_1799VarMethod_5438.method_7909());
                            if (Cooldowns.a(class_1799VarMethod_5438) && cooldowns.b(class_1799VarMethod_5438.method_7909())) {
                                float fA = cooldowns.a(class_1799VarMethod_5438.method_7909());
                                iCeil = (int) Math.ceil(((double) fA) * 18.5d);
                                i = fA <= 0.33f ? 65280 : fA <= 0.66f ? 16776960 : 16711680;
                            } else {
                                iCeil = (int) Math.ceil(itemCooldownSnapshotA.b());
                                float fC = itemCooldownSnapshotA.c();
                                i = fC <= 0.33f ? 65280 : fC <= 0.66f ? 16776960 : 16711680;
                            }
                            String strValueOf = String.valueOf(iCeil);
                            float fMin2 = Math.min(1.0f, 14.0f / class_327Var.method_1727(strValueOf)) * cooldowns.q().k().floatValue();
                            class_4587 class_4587VarMethod_514482 = class_332Var.method_51448();
                            class_4587VarMethod_514482.method_22903();
                            class_4587VarMethod_514482.method_46416(0.0f, 0.0f, 400.0f);
                            class_4587VarMethod_514482.method_22905(fMin2, fMin2, 1.0f);
                            class_332Var.method_51433(class_327Var, strValueOf, (int) ((i3 + 2.0f) / fMin2), (int) ((i4 + 1.0f) / fMin2), i, true);
                            class_4587VarMethod_514482.method_22909();
                        }
                    }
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
