package ru.pulse.mixin;

import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import pulse.events.ClientTickEvent;
import pulse.events.DropItemEvent;
import pulse.events.EventBusService;

@Mixin({class_746.class})
public class ClientPlayerEntityMixin {
    @Inject(method = {"method_5773"}, at = {@At("HEAD")})
    private void onTick(CallbackInfo callbackInfo) {
        EventBusService.EVENT_BUS.post(new ClientTickEvent());
    }

    @Inject(method = {"method_7290"}, at = {@At("HEAD")}, cancellable = true)
    private void onDropSelectedItem(boolean z, CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        DropItemEvent dropItemEvent = new DropItemEvent(((class_746) this).method_31548().field_7545, z);
        EventBusService.EVENT_BUS.post(dropItemEvent);
        if (dropItemEvent.c()) {
            callbackInfoReturnable.setReturnValue(false);
        }
    }
}
