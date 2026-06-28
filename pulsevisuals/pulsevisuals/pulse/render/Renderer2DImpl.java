package pulse.render;

import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.util.Optional;
import net.minecraft.class_10142;
import net.minecraft.class_1041;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_293;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import org.joml.Matrix4f;
import org.lwjgl.opengl.GL11;

public class Renderer2DImpl implements Renderer2D {
    private final ScissorStack a = new ScissorStack(this);

    @Override
    public void a(float f, float f2, float f3, float f4, float f5, Color color, class_4587 class_4587Var) {
        class_1041 class_1041VarMethod_22683 = class_310.method_1551().method_22683();
        Optional<PulseShaderProgram> optionalFind = ShaderLibrary.getRegistry().find("round_rect");
        if (optionalFind.isPresent()) {
            PulseShaderProgram pulseShaderProgram = optionalFind.get();
            pulseShaderProgram.d();
            pulseShaderProgram.a("location", f * ScreenScale.d(), (class_1041VarMethod_22683.method_4507() - (f4 * ScreenScale.d())) - (f2 * ScreenScale.d()));
            pulseShaderProgram.a("rectSize", f3 * ScreenScale.d(), f4 * ScreenScale.d());
            pulseShaderProgram.a("radius", f5);
            pulseShaderProgram.a("color", color);
            BlendRenderScope.runBlended(() -> {
                a(f, f2, f3, f4);
            });
            pulseShaderProgram.e();
        }
    }

    @Override
    public void a(float f, float f2, float f3, float f4, class_4587 class_4587Var) {
        class_287 class_287VarMethod_60827 = class_289.method_1348().method_60827(class_293.class_5596.field_27382, class_290.field_1585);
        class_287VarMethod_60827.method_22912(f, f2, 0.0f).method_22913(0.0f, 0.0f);
        class_287VarMethod_60827.method_22912(f, f2 + f4, 0.0f).method_22913(0.0f, 1.0f);
        class_287VarMethod_60827.method_22912(f + f3, f2 + f4, 0.0f).method_22913(1.0f, 1.0f);
        class_287VarMethod_60827.method_22912(f + f3, f2, 0.0f).method_22913(1.0f, 0.0f);
        class_286.method_43433(class_287VarMethod_60827.method_60800());
    }

    @Override
    public class_1041 a() {
        return class_310.method_1551().method_22683();
    }

    @Override
    public void b(float f, float f2, float f3, float f4, float f5, float f6, Color color, class_4587 class_4587Var) {
        class_1041 class_1041VarMethod_22683 = class_310.method_1551().method_22683();
        Optional<PulseShaderProgram> optionalFind = ShaderLibrary.getRegistry().find("round_rect_outline");
        if (optionalFind.isPresent()) {
            PulseShaderProgram pulseShaderProgram = optionalFind.get();
            pulseShaderProgram.d();
            pulseShaderProgram.a("location", f * ScreenScale.d(), (class_1041VarMethod_22683.method_4507() - (f4 * ScreenScale.d())) - (f2 * ScreenScale.d()));
            pulseShaderProgram.a("rectSize", f3 * ScreenScale.d(), f4 * ScreenScale.d());
            pulseShaderProgram.a("radius", f5);
            pulseShaderProgram.a("thickness", f6);
            pulseShaderProgram.a("color", new Color(0, 0, 0, 0));
            pulseShaderProgram.a("outlineColor", color);
            BlendRenderScope.runBlended(() -> {
                a(f - f6, f2 - (1.0f + f6), f3 + (f6 * 2.0f), f4 + 2.0f + (f6 * 2.0f));
            });
            pulseShaderProgram.e();
        }
    }

    private void a(double d, double d2, double d3, double d4) {
        PulseShaderProgram.a((float) d, (float) d2, (float) d3, (float) d4);
    }

    @Override
    public void a(int i, float f, float f2, float f3, float f4, Color color, class_4587 class_4587Var) {
        GlStateManager._bindTexture(i);
        RenderSystem.setShaderTexture(0, i);
        RenderSystem.setShader(class_10142.field_53880);
        BlendRenderScope.runBlended(() -> {
            Matrix4f matrix4fMethod_23761 = class_4587Var.method_23760().method_23761();
            class_287 class_287VarMethod_60827 = class_289.method_1348().method_60827(class_293.class_5596.field_27382, class_290.field_1575);
            class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f, f2, 0.0f).method_22913(0.0f, 1.0f).method_1336(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha());
            class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f, f2 + f4, 0.0f).method_22913(0.0f, 0.0f).method_1336(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha());
            class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f + f3, f2 + f4, 0.0f).method_22913(1.0f, 0.0f).method_1336(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha());
            class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f + f3, f2, 0.0f).method_22913(1.0f, 1.0f).method_1336(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha());
            class_286.method_43433(class_287VarMethod_60827.method_60800());
        });
        GlStateManager._bindTexture(0);
    }

    @Override
    public void a(class_2960 class_2960Var, float f, float f2, float f3, float f4, Color color, class_4587 class_4587Var) {
        a(class_310.method_1551().method_1531().method_4619(class_2960Var).method_4624(), f, f2, f3, f4, color, class_4587Var);
    }

    @Override
    public void a(float f, float f2, float f3, Color color, class_4587 class_4587Var) {
        class_1041 class_1041VarMethod_22683 = class_310.method_1551().method_22683();
        Optional<PulseShaderProgram> optionalFind = ShaderLibrary.getRegistry().find("drop_shadow");
        if (optionalFind.isPresent()) {
            PulseShaderProgram pulseShaderProgram = optionalFind.get();
            pulseShaderProgram.d();
            float fD = f3 * 2.0f * ScreenScale.d();
            float f4 = f - f3;
            float f5 = f2 - f3;
            pulseShaderProgram.a("location", f4 * ScreenScale.d(), (class_1041VarMethod_22683.method_4507() - (fD * ScreenScale.d())) - (f5 * ScreenScale.d()));
            pulseShaderProgram.a("rectSize", fD * ScreenScale.d(), fD * ScreenScale.d());
            pulseShaderProgram.a("radius", fD);
            pulseShaderProgram.a("shadowColor", color);
            BlendRenderScope.runBlended(() -> {
                a(f4, f5, fD, fD);
            });
            pulseShaderProgram.e();
        }
    }

    @Override
    public void a(float f, float f2, float f3, float f4, float f5, float f6, Color color, class_4587 class_4587Var) {
        class_1041 class_1041VarMethod_22683 = class_310.method_1551().method_22683();
        Optional<PulseShaderProgram> optionalFind = ShaderLibrary.getRegistry().find("rect_glow");
        if (optionalFind.isPresent()) {
            PulseShaderProgram pulseShaderProgram = optionalFind.get();
            pulseShaderProgram.d();
            float fD = ScreenScale.d();
            float f7 = f - f5;
            float f8 = f2 - f5;
            float f9 = f3 + (f5 * 2.0f);
            float f10 = f4 + (f5 * 2.0f);
            pulseShaderProgram.a("location", f7 * fD, (class_1041VarMethod_22683.method_4507() - (f10 * fD)) - (f8 * fD));
            pulseShaderProgram.a("rectSize", f9 * fD, f10 * fD);
            pulseShaderProgram.a("glowRadius", f5 * fD);
            pulseShaderProgram.a("cornerRadius", f6 * fD);
            pulseShaderProgram.a("glowColor", color);
            BlendRenderScope.runBlended(() -> {
                a(f7, f8, f9, f10);
            });
            pulseShaderProgram.e();
        }
    }

    @Override
    public void a(class_2960 class_2960Var, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, Color color, class_4587 class_4587Var) {
        class_1041 class_1041VarMethod_22683 = class_310.method_1551().method_22683();
        Optional<PulseShaderProgram> optionalFind = ShaderLibrary.getRegistry().find("round_texture");
        if (optionalFind.isPresent()) {
            PulseShaderProgram pulseShaderProgram = optionalFind.get();
            int iMethod_4624 = class_310.method_1551().method_1531().method_4619(class_2960Var).method_4624();
            GlStateManager._activeTexture(33984);
            GlStateManager._bindTexture(iMethod_4624);
            pulseShaderProgram.d();
            pulseShaderProgram.a("location", f * ScreenScale.d(), (class_1041VarMethod_22683.method_4507() - (f4 * ScreenScale.d())) - (f2 * ScreenScale.d()));
            pulseShaderProgram.a("rectSize", f3 * ScreenScale.d(), f4 * ScreenScale.d());
            pulseShaderProgram.a("radius", f5);
            pulseShaderProgram.b("tex", 0);
            pulseShaderProgram.a("u", f6);
            pulseShaderProgram.a("v", f7);
            pulseShaderProgram.a("w", f8);
            pulseShaderProgram.a("h", f9);
            pulseShaderProgram.a("tintColor", color);
            BlendRenderScope.runBlended(() -> {
                a(f, f2, f3, f4);
            });
            pulseShaderProgram.e();
        }
    }

    @Override
    public void b(float f, float f2, float f3, float f4, class_4587 class_4587Var) {
        class_1041 class_1041VarMethod_22683 = class_310.method_1551().method_22683();
        float fD = ScreenScale.d();
        GL11.glEnable(3089);
        GL11.glScissor((int) (f * fD), (int) (class_1041VarMethod_22683.method_4506() - ((f2 + f4) * fD)), (int) (f3 * fD), (int) (f4 * fD));
    }

    @Override
    public void a(float f, float f2, float f3, float f4, float f5, class_4587 class_4587Var) {
        b(f, f2, f3, f4, class_4587Var);
    }

    @Override
    public void a(class_4587 class_4587Var) {
        GL11.glDisable(3089);
    }

    @Override
    public ScissorStack b() {
        return this.a;
    }

    @Override
    public void a(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, Color color, Color color2, Color color3, Color color4, class_4587 class_4587Var) {
        class_1041 class_1041VarMethod_22683 = class_310.method_1551().method_22683();
        Optional<PulseShaderProgram> optionalFind = ShaderLibrary.getRegistry().find("gradient");
        if (optionalFind.isPresent()) {
            PulseShaderProgram pulseShaderProgram = optionalFind.get();
            pulseShaderProgram.d();
            float fD = ScreenScale.d();
            pulseShaderProgram.a("location", f * fD, (class_1041VarMethod_22683.method_4507() - (f4 * fD)) - (f2 * fD));
            pulseShaderProgram.a("rectSize", f3 * fD, f4 * fD);
            pulseShaderProgram.a("radii", f5 * fD, f6 * fD, f7 * fD, f8 * fD);
            pulseShaderProgram.a("topLeftColor", color);
            pulseShaderProgram.a("topRightColor", color2);
            pulseShaderProgram.a("bottomLeftColor", color3);
            pulseShaderProgram.a("bottomRightColor", color4);
            BlendRenderScope.runBlended(() -> {
                a(f, f2, f3, f4);
            });
            pulseShaderProgram.e();
        }
    }

    @Override
    public void a(float f, float f2, float f3, float f4, float f5, float f6, class_4587 class_4587Var) {
        class_1041 class_1041VarMethod_22683 = class_310.method_1551().method_22683();
        Optional<PulseShaderProgram> optionalFind = ShaderLibrary.getRegistry().find("hue_bar");
        if (optionalFind.isPresent()) {
            PulseShaderProgram pulseShaderProgram = optionalFind.get();
            pulseShaderProgram.d();
            pulseShaderProgram.a("location", f * ScreenScale.d(), (class_1041VarMethod_22683.method_4507() - (f4 * ScreenScale.d())) - (f2 * ScreenScale.d()));
            pulseShaderProgram.a("rectSize", f3 * ScreenScale.d(), f4 * ScreenScale.d());
            pulseShaderProgram.a("radius", f5 * ScreenScale.d());
            BlendRenderScope.runBlended(() -> {
                a(f, f2, f3, f4);
            });
            pulseShaderProgram.e();
        }
    }

    @Override
    public void c(float f, float f2, float f3, float f4, class_4587 class_4587Var) {
        FramebufferCapture.begin(f, f2, f3, f4);
    }

    @Override
    public void a(float f, class_4587 class_4587Var) {
        FramebufferCapture.end(this, f, class_4587Var);
    }
}
