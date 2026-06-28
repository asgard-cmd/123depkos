package pulse.effects;

import com.mojang.blaze3d.systems.RenderSystem;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ThreadLocalRandom;
import meteordevelopment.orbit.EventHandler;
import meteordevelopment.orbit.EventPriority;
import net.minecraft.class_10142;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_293;
import net.minecraft.class_2960;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_4587;
import net.minecraft.class_4604;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import pulse.client.MinecraftContext;

@HudServiceInfo(enabledByDefault = true)
public class ParticleRenderService extends HudService implements MinecraftContext {
    private final CopyOnWriteArrayList<ParticleInstance> e = new CopyOnWriteArrayList<>();
    private long f = -1;
    public static int a;
    public static boolean b;

    class ParticleInstance {
        final int a;
        class_243 b;
        class_243 c;
        class_243 d;
        final float e;
        final CopyOnWriteArrayList<ParticleInstance> f;
        final class_2960 g;
        final double i;
        final String j;
        final int m;
        private static final float p = 0.98f;
        public static int n;
        public static boolean o;
        final float h = ThreadLocalRandom.current().nextFloat() * 360.0f;
        int k = 0;
        float l = 0.0f;

        ParticleInstance(ParticleRenderService particleRenderService, class_243 class_243Var, class_243 class_243Var2, int i, float f, class_2960 class_2960Var, CopyOnWriteArrayList<ParticleInstance> copyOnWriteArrayList, int i2, double d, String str) {
            this.a = i;
            this.f = copyOnWriteArrayList;
            this.c = class_243Var;
            this.b = class_243Var;
            this.d = class_243Var2;
            this.e = f;
            this.g = class_2960Var;
            this.m = i2;
            this.i = d;
            this.j = str;
        }

        void a() {
            int i = this.k;
            this.k = (i | 1) + (i & 1);
            if (this.k > this.a) {
                this.f.remove(this);
            }
            float f = 0.2f * 20.0f;
            if (this.k <= f) {
                this.l = this.k / f;
            } else if (this.k < this.a - f) {
                this.l = 1.0f;
            } else {
                int i2 = this.k;
                int i3 = this.a;
                this.l = ((i3 & (i2 ^ (-1))) - ((i3 ^ (-1)) & i2)) / f;
            }
            if (MinecraftContext.c.field_1687 == null || MinecraftContext.c.field_1724 == null) {
                this.f.remove(this);
                return;
            }
            switch (this.j) {
                case "Реалистичная":
                    b();
                    break;
                case "Без коллизий":
                    c();
                    break;
                case "Без физики":
                    d();
                    break;
                case "Притяжение":
                    f();
                    break;
                default:
                    b();
                    break;
            }
        }

        private void b() {
            this.d = this.d.method_1021(0.9800000190734863d);
            this.d = this.d.method_1019(new class_243(0.0d, -this.i, 0.0d));
            this.d = this.d.method_1019(new class_243(ThreadLocalRandom.current().nextDouble(-0.01d, 0.01d), ThreadLocalRandom.current().nextDouble(-0.01d, 0.01d), ThreadLocalRandom.current().nextDouble(-0.01d, 0.01d)));
            class_243 class_243VarMethod_1019 = this.c.method_1019(this.d);
            class_3965 class_3965VarMethod_17742 = MinecraftContext.c.field_1687.method_17742(new class_3959(this.c, class_243VarMethod_1019, class_3959.class_3960.field_17558, class_3959.class_242.field_1348, MinecraftContext.c.field_1724));
            if (class_3965VarMethod_17742.method_17783() == class_239.class_240.field_1332) {
                class_243 class_243VarMethod_17784 = class_3965VarMethod_17742.method_17784();
                class_2350 class_2350VarMethod_17780 = class_3965VarMethod_17742.method_17780();
                class_243 class_243Var = new class_243(class_2350VarMethod_17780.method_10148(), class_2350VarMethod_17780.method_10164(), class_2350VarMethod_17780.method_10165());
                class_243 class_243VarMethod_1020 = this.d.method_1020(class_243Var.method_1021(2.0d * this.d.method_1026(class_243Var)));
                if (class_243VarMethod_1020.method_1033() >= 0.1d) {
                    this.d = class_243VarMethod_1020.method_1021(0.5d);
                } else {
                    this.d = new class_243(0.0d, 0.0d, 0.0d);
                }
                class_243VarMethod_1019 = class_243VarMethod_17784.method_1019(this.d.method_1029().method_1021(0.001d));
            }
            this.b = this.c;
            this.c = class_243VarMethod_1019;
        }

        private void c() {
            this.d = this.d.method_1021(0.9800000190734863d);
            this.d = this.d.method_1019(new class_243(0.0d, -this.i, 0.0d));
            this.d = this.d.method_1019(new class_243(ThreadLocalRandom.current().nextDouble(-0.01d, 0.01d), ThreadLocalRandom.current().nextDouble(-0.01d, 0.01d), ThreadLocalRandom.current().nextDouble(-0.01d, 0.01d)));
            this.b = this.c;
            this.c = this.c.method_1019(this.d);
            if (e()) {
                this.f.remove(this);
            }
        }

        private void d() {
            this.b = this.c;
            this.c = this.c.method_1019(this.d);
            if (e()) {
                this.f.remove(this);
            }
        }

        private boolean e() {
            class_2338 class_2338VarMethod_49638 = class_2338.method_49638(this.c);
            if (!MinecraftContext.c.field_1687.method_8320(class_2338VarMethod_49638).method_26212(MinecraftContext.c.field_1687, class_2338VarMethod_49638)) {
                return Bool.from(0);
            }
            double d = ((double) this.e) * 0.5d;
            double dMethod_10263 = this.c.field_1352 - ((double) class_2338VarMethod_49638.method_10263());
            double dMethod_10264 = this.c.field_1351 - ((double) class_2338VarMethod_49638.method_10264());
            double dMethod_10260 = this.c.field_1350 - ((double) class_2338VarMethod_49638.method_10260());
            return Bool.from((dMethod_10263 <= d || dMethod_10263 >= 1.0d - d || dMethod_10264 <= d || dMethod_10264 >= 1.0d - d || dMethod_10260 <= d || dMethod_10260 >= 1.0d - d) ? 0 : 1);
        }

        private void f() {
            class_243 class_243VarMethod_1020 = MinecraftContext.c.field_1724.method_19538().method_1031(0.0d, MinecraftContext.c.field_1724.method_18381(MinecraftContext.c.field_1724.method_18376()), 0.0d).method_1020(this.c);
            double dMethod_1033 = class_243VarMethod_1020.method_1033();
            if (dMethod_1033 > 0.1d) {
                this.d = this.d.method_1019(class_243VarMethod_1020.method_1029().method_1021(0.02d * (1.0d / Math.max(dMethod_1033, 1.0d))));
            }
            this.d = this.d.method_1021(0.9800000190734863d);
            this.d = this.d.method_1019(new class_243(ThreadLocalRandom.current().nextDouble(-0.008d, 0.008d), ThreadLocalRandom.current().nextDouble(-0.008d, 0.008d), ThreadLocalRandom.current().nextDouble(-0.008d, 0.008d)));
            this.b = this.c;
            this.c = this.c.method_1019(this.d);
        }

        ParticleVertex a(class_4604 class_4604Var) {
            class_243 class_243VarMethod_1031 = this.b.method_1019(this.c.method_1020(this.b).method_1021(MinecraftContext.c.method_61966().method_60637(Bool.from(0)))).method_1031(0.0d, 0.25d, 0.0d);
            double d = ((double) this.e) * 0.5d;
            if (!class_4604Var.method_23093(new class_238(class_243VarMethod_1031.field_1352 - d, class_243VarMethod_1031.field_1351 - d, class_243VarMethod_1031.field_1350 - d, class_243VarMethod_1031.field_1352 + d, class_243VarMethod_1031.field_1351 + d, class_243VarMethod_1031.field_1350 + d))) {
                return null;
            }
            int iA = ColorUtils.a(this.m, (int) (this.l * 255.0f));
            int i = iA >> 16;
            int i2 = ((i ^ (-1)) | 255) - (i ^ (-1));
            int i3 = iA >> 8;
            int i4 = ((i3 ^ (-1)) | 255) - (i3 ^ (-1));
            int i5 = ((iA ^ (-1)) | 255) - (iA ^ (-1));
            int i6 = iA >> 24;
            int i7 = ((i6 ^ (-1)) | 255) - (i6 ^ (-1));
            int i8 = (2 * (i2 | i4)) - (i2 ^ i4);
            return new ParticleVertex(class_243VarMethod_1031, this.e, this.h, i2, i4, i5, i7, ((2 * (i8 | i5)) - (i8 ^ i5)) / 765.0f);
        }

        public static String a(String str, String str2, int i, int i2, int i3, int i4) {
            return null;
        }
    }

    static class ParticleVertex {
        class_243 a;
        float b;
        float c;
        int d;
        int e;
        int f;
        int g;
        float h;
        public static int i;
        public static boolean j;

        ParticleVertex(class_243 class_243Var, float f, float f2, int i2, int i3, int i4, int i5, float f3) {
            this.a = class_243Var;
            this.b = f;
            this.c = f2;
            this.d = i2;
            this.e = i3;
            this.f = i4;
            this.g = i5;
            this.h = f3;
        }

        public static String a(String str, String str2, int i2, int i3, int i4, int i5) {
            return null;
        }
    }

    public void a(class_243 class_243Var, class_243 class_243Var2, int i, float f, class_2960 class_2960Var, int i2, double d, String str) {
        this.e.add(new ParticleInstance(this, class_243Var, class_243Var2, i, f, class_2960Var, this.e, i2, d, str));
    }

    public int d() {
        return this.e.size();
    }

    public void a(class_243 class_243Var, class_243 class_243Var2, int i, float f, class_2960 class_2960Var, int i2, String str) {
        a(class_243Var, class_243Var2, i, f, class_2960Var, i2, 0.02d, str);
    }

    public void a(class_243 class_243Var, class_243 class_243Var2, int i, float f, class_2960 class_2960Var, int i2, double d) {
        a(class_243Var, class_243Var2, i, f, class_2960Var, i2, d, "Реалистичная");
    }

    public void a(class_243 class_243Var, class_243 class_243Var2, int i, float f, class_2960 class_2960Var, int i2) {
        a(class_243Var, class_243Var2, i, f, class_2960Var, i2, 0.02d, "Реалистичная");
    }

    @EventHandler
    public void a(WorldRenderStartEvent worldRenderStartEvent) {
        if (c.field_1687 != null) {
            long jMethod_8510 = c.field_1687.method_8510();
            if (jMethod_8510 != this.f) {
                this.e.forEach(particleInstance -> {
                    particleInstance.a();
                });
                this.f = jMethod_8510;
            }
        }
    }

    @EventHandler
    public void a(WorldRenderEvent worldRenderEvent) {
        if (c.field_1773 == null || c.field_1773.method_19418() == null) {
            return;
        }
        class_4604 class_4604Var = new class_4604(new Matrix4f(worldRenderEvent.a().method_23760().method_23761()), new Matrix4f(RenderSystem.getProjectionMatrix()));
        class_4604Var.method_23088(c.field_1773.method_19418().method_19326().field_1352, c.field_1773.method_19418().method_19326().field_1351, c.field_1773.method_19418().method_19326().field_1350);
        a(worldRenderEvent.a(), class_4604Var);
    }

    private void a(class_4587 class_4587Var, class_4604 class_4604Var) {
        if (this.e.isEmpty()) {
            return;
        }
        HashMap map = new HashMap();
        for (ParticleInstance particleInstance : this.e) {
            ParticleVertex particleVertexA = particleInstance.a(class_4604Var);
            if (particleVertexA != null) {
                ((List) map.computeIfAbsent(particleInstance.g, class_2960Var -> {
                    return new ArrayList();
                })).add(particleVertexA);
            }
        }
        class_243 class_243VarMethod_19326 = c.field_1773.method_19418().method_19326();
        for (Map.Entry entry : map.entrySet()) {
            class_2960 class_2960Var2 = (class_2960) entry.getKey();
            List list = (List) entry.getValue();
            RenderSystem.setShaderTexture(0, class_2960Var2);
            RenderSystem.setShader(class_10142.field_53880);
            RenderSystem.enableDepthTest();
            RenderSystem.depthFunc(515);
            RenderSystem.disableCull();
            RenderSystem.depthMask(Bool.from(0));
            RenderSystem.enableBlend();
            boolean zAnyMatch = list.stream().anyMatch(particleVertex -> {
                return Bool.from(particleVertex.h >= 0.2f ? 0 : 1);
            });
            boolean zAnyMatch2 = list.stream().anyMatch(particleVertex2 -> {
                return Bool.from(particleVertex2.h < 0.2f ? 0 : 1);
            });
            if (zAnyMatch && zAnyMatch2) {
                a(class_4587Var, (ParticleVertex[]) list.stream().filter(particleVertex3 -> {
                    int i;
                    if (particleVertex3.h >= 0.2f) {
                    } else {
                    }
                    return Bool.from(i);
                }).toArray(i -> {
                    return new ParticleVertex[i];
                }), class_243VarMethod_19326, 770, 771);
                a(class_4587Var, (ParticleVertex[]) list.stream().filter(particleVertex4 -> {
                    return Bool.from(particleVertex4.h < 0.2f ? 0 : 1);
                }).toArray(i2 -> {
                    return new ParticleVertex[i2];
                }), class_243VarMethod_19326, 770, 1);
            } else if (zAnyMatch) {
                RenderSystem.blendFunc(770, 771);
                a(class_4587Var, (ParticleVertex[]) list.toArray(new ParticleVertex[0]), class_243VarMethod_19326, 770, 771);
            } else {
                RenderSystem.blendFunc(770, 1);
                a(class_4587Var, (ParticleVertex[]) list.toArray(new ParticleVertex[0]), class_243VarMethod_19326, 770, 1);
            }
            RenderSystem.defaultBlendFunc();
            RenderSystem.depthMask(Bool.from(1));
            RenderSystem.depthFunc(515);
            RenderSystem.enableCull();
        }
    }

    private void a(class_4587 class_4587Var, ParticleVertex[] particleVertexArr, class_243 class_243Var, int i, int i2) {
        if (particleVertexArr.length != 0) {
            RenderSystem.blendFunc(i, i2);
            class_287 class_287VarMethod_60827 = class_289.method_1348().method_60827(class_293.class_5596.field_27382, class_290.field_1575);
            int length = particleVertexArr.length;
            int i3 = 0;
            while (i3 < length) {
                ParticleVertex particleVertex = particleVertexArr[i3];
                class_4587Var.method_22903();
                class_4587Var.method_22904((-class_243Var.field_1352) + particleVertex.a.field_1352, (-class_243Var.field_1351) + particleVertex.a.field_1351, (-class_243Var.field_1350) + particleVertex.a.field_1350);
                class_4587Var.method_22907(c.field_1773.method_19418().method_23767());
                class_4587Var.method_22907(new Quaternionf().rotationZ((float) Math.toRadians(particleVertex.c)));
                class_4587Var.method_22905(particleVertex.b, particleVertex.b, particleVertex.b);
                Matrix4f matrix4fMethod_23761 = class_4587Var.method_23760().method_23761();
                class_287VarMethod_60827.method_22918(matrix4fMethod_23761, -0.5f, -0.5f, 0.0f).method_22913(0.0f, 0.0f).method_1336(particleVertex.d, particleVertex.e, particleVertex.f, particleVertex.g);
                class_287VarMethod_60827.method_22918(matrix4fMethod_23761, 0.5f, -0.5f, 0.0f).method_22913(1.0f, 0.0f).method_1336(particleVertex.d, particleVertex.e, particleVertex.f, particleVertex.g);
                class_287VarMethod_60827.method_22918(matrix4fMethod_23761, 0.5f, 0.5f, 0.0f).method_22913(1.0f, 1.0f).method_1336(particleVertex.d, particleVertex.e, particleVertex.f, particleVertex.g);
                class_287VarMethod_60827.method_22918(matrix4fMethod_23761, -0.5f, 0.5f, 0.0f).method_22913(0.0f, 1.0f).method_1336(particleVertex.d, particleVertex.e, particleVertex.f, particleVertex.g);
                class_4587Var.method_22909();
                i3++;
            }
            class_286.method_43433(class_287VarMethod_60827.method_60800());
        }
    }

    public static String b(String str, String str2, int i, int i2, int i3, int i4) {
        return null;
    }
}
