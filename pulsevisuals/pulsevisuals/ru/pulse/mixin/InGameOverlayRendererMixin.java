package ru.pulse.mixin;

import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_4603;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pulse.render.CustomHandShaderCapture;
import pulse.modules.visuals.RenderTweaks;
import pulse.module.ModuleRegistry;

@Mixin({class_4603.class})
public class InGameOverlayRendererMixin {
    @Inject(method = {"method_23070"}, at = {@At("HEAD")}, cancellable = true)
    private static void onRenderFireOverlay(class_4587 class_4587Var, class_4597 class_4597Var, CallbackInfo callbackInfo) {
        if (CustomHandShaderCapture.isActive()) {
            if (class_4597Var instanceof class_4597.class_4598) {
                ((class_4597.class_4598) class_4597Var).method_22993();
            }
            CustomHandShaderCapture.endCapture();
        }
        RenderTweaks renderTweaks = ModuleRegistry.RENDER_TWEAKS;
        if (renderTweaks == null || !renderTweaks.p()) {
            return;
        }
        callbackInfo.cancel();
    }

    @Inject(method = {"method_23069"}, at = {@At("HEAD")}, cancellable = true)
    private static void onRenderUnderwaterOverlay(class_310 class_310Var, class_4587 class_4587Var, class_4597 class_4597Var, CallbackInfo callbackInfo) {
        if (CustomHandShaderCapture.isActive()) {
            if (class_4597Var instanceof class_4597.class_4598) {
                ((class_4597.class_4598) class_4597Var).method_22993();
            }
            CustomHandShaderCapture.endCapture();
        }
        if (ModuleRegistry.NO_FLUID == null || !ModuleRegistry.NO_FLUID.k()) {
            return;
        }
        callbackInfo.cancel();
    }
}
