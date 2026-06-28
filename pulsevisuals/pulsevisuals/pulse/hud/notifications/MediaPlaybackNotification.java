package pulse.hud.notifications;

import java.awt.Color;
import net.minecraft.class_4587;
import net.minecraft.class_634;
import net.minecraft.class_640;

public class MediaPlaybackNotification extends HudNotification {
    private static final Color m = new Color(255, 255, 255);
    private static final Color n = new Color(223, 223, 243);
    private static final Color o = new Color(255, 255, 255, 77);
    private static final Color p = new Color(76, 46, 212, 100);
    private static final Color q = new Color(115, 83, 255);
    private static final Color r = new Color(70, 46, 174);
    private static final float s = 30.0f;
    private static final float t = 5.0f;
    private static final float u = 5.0f;
    private final String v = a("з°ґк†©з°Ёк†Їз°Ўк†Єз°\u00adк†Їз°±к†Ѕз°Ёк†Їз±Єк†¬з°¶к†і", "`кџік“єкЃЎк¤ђзµєи№™в‘їи\u00adёг‘їg\ua7e2к“єкЃёк¤–зµєи№‹в‘ґи¬ігђёV\ua7e3к’ікЃ°к¤ђзµєи№ћ\u2453и¬¤г‘»s\ua7e8к’±", -2110423498, -288349098, 30496391, 3974062);
    private final AnimationState w = new AnimationState();
    private boolean x = Bool.from(1);
    public static int a;
    public static boolean b;

    public MediaPlaybackNotification() {
        this.g = 7.0f;
        this.h = 3.0f;
        this.j = Long.MAX_VALUE;
        this.w.d(1.0d);
    }

    private boolean m() {
        HudNotificationCenter hudNotificationCenterA = HudNotificationCenter.a();
        return Bool.from((hudNotificationCenterA == null || hudNotificationCenterA.i().j()) ? 1 : 0);
    }

    @Override
    public float a() {
        double d;
        FontRenderer fontRenderer = FontManager.b[15];
        FontRenderer fontRenderer2 = FontManager.a[15];
        float fA = 15.0f + 5.0f + fontRenderer.a(a("Д…\ue80dД™\ue80bДђ\ue80eДњ\ue80bДЂ\ue819Д™\ue80bЕ›\ue808Д‡\ue817", "`кџік“єкЃЎк¤ђзµєи№™в‘їи\u00adёг‘їg\ua7e2к“єкЃёк¤–зµєи№‹в‘ґи¬ігђёV\ua7e3к’ікЃ°к¤ђзµєи№ћ\u2453и¬¤г‘»s\ua7e8к’±", -2110423498, 342791348, 550652648, 2594619)) + 1.5f;
        boolean zM = m();
        if (zM != this.x) {
            this.x = zM;
            if (zM) {
                d = 1.0d;
            } else {
                d = 0.0d;
            }
            this.w.a(d, 0.15d, Easing.k);
        }
        this.w.a();
        float fJ = (float) this.w.j();
        if (fJ < 0.01f) {
            return fA;
        }
        float fA2 = fontRenderer2.a(a("Ељ", "`кџік“єкЃЎк¤ђзµєи№™в‘їи\u00adёг‘їg\ua7e2к“єкЃёк¤–зµєи№‹в‘ґи¬ігђёV\ua7e3к’ікЃ°к¤ђзµєи№ћ\u2453и¬¤г‘»s\ua7e8к’±", -2110423498, 345192005, 135455423, 4995276));
        int iO = o();
        int iN = n();
        String str = iO + a("Е•йІ Д†", "`кџік“єкЃЎк¤ђзµєи№™в‘їи\u00adёг‘їg\ua7e2к“єкЃёк¤–зµєи№‹в‘ґи¬ігђёV\ua7e3к’ікЃ°к¤ђзµєи№ћ\u2453и¬¤г‘»s\ua7e8к’±", -2110423498, 344580359, 128812727, 4383630);
        String str2 = iN + a("Е•в”ЊДҐв”™", "`кџік“єкЃЎк¤ђзµєи№™в‘їи\u00adёг‘їg\ua7e2к“єкЃёк¤–зµєи№‹в‘ґи¬ігђёV\ua7e3к’ікЃ°к¤ђзµєи№ћ\u2453и¬¤г‘»s\ua7e8к’±", -2110423498, 343365506, 364099382, 3168777);
        return fA + ((5.0f + fA2 + 5.0f + fontRenderer2.a(str) + 5.0f + fA2 + 5.0f + fontRenderer2.a(str2)) * fJ);
    }

    @Override
    public float b() {
        return 16.0f;
    }

    @Override
    public void a(class_4587 class_4587Var, Renderer2D renderer2D, float f, float f2, float f3, float f4, float f5) {
        FontRenderer fontRenderer = FontManager.b[15];
        FontRenderer fontRenderer2 = FontManager.a[15];
        float f6 = f2 + (f4 / 2.0f);
        int i = (int) (f5 * 255.0f);
        FontRenderer fontRenderer3 = FontManager.e[30];
        float fA = fontRenderer3.a(a("в„«", "`кџік“єкЃЎк¤ђзµєи№™в‘їи\u00adёг‘їg\ua7e2к“єкЃёк¤–зµєи№‹в‘ґи¬ігђёV\ua7e3к’ікЃ°к¤ђзµєи№ћ\u2453и¬¤г‘»s\ua7e8к’±", -2110423498, -2046731688, 76136673, 3286559));
        float fB = f6 - (fontRenderer3.b(a("в„«", "`кџік“єкЃЎк¤ђзµєи№™в‘їи\u00adёг‘їg\ua7e2к“єкЃёк¤–зµєи№‹в‘ґи¬ігђёV\ua7e3к’ікЃ°к¤ђзµєи№ћ\u2453и¬¤г‘»s\ua7e8к’±", -2110423498, -2046585427, 300051060, 3432820)) / 4.0f);
        renderer2D.a(f + 1.0f, fB + 2.0f, 6.5f, a(p, f5), class_4587Var);
        fontRenderer3.a(a("в„«", "`кџік“єкЃЎк¤ђзµєи№™в‘їи\u00adёг‘їg\ua7e2к“єкЃёк¤–зµєи№‹в‘ґи¬ігђёV\ua7e3к’ікЃ°к¤ђзµєи№ћ\u2453и¬¤г‘»s\ua7e8к’±", -2110423498, -2044676869, 404609251, 5341378), f + 1.0f, fB, a(q, f5), a(r, f5), class_4587Var);
        float f7 = f + fA + 5.0f;
        Color color = new Color(m.getRed(), m.getGreen(), m.getBlue(), i);
        new Color(n.getRed(), n.getGreen(), n.getBlue(), i);
        new Color(o.getRed(), o.getGreen(), o.getBlue(), (int) (o.getAlpha() * f5));
        float fB2 = (f6 - (fontRenderer.b(a("мЎ…\ue7f6мЎ™\ue7f0мЎђ\ue7f5мЎњ\ue7f0мЎЂ\ue7e2мЎ™\ue7f0м ›\ue7f3мЎ‡\ue7ec", "`кџік“єкЃЎк¤ђзµєи№™в‘їи\u00adёг‘їg\ua7e2к“єкЃёк¤–зµєи№‹в‘ґи¬ігђёV\ua7e3к’ікЃ°к¤ђзµєи№ћ\u2453и¬¤г‘»s\ua7e8к’±", -2110423498, -2047179335, 265647818, 2838912)) / 4.0f)) - 0.5f;
        fontRenderer.a(a("мЎ…дј®мЎ™дјЁмЎђдј\u00adмЎњдјЁмЎЂдјємЎ™дјЁм ›дј«мЎ‡дјґ", "`кџік“єкЃЎк¤ђзµєи№™в‘їи\u00adёг‘їg\ua7e2к“єкЃёк¤–зµєи№‹в‘ґи¬ігђёV\ua7e3к’ікЃ°к¤ђзµєи№ћ\u2453и¬¤г‘»s\ua7e8к’±", -2110423498, -2045563503, 73771074, 4454744), f7, fB2, color, class_4587Var);
        float fJ = (float) this.w.j();
        if (fJ >= 0.01f) {
            float f8 = f5 * fJ;
            Color color2 = new Color(n.getRed(), n.getGreen(), n.getBlue(), (int) (f8 * 255.0f));
            Color color3 = new Color(o.getRed(), o.getGreen(), o.getBlue(), (int) (o.getAlpha() * f8));
            float fA2 = f7 + fontRenderer.a(a("мЎ…иЄ«мЎ™иЄ\u00adмЎђиЄЁмЎњиЄ\u00adмЎЂиЄїмЎ™иЄ\u00adм ›иЄ®мЎ‡иЄ±", "`кџік“єкЃЎк¤ђзµєи№™в‘їи\u00adёг‘їg\ua7e2к“єкЃёк¤–зµєи№‹в‘ґи¬ігђёV\ua7e3к’ікЃ°к¤ђзµєи№ћ\u2453и¬¤г‘»s\ua7e8к’±", -2110423498, -2049740522, 59235344, 277725)) + 5.0f;
            fontRenderer2.a(a("м љ", "`кџік“єкЃЎк¤ђзµєи№™в‘їи\u00adёг‘їg\ua7e2к“єкЃёк¤–зµєи№‹в‘ґи¬ігђёV\ua7e3к’ікЃ°к¤ђзµєи№ћ\u2453и¬¤г‘»s\ua7e8к’±", -2110423498, -2048515399, 406644901, 1502848), fA2, fB2, color3, class_4587Var);
            float fA3 = fA2 + fontRenderer2.a(a("м љ", "`кџік“єкЃЎк¤ђзµєи№™в‘їи\u00adёг‘їg\ua7e2к“єкЃёк¤–зµєи№‹в‘ґи¬ігђёV\ua7e3к’ікЃ°к¤ђзµєи№ћ\u2453и¬¤г‘»s\ua7e8к’±", -2110423498, -2049021579, 33419110, 996668)) + 5.0f;
            String str = o() + a("м •еџ”мЎ†", "`кџік“єкЃЎк¤ђзµєи№™в‘їи\u00adёг‘їg\ua7e2к“єкЃёк¤–зµєи№‹в‘ґи¬ігђёV\ua7e3к’ікЃ°к¤ђзµєи№ћ\u2453и¬¤г‘»s\ua7e8к’±", -2110423498, -2047273485, 224193494, 2744762);
            fontRenderer2.a(str, fA3, fB2, color2, class_4587Var);
            float fA4 = fA3 + fontRenderer2.a(str) + 5.0f;
            fontRenderer2.a(a("м љ", "`кџік“єкЃЎк¤ђзµєи№™в‘їи\u00adёг‘їg\ua7e2к“єкЃёк¤–зµєи№‹в‘ґи¬ігђёV\ua7e3к’ікЃ°к¤ђзµєи№ћ\u2453и¬¤г‘»s\ua7e8к’±", -2110423498, -2048732590, 519064468, 1285657), fA4, fB2, color3, class_4587Var);
            fontRenderer2.a(n() + a("м •\uee7cмЎҐ\uee69", "`кџік“єкЃЎк¤ђзµєи№™в‘їи\u00adёг‘їg\ua7e2к“єкЃёк¤–зµєи№‹в‘ґи¬ігђёV\ua7e3к’ікЃ°к¤ђзµєи№ћ\u2453и¬¤г‘»s\ua7e8к’±", -2110423498, -2049536910, 9929315, 481337), fA4 + fontRenderer2.a(a("м љ", "`кџік“єкЃЎк¤ђзµєи№™в‘їи\u00adёг‘їg\ua7e2к“єкЃёк¤–зµєи№‹в‘ґи¬ігђёV\ua7e3к’ікЃ°к¤ђзµєи№ћ\u2453и¬¤г‘»s\ua7e8к’±", -2110423498, -2044641063, 383491293, 5377184)) + 5.0f, fB2, color2, class_4587Var);
        }
    }

    private int n() {
        if (c.field_1770 == null) {
            return 0;
        }
        try {
            return Integer.parseInt(c.field_1770.split(a("дЋҐ", "`кџік“єкЃЎк¤ђзµєи№™в‘їи\u00adёг‘їg\ua7e2к“єкЃёк¤–зµєи№‹в‘ґи¬ігђёV\ua7e3к’ікЃ°к¤ђзµєи№ћ\u2453и¬¤г‘»s\ua7e8к’±", -2110423498, 937755291, 77643270, 2574002))[0]);
        } catch (Exception e) {
            return 0;
        }
    }

    private int o() {
        class_634 class_634VarMethod_1562;
        class_640 class_640VarMethod_2871;
        if (c.field_1724 == null || (class_634VarMethod_1562 = c.method_1562()) == null || (class_640VarMethod_2871 = class_634VarMethod_1562.method_2871(c.field_1724.method_5667())) == null) {
            return 0;
        }
        return class_640VarMethod_2871.method_2959();
    }

    public static String a(String str, String str2, int i, int i2, int i3, int i4) {
        return null;
    }
}
