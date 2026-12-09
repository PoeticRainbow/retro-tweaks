package io.github.poeticrainbow.retrotweaks.mixin.common.tweak.instant_consumption;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import io.github.poeticrainbow.retrotweaks.tweak.Tweaks;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodProperties;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(FoodProperties.class)
public class FoodPropertiesMixin {
    @WrapOperation(
        method = "onConsume",
        at = @At(
            target = "Lnet/minecraft/world/entity/player/Player;playSound(Lnet/minecraft/sounds/SoundEvent;FF)V",
            value = "INVOKE"
        )
    )
    private void retrotweaks$remove_burp_sound(
        Player instance, SoundEvent sound, float volume, float pitch, Operation<Void> original) {
        if (!Tweaks.INSTANT_CONSUMPTION.get()) {
            original.call(instance, sound, volume, pitch);
        }
        // do nothing
    }
}
