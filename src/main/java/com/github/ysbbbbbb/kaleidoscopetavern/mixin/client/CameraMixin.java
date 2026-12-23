package com.github.ysbbbbbb.kaleidoscopetavern.mixin.client;

import com.github.ysbbbbbb.kaleidoscopetavern.init.ModEffects;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(Camera.class)
public abstract class CameraMixin {
    @ModifyArg(method = "setRotation", at = @At(value = "INVOKE",
            target = "Lorg/joml/Quaternionf;rotationYXZ(FFF)Lorg/joml/Quaternionf;"), index = 2)
    private float kaleidoscopeTavern$addTipsyRoll(float roll) {
        LocalPlayer player = Minecraft.getInstance().player;
        if (player == null || !player.hasEffect(ModEffects.SLIGHTLY_TIPSY)) {
            return roll;
        }
        double time = player.tickCount + ((Camera) (Object) this).getPartialTickTime();
        double degrees = 0.6 * Math.sin(time / 19) + 0.3 * Math.cos(time / 13) + 0.1 * Math.sin(time / 9);
        return roll + (float) Math.toRadians(degrees);
    }
}
