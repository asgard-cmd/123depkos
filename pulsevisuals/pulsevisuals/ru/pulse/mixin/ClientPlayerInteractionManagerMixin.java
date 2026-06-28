package ru.pulse.mixin;

import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1657;
import net.minecraft.class_1713;
import net.minecraft.class_636;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import pulse.events.DropItemEvent;
import pulse.events.EventBusService;
import pulse.events.ItemUseEvent;

@Mixin({class_636.class})
public class ClientPlayerInteractionManagerMixin {
    @Inject(method = {"method_2919"}, at = {@At("HEAD")}, cancellable = true)
    private void onRightClick(class_1657 class_1657Var, class_1268 class_1268Var, CallbackInfoReturnable<class_1269> callbackInfoReturnable) {
        ItemUseEvent itemUseEvent = new ItemUseEvent(class_1657Var, class_1657Var.method_37908(), class_1268Var);
        EventBusService.EVENT_BUS.post(itemUseEvent);
        if (itemUseEvent.c()) {
            callbackInfoReturnable.setReturnValue(class_1269.field_5814);
        }
    }

    @Inject(method = {"method_2906"}, at = {@At("HEAD")}, cancellable = true)
    private void onClickSlot(int i, int i2, int i3, class_1713 class_1713Var, class_1657 class_1657Var, CallbackInfo callbackInfo) {
        if (class_1713Var == class_1713.field_7795) {
            int i4 = i2;
            if (i2 >= 0 && i2 < 9) {
                i4 = i2 + 27;
            } else if (i2 >= 36 && i2 < 45) {
                i4 = i2 - 36;
            } else if (i2 == 45) {
                i4 = 40;
            }
            DropItemEvent dropItemEvent = new DropItemEvent(i4, i3 == 1);
            EventBusService.EVENT_BUS.post(dropItemEvent);
            if (dropItemEvent.c()) {
                callbackInfo.cancel();
            }
        }
    }
}
