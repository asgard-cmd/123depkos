package ru.pulse.mixin;

import net.minecraft.class_276;
import net.minecraft.class_310;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pulse.render.CustomHandShaderCapture;

@Mixin({class_276.class})
public class FramebufferMixin {
    @Inject(method = {"method_1235"}, at = {@At("HEAD")}, cancellable = true)
    private void redirectToHandFramebuffer(boolean z, CallbackInfo callbackInfo) {
        class_310 class_310VarMethod_1551;
        class_276 class_276VarMethod_1522;
        class_276 framebuffer;
        if (CustomHandShaderCapture.guiOpen() || !CustomHandShaderCapture.isActive() || (class_310VarMethod_1551 = class_310.method_1551()) == null || (class_276VarMethod_1522 = class_310VarMethod_1551.method_1522()) == null || this != class_276VarMethod_1522 || (framebuffer = CustomHandShaderCapture.getFramebuffer()) == null || framebuffer == class_276VarMethod_1522) {
            return;
        }
        framebuffer.method_1235(z);
        callbackInfo.cancel();
    }
}
