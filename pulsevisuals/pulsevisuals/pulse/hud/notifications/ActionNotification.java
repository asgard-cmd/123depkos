package pulse.hud.notifications;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Supplier;
import lombok.Generated;
import net.minecraft.class_408;
import net.minecraft.class_4587;
import org.lwjgl.glfw.GLFW;

public class ActionNotification extends HudNotification {
    private static final float a = 16.0f;
    private static final float b = 5.0f;
    private static final float m = -9.0f;
    private static final float n = 3.0f;
    private static final float o = 8.0f;
    private static final float p = 15.0f;
    private static final float q = 13.0f;
    private static final float r = 5.0f;
    private final NotificationType s;
    private final String t;
    private final String u;
    private final String v;
    private final Runnable w;
    private final Color x;
    private final Color y;
    private final Supplier<Boolean> z;
    private final boolean A;
    private List<String> B;
    private boolean C = Bool.from(0);
    private float D;
    private float E;
    private float F;
    private float G;
    private float H;
    private float I;

    public static class Builder {
        private final String b;
        private String c;
        private String d;
        private Runnable e;
        private Color f;
        private Color g;
        private Supplier<Boolean> i;
        private NotificationType a = NotificationType.BELL;
        private long h = 5000;
        private boolean j = Bool.from(0);

        public Builder(String str) {
            this.b = str;
        }

        public Builder a(NotificationType notificationType) {
            this.a = notificationType;
            return this;
        }

        public Builder a(String str) {
            this.c = str;
            return this;
        }

        public Builder a(String str, Runnable runnable) {
            this.d = str;
            this.e = runnable;
            return this;
        }

        public Builder a(Color color) {
            this.f = color;
            return this;
        }

        public Builder b(Color color) {
            this.g = color;
            return this;
        }

        public Builder a(long j) {
            this.h = j;
            return this;
        }

        public Builder a(Supplier<Boolean> supplier) {
            this.i = supplier;
            return this;
        }

        public Builder a() {
            this.j = Bool.from(1);
            return this;
        }

        public ActionNotification b() {
            return null;
        }

        public static String a(String str, String str2, int i, int i2, int i3, int i4) {
            return null;
        }
    }

    public enum NotificationType {
        BELL(IconGlyphs.d, new Color(49, 49, 69), new Color(87, 215, 106)),
        WARNING(IconGlyphs.L, new Color(243, 82, 66), new Color(243, 82, 66)),
        FIRE(IconGlyphs.m, new Color(248, 135, 64), new Color(248, 135, 64)),
        CLOUD(IconGlyphs.e, new Color(100, 72, 227), new Color(100, 72, 227));

        private final String icon;
        private final Color background;
        private final Color accent;

        NotificationType(String str, Color color, Color color2) {
            this.icon = str;
            this.background = color;
            this.accent = color2;
        }

        public String a() {
            return this.icon;
        }

        public Color b() {
            return this.background;
        }

        public Color c() {
            return this.accent;
        }

        public static String a(String str, String str2, int i, int i2, int i3, int i4) {
            return str;
        }
    }

    private ActionNotification(Builder builder) {
        this.s = builder.a;
        this.t = builder.b;
        this.u = builder.c;
        this.v = builder.d;
        this.w = builder.e;
        this.x = builder.f != null ? builder.f : this.s.b();
        this.y = builder.g != null ? builder.g : this.s.c();
        this.z = builder.i;
        this.A = builder.j;
        this.g = 9.5f;
        this.h = 7.0f;
        this.j = builder.h;
        r();
    }

    @Override
    public void e() {
        this.d.a();
        this.e.a();
        this.f.a();
        if (!this.A && !this.l && System.currentTimeMillis() - this.k > this.j) {
            f();
        }
        if (this.z == null || this.l) {
            return;
        }
        if (this.z.get().booleanValue()) {
            this.k = System.currentTimeMillis();
        } else {
            f();
        }
    }

    public boolean m() {
        return Bool.from(this.z != null ? 1 : 0);
    }

    private void r() {
        this.B = new ArrayList();
        if (this.u == null || this.u.isEmpty()) {
            return;
        }
        FontRenderer fontRenderer = FontManager.a[13];
        float fA = ((a() - m) - a) - 5.0f;
        for (String str : this.u.split(a("РёвЂќС‘", "`РєСџС–РєвЂњС”РєРѓРЋРєВ¤С’Р·ВµС”Рёв„–в„ўРІвЂ\u0098С—РёВ\u00adС‘РівЂ\u0098С—g\ua7e2РєвЂњС”РєРѓС‘РєВ¤вЂ“Р·ВµС”Рёв„–вЂ№РІвЂ\u0098Т‘РёВ¬С–РіС’С‘\\\ua7e9РєвЂ™РЋРєРѓС‘РєВ¤С“Р·ВµС—Рёв„–вЂ°РІвЂ\u0098В»РёВ¬Р€РівЂ\u0098С•}\ua7e8РєвЂ™СљРєРѓСћРєВ¤вЂ°Р·ВµВ·Рёв„–вЂћРІвЂ\u0098С•", 406301792, 738366815, 412503111, 769965))) {
            if (str.isEmpty()) {
                this.B.add(a("", "`РєСџС–РєвЂњС”РєРѓРЋРєВ¤С’Р·ВµС”Рёв„–в„ўРІвЂ\u0098С—РёВ\u00adС‘РівЂ\u0098С—g\ua7e2РєвЂњС”РєРѓС‘РєВ¤вЂ“Р·ВµС”Рёв„–вЂ№РІвЂ\u0098Т‘РёВ¬С–РіС’С‘\\\ua7e9РєвЂ™РЋРєРѓС‘РєВ¤С“Р·ВµС—Рёв„–вЂ°РІвЂ\u0098В»РёВ¬Р€РівЂ\u0098С•}\ua7e8РєвЂ™СљРєРѓСћРєВ¤вЂ°Р·ВµВ·Рёв„–вЂћРІвЂ\u0098С•", 406301792, 739016261, 451703573, 1419411));
            } else {
                String[] strArrSplit = str.split(a("РёвЂќвЂ™", "`РєСџС–РєвЂњС”РєРѓРЋРєВ¤С’Р·ВµС”Рёв„–в„ўРІвЂ\u0098С—РёВ\u00adС‘РівЂ\u0098С—g\ua7e2РєвЂњС”РєРѓС‘РєВ¤вЂ“Р·ВµС”Рёв„–вЂ№РІвЂ\u0098Т‘РёВ¬С–РіС’С‘\\\ua7e9РєвЂ™РЋРєРѓС‘РєВ¤С“Р·ВµС—Рёв„–вЂ°РІвЂ\u0098В»РёВ¬Р€РівЂ\u0098С•}\ua7e8РєвЂ™СљРєРѓСћРєВ¤вЂ°Р·ВµВ·Рёв„–вЂћРІвЂ\u0098С•", 406301792, 740769547, 310910104, 3172697));
                StringBuilder sb = new StringBuilder();
                for (String str2 : strArrSplit) {
                    if (fontRenderer.a(sb.length() == 0 ? str2 : String.valueOf(sb) + a("РёвЂќвЂ™", "`РєСџС–РєвЂњС”РєРѓРЋРєВ¤С’Р·ВµС”Рёв„–в„ўРІвЂ\u0098С—РёВ\u00adС‘РівЂ\u0098С—g\ua7e2РєвЂњС”РєРѓС‘РєВ¤вЂ“Р·ВµС”Рёв„–вЂ№РІвЂ\u0098Т‘РёВ¬С–РіС’С‘\\\ua7e9РєвЂ™РЋРєРѓС‘РєВ¤С“Р·ВµС—Рёв„–вЂ°РІвЂ\u0098В»РёВ¬Р€РівЂ\u0098С•}\ua7e8РєвЂ™СљРєРѓСћРєВ¤вЂ°Р·ВµВ·Рёв„–вЂћРІвЂ\u0098С•", 406301792, 738511490, 285612053, 914640) + str2) <= fA || sb.length() <= 0) {
                        if (sb.length() > 0) {
                            sb.append(a("РёвЂќвЂ™", "`РєСџС–РєвЂњС”РєРѓРЋРєВ¤С’Р·ВµС”Рёв„–в„ўРІвЂ\u0098С—РёВ\u00adС‘РівЂ\u0098С—g\ua7e2РєвЂњС”РєРѓС‘РєВ¤вЂ“Р·ВµС”Рёв„–вЂ№РІвЂ\u0098Т‘РёВ¬С–РіС’С‘\\\ua7e9РєвЂ™РЋРєРѓС‘РєВ¤С“Р·ВµС—Рёв„–вЂ°РІвЂ\u0098В»РёВ¬Р€РівЂ\u0098С•}\ua7e8РєвЂ™СљРєРѓСћРєВ¤вЂ°Р·ВµВ·Рёв„–вЂћРІвЂ\u0098С•", 406301792, 741722087, 562012386, 4125237));
                        }
                        sb.append(str2);
                    } else {
                        this.B.add(sb.toString());
                        sb = new StringBuilder(str2);
                    }
                }
                if (sb.length() > 0) {
                    this.B.add(sb.toString());
                }
            }
        }
    }

    @Override
    public float a() {
        if ((this.u == null || this.u.isEmpty()) && this.v == null) {
            return q + FontManager.b[15].a(this.t);
        }
        return 147.5f;
    }

    @Override
    public float b() {
        float size = 9.0f;
        if (!this.B.isEmpty()) {
            size = 9.0f + n + (this.B.size() * 8.0f);
        }
        if (this.v != null) {
            size += 20.0f;
        }
        return size;
    }

    @Override
    public void a(class_4587 class_4587Var, Renderer2D renderer2D, float f, float f2, float f3, float f4, float f5) {
        Color color;
        this.H = f - this.g;
        this.I = f2 - this.h;
        FontRenderer fontRenderer = FontManager.b[15];
        FontRenderer fontRenderer2 = FontManager.a[13];
        FontRenderer fontRenderer3 = FontManager.b[12];
        int i = (int) (f5 * 255.0f);
        float f6 = f + m;
        float f7 = (f2 + (9.0f / 2.0f)) - 8.0f;
        FontManager.e[15].a(this.s.a(), f6 + 8.0f, f7 + 4.0f, new Color(this.x.getRed(), this.x.getGreen(), this.x.getBlue(), i), class_4587Var);
        Color color2 = new Color(255, 255, 255, i);
        float f8 = f6 + a + 5.0f;
        fontRenderer.a(this.t, f8, (f7 + 8.0f) - (9.0f / 2.0f), color2, class_4587Var);
        float f9 = f2 + 9.0f;
        if (!this.B.isEmpty()) {
            f9 += n;
            Color color3 = new Color(223, 223, 243, i);
            Iterator<String> it = this.B.iterator();
            while (it.hasNext()) {
                fontRenderer2.a(it.next(), f8, f9, color3, class_4587Var);
                f9 += 8.0f;
            }
        }
        if (this.v != null) {
            this.D = f;
            this.E = f9 + 5.0f;
            this.F = f3;
            this.G = p;
            s();
            if (this.C) {
                int red = this.y.getRed();
                int iMin = Math.min(255, (red | 30) + (red & 30));
                int green = this.y.getGreen();
                color = new Color(iMin, Math.min(255, (green | 30) + (green & 30)), Math.min(255, (this.y.getBlue() - (-31)) - 1), i);
            } else {
                color = new Color(this.y.getRed(), this.y.getGreen(), this.y.getBlue(), i);
            }
            renderer2D.a(this.D, this.E, this.F, this.G, q, color, class_4587Var);
            fontRenderer3.a(this.v, this.D + ((this.F - fontRenderer3.a(this.v)) / 2.0f), (this.E + (this.G / 2.0f)) - 3.5f, new Color(255, 255, 255, i), class_4587Var);
        }
    }

    private void s() {
        if (this.v == null || c.field_1755 == null || !(c.field_1755 instanceof class_408)) {
            this.C = Bool.from(0);
            return;
        }
        double dT = t();
        double dU = u();
        this.C = Bool.from((dT < ((double) this.D) || dT > ((double) (this.D + this.F)) || dU < ((double) this.E) || dU > ((double) (this.E + this.G))) ? 0 : 1);
    }

    public void n() {
        if (this.v == null || c.field_1755 == null || !(c.field_1755 instanceof class_408)) {
            return;
        }
        double dT = t();
        double dU = u();
        if (dT >= ((double) this.D) && dT <= ((double) (this.D + this.F)) && dU >= ((double) this.E) && dU <= ((double) (this.E + this.G))) {
            GuiInput.g();
        }
    }

    private double t() {
        double[] dArr = new double[1];
        GLFW.glfwGetCursorPos(c.method_22683().method_4490(), dArr, new double[1]);
        return dArr[0] / 2.0d;
    }

    private double u() {
        double[] dArr = new double[1];
        GLFW.glfwGetCursorPos(c.method_22683().method_4490(), new double[1], dArr);
        return dArr[0] / 2.0d;
    }

    public boolean a(double d, double d2, int i) {
        return false;
    }

    public boolean o() {
        return Bool.from(this.v != null ? 1 : 0);
    }

    public static Builder a(String str) {
        return null;
    }

    @Generated
    public String p() {
        return this.t;
    }

    @Generated
    public boolean q() {
        return this.A;
    }

    public static String a(String str, String str2, int i, int i2, int i3, int i4) {
        return null;
    }
}
