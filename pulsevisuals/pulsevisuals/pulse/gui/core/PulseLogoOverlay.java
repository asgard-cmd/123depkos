package pulse.gui.core;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import net.minecraft.class_2960;
import net.minecraft.class_4587;
import pulse.render.icons.IconTextureRegistry;

public class PulseLogoOverlay implements ClickGuiOverlay {
    private static final float LOGO_TOP_PADDING = 12.0f;
    private static final float LOGO_SCALE = 0.5f;

    @Override
    public void a(class_4587 class_4587Var, Renderer2D renderer2D, float f, float f2, int i, int i2) {
        IconTextureRegistry.TextureInfo info = IconTextureRegistry.getInfo(IconTextureRegistry.PULSE_ICO);
        if (info == null) {
            return;
        }
        class_2960 class_2960VarA = info.a();
        RenderSystem.setShaderTexture(0, class_2960VarA);
        float fB = info.b() * LOGO_SCALE;
        float fC = info.c() * LOGO_SCALE;
        renderer2D.a(class_2960VarA, f + ((PulseClickGuiScreen.d() - fB) / 2.0f), (f2 - fC) - LOGO_TOP_PADDING, fB, fC, Color.WHITE, class_4587Var);
    }

    @Override
    public void a(float f, float f2, int i, int i2) {
    }
}
