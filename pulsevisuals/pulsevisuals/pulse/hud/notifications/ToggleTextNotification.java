package pulse.hud.notifications;

import java.awt.Color;
import meteordevelopment.orbit.EventPriority;
import net.minecraft.class_4587;

public class ToggleTextNotification extends HudNotification {
    private static final Color m = new Color(87, 215, 106);
    private static final Color n = new Color(215, 87, 87);
    private static final Color o = new Color(255, 255, 255);
    private static final float p = 6.5f;
    private static final float q = 9.5f;
    private static final float r = 13.0f;
    private static final float s = 10.0f;
    private final String t;
    private boolean u;
    private final AnimationState v = new AnimationState();
    public static int a;
    public static boolean b;

    public ToggleTextNotification(String str, boolean z) {
        this.t = str;
        this.u = z;
        this.g = 8.0f;
        this.h = 4.5f;
        this.j = 1000L;
        this.v.d(!z ? 0.0d : 1.0d);
    }

    public String m() {
        return this.t;
    }

    public boolean n() {
        return this.u;
    }

    public void a(boolean z) {
        if (this.u != z) {
            this.u = z;
            this.v.a(!z ? 0.0d : 1.0d, 0.15d, Easing.h);
            this.k = System.currentTimeMillis();
            this.l = Bool.from(0);
        }
    }

    @Override
    public void e() {
        super.e();
        this.v.a();
    }

    @Override
    public float a() {
        FontRenderer fontRenderer = FontManager.b[14];
        FontRenderer fontRenderer2 = FontManager.a[12];
        float fA = fontRenderer.a(this.t);
        return fA + s + fontRenderer2.a(a("бї„лµ–бї¬лґ¦бѕ\u0098лµљбїЈлґ ", "`кџік“єкЃЎк¤ђзµєи№™в‘їи\u00adёг‘їg\ua7e2к“єкЃёк¤–зµєи№‹в‘ґи¬ігђё_\ua7e9к’±кЃ¤к¤‰зµіи№ѕв‘µи¬°г‘°~\ua7e3к’њкЃўк¤‰зµ·и№„в‘ѕ", 252798101, -1588417994, 31199787, 3130974)) + r + 60.0f;
    }

    @Override
    public float b() {
        return r;
    }

    @Override
    public void a(class_4587 class_4587Var, Renderer2D renderer2D, float f, float f2, float f3, float f4, float f5) {
        FontRenderer fontRenderer = FontManager.b[14];
        FontRenderer fontRenderer2 = FontManager.a[12];
        int i = (int) (f5 * 255.0f);
        float f6 = f2 + (f4 / 2.0f);
        Color color = new Color(o.getRed(), o.getGreen(), o.getBlue(), i);
        fontRenderer.a(this.t, f, f6 - (fontRenderer.b(this.t) / 4.0f), color, class_4587Var);
        float fJ = (float) this.v.j();
        String strA = !this.u ? a("нљ„бўЈнљ¬бЈ“н›\u0098\u18afнљЈбЈ•", "`кџік“єкЃЎк¤ђзµєи№™в‘їи\u00adёг‘їg\ua7e2к“єкЃёк¤–зµєи№‹в‘ґи¬ігђё_\ua7e9к’±кЃ¤к¤‰зµіи№ѕв‘µи¬°г‘°~\ua7e3к’њкЃўк¤‰зµ·и№„в‘ѕ", 252798101, 318031235, 398166524, 4827883) : a("нљ„зЏёнљ\u00adзЋЊн›‘зЏ·нљ«", "`кџік“єкЃЎк¤ђзµєи№™в‘їи\u00adёг‘їg\ua7e2к“єкЃёк¤–зµєи№‹в‘ґи¬ігђё_\ua7e9к’±кЃ¤к¤‰зµіи№ѕв‘µи¬°г‘°~\ua7e3к’њкЃўк¤‰зµ·и№„в‘ѕ", 252798101, 313384025, 346361431, 180673);
        float fA = fontRenderer2.a(strA) + r;
        Color colorA = ColorUtils.a(n, m, fJ);
        Color color2 = new Color(colorA.getRed(), colorA.getGreen(), colorA.getBlue(), i);
        renderer2D.a(((f + f3) - fA) + 2.0f, f6 - p, fA, r, 9.5f, color2, class_4587Var);
        fontRenderer2.a(strA, r0 + p, f6 - (fontRenderer2.b(strA) / 4.0f), color, class_4587Var);
    }

    public static String a(String str, String str2, int i, int i2, int i3, int i4) {
        return null;
    }
}
