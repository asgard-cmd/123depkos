package pulse.hud.notifications;

import java.awt.Color;
import net.minecraft.class_4587;

public class TextNotification extends HudNotification {
    private static final Color m = new Color(87, 215, 106);
    private static final Color n = new Color(255, 255, 255);
    private static final Color o = new Color(223, 223, 243);
    private static final Color p = new Color(255, 255, 255, 77);
    private static final float q = 12.0f;
    private static final float r = 3.0f;
    private static final float s = 3.0f;
    private final String t;
    private final String u;
    private final String v;
    public static int a;
    public static boolean b;

    public TextNotification(String str, String str2, String str3) {
        this.t = str;
        this.u = str2;
        this.v = str3;
        this.g = 8.0f;
        this.h = 4.5f;
        this.j = 3000L;
    }

    @Override
    public float a() {
        FontRenderer fontRenderer = FontManager.b[15];
        float fA = 15.0f + FontManager.a[15].a(this.t);
        return fA + 15.0f + fontRenderer.a(this.u) + 3.0f + fontRenderer.a(a("ж†Ќ", "`кџік“єкЃЎк¤ђзµєи№™в‘їи\u00adёг‘їg\ua7e2к“єкЃёк¤–зµєи№‹в‘ґи¬ігђёW\ua7f0к’°кЃїк¤‘зµ…и№ћв‘»и¬Јг‘ўa\ua7cfк’¦кЃЅк¤„зµёи№Ћ", -1454825759, 999955309, 134163351, 4160841)) + 3.0f + fontRenderer.a(this.v) + 20.0f;
    }

    @Override
    public float b() {
        return 13.0f;
    }

    @Override
    public void a(class_4587 class_4587Var, Renderer2D renderer2D, float f, float f2, float f3, float f4, float f5) {
        FontRenderer fontRenderer = FontManager.b[15];
        FontRenderer fontRenderer2 = FontManager.a[15];
        float f6 = f2 + (f4 / 2.0f);
        int i = (int) (f5 * 255.0f);
        Color color = new Color(223, 223, 255, i);
        Color color2 = new Color(255, 255, 255, i);
        Color color3 = new Color(p.getRed(), p.getGreen(), p.getBlue(), (int) (p.getAlpha() * f5));
        float fB = f6 - (fontRenderer2.b(this.t) / 4.0f);
        float f7 = f6 - 6.0f;
        FontManager.e[22].a(a("д‡Ё", "`кџік“єкЃЎк¤ђзµєи№™в‘їи\u00adёг‘їg\ua7e2к“єкЃёк¤–зµєи№‹в‘ґи¬ігђёW\ua7f0к’°кЃїк¤‘зµ…и№ћв‘»и¬Јг‘ўa\ua7cfк’¦кЃЅк¤„зµёи№Ћ", -1454825759, -1394148277, 503801927, 272231), f, f7 + 0.5f, new Color(m.getRed(), m.getGreen(), m.getBlue(), i), class_4587Var);
        fontRenderer2.a(this.t, f + 15.0f, fB, color, class_4587Var);
        float fA = fontRenderer.a(a("\ua8cd", "`кџік“єкЃЎк¤ђзµєи№™в‘їи\u00adёг‘їg\ua7e2к“єкЃёк¤–зµєи№‹в‘ґи¬ігђёW\ua7f0к’°кЃїк¤‘зµ…и№ћв‘»и¬Јг‘ўa\ua7cfк’¦кЃЅк¤„зµёи№Ћ", -1454825759, -1394337541, 103538838, 82967));
        float fA2 = fontRenderer.a(this.u);
        float fA3 = (f + f3) - ((((fA2 + 3.0f) + fA) + 3.0f) + fontRenderer.a(this.v));
        fontRenderer.a(this.u, fA3, fB, color2, class_4587Var);
        fontRenderer.a(a("\ua8cd", "`кџік“єкЃЎк¤ђзµєи№™в‘їи\u00adёг‘їg\ua7e2к“єкЃёк¤–зµєи№‹в‘ґи¬ігђёW\ua7f0к’°кЃїк¤‘зµ…и№ћв‘»и¬Јг‘ўa\ua7cfк’¦кЃЅк¤„зµёи№Ћ", -1454825759, -1389368794, 344313960, 5051714), fA3 + fA2 + 3.0f, fB, color3, class_4587Var);
        fontRenderer.a(this.v, r0 + fA + 3.0f, fB, color2, class_4587Var);
    }

    public static String a(String str, String str2, int i, int i2, int i3, int i4) {
        return null;
    }
}
