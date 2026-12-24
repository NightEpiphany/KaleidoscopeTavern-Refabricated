package com.github.ysbbbbbb.kaleidoscopetavern.datamap.resources;

import com.github.ysbbbbbb.kaleidoscopetavern.KaleidoscopeTavern;
import com.github.ysbbbbbb.kaleidoscopetavern.datamap.data.DrinkEffectData;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.mojang.serialization.JsonOps;
import net.fabricmc.fabric.api.resource.IdentifiableResourceReloadListener;
import net.minecraft.MethodsReturnNonnullByDefault;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.SimpleJsonResourceReloadListener;
import net.minecraft.util.profiling.ProfilerFiller;
import net.minecraft.world.item.Item;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

@MethodsReturnNonnullByDefault
public class DrinkEffectDataReloadListener extends SimpleJsonResourceReloadListener implements IdentifiableResourceReloadListener {
    public static final Map<Item, DrinkEffectData> INSTANCE = new HashMap<>();
    private static final Gson GSON = new GsonBuilder().create();

    private static volatile Map<Item, DrinkEffectData> clientEffects = Map.of();

    public static void setClientEffects(Collection<DrinkEffectData> entries) {
        Map<Item, DrinkEffectData> updated = new HashMap<>();
        for (DrinkEffectData entry : entries) {
            updated.put(entry.item(), entry);
        }
        clientEffects = Map.copyOf(updated);
    }

    public static @Nullable DrinkEffectData getClientEffect(Item item) {
        return clientEffects.get(item);
    }

    public DrinkEffectDataReloadListener() {
        super(GSON, "datamap/drink_effect");
    }

    @Override
    protected void apply(Map<ResourceLocation, JsonElement> resources, @NotNull ResourceManager resourceManager, @NotNull ProfilerFiller profiler) {
        INSTANCE.clear();
        for (var entry : resources.entrySet()) {
            var result = DrinkEffectData.CODEC.parse(JsonOps.INSTANCE, entry.getValue());
            if (result.result().isPresent()) {
                DrinkEffectData data = result.result().get();
                INSTANCE.put(data.item(), data);
            } else if (result.error().isPresent()) {
                KaleidoscopeTavern.LOGGER.error("Failed to parse drink effect data from '{}': {}", entry.getKey(), result.error().get().message());
            }
        }
        KaleidoscopeTavern.LOGGER.info("Successfully loaded drink effect data with {} entries", INSTANCE.size());
    }

    @Override
    public ResourceLocation getFabricId() {
        return new ResourceLocation(KaleidoscopeTavern.MOD_ID, "drink_effect");
    }
}
