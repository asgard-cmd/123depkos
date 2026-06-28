package pulse.hud.elements;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import meteordevelopment.orbit.EventPriority;
import net.minecraft.class_1291;
import net.minecraft.class_1293;
import net.minecraft.class_1294;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_2960;
import net.minecraft.class_332;
import net.minecraft.class_408;
import net.minecraft.class_4587;
import net.minecraft.class_6880;
import pulse.effects.PotionEffectService;
import pulse.module.ModuleRegistry;

public class PotionsHudElement extends HudElement {
    private static final Color o = new Color(13, 13, 17);
    private static final Color p = new Color(17, 17, 23);
    private static final Color q = new Color(255, 255, 255);
    private static final Color r = new Color(223, 223, 243);
    private static final Color s = new Color(20, 20, 28);
    private static final Color t = new Color(16, 16, 21);
    private static final Color u = new Color(17, 17, 23);
    private static final Color v = new Color(23, 23, 30);
    private static final Color w = new Color(18, 18, 24);
    private static final Color x = new Color(255, 100, 100);
    private static final Color y = new Color(115, 83, 255);
    private static final Color z = new Color(70, 46, 174);
    private static final float A = 8.5f;
    private static final float B = 8.0f;
    private static final float C = 24.0f;
    private static final float D = 16.0f;
    private static final float E = 5.0f;
    private static final float F = 8.0f;
    private static final float G = 2.5f;
    private static final float H = 12.0f;
    private static final float I = 2.0f;
    private static final float J = 12.0f;
    private static final float K = 6.0f;
    private static final float L = 6.5f;
    private static final float M = 0.5f;
    private static final float N = 112.0f;
    private static final int O = 200;
    private static final double P = 0.2d;
    private static final long Q = 1000;
    private static final float R = 6.0f;
    private static final float S = 1.0f;
    private final Map<class_6880<class_1291>, ActiveEffectEntry> T;
    private final List<PotionDefinition> U;
    private final AnimationState V;
    private final AnimationState W;
    private final AnimationState X;
    private final Map<String, ActivePotionEntry> Y;
    private final AnimationState Z;
    private long aa;
    private int FriendCard;
    private boolean CosmeticModelRenderer;
    private boolean CosmeticModelLoader;
    private boolean ModelPart;
    public static int m;
    public static boolean n;

    private static class ActiveEffectEntry {
        final class_6880<class_1291> a;
        String b;
        String c;
        int d;
        final AnimationState e = new AnimationState();
        final AnimationState f = new AnimationState();
        boolean g = Bool.from(0);
        public static int h;
        public static boolean i;

        ActiveEffectEntry(class_6880<class_1291> class_6880Var, String str, String str2, int i2) {
            this.a = class_6880Var;
            this.b = str;
            this.c = str2;
            this.d = i2;
        }

        public static String a(String str, String str2, int i2, int i3, int i4, int i5) {
            return null;
        }
    }

    private static class ActivePotionEntry {
        final String a;
        String b;
        int c;
        class_6880<class_1291> d;
        class_1792 e;
        boolean f;
        boolean g;
        final AnimationState h = new AnimationState();
        final AnimationState i = new AnimationState();
        boolean j = Bool.from(0);
        public static int k;
        public static boolean l;

        ActivePotionEntry(String str, String str2, int i, class_6880<class_1291> class_6880Var, class_1792 class_1792Var, boolean z, boolean z2) {
            this.a = str;
            this.b = str2;
            this.c = i;
            this.d = class_6880Var;
            this.e = class_1792Var;
            this.f = z;
            this.g = z2;
        }

        public static String a(String str, String str2, int i, int i2, int i3, int i4) {
            return null;
        }
    }

    private static class EffectEntry {
        final class_6880<class_1291> a;
        final String b;
        final String c;
        final int d;
        public static int e;
        public static boolean f;

        EffectEntry(class_6880<class_1291> class_6880Var, String str, String str2, int i) {
            this.a = class_6880Var;
            this.b = str;
            this.c = str2;
            this.d = i;
        }

        public static String a(String str, String str2, int i, int i2, int i3, int i4) {
            return null;
        }
    }

    private static class PotionDefinition {
        final class_6880<class_1291> a;
        final String b;
        final String c;
        public static int d;
        public static boolean e;

        PotionDefinition(class_6880<class_1291> class_6880Var, String str, String str2) {
            this.a = class_6880Var;
            this.b = str;
            this.c = str2;
        }

        public static String a(String str, String str2, int i, int i2, int i3, int i4) {
            return null;
        }
    }

    private static class PotionSnapshot {
        final String a;
        final String b;
        final int c;
        final class_6880<class_1291> d;
        final class_1792 e;
        final boolean f;
        final boolean g;
        public static int h;
        public static boolean i;

        PotionSnapshot(String str, String str2, int i2, class_6880<class_1291> class_6880Var, class_1792 class_1792Var, boolean z, boolean z2) {
            this.a = str;
            this.b = str2;
            this.c = i2;
            this.d = class_6880Var;
            this.e = class_1792Var;
            this.f = z;
            this.g = z2;
        }

        public static String a(String str, String str2, int i2, int i3, int i4, int i5) {
            return null;
        }
    }

    public PotionsHudElement(float f, float f2) {
        super(f, f2);
        this.T = new LinkedHashMap();
        this.U = new ArrayList();
        this.V = new AnimationState();
        this.W = new AnimationState();
        this.X = new AnimationState();
        this.Y = new LinkedHashMap();
        this.Z = new AnimationState();
        this.aa = 0L;
        this.FriendCard = 0;
        this.CosmeticModelRenderer = Bool.from(0);
        this.CosmeticModelLoader = Bool.from(0);
        this.ModelPart = Bool.from(0);
        this.X.d(0.0d);
        v();
        a();
    }

    private void u() {
        PotionsHud potionsHud;
        if (this.ModelPart || (potionsHud = ModuleRegistry.POTIONS_HUD) == null) {
            return;
        }
        f().a(potionsHud);
        this.ModelPart = Bool.from(1);
    }

    private void v() {
        this.U.add(new PotionDefinition(class_1294.field_5904, b("иЏЋ\ud7afиЏёнћєиЏ№\ud7ffиЏ”", "`кџік“єкЃЎк¤ђзµєи№™в‘їи\u00adёг‘їg\ua7e2к“єкЃёк¤€зµ¦и№†\u2435и¬‡г‘ёf\ua7efк’єкЃїк¤–зµ•и№…в‘·и¬§г‘ё|\ua7e3к’»кЃҐ", -1572456974, -360100335, 242072065, 5464496), "땍ዷ뇘ው酏㛜땍ዷ뇘ው酏ዶ"));
        this.U.add(new PotionDefinition(class_1294.field_5910, "땍媀땾媺뇎帴땍媀땲媺뇎媋땍媀딣媺뇎媎땍媀뇜媺뇎帨땍媄땰媺뇎纯", "땍ř뇘ŷ땴Ū땾\u05ff땐Č"));
        this.U.add(new PotionDefinition(class_1294.field_5918, "땍葽酏葊땷ꁈ땍葽땲葊땷ꁦ땍葹땰葊땷胒땍葽딤葊땷葱땍葽뗤葊땷葱땍葽뇜葊땷ꁮ땍葽딣葊땷ꁪ땍葽딤葊땶ꁫ땍葽酨", "땍ㅲ뇘ㅊ酗ㄪ땍ㅲ뇘ㅊ酗ᕉ"));
    }

    private boolean w() {
        return ((this.a.field_1755 instanceof class_408) && y().isEmpty()) ? Bool.from(1) : Bool.from(0);
    }

    @Override
    protected void a() {
        float f;
        u();
        boolean zW = w();
        List<EffectEntry> listY = y();
        float fG = g();
        float f2 = A * fG;
        float f3 = C * fG;
        float f4 = E * fG;
        float f5 = 8.0f * fG;
        float f6 = G * fG;
        float f7 = 12.0f * fG;
        float f8 = I * fG;
        float f9 = L * fG;
        float f10 = M * fG;
        float f11 = N * fG;
        int iRound = Math.round(15.0f * fG);
        int iRound2 = Math.round(14.0f * fG);
        FontRenderer fontRenderer = FontManager.a[Math.max(10, Math.min(48, iRound))];
        FontRenderer fontRenderer2 = FontManager.a[Math.max(10, Math.min(48, iRound2))];
        if (zW) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.aa >= Q) {
                int i = this.FriendCard;
                this.FriendCard = ((2 * (i | 1)) - (i ^ 1)) % this.U.size();
                this.aa = jCurrentTimeMillis;
            }
        }
        HashSet hashSet = new HashSet();
        Iterator<EffectEntry> it = listY.iterator();
        while (it.hasNext()) {
            hashSet.add(it.next().a);
        }
        for (ActiveEffectEntry activeEffectEntry : this.T.values()) {
            if (!hashSet.contains(activeEffectEntry.a) && !activeEffectEntry.g) {
                activeEffectEntry.g = Bool.from(1);
                activeEffectEntry.e.a(0.0d, P, Easing.h);
            }
        }
        int i2 = 0;
        for (EffectEntry effectEntry : listY) {
            ActiveEffectEntry activeEffectEntry2 = this.T.get(effectEntry.a);
            if (activeEffectEntry2 == null) {
                ActiveEffectEntry activeEffectEntry3 = new ActiveEffectEntry(effectEntry.a, effectEntry.b, effectEntry.c, effectEntry.d);
                activeEffectEntry3.e.d(0.0d);
                activeEffectEntry3.e.a(1.0d, P, Easing.h);
                activeEffectEntry3.f.d(i2);
                this.T.put(effectEntry.a, activeEffectEntry3);
            } else {
                activeEffectEntry2.b = effectEntry.b;
                activeEffectEntry2.c = effectEntry.c;
                activeEffectEntry2.d = effectEntry.d;
                activeEffectEntry2.g = Bool.from(0);
                if (activeEffectEntry2.e.i() < 1.0d) {
                    activeEffectEntry2.e.a(1.0d, P, Easing.h);
                }
                if (Math.abs(activeEffectEntry2.f.i() - ((double) i2)) > 0.01d) {
                    activeEffectEntry2.f.a(i2, P, Easing.h);
                }
            }
            i2++;
        }
        this.T.entrySet().removeIf(entry -> {
            return (!((ActiveEffectEntry) entry.getValue()).g || ((ActiveEffectEntry) entry.getValue()).e.j() >= 0.01d) ? Bool.from(0) : Bool.from(1);
        });
        for (ActiveEffectEntry activeEffectEntry4 : this.T.values()) {
            activeEffectEntry4.e.a();
            activeEffectEntry4.f.a();
        }
        List<PotionSnapshot> listEmptyList = !(ModuleRegistry.POTIONS_HUD != null && ModuleRegistry.POTIONS_HUD.n().k().booleanValue()) ? Collections.emptyList() : x();
        HashSet hashSet2 = new HashSet();
        Iterator<PotionSnapshot> it2 = listEmptyList.iterator();
        while (it2.hasNext()) {
            hashSet2.add(it2.next().a);
        }
        for (ActivePotionEntry activePotionEntry : this.Y.values()) {
            if (!hashSet2.contains(activePotionEntry.a) && !activePotionEntry.j) {
                activePotionEntry.j = Bool.from(1);
                activePotionEntry.h.a(0.0d, P, Easing.h);
            }
        }
        int i3 = 0;
        for (PotionSnapshot potionSnapshot : listEmptyList) {
            ActivePotionEntry activePotionEntry2 = this.Y.get(potionSnapshot.a);
            if (activePotionEntry2 == null) {
                ActivePotionEntry activePotionEntry3 = new ActivePotionEntry(potionSnapshot.a, potionSnapshot.b, potionSnapshot.c, potionSnapshot.d, potionSnapshot.e, potionSnapshot.f, potionSnapshot.g);
                activePotionEntry3.h.d(0.0d);
                activePotionEntry3.h.a(1.0d, P, Easing.h);
                activePotionEntry3.i.d(i3);
                this.Y.put(potionSnapshot.a, activePotionEntry3);
            } else {
                activePotionEntry2.b = potionSnapshot.b;
                activePotionEntry2.c = potionSnapshot.c;
                activePotionEntry2.d = potionSnapshot.d;
                activePotionEntry2.e = potionSnapshot.e;
                activePotionEntry2.f = potionSnapshot.f;
                activePotionEntry2.g = potionSnapshot.g;
                activePotionEntry2.j = Bool.from(0);
                if (activePotionEntry2.h.i() < 1.0d) {
                    activePotionEntry2.h.a(1.0d, P, Easing.h);
                }
                if (Math.abs(activePotionEntry2.i.i() - ((double) i3)) <= 0.01d) {
                } else {
                    activePotionEntry2.i.a(i3, P, Easing.h);
                }
            }
            i3++;
        }
        this.Y.entrySet().removeIf(entry2 -> {
            return (!((ActivePotionEntry) entry2.getValue()).j || ((ActivePotionEntry) entry2.getValue()).h.j() >= 0.01d) ? Bool.from(0) : Bool.from(1);
        });
        for (ActivePotionEntry activePotionEntry4 : this.Y.values()) {
            activePotionEntry4.h.a();
            activePotionEntry4.i.a();
        }
        int i4 = 0;
        Iterator<ActivePotionEntry> it3 = this.Y.values().iterator();
        while (it3.hasNext()) {
            if (!it3.next().j) {
                i4++;
            }
        }
        boolean z2 = i4 > 0;
        if (z2 && this.Z.i() < 1.0d) {
            this.Z.a(1.0d, P, Easing.h);
        } else if (!z2 && this.Z.i() > 0.0d) {
            this.Z.a(0.0d, P, Easing.h);
        }
        this.Z.a();
        boolean z3 = this.CosmeticModelLoader;
        this.CosmeticModelLoader = Bool.from(0);
        int i5 = 0;
        if (zW) {
            this.CosmeticModelLoader = Bool.from(1);
            i5 = 1;
        } else {
            Iterator<ActiveEffectEntry> it4 = this.T.values().iterator();
            while (it4.hasNext()) {
                if (!it4.next().g) {
                    this.CosmeticModelLoader = Bool.from(1);
                    i5++;
                }
            }
        }
        if (this.CosmeticModelLoader && !z3) {
            this.X.a(1.0d, P, Easing.h);
        } else if (!this.CosmeticModelLoader && z3) {
            this.X.a(0.0d, P, Easing.h);
        } else if (this.CosmeticModelLoader && this.X.i() < 1.0d) {
            this.X.a(1.0d, P, Easing.h);
        }
        this.X.a();
        float fA = 0.0f;
        if (zW) {
            PotionDefinition potionDefinition = this.U.get(this.FriendCard);
            fA = f5 + f6 + fontRenderer.a(potionDefinition.b) + (f6 * I) + fontRenderer2.a(potionDefinition.c) + (f9 * I) + (f10 * I);
        } else {
            for (ActiveEffectEntry activeEffectEntry5 : this.T.values()) {
                if (!activeEffectEntry5.g) {
                    fA = Math.max(fA, f5 + f6 + fontRenderer.a(activeEffectEntry5.b) + (f6 * I) + fontRenderer2.a(activeEffectEntry5.c) + (f9 * I) + (f10 * I));
                }
            }
        }
        for (ActivePotionEntry activePotionEntry5 : this.Y.values()) {
            if (!activePotionEntry5.j) {
                fA = Math.max(fA, f5 + f6 + fontRenderer.a(activePotionEntry5.a) + (f6 * I) + fontRenderer2.a(activePotionEntry5.b) + (f9 * I) + (f10 * I));
            }
        }
        float fMax = (f2 * I) + Math.max(f11, fA);
        float f12 = S * fG;
        if (i5 != 0) {
            f = (i5 * f7) + ((i5 - 1) * f8);
        } else {
            f = 0.0f;
        }
        float f13 = f;
        float f14 = 0.0f;
        if (i4 > 0) {
            float f15 = 6.0f * fG;
            f14 = f15 + (S * fG) + f15 + (i4 * f7) + ((i4 - 1) * f8);
        }
        float f16 = f3 + f12 + f4 + f13 + f14 + f4 + (I * fG);
        if (this.CosmeticModelRenderer) {
            if (Math.abs(this.W.i() - ((double) fMax)) > 0.5d) {
                this.W.a(fMax, P, Easing.h);
            }
            if (Math.abs(this.V.i() - ((double) f16)) > 0.5d) {
                this.V.a(f16, P, Easing.h);
            }
        } else {
            this.W.d(fMax);
            this.V.d(f16);
            this.CosmeticModelRenderer = Bool.from(1);
        }
        this.W.a();
        this.V.a();
        this.d = (float) this.W.j();
        this.e = (float) this.V.j();
    }

    @Override
    public void a(class_4587 class_4587Var, Renderer2D renderer2D, float f, float f2) {
        float f3;
        float f4;
        if (this.a.field_1724 != null) {
            a();
            float fJ = (float) this.X.j();
            if (fJ >= 0.01f) {
                boolean zW = w();
                float fG = g();
                float f5 = A * fG;
                float f6 = 8.0f * fG;
                float f7 = C * fG;
                float f8 = D * fG;
                float f9 = E * fG;
                float f10 = 12.0f * fG;
                float f11 = I * fG;
                int iRound = Math.round(D * fG);
                int iRound2 = Math.round(15.0f * fG);
                int iRound3 = Math.round(14.0f * fG);
                boolean z2 = fJ < 0.99f;
                if (z2) {
                    renderer2D.c(this.b, this.c, this.d, this.e, class_4587Var);
                }
                float f12 = !z2 ? fJ : S;
                FontRenderer fontRenderer = FontManager.b[Math.max(10, Math.min(48, iRound))];
                FontRenderer fontRenderer2 = FontManager.a[Math.max(10, Math.min(48, iRound2))];
                FontRenderer fontRenderer3 = FontManager.a[Math.max(10, Math.min(48, iRound3))];
                Color colorA = a(o, f12);
                Color colorA2 = a(p, f12);
                renderer2D.a(this.b, this.c, this.d, this.e, f6, colorA, colorA, colorA2, colorA2, class_4587Var);
                float f13 = this.b + f5;
                float f14 = this.c + (f7 / I);
                FontManager.e[Math.max(12, Math.min(48, Math.round(22.0f * fG)))].a("䊵\u2efc枚", (f13 + ((f8 - r0.a("䊵蹬枚")) / I)) - 4.0f, (f14 - (r0.b("䊵\udf7c枚") / 4.0f)) + M, a(y, f12), a(z, f12), class_4587Var);
                fontRenderer.a("䊻巐䈝嶷䘫夯䊻巐䋞嶷䘫天䊻巐暵嶷䘫央䊻巐暘", (f13 + f8) - (I * fG), (f14 - (fontRenderer.b("䊻蟴䈝螞䊃ꎖ䊻蟴䋞螞䊃螩䊻蟴暵螞䊃ꌊ䊻蟴暘") / 4.0f)) + (S * fG), a(q, f12), class_4587Var);
                float f15 = this.c + f7;
                renderer2D.a(this.b, f15, this.d, S * fG, 0.0f, a(s, f12), class_4587Var);
                renderer2D.b().a(this.b, f15 + (S * fG), this.d, (this.e - f7) - (S * fG), 0.0f, class_4587Var);
                float f16 = f15 + (S * fG) + f9;
                int i = 0;
                if (zW) {
                    i = 1;
                } else {
                    Iterator<ActiveEffectEntry> it = this.T.values().iterator();
                    while (it.hasNext()) {
                        if (!it.next().g) {
                            i++;
                        }
                    }
                }
                if (zW) {
                    a(class_4587Var, renderer2D, fontRenderer2, fontRenderer3, f13, f16, this.U.get(this.FriendCard), f12, fG);
                } else {
                    for (ActiveEffectEntry activeEffectEntry : this.T.values()) {
                        float fJ2 = (float) activeEffectEntry.e.j();
                        if (z2) {
                            f4 = fJ2;
                            if (n) {
                            }
                        } else {
                            f4 = fJ2 * fJ;
                        }
                        float f17 = f4;
                        if (f17 >= 0.01f) {
                            a(class_4587Var, renderer2D, fontRenderer2, fontRenderer3, f13, f16 + (((float) activeEffectEntry.f.j()) * (f10 + f11)), activeEffectEntry, f17, fG);
                        }
                    }
                }
                float fJ3 = (float) this.Z.j();
                if (fJ3 > 0.01f && !zW) {
                    float f18 = 6.0f * fG;
                    float f19 = S * fG;
                    float f20 = f16 + (i * (f10 + f11));
                    if (i > 0) {
                        f20 -= f11;
                    }
                    float f21 = f20 + f18;
                    if (z2) {
                        f3 = 1.0f;
                    } else {
                        f3 = fJ;
                    }
                    renderer2D.a(this.b, f21, this.d, f19, 0.0f, a(s, fJ3 * f3), class_4587Var);
                    float f22 = f21 + f19 + f18;
                    for (ActivePotionEntry activePotionEntry : this.Y.values()) {
                        float fJ4 = ((float) activePotionEntry.h.j()) * fJ3 * (!z2 ? fJ : S);
                        if (fJ4 >= 0.01f) {
                            a(class_4587Var, renderer2D, fontRenderer2, fontRenderer3, f13, f22 + (((float) activePotionEntry.i.j()) * (f10 + f11)), activePotionEntry, fJ4, fG);
                        }
                    }
                }
                renderer2D.b().a(class_4587Var);
                if (z2) {
                    renderer2D.a(fJ, class_4587Var);
                }
            }
        }
    }

    private void a(class_4587 class_4587Var, Renderer2D renderer2D, FontRenderer fontRenderer, FontRenderer fontRenderer2, float f, float f2, PotionDefinition potionDefinition, float f3, float f4) {
        float f5 = 8.0f * f4;
        float f6 = G * f4;
        float f7 = A * f4;
        float f8 = L * f4;
        float f9 = M * f4;
        float f10 = 12.0f * f4;
        float f11 = 6.0f * f4;
        float f12 = f2 + ((12.0f * f4) / I);
        Color colorA = a(r, f3);
        Color colorA2 = a(Color.WHITE, f3);
        class_2960 class_2960VarB = b(potionDefinition.a);
        float f13 = f12 - (f5 / I);
        if (class_2960VarB != null) {
            renderer2D.a(class_2960VarB, f, f13, f5, f5, colorA2, class_4587Var);
        } else {
            renderer2D.a(f, f13, f5, f5, I * f4, colorA, class_4587Var);
        }
        fontRenderer.a(potionDefinition.b, f + f5 + f6, f12 - (fontRenderer.b(potionDefinition.b) / 4.0f), colorA, class_4587Var);
        float fA = ((fontRenderer2.a(potionDefinition.c) + (f8 * I)) + (f9 * I)) - (I * f4);
        float f14 = ((this.b + this.d) - f7) - fA;
        float f15 = (f12 - (f10 / I)) - f9;
        float f16 = f10 + (f9 * I);
        Color colorA3 = a(v, f3);
        Color colorA4 = a(w, f3);
        Color colorA5 = a(t, f3);
        Color colorA6 = a(u, f3);
        renderer2D.a(f14, f15, fA, f16, f11, colorA3, colorA3, colorA4, colorA4, class_4587Var);
        renderer2D.a(f14 + f9, f15 + f9, fA - (f9 * I), f10, f11 - f9, colorA5, colorA5, colorA6, colorA6, class_4587Var);
        fontRenderer2.a(potionDefinition.c, f14 + ((fA - fontRenderer2.a(potionDefinition.c)) / I), f12 - (fontRenderer2.b(potionDefinition.c) / 4.0f), colorA, class_4587Var);
        float fA2 = f + f5 + f6 + fontRenderer.a(potionDefinition.b) + f6;
        float f17 = f14 - f6;
        if (f17 <= fA2 + (E * f4)) {
            return;
        }
        renderer2D.a(fA2, f12 - (M * f4), f17 - fA2, S * f4, 0.0f, a(s, f3), class_4587Var);
    }

    private void a(class_4587 class_4587Var, Renderer2D renderer2D, FontRenderer fontRenderer, FontRenderer fontRenderer2, float f, float f2, ActiveEffectEntry activeEffectEntry, float f3, float f4) {
        Color colorA;
        float f5 = 8.0f * f4;
        float f6 = G * f4;
        float f7 = A * f4;
        float f8 = L * f4;
        float f9 = M * f4;
        float f10 = 12.0f * f4;
        float f11 = 6.0f * f4;
        float f12 = f2 + ((12.0f * f4) / I);
        Color colorA2 = a(r, f3);
        Color colorA3 = a(Color.WHITE, f3);
        class_2960 class_2960VarB = b(activeEffectEntry.a);
        float f13 = f12 - (f5 / I);
        if (class_2960VarB != null) {
            renderer2D.a(class_2960VarB, f, f13, f5, f5, colorA3, class_4587Var);
        } else {
            renderer2D.a(f, f13, f5, f5, I * f4, colorA2, class_4587Var);
        }
        fontRenderer.a(activeEffectEntry.b, f + f5 + f6, f12 - (fontRenderer.b(activeEffectEntry.b) / 4.0f), colorA2, class_4587Var);
        float fA = ((fontRenderer2.a(activeEffectEntry.c) + (f8 * I)) + (f9 * I)) - (I * f4);
        float f14 = ((this.b + this.d) - f7) - fA;
        float f15 = (f12 - (f10 / I)) - f9;
        float f16 = f10 + (f9 * I);
        Color colorA4 = a(v, f3);
        Color colorA5 = a(w, f3);
        Color colorA6 = a(t, f3);
        Color colorA7 = a(u, f3);
        renderer2D.a(f14, f15, fA, f16, f11, colorA4, colorA4, colorA5, colorA5, class_4587Var);
        renderer2D.a(f14 + f9, f15 + f9, fA - (f9 * I), f10, f11 - f9, colorA6, colorA6, colorA7, colorA7, class_4587Var);
        if (activeEffectEntry.d <= 0 || activeEffectEntry.d > 200) {
            colorA = colorA2;
        } else {
            colorA = a(a(r, x, (float) ((Math.sin(System.currentTimeMillis() / 150.0d) * 0.5d) + 0.5d)), f3);
        }
        fontRenderer2.a(activeEffectEntry.c, f14 + ((fA - fontRenderer2.a(activeEffectEntry.c)) / I), f12 - (fontRenderer2.b(activeEffectEntry.c) / 4.0f), colorA, class_4587Var);
        float fA2 = f + f5 + f6 + fontRenderer.a(activeEffectEntry.b) + f6;
        float f17 = f14 - f6;
        if (f17 > fA2 + (E * f4)) {
            renderer2D.a(fA2, f12 - (M * f4), f17 - fA2, S * f4, 0.0f, a(s, f3), class_4587Var);
        }
    }

    private void a(class_4587 class_4587Var, Renderer2D renderer2D, FontRenderer fontRenderer, FontRenderer fontRenderer2, float f, float f2, ActivePotionEntry activePotionEntry, float f3, float f4) {
        Color colorA;
        float f5 = 8.0f * f4;
        float f6 = G * f4;
        float f7 = A * f4;
        float f8 = L * f4;
        float f9 = M * f4;
        float f10 = 12.0f * f4;
        float f11 = 6.0f * f4;
        float f12 = f2 + ((12.0f * f4) / I);
        Color colorA2 = a(r, f3);
        Color colorA3 = a(Color.WHITE, f3);
        float f13 = f12 - (f5 / I);
        if (activePotionEntry.f && activePotionEntry.d != null) {
            class_2960 class_2960VarB = b(activePotionEntry.d);
            if (class_2960VarB != null) {
                renderer2D.a(class_2960VarB, f, f13, f5, f5, colorA3, class_4587Var);
            } else {
                renderer2D.a(f, f13, f5, f5, I * f4, colorA2, class_4587Var);
            }
        } else if (activePotionEntry.e != null) {
            a(class_4587Var, new class_1799(activePotionEntry.e), f, f13, f5, f3);
        } else {
            renderer2D.a(f, f13, f5, f5, I * f4, colorA2, class_4587Var);
        }
        fontRenderer.a(activePotionEntry.a, f + f5 + f6, f12 - (fontRenderer.b(activePotionEntry.a) / 4.0f), colorA2, class_4587Var);
        float fA = ((fontRenderer2.a(activePotionEntry.b) + (f8 * I)) + (f9 * I)) - (I * f4);
        float f14 = ((this.b + this.d) - f7) - fA;
        float f15 = (f12 - (f10 / I)) - f9;
        float f16 = f10 + (f9 * I);
        Color colorA4 = a(v, f3);
        Color colorA5 = a(w, f3);
        Color colorA6 = a(t, f3);
        Color colorA7 = a(u, f3);
        renderer2D.a(f14, f15, fA, f16, f11, colorA4, colorA4, colorA5, colorA5, class_4587Var);
        renderer2D.a(f14 + f9, f15 + f9, fA - (f9 * I), f10, f11 - f9, colorA6, colorA6, colorA7, colorA7, class_4587Var);
        if (activePotionEntry.c <= 0 || activePotionEntry.c > 200) {
            colorA = colorA2;
        } else {
            colorA = a(a(r, x, (float) ((Math.sin(System.currentTimeMillis() / 150.0d) * 0.5d) + 0.5d)), f3);
        }
        fontRenderer2.a(activePotionEntry.b, f14 + ((fA - fontRenderer2.a(activePotionEntry.b)) / I), f12 - (fontRenderer2.b(activePotionEntry.b) / 4.0f), colorA, class_4587Var);
        float fA2 = f + f5 + f6 + fontRenderer.a(activePotionEntry.a) + f6;
        float f17 = f14 - f6;
        if (f17 > fA2 + (E * f4)) {
            renderer2D.a(fA2, f12 - (M * f4), f17 - fA2, S * f4, 0.0f, a(s, f3), class_4587Var);
        }
    }

    private void a(class_4587 class_4587Var, class_1799 class_1799Var, float f, float f2, float f3, float f4) {
        if (this.a.field_1724 == null || class_1799Var.method_7960() || f4 < 0.01f) {
            return;
        }
        class_332 class_332Var = new class_332(this.a, this.a.method_22940().method_23000());
        class_4587 class_4587VarMethod_51448 = class_332Var.method_51448();
        class_4587VarMethod_51448.method_22903();
        class_4587VarMethod_51448.method_46416(f, f2, 0.0f);
        float f5 = f3 / D;
        class_4587VarMethod_51448.method_22905(f5, f5, S);
        RenderSystem.enableBlend();
        RenderSystem.setShaderColor(S, S, S, f4);
        class_332Var.method_51427(class_1799Var, 0, 0);
        RenderSystem.setShaderColor(S, S, S, S);
        RenderSystem.disableBlend();
        class_4587VarMethod_51448.method_22909();
    }

    private Color a(Color color, float f) {
        return new Color(color.getRed(), color.getGreen(), color.getBlue(), Math.max(0, Math.min(255, (int) (color.getAlpha() * f))));
    }

    private Color a(Color color, Color color2, float f) {
        float fMax = Math.max(0.0f, Math.min(S, f));
        float red = color.getRed();
        int red2 = color2.getRed();
        int red3 = color.getRed();
        int i = (int) (red + (((2 * (red2 & (red3 ^ (-1)))) - (red2 ^ red3)) * fMax));
        float green = color.getGreen();
        int green2 = color2.getGreen();
        int green3 = color.getGreen();
        int i2 = (int) (green + (((green2 & (green3 ^ (-1))) - ((green2 ^ (-1)) & green3)) * fMax));
        float blue = color.getBlue();
        int blue2 = color2.getBlue();
        int blue3 = color.getBlue();
        int i3 = (int) (blue + (((blue2 & (blue3 ^ (-1))) - ((blue2 ^ (-1)) & blue3)) * fMax));
        float alpha = color.getAlpha();
        int alpha2 = color2.getAlpha();
        int alpha3 = color.getAlpha();
        return new Color(i, i2, i3, (int) (alpha + (((2 * (alpha2 & (alpha3 ^ (-1)))) - (alpha2 ^ alpha3)) * fMax)));
    }

    private List<PotionSnapshot> x() {
        ArrayList arrayList = new ArrayList();
        PotionEffectService potionEffectService = HudServiceRegistry.POTION_EFFECTS;
        if (potionEffectService == null) {
            return arrayList;
        }
        for (PotionEffectService.PotionEffectInfo potionEffectInfo : potionEffectService.g()) {
            arrayList.add(new PotionSnapshot(potionEffectInfo.a(), c(potionEffectInfo.e()), potionEffectInfo.e(), potionEffectInfo.c(), potionEffectInfo.b(), potionEffectInfo.d(), potionEffectInfo.h()));
        }
        return arrayList;
    }

    private List<EffectEntry> y() {
        ArrayList arrayList = new ArrayList();
        if (this.a.field_1724 == null) {
            return arrayList;
        }
        for (Map.Entry entry : this.a.field_1724.method_6088().entrySet()) {
            class_6880<class_1291> class_6880Var = (class_6880) entry.getKey();
            class_1293 class_1293Var = (class_1293) entry.getValue();
            String strA = a(class_6880Var);
            int iMethod_5578 = class_1293Var.method_5578();
            String str = strA + ("硈レ磭" + b((iMethod_5578 | 1) + (iMethod_5578 & 1)));
            int iMethod_5584 = class_1293Var.method_5584();
            arrayList.add(new EffectEntry(class_6880Var, str, c(iMethod_5584), iMethod_5584));
        }
        arrayList.sort(Comparator.comparingInt(effectEntry -> {
            return effectEntry.d;
        }));
        return arrayList;
    }

    private String a(class_6880<class_1291> class_6880Var) {
        String[] strArrSplit = ((class_1291) class_6880Var.comp_349()).method_5567().split("㊴뼓⠄鬈");
        if (strArrSplit.length <= 0) {
            return "ⲙ햋ࢊ햷ࢉ턮ⲙ햋⠃햷ࢉ턮ⲙ햋ⲯ햷ࢉ햏ⲙ햋⠆";
        }
        int length = strArrSplit.length;
        return a(strArrSplit[(length & (-2)) - ((length ^ (-1)) & 1)]);
    }

    private String a(String str) {
        StringBuilder sb = new StringBuilder();
        for (String str2 : str.split(":鑍\\")) {
            if (!str2.isEmpty()) {
                sb.append(Character.toUpperCase(str2.charAt(0))).append(str2.substring(1).toLowerCase()).append(":₳\n");
            }
        }
        return sb.toString().trim();
    }

    private String b(int i) {
        return (i <= 0 || i > 10) ? String.valueOf(i) : new String[]{"歭轳乎", "歭轥乎诪欍꿨", "歭覢乎购毈赏歭覢乎", "歭\ue9b3乎V", "歭쎛濾", "歭㝦濾㏢欃㝉", "歭딉濾놅佌딉歭딉乎", "歭⹛濾⫞欌⩼歭⹛乎⫞欌⩼", "歭ኄ乎ᘂ佨ኘ", "歭㘙歙"}[(i ^ 1) - (2 * ((i ^ (-1)) & 1))];
    }

    private String c(int i) {
        if (i == -1 || i > 12000) {
            return "㋈㬗쇩Ἲ㋈㬕선㭰㋈㬗쇩Ἲ㋈";
        }
        int i2 = i / 20;
        return String.format("㋍ﺊ씚\udaad㋒ﺊ솵ﻧ㋘ﺊ솵\uda94㊌", Integer.valueOf(i2 / 60), Integer.valueOf(i2 % 60));
    }

    private class_2960 b(class_6880<class_1291> class_6880Var) {
        String strC = c(class_6880Var);
        if (strC != null) {
            return IconTextureRegistry.get(strC);
        }
        return null;
    }

    private String c(class_6880<class_1291> class_6880Var) {
        if (class_6880Var.equals(class_1294.field_5898)) {
            return "Ⱁ녏⢉녰࠽뗢Ⱁ녏⢛녰࠽뗯Ⱁ녏ⱴ녰࠽뗰Ⱁ녏ⱸ녰࠽넕Ⱁ녏⢇녰࠽뇛";
        }
        if (class_6880Var.equals(class_1294.field_16595)) {
            return "ⰑȰⰤȝࠂȅⰤژⰉڟⰑȰ⢇ȝंȅⰤڙⰉɭ";
        }
        if (class_6880Var.equals(class_1294.field_5919)) {
            return "Ⱁ鰶Ⱔ鰋Ⱞ鱩Ⱁ鰶Ⱞ鰋Ⱞ鱨Ⱁ鰶⢌鰋Ⱞ鱨Ⱁ鰶⢍鰋Ⱞ鰱Ⱁ鰶⢛";
        }
        if (class_6880Var.equals(class_1294.field_5927)) {
            return "Ⱁऑ⢋थ⢕ुⰑऑ⢆थ⢕ඤⰑऑⰥथ⢕्Ⱁऑⱸथ⢕जⰑऑⱱथ⢕ुⰑऑⱷथ⢕ඥⰑऑⱴ";
        }
        if (class_6880Var.equals(class_1294.field_5900)) {
            return "Ⱁ⤞⢌oⰑ⤞⢄pⰑ⤞⢀iⰑ⤞⢆sⰑ⤞࠴gⰑ⤞ⱴaⰑ⤞⢋⤨⢕⥍";
        }
        if (class_6880Var.equals(class_1294.field_5918)) {
            return "㊎溓⢋溯Ⱁ溡ⱴ溓⢋溧Ⱁ溡࠴溓⢋䪱Ⱁ溡⢍溓⢋䪶Ⱁ溡Ⱞ溓⢋䪶Ⱁ溡ⱸ溓⢋䪻Ⱁ溡⢆溓⢋䪅Ⱁ溡⢍";
        }
        if (class_6880Var.equals(class_1294.field_5912)) {
            return "㊏鴔Ⲱ鴮Ⱁ鴩⢇鴔Ⲱ鵴Ⱁ鴩Ⱞ鴔Ⲱ鵾㊏";
        }
        if (class_6880Var.equals(class_1294.field_5917)) {
            return "Ⱁ餣⢀餞⢕봇Ⱁ餣⢛餞⢕봻Ⱁ餣⢍";
        }
        if (class_6880Var.equals(class_1294.field_5914)) {
            return "Ⱁ抓⢀抡ࠚ抑Ⱁ抓⢉抡ࠚ昬Ⱁ抓ⱸ抡ࠚ拀Ⱁ抓࠴抡ࠚ昢Ⱁ抓⢇抡ࠚ拆Ⱁ抓⢛抡ࠚ抟";
        }
        if (class_6880Var.equals(class_1294.field_18980)) {
            return "Ⱁ荜⢀荠ⱺ荝Ⱁ荜ⱴ荠ⱺ蟯Ⱁ荜࠴荠ⱺ蟯㊎荠ⱺꝹⰑ荜ⱸ荠ⱺ蟨Ⱁ荜⢍荠ⱺꝹⰑ荜Ⱶ荠ⱺ蟩Ⱁ荜⢄荠ⱺ菉Ⱁ荜⢉荠ⱺ茏Ⱁ荜⢍";
        }
        if (class_6880Var.equals(class_1294.field_5903)) {
            return "Ⱁ௩⢀uⰑ௩⢆\u0bddⱵ\u0be4Ⱁ௩⢍\u0bddⱵல";
        }
        if (class_6880Var.equals(class_1294.field_5921)) {
            return "Ⱁ쎏Ⱞ쎷Ɀ쌛Ⱁ쎏⢛쎷Ɀ쏜Ⱁ쎏⢉쎷Ɀ쌛Ⱁ쎏ⱸ쎷Ɀ\ue796Ⱁ쎏⢌쎷Ɀ쎏Ⱁ쎏Ⲱ쎷Ɀ쎏㊏쎷Ɀ윥";
        }
        if (class_6880Var.equals(class_1294.field_5915)) {
            return "Ⱁ쐦Ⱞ쐞Ⱓ쐨Ⱁ쐦⢛쐞Ⱓ\ue031Ⱁ쐦⢉쐞Ⱓ쐨Ⱁ쐦ⱸ쐞Ⱓ쐧Ⱁ쐦⢀쐞Ⱓ\ue003Ⱁ쐦⢉쐞Ⱓ쐩Ⱁ쐦ⱸ쐞Ⱓ쐫";
        }
        if (class_6880Var.equals(class_1294.field_5905)) {
            return "Ⱁ肜Ⱞ肠࠼萮Ⱁ肜Ⱶ肠࠼萩Ⱁ肜⢛肠࠼萩Ⱁ肜Ⱔ肠࠼萩Ⱁ肜⢄肠࠼萩Ⱁ肜ⱸ肠࠼肖";
        }
        if (class_6880Var.equals(class_1294.field_5913)) {
            return "Ⱁ䞋Ȿ䞻Ⱟ䟛Ⱁ䞋Ⲱ䞻Ⱟ䟘Ⱁ䞋࠴䞻Ⱟ䌢Ⱁ䞋⢇䞻Ⱟ䌯Ⱁ䞋⢛䞻Ⱟ䌴";
        }
        if (class_6880Var.equals(class_1294.field_5902)) {
            return "Ⱁ㍴⢄㍃ⱺᝒⰑ㍴Ⱶ㍃ⱺᙒⰑ㍴ⱸ㍃ⱺᝨⰑ㍴ⱸ㍃ⱺᙒⰑ㍴⢇㍃ⱺ㌫";
        }
        if (class_6880Var.equals(class_1294.field_5926)) {
            return "Ⱁ\uf354⢄uⰑ\uf354⢋k";
        }
        if (class_6880Var.equals(class_1294.field_5901)) {
            return "ⰑㅄⲰㅳ࠽㗩Ⱁㅄ⢆ㅳ࠽㗩Ⱁㅄ⢆ㅳ࠽㗧Ⱁㅄ࠴ㅳ࠽㗦Ⱁㅄ⢉ㅳ࠽㇑ⰑㅄⰮㅳ࠽㗧ⰑㅄⰥㅳ࠽㇐";
        }
        if (class_6880Var.equals(class_1294.field_5916)) {
            return "Ⱁ퓈⢆퓱࠺큡Ⱁ퓈Ⱕ퓱࠺풛Ⱁ퓈⢍퓱࠺큡";
        }
        if (class_6880Var.equals(class_1294.field_5925)) {
            return "Ⱁﵰ⢆﵋⢄ﴨ㊏﵋⢄ﴮⰑﵰⱸ﵋⢄履ⰑﵰⱵ﵋⢄ﴨⰑﵰ⢛﵋⢄ﴨⰑﵰ⢇﵋⢄ﴭ";
        }
        if (class_6880Var.equals(class_1294.field_5899)) {
            return "Ⱁ䛫ⱱ䛛Ⱙ䛭Ⱁ䛫Ⱞ䛛Ⱙ䚵Ⱁ䛫⢇䛛Ⱙ䛬";
        }
        if (class_6880Var.equals(class_1294.field_5924)) {
            return "Ⱁ噡ⱴ噐ࢌ噧㊏噐ࢌ噧Ⱁ噡⢆噐ࢌ噧Ⱁ噡ⱴ噐ࢌ牻Ⱁ噡ⱸ噐ࢌ噯Ⱁ噡⢇噐ࢌ牜";
        }
        if (class_6880Var.equals(class_1294.field_5907)) {
            return "Ⱁ䙅ⱴ䙵ࢌ䋥Ⱁ䙅⢛䙵ࢌ䙀Ⱁ䙅⢛䙵ࢌ䋴Ⱁ䙅⢉䙵ࢌ䙆Ⱁ䙅⢋䙵ࢌ䋥";
        }
        if (class_6880Var.equals(class_1294.field_5922)) {
            return "Ⱁᒑ⢛ᒤⱳᐄⰑᒑⱸᒤⱳဵⰑᒑⱴᒤⱳᐄⰑᒑⱸᒤⱳᓍⰑᒑ⢇ᒤⱳီ";
        }
        if (class_6880Var.equals(class_1294.field_5906)) {
            return "Ⱁ\ueea2⢛lⰑ\ueea2⢇wⰑ\ueea2࠴fⰑ\ueea2⢉lⰑ\ueea2⢄iⰑ\ueea2⢆g";
        }
        if (class_6880Var.equals(class_1294.field_5909)) {
            return "Ⱁ妟⢛妮⢗崬Ⱁ妟⢇妮⢗崷Ⱁ妟⢆妮⢗姎Ⱁ妟⢛妮⢗妚";
        }
        if (class_6880Var.equals(class_1294.field_5904)) {
            return "Ⱁ랯⢛랐Ⱟ鎑Ⱁ랯⢍랐Ⱟ랠Ⱁ랯⢌";
        }
        if (class_6880Var.equals(class_1294.field_5910)) {
            return "Ⱁ憅⢛憷࠴攴Ⱁ憅ⱴ憷࠴攥Ⱁ憅⢆憷࠴攧Ⱁ憅ⱸ憷࠴攨";
        }
        if (class_6880Var.equals(class_1294.field_5908)) {
            return "Ⱁ\uf29bⰥnⰑ\uf29b⢄uⰑ\uf29b⢋k";
        }
        if (class_6880Var.equals(class_1294.field_5923)) {
            return "Ⱁ︾ⱷ︅⢉\uda00Ⱁ︾ⱸ︅⢉﹥Ⱁ︾ⱴ︅⢉ﺪⰑ︾Ⱔ︅⢉\uda96Ⱁ︾⢍︅⢉\uda00Ⱁ︾ⱸ︅⢉\uda23Ⱁ︾Ⱞ︅⢉\uda27㊏";
        }
        if (class_6880Var.equals(class_1294.field_5911)) {
            return "Ⱁ大ⱷ外⢕紃Ⱁ大⢉外⢕綏Ⱁ大⢆外⢕紃Ⱁ大⢛外⢕奱";
        }
        if (class_6880Var.equals(class_1294.field_5920)) {
            return "Ⱁ묐ⱷ묯Ⱕ묑Ⱁ묐ⱸ묯Ⱕ뭌Ⱁ묐⢍묯Ⱕ뾲";
        }
        return null;
    }

    public static String b(String str, String str2, int i, int i2, int i3, int i4) {
        return null;
    }
}
