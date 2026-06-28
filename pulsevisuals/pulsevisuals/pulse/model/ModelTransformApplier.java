package pulse.model;

import net.minecraft.class_4587;
import org.joml.Quaternionf;

public final class ModelTransformApplier {
    private static final float MODEL_SCALE = 16.0f;

    private ModelTransformApplier() {
    }

    public static void translatePartOffset(ModelPart modelPart, class_4587 class_4587Var) {
        class_4587Var.method_46416((-modelPart.d()) / MODEL_SCALE, modelPart.e() / MODEL_SCALE, modelPart.f() / MODEL_SCALE);
    }

    public static void translatePartPivot(ModelPart modelPart, class_4587 class_4587Var) {
        class_4587Var.method_46416(modelPart.j() / MODEL_SCALE, modelPart.k() / MODEL_SCALE, modelPart.l() / MODEL_SCALE);
    }

    public static void translatePartPivotBack(ModelPart modelPart, class_4587 class_4587Var) {
        class_4587Var.method_46416((-modelPart.j()) / MODEL_SCALE, (-modelPart.k()) / MODEL_SCALE, (-modelPart.l()) / MODEL_SCALE);
    }

    public static void rotatePart(ModelPart modelPart, class_4587 class_4587Var) {
        if (modelPart.c() != 0.0f) {
            class_4587Var.method_22907(new Quaternionf().rotationZ(modelPart.c()));
        }
        if (modelPart.b() != 0.0f) {
            class_4587Var.method_22907(new Quaternionf().rotationY(modelPart.b()));
        }
        if (modelPart.a() != 0.0f) {
            class_4587Var.method_22907(new Quaternionf().rotationX(modelPart.a()));
        }
    }

    public static void scalePart(ModelPart modelPart, class_4587 class_4587Var) {
        class_4587Var.method_22905(modelPart.g(), modelPart.h(), modelPart.i());
    }

    public static void translateCubePivot(ModelCube modelCube, class_4587 class_4587Var) {
        class_4587Var.method_46416(modelCube.c.a() / MODEL_SCALE, modelCube.c.b() / MODEL_SCALE, modelCube.c.c() / MODEL_SCALE);
    }

    public static void translateCubePivotBack(ModelCube modelCube, class_4587 class_4587Var) {
        class_4587Var.method_46416((-modelCube.c.a()) / MODEL_SCALE, (-modelCube.c.b()) / MODEL_SCALE, (-modelCube.c.c()) / MODEL_SCALE);
    }

    public static void rotateCube(ModelCube modelCube, class_4587 class_4587Var) {
        if (modelCube.d.c() != 0.0f) {
            class_4587Var.method_22907(new Quaternionf().rotationZ(modelCube.d.c()));
        }
        if (modelCube.d.b() != 0.0f) {
            class_4587Var.method_22907(new Quaternionf().rotationY(modelCube.d.b()));
        }
        if (modelCube.d.a() != 0.0f) {
            class_4587Var.method_22907(new Quaternionf().rotationX(modelCube.d.a()));
        }
    }
}
