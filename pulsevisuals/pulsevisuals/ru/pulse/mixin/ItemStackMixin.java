package ru.pulse.mixin;

import net.minecraft.class_1309;
import net.minecraft.class_1799;
import net.minecraft.class_1937;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import pulse.events.EventBusService;
import pulse.events.ItemUseFinishEvent;

@Mixin({class_1799.class})
public class ItemStackMixin {
    @Inject(method = {"method_7910"}, at = {@At("HEAD")})
    private void onItemUseFinish(class_1937 class_1937Var, class_1309 class_1309Var, CallbackInfoReturnable<class_1799> callbackInfoReturnable) {
        ItemUseFinishEvent itemUseFinishEvent = new ItemUseFinishEvent((class_1799) this, class_1937Var, class_1309Var);
        EventBusService.EVENT_BUS.post(itemUseFinishEvent);
        if (itemUseFinishEvent.c()) {
            callbackInfoReturnable.cancel();
        }
    }
}
