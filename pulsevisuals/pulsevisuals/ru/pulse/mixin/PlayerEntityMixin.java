package ru.pulse.mixin;

import net.minecraft.class_1297;
import net.minecraft.class_1657;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pulse.events.CriticalHitEvent;
import pulse.events.EventBusService;

@Mixin({class_1657.class})
public class PlayerEntityMixin {
    @Inject(method = {"method_7324"}, at = {@At(value = "INVOKE", target = "Lnet/minecraft/class_1657;method_7277(Lnet/minecraft/class_1297;)V")})
    private void onCriticalHit(class_1297 class_1297Var, CallbackInfo callbackInfo) {
        EventBusService.EVENT_BUS.post(new CriticalHitEvent(class_1297Var));
    }
}
