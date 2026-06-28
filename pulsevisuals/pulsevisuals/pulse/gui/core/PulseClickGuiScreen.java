package pulse.gui.core;

import java.util.HashMap;
import java.util.Map;
import lombok.Generated;
import meteordevelopment.orbit.EventPriority;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_437;
import net.minecraft.class_4587;
import pulse.gui.core.DockPanelController;
import pulse.client.MinecraftContext;
import ru.pulse.Pulse;

public class PulseClickGuiScreen extends class_437 {
    private static final float c = 411.0f;
    private static final float d = 243.5f;
    private static final float e = 9.5f;
    private static final float f = 26.0f;
    private static final double g = 0.35d;
    private final ClickGuiFrameOverlay h;
    private final PulseLogoOverlay i;
    private final DockPanelController j;
    private final ModuleSettingsOverlay k;
    private final Map<ClickGuiTabType, ClickGuiTab> l;
    private ClickGuiTabType m;
    private ClickGuiTabType n;
    private final AnimationState o;
    private boolean p;
    private int q;
    private int r;
    private int s;
    public static int a;
    public static boolean b;
    public int clickBtn;

    public PulseClickGuiScreen() {
        super(class_2561.method_43470("Pulse"));
        String.valueOf(class_2561.method_43470(a("дЉЁкћ«дЉ‚кћ¤дЉЂкћЂдЉћкћ®", "`кџік“єкЃЎк¤ђзµєи№™в‘їи\u00adёг‘ґ~\ua7efк’¶кЃєк¤‚зµЈи№ѓ\u2435и¬”г‘»{\ua7e5к’ѕкЃ–к¤ђзµїи№№в‘№и¬Ґг‘Іw\ua7e8", 1958625433, -516364096, 402841533, 1877429)));
        this.clickBtn = 0;
        this.m = ClickGuiTabType.MODULES;
        this.n = null;
        this.o = new AnimationState();
        this.p = Bool.from(0);
        this.q = 1;
        this.r = 0;
        this.s = 0;
        this.h = new ClickGuiFrameOverlay();
        this.i = new PulseLogoOverlay();
        this.l = new HashMap();
        this.l.put(ClickGuiTabType.MODULES, new ModulesTab());
        this.l.put(ClickGuiTabType.MARKERS, new MarkersTab());
        this.l.put(ClickGuiTabType.FRIENDS, new FriendsTab());
        this.l.put(ClickGuiTabType.EVENTS, new EventsTab());
        this.l.put(ClickGuiTabType.CONFIGS, new ConfigsTab());
        this.j = new DockPanelController(this);
        this.k = new ModuleSettingsOverlay(this);
        this.o.d(1.0d);
    }

    public void a(ClickGuiTabType clickGuiTabType) {
        if (this.m != clickGuiTabType) {
            ClickGuiTab clickGuiTabA = a();
            if (clickGuiTabA instanceof ModulesTab) {
                ((ModulesTab) clickGuiTabA).k();
            }
            if (clickGuiTabA instanceof MarkersTab) {
                ((MarkersTab) clickGuiTabA).e();
            }
            this.n = this.m;
            this.m = clickGuiTabType;
            this.q = a(this.n, clickGuiTabType);
            this.p = Bool.from(1);
            this.o.d(0.0d);
            this.o.a(1.0d, g, Easing.n);
        }
    }

    public void a(ClickGuiTabType clickGuiTabType, int i) {
        if (this.m != clickGuiTabType) {
            ClickGuiTab clickGuiTabA = a();
            if (clickGuiTabA instanceof ModulesTab) {
                ((ModulesTab) clickGuiTabA).k();
            }
            if (clickGuiTabA instanceof MarkersTab) {
                ((MarkersTab) clickGuiTabA).e();
            }
            this.n = this.m;
            this.m = clickGuiTabType;
            this.q = i;
            this.p = Bool.from(1);
            this.o.d(0.0d);
            this.o.a(1.0d, g, Easing.n);
        }
    }

    private int a(ClickGuiTabType clickGuiTabType, ClickGuiTabType clickGuiTabType2) {
        return clickGuiTabType2.ordinal() <= clickGuiTabType.ordinal() ? -1 : 1;
    }

    public ClickGuiTab a() {
        return this.l.get(this.m);
    }

    public ClickGuiTab b() {
        if (this.n != null) {
            return this.l.get(this.n);
        }
        return null;
    }

    private boolean isInsideClickGui(int i, int i2, float f2, float f3) {
        return GuiInput.a(f2, f3, c, d, i, i2);
    }

    private boolean isOverOpenSettings(int i, int i2) {
        ClickGuiTab clickGuiTabA = a();
        return (clickGuiTabA instanceof ModulesTab) && ((ModulesTab) clickGuiTabA).hasOpenSettingsAt(i, i2);
    }

    protected void method_25426() {
        super.method_25426();
        HudElementManager.a().a(true);
    }

    public void method_25432() {
        HudElementManager.a().a(false);
        super.method_25432();
    }

    public void method_25394(class_332 class_332Var, int i, int i2, float f2) {
        ClickGuiTab clickGuiTabB;
        CustomHandShaderCapture.beginGuiRender();
        class_4587 class_4587VarMethod_51448 = class_332Var.method_51448();
        GuiInput.h();
        ScreenScale.a(2.0d);
        ScreenPoint screenPointA = ScreenScale.a(i, i2);
        int iA = screenPointA.a();
        int iB = screenPointA.b();
        this.r = iA;
        this.s = iB;
        GuiLayerRegistry.a().b();
        GuiLayerRegistry.a().a(iA, iB);
        float fMethod_4480 = (MinecraftContext.d.method_4480() / 4.0f) - 205.5f;
        float fMethod_4507 = (MinecraftContext.d.method_4507() / 4.0f) - 121.75f;
        Renderer2D render = Pulse.getInstance().getRender();
        IconTextureRegistry.get("\uf124댔\uf5bc랞\uf114랩\uf124댔\uf5ae랞\uf114랦\uf124댔\uf5a0랞\uf114鎼");
        this.i.a(class_4587VarMethod_51448, render, fMethod_4480, fMethod_4507, iA, iB);
        this.o.a();
        if (this.p && this.o.d()) {
            this.p = Bool.from(0);
            this.n = null;
        }
        float fJ = (float) this.o.j();
        boolean z = this.j.a() != DockPanelController.Dock.BOTTOM;
        float fMethod_44802 = (MinecraftContext.d.method_4480() / 4.0f) + 205.5f + 50.0f;
        float fMethod_45072 = (MinecraftContext.d.method_4507() / 4.0f) + 121.75f + 50.0f;
        if (this.p && this.n != null && (clickGuiTabB = b()) != null) {
            float f3 = 0.0f;
            float f4 = 0.0f;
            if (z) {
                f4 = fJ * fMethod_45072 * ((this.q - 1) ^ (-1));
            } else {
                f3 = fJ * fMethod_44802 * (-this.q);
            }
            a(class_4587VarMethod_51448, render, fMethod_4480 + f3, fMethod_4507 + f4, iA, iB, clickGuiTabB);
        }
        ClickGuiTab clickGuiTabA = a();
        if (clickGuiTabA != null) {
            if (this.p) {
                float f5 = 0.0f;
                float f6 = 0.0f;
                if (z) {
                    f6 = (1.0f - fJ) * fMethod_45072 * this.q;
                } else {
                    f5 = (1.0f - fJ) * fMethod_44802 * this.q;
                }
                a(class_4587VarMethod_51448, render, fMethod_4480 + f5, fMethod_4507 + f6, iA, iB, clickGuiTabA);
            } else {
                a(class_4587VarMethod_51448, render, fMethod_4480, fMethod_4507, iA, iB, clickGuiTabA);
            }
        }
        if (this.j.d()) {
            this.k.a(class_4587VarMethod_51448, render, fMethod_4480, fMethod_4507, iA, iB);
            if (clickGuiTabA instanceof ModulesTab) {
                ((ModulesTab) clickGuiTabA).a(class_4587VarMethod_51448, render, iA, iB);
            }
            GuiInteractionState.a().a(class_4587VarMethod_51448, render);
            this.j.b(class_4587VarMethod_51448, render, fMethod_4480, fMethod_4507, iA, iB);
            this.j.a(class_4587VarMethod_51448, render, fMethod_4480, fMethod_4507, iA, iB);
            this.k.a(class_4587VarMethod_51448, render, iA, iB);
        } else {
            this.j.a(class_4587VarMethod_51448, render, fMethod_4480, fMethod_4507, iA, iB);
            this.k.a(class_4587VarMethod_51448, render, fMethod_4480, fMethod_4507, iA, iB);
            GuiInteractionState.a().a(class_4587VarMethod_51448, render);
            if (clickGuiTabA instanceof ModulesTab) {
                ((ModulesTab) clickGuiTabA).a(class_4587VarMethod_51448, render, iA, iB);
            }
            if (clickGuiTabA instanceof MarkersTab) {
                ((MarkersTab) clickGuiTabA).a(class_4587VarMethod_51448, render, iA, iB);
            }
            if (clickGuiTabA instanceof ConfigsTab) {
                ((ConfigsTab) clickGuiTabA).a(class_4587VarMethod_51448, render);
            }
            this.k.a(class_4587VarMethod_51448, render, iA, iB);
        }
        GuiInput.i();
        super.method_25394(class_332Var, i, i2, f2);
        ScreenScale.a();
        CustomHandShaderCapture.endGuiRender();
    }

    private void a(class_4587 class_4587Var, Renderer2D renderer2D, float f2, float f3, int i, int i2, ClickGuiTab clickGuiTab) {
        this.h.a(class_4587Var, renderer2D, f2, f3, i, i2);
        this.h.b(class_4587Var, renderer2D, f2, f3, i, i2);
        if (clickGuiTab != null) {
            clickGuiTab.a(class_4587Var, renderer2D, f2, f3, i, i2);
        }
    }

    public boolean method_25402(double d2, double d3, int i) {
        if (i != 0 && i != 1) {
            return false;
        }
        this.clickBtn = i;
        ScreenPoint screenPointA = ScreenScale.a(d2, d3);
        int iA = screenPointA.a();
        int iB = screenPointA.b();
        float fMethod_4480 = (MinecraftContext.d.method_4480() / 4.0f) - 205.5f;
        float fMethod_4507 = (MinecraftContext.d.method_4507() / 4.0f) - 121.75f;
        boolean zIsOverOpenSettings = isOverOpenSettings(iA, iB);
        if (!zIsOverOpenSettings && !isInsideClickGui(iA, iB, fMethod_4480, fMethod_4507) && HudElementManager.a().a(d2, d3, i)) {
            return true;
        }
        GuiLayerRegistry.a().a(iA, iB);
        this.j.a(fMethod_4480, fMethod_4507, iA, iB);
        ClickGuiTab clickGuiTabA = a();
        if (clickGuiTabA == null) {
            return true;
        }
        if (!(clickGuiTabA instanceof ModulesTab)) {
            clickGuiTabA.a(fMethod_4480, fMethod_4507, iA, iB);
            return true;
        }
        if (zIsOverOpenSettings || iB >= fMethod_4507 + 48.0f) {
            clickGuiTabA.b(fMethod_4480, fMethod_4507, iA, iB);
            return true;
        }
        clickGuiTabA.a(fMethod_4480, fMethod_4507, iA, iB);
        return true;
    }

    public boolean method_25406(double d2, double d3, int i) {
        if (i != 0) {
            return false;
        }
        if (HudElementManager.a().b(d2, d3, i)) {
            return true;
        }
        ScreenPoint screenPointA = ScreenScale.a(d2, d3);
        int iA = screenPointA.a();
        int iB = screenPointA.b();
        float fMethod_4480 = (MinecraftContext.d.method_4480() / 4.0f) - 205.5f;
        float fMethod_4507 = (MinecraftContext.d.method_4507() / 4.0f) - 121.75f;
        GuiLayerRegistry.a().a(iA, iB);
        this.j.c(fMethod_4480, fMethod_4507, iA, iB);
        ClickGuiTab clickGuiTabA = a();
        if (clickGuiTabA == null) {
            return true;
        }
        clickGuiTabA.c(fMethod_4480, fMethod_4507, iA, iB);
        return true;
    }

    public boolean method_25403(double d2, double d3, int i, double d4, double d5) {
        if (i != 0) {
            return false;
        }
        HudElementManager.a().a(d2, d3, d4, d5);
        if (HudElementManager.a().b(d2, d3)) {
            return true;
        }
        ScreenPoint screenPointA = ScreenScale.a(d2, d3);
        int iA = screenPointA.a();
        int iB = screenPointA.b();
        float fMethod_4480 = (MinecraftContext.d.method_4480() / 4.0f) - 205.5f;
        float fMethod_4507 = (MinecraftContext.d.method_4507() / 4.0f) - 121.75f;
        try {
            this.j.a(fMethod_4480, fMethod_4507, iA, iB, d4, d5);
        } catch (Throwable th) {
        }
        try {
            ClickGuiTab clickGuiTabA = a();
            if (clickGuiTabA != null) {
                clickGuiTabA.a(fMethod_4480, fMethod_4507, iA, iB, d4, d5);
            }
            return true;
        } catch (Throwable th2) {
            return true;
        }
    }

    public boolean method_25401(double d2, double d3, double d4, double d5) {
        ScreenPoint screenPointA = ScreenScale.a(d2, d3);
        int iA = screenPointA.a();
        int iB = screenPointA.b();
        GuiLayerRegistry.a().a(iA, iB);
        boolean z = false;
        float fMethod_4480 = (MinecraftContext.d.method_4480() / 4.0f) - 205.5f;
        float fMethod_4507 = (MinecraftContext.d.method_4507() / 4.0f) - 121.75f;
        double d6 = d5 != 0.0d ? d5 : d4;
        if (d6 == 0.0d) {
            return false;
        }
        if (!isOverOpenSettings(iA, iB) && !isInsideClickGui(iA, iB, fMethod_4480, fMethod_4507) && HudElementManager.a().a(d2, d3, d6)) {
            return true;
        }
        try {
            ClickGuiTab clickGuiTabA = a();
            if (clickGuiTabA instanceof ModulesTab) {
                ((ModulesTab) clickGuiTabA).a((float) d6, iA, iB);
                z = true;
            } else if (clickGuiTabA != null) {
                clickGuiTabA.a((float) d6);
                z = true;
            }
        } catch (Throwable th) {
        }
        try {
            if (this.j != null) {
                this.j.a(fMethod_4480, fMethod_4507, iA, iB, 0.0d, (-d6) * 20.0d);
                z = true;
            }
        } catch (Throwable th2) {
        }
        return z;
    }

    public boolean method_25404(int i, int i2, int i3) {
        if (i == 256) {
            method_25419();
            return true;
        }
        ClickGuiTab clickGuiTabA = a();
        if (clickGuiTabA == null) {
            return false;
        }
        try {
            Object objInvoke = clickGuiTabA.getClass().getMethod("a", Integer.TYPE, Integer.TYPE, Integer.TYPE).invoke(clickGuiTabA, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3));
            if (objInvoke instanceof Boolean) {
                return ((Boolean) objInvoke).booleanValue();
            }
            return false;
        } catch (Throwable th) {
            return false;
        }
    }

    public boolean method_25422() {
        return true;
    }

    public boolean method_25400(char c2, int i) {
        ClickGuiTab clickGuiTabA = a();
        if ((clickGuiTabA instanceof ModulesTab) && ((ModulesTab) clickGuiTabA).a(c2, i)) {
            return true;
        }
        if ((clickGuiTabA instanceof FriendsTab) && ((FriendsTab) clickGuiTabA).a(c2, i)) {
            return true;
        }
        if ((clickGuiTabA instanceof EventsTab) && ((EventsTab) clickGuiTabA).a(c2, i)) {
            return true;
        }
        return (clickGuiTabA instanceof ConfigsTab) && ((ConfigsTab) clickGuiTabA).a(c2, i);
    }

    private void m() {
        ClickGuiTabType[] clickGuiTabTypeArrValues = ClickGuiTabType.values();
        int iOrdinal = this.m.ordinal();
        a(clickGuiTabTypeArrValues[(((iOrdinal & (-2)) + (1 & (iOrdinal ^ (-1)))) + (2 * (iOrdinal & 1))) % clickGuiTabTypeArrValues.length], 1);
    }

    private void n() {
        ClickGuiTabType[] clickGuiTabTypeArrValues = ClickGuiTabType.values();
        int iOrdinal = (this.m.ordinal() - 2) + 1;
        int length = clickGuiTabTypeArrValues.length;
        a(clickGuiTabTypeArrValues[((iOrdinal | length) + (iOrdinal & length)) % clickGuiTabTypeArrValues.length], -1);
    }

    public void c() {
        ClickGuiTab clickGuiTabA = a();
        if (clickGuiTabA instanceof ModulesTab) {
            ModulesTab modulesTab = (ModulesTab) clickGuiTabA;
            modulesTab.m();
            modulesTab.n();
        } else {
        }
        if (clickGuiTabA instanceof MarkersTab) {
            ((MarkersTab) clickGuiTabA).e();
            ((MarkersTab) clickGuiTabA).f();
        }
        if (this.j.d()) {
            this.j.e();
        }
        GuiInteractionState.a().a(Bool.from(0));
        GuiInteractionState.a().c(Bool.from(0));
        GuiInput.a();
    }

    private void o() {
        ClickGuiTab clickGuiTabA = a();
        if (clickGuiTabA instanceof ModulesTab) {
            ((ModulesTab) clickGuiTabA).o();
        }
        if (clickGuiTabA instanceof MarkersTab) {
            ((MarkersTab) clickGuiTabA).e();
            ((MarkersTab) clickGuiTabA).f();
        }
        if (this.j.d()) {
            this.j.e();
        }
    }

    public void method_25419() {
        o();
        GuiInteractionState.a().f();
        TokenSettingWidget.o();
        GuiInput.j();
        GuiInput.a();
        super.method_25419();
    }

    public void method_25420(class_332 class_332Var, int i, int i2, float f2) {
    }

    public boolean method_25421() {
        return Bool.from(0);
    }

    public static float d() {
        return c;
    }

    public static float e() {
        return d;
    }

    public static float f() {
        return 9.5f;
    }

    public static float g() {
        return f;
    }

    public FriendsTab h() {
        ClickGuiTab clickGuiTab = this.l.get(ClickGuiTabType.FRIENDS);
        if (clickGuiTab instanceof FriendsTab) {
            return (FriendsTab) clickGuiTab;
        }
        return null;
    }

    public ConfigsTab i() {
        ClickGuiTab clickGuiTab = this.l.get(ClickGuiTabType.CONFIGS);
        if (clickGuiTab instanceof ConfigsTab) {
            return (ConfigsTab) clickGuiTab;
        }
        return null;
    }

    public DockPanelController j() {
        return this.j;
    }

    @Generated
    public ClickGuiTabType k() {
        return this.m;
    }

    @Generated
    public boolean l() {
        return this.p;
    }

    public static String a(String str, String str2, int i, int i2, int i3, int i4) {
        return null;
    }
}
