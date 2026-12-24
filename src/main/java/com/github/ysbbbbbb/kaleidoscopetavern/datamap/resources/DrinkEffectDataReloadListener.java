package com.github.ysbbbbbb.kaleidoscopetavern.datamap.resources;

import com.github.ysbbbbbb.kaleidoscopetavern.KaleidoscopeTavern;
import com.github.ysbbbbbb.kaleidoscopetavern.datamap.data.DrinkEffectData;
import net.minecraft.resources.FileToIdConverter;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.SimpleJsonResourceReloadListener;
import net.minecraft.util.profiling.ProfilerFiller;
import net.minecraft.world.item.Item;
import org.jetbrains.annotations.Nullable;
import org.jspecify.annotations.NonNull;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class DrinkEffectDataReloadListener extends SimpleJsonResourceReloadListener<DrinkEffectData> {
    public static final Map<Item, DrinkEffectData> INSTANCE = new HashMap<>();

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
        super(DrinkEffectData.CODEC, FileToIdConverter.json("datamap/drink_effect"));
    }

    @Override
    protected void apply(Map<Identifier, DrinkEffectData> resources, @NonNull ResourceManager resourceManager, @NonNull ProfilerFiller profilerFiller) {
        INSTANCE.clear();
        for (var entry : resources.entrySet()) {
            var result = entry.getValue();
            if (result == null) continue;
            INSTANCE.put(result.item(), result);
        }
        KaleidoscopeTavern.LOGGER.info("Successfully loaded drink effect data with {} entries", INSTANCE.size());
    }
}
