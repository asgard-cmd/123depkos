package pulse.hud.elements;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.class_10142;
import net.minecraft.class_10444;
import net.minecraft.class_1058;
import net.minecraft.class_1059;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_293;
import net.minecraft.class_408;
import net.minecraft.class_4587;
import net.minecraft.class_5819;
import net.minecraft.class_811;
import org.joml.Matrix4f;
import pulse.inventory.CooldownInfo;
import pulse.module.ModuleRegistry;

public class CooldownsHudElement extends HudElement {
    private static final float x = 8.5f;
    private static final float y = 8.0f;
    private static final float z = 24.0f;
    private static final float A = 16.0f;
    private static final float B = 5.0f;
    private static final float C = 10.0f;
    private static final float D = 2.5f;
    private static final float E = 12.0f;
    private static final float F = 2.0f;
    private static final float G = 12.0f;
    private static final float H = 6.0f;
    private static final float I = 6.5f;
    private static final float J = 0.5f;
    private static final float K = 100.0f;
    private static final double L = 0.2d;
    private static final long M = 1000;
    private final Map<class_1792, ActiveCooldownEntry> O;
    private final List<CooldownDefinition> P;
    private final AnimationState Q;
    private final AnimationState R;
    private final AnimationState S;
    private long T;
    private int U;
    private boolean V;
    private boolean W;
    private boolean X;
    private static final class_10444 N = new class_10444();
    private static final Color m = new Color(13, 13, 17);
    private static final Color n = new Color(17, 17, 23);
    private static final Color o = new Color(255, 255, 255);
    private static final Color p = new Color(223, 223, 243);
    private static final Color q = new Color(20, 20, 28);
    private static final Color r = new Color(16, 16, 21);
    private static final Color s = new Color(17, 17, 23);
    private static final Color t = new Color(23, 23, 30);
    private static final Color u = new Color(18, 18, 24);
    private static final Color v = new Color(115, 83, 255);
    private static final Color w = new Color(70, 46, 174);

    private static class ActiveCooldownEntry {
        final class_1792 a;
        class_1799 b;
        String c;
        String d;
        int e;
        final AnimationState f = new AnimationState();
        final AnimationState g = new AnimationState();
        boolean h = Bool.from(0);

        ActiveCooldownEntry(class_1792 class_1792Var, class_1799 class_1799Var, String str, String str2, int i) {
            this.a = class_1792Var;
            this.b = class_1799Var;
            this.c = str;
            this.d = str2;
            this.e = i;
        }

        public static String a(String str, String str2, int i, int i2, int i3, int i4) {
            return null;
        }
    }

    private static class CooldownDefinition {
        final class_1792 a;
        final String b;
        final String c;

        CooldownDefinition(class_1792 class_1792Var, String str, String str2) {
            this.a = class_1792Var;
            this.b = str;
            this.c = str2;
        }

        public static String a(String str, String str2, int i, int i2, int i3, int i4) {
            return null;
        }
    }

    private static class CooldownSnapshot {
        final class_1792 a;
        final class_1799 b;
        final String c;
        final String d;
        final int e;

        CooldownSnapshot(class_1792 class_1792Var, class_1799 class_1799Var, String str, String str2, int i) {
            this.a = class_1792Var;
            this.b = class_1799Var;
            this.c = str;
            this.d = str2;
            this.e = i;
        }

        public static String a(String str, String str2, int i, int i2, int i3, int i4) {
            return null;
        }
    }

    public CooldownsHudElement(float f, float f2) {
        super(f, f2);
        this.O = new LinkedHashMap();
        this.P = new ArrayList();
        this.Q = new AnimationState();
        this.R = new AnimationState();
        this.S = new AnimationState();
        this.T = 0L;
        this.U = 0;
        this.V = Bool.from(0);
        this.W = Bool.from(0);
        this.X = Bool.from(0);
        this.S.d(0.0d);
        u();
        a();
    }

    private void u() {
        this.P.add(new CooldownDefinition(class_1802.field_8634, b("㡚ῄ㡻῏㡭ᾊ㡏῏㡾Ῐ㡳", "`ꟳꓺꁡꤐ絺蹙⑿譸㑿g\ua7e2ꓺꁸ꤈給蹆\u2435謔㑸}\ua7ea꒱ꁾꤒ絸蹙\u2459謸㑺b\ua7e9꒻ꁴꤋ絢", -549370742, 1355490398, 224419800, 3564351), "0:00"));
        this.P.add(new CooldownDefinition(class_1802.field_8233, "Chorus Fruit", "0:00"));
        this.P.add(new CooldownDefinition(class_1802.field_8449, "Дезка", "0:00"));
    }

    private boolean v() {
        return Bool.from(((this.a.field_1755 instanceof class_408) && x().isEmpty()) ? 1 : 0);
    }

    private void w() {
        if (this.X || ModuleRegistry.COOLDOWNS_HUD == null) {
            return;
        }
        f().a(ModuleRegistry.COOLDOWNS_HUD);
        this.X = Bool.from(1);
    }

    @Override
    protected void a() {
    }

    @Override
    public void a(class_4587 class_4587Var, Renderer2D renderer2D, float f, float f2) {
    }

    private void a(class_4587 class_4587Var, Renderer2D renderer2D, FontRenderer fontRenderer, FontRenderer fontRenderer2, float f, float f2, CooldownDefinition cooldownDefinition, float f3, float f4) {
        float f5 = C * f4;
        float f6 = D * f4;
        float f7 = x * f4;
        float f8 = I * f4;
        float f9 = J * f4;
        float f10 = 12.0f * f4;
        float f11 = H * f4;
        float f12 = f2 + ((12.0f * f4) / F);
        Color colorA = a(p, f3);
        a(class_4587Var, new class_1799(cooldownDefinition.a), f, f12 - (f5 / F), f5, f3);
        fontRenderer.a(cooldownDefinition.b, f + f5 + f6, f12 - (fontRenderer.b(cooldownDefinition.b) / 4.0f), colorA, class_4587Var);
        float fA = ((fontRenderer2.a(cooldownDefinition.c) + (f8 * F)) + (f9 * F)) - (F * f4);
        float f13 = ((this.b + this.d) - f7) - fA;
        float f14 = (f12 - (f10 / F)) - f9;
        float f15 = f10 + (f9 * F);
        Color colorA2 = a(t, f3);
        Color colorA3 = a(u, f3);
        Color colorA4 = a(r, f3);
        Color colorA5 = a(s, f3);
        renderer2D.a(f13, f14, fA, f15, f11, colorA2, colorA2, colorA3, colorA3, class_4587Var);
        renderer2D.a(f13 + f9, f14 + f9, fA - (f9 * F), f10, f11 - f9, colorA4, colorA4, colorA5, colorA5, class_4587Var);
        fontRenderer2.a(cooldownDefinition.c, f13 + ((fA - fontRenderer2.a(cooldownDefinition.c)) / F), f12 - (fontRenderer2.b(cooldownDefinition.c) / 4.0f), colorA, class_4587Var);
    }

    private void a(class_4587 class_4587Var, Renderer2D renderer2D, FontRenderer fontRenderer, FontRenderer fontRenderer2, float f, float f2, ActiveCooldownEntry activeCooldownEntry, float f3, float f4) {
        float f5 = C * f4;
        float f6 = D * f4;
        float f7 = x * f4;
        float f8 = I * f4;
        float f9 = J * f4;
        float f10 = 12.0f * f4;
        float f11 = H * f4;
        float f12 = f2 + ((12.0f * f4) / F);
        Color colorA = a(p, f3);
        a(class_4587Var, activeCooldownEntry.b, f, f12 - (f5 / F), f5, f3);
        fontRenderer.a(activeCooldownEntry.c, f + f5 + f6, f12 - (fontRenderer.b(activeCooldownEntry.c) / 4.0f), colorA, class_4587Var);
        float fA = ((fontRenderer2.a(activeCooldownEntry.d) + (f8 * F)) + (f9 * F)) - (F * f4);
        float f13 = ((this.b + this.d) - f7) - fA;
        float f14 = (f12 - (f10 / F)) - f9;
        float f15 = f10 + (f9 * F);
        Color colorA2 = a(t, f3);
        Color colorA3 = a(u, f3);
        Color colorA4 = a(r, f3);
        Color colorA5 = a(s, f3);
        renderer2D.a(f13, f14, fA, f15, f11, colorA2, colorA2, colorA3, colorA3, class_4587Var);
        renderer2D.a(f13 + f9, f14 + f9, fA - (f9 * F), f10, f11 - f9, colorA4, colorA4, colorA5, colorA5, class_4587Var);
        fontRenderer2.a(activeCooldownEntry.d, f13 + ((fA - fontRenderer2.a(activeCooldownEntry.d)) / F), f12 - (fontRenderer2.b(activeCooldownEntry.d) / 4.0f), colorA, class_4587Var);
    }

    private void a(class_4587 class_4587Var, class_1799 class_1799Var, float f, float f2, float f3, float f4) {
        class_1058 class_1058VarMethod_65603;
        if (this.a.field_1724 == null || class_1799Var.method_7960() || f4 < 0.01f || this.a.field_1687 == null) {
            return;
        }
        this.a.method_65386().method_65598(N, class_1799Var, class_811.field_4317, Bool.from(0), this.a.field_1687, this.a.field_1724, 0);
        if (N.method_65606() || (class_1058VarMethod_65603 = N.method_65603(class_5819.method_43047())) == null) {
            return;
        }
        RenderSystem.setShaderTexture(0, class_1059.field_5275);
        RenderSystem.setShader(class_10142.field_53880);
        RenderSystem.enableBlend();
        FramebufferCapture.applyBlendState();
        Matrix4f matrix4fMethod_23761 = class_4587Var.method_23760().method_23761();
        float fMethod_4594 = class_1058VarMethod_65603.method_4594();
        float fMethod_4577 = class_1058VarMethod_65603.method_4577();
        float fMethod_4593 = class_1058VarMethod_65603.method_4593();
        float fMethod_4575 = class_1058VarMethod_65603.method_4575();
        int i = (int) (f4 * 255.0f);
        class_287 class_287VarMethod_60827 = class_289.method_1348().method_60827(class_293.class_5596.field_27382, class_290.field_1575);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f, f2, 0.0f).method_22913(fMethod_4594, fMethod_4593).method_1336(255, 255, 255, i);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f, f2 + f3, 0.0f).method_22913(fMethod_4594, fMethod_4575).method_1336(255, 255, 255, i);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f + f3, f2 + f3, 0.0f).method_22913(fMethod_4577, fMethod_4575).method_1336(255, 255, 255, i);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f + f3, f2, 0.0f).method_22913(fMethod_4577, fMethod_4593).method_1336(255, 255, 255, i);
        class_286.method_43433(class_287VarMethod_60827.method_60800());
        RenderSystem.disableBlend();
    }

    private Color a(Color color, float f) {
        return new Color(color.getRed(), color.getGreen(), color.getBlue(), Math.max(0, Math.min(255, (int) (color.getAlpha() * f))));
    }

    private List<CooldownSnapshot> x() {
        ArrayList arrayList = new ArrayList();
        if (this.a.field_1724 == null) {
            return arrayList;
        }
        HashSet hashSet = new HashSet();
        for (int i = 0; i < this.a.field_1724.method_31548().method_5439(); i++) {
            class_1799 class_1799VarMethod_5438 = this.a.field_1724.method_31548().method_5438(i);
            if (!class_1799VarMethod_5438.method_7960()) {
                class_1792 class_1792VarMethod_7909 = class_1799VarMethod_5438.method_7909();
                if (!hashSet.contains(class_1792VarMethod_7909)) {
                    CooldownInfo.ItemCooldownSnapshot itemCooldownSnapshotA = CooldownInfo.a(this.a.field_1724.method_7357(), class_1792VarMethod_7909);
                    if (itemCooldownSnapshotA.a()) {
                        hashSet.add(class_1792VarMethod_7909);
                        int i2 = itemCooldownSnapshotA.a;
                        int i3 = itemCooldownSnapshotA.c;
                        int i4 = (i3 ^ i2) - (2 * ((i3 ^ (-1)) & i2));
                        arrayList.add(new CooldownSnapshot(class_1792VarMethod_7909, class_1799VarMethod_5438, a(class_1799VarMethod_5438), b(i4), i4));
                    }
                }
            }
        }
        arrayList.sort(Comparator.comparingInt(cooldownSnapshot -> {
            return cooldownSnapshot.e;
        }));
        return arrayList;
    }

    private String a(class_1799 class_1799Var) {
        return class_1799Var.method_7964().getString();
    }

    private String b(int i) {
        return i <= 0 ? "0.0s" : String.format("%.1fs", Float.valueOf(i / 20.0f));
    }

    public static String b(String str, String str2, int i, int i2, int i3, int i4) {
        return null;
    }
}
