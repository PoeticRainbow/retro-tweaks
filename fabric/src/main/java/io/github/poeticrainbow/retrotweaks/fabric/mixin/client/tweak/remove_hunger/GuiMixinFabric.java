package io.github.poeticrainbow.retrotweaks.fabric.mixin.client.tweak.remove_hunger;

import io.github.poeticrainbow.retrotweaks.tweak.Tweaks;
import net.minecraft.client.gui.Hud;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(Hud.class)
public class GuiMixinFabric {
    @ModifyVariable(method = "extractPlayerHealth", at = @At("STORE"), name = "blink")
    private boolean retrotweaks$prevent_blinking(boolean blink) {
        if (Tweaks.REMOVE_HUNGER.get()) {
            return false;
        }
        return blink;
    }
}
