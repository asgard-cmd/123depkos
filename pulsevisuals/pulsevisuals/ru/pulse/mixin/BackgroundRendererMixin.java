package ru.pulse.mixin;

import net.minecraft.class_4184;
import net.minecraft.class_5636;
import net.minecraft.class_638;
import net.minecraft.class_6854;
import net.minecraft.class_758;
import net.minecraft.class_9958;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import pulse.module.ModuleRegistry;

@Mixin({class_758.class})
public class BackgroundRendererMixin {
    @Inject(method = {"method_62185"}, at = {@At("RETURN")}, cancellable = true)
    private static void customizeFogColor(class_4184 class_4184Var, float f, class_638 class_638Var, int i, float f2, CallbackInfoReturnable<Vector4f> callbackInfoReturnable) {
        if (ModuleRegistry.WORLD_CUSTOMIZER.n()) {
            int iS = ModuleRegistry.WORLD_CUSTOMIZER.s();
            callbackInfoReturnable.setReturnValue(new Vector4f(((iS >> 16) & 255) / 255.0f, ((iS >> 8) & 255) / 255.0f, (iS & 255) / 255.0f, 1.0f));
        }
    }

    @Inject(method = {"method_3211"}, at = {@At("HEAD")}, cancellable = true)
    private static void onApplyFog(class_4184 class_4184Var, class_758.class_4596 class_4596Var, Vector4f vector4f, float f, boolean z, float f2, CallbackInfoReturnable<class_9958> callbackInfoReturnable) {
        class_5636 class_5636VarMethod_19334;
        if (ModuleRegistry.NO_FLUID.k() && ((class_5636VarMethod_19334 = class_4184Var.method_19334()) == class_5636.field_27886 || class_5636VarMethod_19334 == class_5636.field_27885)) {
            callbackInfoReturnable.setReturnValue(class_9958.field_53065);
        }
        if (ModuleRegistry.WORLD_CUSTOMIZER.o()) {
            callbackInfoReturnable.setReturnValue(new class_9958(ModuleRegistry.WORLD_CUSTOMIZER.p(), ModuleRegistry.WORLD_CUSTOMIZER.q(), class_6854.field_36350, vector4f.x, vector4f.y, vector4f.z, vector4f.w));
        }
    }
}
