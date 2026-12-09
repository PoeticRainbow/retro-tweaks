package io.github.poeticrainbow.retrotweaks.mixin.client.required;

import com.mojang.renderpearl.api.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.RenderTarget;
import net.minecraft.client.renderer.SkyRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(SkyRenderer.class)
public interface SkyRendererAccessor {
    // TODO: targets are now stored in LevelRenderer
    // net.minecraft.client.renderer.LevelRenderer.targets
    //@Accessor("renderTarget")
    //RenderTarget retrotweaks$getRenderTarget();
    //
    //@Accessor("bottomSkyBuffer")
    //GpuBuffer retrotweaks$getBottomSkyBuffer();
}
