package ru.pulse.mixin;

import net.minecraft.class_2394;
import net.minecraft.class_2398;
import net.minecraft.class_702;
import net.minecraft.class_703;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import pulse.modules.visuals.RenderTweaks;
import pulse.module.ModuleRegistry;

@Mixin({class_702.class})
public class ParticleManagerMixin {
    @Inject(method = {"method_3056"}, at = {@At("HEAD")}, cancellable = true)
    private void onAddParticle(class_2394 class_2394Var, double d, double d2, double d3, double d4, double d5, double d6, CallbackInfoReturnable<class_703> callbackInfoReturnable) {
        RenderTweaks renderTweaks = ModuleRegistry.RENDER_TWEAKS;
        if (renderTweaks == null || !renderTweaks.u()) {
            return;
        }
        if (class_2394Var.method_10295() == class_2398.field_11247 || class_2394Var.method_10295() == class_2398.field_11238 || class_2394Var.method_10295() == class_2398.field_11241 || class_2394Var.method_10295() == class_2398.field_11243 || class_2394Var.method_10295() == class_2398.field_11210) {
            callbackInfoReturnable.setReturnValue((Object) null);
        }
    }
}
