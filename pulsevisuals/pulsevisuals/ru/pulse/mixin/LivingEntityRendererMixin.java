package ru.pulse.mixin;

import net.minecraft.class_10042;
import net.minecraft.class_10055;
import net.minecraft.class_1309;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_5617;
import net.minecraft.class_583;
import net.minecraft.class_640;
import net.minecraft.class_897;
import net.minecraft.class_922;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pulse.events.EventBusService;
import pulse.events.LivingEntityRenderEvent;
import pulse.module.ModuleRegistry;

@Mixin({class_922.class})
public abstract class LivingEntityRendererMixin<T extends class_1309, S extends class_10042, M extends class_583<? super S>> extends class_897<T, S> {

    @Shadow
    protected M field_4737;
    private static class_1309 capturedEntity;

    protected LivingEntityRendererMixin() {
        super((class_5617.class_5618) null);
    }

    @Inject(method = {"method_62355"}, at = {@At("HEAD")})
    private void captureEntity(T t, S s, float f, CallbackInfo callbackInfo) {
        capturedEntity = t;
    }

    @Inject(method = {"method_4054"}, at = {@At(value = "INVOKE", target = "Lnet/minecraft/class_922;method_62483(Lnet/minecraft/class_10042;)Z")})
    private void onRenderEntity(S s, class_4587 class_4587Var, class_4597 class_4597Var, int i, CallbackInfo callbackInfo) {
        EventBusService.EVENT_BUS.post(new LivingEntityRenderEvent(capturedEntity, s, class_4587Var, this.field_4737, class_4597Var));
    }

    @Inject(method = {"method_4054"}, at = {@At("TAIL")})
    private void renderSelfNametag(S s, class_4587 class_4587Var, class_4597 class_4597Var, int i, CallbackInfo callbackInfo) {
        if (s instanceof class_10055) {
            class_10055 class_10055Var = (class_10055) s;
            class_310 class_310VarMethod_1551 = class_310.method_1551();
            if (class_310VarMethod_1551.field_1724 == null || class_10055Var.field_53528 != class_310VarMethod_1551.field_1724.method_5628() || !ModuleRegistry.SELF_NAMETAG.k() || class_310VarMethod_1551.field_1690.method_31044().method_31034() || class_10055Var.field_53332 >= 4096.0d) {
                return;
            }
            class_4587Var.method_22903();
            if (class_10055Var.field_53525 != null) {
                super.method_3926(s, class_10055Var.field_53525, class_4587Var, class_4597Var, i);
                class_4587Var.method_22904(0.0d, 0.25874999165534973d, 0.0d);
            }
            super.method_3926(s, getServerDisplayName(class_310VarMethod_1551, class_10055Var.field_53529), class_4587Var, class_4597Var, i);
            class_4587Var.method_22909();
        }
    }

    private static class_2561 getServerDisplayName(class_310 class_310Var, String str) {
        class_640 class_640VarMethod_2871;
        return (class_310Var.method_1562() == null || class_310Var.field_1724 == null || (class_640VarMethod_2871 = class_310Var.method_1562().method_2871(class_310Var.field_1724.method_5667())) == null || class_640VarMethod_2871.method_2971() == null) ? class_2561.method_43470(str) : class_640VarMethod_2871.method_2971();
    }
}
