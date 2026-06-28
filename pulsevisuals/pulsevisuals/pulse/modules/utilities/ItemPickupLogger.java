package pulse.modules.utilities;

import java.util.Iterator;
import lombok.Generated;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_1542;
import net.minecraft.class_1799;
import net.minecraft.class_2561;
import net.minecraft.class_2775;
import net.minecraft.class_5250;
import pulse.events.PacketEvent;
import pulse.module.ClientModule;
import pulse.module.ModuleCategory;
import pulse.module.ModuleInfo;
import pulse.settings.BooleanSetting;

@ModuleInfo(a = "Item Pickup Logger", b = "Логирует поднятые предметы в чат", c = ModuleCategory.UTILITIES)
public class ItemPickupLogger extends ClientModule {
    private final BooleanSetting e = new BooleanSetting(c("盎捨盗挚盖捨狌换盒捫盜挔狌捩皬捣盘捪盙挔皧", "`ꟳꓺꁡꤐ絺蹙⑿譸㑺}\ua7e2꒠ꁽ꤀紹蹃⑷謧㑻=ꟳ꒡ꁸ꤉絿蹞⑳謲㑤=\ua7cf꒡ꁴ꤈絆蹃⑹謼㑢bꟊ꒺ꁶ꤂絳蹘\u2457謸㑳g\ua7ea꒰", 299004062, 2118768692, 256674515, 1664292), Bool.from(0));
    public static int a;
    public static boolean b;

    @EventHandler
    public void a(PacketEvent packetEvent) {
        if (packetEvent.e() != PacketEvent.MessageDirection.RECIEVE || c.field_1724 == null || c.field_1687 == null || !(packetEvent.d() instanceof class_2775)) {
            return;
        }
        class_2775 class_2775VarD = packetEvent.d();
        if (class_2775VarD.method_11912() != c.field_1724.method_5628()) {
            return;
        }
        class_1542 class_1542VarMethod_8469 = c.field_1687.method_8469(class_2775VarD.method_11915());
        if (class_1542VarMethod_8469 instanceof class_1542) {
            class_1799 class_1799VarMethod_6983 = class_1542VarMethod_8469.method_6983();
            if (class_1799VarMethod_6983.method_7960()) {
                return;
            }
            boolean zA = a(class_1799VarMethod_6983);
            if (!this.e.k().booleanValue() || zA) {
                class_2561 class_2561VarMethod_7964 = class_1799VarMethod_6983.method_7964();
                int iMethod_7947 = class_1799VarMethod_6983.method_7947();
                class_5250 class_5250VarMethod_10852 = !zA ? class_2561.method_43470("§7Поднят: ").method_10852(class_2561VarMethod_7964) : class_2561.method_43470("§7Поднят донат предмет: ").method_10852(class_2561VarMethod_7964);
                if (iMethod_7947 > 1) {
                    class_5250VarMethod_10852.method_10852(class_2561.method_43470(" §7x" + iMethod_7947));
                }
                ChatMessages.b((class_2561) class_5250VarMethod_10852);
            }
        }
    }

    private boolean a(class_1799 class_1799Var) {
        class_5250 class_5250VarMethod_7964 = class_1799Var.method_7964();
        if (class_5250VarMethod_7964.getString().contains("★")) {
            return Bool.from(1);
        }
        if (class_5250VarMethod_7964 instanceof class_5250) {
            class_5250 class_5250Var = class_5250VarMethod_7964;
            if (class_5250Var.method_10866().method_10987()) {
                return Bool.from(1);
            }
            if (b) {
            }
            Iterator it = class_5250Var.method_10855().iterator();
            while (it.hasNext()) {
                if (((class_2561) it.next()).method_10866().method_10987()) {
                    return Bool.from(1);
                }
            }
        }
        return Bool.from(0);
    }

    @Generated
    public BooleanSetting n() {
        return this.e;
    }

    public static String c(String str, String str2, int i, int i2, int i3, int i4) {
        return null;
    }
}
