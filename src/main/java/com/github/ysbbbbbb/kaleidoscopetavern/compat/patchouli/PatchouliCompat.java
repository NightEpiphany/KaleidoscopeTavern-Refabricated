package com.github.ysbbbbbb.kaleidoscopetavern.compat.patchouli;

import com.github.ysbbbbbb.kaleidoscopetavern.KaleidoscopeTavern;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.CreativeModeTab;
import vazkii.patchouli.api.PatchouliAPI;

public final class PatchouliCompat {
    public static final String ID = "patchouli";
    private static final Identifier TAVERN_MANUAL = Identifier.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "tavern_manual");

    private PatchouliCompat() {
    }

    public static void addBookToCreativeTab(CreativeModeTab.Output output) {
        output.accept(PatchouliAPI.get().getBookStack(TAVERN_MANUAL));
    }
}
