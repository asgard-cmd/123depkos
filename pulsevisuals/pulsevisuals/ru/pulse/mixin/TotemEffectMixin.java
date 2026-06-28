package ru.pulse.mixin;

import net.minecraft.class_1799;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_329;
import net.minecraft.class_332;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pulse.module.ModuleRegistry;

@Mixin({class_329.class})
public abstract class TotemEffectMixin {

    @Shadow
    @Final
    private class_310 field_2035;

    @Final
    private static class_2960 TOTEM_OF_UNDYING_TEXTURE;

    @Shadow
    private int field_2040;

    @Shadow
    private class_1799 field_2031;

    @Inject(method = {"method_1749"}, at = {@At("HEAD")}, cancellable = true)
    private void onRenderHeldItemTooltip(class_332 class_332Var, CallbackInfo callbackInfo) {
        if (!ModuleRegistry.RENDER_TWEAKS.q() || this.field_2040 <= 0 || this.field_2031.method_7960()) {
            return;
        }
        callbackInfo.cancel();
    }

    @Inject(method = {"method_1748"}, at = {@At("HEAD")})
    private void onTick(CallbackInfo callbackInfo) {
        if (!ModuleRegistry.RENDER_TWEAKS.q() || this.field_2040 <= 0) {
            return;
        }
        this.field_2040 = 0;
    }
}
