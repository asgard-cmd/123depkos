package ru.pulse.mixin;

import meteordevelopment.orbit.EventPriority;
import net.minecraft.class_310;
import net.minecraft.class_434;
import net.minecraft.class_542;
import net.minecraft.class_638;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import pulse.events.AttackEntityEvent;
import pulse.events.EventBusService;
import pulse.render.RenderFrameTimer;
import pulse.events.WorldChangeEvent;
import pulse.client.MinecraftContext;
import ru.pulse.Pulse;

@Mixin({class_310.class})
public class MinecraftClientMixin implements MinecraftContext {
    @Inject(method = {"method_1481"}, at = {@At("RETURN")})
    private void onWorldChange(class_638 class_638Var, class_434.class_9678 class_9678Var, CallbackInfo callbackInfo) {
        EventBusService.EVENT_BUS.post(new WorldChangeEvent());
    }

    @Inject(method = {"<init>"}, at = {@At(value = "INVOKE", target = "Lnet/minecraft/class_863;<init>(Lnet/minecraft/class_310;)V")})
    public void init(class_542 class_542Var, CallbackInfo callbackInfo) {
        Pulse.getInstance().init();
    }

    @Inject(method = {"method_1523"}, at = {@At(value = "FIELD", target = "Lnet/minecraft/class_310;field_1735:I", opcode = 181, ordinal = EventPriority.MEDIUM)})
    private void render(boolean z, CallbackInfo callbackInfo) {
        try {
            Class.forName("ru.pulse.Pulse").getMethod("runtimeBrandingTick", new Class[0]).invoke(null, new Object[0]);
        } catch (Throwable th) {
        }
        RenderFrameTimer.b();
    }

    @Inject(method = {"method_29043"}, at = {@At("HEAD")}, cancellable = true)
    public void allowsMultiplayer(CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        callbackInfoReturnable.setReturnValue(true);
    }

    @Inject(method = {"method_33884"}, at = {@At("HEAD")}, cancellable = true)
    public void allowsChat(CallbackInfoReturnable<class_310.class_5859> callbackInfoReturnable) {
        callbackInfoReturnable.setReturnValue(class_310.class_5859.field_28940);
    }

    @Inject(method = {"method_35706"}, at = {@At("HEAD")}, cancellable = true)
    public void allowsRealms(CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        callbackInfoReturnable.setReturnValue(false);
    }

    @Inject(method = {"method_1536"}, at = {@At(value = "INVOKE", target = "Lnet/minecraft/class_636;method_2918(Lnet/minecraft/class_1657;Lnet/minecraft/class_1297;)V")})
    private void onAttack(CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        if (c.field_1692 != null) {
            EventBusService.EVENT_BUS.post(new AttackEntityEvent(c.field_1692));
        }
    }
}
