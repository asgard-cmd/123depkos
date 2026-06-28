package pulse.gui.core;

import net.minecraft.class_4587;

public class ClickGuiFrameOverlay implements ClickGuiOverlay {
    private static final float c = 90.0f;
    private static final float d = 0.5f;
    public static int a;
    public static boolean b;

    @Override
    public void a(class_4587 class_4587Var, Renderer2D renderer2D, float f, float f2, int i, int i2) {
        float fD = PulseClickGuiScreen.d();
        float fE = PulseClickGuiScreen.e();
        float f3 = PulseClickGuiScreen.f();
        renderer2D.a(f - d, f2 - d, fD + 1.0f, fE + 1.0f, f3, Theme.w, Theme.w, Theme.w, Theme.w, class_4587Var);
        renderer2D.a(f, f2, fD, fE, f3, Theme.e, Theme.e, Theme.f, Theme.f, class_4587Var);
    }

    public void b(class_4587 class_4587Var, Renderer2D renderer2D, float f, float f2, int i, int i2) {
        float fD = PulseClickGuiScreen.d();
        float fE = PulseClickGuiScreen.e();
        renderer2D.b().a(f, f2, fD, fE, PulseClickGuiScreen.f(), class_4587Var);
        renderer2D.a((f + (fD / 2.0f)) - c, f2 - (fE / 2.0f), c, Theme.a(Theme.y, 25), class_4587Var);
        renderer2D.b().a(class_4587Var);
    }

    @Override
    public void a(float f, float f2, int i, int i2) {
    }

    public static String b(String str, String str2, int i, int i2, int i3, int i4) {
        return null;
    }
}
