package pulse.gui.friends;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.util.function.Consumer;
import net.minecraft.class_1068;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_640;

public class FriendCard {
    public static final float a = 182.5f;
    public static final float b = 37.0f;
    private static final float e = 9.5f;
    private static final float f = 6.5f;
    private static final float g = 24.0f;
    private static final float h = 5.0f;
    private static final float i = 6.5f;
    private static final float j = -8.0f;
    private static final float k = 13.5f;
    private static final float l = 4.0f;
    private static final float m = 6.5f;
    private final HistoryEntry n;
    private final AnimationState o = new AnimationState();
    private final AnimationState p = new AnimationState();
    private boolean q = Bool.from(0);
    private boolean r = Bool.from(0);
    private Consumer<HistoryEntry> s;
    private float t;
    private float u;
    private float v;
    public static int c;
    public static boolean d;

    public FriendCard(HistoryEntry historyEntry) {
        this.n = historyEntry;
    }

    public HistoryEntry a() {
        return this.n;
    }

    public void a(Consumer<HistoryEntry> consumer) {
        this.s = consumer;
    }

    public void a(class_4587 class_4587Var, Renderer2D renderer2D, float f2, float f3, float f4, int i2, int i3, float f5) {
        this.t = f2;
        this.u = f3;
        this.v = f4;
        this.o.a();
        this.p.a();
        int i4 = (int) (255.0f * f5);
        boolean zB = GuiInteractionState.a().b();
        int i5 = (zB || !GuiInput.a(f2, f3, f4, 37.0f, (double) i2, (double) i3)) ? 0 : 1;
        float f6 = ((f2 + f4) - 6.5f) - k;
        float f7 = f3 + 6.5f;
        int i6 = (zB || !GuiInput.a(f6, f7, k, k, (double) i2, (double) i3)) ? 0 : 1;
        if (zB && this.q) {
            this.o.a(0.0d, 0.15d, Easing.h);
            this.q = Bool.from(0);
        } else if (!zB && Bool.from(i5) != this.q) {
            this.o.a(i5 == 0 ? 0.0d : 1.0d, 0.15d, Easing.h);
            this.q = Bool.from(i5);
        }
        if (zB && this.r) {
            this.p.a(0.0d, 0.15d, Easing.h);
            this.r = Bool.from(0);
        } else if (!zB && Bool.from(i6) != this.r) {
            this.p.a(i6 == 0 ? 0.0d : 1.0d, 0.15d, Easing.h);
            this.r = Bool.from(i6);
        }
        float fJ = (float) this.o.j();
        Color colorA = Theme.a(Theme.m, i4);
        Color colorA2 = Theme.a(Theme.n, i4);
        renderer2D.a(f2 - 0.5f, f3 - 0.5f, f4 + 1.0f, 38.0f, 9.5f, colorA, colorA, colorA2, colorA2, class_4587Var);
        Color colorA3 = ColorUtils.a(Theme.e, Theme.g, fJ);
        Color colorA4 = ColorUtils.a(Theme.f, Theme.h, fJ);
        Color colorA5 = Theme.a(colorA3, i4);
        Color colorA6 = Theme.a(colorA4, i4);
        renderer2D.a(f2, f3, f4, 37.0f, 9.5f, colorA5, colorA5, colorA6, colorA6, class_4587Var);
        float f8 = f2 + 6.5f;
        a(class_4587Var, renderer2D, f8, f3 + 6.5f, i4);
        FontRenderer fontRenderer = FontManager.a[15];
        FontRenderer fontRenderer2 = FontManager.a[11];
        float f9 = f8 + g + 6.5f;
        String strA = this.n.a();
        String strC = this.n.c();
        float fB = fontRenderer.b(strA);
        float fB2 = f3 + ((37.0f - (((fB + j) + fontRenderer2.b(strC)) - 6.0f)) / 2.0f);
        float f10 = fB2 + fB + j;
        Color colorA7 = Theme.a(Theme.a, i4);
        Color colorA8 = Theme.a(Theme.b, i4);
        fontRenderer.a(strA, f9, fB2, colorA7, class_4587Var);
        fontRenderer2.a(strC, f9, f10, colorA8, class_4587Var);
        a(class_4587Var, renderer2D, f6, f7, f5);
        if (i6 == 0 || zB) {
            return;
        }
        GuiInput.g();
    }

    private void a(class_4587 class_4587Var, Renderer2D renderer2D, float f2, float f3, int i2) {
        Color colorA = Theme.a(Theme.m, i2);
        Color colorA2 = Theme.a(Theme.n, i2);
        renderer2D.a(f2 - 0.5f, f3 - 0.5f, 25.0f, 25.0f, h, colorA, colorA, colorA2, colorA2, class_4587Var);
        class_2960 class_2960VarB = b();
        if (class_2960VarB == null) {
            renderer2D.a(f2, f3, g, g, h, Theme.a(Theme.FriendsPanel, i2), class_4587Var);
            return;
        }
        RenderSystem.setShaderTexture(0, class_2960VarB);
        Color colorA3 = Theme.a(Theme.aa, i2);
        renderer2D.a(class_2960VarB, f2, f3, g, g, h, 0.125f, 0.125f, 0.125f, 0.125f, colorA3, class_4587Var);
        renderer2D.a(class_2960VarB, f2, f3, g, g, h, 0.625f, 0.125f, 0.125f, 0.125f, colorA3, class_4587Var);
    }

    private class_2960 b() {
        class_310 class_310VarMethod_1551 = class_310.method_1551();
        if (class_310VarMethod_1551.method_1562() != null) {
            for (class_640 class_640Var : class_310VarMethod_1551.method_1562().method_2880()) {
                if (class_640Var.method_2966() != null && class_640Var.method_2966().getName() != null && class_640Var.method_2966().getName().equalsIgnoreCase(this.n.a())) {
                    return class_640Var.method_52810().comp_1626();
                }
            }
        }
        return class_1068.method_4649();
    }

    private void a(class_4587 class_4587Var, Renderer2D renderer2D, float f2, float f3, float f4) {
        int i2 = (int) (255.0f * f4);
        float fJ = (float) this.p.j();
        Color colorB = Theme.b(Theme.q, f4);
        Color colorB2 = Theme.b(Theme.n, f4);
        renderer2D.a(f2 - 0.5f, f3 - 0.5f, 14.5f, 14.5f, l, colorB, colorB, colorB2, colorB2, class_4587Var);
        Color colorA = ColorUtils.a(Theme.f, Theme.L, fJ);
        Color colorA2 = ColorUtils.a(Theme.e, Theme.M, fJ);
        Color colorA3 = Theme.a(colorA, i2);
        Color colorA4 = Theme.a(colorA2, i2);
        renderer2D.a(f2, f3, k, k, l, colorA3, colorA3, colorA4, colorA4, class_4587Var);
        FontManager.e[15].a("ﻺ", f2 + ((k - 8.0f) / 2.0f), (f3 + ((k - 8.0f) / 2.0f)) - 0.5f, Theme.a(ColorUtils.a(Theme.b, Theme.Z, fJ), i2), class_4587Var);
    }

    public boolean a(float f2, float f3, float f4, int i2, int i3) {
        if (!GuiInput.a(((f2 + f4) - 6.5f) - k, f3 + 6.5f, k, k, i2, i3)) {
            return Bool.from(0);
        }
        if (this.s != null) {
            this.s.accept(this.n);
        }
        return Bool.from(1);
    }

    public static String a(String str, String str2, int i2, int i3, int i4, int i5) {
        return null;
    }
}
