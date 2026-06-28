package pulse.gui.config;

import java.awt.Color;
import java.util.function.Consumer;
import net.minecraft.class_4587;
import pulse.gui.widgets.TextInput;
import pulse.client.MinecraftContext;

public class ConfigNameDialog {
    private static final float c = 178.5f;
    private static final float d = 94.0f;
    private static final float e = 9.5f;
    private static final float f = 12.0f;
    private static final float g = 3.0f;
    private static final float h = 11.5f;
    private static final float i = 22.0f;
    private static final float j = 9.5f;
    private static final float k = 18.0f;
    private static final float l = 6.0f;
    private static final float m = 7.0f;
    private boolean n = Bool.from(0);
    private final AnimationState o = new AnimationState();
    private final AnimationState p = new AnimationState();
    private final AnimationState q = new AnimationState();
    private boolean r = Bool.from(0);
    private boolean s = Bool.from(0);
    private final TextInput t = new TextInput(TextInput.InputType.KEY, "", "XXXX-XXXX-XXXX");
    private Consumer<String> u;
    private Runnable v;
    public static int a;
    public static boolean b;

    public ConfigNameDialog() {
        this.t.a(9.5f);
        this.t.a(Theme.S, Theme.T);
        this.t.a(Bool.from(1));
        this.t.b(Bool.from(1));
    }

    public void a() {
        this.n = Bool.from(1);
        this.o.d(0.0d);
        this.o.a(1.0d, 0.25d, Easing.F);
        this.t.b("");
        GuiInteractionState.a().e(Bool.from(1));
        GuiInput.a(0.0f, 0.0f, 10000.0f, 10000.0f);
    }

    public void b() {
        if (this.n) {
            this.o.a(0.0d, 0.15d, Easing.h);
            this.t.c(Bool.from(0));
            GuiInteractionState.a().e(Bool.from(0));
            GuiInput.a();
        }
    }

    public boolean c() {
        return this.n;
    }

    public boolean d() {
        return (!this.n || this.o.j() < 0.01d) ? Bool.from(1) : Bool.from(0);
    }

    public void a(Consumer<String> consumer) {
        this.u = consumer;
    }

    public void a(Runnable runnable) {
        this.v = runnable;
    }

    public void a(class_4587 class_4587Var, Renderer2D renderer2D, float f2, float f3, int i2, int i3) {
        this.o.a();
        this.p.a();
        this.q.a();
        float fJ = (float) this.o.j();
        if (fJ < 0.01f) {
            if (this.n && this.o.d()) {
                this.n = Bool.from(0);
                if (this.v != null) {
                    this.v.run();
                    return;
                }
                return;
            }
            return;
        }
        int i4 = (int) (255.0f * fJ);
        float f4 = (f2 - c) / 2.0f;
        float f5 = (f3 - d) / 2.0f;
        float f6 = 0.9f + (0.1f * fJ);
        float f7 = c * f6;
        float f8 = d * f6;
        float f9 = f4 + ((c - f7) / 2.0f);
        float f10 = f5 + ((d - f8) / 2.0f);
        Color colorA = Theme.a(new Color(17, 17, 23, 204), i4);
        Color colorA2 = Theme.a(new Color(13, 13, 17, 204), i4);
        renderer2D.a(f9, f10, f7, f8, 9.5f * f6, colorA, colorA, colorA2, colorA2, class_4587Var);
        FontRenderer fontRenderer = FontManager.b[15];
        float fA = f9 + ((f7 - fontRenderer.a("Активация конфига")) / 2.0f);
        float f11 = f10 + (g * f6);
        fontRenderer.a("Активация конфига", fA, f11 + 5.0f, Theme.a(Theme.a, i4), class_4587Var);
        float f12 = f9 + (f * f6);
        float fB = f11 + fontRenderer.b("Активация конфига") + (h * f6);
        float f13 = f7 - (24.0f * f6);
        float f14 = i * f6;
        this.t.a(class_4587Var, renderer2D, f12, fB, f13, f14, i2, i3, fJ);
        float f15 = fB + f14 + (h * f6);
        float f16 = (f13 - (7.0f * f6)) / 2.0f;
        float f17 = f12 + f16 + (7.0f * f6);
        boolean zA = GuiInput.a(f12, f15, f16, 18.0f * f6, i2, i3);
        boolean zA2 = GuiInput.a(f17, f15, f16, 18.0f * f6, i2, i3);
        if (zA != this.r) {
            this.p.a(!zA ? 0.0d : 1.0d, 0.15d, Easing.h);
            this.r = zA;
        }
        if (zA2 != this.s) {
            this.q.a(!zA2 ? 0.0d : 1.0d, 0.15d, Easing.h);
            this.s = zA2;
        }
        a(class_4587Var, renderer2D, f12, f15, f16, 18.0f * f6, i4);
        b(class_4587Var, renderer2D, f17, f15, f16, 18.0f * f6, i4);
        if (zA || zA2) {
            GuiInput.g();
        }
    }

    private void a(class_4587 class_4587Var, Renderer2D renderer2D, float f2, float f3, float f4, float f5, int i2) {
        float fJ = (float) this.p.j();
        Color colorA = ColorUtils.a(Theme.y, Theme.B, fJ);
        Color colorA2 = ColorUtils.a(Theme.z, Theme.y, fJ);
        Color colorA3 = Theme.a(colorA, i2);
        Color colorA4 = Theme.a(colorA2, i2);
        renderer2D.a(f2, f3, f4, f5, l, colorA3, colorA3, colorA4, colorA4, class_4587Var);
        FontManager.a[12].a("Активировать", f2 + ((f4 - r0.a("Активировать")) / 2.0f), f3 + ((f5 - r0.b("Активировать")) / 2.0f) + 3.5f, Theme.a(Theme.aa, i2), class_4587Var);
    }

    private void b(class_4587 class_4587Var, Renderer2D renderer2D, float f2, float f3, float f4, float f5, int i2) {
        float fJ = (float) this.q.j();
        Color colorB = Theme.b(Theme.q, i2 / 255.0f);
        Color colorB2 = Theme.b(Theme.n, i2 / 255.0f);
        renderer2D.a(f2 - 0.5f, f3 - 0.5f, f4 + 1.0f, f5 + 1.0f, l, colorB, colorB, colorB2, colorB2, class_4587Var);
        Color colorA = ColorUtils.a(Theme.e, Theme.I, fJ);
        Color colorA2 = ColorUtils.a(Theme.f, Theme.J, fJ);
        Color colorA3 = Theme.a(colorA, i2);
        Color colorA4 = Theme.a(colorA2, i2);
        renderer2D.a(f2, f3, f4, f5, l, colorA3, colorA3, colorA4, colorA4, class_4587Var);
        FontManager.a[12].a("Отмена", f2 + ((f4 - r0.a("Отмена")) / 2.0f), f3 + ((f5 - r0.b("Отмена")) / 2.0f) + 3.5f, Theme.a(ColorUtils.a(Theme.b, Theme.a, fJ), i2), class_4587Var);
    }

    public boolean a(float f2, float f3, int i2, int i3) {
        if (!this.n || this.o.j() < 0.5d) {
            return Bool.from(0);
        }
        float fMethod_4480 = ((MinecraftContext.d.method_4480() / 2.0f) - c) / 2.0f;
        float fMethod_4507 = ((MinecraftContext.d.method_4507() / 2.0f) - d) / 2.0f;
        if (!GuiInput.a(fMethod_4480, fMethod_4507, c, d, i2, i3)) {
            b();
            return Bool.from(1);
        }
        if (this.t.a(i2, i3)) {
            return Bool.from(1);
        }
        FontRenderer fontRenderer = FontManager.b[15];
        float f4 = fMethod_4480 + f;
        float fB = fMethod_4507 + g + fontRenderer.b("Активация конфига") + h + i + h;
        float f5 = (154.5f - 7.0f) / 2.0f;
        float f6 = f4 + f5 + 7.0f;
        if (GuiInput.a(f4, fB, f5, 18.0f, i2, i3)) {
            if (this.u != null) {
                this.u.accept(this.t.a());
            }
            b();
            return Bool.from(1);
        }
        if (!GuiInput.a(f6, fB, f5, 18.0f, i2, i3)) {
            return Bool.from(1);
        }
        b();
        return Bool.from(1);
    }

    public boolean a(int i2, int i3, int i4) {
        return this.n ? this.t.a(i2, i3, i4) : Bool.from(0);
    }

    public boolean a(char c2, int i2) {
        return this.n ? this.t.a(c2, i2) : Bool.from(0);
    }

    public boolean e() {
        return Bool.from((this.n && this.t.d()) ? 1 : 0);
    }

    public static String a(String str, String str2, int i2, int i3, int i4, int i5) {
        return null;
    }
}
