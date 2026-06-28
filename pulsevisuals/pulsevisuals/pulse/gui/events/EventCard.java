package pulse.gui.events;

import java.awt.Color;
import java.util.function.Consumer;
import meteordevelopment.orbit.EventPriority;
import net.minecraft.class_4587;
import pulse.gui.events.EventInfo;

public class EventCard {
    public static final float a = 36.5f;
    private static final float d = 6.5f;
    private static final float e = 1.5f;
    private static final float f = 19.0f;
    private static final float g = 2.0f;
    private static final float h = 6.5f;
    private static final float i = 9.0f;
    private static final float j = -6.0f;
    private static final float k = 19.0f;
    private static final float l = 5.0f;
    private final EventInfo m;
    private final AnimationState n = new AnimationState();
    private final AnimationState o = new AnimationState();
    private boolean p = Bool.from(0);
    private boolean q = Bool.from(0);
    private Consumer<EventInfo> r;
    public static int b;
    public static boolean c;

    public EventCard(EventInfo eventInfo) {
        this.m = eventInfo;
    }

    public EventInfo a() {
        return this.m;
    }

    public void a(Consumer<EventInfo> consumer) {
        this.r = consumer;
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a(class_4587 class_4587Var, Renderer2D renderer2D, float f2, float f3, float f4, int i2, int i3, float f5) {
        int i4;
        int i5;
        String strValueOf;
        String strA;
        this.n.a();
        this.o.a();
        int i6 = (int) (255.0f * f5);
        boolean zB = GuiInteractionState.a().b();
        if (!zB) {
            if (GuiInput.a(f2, f3, f4, 36.5f, i2, i3)) {
                i4 = 1;
            }
            int i7 = i4;
            i5 = (zB && GuiInput.a(((f2 + f4) - i) - 19.0f, (f3 + 8.75f) + 0.7f, 19.0f, 19.0f, (double) i2, (double) i3)) ? 1 : 0;
            if (!zB && this.p) {
                this.n.a(0.0d, 0.15d, Easing.h);
                this.p = Bool.from(0);
            } else if (zB) {
                if (Bool.from(i7) != this.p) {
                    this.n.a(i7 == 0 ? 0.0d : 1.0d, 0.15d, Easing.h);
                    this.p = Bool.from(i7);
                }
            } else if (c) {
                throw new RuntimeException();
            }
            if (!zB && this.q) {
                this.o.a(0.0d, 0.15d, Easing.h);
                this.q = Bool.from(0);
            } else if (!zB && Bool.from(i5) != this.q) {
                this.o.a(i5 != 0 ? 0.0d : 1.0d, 0.15d, Easing.h);
                this.q = Bool.from(i5);
            }
            float fJ = (float) this.n.j();
            Color color = new Color(17, 17, 22);
            Color color2 = new Color(14, 14, 19);
            Color color3 = new Color(22, 22, 29);
            Color colorA = ColorUtils.a(color, Theme.g, fJ);
            Color colorA2 = ColorUtils.a(color2, Theme.h, fJ);
            Color colorA3 = Theme.a(colorA, i6);
            Color colorA4 = Theme.a(colorA2, i6);
            renderer2D.a(f2 - 0.5f, f3 - 0.5f, f4 + 1.0f, 37.5f, 6.5f, color3, color3, color3, color3, class_4587Var);
            renderer2D.a(f2, f3, f4, 36.5f, 6.5f, colorA3, colorA3, colorA4, colorA4, class_4587Var);
            FontRenderer fontRenderer = FontManager.a[11];
            FontRenderer fontRenderer2 = FontManager.a[15];
            float f6 = f2 + 6.5f + 3.0f;
            if (this.m.c() == EventInfo.EventState.UPCOMING) {
                strValueOf = this.m.h();
                strA = this.m.j();
            } else {
                strValueOf = String.valueOf(this.m.b());
                strA = this.m.a();
            }
            float fB = fontRenderer.b(strValueOf);
            float fB2 = f3 + ((36.5f - (((fB + j) + fontRenderer2.b(strA)) - 8.0f)) / g);
            float f7 = fB2 + fB + j;
            Color colorA5 = Theme.a(Theme.b, i6);
            Color colorA6 = Theme.a(Theme.a, i6);
            fontRenderer.a(strValueOf, f6, fB2, colorA5, class_4587Var);
            fontRenderer2.a(strA, f6, f7, colorA6, class_4587Var);
            fontRenderer.a(this.m.g(), (r0 - l) - fontRenderer.a(r0), (f3 + 18.25f) - (fontRenderer.b(r0) / 4.0f), colorA5, class_4587Var);
            a(class_4587Var, renderer2D, (int) r0, (int) r0, f5);
            if (i5 != 0 || zB) {
            }
            GuiInput.g();
            return;
        }
        if (c) {
            throw new RuntimeException();
        }
        i4 = 0;
        int i72 = i4;
        i5 = (zB && GuiInput.a(((f2 + f4) - i) - 19.0f, (f3 + 8.75f) + 0.7f, 19.0f, 19.0f, (double) i2, (double) i3)) ? 1 : 0;
        if (!zB) {
            if (zB) {
            }
        }
        if (!zB) {
            if (!zB) {
                this.o.a(i5 != 0 ? 0.0d : 1.0d, 0.15d, Easing.h);
                this.q = Bool.from(i5);
            }
        }
        float fJ2 = (float) this.n.j();
        Color color4 = new Color(17, 17, 22);
        Color color22 = new Color(14, 14, 19);
        Color color32 = new Color(22, 22, 29);
        Color colorA7 = ColorUtils.a(color4, Theme.g, fJ2);
        Color colorA22 = ColorUtils.a(color22, Theme.h, fJ2);
        Color colorA32 = Theme.a(colorA7, i6);
        Color colorA42 = Theme.a(colorA22, i6);
        renderer2D.a(f2 - 0.5f, f3 - 0.5f, f4 + 1.0f, 37.5f, 6.5f, color32, color32, color32, color32, class_4587Var);
        renderer2D.a(f2, f3, f4, 36.5f, 6.5f, colorA32, colorA32, colorA42, colorA42, class_4587Var);
        FontRenderer fontRenderer3 = FontManager.a[11];
        FontRenderer fontRenderer22 = FontManager.a[15];
        float f62 = f2 + 6.5f + 3.0f;
        if (this.m.c() == EventInfo.EventState.UPCOMING) {
        }
        float fB3 = fontRenderer3.b(strValueOf);
        float fB22 = f3 + ((36.5f - (((fB3 + j) + fontRenderer22.b(strA)) - 8.0f)) / g);
        float f72 = fB22 + fB3 + j;
        Color colorA52 = Theme.a(Theme.b, i6);
        Color colorA62 = Theme.a(Theme.a, i6);
        fontRenderer3.a(strValueOf, f62, fB22, colorA52, class_4587Var);
        fontRenderer22.a(strA, f62, f72, colorA62, class_4587Var);
        fontRenderer3.a(this.m.g(), (r0 - l) - fontRenderer3.a(r0), (f3 + 18.25f) - (fontRenderer3.b(r0) / 4.0f), colorA52, class_4587Var);
        a(class_4587Var, renderer2D, (int) r0, (int) r0, f5);
        if (i5 != 0) {
        }
    }

    private void a(class_4587 class_4587Var, Renderer2D renderer2D, float f2, float f3, float f4) {
        int i2 = (int) (255.0f * f4);
        float fJ = (float) this.o.j();
        Color colorA = ColorUtils.a(Theme.f, Theme.I, fJ);
        Color colorA2 = ColorUtils.a(Theme.e, Theme.K, fJ);
        Color colorA3 = Theme.a(colorA, i2);
        Color colorA4 = Theme.a(colorA2, i2);
        Color color = new Color(19, 19, 25);
        renderer2D.a(f2 - 0.5f, f3 - 0.5f, 20.0f, 20.0f, 6.0f, color, color, color, color, class_4587Var);
        renderer2D.a(f2, f3, 19.0f, 19.0f, 6.0f, colorA3, colorA3, colorA4, colorA4, class_4587Var);
        Color colorA5 = Theme.a(ColorUtils.a(Theme.b, Theme.O, fJ), i2);
        FontRenderer fontRenderer = FontManager.e[12];
        float fA = fontRenderer.a(IconGlyphs.A);
        float fB = fontRenderer.b(IconGlyphs.A);
        fontRenderer.a(IconGlyphs.A, f2 + ((19.0f - fA) / g), f3 + ((19.0f - fB) / g) + 2.5f, colorA5, class_4587Var);
    }

    public boolean a(float f2, float f3, float f4, int i2, int i3) {
        if (!GuiInput.a(((f2 + f4) - i) - 19.0f, f3 + 8.75f, 19.0f, 19.0f, i2, i3)) {
            return Bool.from(0);
        }
        if (this.r != null) {
            this.r.accept(this.m);
        }
        return Bool.from(1);
    }

    public static String a(String str, String str2, int i2, int i3, int i4, int i5) {
        return null;
    }
}
