package com.github.ysbbbbbb.kaleidoscopetavern.init.registery.ids;

import com.github.ysbbbbbb.kaleidoscopetavern.KaleidoscopeTavern;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

@SuppressWarnings("unused")
public final class ModItemIds {

    public static final ResourceKey<Item> GREEN_GRAPE = create("green_grape");
    public static final ResourceKey<Item> GRAPE_BUCKET = create("grape_bucket");
    public static final ResourceKey<Item> ICE_GRAPE_BUCKET = create("ice_grape_bucket");
    public static final ResourceKey<Item> GOLD_GRAPE_BUCKET = create("gold_grape_bucket");
    public static final ResourceKey<Item> GREEN_GRAPE_BUCKET = create("green_grape_bucket");
    public static final ResourceKey<Item> SWEET_BERRIES_BUCKET = create("sweet_berries_bucket");
    public static final ResourceKey<Item> GLOW_BERRIES_BUCKET = create("glow_berries_bucket");
    public static final ResourceKey<Item> RRV_FLUID_GRAPE_JUICE = create("rrv_fluid_grape_juice");
    public static final ResourceKey<Item> RRV_FLUID_ICE_GRAPE_JUICE = create("rrv_fluid_ice_grape_juice");
    public static final ResourceKey<Item> RRV_FLUID_GOLD_GRAPE_JUICE = create("rrv_fluid_gold_grape_juice");
    public static final ResourceKey<Item> RRV_FLUID_GREEN_GRAPE_JUICE = create("rrv_fluid_green_grape_juice");
    public static final ResourceKey<Item> RRV_FLUID_SWEET_BERRIES_JUICE = create("rrv_fluid_sweet_berries_juice");
    public static final ResourceKey<Item> RRV_FLUID_GLOW_BERRIES_JUICE = create("rrv_fluid_glow_berries_juice");

    private static ResourceKey<Item> create(String name) {
        return ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, name));
    }
}
