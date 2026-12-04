package com.github.ysbbbbbb.kaleidoscopetavern.compat.rrv.shaker;

import cc.cassian.rrv.api.recipe.ReliableClientRecipe;
import cc.cassian.rrv.api.recipe.ReliableClientRecipeType;
import cc.cassian.rrv.api.recipe.SlotPlacementDefinition;
import cc.cassian.rrv.common.recipe.inventory.SlotContent;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.Ingredient;

import java.util.Collections;
import java.util.List;

public class ShakerViewRecipe implements ReliableClientRecipe {
    private final Identifier id;
    private final ItemStackTemplate result;
    private final List<Ingredient> ingredients;

    public ShakerViewRecipe(Identifier id, ItemStackTemplate result, List<Ingredient> ingredients) {
        this.id = id;
        this.result = result;
        this.ingredients = ingredients.stream()
                .filter(ingredient -> !ingredient.isEmpty())
                .limit(3)
                .toList();
    }

    @Override
    public ReliableClientRecipeType getType() {
        return ShakerViewType.INSTANCE;
    }

    @Override
    public void addSlots(SlotPlacementDefinition builder) {
        for (int i = 0; i < this.ingredients.size(); i++) {
            builder.addItemSlot(SlotContent.of(this.ingredients.get(i)), 64, 43 + i * 18);
        }
        builder.addItemSlot(SlotContent.of(this.result), 112, 64);
    }

    @Override
    public Identifier getId() {
        return this.id;
    }

    @Override
    public List<SlotContent> getIngredients() {
        return this.ingredients.stream().map(SlotContent::of).toList();
    }

    @Override
    public List<SlotContent> getResults() {
        return Collections.singletonList(SlotContent.of(this.result));
    }
}
