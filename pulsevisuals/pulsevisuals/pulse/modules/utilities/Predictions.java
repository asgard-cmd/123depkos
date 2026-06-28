package pulse.modules.utilities;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import meteordevelopment.orbit.EventHandler;
import meteordevelopment.orbit.EventPriority;
import net.minecraft.class_10142;
import net.minecraft.class_1309;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_238;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_293;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_3966;
import net.minecraft.class_4587;
import net.minecraft.class_746;
import net.minecraft.class_9278;
import net.minecraft.class_9334;
import org.joml.Matrix4f;
import pulse.module.ClientModule;
import pulse.module.ModuleCategory;
import pulse.module.ModuleInfo;
import pulse.module.ModuleRegistry;
import pulse.settings.BooleanSetting;
import pulse.settings.ColorSetting;
import pulse.settings.SettingGroup;
import pulse.settings.SliderSetting;

@ModuleInfo(a = "Predictions", b = "Predicts projectile trajectories.", c = ModuleCategory.UTILITIES)
public class Predictions extends ClientModule {
    private static final int MAX_STEPS = 220;
    private static final int MARKER_SEGMENTS = 48;
    private final ColorSetting gradientColor;
    private final BooleanSetting fadeOut;
    private final SliderSetting fadeStart;
    private final SettingGroup markerGroup;
    private final BooleanSetting impactMarker;
    private final SliderSetting markerSize;
    private final BooleanSetting markerPulse;
    private final SliderSetting markerPulseSpeed;
    private final ColorSetting hitColor;
    private class_243 impactPoint;
    private boolean hitEntity;
    private final List<class_243> path = new ArrayList();
    private final SettingGroup projectileGroup = new SettingGroup("Projectiles");
    private final BooleanSetting arrows = new BooleanSetting("Arrows", true);
    private final BooleanSetting enderPearls = new BooleanSetting("Ender Pearls", true);
    private final BooleanSetting tridents = new BooleanSetting("Tridents", true);
    private final BooleanSetting potions = new BooleanSetting("Potions", true);
    private final SettingGroup lineGroup = new SettingGroup("Line");
    private final SliderSetting lineWidth = new SliderSetting("Line Width", 2.0f, 1.0f, 6.0f, 0.25f);
    private final BooleanSetting useClientColor = new BooleanSetting("Use Client Color", true);
    private final ColorSetting lineColor = new ColorSetting("Line Color", new Color(120, 80, 255)).a(() -> {
        return Boolean.valueOf(!this.useClientColor.a());
    });
    private final BooleanSetting gradient = new BooleanSetting("Gradient", true);

    private enum ProjectileType {
        ENDER_PEARL(1.5d, 0.99d, 0.03d),
        TRIDENT(2.5d, 0.99d, 0.05d),
        ARROW(3.0d, 0.99d, 0.05d),
        POTION(0.5d, 0.99d, 0.05d);

        private final double baseSpeed;
        private final double drag;
        private final double gravity;

        ProjectileType(double d, double d2, double d3) {
            this.baseSpeed = d;
            this.drag = d2;
            this.gravity = d3;
        }

        private static ProjectileType from(class_1799 class_1799Var) {
            if (class_1799Var == null || class_1799Var.method_7960()) {
                return null;
            }
            class_1792 class_1792VarMethod_7909 = class_1799Var.method_7909();
            if (class_1792VarMethod_7909 == class_1802.field_8634) {
                return ENDER_PEARL;
            }
            if (class_1792VarMethod_7909 == class_1802.field_8547) {
                return TRIDENT;
            }
            if (class_1792VarMethod_7909 == class_1802.field_8102 || class_1792VarMethod_7909 == class_1802.field_8399) {
                return ARROW;
            }
            if (class_1792VarMethod_7909 == class_1802.field_8436 || class_1792VarMethod_7909 == class_1802.field_8150) {
                return POTION;
            }
            return null;
        }
    }

    public Predictions() {
        ColorSetting colorSetting = new ColorSetting("Gradient Color", new Color(80, 180, 255));
        BooleanSetting booleanSetting = this.gradient;
        Objects.requireNonNull(booleanSetting);
        this.gradientColor = colorSetting.a(booleanSetting::a);
        this.fadeOut = new BooleanSetting("Fade Out", true);
        SliderSetting sliderSetting = new SliderSetting("Fade Start", 0.65f, 0.1f, 0.95f, 0.05f);
        BooleanSetting booleanSetting2 = this.fadeOut;
        Objects.requireNonNull(booleanSetting2);
        this.fadeStart = sliderSetting.a(booleanSetting2::a);
        this.markerGroup = new SettingGroup("Impact Marker");
        this.impactMarker = new BooleanSetting("Impact Marker", true);
        SliderSetting sliderSetting2 = new SliderSetting("Marker Size", 0.35f, 0.1f, 1.2f, 0.05f);
        BooleanSetting booleanSetting3 = this.impactMarker;
        Objects.requireNonNull(booleanSetting3);
        this.markerSize = sliderSetting2.a(booleanSetting3::a);
        BooleanSetting booleanSetting4 = new BooleanSetting("Pulse", true);
        BooleanSetting booleanSetting5 = this.impactMarker;
        Objects.requireNonNull(booleanSetting5);
        this.markerPulse = booleanSetting4.a(booleanSetting5::a);
        this.markerPulseSpeed = new SliderSetting("Pulse Speed", 1.0f, 0.2f, 3.0f, 0.1f).a(() -> {
            return Boolean.valueOf(this.impactMarker.a() && this.markerPulse.a());
        });
        ColorSetting colorSetting2 = new ColorSetting("Hit Color", new Color(255, 85, 110));
        BooleanSetting booleanSetting6 = this.impactMarker;
        Objects.requireNonNull(booleanSetting6);
        this.hitColor = colorSetting2.a(booleanSetting6::a);
    }

    @EventHandler
    public void a(WorldRenderEvent worldRenderEvent) {
        if (c.field_1724 == null || c.field_1687 == null || c.field_1773 == null) {
            clearPrediction();
            return;
        }
        class_1799 class_1799VarCurrentProjectileStack = currentProjectileStack();
        ProjectileType projectileTypeFrom = ProjectileType.from(class_1799VarCurrentProjectileStack);
        if (projectileTypeFrom == null || !isEnabled(projectileTypeFrom) || !isReady(class_1799VarCurrentProjectileStack, projectileTypeFrom)) {
            clearPrediction();
            return;
        }
        simulate(worldRenderEvent.b(), class_1799VarCurrentProjectileStack, projectileTypeFrom);
        if (this.path.size() > 1) {
            render(worldRenderEvent);
        }
    }

    private class_1799 currentProjectileStack() {
        class_1799 class_1799VarMethod_6047 = c.field_1724.method_6047();
        if (ProjectileType.from(class_1799VarMethod_6047) != null) {
            return class_1799VarMethod_6047;
        }
        class_1799 class_1799VarMethod_6079 = c.field_1724.method_6079();
        return ProjectileType.from(class_1799VarMethod_6079) != null ? class_1799VarMethod_6079 : class_1799.field_8037;
    }

    private boolean isEnabled(ProjectileType projectileType) throws MatchException {
        switch (projectileType.ordinal()) {
            case EventPriority.MEDIUM /* 0 */:
                return this.enderPearls.a();
            case ConfigState.a /* 1 */:
                return this.tridents.a();
            case 2:
                return this.arrows.a();
            case 3:
                return this.potions.a();
            default:
                throw new MatchException((String) null, (Throwable) null);
        }
    }

    private boolean isReady(class_1799 class_1799Var, ProjectileType projectileType) {
        class_1792 class_1792VarMethod_7909 = class_1799Var.method_7909();
        if (class_1792VarMethod_7909 == class_1802.field_8102 || class_1792VarMethod_7909 == class_1802.field_8547) {
            return c.field_1724.method_6115() && c.field_1724.method_6014() > 0;
        }
        if (class_1792VarMethod_7909 != class_1802.field_8399) {
            return projectileType == ProjectileType.ENDER_PEARL || projectileType == ProjectileType.POTION;
        }
        class_9278 class_9278Var = (class_9278) class_1799Var.method_57824(class_9334.field_49649);
        return (class_9278Var == null || class_9278Var.method_57442()) ? false : true;
    }

    private void simulate(float f, class_1799 class_1799Var, ProjectileType projectileType) {
        this.path.clear();
        this.impactPoint = null;
        this.hitEntity = false;
        class_243 class_243VarMethod_5836 = c.field_1724.method_5836(f);
        class_243 class_243VarInitialVelocity = initialVelocity(class_1799Var, projectileType);
        this.path.add(class_243VarMethod_5836);
        for (int i = 0; i < MAX_STEPS; i++) {
            class_243 class_243VarMethod_1019 = class_243VarMethod_5836.method_1019(class_243VarInitialVelocity);
            class_3965 class_3965VarMethod_17742 = c.field_1687.method_17742(new class_3959(class_243VarMethod_5836, class_243VarMethod_1019, class_3959.class_3960.field_17558, class_3959.class_242.field_1348, c.field_1724));
            boolean z = false;
            if (class_3965VarMethod_17742.method_17783() != class_239.class_240.field_1333) {
                class_243VarMethod_1019 = class_3965VarMethod_17742.method_17784();
                z = true;
            }
            class_3966 class_3966VarFindEntityHit = findEntityHit(class_243VarMethod_5836, class_243VarMethod_1019);
            if (class_3966VarFindEntityHit != null) {
                class_243VarMethod_1019 = class_3966VarFindEntityHit.method_17784();
                this.hitEntity = true;
                z = true;
            }
            this.path.add(class_243VarMethod_1019);
            if (z) {
                this.impactPoint = class_243VarMethod_1019;
                return;
            } else {
                if (class_243VarMethod_1019.field_1351 < ((double) c.field_1687.method_31607()) - 16.0d) {
                    return;
                }
                class_243VarMethod_5836 = class_243VarMethod_1019;
                class_243VarInitialVelocity = class_243VarInitialVelocity.method_1021(projectileType.drag).method_1023(0.0d, projectileType.gravity, 0.0d);
            }
        }
    }

    private class_243 initialVelocity(class_1799 class_1799Var, ProjectileType projectileType) {
        class_243 class_243VarLookDirection = lookDirection();
        double dMin = projectileType.baseSpeed;
        class_1792 class_1792VarMethod_7909 = class_1799Var.method_7909();
        if (class_1792VarMethod_7909 == class_1802.field_8102) {
            int iMethod_7935 = class_1799Var.method_7935(c.field_1724) - c.field_1724.method_6014();
            dMin = 3.0d * ((double) Math.min(1.0f, Math.max(0.05f, ((((iMethod_7935 / 20.0f) * iMethod_7935) / 20.0f) + ((iMethod_7935 / 20.0f) * 2.0f)) / 3.0f)));
        } else if (class_1792VarMethod_7909 == class_1802.field_8547) {
            dMin = 2.5d * ((double) Math.min(1.0f, Math.max(0.1f, (class_1799Var.method_7935(c.field_1724) - c.field_1724.method_6014()) / 10.0f)));
        }
        return class_243VarLookDirection.method_1021(dMin).method_1019(c.field_1724.method_18798().method_1021(0.35d));
    }

    private class_243 lookDirection() {
        float fMethod_36454 = c.field_1724.method_36454();
        float fCos = (float) Math.cos(((double) (-c.field_1724.method_36455())) * 0.017453292519943295d);
        return new class_243(((float) Math.sin((((double) (-fMethod_36454)) * 0.017453292519943295d) - 3.141592653589793d)) * fCos, (float) Math.sin(((double) (-r0)) * 0.017453292519943295d), ((float) Math.cos((((double) (-fMethod_36454)) * 0.017453292519943295d) - 3.141592653589793d)) * fCos).method_1029();
    }

    private class_3966 findEntityHit(class_243 class_243Var, class_243 class_243Var2) {
        class_746 class_746Var = null;
        class_243 class_243Var3 = null;
        double d = Double.MAX_VALUE;
        for (class_746 class_746Var2 : c.field_1687.method_8335(c.field_1724, new class_238(class_243Var, class_243Var2).method_1014(1.0d))) {
            if (class_746Var2 != c.field_1724 && !class_746Var2.method_7325() && class_746Var2.method_5805() && (class_746Var2 instanceof class_1309)) {
                Optional optionalMethod_992 = class_746Var2.method_5829().method_1014(0.3d).method_992(class_243Var, class_243Var2);
                if (optionalMethod_992.isPresent()) {
                    double dMethod_1025 = class_243Var.method_1025((class_243) optionalMethod_992.get());
                    if (dMethod_1025 < d) {
                        d = dMethod_1025;
                        class_746Var = class_746Var2;
                        class_243Var3 = (class_243) optionalMethod_992.get();
                    }
                }
            }
        }
        if (class_746Var == null) {
            return null;
        }
        return new class_3966(class_746Var, class_243Var3);
    }

    private void render(WorldRenderEvent worldRenderEvent) {
        class_4587 class_4587VarA = worldRenderEvent.a();
        class_243 class_243VarMethod_19326 = c.field_1773.method_19418().method_19326();
        class_4587VarA.method_22903();
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        RenderSystem.disableDepthTest();
        RenderSystem.depthMask(false);
        RenderSystem.setShader(class_10142.field_53876);
        Matrix4f matrix4fMethod_23761 = class_4587VarA.method_23760().method_23761();
        RenderSystem.lineWidth(this.lineWidth.a());
        class_287 class_287VarMethod_60827 = class_289.method_1348().method_60827(class_293.class_5596.field_27378, class_290.field_1576);
        for (int i = 0; i < this.path.size(); i++) {
            class_243 class_243Var = this.path.get(i);
            float size = this.path.size() <= 1 ? 0.0f : i / (this.path.size() - 1);
            vertex(class_287VarMethod_60827, matrix4fMethod_23761, class_243Var.method_1020(class_243VarMethod_19326), pathColor(size), alpha(size));
        }
        class_286.method_43433(class_287VarMethod_60827.method_60800());
        RenderSystem.lineWidth(1.0f);
        if (this.impactMarker.a() && this.impactPoint != null) {
            renderImpactMarker(matrix4fMethod_23761, class_243VarMethod_19326);
        }
        RenderSystem.depthMask(true);
        RenderSystem.enableDepthTest();
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
        class_4587VarA.method_22909();
    }

    private void renderImpactMarker(Matrix4f matrix4f, class_243 class_243Var) {
        Color colorA = this.hitEntity ? this.hitColor.a() : pathColor(1.0f);
        float fA = this.markerSize.a() * (this.markerPulse.a() ? 1.0f + (0.18f * ((float) Math.sin(System.currentTimeMillis() * 0.006d * ((double) this.markerPulseSpeed.a())))) : 1.0f);
        class_243 class_243VarMethod_1020 = this.impactPoint.method_1020(class_243Var);
        RenderSystem.lineWidth(2.0f);
        class_287 class_287VarMethod_60827 = class_289.method_1348().method_60827(class_293.class_5596.field_29344, class_290.field_1576);
        for (int i = 0; i < MARKER_SEGMENTS; i++) {
            double d = (6.283185307179586d * ((double) i)) / 48.0d;
            double d2 = (6.283185307179586d * ((double) (i + 1))) / 48.0d;
            vertex(class_287VarMethod_60827, matrix4f, class_243VarMethod_1020.method_1031(Math.cos(d) * ((double) fA), 0.01d, Math.sin(d) * ((double) fA)), colorA, 0.9f);
            vertex(class_287VarMethod_60827, matrix4f, class_243VarMethod_1020.method_1031(Math.cos(d2) * ((double) fA), 0.01d, Math.sin(d2) * ((double) fA)), colorA, 0.9f);
        }
        class_286.method_43433(class_287VarMethod_60827.method_60800());
        RenderSystem.lineWidth(1.0f);
    }

    private Color pathColor(float f) {
        Color colorN = this.useClientColor.a() ? ModuleRegistry.CLIENT_COLOR.n() : this.lineColor.a();
        if (!this.gradient.a()) {
            return colorN;
        }
        Color colorA = this.gradientColor.a();
        return new Color(lerp(colorN.getRed(), colorA.getRed(), f), lerp(colorN.getGreen(), colorA.getGreen(), f), lerp(colorN.getBlue(), colorA.getBlue(), f));
    }

    private float alpha(float f) {
        if (!this.fadeOut.a() || f <= this.fadeStart.a()) {
            return 1.0f;
        }
        return Math.max(0.0f, 1.0f - ((f - this.fadeStart.a()) / (1.0f - this.fadeStart.a())));
    }

    private void clearPrediction() {
        this.path.clear();
        this.impactPoint = null;
        this.hitEntity = false;
    }

    private static int lerp(int i, int i2, float f) {
        return Math.round(i + ((i2 - i) * Math.max(0.0f, Math.min(1.0f, f))));
    }

    private static void vertex(class_287 class_287Var, Matrix4f matrix4f, class_243 class_243Var, Color color, float f) {
        class_287Var.method_22918(matrix4f, (float) class_243Var.field_1352, (float) class_243Var.field_1351, (float) class_243Var.field_1350).method_22915(color.getRed() / 255.0f, color.getGreen() / 255.0f, color.getBlue() / 255.0f, f);
    }
}
