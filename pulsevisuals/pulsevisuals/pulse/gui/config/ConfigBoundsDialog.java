package pulse.gui.config;

import java.awt.Color;
import java.util.function.BiConsumer;
import net.minecraft.class_4587;
import pulse.gui.widgets.TextInput;

public class ConfigBoundsDialog {
    private static final float a = 178.5f;
    private static final float b = 155.0f;
    private static final float c = 9.5f;
    private static final float d = 12.0f;
    private static final float e = 11.0f;
    private static final float f = 11.5f;
    private static final float g = 2.5f;
    private static final float h = 22.0f;
    private static final float i = 9.5f;
    private static final float j = 31.5f;
    private static final float k = 18.0f;
    private static final float l = 6.0f;
    private static final float m = 7.0f;
    private static final float n = 18.0f;
    private ConfigEntry p;
    private final TextInput z;
    private BiConsumer<Integer, Integer> A;
    private Runnable B;
    private boolean o = Bool.from(0);
    private final AnimationState q = new AnimationState();
    private final AnimationState r = new AnimationState();
    private final AnimationState s = new AnimationState();
    private final AnimationState t = new AnimationState();
    private boolean u = Bool.from(0);
    private boolean v = Bool.from(0);
    private boolean w = Bool.from(0);
    private boolean x = Bool.from(0);
    private final TextInput y = new TextInput(TextInput.InputType.INT, a("", "`ꟳꓺꁡꤐ絺蹙⑿譸㑴~\ua7ef꒶ꁺ꤂絣蹃\u2435謺㑲|ꟳꓺꁲꤊ絸蹌⑳謰㑤=Ʂ꒺ꁿ꤃絿蹍\u2451謲㑮Qꟴ꒰ꁰꤑ絿蹅⑴謚㑸v\ua7e7꒹", -1619444699, 200833481, 198976314, 2177842), "1");

    public ConfigBoundsDialog() {
        this.y.a(6);
        this.y.a(9.5f, 0.0f, 0.0f, 9.5f);
        this.y.a(Theme.S, Theme.T);
        this.y.a(Bool.from(1));
        this.z = new TextInput(TextInput.InputType.INT, "", "1");
        this.z.a(6);
        this.z.a(9.5f);
        this.z.a(Theme.S, Theme.T);
        this.z.a(Bool.from(1));
    }

    public void a(ConfigEntry configEntry) {
    }

    public void a() {
    }

    public boolean b() {
        return this.o;
    }

    public boolean c() {
        return Bool.from((!this.o || this.q.j() < 0.01d) ? 1 : 0);
    }

    public ConfigEntry d() {
        return this.p;
    }

    public void a(BiConsumer<Integer, Integer> biConsumer) {
        this.A = biConsumer;
    }

    public void a(Runnable runnable) {
        this.B = runnable;
    }

    public void a(class_4587 class_4587Var, Renderer2D renderer2D, float f2, float f3, int i2, int i3) {
        this.q.a();
        this.r.a();
        this.s.a();
        this.t.a();
        float fJ = (float) this.q.j();
        if (fJ < 0.01f) {
            if (this.o && this.q.d()) {
                this.o = Bool.from(0);
                if (this.B != null) {
                    this.B.run();
                    return;
                }
                return;
            }
            return;
        }
        int i4 = (int) (255.0f * fJ);
        float f4 = (f2 - a) / 2.0f;
        float f5 = (f3 - b) / 2.0f;
        float f6 = 0.9f + (0.1f * fJ);
        float f7 = a * f6;
        float f8 = b * f6;
        float f9 = f4 + ((a - f7) / 2.0f);
        float f10 = f5 + ((b - f8) / 2.0f);
        Color colorA = Theme.a(new Color(17, 17, 23, 204), i4);
        Color colorA2 = Theme.a(new Color(13, 13, 17, 204), i4);
        renderer2D.a(f9, f10, f7, f8, 9.5f * f6, colorA, colorA, colorA2, colorA2, class_4587Var);
        FontRenderer fontRenderer = FontManager.b[15];
        FontRenderer fontRenderer2 = FontManager.a[12];
        FontRenderer fontRenderer3 = FontManager.a[12];
        float fA = f9 + ((f7 - fontRenderer.a("Создание ключа")) / 2.0f);
        float f11 = f10 + (e * f6);
        fontRenderer.a("Создание ключа", fA, f11, Theme.a(Theme.a, i4), class_4587Var);
        if (this.p != null) {
            fontRenderer2.a("Конфиг: " + this.p.a(), f9 + ((f7 - fontRenderer2.a(r0)) / 2.0f), (f11 + fontRenderer.b("Создание ключа")) - 6.5f, Theme.a(Theme.b, i4), class_4587Var);
        }
        float f12 = f9 + (d * f6);
        float f13 = f7 - (24.0f * f6);
        float fB = f11 + fontRenderer.b("Создание ключа") + (f * f6) + 4.0f;
        fontRenderer3.a("Количество использований", f12, fB - 7.0f, Theme.a(Theme.a, i4), class_4587Var);
        float fB2 = fB + fontRenderer3.b("A") + (g * f6);
        float f14 = (f13 - (18.0f * f6)) - 3.0f;
        this.y.a(class_4587Var, renderer2D, f12, fB2 - 14, f14 + 3.0f, h * f6, i2, i3, fJ);
        float f15 = f12 + f14 + 3.0f;
        int i5 = (this.x || !GuiInput.a(f15, fB2 - ((float) 14), 18.0f * f6, h * f6, (double) i2, (double) i3)) ? 0 : 1;
        if (this.x && this.w) {
            this.t.a(0.0d, 0.15d, Easing.h);
            this.w = Bool.from(0);
        } else if (Bool.from(i5) != this.w) {
            this.t.a(i5 != 0 ? 1.0d : 0.0d, 0.15d, Easing.h);
            this.w = Bool.from(i5);
        }
        a(class_4587Var, renderer2D, f15, fB2 - 14, 18.0f * f6, h * f6, i4);
        float f16 = ((fB2 + (h * f6)) + (j * f6)) - 40.0f;
        fontRenderer3.a("Количество ключей", f12, f16 + 7.0f, Theme.a(Theme.a, i4), class_4587Var);
        float fB3 = f16 + fontRenderer3.b("A") + (g * f6);
        this.z.a(class_4587Var, renderer2D, f12, fB3, f13, h * f6, i2, i3, fJ);
        float f17 = fB3 + (h * f6) + (f * f6);
        float f18 = (f13 - (7.0f * f6)) / 2.0f;
        float f19 = f12 + f18 + (7.0f * f6);
        boolean zA = GuiInput.a(f12, f17, f18, 18.0f * f6, i2, i3);
        boolean zA2 = GuiInput.a(f19, f17, f18, 18.0f * f6, i2, i3);
        if (zA != this.u) {
            this.r.a(zA ? 1.0d : 0.0d, 0.15d, Easing.h);
            this.u = zA;
        }
        if (zA2 != this.v) {
            this.s.a(zA2 ? 1.0d : 0.0d, 0.15d, Easing.h);
            this.v = zA2;
        }
        b(class_4587Var, renderer2D, f12, f17, f18, 18.0f * f6, i4);
        c(class_4587Var, renderer2D, f19, f17, f18, 18.0f * f6, i4);
        if (zA || zA2 || !(this.x || i5 == 0)) {
            GuiInput.g();
        }
    }

    private void a(class_4587 class_4587Var, Renderer2D renderer2D, float f2, float f3, float f4, float f5, int i2) {
        float fJ = (float) this.t.j();
        Color colorB = Theme.b(Theme.q, i2 / 255.0f);
        Color colorB2 = Theme.b(Theme.n, i2 / 255.0f);
        renderer2D.a(f2 - 0.5f, f3 - 0.5f, f4 + 1.0f, f5 + 1.0f, 9.5f, colorB, colorB, colorB2, colorB2, class_4587Var);
        Color colorA = ColorUtils.a(new Color(12, 12, 20, 153), Theme.I, fJ);
        Color colorA2 = ColorUtils.a(new Color(13, 13, 16, 153), Theme.J, fJ);
        Color colorA3 = Theme.a(colorA, i2);
        Color colorA4 = Theme.a(colorA2, i2);
        renderer2D.a(f2, f3, f4, f5, 0.0f, 9.5f, 0.0f, 9.5f, colorA3, colorA3, colorA4, colorA4, class_4587Var);
        FontManager.b[14].a("∞", f2 + ((f4 - r0.a("∞")) / 2.0f), f3 + ((f5 - r0.b("∞")) / 2.0f) + 3.5f, Theme.a(ColorUtils.a(Theme.a, Theme.aa, fJ), i2), class_4587Var);
    }

    private void b(class_4587 class_4587Var, Renderer2D renderer2D, float f2, float f3, float f4, float f5, int i2) {
        float fJ = (float) this.r.j();
        Color colorA = ColorUtils.a(Theme.y, Theme.B, fJ);
        Color colorA2 = ColorUtils.a(Theme.z, Theme.y, fJ);
        Color colorA3 = Theme.a(colorA, i2);
        Color colorA4 = Theme.a(colorA2, i2);
        renderer2D.a(f2, f3, f4, f5, l, colorA3, colorA3, colorA4, colorA4, class_4587Var);
        FontManager.a[12].a("Создать", f2 + ((f4 - r0.a("Создать")) / 2.0f), f3 + ((f5 - r0.b("Создать")) / 2.0f) + 3.5f, Theme.a(Theme.aa, i2), class_4587Var);
    }

    private void c(class_4587 class_4587Var, Renderer2D renderer2D, float f2, float f3, float f4, float f5, int i2) {
        float fJ = (float) this.s.j();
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
        return false;
    }

    private int a(String str) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException e2) {
            return 1;
        }
    }

    public boolean a(int i2, int i3, int i4) {
        return !this.o ? Bool.from(0) : this.y.d() ? this.y.a(i2, i3, i4) : this.z.d() ? this.z.a(i2, i3, i4) : Bool.from(0);
    }

    public boolean a(char c2, int i2) {
        return !this.o ? Bool.from(0) : !Character.isDigit(c2) ? Bool.from(1) : this.y.d() ? this.y.a(c2, i2) : this.z.d() ? this.z.a(c2, i2) : Bool.from(0);
    }

    public boolean e() {
        return Bool.from((this.o && (this.y.d() || this.z.d())) ? 1 : 0);
    }

    public static String a(String str, String str2, int i2, int i3, int i4, int i5) {
        return null;
    }
}
