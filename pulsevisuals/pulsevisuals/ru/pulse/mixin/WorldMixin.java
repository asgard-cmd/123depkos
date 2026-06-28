package ru.pulse.mixin;

import net.minecraft.class_1937;
import net.minecraft.class_2338;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import pulse.modules.visuals.RenderTweaks;
import pulse.module.ModuleRegistry;

@Mixin({class_1937.class})
public class WorldMixin {
    @Inject(method = {"method_8419"}, at = {@At("HEAD")}, cancellable = true)
    private void onIsRaining(CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        RenderTweaks renderTweaks = ModuleRegistry.RENDER_TWEAKS;
        if (renderTweaks == null || !renderTweaks.n()) {
            return;
        }
        callbackInfoReturnable.setReturnValue(false);
    }

    @Inject(method = {"method_8546"}, at = {@At("HEAD")}, cancellable = true)
    private void onIsThundering(CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        RenderTweaks renderTweaks = ModuleRegistry.RENDER_TWEAKS;
        if (renderTweaks == null || !renderTweaks.n()) {
            return;
        }
        callbackInfoReturnable.setReturnValue(false);
    }

    @Inject(method = {"method_8520"}, at = {@At("HEAD")}, cancellable = true)
    private void onHasRain(class_2338 class_2338Var, CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        RenderTweaks renderTweaks = ModuleRegistry.RENDER_TWEAKS;
        if (renderTweaks == null || !renderTweaks.n()) {
            return;
        }
        callbackInfoReturnable.setReturnValue(false);
    }

    @Inject(method = {"method_8430"}, at = {@At("HEAD")}, cancellable = true)
    private void onGetRainGradient(float f, CallbackInfoReturnable<Float> callbackInfoReturnable) {
        RenderTweaks renderTweaks = ModuleRegistry.RENDER_TWEAKS;
        if (renderTweaks == null || !renderTweaks.n()) {
            return;
        }
        callbackInfoReturnable.setReturnValue(Float.valueOf(0.0f));
    }

    @Inject(method = {"method_8478"}, at = {@At("HEAD")}, cancellable = true)
    private void onGetThunderGradient(float f, CallbackInfoReturnable<Float> callbackInfoReturnable) {
        RenderTweaks renderTweaks = ModuleRegistry.RENDER_TWEAKS;
        if (renderTweaks == null || !renderTweaks.n()) {
            return;
        }
        callbackInfoReturnable.setReturnValue(Float.valueOf(0.0f));
    }
}
