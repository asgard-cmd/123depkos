package pulse.gui.notifications;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Consumer;
import java.util.stream.Collectors;
import meteordevelopment.orbit.EventPriority;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import pulse.hud.notifications.Notification;

public class NotificationListPanel {
    public static final float a = 115.5f;
    private static final float b = 115.5f;
    private static final float c = 134.5f;
    private static final float d = 7.5f;
    private static final float e = 5.0f;
    private static final float f = 10.0f;
    private static final float g = 4.0f;
    private static final float h = 19.5f;
    private static final float i = 5.0f;
    private static final float j = 19.5f;
    private static final float k = 6.5f;
    private static final float l = 5.0f;
    private static final float m = 2.0f;
    private static final Color n = Theme.I;
    private static final Color o = Theme.K;
    private static final Color p = Theme.O;
    private final ScrollBar u;
    private final PanelFadeOverlay v;
    private Consumer<Notification> A;
    private Consumer<Notification> B;
    private float C;
    private float D;
    private float E;
    private float F;
    private float G;
    private final List<Notification> q = new ArrayList();
    private final List<NotificationCard> r = new ArrayList();
    private Notification s = null;
    private final AnimationState w = new AnimationState();
    private boolean x = Bool.from(0);
    private String y = "";
    private List<NotificationCard> z = new ArrayList();
    private final SearchBox t = new SearchBox(91.0f, 19.5f);

    public NotificationListPanel() {
        this.t.a(this::a);
        this.u = new ScrollBar(m, 20.0f);
        this.u.b(f);
        this.u.a(Theme.b);
        this.u.b(Theme.d);
        this.v = new PanelFadeOverlay(25, 5.0f, 7.0f);
    }

    public void a(Notification notification) {
        this.q.add(notification);
        this.r.add(new NotificationCard(notification));
        NotificationStore.a(notification);
        i();
    }

    public Notification b(Notification notification) {
        int iIndexOf = this.q.indexOf(notification);
        if (iIndexOf < 0) {
            return null;
        }
        this.q.remove(iIndexOf);
        this.r.remove(iIndexOf);
        NotificationStore.b(notification);
        Notification notification2 = null;
        if (this.s == notification) {
            this.s = null;
            if (!this.q.isEmpty()) {
                notification2 = iIndexOf > 0 ? this.q.get((iIndexOf - 2) + 1) : this.q.get(0);
            }
        }
        i();
        float f2 = this.G - f;
        float fJ = j();
        if (fJ <= f2) {
            this.u.e();
        } else {
            this.u.b(fJ, f2);
        }
        return notification2;
    }

    public List<Notification> a() {
        return this.q;
    }

    public Notification b() {
        return this.s;
    }

    public void c(Notification notification) {
        this.s = notification;
        for (NotificationCard notificationCard : this.r) {
            notificationCard.a(Bool.from(notificationCard.a() == notification ? 1 : 0));
        }
    }

    public Notification c() {
        if (this.q.isEmpty()) {
            return null;
        }
        return this.q.get(0);
    }

    public Notification d() {
        return (this.s == null || !this.q.contains(this.s)) ? c() : this.s;
    }

    public void a(Consumer<Notification> consumer) {
        this.A = consumer;
    }

    public void b(Consumer<Notification> consumer) {
        this.B = consumer;
    }

    private void a(String str) {
        this.y = str.toLowerCase().trim();
        i();
        this.u.e();
    }

    public void e() {
        List<Notification> listA = NotificationStore.a();
        for (Notification notification : listA) {
            boolean z = false;
            Iterator<Notification> it = this.q.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (it.next() == notification) {
                        z = true;
                        break;
                    }
                } else {
                    break;
                }
            }
            if (!z) {
                this.q.add(notification);
                this.r.add(new NotificationCard(notification));
            }
        }
        this.q.removeIf(notification2 -> {
            boolean zContains = listA.contains(notification2);
            if (!zContains) {
                this.r.removeIf(notificationCard -> {
                    return Bool.from(notificationCard.a() == notification2 ? 1 : 0);
                });
                if (this.s == notification2) {
                    this.s = null;
                }
            }
            return Bool.from(!zContains ? 1 : 0);
        });
        i();
        if (this.s != null) {
            boolean z2 = false;
            Iterator<NotificationCard> it2 = this.z.iterator();
            while (true) {
                if (it2.hasNext()) {
                    if (it2.next().a() == this.s) {
                        z2 = true;
                        break;
                    }
                } else {
                    break;
                }
            }
            if (z2) {
                return;
            }
            this.s = null;
            if (this.A != null) {
                this.A.accept(null);
            }
        }
    }

    private void i() {
        List<NotificationCard> list = (List) (this.y.isEmpty() ? new ArrayList(this.r) : (List) this.r.stream().filter(notificationCard -> {
            return notificationCard.a().a().toLowerCase().contains(this.y);
        }).collect(Collectors.toList())).stream().filter(notificationCard2 -> {
            return d(notificationCard2.a());
        }).collect(Collectors.toList());
        list.sort((notificationCard3, notificationCard4) -> {
            boolean zJ = notificationCard3.a().j();
            if (zJ != notificationCard4.a().j()) {
                return zJ ? -1 : 1;
            }
            return Long.compare(notificationCard3.a().k(), notificationCard4.a().k());
        });
        this.z = list;
    }

    private boolean d(Notification notification) {
        MapMarkerModule mapMarkerModule;
        if (notification.j() && (mapMarkerModule = HudServiceRegistry.MAP_MARKER_MODULE) != null) {
            int iH = mapMarkerModule.h();
            String strI = mapMarkerModule.i();
            class_310 class_310VarMethod_1551 = class_310.method_1551();
            String lowerCase = class_310VarMethod_1551.method_1558() != null ? class_310VarMethod_1551.method_1558().field_3761.toLowerCase() : "";
            if (lowerCase.contains("﹒陥﹀院\ufaea陂︠陀\udb64陒\uda68鋌﹒陯﹒陥﹀院\ufaea陀ﹹ陀\udb64陒\uda68鋌﹀뉾︬陀ﹷ陒ﹰ鋸\ufe53뉽﹒덶﹀뉺\ufade陀ﹽ陀ﹷ陒ﹰ鋸\ufe53뉴﹒덶﹀뉺\ufade陀ﹻ陀ﹷ陒ﹰ鋸﹠鋉")) {
                if (notification.l() != iH) {
                    return Bool.from(0);
                }
                if (notification.m() != null && strI != null && !notification.m().equals(strI)) {
                    return Bool.from(0);
                }
            } else if (!lowerCase.contains("﹒｠﹀ｧ\ufaeaｷ龎i﹒｠﹀ｧ\ufaeaｅﹹl﹒｠﹀ｧ\ufaeaｷ\ufadcu﹒｠﹀ｧ\ufaeaｅ\uda53ｅ︥ｷ\ufadeｅ\uda68") && notification.l() != iH) {
                return Bool.from(0);
            }
            return Bool.from(1);
        }
        return Bool.from(1);
    }

    public void a(class_4587 class_4587Var, Renderer2D renderer2D, float f2, float f3, float f4, int i2, int i3, float f5) {
    }

    private void a(class_4587 class_4587Var, Renderer2D renderer2D, float f2, float f3, float f4, float f5, float f6) {
        Color colorB = Theme.b(Theme.m, f6);
        Color colorB2 = Theme.b(Theme.n, f6);
        renderer2D.a(f2 - 0.5f, f3 - 0.5f, f4 + 1.0f, f5 + 1.0f, d, colorB, colorB, colorB2, colorB2, class_4587Var);
        int i2 = (int) (255.0f * f6);
        Color colorA = Theme.a(Theme.e, i2);
        Color colorA2 = Theme.a(Theme.f, i2);
        renderer2D.a(f2, f3, f4, f5, d, colorA, colorA, colorA2, colorA2, class_4587Var);
    }

    private void a(class_4587 class_4587Var, Renderer2D renderer2D, float f2, float f3, float f4, float f5, int i2, int i3, float f6) {
        float f7 = f2 + 5.0f;
        float f8 = f3 + 5.0f;
        float f9 = f4 - f;
        float f10 = f5 - f;
        float fJ = j();
        boolean z = fJ > f10;
        if (!z) {
            this.u.e();
        }
        renderer2D.b().a(f2, f3 + (8 / m), f4, f5 - 8, class_4587Var);
        float fB = f8 - this.u.b();
        for (NotificationCard notificationCard : this.z) {
            if (fB + 27.5f >= f8 && fB <= f8 + f10) {
                notificationCard.a(class_4587Var, renderer2D, f7, fB, f9, i2, i3, f6);
            }
            fB += 32.5f;
        }
        renderer2D.b().a(class_4587Var);
        if (z) {
            this.u.a(class_4587Var, renderer2D, ((f2 + f4) - m) + 1.0f, f8, f10, fJ, f10, i2, i3, Bool.from(0));
        }
        this.v.a(class_4587Var, renderer2D, f2, f3 + 1.5f, f4, f5, f6);
    }

    private void a(class_4587 class_4587Var, Renderer2D renderer2D, float f2, float f3, int i2, int i3, float f4) {
        int i4 = (int) (255.0f * f4);
        boolean zA = GuiInput.a(f2, f3, 19.5f, 19.5f, i2, i3);
        if (zA != this.x) {
            this.w.a(zA ? 1.0d : 0.0d, 0.15d, Easing.h);
            this.x = zA;
        }
        float fJ = (float) this.w.j();
        Color colorB = Theme.b(Theme.q, f4);
        Color colorB2 = Theme.b(Theme.n, f4);
        renderer2D.a(f2 - 0.5f, f3 - 0.5f, 20.5f, 20.5f, k, colorB, colorB, colorB2, colorB2, class_4587Var);
        Color colorA = ColorUtils.a(Theme.f, n, fJ);
        Color colorA2 = ColorUtils.a(Theme.e, o, fJ);
        Color colorA3 = Theme.a(colorA, i4);
        Color colorA4 = Theme.a(colorA2, i4);
        renderer2D.a(f2, f3, 19.5f, 19.5f, k, colorA3, colorA3, colorA4, colorA4, class_4587Var);
        Color colorA5 = Theme.a(ColorUtils.a(Theme.b, p, fJ), i4);
        float f5 = f2 + ((19.5f - 5.0f) / m);
        float f6 = f3 + ((19.5f - 5.0f) / m);
        renderer2D.a(f5, (f6 + (5.0f / m)) - (1.5f / m), 5.0f, 1.5f, colorA5, class_4587Var);
        renderer2D.a((f5 + (5.0f / m)) - (1.5f / m), f6, 1.5f, 5.0f, colorA5, class_4587Var);
        if (zA) {
            GuiInput.g();
        }
    }

    private float j() {
        if (this.z.isEmpty()) {
            return 0.0f;
        }
        return (this.z.size() * 32.5f) - 5.0f;
    }

    public boolean a(float f2, float f3, float f4, int i2, int i3) {
        if (this.t.a(i2, i3)) {
            return Bool.from(1);
        }
        float f5 = f3 + f + g;
        if (GuiInput.a(f2 + 91.0f + 5.0f, f5 - 3.0f, 19.5f, 19.5f, i2, i3)) {
            k();
            return Bool.from(1);
        }
        float f6 = f5 + 19.5f + 5.0f;
        float f7 = f4 - (f6 - f3);
        float f8 = f6 + 5.0f;
        float f9 = f7 - f;
        float fJ = j();
        if (fJ > f9) {
            if (this.u.a(((f2 + 115.5f) - m) + 1.0f, f8, f9, fJ, f9, i2, i3)) {
                return Bool.from(1);
            }
        }
        float f10 = f2 + 5.0f;
        if (GuiInput.a(f10, f8, 101.5f, f9, i2, i3)) {
            float fB = f8 - this.u.b();
            for (NotificationCard notificationCard : this.z) {
                if (notificationCard.a(f10, fB, 101.5f, i2, i3)) {
                    if (notificationCard.c()) {
                        c(notificationCard.a());
                        if (this.A != null) {
                            this.A.accept(notificationCard.a());
                        }
                    }
                    return Bool.from(1);
                }
                fB += 32.5f;
            }
        }
        return Bool.from(0);
    }

    private void k() {
        class_310 class_310VarMethod_1551 = class_310.method_1551();
        int iMethod_23317 = 0;
        int iMethod_23318 = 64;
        int iMethod_23321 = 0;
        if (class_310VarMethod_1551.field_1724 != null) {
            iMethod_23317 = (int) class_310VarMethod_1551.field_1724.method_23317();
            iMethod_23318 = (int) class_310VarMethod_1551.field_1724.method_23318();
            iMethod_23321 = (int) class_310VarMethod_1551.field_1724.method_23321();
        }
        Notification notification = new Notification("膡\ue70d膠썍膡쏵拦\ue779臕\ue778ꖕ\ue779膈а膡\ue70d膠썻膓\ue3e8書\ue779臕\ue778ꖕ\ue76b膃\ue700拭\ue779臕\ue778ꖣ\ue778蔙к膡\ue70d膠썍膡썠", iMethod_23317, iMethod_23318, iMethod_23321, Theme.y, Notification.Icon.HOME);
        a(notification);
        c(notification);
        if (this.B != null) {
            this.B.accept(notification);
        }
        if (this.A != null) {
            this.A.accept(notification);
        }
    }

    public void a(int i2, int i3) {
        this.u.d();
    }

    public void a(int i2, int i3, double d2, double d3) {
        if (this.u.c()) {
            float f2 = this.G - f;
            this.u.a(i3, j(), f2);
        }
    }

    public void a(float f2, int i2, int i3) {
        float f3 = this.D + f + g + 19.5f + 5.0f;
        float f4 = this.E - 38.5f;
        if (GuiInput.a(this.C, f3, 115.5f, f4, i2, i3)) {
            this.u.a(f2, j(), f4 - f);
        }
    }

    public boolean a(int i2, int i3, int i4) {
        return this.t.c() ? this.t.a(i2, i3, i4) : Bool.from(0);
    }

    public boolean a(char c2, int i2) {
        return this.t.c() ? this.t.a(c2, i2) : Bool.from(0);
    }

    public boolean f() {
        return this.t.c();
    }

    public boolean g() {
        return this.q.isEmpty();
    }

    public static float h() {
        return 38.5f;
    }

    public static String a(String str, String str2, int i2, int i3, int i4, int i5) {
        return null;
    }
}
