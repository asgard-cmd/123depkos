package pulse.inventory;

import java.lang.reflect.Field;
import java.util.Map;
import meteordevelopment.orbit.EventPriority;
import net.minecraft.class_1792;
import net.minecraft.class_1796;
import net.minecraft.class_7923;

public class CooldownInfo {
    private static Field d;
    private static Field e;
    private static Field f;
    private static Field g;
    public static final ItemCooldownSnapshot a = new ItemCooldownSnapshot(0, 0, 0);
    public static int b;
    public static boolean c;

    public static class ItemCooldownSnapshot {
        public final int a;
        public final int b;
        public final int c;
        public static int d;
        public static boolean e;

        public ItemCooldownSnapshot(int i, int i2, int i3) {
            this.a = i;
            this.b = i2;
            this.c = i3;
        }

        public boolean a() {
            return Bool.from(this.c <= this.a ? 0 : 1);
        }

        public float b() {
            float f;
            if (a()) {
                f = ((this.c + (this.a ^ (-1))) + 1) / 20.0f;
            } else {
                f = 0.0f;
            }
            return f;
        }

        public float c() {
            if (this.c <= this.a) {
                return 0.0f;
            }
            int i = this.a;
            int i2 = this.c;
            return ((2 * (i2 & (i ^ (-1)))) - (i2 ^ i)) / ((this.c + (this.b ^ (-1))) + 1);
        }

        public static String a(String str, String str2, int i, int i2, int i3, int i4) {
            return null;
        }
    }

    private static Field a(Class<?> cls, String... strArr) {
        for (String str : strArr) {
            try {
                Field declaredField = cls.getDeclaredField(str);
                declaredField.setAccessible(Bool.from(1));
                return declaredField;
            } catch (NoSuchFieldException e2) {
            }
        }
        return null;
    }

    private static Class<?> a() {
        try {

            return Class.forName("net.minecraft.entity.player.ItemCooldownManager$Entry");
        } catch (ClassNotFoundException e2) {
            try {

                return Class.forName("net.minecraft.class_1796$class_1797");
            } catch (ClassNotFoundException e3) {
                return null;
            }
        }
    }

    public static ItemCooldownSnapshot a(class_1796 class_1796Var, class_1792 class_1792Var) {
        if (d == null || e == null || f == null || g == null) {
            return a;
        }
        try {
            int i = d.getInt(class_1796Var);
            Map map = (Map) e.get(class_1796Var);
            Object obj = map.get(class_7923.field_41178.method_10221(class_1792Var));
            if (obj == null) {
                obj = map.get(class_1792Var);
            }
            return obj == null ? a : new ItemCooldownSnapshot(i, f.getInt(obj), g.getInt(obj));
        } catch (Exception e2) {
            return a;
        }
    }

    public static String a(String str, String str2, int i, int i2, int i3, int i4) {
        return null;
    }

    static {
        try {

d = a((Class<?>) class_1796.class, "tick", "field_8025");
            if (d == null) {
                Field[] declaredFields = class_1796.class.getDeclaredFields();
                int length = declaredFields.length;
                int i3 = 0;
                while (true) {
                    if (i3 >= length) {
                        break;
                    }
                    Field field = declaredFields[i3];
                    if (field.getType() == Integer.TYPE) {
                        field.setAccessible(Bool.from(1));
                        d = field;
                        break;
                    } else {
                        i3++;
                    }
                }
            }
            e = a((Class<?>) class_1796.class, "entries", "cooldowns", "field_8024");
            if (e == null) {
                Field[] declaredFields2 = class_1796.class.getDeclaredFields();
                int length2 = declaredFields2.length;
                int i7 = 0;
                while (true) {
                    if (i7 >= length2) {
                        break;
                    }
                    Field field2 = declaredFields2[i7];
                    if (Map.class.isAssignableFrom(field2.getType())) {
                        field2.setAccessible(Bool.from(1));
                        e = field2;
                        break;
                    }
                    i7++;
                }
            }
            Class<?> clsA = null;
            Class<?>[] declaredClasses = class_1796.class.getDeclaredClasses();
            int length3 = declaredClasses.length;
            int i8 = 0;
            while (i8 < length3) {
                Class<?> cls = declaredClasses[i8];

                if (cls.getSimpleName().equals("Entry") || cls.isRecord()) {
                    clsA = cls;
                    break;
                } else {
                    i8++;
                }
            }
            if (clsA == null) {
                clsA = a();
            }
            if (clsA != null) {
                f = a(clsA, "startTime", "startTick", "comp_3083");
                g = a(clsA, "endTime", "endTick", "comp_3084");
                if (f == null || g == null) {
                    Field field3 = null;
                    Field field4 = null;
                    for (Field field5 : clsA.getDeclaredFields()) {
                        if (field5.getType() == Integer.TYPE) {
                            field5.setAccessible(Bool.from(1));
                            if (field3 == null) {
                                field3 = field5;
                            } else if (field4 == null) {
                                field4 = field5;
                            }
                        }
                    }
                    if (field3 != null && field4 != null) {
                        f = field3;
                        g = field4;
                    }
                }
            }
        } catch (Exception e2) {
        }
    }
}
