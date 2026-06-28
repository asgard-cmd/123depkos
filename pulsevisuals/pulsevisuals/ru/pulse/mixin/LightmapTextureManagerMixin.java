package ru.pulse.mixin;

import net.minecraft.class_765;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import pulse.module.ModuleRegistry;

@Mixin({class_765.class})
public class LightmapTextureManagerMixin {
    @Inject(method = {"method_42597"}, at = {@At("HEAD")}, cancellable = true)
    private void getDarknessFactor(float f, CallbackInfoReturnable<Float> callbackInfoReturnable) {
        if (ModuleRegistry.FULL_BRIGHT.k()) {
            callbackInfoReturnable.setReturnValue(Float.valueOf(0.0f));
        }
    }

    @Inject(method = {"method_23284"}, at = {@At("HEAD")}, cancellable = true)
    private static void onGetBrightness(CallbackInfoReturnable<Float> callbackInfoReturnable) {
        if (ModuleRegistry.FULL_BRIGHT.k()) {
            callbackInfoReturnable.setReturnValue(Float.valueOf(1.0f));
        }
    }

    @Inject(method = {"method_62226"}, at = {@At("HEAD")}, cancellable = true)
    private static void onGetBrightnessAmbient(CallbackInfoReturnable<Float> callbackInfoReturnable) {
        if (ModuleRegistry.FULL_BRIGHT.k()) {
            callbackInfoReturnable.setReturnValue(Float.valueOf(1.0f));
        }
    }
}
