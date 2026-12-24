package com.github.ysbbbbbb.kaleidoscopetavern.compat.patchouli;

import com.github.ysbbbbbb.kaleidoscopetavern.KaleidoscopeTavern;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import vazkii.patchouli.api.PatchouliAPI;

public final class PatchouliCompat {
    public static final String PATCHOULI_ID = "patchouli";
    private static final ResourceLocation TAVERN_MANUAL = ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "tavern_manual");

    public static void addBookToCreativeTab(CreativeModeTab.Output output) {
        output.accept(PatchouliAPI.get().getBookStack(TAVERN_MANUAL));
    }
}
