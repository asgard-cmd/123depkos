package ru.pulse.mixin;

import net.minecraft.class_1297;
import net.minecraft.class_3532;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import pulse.modules.utilities.FreeLook;
import pulse.module.ModuleRegistry;

@Mixin({class_1297.class})
public abstract class EntityMixin {

    @Shadow
    private boolean field_5958;

    @Inject(method = {"method_5872"}, at = {@At("HEAD")}, cancellable = true)
    public void changeLookDirection(double d, double d2, CallbackInfo callbackInfo) {
        if (FreeLook.active && (this instanceof class_746)) {
            FreeLook.cameraYaw += (float) (d * 0.15d);
            FreeLook.cameraPitch = class_3532.method_15363(FreeLook.cameraPitch + ((float) (d2 * 0.15d)), -90.0f, 90.0f);
            callbackInfo.cancel();
        }
    }

    @Shadow
    public abstract boolean method_5851();

    @Inject(method = {"method_5851"}, at = {@At("HEAD")}, cancellable = true)
    private void onIsGlowing(CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        if (ModuleRegistry.RENDER_TWEAKS.v()) {
            callbackInfoReturnable.setReturnValue(false);
        }
    }
}
