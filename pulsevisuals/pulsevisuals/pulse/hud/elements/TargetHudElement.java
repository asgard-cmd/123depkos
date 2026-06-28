package pulse.hud.elements;

import java.awt.Color;
import java.util.Locale;
import net.minecraft.class_1068;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_239;
import net.minecraft.class_2960;
import net.minecraft.class_3966;
import net.minecraft.class_408;
import net.minecraft.class_4587;
import net.minecraft.class_742;
import net.minecraft.class_746;
import pulse.module.ModuleRegistry;

public class TargetHudElement extends HudElement {
    private static final float WIDTH = 134.0f;
    private static final float HEIGHT = 38.0f;
    private static final float AVATAR_SIZE = 23.0f;
    private static final float CARD_RADIUS = 7.0f;
    private static final float AVATAR_RADIUS = 4.0f;
    private static final float HP_BAR_HEIGHT = 2.4f;
    private static final float HP_BAR_WIDTH = 88.0f;
    private static final Color SHADOW = new Color(0, 0, 0, 96);
    private static final Color CARD_TOP = new Color(15, 15, 26, 232);
    private static final Color CARD_BOTTOM = new Color(9, 9, 18, 236);
    private static final Color AVATAR_BACK_TOP = new Color(30, 28, 42, 245);
    private static final Color AVATAR_BACK_BOTTOM = new Color(18, 17, 28, 245);
    private static final Color BAR_BACK = new Color(22, 20, 34, 230);
    private static final Color BAR_GLOW = new Color(125, 82, 255, 150);
    private static final Color TEXT_SECONDARY = new Color(230, 230, 238, 238);
    private final AnimationState visibilityAnimation;
    private final AnimationState healthAnimation;
    private final AnimationState switchAnimation;
    private class_1309 target;
    private String targetName;
    private float targetHealth;
    private float targetMaxHealth;
    private class_2960 skinTexture;
    private class_2960 lastTexture;
    private long textureChangedAtMs;
    private boolean visible;
    private boolean settingsBound;

    public TargetHudElement(float f, float f2) {
        super(f, f2);
        this.visibilityAnimation = new AnimationState();
        this.healthAnimation = new AnimationState();
        this.switchAnimation = new AnimationState();
        this.targetName = "Target";
        this.targetMaxHealth = 20.0f;
        this.visibilityAnimation.d(0.0d);
        this.healthAnimation.d(1.0d);
        this.switchAnimation.d(1.0d);
        this.d = WIDTH;
        this.e = 38.0f;
    }

    @Override
    protected void a() {
        bindSettings();
        float fG = g();
        this.d = WIDTH * fG;
        this.e = 38.0f * fG;
    }

    @Override
    public void a(class_4587 class_4587Var, Renderer2D renderer2D, float f, float f2) {
        if (this.a.field_1724 == null) {
            return;
        }
        a();
        updateTarget();
        float fJ = (float) this.visibilityAnimation.j();
        if (fJ < 0.01f) {
            return;
        }
        float fG = g();
        float f3 = this.b;
        float f4 = this.c;
        float f5 = WIDTH * fG;
        float f6 = 38.0f * fG;
        float f7 = 7.0f * fG;
        this.d = f5;
        this.e = f6;
        renderer2D.a(f3, f4 + (1.5f * fG), f5, f6, f7, withAlpha(SHADOW, fJ), class_4587Var);
        renderer2D.a(f3, f4, f5, f6, f7, withAlpha(CARD_TOP, fJ), withAlpha(CARD_TOP, fJ), withAlpha(CARD_BOTTOM, fJ), withAlpha(CARD_BOTTOM, fJ), class_4587Var);
        drawAvatar(class_4587Var, renderer2D, f3 + (7.0f * fG), f4 + (6.0f * fG), fJ, fG);
        drawText(class_4587Var, f3, f4, f5, fJ, fG);
        drawHealthBar(class_4587Var, renderer2D, f3, f4, fJ, fG);
    }

    private void bindSettings() {
        if (this.settingsBound || ModuleRegistry.TARGET_HUD == null) {
            return;
        }
        f().a(ModuleRegistry.TARGET_HUD);
        this.settingsBound = true;
    }

    private void updateTarget() {
        class_1309 class_1309VarCurrentTarget = HudServiceRegistry.TARGETS.currentTarget();
        if (class_1309VarCurrentTarget == null) {
            class_1309VarCurrentTarget = targetFromCrosshair();
        }
        if (class_1309VarCurrentTarget == null && (this.a.field_1755 instanceof class_408) && this.a.field_1724 != null) {
            class_1309VarCurrentTarget = this.a.field_1724;
        }
        boolean z = this.visible;
        this.visible = class_1309VarCurrentTarget != null;
        if (class_1309VarCurrentTarget != null) {
            if (class_1309VarCurrentTarget != this.target) {
                this.target = class_1309VarCurrentTarget;
                this.switchAnimation.d(0.0d);
                this.switchAnimation.a(1.0d, 0.2d, Easing.h);
                this.targetName = class_1309VarCurrentTarget.method_5477().getString();
                this.skinTexture = class_1309VarCurrentTarget instanceof class_1657 ? skinFor((class_1657) class_1309VarCurrentTarget) : class_1068.method_4649();
            }
            this.targetHealth = Math.max(0.0f, class_1309VarCurrentTarget.method_6032());
            this.targetMaxHealth = Math.max(1.0f, class_1309VarCurrentTarget.method_6063());
            if (class_1309VarCurrentTarget instanceof class_1657) {
                class_1657 class_1657Var = (class_1657) class_1309VarCurrentTarget;
                this.targetName = class_1657Var.method_7334().getName();
                this.skinTexture = skinFor(class_1657Var);
            }
        } else {
            this.target = null;
        }
        if (this.visible && !z) {
            this.visibilityAnimation.a(1.0d, 0.2d, Easing.h);
        } else if (!this.visible && z) {
            this.visibilityAnimation.a(0.0d, 0.2d, Easing.h);
        } else if (this.visible && this.visibilityAnimation.i() < 1.0d) {
            this.visibilityAnimation.a(1.0d, 0.2d, Easing.h);
        }
        float fMax = Math.max(0.0f, Math.min(1.0f, this.targetHealth / this.targetMaxHealth));
        if (Math.abs(this.healthAnimation.i() - ((double) fMax)) > 0.009999999776482582d) {
            this.healthAnimation.a(fMax, 0.15d, Easing.h);
        }
        this.visibilityAnimation.a();
        this.healthAnimation.a();
        this.switchAnimation.a();
    }

    private void drawAvatar(class_4587 class_4587Var, Renderer2D renderer2D, float f, float f2, float f3, float f4) {
        float f5 = AVATAR_SIZE * f4;
        float f6 = AVATAR_RADIUS * f4;
        renderer2D.a(f - (0.5f * f4), f2 - (0.5f * f4), f5 + f4, f5 + f4, f6, withAlpha(AVATAR_BACK_TOP, f3), withAlpha(AVATAR_BACK_TOP, f3), withAlpha(AVATAR_BACK_BOTTOM, f3), withAlpha(AVATAR_BACK_BOTTOM, f3), class_4587Var);
        class_2960 class_2960VarMethod_4649 = this.skinTexture != null ? this.skinTexture : class_1068.method_4649();
        if (this.lastTexture == null || !this.lastTexture.equals(class_2960VarMethod_4649)) {
            this.lastTexture = class_2960VarMethod_4649;
            this.textureChangedAtMs = System.currentTimeMillis();
        }
        if (System.currentTimeMillis() - this.textureChangedAtMs < 100) {
            renderer2D.a(f, f2, f5, f5, f6, withAlpha(new Color(35, 31, 45), f3), class_4587Var);
            return;
        }
        Color colorWithAlpha = withAlpha(Color.WHITE, f3);
        renderer2D.a(class_2960VarMethod_4649, f, f2, f5, f5, f6, 0.125f, 0.125f, 0.125f, 0.125f, colorWithAlpha, class_4587Var);
        renderer2D.a(class_2960VarMethod_4649, f, f2, f5, f5, f6, 0.625f, 0.125f, 0.125f, 0.125f, colorWithAlpha, class_4587Var);
        if (this.target == null || this.target.field_6235 <= 0) {
            return;
        }
        renderer2D.a(f, f2, f5, f5, f6, new Color(255, 70, 70, (int) ((this.target.field_6235 / 10.0f) * 0.5f * f3 * 155.0f)), class_4587Var);
    }

    private void drawText(class_4587 class_4587Var, float f, float f2, float f3, float f4, float f5) {
        FontRenderer fontRenderer = FontManager.b[Math.max(6, Math.min(16, Math.round(12.0f * f5)))];
        FontRenderer fontRenderer2 = FontManager.a[Math.max(6, Math.min(15, Math.round(10.8f * f5)))];
        float f6 = f + (40.0f * f5);
        fontRenderer.a(fontRenderer.a((this.targetName == null || this.targetName.isBlank()) ? "Target" : this.targetName, Math.max(1, (int) (f3 - (47.0f * f5))), false), f6, f2 + (7.0f * f5), withAlpha(Color.WHITE, f4), class_4587Var);
        fontRenderer2.a(("HP / " + String.format(Locale.ROOT, "%.1f", Float.valueOf(Math.max(0.0f, this.targetMaxHealth)))).replace('.', ','), f6, f2 + (19.5f * f5), withAlpha(TEXT_SECONDARY, f4), class_4587Var);
    }

    private void drawHealthBar(class_4587 class_4587Var, Renderer2D renderer2D, float f, float f2, float f3, float f4) {
        float f5 = f + (40.0f * f4);
        float f6 = f2 + (31.5f * f4);
        float f7 = HP_BAR_WIDTH * f4;
        float f8 = HP_BAR_HEIGHT * f4;
        float f9 = 1.3f * f4;
        renderer2D.a(f5, f6, f7, f8, f9, withAlpha(BAR_BACK, f3), class_4587Var);
        float fMax = f7 * Math.max(0.0f, Math.min(1.0f, (float) this.healthAnimation.j()));
        if (fMax <= 0.0f) {
            return;
        }
        Color colorN = ModuleRegistry.CLIENT_COLOR.n();
        Color color = new Color(Math.max(0, colorN.getRed() - 34), Math.max(0, colorN.getGreen() - 34), Math.max(0, colorN.getBlue() - 34), colorN.getAlpha());
        renderer2D.a(f5 - (0.55f * f4), f6 - (0.55f * f4), fMax + (1.1f * f4), f8 + (1.1f * f4), 2.0f * f4, withAlpha(BAR_GLOW, f3), class_4587Var);
        renderer2D.a(f5, f6, fMax, f8, f9, withAlpha(colorN, f3), withAlpha(colorN, f3), withAlpha(color, f3), withAlpha(color, f3), class_4587Var);
        renderer2D.a(f5 + (0.9f * f4), f6 + (0.35f * f4), Math.max(0.0f, fMax - (1.8f * f4)), 0.55f * f4, 0.45f * f4, withAlpha(new Color(235, 235, 245, 120), f3), class_4587Var);
    }

    private class_2960 skinFor(class_1657 class_1657Var) {
        class_2960 class_2960VarComp_1626;
        return (!(class_1657Var instanceof class_742) || (class_2960VarComp_1626 = ((class_742) class_1657Var).method_52814().comp_1626()) == null) ? class_1068.method_4649() : class_2960VarComp_1626;
    }

    private class_1309 targetFromCrosshair() {
        class_3966 class_3966Var;
        class_746 class_746Var;
        if (this.a.field_1724 == null || this.a.field_1687 == null || (class_3966Var = this.a.field_1765) == null || class_3966Var.method_17783() != class_239.class_240.field_1331 || !(class_3966Var instanceof class_3966)) {
            return null;
        }
        class_746 class_746VarMethod_17782 = class_3966Var.method_17782();
        if (!(class_746VarMethod_17782 instanceof class_1309) || (class_746Var = (class_1309) class_746VarMethod_17782) == this.a.field_1724 || !class_746Var.method_5805() || class_746Var.method_31481()) {
            return null;
        }
        return class_746Var;
    }

    private static Color withAlpha(Color color, float f) {
        return new Color(color.getRed(), color.getGreen(), color.getBlue(), Math.max(0, Math.min(255, (int) (color.getAlpha() * f))));
    }
}
