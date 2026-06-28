package ru.pulse.mixin;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.util.Objects;
import java.util.stream.Stream;
import meteordevelopment.orbit.EventPriority;
import net.minecraft.class_1309;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1812;
import net.minecraft.class_1921;
import net.minecraft.class_1937;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_3532;
import net.minecraft.class_4587;
import net.minecraft.class_746;
import net.minecraft.class_9848;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pulse.modules.utilities.AutoReissue;
import pulse.inventory.CooldownInfo;
import pulse.modules.utilities.Cooldowns;
import pulse.events.EventBusService;
import pulse.modules.utilities.HealingHelper;
import pulse.modules.utilities.ItemHighlighter;
import pulse.events.ItemOverlayRenderEvent;
import pulse.module.ModuleRegistry;

@Mixin({class_332.class})
public abstract class DrawContextMixin {

    @Shadow
    @Final
    private class_4587 field_44657;

    @Shadow
    @Final
    private class_310 field_44656;

    @Shadow
    public abstract int method_51433(class_327 class_327Var, @Nullable String str, int i, int i2, int i3, boolean z);

    @Shadow
    public abstract void method_51739(class_1921 class_1921Var, int i, int i2, int i3, int i4, int i5);

    @Shadow
    public abstract void method_48196(class_1921 class_1921Var, int i, int i2, int i3, int i4, int i5, int i6);

    @Inject(method = {"method_51425"}, at = {@At(value = "INVOKE", target = "Lnet/minecraft/class_4587;method_22903()V", shift = At.Shift.AFTER)})
    private void renderItemHighlight(class_1309 class_1309Var, class_1937 class_1937Var, class_1799 class_1799Var, int i, int i2, int i3, int i4, CallbackInfo callbackInfo) {
        ItemHighlighter itemHighlighter = ModuleRegistry.ITEM_HIGHLIGHTER;
        if (itemHighlighter != null && itemHighlighter.k() && itemHighlighter.a(class_1799Var)) {
            Color colorA = itemHighlighter.a(class_1799Var.method_7909());
            int rgb = new Color(colorA.getRed(), colorA.getGreen(), colorA.getBlue(), itemHighlighter.n()).getRGB();
            this.field_44657.method_22903();
            this.field_44657.method_46416(0.0f, 0.0f, 100.0f);
            method_51739(class_1921.method_51785(), i, i2, i + 16, i2 + 16, rgb);
            this.field_44657.method_22909();
        }
    }

    @Inject(method = {"method_51432"}, at = {@At("HEAD")}, cancellable = true)
    private void onDrawStackOverlay(class_327 class_327Var, class_1799 class_1799Var, int i, int i2, @Nullable String str, CallbackInfo callbackInfo) {
        AutoReissue autoReissue;
        if (class_1799Var.method_7960()) {
            return;
        }
        this.field_44657.method_22903();
        if (class_1799Var.method_7947() != 1 || str != null) {
            String strValueOf = str == null ? String.valueOf(class_1799Var.method_7947()) : str;
            this.field_44657.method_46416(0.0f, 0.0f, 200.0f);
            method_51433(class_327Var, strValueOf, ((i + 19) - 2) - class_327Var.method_1727(strValueOf), i2 + 6 + 3, -1, true);
        }
        if (class_1799Var.method_31578()) {
            int iMethod_31579 = class_1799Var.method_31579();
            int iMethod_31580 = class_1799Var.method_31580();
            int i3 = i + 2;
            int i4 = i2 + 13;
            method_48196(class_1921.method_51784(), i3, i4, i3 + 13, i4 + 2, EventPriority.HIGHEST, -16777216);
            method_48196(class_1921.method_51784(), i3, i4, i3 + iMethod_31579, i4 + 1, EventPriority.HIGHEST, class_9848.method_61334(iMethod_31580));
        }
        class_746 class_746Var = class_310.method_1551().field_1724;
        class_1792 class_1792VarMethod_7909 = class_1799Var.method_7909();
        float fC = 0.0f;
        if (class_746Var != null) {
            fC = CooldownInfo.a(class_746Var.method_7357(), class_1792VarMethod_7909).c();
        }
        Cooldowns cooldowns = ModuleRegistry.COOLDOWNS;
        boolean zA = Cooldowns.a(class_1799Var);
        if (cooldowns != null && cooldowns.k() && Cooldowns.a(class_1799Var)) {
            float fA = cooldowns.a(class_1799Var.method_7909());
            if (fA > fC) {
                fC = fA;
            }
        }
        if (fC > 0.0f) {
            boolean z = true;
            if (class_1799Var.method_7909() instanceof class_1812) {
                z = zA;
            }
            if (z) {
                RenderSystem.disableDepthTest();
                RenderSystem.enableBlend();
                RenderSystem.defaultBlendFunc();
                int iMethod_15386 = class_3532.method_15386(16.0f * fC);
                int iMethod_15375 = i2 + class_3532.method_15375(16.0f * (1.0f - fC));
                method_48196(class_1921.method_51784(), i, iMethod_15375, i + 16, iMethod_15375 + iMethod_15386, EventPriority.HIGHEST, new Color(255, 255, 255, 127).getRGB());
                RenderSystem.enableDepthTest();
            }
        }
        if (class_1799Var.method_7909() == class_1802.field_8557 && (autoReissue = ModuleRegistry.AUTO_REISSUE) != null && autoReissue.k()) {
            class_310 class_310VarMethod_1551 = class_310.method_1551();
            if (class_310VarMethod_1551.field_1755 != null && class_310VarMethod_1551.field_1724.field_7512 != null) {
                try {
                    class_310VarMethod_1551.field_1755.method_25440().getString();
                } catch (Exception e) {
                }
                if (autoReissue.overlayActive) {
                    long j = autoReissue.timer.a(0L) ? autoReissue.durationMs : 0L;
                    int i5 = 1;
                    while (true) {
                        if (i5 > (autoReissue.durationMs / 1000) + 1) {
                            break;
                        }
                        if (!autoReissue.timer.a(i5 * 1000)) {
                            j = (i5 - 1) * 1000;
                            break;
                        }
                        i5++;
                    }
                    int iMax = Math.max(0, (autoReissue.durationMs - ((int) j)) / 1000);
                    float fMax = Math.max(0.0f, 1.0f - (j / autoReissue.durationMs));
                    if (iMax > 0) {
                        int iMethod_153862 = class_3532.method_15386(16 * fMax);
                        int i6 = i2 + (16 - iMethod_153862);
                        method_48196(class_1921.method_51784(), i, i6, i + 16, i6 + iMethod_153862, EventPriority.HIGHEST, new Color(255, 255, 255, 127).getRGB());
                        String strValueOf2 = String.valueOf(iMax);
                        this.field_44657.method_22903();
                        this.field_44657.method_46416(0.0f, 0.0f, 300.0f);
                        method_51433(class_327Var, strValueOf2, (i + 8) - (class_327Var.method_1727(strValueOf2) / 2), (i2 + 8) - 4, -1, true);
                        this.field_44657.method_22909();
                    }
                }
            }
        }
        HealingHelper healingHelper = ModuleRegistry.HEALING_HELPER;
        if (healingHelper != null && healingHelper.k() && healingHelper.a(class_1799Var)) {
            Stream<class_1792> stream = healingHelper.n().stream();
            Objects.requireNonNull(healingHelper);
            float fMethod_15363 = class_3532.method_15363(healingHelper.a(class_1799Var.method_7909()) / stream.mapToInt(healingHelper::a).max().orElse(1), 0.0f, 1.0f);
            int rgb = new Color((int) (255.0f * (1.0f - fMethod_15363)), (int) (255.0f * fMethod_15363), 0, ((int) (((Math.sin(System.currentTimeMillis() / 100.0d) * 0.5d) + 0.5d) * 100.0d)) + 50).getRGB();
            this.field_44657.method_22903();
            this.field_44657.method_46416(0.0f, 0.0f, 200.0f);
            method_51739(class_1921.method_51785(), i, i2, i + 16, i2 + 16, rgb);
            this.field_44657.method_22909();
        }
        EventBusService.EVENT_BUS.post(new ItemOverlayRenderEvent(class_1799Var, i, i2));
        this.field_44657.method_22909();
        callbackInfo.cancel();
    }
}
