package com.github.ysbbbbbb.kaleidoscopetavern.network.message;

import com.github.ysbbbbbb.kaleidoscopetavern.blockentity.deco.TextBlockEntity;
import com.github.ysbbbbbb.kaleidoscopetavern.network.NetworkHandler;
import com.github.ysbbbbbb.kaleidoscopetavern.util.TextAlignment;
import net.fabricmc.fabric.api.networking.v1.FabricPacket;
import net.fabricmc.fabric.api.networking.v1.PacketSender;
import net.fabricmc.fabric.api.networking.v1.PacketType;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.Level;

import java.util.UUID;

public record TextUpdateC2SMessage(
        BlockPos pos, UUID session, Action action, String text, TextAlignment textAlignment
) implements FabricPacket {
    public enum Action { SAVE, CANCEL, KEEP_ALIVE }

    public static final PacketType<TextUpdateC2SMessage> TYPE = PacketType.create(NetworkHandler.TEXT_UPDATE_C2S_PACKET, TextUpdateC2SMessage::new);

    public TextUpdateC2SMessage(FriendlyByteBuf buf) {
        this(buf.readBlockPos(), buf.readUUID(), buf.readEnum(Action.class),
                buf.readUtf(2048), buf.readEnum(TextAlignment.class));
    }

    @Override
    public void write(FriendlyByteBuf friendlyByteBuf) {
        friendlyByteBuf.writeBlockPos(this.pos);
        friendlyByteBuf.writeUUID(this.session);
        friendlyByteBuf.writeEnum(this.action);
        friendlyByteBuf.writeUtf(this.text, 2048);
        friendlyByteBuf.writeEnum(this.textAlignment);
    }

    @Override
    public PacketType<?> getType() {
        return TYPE;
    }

    @SuppressWarnings("unused")
    public static void receive(TextUpdateC2SMessage message, ServerPlayer sender, PacketSender packetSender) {
        if (sender == null) {
            return;
        }
        Level level = sender.level();
        BlockPos pos = message.pos();
        if (!level.isLoaded(pos)) {
            return;
        }
        if (level.getBlockEntity(pos) instanceof TextBlockEntity textBlock) {
            if (!textBlock.validateEditor(sender, message.session()) || message.action() == Action.KEEP_ALIVE) {
                return;
            }
            textBlock.setPlayerWhoMayEdit(null);
            if (message.action() == Action.SAVE) {
                textBlock.setText(message.text());
                textBlock.setTextAlignment(message.textAlignment());
                textBlock.refresh();
            }
        }
    }
}
