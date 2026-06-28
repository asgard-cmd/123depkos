package ru.pulse.mixin;

import meteordevelopment.orbit.EventPriority;
import net.minecraft.class_1297;
import net.minecraft.class_1922;
import net.minecraft.class_310;
import net.minecraft.class_4184;
import net.minecraft.class_5498;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pulse.modules.visuals.Animations;
import pulse.modules.utilities.FreeLook;
import pulse.animation.PerspectiveDistanceAnimation;
import pulse.module.ModuleRegistry;

@Mixin({class_4184.class})
public abstract class CameraMixin {
    @Shadow
    protected abstract void method_19325(float f, float f2);

    @Inject(method = {"method_19321"}, at = {@At(value = "INVOKE", target = "Lnet/minecraft/class_4184;method_19325(FF)V", ordinal = EventPriority.MEDIUM, shift = At.Shift.AFTER)})
    public void onUpdate(class_1922 class_1922Var, class_1297 class_1297Var, boolean z, boolean z2, float f, CallbackInfo callbackInfo) {
        if (FreeLook.active && (class_1297Var instanceof class_746)) {
            method_19325(FreeLook.cameraYaw, FreeLook.cameraPitch);
        }
    }

    @Unique
    private boolean isPerspectiveAnimationEnabled() {
        return ModuleRegistry.ANIMATIONS != null && ModuleRegistry.ANIMATIONS.k() && ModuleRegistry.ANIMATIONS.i.a();
    }

    @Inject(method = {"method_19321"}, at = {@At("HEAD")})
    private void onUpdateHead(class_1922 class_1922Var, class_1297 class_1297Var, boolean z, boolean z2, float f, CallbackInfo callbackInfo) {
        if (isPerspectiveAnimationEnabled()) {
            PerspectiveDistanceAnimation perspectiveDistanceAnimationQ = Animations.q();
            perspectiveDistanceAnimationQ.a(z, (long) (ModuleRegistry.ANIMATIONS.j.k().floatValue() * 1.5f));
            perspectiveDistanceAnimationQ.a();
        }
    }

    @ModifyArg(method = {"method_19321"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/class_4184;method_19318(F)F"), index = EventPriority.MEDIUM)
    private float modifyCameraDistance(float f) {
        return (!isPerspectiveAnimationEnabled() || class_310.method_1551().field_1690.method_31044() == class_5498.field_26664) ? f : Animations.q().b();
    }
}
