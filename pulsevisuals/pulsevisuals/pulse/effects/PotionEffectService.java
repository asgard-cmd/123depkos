package pulse.effects;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import lombok.Generated;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_1291;
import net.minecraft.class_1294;
import net.minecraft.class_1792;
import net.minecraft.class_310;
import net.minecraft.class_6880;

@HudServiceInfo(enabledByDefault = true)
public class PotionEffectService extends HudService {
    private static final class_310 a = class_310.method_1551();
    private static final long g = 1000;
    private final List<PotionGroup> b = Arrays.asList(new PotionGroup("Зелье Радиации", Arrays.asList(new EffectRequirement(class_1294.field_5899, 1), new EffectRequirement(class_1294.field_5909, 2)), class_1294.field_5899, Bool.from(1)), new PotionGroup("Снотворное", Arrays.asList(new EffectRequirement(class_1294.field_5911, 1), new EffectRequirement(class_1294.field_5920, 2)), class_1294.field_5920, Bool.from(1)), new PotionGroup("Хлопушка", Arrays.asList(new EffectRequirement(class_1294.field_5904, 4)), class_1294.field_5904, Bool.from(0)), new PotionGroup("Святая вода", Arrays.asList(new EffectRequirement(class_1294.field_5924, 2)), class_1294.field_5924, Bool.from(0)), new PotionGroup("Зелье гнева", Arrays.asList(new EffectRequirement(class_1294.field_5910, 4)), class_1294.field_5910, Bool.from(0)), new PotionGroup("Зелье Палладина", Arrays.asList(new EffectRequirement(class_1294.field_5914, 2)), class_1294.field_5914, Bool.from(0)), new PotionGroup("Зелье Ассасина", Arrays.asList(new EffectRequirement(class_1294.field_5910, 3)), class_1294.field_5910, Bool.from(0)));
    private List<PotionEffectInfo> c = new ArrayList();
    private PotionEffectInfo d = null;
    private long e = 0;
    private int f = 0;
    private boolean h = Bool.from(0);
    private boolean i = Bool.from(0);
    private boolean j = Bool.from(0);

    private static class EffectRequirement {
        final class_6880<class_1291> a;
        final int b;

        EffectRequirement(class_6880<class_1291> class_6880Var, int i) {
            this.a = class_6880Var;
            this.b = i;
        }

        public static String a(String str, String str2, int i, int i2, int i3, int i4) {
            return null;
        }
    }

    public static class PotionEffectInfo {
        private final String a;
        private final class_1792 b;
        private final class_6880<class_1291> c;
        private final boolean d;
        private final int e;
        private final String f;
        private final String g;
        private final boolean h;

        public PotionEffectInfo(String str, class_1792 class_1792Var, int i, boolean z) {
            this.a = str;
            this.b = class_1792Var;
            this.c = null;
            this.d = Bool.from(0);
            this.e = i;
            this.h = z;
            this.f = a(i / 20);
            this.g = str + " закончится через: " + this.f;
        }

        public PotionEffectInfo(String str, class_6880<class_1291> class_6880Var, int i, boolean z) {
            this.a = str;
            this.b = null;
            this.c = class_6880Var;
            this.d = Bool.from(1);
            this.e = i;
            this.h = z;
            this.f = a(i / 20);
            this.g = str + " закончится через: " + this.f;
        }

        private static String a(int i) {
            return null;
        }

        @Generated
        public String a() {
            return this.a;
        }

        @Generated
        public class_1792 b() {
            return this.b;
        }

        @Generated
        public class_6880<class_1291> c() {
            return this.c;
        }

        @Generated
        public boolean d() {
            return this.d;
        }

        @Generated
        public int e() {
            return this.e;
        }

        @Generated
        public String f() {
            return this.f;
        }

        @Generated
        public String g() {
            return this.g;
        }

        @Generated
        public boolean h() {
            return this.h;
        }

        public static String a(String str, String str2, int i, int i2, int i3, int i4) {
            return null;
        }
    }

    private static class PotionGroup {
        final String a;
        final List<EffectRequirement> b;
        final class_6880<class_1291> c;
        final boolean d;
        boolean e = Bool.from(0);

        PotionGroup(String str, List<EffectRequirement> list, class_6880<class_1291> class_6880Var, boolean z) {
            this.a = str;
            this.b = list;
            this.c = class_6880Var;
            this.d = z;
        }

        public static String a(String str, String str2, int i, int i2, int i3, int i4) {
            return null;
        }
    }

    @EventHandler
    public void a(ClientTickEvent clientTickEvent) {
        if (a.field_1724 == null || a.field_1687 == null) {
            if (this.j) {
                this.i = Bool.from(1);
                this.j = Bool.from(0);
            }
            this.c.clear();
            this.d = null;
            return;
        }
        List<PotionEffectInfo> listK = k();
        int i = !listK.isEmpty() ? 1 : 0;
        if (i != 0 && !this.j) {
            this.h = Bool.from(1);
        } else if (i == 0 && this.j) {
            this.i = Bool.from(1);
        }
        this.j = Bool.from(i);
        this.c = listK;
        if (this.c.isEmpty()) {
            this.d = null;
            return;
        }
        if (this.c.size() == 1) {
            this.f = 0;
            this.d = this.c.get(0);
            return;
        }
        if (this.f >= this.c.size()) {
            this.f = 0;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.e >= g) {
            int i2 = this.f;
            this.f = ((i2 | 1) + (i2 & 1)) % this.c.size();
            this.e = jCurrentTimeMillis;
        }
        this.d = this.c.get(this.f);
    }

    public boolean d() {
        if (!this.h) {
            return Bool.from(0);
        }
        this.h = Bool.from(0);
        return Bool.from(1);
    }

    public boolean e() {
        if (!this.i) {
            return Bool.from(0);
        }
        this.i = Bool.from(0);
        return Bool.from(1);
    }

    public boolean f() {
        return Bool.from(!this.c.isEmpty() ? 1 : 0);
    }

    private List<PotionEffectInfo> k() {
        return Collections.emptyList();
    }

    private boolean a(PotionGroup potionGroup) {
        return false;
    }

    @Generated
    public List<PotionEffectInfo> g() {
        return this.c;
    }

    @Generated
    public PotionEffectInfo h() {
        return this.d;
    }

    @Generated
    public boolean i() {
        return this.h;
    }

    @Generated
    public boolean j() {
        return this.i;
    }

    public static String b(String str, String str2, int i, int i2, int i3, int i4) {
        return null;
    }
}
