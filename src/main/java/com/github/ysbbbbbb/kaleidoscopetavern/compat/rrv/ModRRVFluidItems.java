package com.github.ysbbbbbb.kaleidoscopetavern.compat.rrv;

import cc.cassian.rrv.common.ReliableRecipeViewer;
import cc.cassian.rrv.common.recipe.item.FluidItem;
import com.github.ysbbbbbb.kaleidoscopetavern.init.ModFluids;
import com.github.ysbbbbbb.kaleidoscopetavern.init.ModItems;
import com.github.ysbbbbbb.kaleidoscopetavern.init.registery.ids.ModItemIds;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.material.Fluid;

public final class ModRRVFluidItems {
    private ModRRVFluidItems() {
    }

    public static void register() {
        register(ModItemIds.RRV_FLUID_GRAPE_JUICE, ModFluids.GRAPE_JUICE, ModFluids.GRAPE_JUICE_BLOCK);
        register(ModItemIds.RRV_FLUID_ICE_GRAPE_JUICE, ModFluids.ICE_GRAPE_JUICE, ModFluids.ICE_GRAPE_JUICE_BLOCK);
        register(ModItemIds.RRV_FLUID_GOLD_GRAPE_JUICE, ModFluids.GOLD_GRAPE_JUICE, ModFluids.GOLD_GRAPE_JUICE_BLOCK);
        register(ModItemIds.RRV_FLUID_GREEN_GRAPE_JUICE, ModFluids.GREEN_GRAPE_JUICE, ModFluids.GREEN_GRAPE_JUICE_BLOCK);
        register(ModItemIds.RRV_FLUID_SWEET_BERRIES_JUICE, ModFluids.SWEET_BERRIES_JUICE, ModFluids.SWEET_BERRIES_JUICE_BLOCK);
        register(ModItemIds.RRV_FLUID_GLOW_BERRIES_JUICE, ModFluids.GLOW_BERRIES_JUICE, ModFluids.GLOW_BERRIES_JUICE_BLOCK);
    }

    private static void register(ResourceKey<Item> itemKey, Fluid fluid, Block block) {
        FluidItem.FluidItemProperties properties = new FluidItem.FluidItemProperties()
                .fluid(fluid)
                .setItemId(itemKey)
                .modelId(Identifier.fromNamespaceAndPath(ReliableRecipeViewer.MOD_ID, "fluiditem"));
        ModItems.registerItem(itemKey, itemProperties -> new FluidItem(
                (FluidItem.FluidItemProperties) itemProperties
        ), properties);
    }
}
