package pulse.gui.core;

import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_437;
import pulse.client.MinecraftContext;

public class ForwardingScreen extends class_437 implements MinecraftContext {
    private final class_437 a;
    private final Payload b;
    private static final int e = 200;
    private static final int f = 20;

    public static class Payload {
        public final boolean a;
        public final String b;
        public final String c;
        public final String d;
        public final boolean e;
        public final String f;
        public final String g;

        public Payload(boolean z, String str, String str2, String str3, boolean z2, String str4, String str5) {
            this.a = z;
            this.b = str;
            this.c = str2;
            this.d = str3;
            this.e = z2;
            this.f = str4;
            this.g = str5;
        }

        public static String a(String str, String str2, int i, int i2, int i3, int i4) {
            return null;
        }
    }

    public ForwardingScreen(class_437 class_437Var, Payload payload) {
        super(class_2561.method_43470("Pulse"));
        this.a = class_437Var;
        this.b = payload;
    }

    protected void method_25426() {
    }

    public void method_25394(class_332 class_332Var, int i, int i2, float f2) {
    }

    public boolean method_25422() {
        return false;
    }

    public void method_25419() {
    }

    public static String b(String str, String str2, int i, int i2, int i3, int i4) {
        return null;
    }
}
