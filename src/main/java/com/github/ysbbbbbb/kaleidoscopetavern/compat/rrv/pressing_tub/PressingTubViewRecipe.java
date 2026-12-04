package com.github.ysbbbbbb.kaleidoscopetavern.compat.rrv.pressing_tub;

import cc.cassian.rrv.api.recipe.ReliableClientRecipe;
import cc.cassian.rrv.api.recipe.ReliableClientRecipeType;
import cc.cassian.rrv.api.recipe.SlotPlacementDefinition;
import cc.cassian.rrv.common.recipe.inventory.SlotContent;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;

import java.util.Collections;
import java.util.List;

public class PressingTubViewRecipe implements ReliableClientRecipe {
    private final Identifier id;
    private final SlotContent result;
    private final Ingredient input;
    public PressingTubViewRecipe(Identifier id, ItemStackTemplate result, Ingredient input) {
        this.id = id;
        this.result = SlotContent.of(result);
        this.input = input;
    }

    @Override
    public ReliableClientRecipeType getType() {
        return PressingTubViewType.INSTANCE;
    }

    @SuppressWarnings("deprecation")
    @Override
    public void addSlots(SlotPlacementDefinition builder) {
        builder.addItemSlot(SlotContent.of(this.input.items().map(s -> s.value().getDefaultInstance().copyWithCount(8)).toList()), 23, 13);
        builder.addItemSlot(SlotContent.of(Ingredient.of(Items.BUCKET)), 66, 4);
        builder.addItemSlot(SlotContent.of(this.result), 92, 26);
    }

    @Override
    public Identifier getId() {
        return this.id;
    }

    @Override
    public List<SlotContent> getIngredients() {
        return Collections.singletonList(SlotContent.of(this.input));
    }

    @Override
    public List<SlotContent> getResults() {
        return Collections.singletonList(result);
    }
}
