package pulse.render.world;

import com.mojang.blaze3d.systems.RenderSystem;
import java.util.HashSet;
import java.util.Iterator;
import lombok.Generated;
import meteordevelopment.orbit.EventPriority;
import net.minecraft.class_10142;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_293;
import net.minecraft.class_2960;
import net.minecraft.class_4587;
import net.minecraft.class_7833;
import org.joml.Matrix4f;
import org.lwjgl.opengl.GL11;
import pulse.client.MinecraftContext;
import ru.pulse.Pulse;

public final class WorldRenderUtils implements MinecraftContext {
    private static final class_289 e = class_289.method_1348();
    private static final class_2960 f = class_2960.method_60655(Pulse.CLIENT_NAME, "textures/bloom.png");
    public static int a;
    public static boolean b;

    public static void a(class_4587 class_4587Var, class_243 class_243Var, float f2, int i, class_2960 class_2960Var, float f3, boolean z) {
        RenderSystem.setShader(class_10142.field_53880);
        RenderSystem.setShaderTexture(0, class_2960Var);
        class_4587Var.method_22903();
        RenderSystem.disableCull();
        if (z) {
            RenderSystem.disableDepthTest();
            GL11.glDepthMask(Bool.from(0));
        } else {
            GL11.glDepthMask(Bool.from(0));
        }
        RenderSystem.enableBlend();
        int i2 = i >> 16;
        int i3 = ((i2 ^ (-1)) | 255) - (i2 ^ (-1));
        int i4 = i >> 8;
        int i5 = ((i4 ^ (-1)) | 255) - (i4 ^ (-1));
        int i6 = i >> 24;
        int i7 = ((i6 ^ (-1)) | 255) - (i6 ^ (-1));
        RenderSystem.blendFunc(770, 771);
        class_243 class_243VarMethod_19326 = c.method_1561().field_4686.method_19326();
        class_4587Var.method_22904((-class_243VarMethod_19326.field_1352) + class_243Var.field_1352, (-class_243VarMethod_19326.field_1351) + class_243Var.field_1351, (-class_243VarMethod_19326.field_1350) + class_243Var.field_1350);
        class_4587Var.method_22907(c.method_1561().method_24197());
        class_4587Var.method_22907(class_7833.field_40718.rotationDegrees(f3));
        class_4587Var.method_22905(f2, f2, f2);
        class_287 class_287VarMethod_60827 = e.method_60827(class_293.class_5596.field_27382, class_290.field_1575);
        float f4 = i3 / 255.0f;
        float f5 = i5 / 255.0f;
        float f6 = (((i ^ (-1)) | 255) - (i ^ (-1))) / 255.0f;
        float f7 = i7 / 255.0f;
        class_287VarMethod_60827.method_22918(class_4587Var.method_23760().method_23761(), -0.5f, -0.5f, 0.0f).method_22913(0.0f, 0.0f).method_22915(f4, f5, f6, f7);
        class_287VarMethod_60827.method_22918(class_4587Var.method_23760().method_23761(), 0.5f, -0.5f, 0.0f).method_22913(1.0f, 0.0f).method_22915(f4, f5, f6, f7);
        class_287VarMethod_60827.method_22918(class_4587Var.method_23760().method_23761(), 0.5f, 0.5f, 0.0f).method_22913(1.0f, 1.0f).method_22915(f4, f5, f6, f7);
        class_287VarMethod_60827.method_22918(class_4587Var.method_23760().method_23761(), -0.5f, 0.5f, 0.0f).method_22913(0.0f, 1.0f).method_22915(f4, f5, f6, f7);
        class_286.method_43433(class_287VarMethod_60827.method_60800());
        if (z) {
            RenderSystem.enableDepthTest();
            GL11.glDepthMask(Bool.from(1));
        } else {
            GL11.glDepthMask(Bool.from(1));
        }
        RenderSystem.enableCull();
        class_4587Var.method_22909();
    }

    public static void a(class_4587 class_4587Var, class_243 class_243Var, float f2, int i) {
        RenderSystem.setShaderTexture(0, f);
        RenderSystem.setShader(class_10142.field_53880);
        class_4587Var.method_22903();
        RenderSystem.disableCull();
        GL11.glDepthMask(Bool.from(0));
        RenderSystem.enableBlend();
        int i2 = i >> 16;
        int i3 = ((i2 ^ (-1)) | 255) - (i2 ^ (-1));
        int i4 = i >> 8;
        int i5 = ((i4 ^ (-1)) | 255) - (i4 ^ (-1));
        int i6 = ((i ^ (-1)) | 255) - (i ^ (-1));
        int i7 = i >> 24;
        int i8 = ((i7 ^ (-1)) | 255) - (i7 ^ (-1));
        if (((((i3 ^ i5) + (2 * (i3 & i5))) - (i6 ^ (-1))) - 1) / 765.0f >= 0.2f) {
            RenderSystem.blendFunc(770, 1);
            class_243 class_243VarMethod_19326 = c.method_1561().field_4686.method_19326();
            class_4587Var.method_22904((-class_243VarMethod_19326.field_1352) + class_243Var.field_1352, (-class_243VarMethod_19326.field_1351) + class_243Var.field_1351, (-class_243VarMethod_19326.field_1350) + class_243Var.field_1350);
            class_4587Var.method_22907(c.method_1561().method_24197());
            class_4587Var.method_22905(f2, f2, f2);
            class_287 class_287VarMethod_60827 = e.method_60827(class_293.class_5596.field_27382, class_290.field_1575);
            float f3 = i3 / 255.0f;
            float f4 = i5 / 255.0f;
            float f5 = i6 / 255.0f;
            float f6 = i8 / 255.0f;
            class_287VarMethod_60827.method_22918(class_4587Var.method_23760().method_23761(), -0.5f, -0.5f, 0.0f).method_22913(0.0f, 0.0f).method_22915(f3, f4, f5, f6);
            class_287VarMethod_60827.method_22918(class_4587Var.method_23760().method_23761(), 0.5f, -0.5f, 0.0f).method_22913(1.0f, 0.0f).method_22915(f3, f4, f5, f6);
            class_287VarMethod_60827.method_22918(class_4587Var.method_23760().method_23761(), 0.5f, 0.5f, 0.0f).method_22913(1.0f, 1.0f).method_22915(f3, f4, f5, f6);
            class_287VarMethod_60827.method_22918(class_4587Var.method_23760().method_23761(), -0.5f, 0.5f, 0.0f).method_22913(0.0f, 1.0f).method_22915(f3, f4, f5, f6);
            class_286.method_43433(class_287VarMethod_60827.method_60800());
            RenderSystem.blendFunc(770, 771);
        } else {
            RenderSystem.blendFunc(770, 771);
            class_243 class_243VarMethod_193262 = c.method_1561().field_4686.method_19326();
            class_4587Var.method_22904((-class_243VarMethod_193262.field_1352) + class_243Var.field_1352, (-class_243VarMethod_193262.field_1351) + class_243Var.field_1351, (-class_243VarMethod_193262.field_1350) + class_243Var.field_1350);
            class_4587Var.method_22907(c.method_1561().method_24197());
            class_4587Var.method_22905(f2 * 1.2f, f2 * 1.2f, f2 * 1.2f);
            class_287 class_287VarMethod_608272 = e.method_60827(class_293.class_5596.field_27382, class_290.field_1575);
            float f7 = (i8 / 255.0f) * 0.3f;
            class_287VarMethod_608272.method_22918(class_4587Var.method_23760().method_23761(), -0.5f, -0.5f, 0.0f).method_22913(0.0f, 0.0f).method_22915(1.0f, 1.0f, 1.0f, f7);
            class_287VarMethod_608272.method_22918(class_4587Var.method_23760().method_23761(), 0.5f, -0.5f, 0.0f).method_22913(1.0f, 0.0f).method_22915(1.0f, 1.0f, 1.0f, f7);
            class_287VarMethod_608272.method_22918(class_4587Var.method_23760().method_23761(), 0.5f, 0.5f, 0.0f).method_22913(1.0f, 1.0f).method_22915(1.0f, 1.0f, 1.0f, f7);
            class_287VarMethod_608272.method_22918(class_4587Var.method_23760().method_23761(), -0.5f, 0.5f, 0.0f).method_22913(0.0f, 1.0f).method_22915(1.0f, 1.0f, 1.0f, f7);
            class_286.method_43433(class_287VarMethod_608272.method_60800());
            class_4587Var.method_22905(0.8333333f, 0.8333333f, 0.8333333f);
            class_287 class_287VarMethod_608273 = e.method_60827(class_293.class_5596.field_27382, class_290.field_1575);
            float f8 = i3 / 255.0f;
            float f9 = i5 / 255.0f;
            float f10 = i6 / 255.0f;
            float f11 = i8 / 255.0f;
            class_287VarMethod_608273.method_22918(class_4587Var.method_23760().method_23761(), -0.5f, -0.5f, 0.0f).method_22913(0.0f, 0.0f).method_22915(f8, f9, f10, f11);
            class_287VarMethod_608273.method_22918(class_4587Var.method_23760().method_23761(), 0.5f, -0.5f, 0.0f).method_22913(1.0f, 0.0f).method_22915(f8, f9, f10, f11);
            class_287VarMethod_608273.method_22918(class_4587Var.method_23760().method_23761(), 0.5f, 0.5f, 0.0f).method_22913(1.0f, 1.0f).method_22915(f8, f9, f10, f11);
            class_287VarMethod_608273.method_22918(class_4587Var.method_23760().method_23761(), -0.5f, 0.5f, 0.0f).method_22913(0.0f, 1.0f).method_22915(f8, f9, f10, f11);
            class_286.method_43433(class_287VarMethod_608273.method_60800());
        }
        GL11.glDepthMask(Bool.from(1));
        RenderSystem.enableCull();
        class_4587Var.method_22909();
    }

    public static void a(class_4587 class_4587Var, class_238 class_238Var, int i) {
        class_4587Var.method_22903();
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.setShader(class_10142.field_53876);
        RenderSystem.enableDepthTest();
        RenderSystem.depthMask(Bool.from(1));
        GL11.glEnable(10754);
        GL11.glPolygonOffset(-1.0f, -1.0f);
        RenderSystem.lineWidth(1.5f);
        class_289 class_289VarMethod_1348 = class_289.method_1348();
        Matrix4f matrix4fMethod_23761 = class_4587Var.method_23760().method_23761();
        class_243 class_243VarMethod_19326 = c.field_1773.method_19418().method_19326();
        double d = class_238Var.field_1323 - class_243VarMethod_19326.field_1352;
        double d2 = class_238Var.field_1322 - class_243VarMethod_19326.field_1351;
        double d3 = class_238Var.field_1321 - class_243VarMethod_19326.field_1350;
        double d4 = class_238Var.field_1320 - class_243VarMethod_19326.field_1352;
        double d5 = class_238Var.field_1325 - class_243VarMethod_19326.field_1351;
        double d6 = class_238Var.field_1324 - class_243VarMethod_19326.field_1350;
        int i2 = i >> 16;
        float f2 = (((i2 ^ (-1)) | 255) - (i2 ^ (-1))) / 255.0f;
        int i3 = i >> 8;
        float f3 = (((i3 ^ (-1)) | 255) - (i3 ^ (-1))) / 255.0f;
        float f4 = (((i ^ (-1)) | 255) - (i ^ (-1))) / 255.0f;
        int i4 = i >> 24;
        float f5 = (((i4 ^ (-1)) | 255) - (i4 ^ (-1))) / 255.0f;
        if (f5 == 0.0f) {
            f5 = 1.0f;
        }
        class_287 class_287VarMethod_60827 = class_289VarMethod_1348.method_60827(class_293.class_5596.field_29345, class_290.field_1576);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) d, (float) d2, (float) d3).method_22915(f2, f3, f4, f5);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) d4, (float) d2, (float) d3).method_22915(f2, f3, f4, f5);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) d4, (float) d2, (float) d6).method_22915(f2, f3, f4, f5);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) d, (float) d2, (float) d6).method_22915(f2, f3, f4, f5);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) d, (float) d2, (float) d3).method_22915(f2, f3, f4, f5);
        class_286.method_43433(class_287VarMethod_60827.method_60800());
        class_287 class_287VarMethod_608272 = class_289VarMethod_1348.method_60827(class_293.class_5596.field_29345, class_290.field_1576);
        class_287VarMethod_608272.method_22918(matrix4fMethod_23761, (float) d, (float) d5, (float) d3).method_22915(f2, f3, f4, f5);
        class_287VarMethod_608272.method_22918(matrix4fMethod_23761, (float) d4, (float) d5, (float) d3).method_22915(f2, f3, f4, f5);
        class_287VarMethod_608272.method_22918(matrix4fMethod_23761, (float) d4, (float) d5, (float) d6).method_22915(f2, f3, f4, f5);
        class_287VarMethod_608272.method_22918(matrix4fMethod_23761, (float) d, (float) d5, (float) d6).method_22915(f2, f3, f4, f5);
        class_287VarMethod_608272.method_22918(matrix4fMethod_23761, (float) d, (float) d5, (float) d3).method_22915(f2, f3, f4, f5);
        class_286.method_43433(class_287VarMethod_608272.method_60800());
        class_287 class_287VarMethod_608273 = class_289VarMethod_1348.method_60827(class_293.class_5596.field_29344, class_290.field_1576);
        class_287VarMethod_608273.method_22918(matrix4fMethod_23761, (float) d, (float) d2, (float) d3).method_22915(f2, f3, f4, f5);
        class_287VarMethod_608273.method_22918(matrix4fMethod_23761, (float) d, (float) d5, (float) d3).method_22915(f2, f3, f4, f5);
        class_287VarMethod_608273.method_22918(matrix4fMethod_23761, (float) d4, (float) d2, (float) d3).method_22915(f2, f3, f4, f5);
        class_287VarMethod_608273.method_22918(matrix4fMethod_23761, (float) d4, (float) d5, (float) d3).method_22915(f2, f3, f4, f5);
        class_287VarMethod_608273.method_22918(matrix4fMethod_23761, (float) d4, (float) d2, (float) d6).method_22915(f2, f3, f4, f5);
        class_287VarMethod_608273.method_22918(matrix4fMethod_23761, (float) d4, (float) d5, (float) d6).method_22915(f2, f3, f4, f5);
        class_287VarMethod_608273.method_22918(matrix4fMethod_23761, (float) d, (float) d2, (float) d6).method_22915(f2, f3, f4, f5);
        class_287VarMethod_608273.method_22918(matrix4fMethod_23761, (float) d, (float) d5, (float) d6).method_22915(f2, f3, f4, f5);
        class_286.method_43433(class_287VarMethod_608273.method_60800());
        GL11.glPolygonOffset(0.0f, 0.0f);
        GL11.glDisable(10754);
        RenderSystem.lineWidth(1.0f);
        RenderSystem.disableBlend();
        class_4587Var.method_22909();
    }

    public static void a(class_4587 class_4587Var, class_243 class_243Var, float f2, int i, int i2, float f3) {
        class_4587Var.method_22903();
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.setShader(class_10142.field_53876);
        RenderSystem.enableDepthTest();
        RenderSystem.depthMask(Bool.from(1));
        GL11.glEnable(10754);
        GL11.glPolygonOffset(-1.0f, -1.0f);
        RenderSystem.lineWidth(1.5f);
        class_289 class_289VarMethod_1348 = class_289.method_1348();
        Matrix4f matrix4fMethod_23761 = class_4587Var.method_23760().method_23761();
        class_243 class_243VarMethod_19326 = c.field_1773.method_19418().method_19326();
        int i3 = i2 >> 16;
        float f4 = (((i3 ^ (-1)) | 255) - (i3 ^ (-1))) / 255.0f;
        int i4 = i2 >> 8;
        float f5 = (((i4 ^ (-1)) | 255) - (i4 ^ (-1))) / 255.0f;
        float f6 = (((i2 ^ (-1)) | 255) - (i2 ^ (-1))) / 255.0f;
        int i5 = i2 >> 24;
        float f7 = (((i5 ^ (-1)) | 255) - (i5 ^ (-1))) / 255.0f;
        if (f7 == 0.0f) {
            f7 = 1.0f;
        }
        class_287 class_287VarMethod_60827 = class_289VarMethod_1348.method_60827(class_293.class_5596.field_29345, class_290.field_1576);
        for (int i6 = 0; i6 <= i; i6++) {
            double d = (6.283185307179586d * ((double) i6)) / ((double) i);
            class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) ((class_243Var.field_1352 + (((double) f2) * Math.cos(d))) - class_243VarMethod_19326.field_1352), (float) (((class_243Var.field_1351 + ((double) f3)) + 1.0d) - class_243VarMethod_19326.field_1351), (float) ((class_243Var.field_1350 + (((double) f2) * Math.sin(d))) - class_243VarMethod_19326.field_1350)).method_22915(f4, f5, f6, f7);
        }
        class_286.method_43433(class_287VarMethod_60827.method_60800());
        GL11.glPolygonOffset(0.0f, 0.0f);
        GL11.glDisable(10754);
        RenderSystem.lineWidth(1.0f);
        RenderSystem.disableBlend();
        class_4587Var.method_22909();
    }

    public static void a(class_4587 class_4587Var, class_243 class_243Var, float f2, int i, int i2) {
        class_4587Var.method_22903();
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableDepthTest();
        RenderSystem.depthMask(Bool.from(0));
        RenderSystem.setShader(class_10142.field_53876);
        class_289 class_289VarMethod_1348 = class_289.method_1348();
        Matrix4f matrix4fMethod_23761 = class_4587Var.method_23760().method_23761();
        class_243 class_243VarMethod_19326 = c.field_1773.method_19418().method_19326();
        int i3 = i2 >> 16;
        float f3 = (((i3 ^ (-1)) | 255) - (i3 ^ (-1))) / 255.0f;
        int i4 = i2 >> 8;
        float f4 = (((i4 ^ (-1)) | 255) - (i4 ^ (-1))) / 255.0f;
        float f5 = (((i2 ^ (-1)) | 255) - (i2 ^ (-1))) / 255.0f;
        int i5 = i2 >> 24;
        float f6 = ((((i5 ^ (-1)) | 255) - (i5 ^ (-1))) / 255.0f) * 0.3f;
        class_287 class_287VarMethod_60827 = class_289VarMethod_1348.method_60827(class_293.class_5596.field_27381, class_290.field_1576);
        double d = class_243Var.field_1352 - class_243VarMethod_19326.field_1352;
        double d2 = class_243Var.field_1351 - class_243VarMethod_19326.field_1351;
        double d3 = class_243Var.field_1350 - class_243VarMethod_19326.field_1350;
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) d, (float) d2, (float) d3).method_22915(f3, f4, f5, f6);
        for (int i6 = 0; i6 <= i; i6++) {
            double d4 = (6.283185307179586d * ((double) i6)) / ((double) i);
            class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) (d + (((double) f2) * Math.cos(d4))), (float) d2, (float) (d3 + (((double) f2) * Math.sin(d4)))).method_22915(f3, f4, f5, f6);
        }
        class_286.method_43433(class_287VarMethod_60827.method_60800());
        RenderSystem.enableDepthTest();
        RenderSystem.depthMask(Bool.from(1));
        RenderSystem.disableBlend();
        class_4587Var.method_22909();
    }

    public static void a(class_4587 class_4587Var, class_243 class_243Var, float f2, float f3, int i, int i2) {
        class_4587Var.method_22903();
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableDepthTest();
        RenderSystem.depthMask(Bool.from(0));
        RenderSystem.lineWidth(1.5f);
        a(class_4587Var, class_243Var, f2, i, i2, 0.0f);
        a(class_4587Var, class_243Var, f2, i, i2, f3);
        class_289 class_289VarMethod_1348 = class_289.method_1348();
        Matrix4f matrix4fMethod_23761 = class_4587Var.method_23760().method_23761();
        class_243 class_243VarMethod_19326 = c.field_1773.method_19418().method_19326();
        int i3 = i2 >> 16;
        float f4 = (((i3 ^ (-1)) | 255) - (i3 ^ (-1))) / 255.0f;
        int i4 = i2 >> 8;
        float f5 = (((i4 ^ (-1)) | 255) - (i4 ^ (-1))) / 255.0f;
        float f6 = (((i2 ^ (-1)) | 255) - (i2 ^ (-1))) / 255.0f;
        int i5 = i2 >> 24;
        float f7 = (((i5 ^ (-1)) | 255) - (i5 ^ (-1))) / 255.0f;
        if (f7 == 0.0f) {
            f7 = 1.0f;
        }
        RenderSystem.setShader(class_10142.field_53876);
        class_287 class_287VarMethod_60827 = class_289VarMethod_1348.method_60827(class_293.class_5596.field_29344, class_290.field_1576);
        for (int i6 = 0; i6 < 8; i6++) {
            double d = (6.283185307179586d * ((double) i6)) / 8.0d;
            double dCos = (class_243Var.field_1352 + (((double) f2) * Math.cos(d))) - class_243VarMethod_19326.field_1352;
            double dSin = (class_243Var.field_1350 + (((double) f2) * Math.sin(d))) - class_243VarMethod_19326.field_1350;
            double d2 = class_243Var.field_1351 - class_243VarMethod_19326.field_1351;
            class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) dCos, (float) d2, (float) dSin).method_22915(f4, f5, f6, f7);
            class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) dCos, (float) (d2 + ((double) f3)), (float) dSin).method_22915(f4, f5, f6, f7);
        }
        class_286.method_43433(class_287VarMethod_60827.method_60800());
        RenderSystem.lineWidth(1.0f);
        RenderSystem.enableDepthTest();
        RenderSystem.depthMask(Bool.from(1));
        RenderSystem.disableBlend();
        class_4587Var.method_22909();
    }

    public static void b(class_4587 class_4587Var, class_238 class_238Var, int i) {
        class_4587Var.method_22903();
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.enableDepthTest();
        RenderSystem.depthMask(Bool.from(0));
        RenderSystem.disableCull();
        RenderSystem.setShader(class_10142.field_53876);
        class_289 class_289VarMethod_1348 = class_289.method_1348();
        Matrix4f matrix4fMethod_23761 = class_4587Var.method_23760().method_23761();
        class_243 class_243VarMethod_19326 = c.field_1773.method_19418().method_19326();
        double d = class_238Var.field_1323 - class_243VarMethod_19326.field_1352;
        double d2 = class_238Var.field_1322 - class_243VarMethod_19326.field_1351;
        double d3 = class_238Var.field_1321 - class_243VarMethod_19326.field_1350;
        double d4 = class_238Var.field_1320 - class_243VarMethod_19326.field_1352;
        double d5 = class_238Var.field_1325 - class_243VarMethod_19326.field_1351;
        double d6 = class_238Var.field_1324 - class_243VarMethod_19326.field_1350;
        int i2 = i >> 16;
        float f2 = (((i2 ^ (-1)) | 255) - (i2 ^ (-1))) / 255.0f;
        int i3 = i >> 8;
        float f3 = (((i3 ^ (-1)) | 255) - (i3 ^ (-1))) / 255.0f;
        float f4 = (((i ^ (-1)) | 255) - (i ^ (-1))) / 255.0f;
        int i4 = i >> 24;
        float f5 = (((i4 ^ (-1)) | 255) - (i4 ^ (-1))) / 255.0f;
        if (f5 == 0.0f) {
            f5 = 1.0f;
        } else if (b) {
            throw new RuntimeException();
        }
        float f6 = f5 * 0.11f;
        class_287 class_287VarMethod_60827 = class_289VarMethod_1348.method_60827(class_293.class_5596.field_27382, class_290.field_1576);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) d, (float) d2, (float) d3).method_22915(f2, f3, f4, f6);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) d4, (float) d2, (float) d3).method_22915(f2, f3, f4, f6);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) d4, (float) d2, (float) d6).method_22915(f2, f3, f4, f6);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) d, (float) d2, (float) d6).method_22915(f2, f3, f4, f6);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) d, (float) d5, (float) d3).method_22915(f2, f3, f4, f6);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) d, (float) d5, (float) d6).method_22915(f2, f3, f4, f6);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) d4, (float) d5, (float) d6).method_22915(f2, f3, f4, f6);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) d4, (float) d5, (float) d3).method_22915(f2, f3, f4, f6);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) d, (float) d2, (float) d3).method_22915(f2, f3, f4, f6);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) d, (float) d5, (float) d3).method_22915(f2, f3, f4, f6);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) d4, (float) d5, (float) d3).method_22915(f2, f3, f4, f6);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) d4, (float) d2, (float) d3).method_22915(f2, f3, f4, f6);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) d, (float) d2, (float) d6).method_22915(f2, f3, f4, f6);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) d4, (float) d2, (float) d6).method_22915(f2, f3, f4, f6);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) d4, (float) d5, (float) d6).method_22915(f2, f3, f4, f6);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) d, (float) d5, (float) d6).method_22915(f2, f3, f4, f6);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) d, (float) d2, (float) d3).method_22915(f2, f3, f4, f6);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) d, (float) d2, (float) d6).method_22915(f2, f3, f4, f6);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) d, (float) d5, (float) d6).method_22915(f2, f3, f4, f6);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) d, (float) d5, (float) d3).method_22915(f2, f3, f4, f6);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) d4, (float) d2, (float) d3).method_22915(f2, f3, f4, f6);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) d4, (float) d5, (float) d3).method_22915(f2, f3, f4, f6);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) d4, (float) d5, (float) d6).method_22915(f2, f3, f4, f6);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) d4, (float) d2, (float) d6).method_22915(f2, f3, f4, f6);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) d, (float) d2, (float) d3).method_22915(f2, f3, f4, f6);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) d, (float) d2, (float) d6).method_22915(f2, f3, f4, f6);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) d4, (float) d2, (float) d6).method_22915(f2, f3, f4, f6);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) d4, (float) d2, (float) d3).method_22915(f2, f3, f4, f6);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) d, (float) d5, (float) d3).method_22915(f2, f3, f4, f6);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) d4, (float) d5, (float) d3).method_22915(f2, f3, f4, f6);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) d4, (float) d5, (float) d6).method_22915(f2, f3, f4, f6);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) d, (float) d5, (float) d6).method_22915(f2, f3, f4, f6);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) d, (float) d2, (float) d3).method_22915(f2, f3, f4, f6);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) d, (float) d5, (float) d3).method_22915(f2, f3, f4, f6);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) d4, (float) d5, (float) d3).method_22915(f2, f3, f4, f6);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) d4, (float) d2, (float) d3).method_22915(f2, f3, f4, f6);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) d, (float) d2, (float) d6).method_22915(f2, f3, f4, f6);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) d, (float) d5, (float) d6).method_22915(f2, f3, f4, f6);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) d4, (float) d5, (float) d6).method_22915(f2, f3, f4, f6);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) d4, (float) d2, (float) d6).method_22915(f2, f3, f4, f6);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) d, (float) d2, (float) d3).method_22915(f2, f3, f4, f6);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) d, (float) d5, (float) d3).method_22915(f2, f3, f4, f6);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) d, (float) d5, (float) d6).method_22915(f2, f3, f4, f6);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) d, (float) d2, (float) d6).method_22915(f2, f3, f4, f6);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) d4, (float) d2, (float) d3).method_22915(f2, f3, f4, f6);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) d4, (float) d2, (float) d6).method_22915(f2, f3, f4, f6);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) d4, (float) d5, (float) d6).method_22915(f2, f3, f4, f6);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) d4, (float) d5, (float) d3).method_22915(f2, f3, f4, f6);
        class_286.method_43433(class_287VarMethod_60827.method_60800());
        RenderSystem.enableCull();
        RenderSystem.depthMask(Bool.from(1));
        GL11.glEnable(10754);
        GL11.glPolygonOffset(-1.0f, -1.0f);
        RenderSystem.lineWidth(1.5f);
        class_287 class_287VarMethod_608272 = class_289VarMethod_1348.method_60827(class_293.class_5596.field_29345, class_290.field_1576);
        class_287VarMethod_608272.method_22918(matrix4fMethod_23761, (float) d, (float) d2, (float) d3).method_22915(f2, f3, f4, f5);
        class_287VarMethod_608272.method_22918(matrix4fMethod_23761, (float) d4, (float) d2, (float) d3).method_22915(f2, f3, f4, f5);
        class_287VarMethod_608272.method_22918(matrix4fMethod_23761, (float) d4, (float) d2, (float) d6).method_22915(f2, f3, f4, f5);
        class_287VarMethod_608272.method_22918(matrix4fMethod_23761, (float) d, (float) d2, (float) d6).method_22915(f2, f3, f4, f5);
        class_287VarMethod_608272.method_22918(matrix4fMethod_23761, (float) d, (float) d2, (float) d3).method_22915(f2, f3, f4, f5);
        class_286.method_43433(class_287VarMethod_608272.method_60800());
        class_287 class_287VarMethod_608273 = class_289VarMethod_1348.method_60827(class_293.class_5596.field_29345, class_290.field_1576);
        class_287VarMethod_608273.method_22918(matrix4fMethod_23761, (float) d, (float) d5, (float) d3).method_22915(f2, f3, f4, f5);
        class_287VarMethod_608273.method_22918(matrix4fMethod_23761, (float) d4, (float) d5, (float) d3).method_22915(f2, f3, f4, f5);
        class_287VarMethod_608273.method_22918(matrix4fMethod_23761, (float) d4, (float) d5, (float) d6).method_22915(f2, f3, f4, f5);
        class_287VarMethod_608273.method_22918(matrix4fMethod_23761, (float) d, (float) d5, (float) d6).method_22915(f2, f3, f4, f5);
        class_287VarMethod_608273.method_22918(matrix4fMethod_23761, (float) d, (float) d5, (float) d3).method_22915(f2, f3, f4, f5);
        class_286.method_43433(class_287VarMethod_608273.method_60800());
        class_287 class_287VarMethod_608274 = class_289VarMethod_1348.method_60827(class_293.class_5596.field_29344, class_290.field_1576);
        class_287VarMethod_608274.method_22918(matrix4fMethod_23761, (float) d, (float) d2, (float) d3).method_22915(f2, f3, f4, f5);
        class_287VarMethod_608274.method_22918(matrix4fMethod_23761, (float) d, (float) d5, (float) d3).method_22915(f2, f3, f4, f5);
        class_287VarMethod_608274.method_22918(matrix4fMethod_23761, (float) d4, (float) d2, (float) d3).method_22915(f2, f3, f4, f5);
        class_287VarMethod_608274.method_22918(matrix4fMethod_23761, (float) d4, (float) d5, (float) d3).method_22915(f2, f3, f4, f5);
        class_287VarMethod_608274.method_22918(matrix4fMethod_23761, (float) d4, (float) d2, (float) d6).method_22915(f2, f3, f4, f5);
        class_287VarMethod_608274.method_22918(matrix4fMethod_23761, (float) d4, (float) d5, (float) d6).method_22915(f2, f3, f4, f5);
        class_287VarMethod_608274.method_22918(matrix4fMethod_23761, (float) d, (float) d2, (float) d6).method_22915(f2, f3, f4, f5);
        class_287VarMethod_608274.method_22918(matrix4fMethod_23761, (float) d, (float) d5, (float) d6).method_22915(f2, f3, f4, f5);
        class_286.method_43433(class_287VarMethod_608274.method_60800());
        GL11.glPolygonOffset(0.0f, 0.0f);
        GL11.glDisable(10754);
        RenderSystem.lineWidth(1.0f);
        RenderSystem.disableBlend();
        class_4587Var.method_22909();
    }

    public static void a(class_4587 class_4587Var, Iterable<class_2338> iterable, int i) {
        class_4587Var.method_22903();
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.setShader(class_10142.field_53876);
        RenderSystem.enableDepthTest();
        RenderSystem.depthMask(Bool.from(1));
        GL11.glEnable(10754);
        GL11.glPolygonOffset(-1.0f, -1.0f);
        RenderSystem.lineWidth(1.5f);
        class_289 class_289VarMethod_1348 = class_289.method_1348();
        Matrix4f matrix4fMethod_23761 = class_4587Var.method_23760().method_23761();
        class_243 class_243VarMethod_19326 = c.field_1773.method_19418().method_19326();
        int i2 = i >> 16;
        float f2 = (((i2 ^ (-1)) | 255) - (i2 ^ (-1))) / 255.0f;
        int i3 = i >> 8;
        float f3 = (((i3 ^ (-1)) | 255) - (i3 ^ (-1))) / 255.0f;
        float f4 = (((i ^ (-1)) | 255) - (i ^ (-1))) / 255.0f;
        int i4 = i >> 24;
        float f5 = (((i4 ^ (-1)) | 255) - (i4 ^ (-1))) / 255.0f;
        if (f5 == 0.0f) {
            f5 = 1.0f;
        }
        HashSet<class_2338> hashSet = new HashSet();
        Iterator<class_2338> it = iterable.iterator();
        while (it.hasNext()) {
            hashSet.add(it.next());
        }
        class_287 class_287VarMethod_60827 = class_289VarMethod_1348.method_60827(class_293.class_5596.field_29344, class_290.field_1576);
        for (class_2338 class_2338Var : hashSet) {
            float fMethod_10263 = class_2338Var.method_10263() - ((float) class_243VarMethod_19326.field_1352);
            float fMethod_10264 = class_2338Var.method_10264() - ((float) class_243VarMethod_19326.field_1351);
            float fMethod_10260 = class_2338Var.method_10260() - ((float) class_243VarMethod_19326.field_1350);
            float f6 = fMethod_10263 + 1.0f;
            float f7 = fMethod_10264 + 1.0f;
            float f8 = fMethod_10260 + 1.0f;
            if (!hashSet.contains(class_2338Var.method_10074())) {
                if (!hashSet.contains(class_2338Var.method_10067())) {
                    class_287VarMethod_60827.method_22918(matrix4fMethod_23761, fMethod_10263, fMethod_10264, fMethod_10260).method_22915(f2, f3, f4, f5);
                    class_287VarMethod_60827.method_22918(matrix4fMethod_23761, fMethod_10263, fMethod_10264, f8).method_22915(f2, f3, f4, f5);
                }
                if (!hashSet.contains(class_2338Var.method_10078())) {
                    class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f6, fMethod_10264, fMethod_10260).method_22915(f2, f3, f4, f5);
                    class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f6, fMethod_10264, f8).method_22915(f2, f3, f4, f5);
                }
                if (!hashSet.contains(class_2338Var.method_10095())) {
                    class_287VarMethod_60827.method_22918(matrix4fMethod_23761, fMethod_10263, fMethod_10264, fMethod_10260).method_22915(f2, f3, f4, f5);
                    class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f6, fMethod_10264, fMethod_10260).method_22915(f2, f3, f4, f5);
                }
                if (!hashSet.contains(class_2338Var.method_10072())) {
                    class_287VarMethod_60827.method_22918(matrix4fMethod_23761, fMethod_10263, fMethod_10264, f8).method_22915(f2, f3, f4, f5);
                    class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f6, fMethod_10264, f8).method_22915(f2, f3, f4, f5);
                }
            }
            if (!hashSet.contains(class_2338Var.method_10084())) {
                if (!hashSet.contains(class_2338Var.method_10067())) {
                    class_287VarMethod_60827.method_22918(matrix4fMethod_23761, fMethod_10263, f7, fMethod_10260).method_22915(f2, f3, f4, f5);
                    class_287VarMethod_60827.method_22918(matrix4fMethod_23761, fMethod_10263, f7, f8).method_22915(f2, f3, f4, f5);
                }
                if (!hashSet.contains(class_2338Var.method_10078())) {
                    class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f6, f7, fMethod_10260).method_22915(f2, f3, f4, f5);
                    class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f6, f7, f8).method_22915(f2, f3, f4, f5);
                }
                if (!hashSet.contains(class_2338Var.method_10095())) {
                    class_287VarMethod_60827.method_22918(matrix4fMethod_23761, fMethod_10263, f7, fMethod_10260).method_22915(f2, f3, f4, f5);
                    class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f6, f7, fMethod_10260).method_22915(f2, f3, f4, f5);
                } else if (b) {
                }
                if (!hashSet.contains(class_2338Var.method_10072())) {
                    class_287VarMethod_60827.method_22918(matrix4fMethod_23761, fMethod_10263, f7, f8).method_22915(f2, f3, f4, f5);
                    class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f6, f7, f8).method_22915(f2, f3, f4, f5);
                }
            }
            if (!hashSet.contains(class_2338Var.method_10067()) && !hashSet.contains(class_2338Var.method_10095())) {
                class_287VarMethod_60827.method_22918(matrix4fMethod_23761, fMethod_10263, fMethod_10264, fMethod_10260).method_22915(f2, f3, f4, f5);
                class_287VarMethod_60827.method_22918(matrix4fMethod_23761, fMethod_10263, f7, fMethod_10260).method_22915(f2, f3, f4, f5);
            }
            if (!hashSet.contains(class_2338Var.method_10078()) && !hashSet.contains(class_2338Var.method_10095())) {
                class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f6, fMethod_10264, fMethod_10260).method_22915(f2, f3, f4, f5);
                class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f6, f7, fMethod_10260).method_22915(f2, f3, f4, f5);
            }
            if (!hashSet.contains(class_2338Var.method_10078()) && !hashSet.contains(class_2338Var.method_10072())) {
                class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f6, fMethod_10264, f8).method_22915(f2, f3, f4, f5);
                class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f6, f7, f8).method_22915(f2, f3, f4, f5);
            }
            if (!hashSet.contains(class_2338Var.method_10067()) && !hashSet.contains(class_2338Var.method_10072())) {
                class_287VarMethod_60827.method_22918(matrix4fMethod_23761, fMethod_10263, fMethod_10264, f8).method_22915(f2, f3, f4, f5);
                class_287VarMethod_60827.method_22918(matrix4fMethod_23761, fMethod_10263, f7, f8).method_22915(f2, f3, f4, f5);
            }
            if (!hashSet.contains(class_2338Var.method_10067()) && hashSet.contains(class_2338Var.method_10095()) && !hashSet.contains(class_2338Var.method_10067().method_10095())) {
                class_287VarMethod_60827.method_22918(matrix4fMethod_23761, fMethod_10263, fMethod_10264, fMethod_10260).method_22915(f2, f3, f4, f5);
                class_287VarMethod_60827.method_22918(matrix4fMethod_23761, fMethod_10263, f7, fMethod_10260).method_22915(f2, f3, f4, f5);
            }
            if (!hashSet.contains(class_2338Var.method_10095()) && hashSet.contains(class_2338Var.method_10067()) && !hashSet.contains(class_2338Var.method_10095().method_10067())) {
                class_287VarMethod_60827.method_22918(matrix4fMethod_23761, fMethod_10263, fMethod_10264, fMethod_10260).method_22915(f2, f3, f4, f5);
                class_287VarMethod_60827.method_22918(matrix4fMethod_23761, fMethod_10263, f7, fMethod_10260).method_22915(f2, f3, f4, f5);
            }
            if (!hashSet.contains(class_2338Var.method_10078()) && hashSet.contains(class_2338Var.method_10095()) && !hashSet.contains(class_2338Var.method_10078().method_10095())) {
                class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f6, fMethod_10264, fMethod_10260).method_22915(f2, f3, f4, f5);
                class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f6, f7, fMethod_10260).method_22915(f2, f3, f4, f5);
            }
            if (!hashSet.contains(class_2338Var.method_10095()) && hashSet.contains(class_2338Var.method_10078()) && !hashSet.contains(class_2338Var.method_10095().method_10078())) {
                class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f6, fMethod_10264, fMethod_10260).method_22915(f2, f3, f4, f5);
                class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f6, f7, fMethod_10260).method_22915(f2, f3, f4, f5);
            }
            if (!hashSet.contains(class_2338Var.method_10078()) && hashSet.contains(class_2338Var.method_10072()) && !hashSet.contains(class_2338Var.method_10078().method_10072())) {
                class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f6, fMethod_10264, f8).method_22915(f2, f3, f4, f5);
                class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f6, f7, f8).method_22915(f2, f3, f4, f5);
            }
            if (!hashSet.contains(class_2338Var.method_10072()) && hashSet.contains(class_2338Var.method_10078()) && !hashSet.contains(class_2338Var.method_10072().method_10078())) {
                class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f6, fMethod_10264, f8).method_22915(f2, f3, f4, f5);
                class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f6, f7, f8).method_22915(f2, f3, f4, f5);
            }
            if (!hashSet.contains(class_2338Var.method_10067()) && hashSet.contains(class_2338Var.method_10072()) && !hashSet.contains(class_2338Var.method_10067().method_10072())) {
                class_287VarMethod_60827.method_22918(matrix4fMethod_23761, fMethod_10263, fMethod_10264, f8).method_22915(f2, f3, f4, f5);
                class_287VarMethod_60827.method_22918(matrix4fMethod_23761, fMethod_10263, f7, f8).method_22915(f2, f3, f4, f5);
            }
            if (!hashSet.contains(class_2338Var.method_10072())) {
                if (hashSet.contains(class_2338Var.method_10067())) {
                    if (!hashSet.contains(class_2338Var.method_10072().method_10067())) {
                        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, fMethod_10263, fMethod_10264, f8).method_22915(f2, f3, f4, f5);
                        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, fMethod_10263, f7, f8).method_22915(f2, f3, f4, f5);
                    }
                } else if (b) {
                }
            }
        }
        class_286.method_43433(class_287VarMethod_60827.method_60800());
        GL11.glPolygonOffset(0.0f, 0.0f);
        GL11.glDisable(10754);
        RenderSystem.lineWidth(1.0f);
        RenderSystem.disableBlend();
        class_4587Var.method_22909();
    }

    public static void b(class_4587 class_4587Var, Iterable<class_2338> iterable, int i) {
        float f2;
        float f3;
        float f4;
        class_4587Var.method_22903();
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.enableDepthTest();
        RenderSystem.depthMask(Bool.from(0));
        RenderSystem.disableCull();
        RenderSystem.setShader(class_10142.field_53876);
        class_289 class_289VarMethod_1348 = class_289.method_1348();
        Matrix4f matrix4fMethod_23761 = class_4587Var.method_23760().method_23761();
        class_243 class_243VarMethod_19326 = c.field_1773.method_19418().method_19326();
        int i2 = i >> 16;
        float f5 = (((i2 ^ (-1)) | 255) - (i2 ^ (-1))) / 255.0f;
        int i3 = i >> 8;
        float f6 = (((i3 ^ (-1)) | 255) - (i3 ^ (-1))) / 255.0f;
        float f7 = (((i ^ (-1)) | 255) - (i ^ (-1))) / 255.0f;
        int i4 = i >> 24;
        float f8 = (((i4 ^ (-1)) | 255) - (i4 ^ (-1))) / 255.0f;
        if (f8 == 0.0f) {
            f8 = 1.0f;
        }
        float f9 = f8 * 0.2f;
        HashSet<class_2338> hashSet = new HashSet();
        int iMin = Integer.MAX_VALUE;
        int iMin2 = Integer.MAX_VALUE;
        int iMin3 = Integer.MAX_VALUE;
        int iMax = Integer.MIN_VALUE;
        int iMax2 = Integer.MIN_VALUE;
        int iMax3 = Integer.MIN_VALUE;
        for (class_2338 class_2338Var : iterable) {
            hashSet.add(class_2338Var);
            iMin = Math.min(iMin, class_2338Var.method_10263());
            iMin2 = Math.min(iMin2, class_2338Var.method_10264());
            iMin3 = Math.min(iMin3, class_2338Var.method_10260());
            iMax = Math.max(iMax, class_2338Var.method_10263());
            iMax2 = Math.max(iMax2, class_2338Var.method_10264());
            iMax3 = Math.max(iMax3, class_2338Var.method_10260());
        }
        class_287 class_287VarMethod_60827 = class_289VarMethod_1348.method_60827(class_293.class_5596.field_27382, class_290.field_1576);
        for (class_2338 class_2338Var2 : hashSet) {
            float f10 = class_2338Var2.method_10263() != iMin ? 0.0f : 0.01f;
            float f11 = class_2338Var2.method_10264() != iMin2 ? 0.0f : 0.01f;
            float f12 = class_2338Var2.method_10260() != iMin3 ? 0.0f : 0.01f;
            if (class_2338Var2.method_10263() != iMax) {
                f3 = 0.0f;
            } else {
                f3 = 0.01f;
                if (b) {
                }
            }
            float f13 = f3;
            if (class_2338Var2.method_10264() != iMax2) {
                f4 = 0.0f;
            } else {
                f4 = 0.01f;
            }
            float f14 = f4;
            float f15 = class_2338Var2.method_10260() != iMax3 ? 0.0f : 0.01f;
            float fMethod_10263 = (class_2338Var2.method_10263() - ((float) class_243VarMethod_19326.field_1352)) + f10;
            float fMethod_10264 = (class_2338Var2.method_10264() - ((float) class_243VarMethod_19326.field_1351)) + f11;
            float fMethod_10260 = (class_2338Var2.method_10260() - ((float) class_243VarMethod_19326.field_1350)) + f12;
            float f16 = ((fMethod_10263 + 1.0f) - f10) - f13;
            float f17 = ((fMethod_10264 + 1.0f) - f11) - f14;
            float f18 = ((fMethod_10260 + 1.0f) - f12) - f15;
            if (!hashSet.contains(class_2338Var2.method_10074())) {
                class_287VarMethod_60827.method_22918(matrix4fMethod_23761, fMethod_10263, fMethod_10264, fMethod_10260).method_22915(f5, f6, f7, f9);
                class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f16, fMethod_10264, fMethod_10260).method_22915(f5, f6, f7, f9);
                class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f16, fMethod_10264, f18).method_22915(f5, f6, f7, f9);
                class_287VarMethod_60827.method_22918(matrix4fMethod_23761, fMethod_10263, fMethod_10264, f18).method_22915(f5, f6, f7, f9);
            }
            if (!hashSet.contains(class_2338Var2.method_10084())) {
                class_287VarMethod_60827.method_22918(matrix4fMethod_23761, fMethod_10263, f17, fMethod_10260).method_22915(f5, f6, f7, f9);
                class_287VarMethod_60827.method_22918(matrix4fMethod_23761, fMethod_10263, f17, f18).method_22915(f5, f6, f7, f9);
                class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f16, f17, f18).method_22915(f5, f6, f7, f9);
                class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f16, f17, fMethod_10260).method_22915(f5, f6, f7, f9);
            }
            if (!hashSet.contains(class_2338Var2.method_10095())) {
                class_287VarMethod_60827.method_22918(matrix4fMethod_23761, fMethod_10263, fMethod_10264, fMethod_10260).method_22915(f5, f6, f7, f9);
                class_287VarMethod_60827.method_22918(matrix4fMethod_23761, fMethod_10263, f17, fMethod_10260).method_22915(f5, f6, f7, f9);
                class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f16, f17, fMethod_10260).method_22915(f5, f6, f7, f9);
                class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f16, fMethod_10264, fMethod_10260).method_22915(f5, f6, f7, f9);
            }
            if (!hashSet.contains(class_2338Var2.method_10072())) {
                class_287VarMethod_60827.method_22918(matrix4fMethod_23761, fMethod_10263, fMethod_10264, f18).method_22915(f5, f6, f7, f9);
                class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f16, fMethod_10264, f18).method_22915(f5, f6, f7, f9);
                class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f16, f17, f18).method_22915(f5, f6, f7, f9);
                class_287VarMethod_60827.method_22918(matrix4fMethod_23761, fMethod_10263, f17, f18).method_22915(f5, f6, f7, f9);
            }
            if (!hashSet.contains(class_2338Var2.method_10067())) {
                class_287VarMethod_60827.method_22918(matrix4fMethod_23761, fMethod_10263, fMethod_10264, fMethod_10260).method_22915(f5, f6, f7, f9);
                class_287VarMethod_60827.method_22918(matrix4fMethod_23761, fMethod_10263, fMethod_10264, f18).method_22915(f5, f6, f7, f9);
                class_287VarMethod_60827.method_22918(matrix4fMethod_23761, fMethod_10263, f17, f18).method_22915(f5, f6, f7, f9);
                class_287VarMethod_60827.method_22918(matrix4fMethod_23761, fMethod_10263, f17, fMethod_10260).method_22915(f5, f6, f7, f9);
            }
            if (!hashSet.contains(class_2338Var2.method_10078())) {
                class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f16, fMethod_10264, fMethod_10260).method_22915(f5, f6, f7, f9);
                class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f16, f17, fMethod_10260).method_22915(f5, f6, f7, f9);
                class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f16, f17, f18).method_22915(f5, f6, f7, f9);
                class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f16, fMethod_10264, f18).method_22915(f5, f6, f7, f9);
            }
        }
        class_286.method_43433(class_287VarMethod_60827.method_60800());
        RenderSystem.enableCull();
        RenderSystem.depthMask(Bool.from(1));
        GL11.glEnable(10754);
        GL11.glPolygonOffset(-1.0f, -1.0f);
        RenderSystem.lineWidth(1.5f);
        class_287 class_287VarMethod_608272 = class_289VarMethod_1348.method_60827(class_293.class_5596.field_29344, class_290.field_1576);
        for (class_2338 class_2338Var3 : hashSet) {
            float f19 = class_2338Var3.method_10263() != iMin ? 0.0f : 0.01f;
            float f20 = class_2338Var3.method_10264() != iMin2 ? 0.0f : 0.01f;
            float f21 = class_2338Var3.method_10260() != iMin3 ? 0.0f : 0.01f;
            float f22 = class_2338Var3.method_10263() != iMax ? 0.0f : 0.01f;
            float f23 = class_2338Var3.method_10264() != iMax2 ? 0.0f : 0.01f;
            if (class_2338Var3.method_10260() != iMax3) {
                f2 = 0.0f;
            } else {
                f2 = 0.01f;
            }
            float fMethod_102632 = (class_2338Var3.method_10263() - ((float) class_243VarMethod_19326.field_1352)) + f19;
            float fMethod_102642 = (class_2338Var3.method_10264() - ((float) class_243VarMethod_19326.field_1351)) + f20;
            float fMethod_102602 = (class_2338Var3.method_10260() - ((float) class_243VarMethod_19326.field_1350)) + f21;
            float f24 = ((fMethod_102632 + 1.0f) - f19) - f22;
            float f25 = ((fMethod_102642 + 1.0f) - f20) - f23;
            float f26 = ((fMethod_102602 + 1.0f) - f21) - f2;
            if (!hashSet.contains(class_2338Var3.method_10074())) {
                if (!hashSet.contains(class_2338Var3.method_10067())) {
                    class_287VarMethod_608272.method_22918(matrix4fMethod_23761, fMethod_102632, fMethod_102642, fMethod_102602).method_22915(f5, f6, f7, f8);
                    class_287VarMethod_608272.method_22918(matrix4fMethod_23761, fMethod_102632, fMethod_102642, f26).method_22915(f5, f6, f7, f8);
                }
                if (!hashSet.contains(class_2338Var3.method_10078())) {
                    class_287VarMethod_608272.method_22918(matrix4fMethod_23761, f24, fMethod_102642, fMethod_102602).method_22915(f5, f6, f7, f8);
                    class_287VarMethod_608272.method_22918(matrix4fMethod_23761, f24, fMethod_102642, f26).method_22915(f5, f6, f7, f8);
                }
                if (!hashSet.contains(class_2338Var3.method_10095())) {
                    class_287VarMethod_608272.method_22918(matrix4fMethod_23761, fMethod_102632, fMethod_102642, fMethod_102602).method_22915(f5, f6, f7, f8);
                    class_287VarMethod_608272.method_22918(matrix4fMethod_23761, f24, fMethod_102642, fMethod_102602).method_22915(f5, f6, f7, f8);
                }
                if (!hashSet.contains(class_2338Var3.method_10072())) {
                    class_287VarMethod_608272.method_22918(matrix4fMethod_23761, fMethod_102632, fMethod_102642, f26).method_22915(f5, f6, f7, f8);
                    class_287VarMethod_608272.method_22918(matrix4fMethod_23761, f24, fMethod_102642, f26).method_22915(f5, f6, f7, f8);
                }
            }
            if (!hashSet.contains(class_2338Var3.method_10084())) {
                if (!hashSet.contains(class_2338Var3.method_10067())) {
                    class_287VarMethod_608272.method_22918(matrix4fMethod_23761, fMethod_102632, f25, fMethod_102602).method_22915(f5, f6, f7, f8);
                    class_287VarMethod_608272.method_22918(matrix4fMethod_23761, fMethod_102632, f25, f26).method_22915(f5, f6, f7, f8);
                }
                if (!hashSet.contains(class_2338Var3.method_10078())) {
                    class_287VarMethod_608272.method_22918(matrix4fMethod_23761, f24, f25, fMethod_102602).method_22915(f5, f6, f7, f8);
                    class_287VarMethod_608272.method_22918(matrix4fMethod_23761, f24, f25, f26).method_22915(f5, f6, f7, f8);
                }
                if (!hashSet.contains(class_2338Var3.method_10095())) {
                    class_287VarMethod_608272.method_22918(matrix4fMethod_23761, fMethod_102632, f25, fMethod_102602).method_22915(f5, f6, f7, f8);
                    class_287VarMethod_608272.method_22918(matrix4fMethod_23761, f24, f25, fMethod_102602).method_22915(f5, f6, f7, f8);
                }
                if (!hashSet.contains(class_2338Var3.method_10072())) {
                    class_287VarMethod_608272.method_22918(matrix4fMethod_23761, fMethod_102632, f25, f26).method_22915(f5, f6, f7, f8);
                    class_287VarMethod_608272.method_22918(matrix4fMethod_23761, f24, f25, f26).method_22915(f5, f6, f7, f8);
                }
            }
            if (!hashSet.contains(class_2338Var3.method_10067()) && !hashSet.contains(class_2338Var3.method_10095())) {
                class_287VarMethod_608272.method_22918(matrix4fMethod_23761, fMethod_102632, fMethod_102642, fMethod_102602).method_22915(f5, f6, f7, f8);
                class_287VarMethod_608272.method_22918(matrix4fMethod_23761, fMethod_102632, f25, fMethod_102602).method_22915(f5, f6, f7, f8);
            }
            if (!hashSet.contains(class_2338Var3.method_10078()) && !hashSet.contains(class_2338Var3.method_10095())) {
                class_287VarMethod_608272.method_22918(matrix4fMethod_23761, f24, fMethod_102642, fMethod_102602).method_22915(f5, f6, f7, f8);
                class_287VarMethod_608272.method_22918(matrix4fMethod_23761, f24, f25, fMethod_102602).method_22915(f5, f6, f7, f8);
            }
            if (!hashSet.contains(class_2338Var3.method_10078()) && !hashSet.contains(class_2338Var3.method_10072())) {
                class_287VarMethod_608272.method_22918(matrix4fMethod_23761, f24, fMethod_102642, f26).method_22915(f5, f6, f7, f8);
                class_287VarMethod_608272.method_22918(matrix4fMethod_23761, f24, f25, f26).method_22915(f5, f6, f7, f8);
            }
            if (!hashSet.contains(class_2338Var3.method_10067()) && !hashSet.contains(class_2338Var3.method_10072())) {
                class_287VarMethod_608272.method_22918(matrix4fMethod_23761, fMethod_102632, fMethod_102642, f26).method_22915(f5, f6, f7, f8);
                class_287VarMethod_608272.method_22918(matrix4fMethod_23761, fMethod_102632, f25, f26).method_22915(f5, f6, f7, f8);
            }
            if (!hashSet.contains(class_2338Var3.method_10067()) && hashSet.contains(class_2338Var3.method_10095()) && !hashSet.contains(class_2338Var3.method_10067().method_10095())) {
                class_287VarMethod_608272.method_22918(matrix4fMethod_23761, fMethod_102632, fMethod_102642, fMethod_102602).method_22915(f5, f6, f7, f8);
                class_287VarMethod_608272.method_22918(matrix4fMethod_23761, fMethod_102632, f25, fMethod_102602).method_22915(f5, f6, f7, f8);
            }
            if (!hashSet.contains(class_2338Var3.method_10095()) && hashSet.contains(class_2338Var3.method_10067()) && !hashSet.contains(class_2338Var3.method_10095().method_10067())) {
                class_287VarMethod_608272.method_22918(matrix4fMethod_23761, fMethod_102632, fMethod_102642, fMethod_102602).method_22915(f5, f6, f7, f8);
                class_287VarMethod_608272.method_22918(matrix4fMethod_23761, fMethod_102632, f25, fMethod_102602).method_22915(f5, f6, f7, f8);
            }
            if (!hashSet.contains(class_2338Var3.method_10078())) {
                if (hashSet.contains(class_2338Var3.method_10095())) {
                    if (!hashSet.contains(class_2338Var3.method_10078().method_10095())) {
                        class_287VarMethod_608272.method_22918(matrix4fMethod_23761, f24, fMethod_102642, fMethod_102602).method_22915(f5, f6, f7, f8);
                        class_287VarMethod_608272.method_22918(matrix4fMethod_23761, f24, f25, fMethod_102602).method_22915(f5, f6, f7, f8);
                    }
                } else if (b) {
                }
            }
            if (!hashSet.contains(class_2338Var3.method_10095())) {
                if (hashSet.contains(class_2338Var3.method_10078())) {
                    if (!hashSet.contains(class_2338Var3.method_10095().method_10078())) {
                        class_287VarMethod_608272.method_22918(matrix4fMethod_23761, f24, fMethod_102642, fMethod_102602).method_22915(f5, f6, f7, f8);
                        class_287VarMethod_608272.method_22918(matrix4fMethod_23761, f24, f25, fMethod_102602).method_22915(f5, f6, f7, f8);
                    }
                } else if (b) {
                }
            }
            if (!hashSet.contains(class_2338Var3.method_10078()) && hashSet.contains(class_2338Var3.method_10072()) && !hashSet.contains(class_2338Var3.method_10078().method_10072())) {
                class_287VarMethod_608272.method_22918(matrix4fMethod_23761, f24, fMethod_102642, f26).method_22915(f5, f6, f7, f8);
                class_287VarMethod_608272.method_22918(matrix4fMethod_23761, f24, f25, f26).method_22915(f5, f6, f7, f8);
            }
            if (!hashSet.contains(class_2338Var3.method_10072()) && hashSet.contains(class_2338Var3.method_10078()) && !hashSet.contains(class_2338Var3.method_10072().method_10078())) {
                class_287VarMethod_608272.method_22918(matrix4fMethod_23761, f24, fMethod_102642, f26).method_22915(f5, f6, f7, f8);
                class_287VarMethod_608272.method_22918(matrix4fMethod_23761, f24, f25, f26).method_22915(f5, f6, f7, f8);
            }
            if (!hashSet.contains(class_2338Var3.method_10067())) {
                if (!hashSet.contains(class_2338Var3.method_10072())) {
                } else if (!hashSet.contains(class_2338Var3.method_10067().method_10072())) {
                    class_287VarMethod_608272.method_22918(matrix4fMethod_23761, fMethod_102632, fMethod_102642, f26).method_22915(f5, f6, f7, f8);
                    class_287VarMethod_608272.method_22918(matrix4fMethod_23761, fMethod_102632, f25, f26).method_22915(f5, f6, f7, f8);
                }
            }
            if (!hashSet.contains(class_2338Var3.method_10072()) && hashSet.contains(class_2338Var3.method_10067()) && !hashSet.contains(class_2338Var3.method_10072().method_10067())) {
                class_287VarMethod_608272.method_22918(matrix4fMethod_23761, fMethod_102632, fMethod_102642, f26).method_22915(f5, f6, f7, f8);
                class_287VarMethod_608272.method_22918(matrix4fMethod_23761, fMethod_102632, f25, f26).method_22915(f5, f6, f7, f8);
            }
        }
        class_286.method_43433(class_287VarMethod_608272.method_60800());
        GL11.glPolygonOffset(0.0f, 0.0f);
        GL11.glDisable(10754);
        RenderSystem.lineWidth(1.0f);
        RenderSystem.disableBlend();
        class_4587Var.method_22909();
    }

    @Generated
    private WorldRenderUtils() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    public static String b(String str, String str2, int i, int i2, int i3, int i4) {
        return null;
    }
}
