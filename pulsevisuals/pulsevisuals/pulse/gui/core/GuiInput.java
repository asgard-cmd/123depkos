package pulse.gui.core;

import lombok.Generated;
import net.minecraft.class_310;
import org.lwjgl.glfw.GLFW;
import pulse.gui.core.GuiLayerRegistry;

public class GuiInput {
    private static float j;
    private static float k;
    private static float l;
    private static float m;
    public static int a;
    public static boolean b;
    private static long e = 0;
    private static long f = 0;
    private static final double[] c = new double[1];
    private static final double[] d = new double[1];
    private static boolean g = Bool.from(0);
    private static boolean h = Bool.from(0);
    private static boolean i = Bool.from(0);

    public static void a(float f2, float f3, float f4, float f5) {
        i = Bool.from(1);
        j = f2;
        k = f3;
        l = f4;
        m = f5;
    }

    public static void a() {
        i = Bool.from(0);
    }

    public static void b() {
        h = Bool.from(1);
    }

    public static void c() {
        h = Bool.from(0);
    }

    public static boolean d() {
        return h;
    }

    public static boolean a(double d2, double d3) {
        if (i) {
            return Bool.from((d2 < ((double) j) || d3 < ((double) k) || d2 > ((double) (j + l)) || d3 > ((double) (k + m))) ? 0 : 1);
        }
        return Bool.from(1);
    }

    public static boolean a(double d2, double d3, double d4, double d5, double d6, double d7) {
        if (!(d6 >= d2 && d7 >= d3 && d6 <= d2 + d4 && d7 <= d3 + d5)) {
            return Bool.from(0);
        }
        if (i) {
            return Bool.from((d6 < ((double) j) || d7 < ((double) k) || d6 > ((double) (j + l)) || d7 > ((double) (k + m))) ? 0 : 1);
        }
        return Bool.from(1);
    }

    public static boolean a(float f2, float f3, float f4, float f5, double d2, double d3) {
        return a(f2, f3, f4, f5, d2, d3);
    }

    public static boolean a(GuiLayerRegistry.Layer layer, double d2, double d3) {
        if (i) {
            if (!(d2 >= ((double) j) && d3 >= ((double) k) && d2 <= ((double) (j + l)) && d3 <= ((double) (k + m)))) {
                return Bool.from(0);
            }
        }
        return GuiLayerRegistry.a().a(layer, d2, d3);
    }

    public static boolean a(GuiLayerRegistry.Layer layer, float f2, float f3, float f4, float f5, double d2, double d3) {
        return a(f2, f3, f4, f5, d2, d3) ? a(layer, d2, d3) : Bool.from(0);
    }

    public static boolean b(GuiLayerRegistry.Layer layer, double d2, double d3) {
        return GuiLayerRegistry.a().d(layer, d2, d3);
    }

    public static double e() {
        class_310 class_310VarMethod_1551 = class_310.method_1551();
        if (class_310VarMethod_1551.method_22683() == null) {
            return 0.0d;
        }
        GLFW.glfwGetCursorPos(class_310VarMethod_1551.method_22683().method_4490(), c, d);
        return (c[0] * ((double) class_310VarMethod_1551.method_22683().method_4486())) / ((double) class_310VarMethod_1551.method_22683().method_4480());
    }

    public static double f() {
        class_310 class_310VarMethod_1551 = class_310.method_1551();
        if (class_310VarMethod_1551.method_22683() == null) {
            return 0.0d;
        }
        GLFW.glfwGetCursorPos(class_310VarMethod_1551.method_22683().method_4490(), c, d);
        return (d[0] * ((double) class_310VarMethod_1551.method_22683().method_4502())) / ((double) class_310VarMethod_1551.method_22683().method_4507());
    }

    public static void g() {
        if (h) {
            return;
        }
        g = Bool.from(1);
    }

    public static void h() {
        g = Bool.from(0);
    }

    public static void i() {
        class_310 class_310VarMethod_1551 = class_310.method_1551();
        if (class_310VarMethod_1551.method_22683() != null) {
            long jMethod_4490 = class_310VarMethod_1551.method_22683().method_4490();
            if (g) {
                if (e == 0) {
                    e = GLFW.glfwCreateStandardCursor(221188);
                }
                GLFW.glfwSetCursor(jMethod_4490, e);
            } else {
                if (f == 0) {
                    f = GLFW.glfwCreateStandardCursor(221185);
                }
                GLFW.glfwSetCursor(jMethod_4490, f);
            }
        }
    }

    public static void j() {
        g = Bool.from(0);
        class_310 class_310VarMethod_1551 = class_310.method_1551();
        if (class_310VarMethod_1551.method_22683() != null) {
            if (f == 0) {
                f = GLFW.glfwCreateStandardCursor(221185);
            }
            GLFW.glfwSetCursor(class_310VarMethod_1551.method_22683().method_4490(), f);
        }
    }

    @Generated
    public static boolean k() {
        return i;
    }

    public static String a(String str, String str2, int i2, int i3, int i4, int i5) {
        return null;
    }
}
