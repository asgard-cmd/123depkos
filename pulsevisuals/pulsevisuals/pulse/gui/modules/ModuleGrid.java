package pulse.gui.modules;

import java.util.List;
import meteordevelopment.orbit.EventPriority;
import net.minecraft.class_4587;
import pulse.gui.core.GuiLayerRegistry;
import pulse.module.ClientModule;

public class ModuleGrid implements ClickGuiOverlay {
    private final GuiEntrySource a;
    private static final float b = 19.0f;
    private static final float c = 48.0f;
    private static final float d = 26.0f;
    private static final float e = 6.5f;
    private static final float f = 8.0f;
    private static final float g = 2.0f;
    private float k;
    private float l;
    private float m;
    private float n;
    private int o;
    private int p;
    private boolean q = Bool.from(0);
    private final ScrollBar h = new ScrollBar(g, 25.0f);
    private final ModuleCardList i = new ModuleCardList();
    private final ModuleRowRenderer j = new ModuleRowRenderer();

    public ModuleGrid(GuiEntrySource guiEntrySource) {
        this.a = guiEntrySource;
    }

    public List<ModuleCard> a() {
        return this.i.a();
    }

    private float k() {
        int iF = this.a.f();
        float fD = PulseClickGuiScreen.d() - 38.0f;
        return iF == 1 ? fD - g : ((fD - e) / g) - 1.0f;
    }

    private float c(int i, int i2) {
        return (((int) Math.ceil(((double) i) / ((double) i2))) * 34.0f) - 8.0f;
    }

    @Override
    public void a(class_4587 class_4587Var, Renderer2D renderer2D, float f2, float f3, int i, int i2) {
        this.k = f2;
        this.l = f3;
        this.o = i;
        this.p = i2;
        this.h.a();
        List<? extends GuiEntry> listE = this.a.e();
        if (listE == null || listE.isEmpty()) {
            return;
        }
        int iF = this.a.f();
        if (iF <= 0) {
            iF = 2;
        }
        float fK = k();
        float f4 = f3 + c;
        float fE = (PulseClickGuiScreen.e() - c) - b;
        float fCeil = (((int) Math.ceil(((double) listE.size()) / ((double) iF))) * 34.0f) - 8.0f;
        if (fCeil < 0.0f) {
            fCeil = 0.0f;
        }
        float fMax = Math.max(0.0f, fCeil - fE);
        float fB = this.h.b();
        if (fB > fMax) {
            this.h.e(fMax);
            fB = fMax;
        }
        float f5 = f4 - fB;
        float f6 = f2 + b;
        float f7 = f4 + fE;
        GuiLayerRegistry.a().a(GuiLayerRegistry.Layer.CONTENT, f2, f4, PulseClickGuiScreen.d(), fE);
        for (int i3 = 0; i3 < listE.size(); i3++) {
            GuiEntry guiEntry = listE.get(i3);
            int i4 = i3 % iF;
            float f8 = f6 + (i4 * (fK + e)) + 1.0f;
            float f9 = f5 + ((i3 / iF) * 34.0f) + 1.0f;
            if (f9 + d >= f4 && f9 <= f7) {
                this.j.a(class_4587Var, renderer2D, guiEntry, f8, f9, fK, d, i, i2, false, i4 != 0, false, false);
            }
        }
        if (fCeil > fE + 1.0f) {
            this.h.a(class_4587Var, renderer2D, (f2 + PulseClickGuiScreen.d()) - 8.0f, f4, 4.0f, fCeil, fE, i, i2, false);
        }
        this.i.b(class_4587Var, renderer2D, this.k, this.l, i, i2, this.m, this.n);
    }

    private void a(class_4587 class_4587Var, Renderer2D renderer2D, List<? extends GuiEntry> list, float f2, float f3, float f4, int i, int i2) {
    }

    private boolean a(List<? extends GuiEntry> list, float f2, float f3, float f4, int i, int i2) {
        if (i2 < f3 || i2 > f3 + f4) {
            return Bool.from(0);
        }
        int iF = this.a.f();
        float fK = k();
        float fB = f3 - this.h.b();
        for (int i3 = 0; i3 < list.size(); i3++) {
            if (GuiInput.a(f2 + ((i3 % iF) * (fK + e)) + 1.0f, fB + ((i3 / iF) * 34.0f) + 1.0f, fK, d, i, i2)) {
                return Bool.from(1);
            }
        }
        return Bool.from(0);
    }

    public void a(class_4587 class_4587Var, Renderer2D renderer2D, int i, int i2) {
        this.i.b(class_4587Var, renderer2D, this.k, this.l, i, i2, this.m, this.n);
    }

    public void b() {
        this.i.b();
    }

    public void a(class_4587 class_4587Var, Renderer2D renderer2D) {
    }

    @Override
    public void a(float f2, float f3, int i, int i2) {
        b(f2, f3, i, i2);
    }

    @Override
    public void b(float f2, float f3, int i, int i2) {
        List<? extends GuiEntry> listE;
        int i3 = 0;
        try {
            Object objInvoke = Class.forName("net.minecraft.client.MinecraftClient").getMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
            Object obj = objInvoke.getClass().getField("currentScreen").get(objInvoke);
            if (obj instanceof PulseClickGuiScreen) {
                i3 = ((PulseClickGuiScreen) obj).clickBtn;
            }
        } catch (Throwable th) {
        }
        boolean z = i3 == 1;
        if (this.i.hasOpenPanelAt(i, i2)) {
            if (z) {
                this.i.f();
                return;
            } else {
                this.i.c(i, i2);
                return;
            }
        }
        float f4 = f3 + c;
        float fE = (PulseClickGuiScreen.e() - c) - 5.0f;
        if (i2 < f4 || i2 > f4 + fE || (listE = this.a.e()) == null || listE.isEmpty()) {
            return;
        }
        int iF = this.a.f();
        if (iF <= 0) {
            iF = 2;
        }
        float fK = k();
        float f5 = f2 + b;
        float fB = f4 - this.h.b();
        for (int i4 = 0; i4 < listE.size(); i4++) {
            GuiEntry guiEntry = listE.get(i4);
            int i5 = i4 % iF;
            float f6 = f5 + (i5 * (fK + e)) + 1.0f;
            float f7 = fB + ((i4 / iF) * 34.0f) + 1.0f;
            if (GuiInput.a(f6, f7, fK, d, i, i2)) {
                float fB2 = ((f6 + fK) - ModuleRowRenderer.b()) - ModuleRowRenderer.a();
                float fB3 = (f7 + 13.0f) - (ModuleRowRenderer.b() / g);
                float fD = (fB2 - ModuleRowRenderer.d()) - ModuleRowRenderer.c();
                float fC = (f7 + 13.0f) - (ModuleRowRenderer.c() / g);
                if (guiEntry.d() && guiEntry.g() && GuiInput.a(fD, fC, ModuleRowRenderer.c(), ModuleRowRenderer.c(), i, i2)) {
                    if (z) {
                        return;
                    }
                    this.i.a(guiEntry, i4, i5 != 0, f6, f7, fK, d, fD, fC);
                    return;
                } else {
                    if (!z) {
                        guiEntry.a(!guiEntry.b());
                        return;
                    }
                    if (guiEntry.d() && !guiEntry.g()) {
                        this.i.a(guiEntry, i4, i5 != 0, f6, f7, fK, d, i, i2);
                        return;
                    } else {
                        if (guiEntry.e() == null || guiEntry.e().m().isEmpty()) {
                            return;
                        }
                        this.i.a(guiEntry, i4, i5 != 0, f7, d);
                        return;
                    }
                }
            }
        }
    }

    public void c(float f2, float f3, int i, int i2) {
        this.h.d();
        this.i.e(i, i2);
    }

    public void a(float f2, float f3, int i, int i2, double d2, double d3) {
        this.i.a(i, i2, d2, d3);
        if (this.h.c()) {
            List<? extends GuiEntry> listE = this.a.e();
            this.h.a(i2, c(listE.size(), this.a.f()), (PulseClickGuiScreen.e() - c) - 18.0f);
        }
    }

    public void a(float f2) {
        try {
            if (this.i.hasOpenPanelAt(this.o, this.p)) {
                if (this.i.a(f2, this.o, this.p)) {
                    return;
                }
            }
        } catch (Throwable th) {
        }
        try {
            if (this.h.c()) {
                return;
            }
        } catch (Throwable th2) {
        }
        List<? extends GuiEntry> listE = this.a.e();
        if (listE == null || listE.isEmpty()) {
            return;
        }
        int iF = this.a.f();
        if (iF <= 0) {
            iF = 2;
        }
        this.h.a(f2, c(listE.size(), iF), (PulseClickGuiScreen.e() - c) - b);
    }

    public void a(float f2, int i, int i2) {
        this.o = i;
        this.p = i2;
        a(f2);
    }

    public boolean a(int i, int i2, int i3) {
        return this.i.a(i, i2, i3);
    }

    public boolean a(char c2, int i) {
        return this.i.a(c2, i);
    }

    public boolean c() {
        return this.i.l();
    }

    public void d() {
        this.h.e();
        this.i.i();
    }

    public void e() {
        this.i.i();
    }

    public void f() {
        this.i.j();
    }

    public void g() {
        this.i.g();
    }

    public void h() {
        this.i.h();
    }

    public void i() {
        this.i.k();
    }

    public boolean j() {
        return this.i.c();
    }

    public boolean a(int i, int i2) {
        return this.i.b(i, i2);
    }

    public ModuleCard b(int i, int i2) {
        return this.i.a(i, i2);
    }

    public boolean hasOpenSettingsAt(int i, int i2) {
        return this.i.hasOpenPanelAt(i, i2);
    }

    public void a(ClientModule clientModule) {
        this.i.a(clientModule);
    }

    public static String b(String str, String str2, int i, int i2, int i3, int i4) {
        return null;
    }

    public boolean p() {
        return this.i.l();
    }
}
