package ru.pulse.mixin;

import java.awt.Color;
import net.minecraft.class_10042;
import net.minecraft.class_1921;
import net.minecraft.class_2960;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import net.minecraft.class_583;
import net.minecraft.class_922;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pulse.util.ColorUtils;
import pulse.config.ConfigState;
import pulse.modules.visuals.HitColor;
import pulse.module.ModuleRegistry;
import ru.pulse.Pulse;

@Mixin({class_922.class})
public abstract class FinalLivingEntityRendererMixin<S extends class_10042, M extends class_583<? super S>> {

    @Shadow
    protected M field_4737;

    @Unique
    private static class_4597 currentVertexConsumers;

    @Unique
    private static boolean currentStateHurt = false;

    @Unique
    private static final class_2960 HIT_COLOR_TEXTURE = class_2960.method_60655(Pulse.CLIENT_NAME, "textures/misc/white.png");

    @Inject(method = {"method_4054"}, at = {@At("HEAD")})
    private void captureState(S s, class_4587 class_4587Var, class_4597 class_4597Var, int i, CallbackInfo callbackInfo) {
        currentStateHurt = ((class_10042) s).field_53460;
        currentVertexConsumers = class_4597Var;
    }

    @Inject(method = {"method_4054"}, at = {@At("RETURN")})
    private void clearState(S s, class_4587 class_4587Var, class_4597 class_4597Var, int i, CallbackInfo callbackInfo) {
        currentStateHurt = false;
        currentVertexConsumers = null;
    }

    @ModifyArg(method = {"method_4054"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/class_583;method_62100(Lnet/minecraft/class_4587;Lnet/minecraft/class_4588;III)V"), index = ConfigState.a)
    private class_4588 modifyVertexConsumer(class_4588 class_4588Var) {
        HitColor hitColor = ModuleRegistry.HIT_COLOR;
        return (hitColor == null || !hitColor.o() || !currentStateHurt || currentVertexConsumers == null) ? class_4588Var : currentVertexConsumers.getBuffer(class_1921.method_23580(HIT_COLOR_TEXTURE));
    }

    @ModifyArg(method = {"method_4054"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/class_583;method_62100(Lnet/minecraft/class_4587;Lnet/minecraft/class_4588;III)V"), index = 4)
    private int modifyColor(int i) {
        HitColor hitColor = ModuleRegistry.HIT_COLOR;
        if (hitColor == null || !hitColor.o() || !currentStateHurt) {
            return i;
        }
        Color colorN = hitColor.n();
        return ColorUtils.a(colorN.getRed(), colorN.getGreen(), colorN.getBlue(), 255);
    }
}
