package pulse.render;

import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.class_10142;
import net.minecraft.class_276;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_293;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_6367;
import org.lwjgl.opengl.GL14;

public class FramebufferCapture {
    private static final class_310 a = class_310.method_1551();
    private static class_276 b = null;
    private static int c = 0;
    private static int d = 0;
    private static boolean e = false;
    private static float f = 0.0f;
    private static float g = 0.0f;
    private static float h = 0.0f;
    private static float i = 0.0f;

    public static void begin(float f2, float f3, float f4, float f5) {
        if (e) {
            return;
        }
        int iMethod_4489 = a.method_22683().method_4489();
        int iMethod_4506 = a.method_22683().method_4506();
        if (b == null || c != iMethod_4489 || d != iMethod_4506) {
            if (b != null) {
                b.method_1238();
            }
            b = new class_6367(iMethod_4489, iMethod_4506, true);
            b.method_1236(0.0f, 0.0f, 0.0f, 0.0f);
            c = iMethod_4489;
            d = iMethod_4506;
        }
        f = f2;
        g = f3;
        h = f4;
        i = f5;
        b.method_1230();
        b.method_1235(true);
        e = true;
    }

    public static void end(Renderer2D renderer2D, float f2, class_4587 class_4587Var) {
        if (e) {
            e = false;
            a.method_1522().method_1235(true);
            if (f2 > 0.001f) {
                drawCaptured(f2);
            }
        }
    }

    public static boolean isCapturing() {
        return e;
    }

    public static void applyBlendState() {
        if (e) {
            GL14.glBlendFuncSeparate(770, 771, 1, 771);
        } else {
            RenderSystem.defaultBlendFunc();
        }
    }

    private static void drawCaptured(float f2) {
        if (b != null) {
            RenderSystem.enableBlend();
            RenderSystem.blendFuncSeparate(GlStateManager.class_4535.ONE, GlStateManager.class_4534.ONE_MINUS_SRC_ALPHA, GlStateManager.class_4535.ONE, GlStateManager.class_4534.ONE_MINUS_SRC_ALPHA);
            GlStateManager._bindTexture(b.method_30277());
            RenderSystem.setShaderTexture(0, b.method_30277());
            RenderSystem.setShader(class_10142.field_53880);
            RenderSystem.setShaderColor(1.0f, 1.0f, 1.0f, 1.0f);
            float fD = ScreenScale.d();
            float fMethod_4489 = a.method_22683().method_4489();
            float fMethod_4506 = a.method_22683().method_4506();
            float f3 = (f * fD) / fMethod_4489;
            float f4 = 1.0f - (((g + i) * fD) / fMethod_4506);
            float f5 = ((f + h) * fD) / fMethod_4489;
            float f6 = 1.0f - ((g * fD) / fMethod_4506);
            int i2 = (int) (f2 * 255.0f);
            class_287 class_287VarMethod_60827 = class_289.method_1348().method_60827(class_293.class_5596.field_27382, class_290.field_1575);
            class_287VarMethod_60827.method_22912(f, g, 0.0f).method_22913(f3, f6).method_1336(i2, i2, i2, i2);
            class_287VarMethod_60827.method_22912(f, g + i, 0.0f).method_22913(f3, f4).method_1336(i2, i2, i2, i2);
            class_287VarMethod_60827.method_22912(f + h, g + i, 0.0f).method_22913(f5, f4).method_1336(i2, i2, i2, i2);
            class_287VarMethod_60827.method_22912(f + h, g, 0.0f).method_22913(f5, f6).method_1336(i2, i2, i2, i2);
            class_286.method_43433(class_287VarMethod_60827.method_60800());
            GlStateManager._bindTexture(0);
            RenderSystem.defaultBlendFunc();
        }
    }

    public static void dispose() {
        if (b != null) {
            b.method_1238();
            b = null;
        }
        c = 0;
        d = 0;
        e = false;
    }
}
