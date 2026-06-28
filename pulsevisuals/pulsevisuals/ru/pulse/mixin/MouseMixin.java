package ru.pulse.mixin;

import net.minecraft.class_310;
import net.minecraft.class_312;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;
import pulse.events.EventBusService;
import pulse.events.KeyInputEvent;
import pulse.events.MouseButtonEvent;
import pulse.events.MouseScrollEvent;

@Mixin({class_312.class})
public class MouseMixin {

    @Shadow
    @Final
    private class_310 field_1779;

    @Inject(method = {"method_1601"}, at = {@At("HEAD")}, cancellable = true)
    private void onMouseButton(long j, int i, int i2, int i3, CallbackInfo callbackInfo) {
        if (j == this.field_1779.method_22683().method_4490()) {
            MouseButtonEvent mouseButtonEvent = new MouseButtonEvent(i, i2, i3, (this.field_1779.field_1729.method_1603() * ((double) this.field_1779.method_22683().method_4486())) / ((double) this.field_1779.method_22683().method_4480()), (this.field_1779.field_1729.method_1604() * ((double) this.field_1779.method_22683().method_4502())) / ((double) this.field_1779.method_22683().method_4507()));
            EventBusService.EVENT_BUS.post(mouseButtonEvent);
            if (mouseButtonEvent.c()) {
                callbackInfo.cancel();
            }
        }
    }

    @Inject(method = {"method_1598"}, at = {@At("HEAD")}, cancellable = true)
    private void onMouseScroll(long j, double d, double d2, CallbackInfo callbackInfo) {
        if (j == this.field_1779.method_22683().method_4490()) {
            MouseScrollEvent mouseScrollEvent = new MouseScrollEvent(d, d2);
            EventBusService.EVENT_BUS.post(mouseScrollEvent);
            if (mouseScrollEvent.c()) {
                callbackInfo.cancel();
            }
        }
    }

    @Inject(method = {"method_1601"}, at = {@At("TAIL")}, locals = LocalCapture.CAPTURE_FAILSOFT)
    private void onMouseButton1(long j, int i, int i2, int i3, CallbackInfo callbackInfo) {
        if (i > 1) {
            EventBusService.EVENT_BUS.post(new KeyInputEvent(1450 + i, 0, i2, i3));
        }
    }
}
