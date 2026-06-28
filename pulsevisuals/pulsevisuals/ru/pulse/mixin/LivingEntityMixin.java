package ru.pulse.mixin;

import net.minecraft.class_1291;
import net.minecraft.class_1292;
import net.minecraft.class_1294;
import net.minecraft.class_1309;
import net.minecraft.class_6880;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import pulse.modules.visuals.CustomHand;
import pulse.events.EntityJumpEvent;
import pulse.events.EventBusService;
import pulse.events.PlayerDeathEvent;
import pulse.modules.visuals.RenderTweaks;
import pulse.module.ModuleRegistry;

@Mixin({class_1309.class})
public class LivingEntityMixin {
    @Overwrite
    private int method_6028() {
        class_1309 class_1309Var = (class_1309) this;
        if (class_1292.method_5576(class_1309Var)) {
            return 6 - (1 + class_1292.method_5575(class_1309Var));
        }
        CustomHand customHand = ModuleRegistry.CUSTOM_HAND;
        if (customHand != null && customHand.k()) {
            int iB = customHand.animationSpeed.b();
            return class_1309Var.method_6059(class_1294.field_5901) ? iB + ((1 + class_1309Var.method_6112(class_1294.field_5901).method_5578()) * 2) : iB;
        }
        if (class_1309Var.method_6059(class_1294.field_5901)) {
            return 6 + ((1 + class_1309Var.method_6112(class_1294.field_5901).method_5578()) * 2);
        }
        return 6;
    }

    @Inject(method = {"method_6043"}, at = {@At("HEAD")})
    private void onJump(CallbackInfo callbackInfo) {
        EventBusService.EVENT_BUS.post(new EntityJumpEvent((class_1309) this));
    }

    @Inject(method = {"method_5711"}, at = {@At(value = "INVOKE", target = "Lnet/minecraft/class_1309;method_6002()Lnet/minecraft/class_3414;")})
    public void handleStatus(byte b, CallbackInfo callbackInfo) {
        class_746 class_746Var = (class_1309) this;
        if (class_746Var instanceof class_746) {
            class_746 class_746Var2 = class_746Var;
            EventBusService.EVENT_BUS.post(new PlayerDeathEvent(class_746Var2, class_746Var2.method_23317(), class_746Var2.method_23318(), class_746Var2.method_23321()));
        }
    }

    @Inject(method = {"method_6059"}, at = {@At("HEAD")}, cancellable = true)
    private void onHasStatusEffect(class_6880<class_1291> class_6880Var, CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        RenderTweaks renderTweaks;
        if ((this instanceof class_746) && (renderTweaks = ModuleRegistry.RENDER_TWEAKS) != null && class_6880Var == class_1294.field_5920 && renderTweaks.t()) {
            callbackInfoReturnable.setReturnValue(false);
        }
    }
}
