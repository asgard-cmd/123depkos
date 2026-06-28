package ru.pulse.mixin;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.util.Objects;
import java.util.stream.Stream;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_293;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_3532;
import net.minecraft.class_746;
import net.minecraft.class_918;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import pulse.modules.utilities.AutoReissue;
import pulse.inventory.CooldownInfo;
import pulse.modules.utilities.Cooldowns;
import pulse.events.EventBusService;
import pulse.modules.utilities.HealingHelper;
import pulse.modules.utilities.ItemHighlighter;
import pulse.events.ItemOverlayRenderEvent;
import pulse.module.ModuleRegistry;

@Mixin({class_918.class})
public abstract class ItemRendererMixin {
    public void renderGuiItemOverlay(class_332 class_332Var, class_327 class_327Var, class_1799 class_1799Var, int i, int i2) {
        renderGuiItemOverlay(class_332Var, class_327Var, class_1799Var, i, i2, null);
    }

    public void renderGuiItemOverlay(class_332 class_332Var, class_327 class_327Var, class_1799 class_1799Var, int i, int i2, @Nullable String str) {
        AutoReissue autoReissue;
        if (class_1799Var.method_7960()) {
            return;
        }
        class_1792 class_1792VarMethod_7909 = class_1799Var.method_7909();
        ItemHighlighter itemHighlighter = ModuleRegistry.ITEM_HIGHLIGHTER;
        if (itemHighlighter != null && itemHighlighter.k() && itemHighlighter.a(class_1799Var)) {
            Color colorB = itemHighlighter.b(class_1799Var);
            RenderSystem.disableDepthTest();
            RenderSystem.enableBlend();
            RenderSystem.defaultBlendFunc();
            renderGuiQuad(class_289.method_1348().method_60827(class_293.class_5596.field_27382, class_290.field_1576), i, i2, 16, 16, colorB.getRed(), colorB.getGreen(), colorB.getBlue(), itemHighlighter.n());
            RenderSystem.enableDepthTest();
        }
        if (class_1799Var.method_7947() != 1 || str != null) {
            String strValueOf = str == null ? String.valueOf(class_1799Var.method_7947()) : str;
            class_332Var.method_51433(class_327Var, strValueOf, ((i + 19) - 2) - class_327Var.method_1727(strValueOf), i2 + 6 + 3, 16777215, true);
        }
        if (class_1799Var.method_7986()) {
            RenderSystem.disableDepthTest();
            RenderSystem.enableBlend();
            RenderSystem.defaultBlendFunc();
            class_287 class_287VarMethod_60827 = class_289.method_1348().method_60827(class_293.class_5596.field_27382, class_290.field_1576);
            float fMethod_7919 = class_1799Var.method_7919();
            float fMethod_7936 = class_1799Var.method_7936();
            int iRound = Math.round(13.0f - ((fMethod_7919 * 13.0f) / fMethod_7936));
            int iMethod_15369 = class_3532.method_15369(Math.max(0.0f, (fMethod_7936 - fMethod_7919) / fMethod_7936) / 3.0f, 1.0f, 1.0f);
            renderGuiQuad(class_287VarMethod_60827, i + 2, i2 + 13, 13, 2, 0, 0, 0, 255);
            renderGuiQuad(class_287VarMethod_60827, i + 2, i2 + 13, iRound, 1, (iMethod_15369 >> 16) & 255, (iMethod_15369 >> 8) & 255, iMethod_15369 & 255, 255);
            RenderSystem.enableDepthTest();
        }
        class_746 class_746Var = class_310.method_1551().field_1724;
        float fC = 0.0f;
        if (class_746Var != null) {
            fC = CooldownInfo.a(class_746Var.method_7357(), class_1792VarMethod_7909).c();
        }
        Cooldowns cooldowns = ModuleRegistry.COOLDOWNS;
        if (cooldowns != null && cooldowns.k()) {
            float fA = cooldowns.a(class_1792VarMethod_7909);
            if (fA > fC) {
                fC = fA;
            }
        }
        if (fC > 0.0f) {
            RenderSystem.disableDepthTest();
            RenderSystem.enableBlend();
            RenderSystem.defaultBlendFunc();
            renderGuiQuad(class_289.method_1348().method_60827(class_293.class_5596.field_27382, class_290.field_1576), i, i2 + class_3532.method_15375(16.0f * (1.0f - fC)), 16, class_3532.method_15386(16.0f * fC), 255, 255, 255, 127);
            RenderSystem.enableDepthTest();
        }
        HealingHelper healingHelper = ModuleRegistry.HEALING_HELPER;
        if (healingHelper != null && healingHelper.k() && healingHelper.a(class_1799Var)) {
            Stream<class_1792> stream = healingHelper.n().stream();
            Objects.requireNonNull(healingHelper);
            int[] colorByPriority = getColorByPriority(healingHelper.a(class_1792VarMethod_7909), stream.mapToInt(healingHelper::a).max().orElse(1));
            RenderSystem.disableDepthTest();
            RenderSystem.enableBlend();
            RenderSystem.defaultBlendFunc();
            renderGuiQuad(class_289.method_1348().method_60827(class_293.class_5596.field_27382, class_290.field_1576), i, i2, 16, 16, colorByPriority[0], colorByPriority[1], colorByPriority[2], ((int) (((Math.sin(System.currentTimeMillis() / 100.0d) * 0.5d) + 0.5d) * 100.0d)) + 50);
            RenderSystem.enableDepthTest();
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
                    int i3 = 1;
                    while (true) {
                        if (i3 > (autoReissue.durationMs / 1000) + 1) {
                            break;
                        }
                        if (!autoReissue.timer.a(i3 * 1000)) {
                            j = (i3 - 1) * 1000;
                            break;
                        }
                        i3++;
                    }
                    int iMax = Math.max(0, (autoReissue.durationMs - ((int) j)) / 1000);
                    float fMax = Math.max(0.0f, 1.0f - (j / autoReissue.durationMs));
                    if (iMax > 0) {
                        RenderSystem.disableDepthTest();
                        RenderSystem.enableBlend();
                        RenderSystem.defaultBlendFunc();
                        class_287 class_287VarMethod_608272 = class_289.method_1348().method_60827(class_293.class_5596.field_27382, class_290.field_1576);
                        int iMethod_15386 = class_3532.method_15386(16 * fMax);
                        renderGuiQuad(class_287VarMethod_608272, i, i2 + (16 - iMethod_15386), 16, iMethod_15386, 255, 255, 255, 127);
                        RenderSystem.enableDepthTest();
                        class_332Var.method_51433(class_327Var, String.valueOf(iMax), (int) ((i + 8) - (class_327Var.method_1727(r0) / 2.0f)), (int) ((i2 + 8) - 4.5f), 16777215, true);
                    }
                }
            }
        }
        EventBusService.EVENT_BUS.post(new ItemOverlayRenderEvent(class_1799Var, i, i2));
    }

    private void renderGuiQuad(class_287 class_287Var, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        class_287Var.method_22912(i + 0, i2 + 0, 0.0f).method_1336(i5, i6, i7, i8);
        class_287Var.method_22912(i + 0, i2 + i4, 0.0f).method_1336(i5, i6, i7, i8);
        class_287Var.method_22912(i + i3, i2 + i4, 0.0f).method_1336(i5, i6, i7, i8);
        class_287Var.method_22912(i + i3, i2 + 0, 0.0f).method_1336(i5, i6, i7, i8);
        class_286.method_43433(class_287Var.method_60800());
    }

    private int[] getColorByPriority(int i, int i2) {
        float f = i / i2;
        return new int[]{(int) (255.0f * (1.0f - f)), (int) (255.0f * f), 0};
    }
}
