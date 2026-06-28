package ru.pulse.mixin;

import net.minecraft.class_10055;
import net.minecraft.class_1007;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_5617;
import net.minecraft.class_640;
import net.minecraft.class_742;
import net.minecraft.class_897;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pulse.module.ModuleRegistry;

@Mixin({class_1007.class})
public abstract class PlayerEntityRendererMixin extends class_897<class_742, class_10055> {
    protected PlayerEntityRendererMixin() {
        super((class_5617.class_5618) null);
    }

    @Inject(method = {"method_4213"}, at = {@At("HEAD")})
    private void onRenderLabel(class_10055 class_10055Var, class_2561 class_2561Var, class_4587 class_4587Var, class_4597 class_4597Var, int i, CallbackInfo callbackInfo) {
        class_640 class_640VarMethod_2871;
        class_310 class_310VarMethod_1551 = class_310.method_1551();
        if (class_310VarMethod_1551.field_1724 == null || class_10055Var.field_53528 != class_310VarMethod_1551.field_1724.method_5628() || !ModuleRegistry.SELF_NAMETAG.k() || class_310VarMethod_1551.field_1690.method_31044().method_31034() || class_10055Var.field_53332 >= 4096.0d) {
            return;
        }
        class_4587Var.method_22903();
        if (class_10055Var.field_53525 != null) {
            super.method_3926(class_10055Var, class_10055Var.field_53525, class_4587Var, class_4597Var, i);
            class_4587Var.method_22904(0.0d, 0.25874999165534973d, 0.0d);
        }
        class_2561 class_2561VarMethod_43470 = (class_310VarMethod_1551.method_1562() == null || (class_640VarMethod_2871 = class_310VarMethod_1551.method_1562().method_2871(class_310VarMethod_1551.field_1724.method_5667())) == null || class_640VarMethod_2871.method_2971() == null) ? class_2561.method_43470(class_10055Var.field_53529) : class_640VarMethod_2871.method_2971();
        super.method_3926(class_10055Var, class_2561VarMethod_43470, class_4587Var, class_4597Var, i);
        class_4587Var.method_22909();
    }
}
