package ru.pulse.mixin;

import net.minecraft.class_10034;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_970;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pulse.render.ArmorRenderState;

@Mixin({class_970.class})
public class ArmorFeatureRendererMixin {
    @Inject(method = {"method_17157"}, at = {@At("HEAD")})
    private void captureState(class_4587 class_4587Var, class_4597 class_4597Var, int i, class_10034 class_10034Var, float f, float f2, CallbackInfo callbackInfo) {
        ArmorRenderState.a(class_10034Var.field_53460);
    }

    @Inject(method = {"method_17157"}, at = {@At("RETURN")})
    private void clearState(class_4587 class_4587Var, class_4597 class_4597Var, int i, class_10034 class_10034Var, float f, float f2, CallbackInfo callbackInfo) {
        ArmorRenderState.b();
    }
}
