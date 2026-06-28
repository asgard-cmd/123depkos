package ru.pulse.mixin;

import net.minecraft.class_243;
import net.minecraft.class_638;
import net.minecraft.class_9848;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import pulse.modules.visuals.RenderTweaks;
import pulse.modules.visuals.TimeChanger;
import pulse.modules.visuals.WorldCustomizer;
import pulse.module.ModuleRegistry;

@Mixin({class_638.class})
public abstract class ClientWorldMixin {
    @Inject(method = {"method_23777"}, at = {@At("HEAD")}, cancellable = true)
    private void onGetSkyColor(class_243 class_243Var, float f, CallbackInfoReturnable<Integer> callbackInfoReturnable) {
        WorldCustomizer worldCustomizer = ModuleRegistry.WORLD_CUSTOMIZER;
        if (worldCustomizer != null && worldCustomizer.r()) {
            callbackInfoReturnable.setReturnValue(Integer.valueOf(worldCustomizer.t()));
            return;
        }
        RenderTweaks renderTweaks = ModuleRegistry.RENDER_TWEAKS;
        if (renderTweaks == null || !renderTweaks.n()) {
            return;
        }
        float fMax = Math.max(0.0f, Math.min(1.0f, (float) ((1.0d - (Math.cos((((double) ((class_638) this).method_30274(f)) * 3.141592653589793d) * 2.0d) * 2.0d)) + 0.5d)));
        callbackInfoReturnable.setReturnValue(Integer.valueOf(class_9848.method_61318(1.0f, 0.7529412f * fMax, 0.84705883f * fMax, 1.0f * fMax)));
    }

    @Inject(method = {"method_23785"}, at = {@At("HEAD")}, cancellable = true)
    private void onGetCloudsColor(float f, CallbackInfoReturnable<Integer> callbackInfoReturnable) {
        if (ModuleRegistry.RENDER_TWEAKS.n()) {
            float fMax = (Math.max(0.0f, Math.min(1.0f, (float) ((Math.cos(((double) ((class_638) this).method_30274(f)) * 3.141592653589793d * 2.0d) * 2.0d) + 0.5d))) * 0.9f) + 0.1f;
            callbackInfoReturnable.setReturnValue(Integer.valueOf(class_9848.method_61318(1.0f, fMax, fMax, (fMax * 0.85f) + 0.15f)));
        }
    }

    @Inject(method = {"method_23789"}, at = {@At("HEAD")}, cancellable = true)
    private void onGetLightningTicks(CallbackInfoReturnable<Integer> callbackInfoReturnable) {
        if (ModuleRegistry.RENDER_TWEAKS.n()) {
            callbackInfoReturnable.setReturnValue(0);
        }
    }

    @Inject(method = {"method_23783"}, at = {@At("HEAD")}, cancellable = true)
    private void onGetSkyBrightness(float f, CallbackInfoReturnable<Float> callbackInfoReturnable) {
        TimeChanger timeChanger = ModuleRegistry.TIME_CHANGER;
        if (timeChanger == null || !timeChanger.k()) {
            return;
        }
        callbackInfoReturnable.setReturnValue(Float.valueOf(((1.0f - Math.max(0.0f, Math.min(1.0f, 1.0f - ((float) ((Math.cos((((double) ((class_638) this).method_8597().method_28528(timeChanger.n())) * 3.141592653589793d) * 2.0d) * 2.0d) + 0.2d))))) * 0.8f) + 0.2f));
    }

    @Inject(method = {"method_23787"}, at = {@At("HEAD")}, cancellable = true)
    private void onGetStarBrightness(float f, CallbackInfoReturnable<Float> callbackInfoReturnable) {
        TimeChanger timeChanger = ModuleRegistry.TIME_CHANGER;
        if (timeChanger == null || !timeChanger.k()) {
            return;
        }
        float fMax = Math.max(0.0f, Math.min(1.0f, 1.0f - ((float) ((Math.cos((((double) ((class_638) this).method_8597().method_28528(timeChanger.n())) * 3.141592653589793d) * 2.0d) * 2.0d) + 0.25d))));
        callbackInfoReturnable.setReturnValue(Float.valueOf(fMax * fMax * 0.5f));
    }
}
