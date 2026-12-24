package com.github.ysbbbbbb.kaleidoscopetavern.network;

import com.github.ysbbbbbb.kaleidoscopetavern.KaleidoscopeTavern;
import com.github.ysbbbbbb.kaleidoscopetavern.datamap.resources.DrinkEffectDataReloadListener;
import com.github.ysbbbbbb.kaleidoscopetavern.network.message.ClearShakerC2SMessage;
import com.github.ysbbbbbb.kaleidoscopetavern.network.message.DrinkEffectSyncS2CMessage;
import com.github.ysbbbbbb.kaleidoscopetavern.network.message.TextOpenS2CMessage;
import com.github.ysbbbbbb.kaleidoscopetavern.network.message.TextUpdateC2SMessage;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.resources.ResourceLocation;

import java.util.List;

public class NetworkHandler {
    public static final ResourceLocation TEXT_UPDATE_C2S_PACKET = new ResourceLocation(KaleidoscopeTavern.MOD_ID, "text_update_v2");
    public static final ResourceLocation TEXT_OPEN_S2C_PACKET = new ResourceLocation(KaleidoscopeTavern.MOD_ID, "text_open_v2");
    public static final ResourceLocation DRINK_EFFECT_SYNC_S2C_PACKET = new ResourceLocation(KaleidoscopeTavern.MOD_ID, "drink_effect_sync");
    public static final ResourceLocation CLEAR_SHAKER_S2C_PACKET = new ResourceLocation(KaleidoscopeTavern.MOD_ID, "clear_shaker");

    public static void init() {
        ServerPlayNetworking.registerGlobalReceiver(TextUpdateC2SMessage.TYPE, TextUpdateC2SMessage::receive);
        ServerPlayNetworking.registerGlobalReceiver(ClearShakerC2SMessage.TYPE, ClearShakerC2SMessage::receive);
        ServerPlayConnectionEvents.JOIN.register((handler, sender, server) ->
                sender.sendPacket(DrinkEffectSyncS2CMessage.fromServer()));
        ServerLifecycleEvents.END_DATA_PACK_RELOAD.register((server, manager, success) -> {
            if (success) {
                var message = DrinkEffectSyncS2CMessage.fromServer();
                server.getPlayerList().getPlayers().forEach(player -> ServerPlayNetworking.send(player, message));
            }
        });
    }

    @Environment(EnvType.CLIENT)
    public static class Clientside {
        public static void init() {
            ClientPlayConnectionEvents.DISCONNECT.register((handler, client) ->
                    DrinkEffectDataReloadListener.setClientEffects(List.of()));
            ClientPlayNetworking.registerGlobalReceiver(TextOpenS2CMessage.TYPE, TextOpenS2CMessage::receive);
            ClientPlayNetworking.registerGlobalReceiver(DrinkEffectSyncS2CMessage.TYPE, DrinkEffectSyncS2CMessage::onHandle);
        }
    }
}
