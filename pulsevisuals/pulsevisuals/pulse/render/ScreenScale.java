package pulse.render;

import com.mojang.blaze3d.systems.RenderSystem;
import lombok.Generated;
import net.minecraft.class_10366;
import net.minecraft.class_1041;
import org.joml.Matrix4f;
import pulse.client.MinecraftContext;

public final class ScreenScale implements MinecraftContext {
    private static float e = 1.0f;
    private static Matrix4f f;
    private static Matrix4f g;
    public static int a;
    public static boolean b;

    public static void a(double d) {
        e = (float) d;
        class_1041 class_1041VarMethod_22683 = c.method_22683();
        f = new Matrix4f(RenderSystem.getProjectionMatrix());
        g = new Matrix4f(RenderSystem.getModelViewMatrix());
        RenderSystem.setProjectionMatrix(new Matrix4f().setOrtho(0.0f, (float) (((double) class_1041VarMethod_22683.method_4489()) / d), (float) (((double) class_1041VarMethod_22683.method_4506()) / d), 0.0f, 1000.0f, 21000.0f), class_10366.field_54954);
        RenderSystem.getModelViewStack().pushMatrix();
        RenderSystem.getModelViewStack().identity();
        RenderSystem.getModelViewStack().translate(0.0f, 0.0f, -11000.0f);
    }

    public static void a() {
        RenderSystem.getModelViewStack().popMatrix();
        if (f != null) {
            RenderSystem.setProjectionMatrix(f, class_10366.field_54954);
        }
        e = (float) c.method_22683().method_4495();
    }

    public static ScreenPoint a(int i, int i2) {
        double dMethod_4495 = c.method_22683().method_4495();
        return new ScreenPoint((int) ((((double) i) * dMethod_4495) / 2.0d), (int) ((((double) i2) * dMethod_4495) / 2.0d));
    }

    public static ScreenPoint a(double d, double d2) {
        double dMethod_4495 = c.method_22683().method_4495();
        return new ScreenPoint((int) ((d * dMethod_4495) / 2.0d), (int) ((d2 * dMethod_4495) / 2.0d));
    }

    public static void b() {
        RenderSystem.getModelViewStack().pushMatrix();
    }

    public static void c() {
        RenderSystem.getModelViewStack().popMatrix();
    }

    public static void a(float f2, float f3, float f4) {
        RenderSystem.getModelViewStack().scale(f2, f3, f4);
    }

    public static void b(float f2, float f3, float f4) {
        RenderSystem.getModelViewStack().translate(f2, f3, f4);
    }

    @Generated
    public static float d() {
        return e;
    }

    public static String b(String str, String str2, int i, int i2, int i3, int i4) {
        return null;
    }
}
