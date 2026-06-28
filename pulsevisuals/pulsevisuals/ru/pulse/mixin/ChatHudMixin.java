package ru.pulse.mixin;

import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.class_303;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_338;
import net.minecraft.class_5481;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pulse.animation.ChatMessageSlideAnimation;
import pulse.module.ModuleRegistry;

@Mixin({class_338.class})
public abstract class ChatHudMixin {

    @Shadow
    @Final
    private class_310 field_2062;

    @Shadow
    @Final
    private List<class_303.class_7590> field_2064;

    @Shadow
    private int field_2066;

    @Unique
    private Map<class_303.class_7590, ChatMessageSlideAnimation> messageAnimators;

    @Unique
    private int currentRenderIndex;

    @Shadow
    public abstract int method_1811();

    @Unique
    private Map<class_303.class_7590, ChatMessageSlideAnimation> getAnimators() {
        if (this.messageAnimators == null) {
            this.messageAnimators = new IdentityHashMap();
        }
        return this.messageAnimators;
    }

    @Unique
    private boolean isChatAnimationEnabled() {
        return ModuleRegistry.ANIMATIONS != null && ModuleRegistry.ANIMATIONS.k() && ModuleRegistry.ANIMATIONS.e.a();
    }

    @Inject(method = {"method_1805"}, at = {@At("HEAD")})
    private void onRenderHead(class_332 class_332Var, int i, int i2, int i3, boolean z, CallbackInfo callbackInfo) {
        if (isChatAnimationEnabled()) {
            Map<class_303.class_7590, ChatMessageSlideAnimation> animators = getAnimators();
            animators.values().forEach((v0) -> {
                v0.a();
            });
            animators.entrySet().removeIf(entry -> {
                return ((ChatMessageSlideAnimation) entry.getValue()).d();
            });
            this.currentRenderIndex = 0;
        }
    }

    @Redirect(method = {"method_1805"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/class_332;method_35720(Lnet/minecraft/class_327;Lnet/minecraft/class_5481;III)I"))
    private int redirectDrawTextWithShadow(class_332 class_332Var, class_327 class_327Var, class_5481 class_5481Var, int i, int i2, int i3) {
        float fB = 0.0f;
        if (isChatAnimationEnabled()) {
            int i4 = this.currentRenderIndex + this.field_2066;
            if (i4 >= 0 && i4 < this.field_2064.size()) {
                ChatMessageSlideAnimation chatMessageSlideAnimation = getAnimators().get(this.field_2064.get(i4));
                if (chatMessageSlideAnimation != null) {
                    fB = chatMessageSlideAnimation.b();
                }
            }
            this.currentRenderIndex++;
        }
        return class_332Var.method_35720(class_327Var, class_5481Var, i + ((int) fB), i2, i3);
    }

    @Inject(method = {"method_44811"}, at = {@At("TAIL")})
    private void onAddMessage(CallbackInfo callbackInfo) {
        if (!isChatAnimationEnabled() || this.field_2064.isEmpty()) {
            return;
        }
        int iMethod_1811 = method_1811();
        long jFloatValue = (long) ModuleRegistry.ANIMATIONS.f.k().floatValue();
        class_303.class_7590 class_7590Var = this.field_2064.get(0);
        Map<class_303.class_7590, ChatMessageSlideAnimation> animators = getAnimators();
        if (animators.containsKey(class_7590Var)) {
            return;
        }
        animators.put(class_7590Var, new ChatMessageSlideAnimation(-iMethod_1811, 0.0f, jFloatValue));
    }

    @Inject(method = {"method_1808"}, at = {@At("HEAD")})
    private void onClear(boolean z, CallbackInfo callbackInfo) {
        if (this.messageAnimators != null) {
            this.messageAnimators.clear();
        }
    }
}
