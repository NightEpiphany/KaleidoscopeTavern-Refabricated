package com.github.ysbbbbbb.kaleidoscopetavern.init;

import com.github.ysbbbbbb.kaleidoscopetavern.KaleidoscopeTavern;
import com.github.ysbbbbbb.kaleidoscopetavern.worldgen.WildGrapevineDecorator;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecoratorType;

public final class ModTreeDecoratorTypes {
    public static final TreeDecoratorType<WildGrapevineDecorator> WILD_GRAPEVINE =
            new TreeDecoratorType<>(WildGrapevineDecorator.CODEC);

    public static void register() {
        Registry.register(BuiltInRegistries.TREE_DECORATOR_TYPE,
                ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "wild_grapevine"), WILD_GRAPEVINE);
    }
}
