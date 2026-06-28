package pulse.gui.modules;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import net.minecraft.class_2960;
import net.minecraft.class_4587;
import net.minecraft.class_7833;
import pulse.render.icons.IconTextureRegistry;
import pulse.module.ClientModule;
import pulse.settings.BooleanSetting;
import pulse.settings.ColorSetting;
import pulse.settings.KeySetting;
import pulse.settings.ModeSetting;
import pulse.settings.Setting;
import pulse.settings.SliderSetting;

public class ModuleSettingsPanel {
    public static final float a = 140.0f;
    public static final float b = 38.0f;
    public static final float c = 108.0f;
    public static final float d = 9.5f;
    public static final float e = 7.0f;
    private float l;
    private float m;
    private float n;
    private float o;
    private float p;
    private float q;
    private static final float s = 8.0f;
    private SliderSettingWidget u;
    public static int f;
    public static boolean g;
    private final AnimationState h = new AnimationState();
    private boolean i = Bool.from(0);
    private boolean j = Bool.from(0);
    private float k = 140.0f;
    private boolean r = Bool.from(1);
    private boolean v = Bool.from(0);
    private final SettingWidgetList t = new SettingWidgetList();

    public ModuleSettingsPanel() {
        this.t.b(7.0f);
        this.t.a(108.0f);
        this.u = new SliderSettingWidget("Масштаб", 1.0f, 1.0f, 2.0f, 0.1f);
        this.u.a(Bool.from(1));
        this.t.a(this.u);
        this.h.d(0.0d);
    }

    public void a(ClientModule clientModule) {
        SettingWidget settingWidgetA;
        if (this.v || clientModule == null) {
            return;
        }
        this.t.a();
        this.u = null;
        for (Setting<?> setting : clientModule.m()) {
            if (setting.m() && (settingWidgetA = a(setting)) != null) {
                this.t.a(settingWidgetA);
                if (this.u == null && (settingWidgetA instanceof SliderSettingWidget) && setting.f().equals("Масштаб")) {
                    this.u = (SliderSettingWidget) settingWidgetA;
                    this.u.a(Bool.from(1));
                }
            }
        }
        if (this.u == null) {
            this.u = new SliderSettingWidget("Масштаб", 1.0f, 1.0f, 2.0f, 0.1f);
            this.u.a(Bool.from(1));
            this.t.a(0, this.u);
        }
        this.v = Bool.from(1);
    }

    private SettingWidget a(Setting<?> setting) {
        if (setting instanceof BooleanSetting) {
            return new BooleanSettingWidget((BooleanSetting) setting);
        }
        if (setting instanceof SliderSetting) {
            return new SliderSettingWidget((SliderSetting) setting);
        }
        if (setting instanceof ModeSetting) {
            return new ModeSettingWidget((ModeSetting) setting);
        }
        if (setting instanceof ColorSetting) {
            return new ColorSettingWidget((ColorSetting) setting);
        }
        if (setting instanceof KeySetting) {
            return new KeyBindSettingWidget((KeySetting) setting);
        }
        return null;
    }

    @Deprecated
    public void a(SliderSetting sliderSetting) {
        if (this.v) {
            return;
        }
        this.t.b(this.u);
        this.u = new SliderSettingWidget(sliderSetting);
        this.u.a(Bool.from(1));
        this.t.a(0, this.u);
    }

    public void a(float f2, float f3, float f4, float f5) {
        if (this.i && !this.j) {
            a();
            return;
        }
        this.n = f2;
        this.o = f3;
        this.p = f4;
        this.q = f5;
        this.r = Bool.from(f3 - 8.0f < h() ? 0 : 1);
        this.l = Math.round((f2 + (f4 / 2.0f)) - (this.k / 2.0f));
        if (this.r) {
            this.m = Math.round((f3 - r0) - 8.0f);
        } else {
            this.m = Math.round(f3 + f5 + 8.0f);
        }
        this.i = Bool.from(1);
        this.j = Bool.from(0);
        this.h.a(1.0d, 0.25d, Easing.F);
    }

    public void a() {
        if (this.i) {
            this.j = Bool.from(1);
            this.t.g();
            this.h.a(0.0d, 0.15d, Easing.g);
        }
    }

    public void b() {
        this.i = Bool.from(0);
        this.j = Bool.from(0);
        this.h.d(0.0d);
        this.t.g();
    }

    public boolean c() {
        return this.i;
    }

    public boolean d() {
        return this.j;
    }

    public boolean e() {
        return (!this.i || this.j || this.h.j() <= 0.5d) ? Bool.from(0) : Bool.from(1);
    }

    public boolean f() {
        return (this.j && this.h.d() && this.h.j() < 0.01d) ? Bool.from(1) : Bool.from(0);
    }

    public void g() {
        this.h.a();
        if (f()) {
            this.i = Bool.from(0);
            this.j = Bool.from(0);
        }
    }

    public float h() {
        return Math.max(38.0f, Math.min(this.t.m(), 108.0f));
    }

    public void a(class_4587 class_4587Var, Renderer2D renderer2D, int i, int i2) {
        float f2;
        float f3;
        if (this.i) {
            g();
            float fJ = (float) this.h.j();
            if (fJ >= 0.01f) {
                float fH = h();
                this.l = Math.round((this.n + (this.p / 2.0f)) - (this.k / 2.0f));
                if (this.r) {
                    this.m = Math.round((this.o - fH) - 8.0f);
                } else {
                    this.m = Math.round(this.o + this.q + 8.0f);
                }
                float fMax = Math.max(0.0f, Math.min(1.0f, fJ));
                int i3 = (int) (255.0f * fMax);
                float f4 = this.l + (this.k / 2.0f);
                float f5 = this.m + (fH / 2.0f);
                float f6 = this.k * fMax;
                float f7 = fH * fMax;
                if (f6 < 1.0f || f7 < 1.0f) {
                    return;
                }
                float f8 = f4 - (f6 / 2.0f);
                float f9 = f5 - (f7 / 2.0f);
                Color colorA = Theme.a(Theme.q, i3);
                Color colorA2 = Theme.a(Theme.r, i3);
                renderer2D.a(f8 - (0.5f * fMax), f9 - (0.5f * fMax), f6 + fMax, f7 + fMax, 9.5f * fMax, colorA, colorA, colorA2, colorA2, class_4587Var);
                Color colorA3 = Theme.a(Theme.e, i3);
                Color colorA4 = Theme.a(Theme.f, i3);
                renderer2D.a(f8, f9, f6, f7, 9.5f * fMax, colorA3, colorA3, colorA4, colorA4, class_4587Var);
                IconTextureRegistry.TextureInfo info = IconTextureRegistry.getInfo(IconTextureRegistry.ARROW_V);
                if (info != null) {
                    class_2960 class_2960VarA = info.a();
                    RenderSystem.setShaderTexture(0, class_2960VarA);
                    float fB = (info.b() / 2.0f) * fMax;
                    float fC = (info.c() / 2.0f) * fMax;
                    float f10 = f8 + (f6 / 2.0f);
                    if (this.r) {
                        f2 = f9 + f7 + (fB / 2.0f) + 1.0f;
                        f3 = 90.0f;
                    } else {
                        f2 = (f9 - (fB / 2.0f)) - 1.0f;
                        f3 = -90.0f;
                    }
                    Color colorA5 = Theme.a(Theme.aa, i3);
                    class_4587Var.method_22903();
                    class_4587Var.method_46416(f10, f2, 0.0f);
                    class_4587Var.method_22907(class_7833.field_40718.rotationDegrees(f3));
                    class_4587Var.method_46416(-f10, -f2, 0.0f);
                    renderer2D.a(class_2960VarA, (f10 - (fB / 2.0f)) - 0.5f, f2 - (fC / 2.0f), fB, fC, colorA5, class_4587Var);
                    class_4587Var.method_22909();
                }
                if (fMax <= 0.1f) {
                    return;
                }
                float f11 = f9 + (7.0f * fMax);
                float f12 = (f7 - (7.0f * fMax)) - (6.0f * fMax);
                if (f12 < 1.0f || f6 < 1.0f) {
                    return;
                }
                renderer2D.b().a(f8, f11, f6, f12, 9.5f * fMax, class_4587Var);
                this.t.a(class_4587Var, renderer2D, f8, f9, f6, f7, !this.j ? i : -1, !this.j ? i2 : -1, fMax, fMax);
                renderer2D.b().a(class_4587Var);
            }
        }
    }

    public boolean a(int i, int i2) {
        return (!this.i || this.j || this.h.j() < 0.5d) ? Bool.from(0) : c(i, i2) ? this.t.a(this.l, this.m, this.k, h(), i, i2) : Bool.from(0);
    }

    public void b(int i, int i2) {
        if (this.i) {
            this.t.c(i, i2);
        }
    }

    public void a(int i, int i2, double d2, double d3) {
        if (!this.i || this.j) {
            return;
        }
        this.t.a(h(), i, i2, d2, d3);
    }

    public boolean a(float f2, int i, int i2) {
        if (!this.i || this.j) {
            return Bool.from(0);
        }
        if (c(i, i2)) {
            this.t.a(f2, h());
            return Bool.from(1);
        }
        return Bool.from(0);
    }

    public boolean c(int i, int i2) {
        return (!this.i || this.h.j() < 0.5d) ? Bool.from(0) : GuiInput.a(this.l, this.m, this.k, h(), i, i2);
    }

    public void b(float f2, float f3, float f4, float f5) {
        this.n = f2;
        this.o = f3;
        this.p = f4;
        this.q = f5;
    }

    public float i() {
        return this.u.e();
    }

    @Deprecated
    public void a(float f2) {
        this.u.a(Math.max(1.0f, Math.min(2.0f, f2)));
    }

    public void a(SettingWidget settingWidget) {
        this.t.a(settingWidget);
    }

    public SettingWidgetList j() {
        return this.t;
    }

    public static String a(String str, String str2, int i, int i2, int i3, int i4) {
        return null;
    }
}
