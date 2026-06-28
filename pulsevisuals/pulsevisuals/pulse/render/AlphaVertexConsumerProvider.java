package pulse.render;

import net.minecraft.class_1921;
import net.minecraft.class_4588;
import net.minecraft.class_4597;

public class AlphaVertexConsumerProvider implements class_4597 {
    private final class_4597 delegate;
    private final float alphaMultiplier;

    public AlphaVertexConsumerProvider(class_4597 class_4597Var, float f) {
        this.delegate = class_4597Var;
        this.alphaMultiplier = f;
    }

    public class_4588 getBuffer(class_1921 class_1921Var) {
        return new AlphaVertexConsumer(this.delegate.getBuffer(class_1921Var), this.alphaMultiplier);
    }
}
