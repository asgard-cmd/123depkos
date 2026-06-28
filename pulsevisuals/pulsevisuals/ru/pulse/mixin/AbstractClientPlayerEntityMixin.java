package ru.pulse.mixin;

import net.minecraft.class_2960;
import net.minecraft.class_742;
import net.minecraft.class_8685;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import pulse.cosmetic.CapeResolver;

@Mixin({class_742.class})
public abstract class AbstractClientPlayerEntityMixin {
    @Inject(method = {"method_52814"}, at = {@At("RETURN")}, cancellable = true)
    private void pulse$useCustomCapeTexture(CallbackInfoReturnable<class_8685> callbackInfoReturnable) {
        class_2960 class_2960VarA;
        class_742 class_742Var = (class_742) this;
        if (!CapeResolver.b(class_742Var) || (class_2960VarA = CapeResolver.a(class_742Var)) == null) {
            return;
        }
        class_8685 class_8685Var = (class_8685) callbackInfoReturnable.getReturnValue();
        callbackInfoReturnable.setReturnValue(new class_8685(class_8685Var.comp_1626(), class_8685Var.comp_1911(), class_2960VarA, class_8685Var.comp_1628(), class_8685Var.comp_1629(), class_8685Var.comp_1630()));
    }
}
