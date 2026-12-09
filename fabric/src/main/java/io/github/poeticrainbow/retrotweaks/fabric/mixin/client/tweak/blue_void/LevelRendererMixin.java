package io.github.poeticrainbow.retrotweaks.fabric.mixin.client.tweak.blue_void;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.framegraph.FramePass;
import io.github.poeticrainbow.retrotweaks.tweak.Tweaks;
import io.github.poeticrainbow.retrotweaks.util.BlueVoidRenderer;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.state.level.LevelRenderState;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(LevelRenderer.class)
public class LevelRendererMixin {
    @Shadow @Final private LevelRenderState levelRenderState;

    @WrapOperation(method = "addSkyPass", at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/framegraph/FramePass;executes(Ljava/lang/Runnable;)V"))
    private void retrotweaks$render_blue_void(FramePass instance, Runnable runnable, Operation<Void> original) {
        if (Tweaks.BLUE_VOID.get()) {
            Runnable wrapped = () -> {
                runnable.run();
                BlueVoidRenderer.renderBlueVoid(levelRenderState.skyRenderState.skyColor);
            };
            original.call(instance, wrapped);
        } else {
            original.call(instance, runnable);
        }
    }
}
