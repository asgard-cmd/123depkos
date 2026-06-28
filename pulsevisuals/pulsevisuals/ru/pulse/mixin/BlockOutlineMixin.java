package ru.pulse.mixin;

import net.minecraft.class_1297;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_761;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pulse.events.BlockOutlineEvent;
import pulse.events.EventBusService;
import pulse.module.ModuleRegistry;

@Mixin({class_761.class})
public class BlockOutlineMixin {
    @Inject(method = {"method_22712"}, at = {@At("HEAD")}, cancellable = true)
    private void onDrawBlockOutline(class_4587 class_4587Var, class_4588 class_4588Var, class_1297 class_1297Var, double d, double d2, double d3, class_2338 class_2338Var, class_2680 class_2680Var, int i, CallbackInfo callbackInfo) {
        if (ModuleRegistry.BLOCK_OVERLAY.k()) {
            BlockOutlineEvent blockOutlineEvent = new BlockOutlineEvent(class_4587Var, class_4588Var, class_1297Var, d, d2, d3, class_2338Var, class_2680Var);
            EventBusService.EVENT_BUS.post(blockOutlineEvent);
            if (blockOutlineEvent.c()) {
                callbackInfo.cancel();
            }
        }
    }
}
