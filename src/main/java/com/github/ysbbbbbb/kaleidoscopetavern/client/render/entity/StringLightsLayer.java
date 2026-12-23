package com.github.ysbbbbbb.kaleidoscopetavern.client.render.entity;

import com.github.ysbbbbbb.kaleidoscopetavern.item.StringLightsBlockItem;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import org.jspecify.annotations.NonNull;

@Environment(EnvType.CLIENT)
public class StringLightsLayer<S extends HumanoidRenderState, M extends HumanoidModel<? super S>> extends RenderLayer<S, M> {

    public StringLightsLayer(RenderLayerParent<S, M> renderLayerParent) {
        super(renderLayerParent);
    }

    @Override
    public void submit(@NonNull PoseStack poseStack, @NonNull SubmitNodeCollector submitNodeCollector, int i, S entityRenderState, float f, float g) {
        ItemStack stack = entityRenderState.chestEquipment;
        if (stack.getItem() instanceof StringLightsBlockItem && getParentModel() instanceof HumanoidModel<?> model) {
            renderLights(stack, model, poseStack, submitNodeCollector, i);
        }
    }

    public static void renderLights(ItemStack stack, HumanoidModel<?> model, PoseStack poseStack,
                                    SubmitNodeCollector collector, int light) {
        ItemStackRenderState itemState = new ItemStackRenderState();
        poseStack.pushPose();
        model.body.translateAndRotate(poseStack);
        poseStack.translate(0f, -0.1875f, -0.4375f);
        poseStack.mulPose(Axis.YP.rotationDegrees(180f));
        poseStack.scale(-0.625f, -0.625f, 0.625f);
        Minecraft.getInstance().getItemModelResolver().updateForTopItem(
                itemState, stack, ItemDisplayContext.HEAD, null, null, 0);
        itemState.submit(poseStack, collector, light, OverlayTexture.NO_OVERLAY, 0);
        poseStack.popPose();
    }
}
