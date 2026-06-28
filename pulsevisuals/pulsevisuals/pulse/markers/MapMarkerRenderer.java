package pulse.markers;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import meteordevelopment.orbit.EventHandler;
import meteordevelopment.orbit.EventPriority;
import net.minecraft.class_243;
import net.minecraft.class_2960;
import net.minecraft.class_4587;
import net.minecraft.class_7833;
import pulse.render.icons.IconTextureRegistry;
import pulse.client.MinecraftContext;
import ru.pulse.Pulse;

@HudServiceInfo
public class MapMarkerRenderer extends HudService implements MinecraftContext {
    private static final float e = 22.0f;
    private static final float f = 6.0f;
    private static final float g = 3.0f;
    private static final float h = 16.0f;
    private static final float i = 5.0f;
    private static final float j = 10.0f;
    private static final float k = 2.5f;
    private static final float l = -7.0f;
    private static final float m = 8.0f;
    private static final float n = 0.0f;
    private static final float o = 64.0f;
    private static final float p = 5.0f;
    public static int a;
    public static boolean b;

    private static float a(float f2) {
        return Math.round(f2 * 2.0f) / 2.0f;
    }

    @EventHandler(priority = EventPriority.LOW)
    public void a(HudRenderPreEvent hudRenderPreEvent) {
        if (c.field_1724 == null || c.field_1687 == null || MarkerManager.d()) {
            return;
        }
        ScreenScale.a(2.0d);
        Renderer2D render = Pulse.getInstance().getRender();
        class_4587 class_4587VarA = hudRenderPreEvent.a();
        ArrayList arrayList = new ArrayList(MarkerManager.a());
        arrayList.sort(Comparator.comparingDouble(this::a).reversed());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            a(class_4587VarA, render, (MapMarker) it.next());
        }
        ScreenScale.a();
    }

    private double a(MapMarker mapMarker) {
        return c.field_1724.method_19538().method_1022(new class_243(((double) mapMarker.b()) + 0.5d, ((double) mapMarker.c()) + 1.5d, ((double) mapMarker.d()) + 0.5d));
    }

    private boolean a(MapMarker mapMarker, MapMarkerModule mapMarkerModule) {
        int iH = mapMarkerModule.h();
        String strI = mapMarkerModule.i();
        String lowerCase = c.method_1558() != null ? c.method_1558().field_3761.toLowerCase() : "";
        if (lowerCase.contains("᭰\uda69ᭂ\ude60᭱ﻤ쇇\udad8ᯁ\udaeaῈ\udaca᭒\udaf6쇑\udad8ᯁ\udaeaῈ\udad9ᬉo᭰\uda69ᭂ\ude60᭢ﻦᬎl᭰\uda69ᭂ\ude60᭰\udaf7")) {
            if (mapMarker.l() != iH) {
                return Bool.from(0);
            }
            if (mapMarker.m() != null && strI != null && !mapMarker.m().equals(strI)) {
                return Bool.from(0);
            }
        } else if (!lowerCase.contains("᭰\udee2ᭂ\udaeb᭰\ude79않\ude53ᯁ\ude61Ὲ\ude41᭒\ude7d앏\ude53ᯁ\ude61Ὲ\ude41㽊\udadf앖\ude53ᯁ\ude61Ὲ\ude41᭒\udac3앆") && mapMarker.l() != iH) {
            return Bool.from(0);
        }
        return Bool.from(1);
    }

    private void a(class_4587 class_4587Var, Renderer2D renderer2D, MapMarker mapMarker) {
        if (mapMarker.j()) {
            MapMarkerModule mapMarkerModule = HudServiceRegistry.MAP_MARKER_MODULE;
            if (!mapMarkerModule.k() || !a(mapMarker, mapMarkerModule)) {
                return;
            }
        }
        class_243 class_243Var = new class_243(((double) mapMarker.b()) + 0.5d, ((double) mapMarker.c()) + 1.5d, ((double) mapMarker.d()) + 0.5d);
        class_243 class_243VarA = WorldToScreen.a(class_243Var);
        if (class_243VarA == null || !WorldToScreen.b(class_243VarA)) {
            return;
        }
        float fA = a((float) class_243VarA.field_1352);
        float fA2 = a((float) class_243VarA.field_1351);
        String strA = a(c.field_1724.method_19538().method_1022(class_243Var));
        FontRenderer fontRenderer = FontManager.b[12];
        FontRenderer fontRenderer2 = FontManager.b[10];
        String strA2 = mapMarker.a();
        if (mapMarker.j() && mapMarker.r()) {
            long jP = mapMarker.p();
            if (jP > 0) {
                int i2 = (int) (jP / 1000);
                int i3 = i2 / 60;
                int i4 = i2 % 60;
                strA2 = i3 <= 0 ? strA2 + "젹꿾젫諪졅諚젛誱젹誹젋蹓젹껲" + i4 + "젹俾젫櫪졅櫚젛檱젹湞젹件젋湁젹俾젫櫪졂櫚젛仵젹湞젋湃젫櫪\ued3b櫈\ued0f櫚젛檴젫櫪\ued0f" : strA2 + "젹̡젫☵졅★젛♮젹☱젫ȭ첵☖졆" + i3 + "젹\uf3de젫훊졅훺젛횑젹훍젫훊졍훪\uec01훨\ued0f훺젛횓져\uf3ea젹훍젫훊졍훚첬훨\ued0f훺젛횔젫훊졀" + i4 + "젹腀젫ꑔ졅ꑤ젛ꐏ젹ꐂ져聏젫ꑔ\uec04ꑶ\ued0fꑤ젛ꐍ젫ꑔ\uec04ꑶ졍ꑤ젛ꃎ젋ꃺ젹腀젫ꑔ졅ꑤ젛腀";
            }
        }
        float fMax = Math.max(o, 21.5f + Math.max(fontRenderer.a(strA2), fontRenderer2.a(strA)) + 5.0f);
        float fA3 = a(fA - (fMax / 2.0f));
        float fA4 = a(fA2 - 11.0f);
        a(class_4587Var, renderer2D, fA3, fA4, fMax);
        float fA5 = a(fA3 + g);
        a(class_4587Var, renderer2D, fA5, a(fA4 + g), mapMarker);
        float fA6 = a(fA5 + h + k);
        float fB = fontRenderer.b(strA2);
        float fA7 = a(fA4 + ((e - (((fB + l) + fontRenderer2.b(strA)) - 4.0f)) / 2.0f) + 1.0f);
        float fA8 = a(fA7 + fB + l);
        fontRenderer.a(strA2, fA6, fA7, Theme.a, class_4587Var);
        fontRenderer2.a(strA, fA6, fA8, Theme.a, class_4587Var);
        a(class_4587Var, renderer2D, fA, fA4 + e);
    }

    private void a(class_4587 class_4587Var, Renderer2D renderer2D, float f2, float f3, float f4) {
        Color colorA = Theme.a(Theme.m, EventPriority.HIGHEST);
        Color colorA2 = Theme.a(Theme.n, EventPriority.HIGHEST);
        renderer2D.a(f2 - 0.5f, f3 - 0.5f, f4 + 1.0f, 23.0f, f, colorA, colorA, colorA2, colorA2, class_4587Var);
        Color colorA3 = Theme.a(Theme.e, 230);
        Color colorA4 = Theme.a(Theme.f, 230);
        renderer2D.a(f2, f3, f4, e, f, colorA3, colorA3, colorA4, colorA4, class_4587Var);
    }

    private void a(class_4587 class_4587Var, Renderer2D renderer2D, float f2, float f3, MapMarker mapMarker) {
        Color colorE = mapMarker.e();
        Color colorC = Theme.c(colorE, 150);
        Color colorB = Theme.b(colorE, 50);
        Color colorA = Theme.a(colorB, 50);
        Color colorA2 = Theme.a(colorB, 10);
        renderer2D.a(f2 - 0.5f, f3 - 0.5f, 17.0f, 17.0f, 5.0f, colorA, colorA, colorA2, colorA2, class_4587Var);
        renderer2D.a(f2, f3, h, h, 5.0f, colorE, colorE, colorC, colorC, class_4587Var);
        FontManager.e[18].a(mapMarker.f().b(), f2 + g + 0.5f, f3 + g + 0.5f, Theme.aa, class_4587Var);
    }

    private void a(class_4587 class_4587Var, Renderer2D renderer2D, float f2, float f3) {
        IconTextureRegistry.TextureInfo info = IconTextureRegistry.getInfo("ꅚ\ue808ꅨ\uecefꅨ\uecff䥗\ue87fꄭ\ue84dꗊ\ue87e蕩oꅚ\ue808ꅨ\uecefꅨ\uece9䥺\ue87fꄭ\ue84dꗊ\ue84dꗍ");
        if (info != null) {
            class_2960 class_2960VarA = info.a();
            RenderSystem.setShaderTexture(0, class_2960VarA);
            float fB = info.b() / 2.0f;
            float fC = info.c() / 2.0f;
            float f4 = f3 + (fB / 2.0f);
            class_4587Var.method_22903();
            class_4587Var.method_46416(f2, f4, n);
            class_4587Var.method_22907(class_7833.field_40718.rotationDegrees(90.0f));
            class_4587Var.method_46416(-f2, -f4, n);
            renderer2D.a(class_2960VarA, (f2 - (fB / 2.0f)) - 0.5f, f4 - (fC / 2.0f), fB, fC, Theme.aa, class_4587Var);
            class_4587Var.method_22909();
        }
    }

    private String a(double d) {
        if (d < 1.0d) {
            return "灅钀灷逳灄铝灅놐灗钄瀼钔瓃钦灣钔瓐钦呄钦啳钴灧铟灷造灅钀灇铔灄铝灅놐灗钄啇钧呶钦灣钔瓁钧瀼钦啳钴灧铜灗钄瓅钦灣钤瀷钔瓋";
        }
        return d >= 2.0d ? d >= 5.0d ? String.format("夞窰瓒窱呸窱呇叾灅縧灷縫灷縦夛窰瓒窰呻窂瓉窰灣窲瀷窂瓎窰瓒窂瓎窢灧徲灅窖灷縴灄庪灅縧灅庎灷績灅窖灇竂灷縼", Double.valueOf(d)) : String.format("夞Ⱄ灣Ⱖ瓅Ⱅ啇՚灅ⰲ灅ⰿ灗ⰶ啇Պ灅ⰲ灷⢄灗\u082e瓉Ⱄ灣Ⱆ瀷Ⱖ瓎Ⱄ灣Ⱖ瓔Ⱖ瓓Ⱄ灣Ⱖ瓁Ⱅ呟Ⱄ灣Ⱖ瓕Ⰶ灧Ɐ", Double.valueOf(d)) : "灅㦉灷㴺灅ᶮ灅㧙灷㴹灅ᶮ灅㦉灇㧝灄㧔灅㧙灷㴩灄ᶒ灅㦉灷㴫灄㧖灅㧙灷㴨灅㦀";
    }

    public static String b(String str, String str2, int i2, int i3, int i4, int i5) {
        return null;
    }
}
