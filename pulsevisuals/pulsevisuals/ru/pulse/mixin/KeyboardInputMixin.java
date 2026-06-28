package ru.pulse.mixin;

import net.minecraft.class_10185;
import net.minecraft.class_315;
import net.minecraft.class_743;
import net.minecraft.class_744;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pulse.events.EventBusService;
import pulse.events.MovementInputEvent;

@Mixin({class_743.class})
public class KeyboardInputMixin extends class_744 {

    @Shadow
    @Final
    private class_315 field_3902;

    @Inject(method = {"method_3129"}, at = {@At("HEAD")}, cancellable = true)
    private void onTick(CallbackInfo callbackInfo) {
        this.field_54155 = new class_10185(this.field_3902.field_1894.method_1434(), this.field_3902.field_1881.method_1434(), this.field_3902.field_1913.method_1434(), this.field_3902.field_1849.method_1434(), this.field_3902.field_1903.method_1434(), this.field_3902.field_1832.method_1434(), this.field_3902.field_1867.method_1434());
        this.field_3905 = getMovementMultiplier(this.field_54155.comp_3159(), this.field_54155.comp_3160());
        this.field_3907 = getMovementMultiplier(this.field_54155.comp_3161(), this.field_54155.comp_3162());
        MovementInputEvent movementInputEvent = new MovementInputEvent(this.field_3905, this.field_3907, this.field_54155.comp_3163(), this.field_54155.comp_3164(), 0.30000001192092896d);
        EventBusService.EVENT_BUS.post(movementInputEvent);
        if (movementInputEvent.c()) {
            this.field_3905 = 0.0f;
            this.field_3907 = 0.0f;
            this.field_54155 = new class_10185(false, false, false, false, false, false, this.field_54155.comp_3165());
        } else {
            this.field_3905 = movementInputEvent.d();
            this.field_3907 = movementInputEvent.e();
            this.field_54155 = new class_10185(movementInputEvent.d() > 0.0f, movementInputEvent.d() < 0.0f, movementInputEvent.e() > 0.0f, movementInputEvent.e() < 0.0f, movementInputEvent.f(), movementInputEvent.g(), this.field_54155.comp_3165());
        }
        callbackInfo.cancel();
    }

    @Unique
    private static float getMovementMultiplier(boolean z, boolean z2) {
        if (z == z2) {
            return 0.0f;
        }
        return z ? 1.0f : -1.0f;
    }
}
