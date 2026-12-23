package com.github.ysbbbbbb.kaleidoscopetavern.compat.trinkets;

import com.github.ysbbbbbb.kaleidoscopetavern.client.render.entity.StringLightsLayer;
import com.github.ysbbbbbb.kaleidoscopetavern.item.StringLightsBlockItem;
import dev.emi.trinkets.api.client.TrinketRendererRegistry;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Item;

@Environment(EnvType.CLIENT)
public final class TrinketsCompat {
    public static void registerRenderers() {
        for (Item item : BuiltInRegistries.ITEM) {
            if (item instanceof StringLightsBlockItem) {
                TrinketRendererRegistry.registerRenderer(item, (stack, slot, model, poses, collector, light, state, yaw, pitch) -> {
                    if (model instanceof HumanoidModel<?> humanoid && state instanceof HumanoidRenderState wearer
                            && !(wearer.chestEquipment.getItem() instanceof StringLightsBlockItem)) {
                        StringLightsLayer.renderLights(stack, humanoid, poses, collector, light);
                    }
                });
            }
        }
    }
}
