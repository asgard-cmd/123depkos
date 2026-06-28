package ru.pulse.mixin;

import net.minecraft.class_332;
import net.minecraft.class_337;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pulse.modules.visuals.RenderTweaks;
import pulse.module.ModuleRegistry;

@Mixin({class_337.class})
public class BossBarHudMixin {
    @Inject(method = {"method_1796"}, at = {@At("HEAD")}, cancellable = true)
    private void onRender(class_332 class_332Var, CallbackInfo callbackInfo) {
        RenderTweaks renderTweaks = ModuleRegistry.RENDER_TWEAKS;
        if (renderTweaks == null || !renderTweaks.s()) {
            return;
        }
        callbackInfo.cancel();
    }
}
