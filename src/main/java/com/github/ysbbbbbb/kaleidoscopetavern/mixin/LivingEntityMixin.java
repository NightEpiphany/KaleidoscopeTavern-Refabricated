package com.github.ysbbbbbb.kaleidoscopetavern.mixin;

import com.github.ysbbbbbb.kaleidoscopetavern.event.EffectEvent;
import com.github.ysbbbbbb.kaleidoscopetavern.item.StringLightsBlockItem;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public class LivingEntityMixin {

    // 在减伤结算后、吸收生命值抵扣前判定卸装，确保致死一击也能触发。
    @Inject(method = "actuallyHurt", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/world/entity/LivingEntity;getAbsorptionAmount()F", ordinal = 0))
    private void kaleidoscopeTavern$tryDisarm(DamageSource source, float amount, CallbackInfo ci) {
        EffectEvent.tryDisarm((LivingEntity) (Object) this, source);
    }

    @Inject(method = "getEquipmentSlotForItem(Lnet/minecraft/world/item/ItemStack;)Lnet/minecraft/world/entity/EquipmentSlot;", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/Equipable;getEquipmentSlot()Lnet/minecraft/world/entity/EquipmentSlot;"), cancellable = true)
    private static void kaleidoscopeTavern$getEquipmentSlotForItem(ItemStack itemStack, CallbackInfoReturnable<EquipmentSlot> cir) {
        if (itemStack.getItem() instanceof StringLightsBlockItem) {
            if (cir == null || itemStack.isEmpty()) {
                return;
            }
            cir.setReturnValue(EquipmentSlot.CHEST);
        }
    }
}
