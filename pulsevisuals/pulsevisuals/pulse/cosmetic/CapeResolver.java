package pulse.cosmetic;

import net.minecraft.class_1304;
import net.minecraft.class_1664;
import net.minecraft.class_1802;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_742;
import ru.pulse.Pulse;

public final class CapeResolver {
    private CapeResolver() {
    }

    public static class_2960 a(class_742 class_742Var) {
        Integer numResolveCapeId = resolveCapeId(class_742Var);
        if (numResolveCapeId == null) {
            return null;
        }
        return CapeTextureCache.getInstance().getCapeTexture(numResolveCapeId.intValue());
    }

    public static boolean b(class_742 class_742Var) {
        return (class_742Var == null || a(class_742Var) == null || class_742Var.method_5767() || !class_742Var.method_7348(class_1664.field_7559) || class_742Var.method_6118(class_1304.field_6174).method_7909() == class_1802.field_8833) ? false : true;
    }

    private static Integer resolveCapeId(class_742 class_742Var) {
        if (class_742Var == null) {
            return null;
        }
        class_310 class_310VarMethod_1551 = class_310.method_1551();
        if (class_310VarMethod_1551.field_1724 == null || class_310VarMethod_1551.field_1724.method_5628() != class_742Var.method_5628()) {
            return PlayerListCache.c().b(class_742Var.method_7334() == null ? null : class_742Var.method_7334().getName());
        }
        UserInfo userInfo = Pulse.getUserInfo();
        if (userInfo == null) {
            return null;
        }
        return userInfo.b();
    }
}
