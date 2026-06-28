package pulse.entity;

import java.util.Iterator;
import lombok.Generated;
import meteordevelopment.orbit.EventPriority;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_243;

public final class EntityUtils {
    public static int a;
    public static boolean b;

    public static class_243 a(class_1297 class_1297Var, float f) {
        class_243 class_243VarA = a(class_1297Var);
        return class_243VarA.method_1019(class_1297Var.method_19538().method_1020(class_243VarA).method_1021(f));
    }

    public static class_243 a(class_1297 class_1297Var) {
        return new class_243(class_1297Var.field_6014, class_1297Var.field_6036, class_1297Var.field_5969);
    }

    public static class_243 b(class_1297 class_1297Var, float f) {
        return a(class_1297Var, f);
    }

    public static boolean a(class_1309 class_1309Var) {
        if (!(class_1309Var instanceof class_1657)) {
            return Bool.from(0);
        }
        class_1657 class_1657Var = (class_1657) class_1309Var;
        if (!class_1657Var.method_5767()) {
            return Bool.from(0);
        }
        Iterator it = class_1657Var.method_5661().iterator();
        while (it.hasNext()) {
            if (!((class_1799) it.next()).method_7960()) {
                return Bool.from(0);
            }
        }
        return Bool.from(1);
    }

    @Generated
    private EntityUtils() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    public static String a(String str, String str2, int i, int i2, int i3, int i4) {
        return null;
    }
}
