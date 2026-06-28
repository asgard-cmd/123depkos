package pulse.render.world;

import lombok.Generated;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_4184;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.lwjgl.opengl.GL11;
import pulse.client.MinecraftContext;

public final class WorldToScreen implements MinecraftContext {
    public static final Matrix4f a = new Matrix4f();
    public static final Matrix4f b = new Matrix4f();
    public static final Matrix4f e = new Matrix4f();
    public static int f;
    public static boolean g;

    private static double[] a(double d, double d2, double d3) {
        class_310 class_310VarMethod_1551 = class_310.method_1551();
        class_4184 class_4184Var = class_310VarMethod_1551.method_1561().field_4686;
        int iMethod_4507 = class_310VarMethod_1551.method_22683().method_4507();
        int[] iArr = new int[4];
        GL11.glGetIntegerv(2978, iArr);
        Vector3f vector3f = new Vector3f();
        Vector4f vector4fMul = new Vector4f((float) (d - class_4184Var.method_19326().field_1352), (float) (d2 - class_4184Var.method_19326().field_1351), (float) (d3 - class_4184Var.method_19326().field_1350), 1.0f).mul(e);
        Vector3f vector3fProject = new Matrix4f(a).mul(new Matrix4f(b)).project(vector4fMul.x(), vector4fMul.y(), vector4fMul.z(), iArr, vector3f);
        double[] dArr = new double[3];
        dArr[0] = vector3fProject.x / ScreenScale.d();
        dArr[1] = (iMethod_4507 - vector3fProject.y) / ScreenScale.d();
        dArr[2] = vector3fProject.z;
        return dArr;
    }

    public static class_243 a(class_243 class_243Var) {
        if (c.field_1773 == null || c.method_22683() == null || c.field_1724 == null || !c(class_243Var)) {
            return null;
        }
        double[] dArrA = a(class_243Var.field_1352, class_243Var.field_1351, class_243Var.field_1350);
        return new class_243(dArrA[0], dArrA[1], dArrA[2]);
    }

    public static boolean b(class_243 class_243Var) {
        if (class_243Var == null) {
            return Bool.from(0);
        }
        float fMethod_4489 = c.method_22683().method_4489() / ScreenScale.d();
        float fMethod_4506 = c.method_22683().method_4506() / ScreenScale.d();
        if (class_243Var.field_1352 >= -100.0d && class_243Var.field_1352 <= fMethod_4489 + 100.0f && class_243Var.field_1351 >= -100.0d) {
            if (class_243Var.field_1351 <= fMethod_4506 + 100.0f) {
                return Bool.from(1);
            }
            if (g) {
                throw new IllegalStateException();
            }
        }
        return Bool.from(0);
    }

    public static boolean c(class_243 class_243Var) {
        if (c.field_1724 == null) {
            return Bool.from(0);
        }
        return Bool.from(c.field_1724.method_5720().method_1026(class_243Var.method_1020(c.field_1724.method_19538()).method_1029()) <= 0.0d ? 0 : 1);
    }

    @Generated
    private WorldToScreen() {
        throw new UnsupportedOperationException(b("၃ꁧၾꁼ့ꁦၤꀯၶꀯၢꁻၾꁣၾꁻၮꀯၴꁣၶꁼၤꀯၶꁡၳꀯၴꁮၹꁡၸꁻ့ꁭၲꀯၾꁡၤꁻၶꁡၣꁦၶꁻၲꁫ", "`ꟳꓺꁡꤐ絺蹙⑿譸㑢f\ua7ef꒹ꁢꥊ絅蹉⑨謲㑲|ꟓ꒡ꁸ꤉絥", 843059813, -1630619820, 409265864, 3187325));
    }

    public static String b(String str, String str2, int i, int i2, int i3, int i4) {
        return null;
    }
}
