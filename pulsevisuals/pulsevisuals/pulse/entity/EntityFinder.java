package pulse.entity;

import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Predicate;
import lombok.Generated;
import net.minecraft.class_1297;
import net.minecraft.class_1308;
import net.minecraft.class_1429;
import net.minecraft.class_1542;
import net.minecraft.class_1646;
import net.minecraft.class_1657;
import net.minecraft.class_746;
import pulse.client.MinecraftContext;

public final class EntityFinder implements MinecraftContext {
    public static int a;
    public static boolean b;

    public static CopyOnWriteArrayList<class_1297> a(Predicate<class_1297> predicate, EntityTargetType... entityTargetTypeArr) {
        CopyOnWriteArrayList<class_1297> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        if (c.field_1687 == null) {
            return copyOnWriteArrayList;
        }
        for (class_1297 class_1297Var : c.field_1687.method_18112()) {
            if (predicate.test(class_1297Var) && !(class_1297Var instanceof class_746)) {
                if ((class_1297Var instanceof class_1657) && Arrays.stream(entityTargetTypeArr).anyMatch(entityTargetType -> {
                    return Bool.from(entityTargetType != EntityTargetType.PLAYER ? 0 : 1);
                })) {
                    copyOnWriteArrayList.add(class_1297Var);
                }
                if ((class_1297Var instanceof class_1646) && Arrays.stream(entityTargetTypeArr).anyMatch(entityTargetType2 -> {
                    return Bool.from(entityTargetType2 != EntityTargetType.VILLAGERS ? 0 : 1);
                })) {
                    copyOnWriteArrayList.add(class_1297Var);
                }
                if ((class_1297Var instanceof class_1429) && Arrays.stream(entityTargetTypeArr).anyMatch(entityTargetType3 -> {
                    return Bool.from(entityTargetType3 != EntityTargetType.ANIMAL ? 0 : 1);
                })) {
                    copyOnWriteArrayList.add(class_1297Var);
                }
                if ((class_1297Var instanceof class_1308) && Arrays.stream(entityTargetTypeArr).anyMatch(entityTargetType4 -> {
                    return Bool.from(entityTargetType4 != EntityTargetType.MOBS ? 0 : 1);
                })) {
                    copyOnWriteArrayList.add(class_1297Var);
                }
                if ((class_1297Var instanceof class_1542) && Arrays.stream(entityTargetTypeArr).anyMatch(entityTargetType5 -> {
                    return Bool.from(entityTargetType5 != EntityTargetType.ITEMS ? 0 : 1);
                })) {
                    copyOnWriteArrayList.add(class_1297Var);
                }
                if (Arrays.stream(entityTargetTypeArr).anyMatch(entityTargetType6 -> {
                    int i;
                    if (entityTargetType6 != EntityTargetType.ENTITY) {
                        i = 0;
                    } else {
                        i = 1;
                    }
                    return Bool.from(i);
                })) {
                    copyOnWriteArrayList.add(class_1297Var);
                }
            }
        }
        return copyOnWriteArrayList;
    }

    public static boolean a(class_1297 class_1297Var) {
        if (c.field_1687 == null) {
            return Bool.from(0);
        }
        Iterator it = c.field_1687.method_18112().iterator();
        while (it.hasNext()) {
            if (((class_1297) it.next()) == class_1297Var) {
                return Bool.from(1);
            }
        }
        return Bool.from(0);
    }

    @Generated
    private EntityFinder() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    public static String b(String str, String str2, int i, int i2, int i3, int i4) {
        return null;
    }
}
