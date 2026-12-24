package com.github.ysbbbbbb.kaleidoscopetavern.network.message;

import com.github.ysbbbbbb.kaleidoscopetavern.KaleidoscopeTavern;
import com.github.ysbbbbbb.kaleidoscopetavern.blockentity.deco.TextBlockEntity;
import com.github.ysbbbbbb.kaleidoscopetavern.client.gui.block.TextScreen;
import com.github.ysbbbbbb.kaleidoscopetavern.util.TextAlignment;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

public record TextOpenS2CMessage(
        BlockPos pos, UUID session, String text, TextAlignment textAlignment
) implements CustomPacketPayload {
    public static final CustomPacketPayload.Type<TextOpenS2CMessage> TYPE = new CustomPacketPayload.Type<>(ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "text_open_v2"));

    public static final StreamCodec<FriendlyByteBuf, TextOpenS2CMessage> STREAM_CODEC = new StreamCodec<>() {
        @Override
        public @NotNull TextOpenS2CMessage decode(FriendlyByteBuf buf) {
            return new TextOpenS2CMessage(buf.readBlockPos(), buf.readUUID(), buf.readUtf(2048), buf.readEnum(TextAlignment.class));
        }

        @Override
        public void encode(FriendlyByteBuf buf, TextOpenS2CMessage msg) {
            buf.writeBlockPos(msg.pos());
            buf.writeUUID(msg.session());
            buf.writeUtf(msg.text(), 2048);
            buf.writeEnum(msg.textAlignment());
        }
    };

    @Override
    public @NotNull Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    @Environment(EnvType.CLIENT)
    private static void onHandle(TextOpenS2CMessage message) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.level == null) {
            return;
        }
        Player player = mc.player;
        if (player == null) {
            return;
        }
        if (!mc.level.isLoaded(message.pos)) {
            return;
        }
        Level level = mc.level;
        BlockPos pos = message.pos();
        if (level.getBlockEntity(pos) instanceof TextBlockEntity textBlock) {
            if (textBlock.isWaxed()) {
                return;
            }
            if (textBlock.playerIsTooFarAwayToEdit(player.getUUID())) {
                return;
            }
            mc.setScreen(new TextScreen(textBlock, message));
        }
    }

    @SuppressWarnings("unused")
    public static void receive(TextOpenS2CMessage textOpenS2CMessage, ClientPlayNetworking.Context context) {
        onHandle(textOpenS2CMessage);
    }
}
