package pulse.media.chat;

import java.awt.Color;
import lombok.Generated;
import meteordevelopment.orbit.EventPriority;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import net.minecraft.class_5250;
import net.minecraft.class_5251;
import pulse.client.MinecraftContext;
import pulse.module.ModuleRegistry;
import ru.pulse.Pulse;

final class ChatMessages implements MinecraftContext {
    private static final String e = "[pulse] ";
    public static int a;
    public static boolean b;

    public static void a(class_2561 class_2561Var) {
        if (c.field_1724 != null) {
            c.field_1724.method_7353(class_2561Var, Bool.from(0));
        }
    }

    public static void a(String str) {
        if (c.field_1724 != null) {
            c.field_1724.field_3944.method_45730(str);
        }
    }

    public static void a(Object obj) {
        if (obj == null) {
            obj = b("巈赒巊赋", "`ꟳꓺꁡꤐ絺蹙⑿譸㑢f\ua7ef꒹ꁢꥊ絕蹂⑻謣㑂f\ua7ef꒹ꁢ", -1842945287, -1146956592, 316695413, 4534904);
        }
        if (c.field_1724 == null) {
            Pulse.getLOGGER().info("(CHAT) " + String.valueOf(obj));
        } else {
            c.field_1705.method_1743().method_1812(b("[Pulse] ").method_10852(class_2561.method_43470("» ").method_10862(class_2583.field_24360.method_27703(class_5251.method_27717(16777215)))).method_10852(class_2561.method_43470(("§7" + String.valueOf(obj)).replace("&", "§"))));
        }
    }

    public static void b(class_2561 class_2561Var) {
        if (c.field_1724 != null) {
            c.field_1705.method_1743().method_1812(b("[Pulse] ").method_10852(class_2561.method_43470("» ").method_10862(class_2583.field_24360.method_27703(class_5251.method_27717(16777215)))).method_10852(class_2561Var));
        }
    }

    public static class_5250 b(String str) {
        class_5250 class_5250VarMethod_43470 = class_2561.method_43470("");
        Color color = new Color(a());
        Color colorA = a(color);
        int length = str.length();
        for (int i = 0; i < length; i++) {
            class_5250VarMethod_43470.method_10852(class_2561.method_43470(String.valueOf(str.charAt(i))).method_10862(class_2583.field_24360.method_27703(class_5251.method_27717(ColorUtils.a(color, colorA, length <= 1 ? 0.0f : i / ((length & (-2)) - ((length ^ (-1)) & 1))).getRGB()))));
        }
        return class_5250VarMethod_43470;
    }

    private static int a() {
        return ModuleRegistry.CLIENT_COLOR.o();
    }

    private static Color a(Color color) {
        float[] fArrRGBtoHSB = Color.RGBtoHSB(color.getRed(), color.getGreen(), color.getBlue(), (float[]) null);
        return new Color(Color.HSBtoRGB(fArrRGBtoHSB[0], Math.max(0.0f, fArrRGBtoHSB[1] - 0.3f), Math.min(1.0f, fArrRGBtoHSB[2] + 0.2f)));
    }

    @Generated
    private ChatMessages() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    public static String b(String str, String str2, int i, int i2, int i3, int i4) {
        return null;
    }
}
