package com.github.ysbbbbbb.kaleidoscopetavern.init;

import com.github.ysbbbbbb.kaleidoscopetavern.KaleidoscopeTavern;
import com.github.ysbbbbbb.kaleidoscopetavern.item.*;
import net.fabricmc.fabric.api.registry.CompostingChanceRegistry;
import net.fabricmc.fabric.api.registry.VillagerInteractionRegistries;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;

import static com.github.ysbbbbbb.kaleidoscopetavern.init.ModFluids.*;

public final class ModItems {
    // 葡萄
    public static final Item GRAPE = new TooltipItem(new Item.Properties().food(ModFoods.GRAPE), "tooltip.kaleidoscope_tavern.grape");
    public static final Item ICE_GRAPE = new TooltipItem(new Item.Properties().food(ModFoods.GRAPE), "tooltip.kaleidoscope_tavern.ice_grape");
    public static final Item GOLD_GRAPE = new TooltipItem(new Item.Properties().food(ModFoods.GRAPE), "tooltip.kaleidoscope_tavern.gold_grape");
    public static final Item GREEN_GRAPE = new TooltipItem(new Item.Properties().food(ModFoods.GRAPE), "tooltip.kaleidoscope_tavern.green_grape");
    // 野生葡萄藤
    public static final Item GRAPEVINE = new GrapevineItem();
    // 果汁桶
    public static final Item GRAPE_BUCKET = new JuiceBucketItem(GRAPE_JUICE);
    public static final Item SWEET_BERRIES_BUCKET = new JuiceBucketItem(SWEET_BERRIES_JUICE);
    public static final Item GLOW_BERRIES_BUCKET = new JuiceBucketItem(GLOW_BERRIES_JUICE);
    public static final Item ICE_GRAPE_BUCKET = new JuiceBucketItem(ICE_GRAPE_JUICE);
    public static final Item GOLD_GRAPE_BUCKET = new JuiceBucketItem(GOLD_GRAPE_JUICE);
    public static final Item GREEN_GRAPE_BUCKET = new JuiceBucketItem(GREEN_GRAPE_JUICE);
    // 空瓶
    public static final Item EMPTY_BOTTLE = new BottleBlockItem(ModBlocks.EMPTY_BOTTLE);
    public static final Item EMPTY_GLASSWARE = new GlasswareBlockItem(ModBlocks.EMPTY_GLASSWARE);

    // 鸡尾酒
    public static final Item SIGNATURE_COCKTAIL = new SignatureCocktailBlockItem(ModBlocks.SIGNATURE_COCKTAIL);
    public static final Item MYSTERY_COCKTAIL = new CocktailBlockItem(ModBlocks.MYSTERY_COCKTAIL);
    public static final Item WHITE_LADY = new CocktailBlockItem(ModBlocks.WHITE_LADY);
    public static final Item EMERALD = new CocktailBlockItem(ModBlocks.EMERALD);
    public static final Item BRASS_HEART = new CocktailBlockItem(ModBlocks.BRASS_HEART);
    public static final Item GODFATHER = new CocktailBlockItem(ModBlocks.GODFATHER);
    public static final Item GRASSHOPPER = new CocktailBlockItem(ModBlocks.GRASSHOPPER);
    public static final Item SCREWDRIVER = new CocktailBlockItem(ModBlocks.SCREWDRIVER);
    public static final Item MOJITO = new CocktailBlockItem(ModBlocks.MOJITO);
    public static final Item ALLIUM_GARDEN = new CocktailBlockItem(ModBlocks.ALLIUM_GARDEN);
    public static final Item DEPTH_CHARGE = new CocktailBlockItem(ModBlocks.DEPTH_CHARGE);
    public static final Item NETHER_SPECIAL = new CocktailBlockItem(ModBlocks.NETHER_SPECIAL);
    public static final Item BLOODY_MARY = new CocktailBlockItem(ModBlocks.BLOODY_MARY);
    public static final Item SCULK_SPECIAL = new CocktailBlockItem(ModBlocks.SCULK_SPECIAL);

    // 沙发
    public static final Item WHITE_SOFA = new SofaBlockItem(ModBlocks.WHITE_SOFA);
    public static final Item LIGHT_GRAY_SOFA = new SofaBlockItem(ModBlocks.LIGHT_GRAY_SOFA);
    public static final Item GRAY_SOFA = new SofaBlockItem(ModBlocks.GRAY_SOFA);
    public static final Item BLACK_SOFA = new SofaBlockItem(ModBlocks.BLACK_SOFA);
    public static final Item BROWN_SOFA = new SofaBlockItem(ModBlocks.BROWN_SOFA);
    public static final Item RED_SOFA = new SofaBlockItem(ModBlocks.RED_SOFA);
    public static final Item ORANGE_SOFA = new SofaBlockItem(ModBlocks.ORANGE_SOFA);
    public static final Item YELLOW_SOFA = new SofaBlockItem(ModBlocks.YELLOW_SOFA);
    public static final Item LIME_SOFA = new SofaBlockItem(ModBlocks.LIME_SOFA);
    public static final Item GREEN_SOFA = new SofaBlockItem(ModBlocks.GREEN_SOFA);
    public static final Item CYAN_SOFA = new SofaBlockItem(ModBlocks.CYAN_SOFA);
    public static final Item LIGHT_BLUE_SOFA = new SofaBlockItem(ModBlocks.LIGHT_BLUE_SOFA);
    public static final Item BLUE_SOFA = new SofaBlockItem(ModBlocks.BLUE_SOFA);
    public static final Item PURPLE_SOFA = new SofaBlockItem(ModBlocks.PURPLE_SOFA);
    public static final Item MAGENTA_SOFA = new SofaBlockItem(ModBlocks.MAGENTA_SOFA);
    public static final Item PINK_SOFA = new SofaBlockItem(ModBlocks.PINK_SOFA);

    // 高脚凳
    public static final Item WHITE_BAR_STOOL = new BarStoolBlockItem(ModBlocks.WHITE_BAR_STOOL);
    public static final Item LIGHT_GRAY_BAR_STOOL = new BarStoolBlockItem(ModBlocks.LIGHT_GRAY_BAR_STOOL);
    public static final Item GRAY_BAR_STOOL = new BarStoolBlockItem(ModBlocks.GRAY_BAR_STOOL);
    public static final Item BLACK_BAR_STOOL = new BarStoolBlockItem(ModBlocks.BLACK_BAR_STOOL);
    public static final Item BROWN_BAR_STOOL = new BarStoolBlockItem(ModBlocks.BROWN_BAR_STOOL);
    public static final Item RED_BAR_STOOL = new BarStoolBlockItem(ModBlocks.RED_BAR_STOOL);
    public static final Item ORANGE_BAR_STOOL = new BarStoolBlockItem(ModBlocks.ORANGE_BAR_STOOL);
    public static final Item YELLOW_BAR_STOOL = new BarStoolBlockItem(ModBlocks.YELLOW_BAR_STOOL);
    public static final Item LIME_BAR_STOOL = new BarStoolBlockItem(ModBlocks.LIME_BAR_STOOL);
    public static final Item GREEN_BAR_STOOL = new BarStoolBlockItem(ModBlocks.GREEN_BAR_STOOL);
    public static final Item CYAN_BAR_STOOL = new BarStoolBlockItem(ModBlocks.CYAN_BAR_STOOL);
    public static final Item LIGHT_BLUE_BAR_STOOL = new BarStoolBlockItem(ModBlocks.LIGHT_BLUE_BAR_STOOL);
    public static final Item BLUE_BAR_STOOL = new BarStoolBlockItem(ModBlocks.BLUE_BAR_STOOL);
    public static final Item PURPLE_BAR_STOOL = new BarStoolBlockItem(ModBlocks.PURPLE_BAR_STOOL);
    public static final Item MAGENTA_BAR_STOOL = new BarStoolBlockItem(ModBlocks.MAGENTA_BAR_STOOL);
    public static final Item PINK_BAR_STOOL = new BarStoolBlockItem(ModBlocks.PINK_BAR_STOOL);
    // 垂灯
    public static final Item BELL_PENDANT_LAMP = new BlockItem(ModBlocks.BELL_PENDANT_LAMP, new Item.Properties());
    public static final Item YELLOW_PENDANT_LAMP = new BlockItem(ModBlocks.YELLOW_PENDANT_LAMP, new Item.Properties());
    public static final Item BLUE_PENDANT_LAMP = new BlockItem(ModBlocks.BLUE_PENDANT_LAMP, new Item.Properties());
    // 黑板
    public static final Item CHALKBOARD = new BlockItem(ModBlocks.CHALKBOARD, new Item.Properties());
    // 香薰
    public static final Item SAKURA_INCENSE = new BlockItem(ModBlocks.SAKURA_INCENSE, new Item.Properties());
    public static final Item PINE_INCENSE = new BlockItem(ModBlocks.PINE_INCENSE, new Item.Properties());
    public static final Item GINKGO_INCENSE = new BlockItem(ModBlocks.GINKGO_INCENSE, new Item.Properties());
    public static final Item SPORE_INCENSE = new BlockItem(ModBlocks.SPORE_INCENSE, new Item.Properties());
    public static final Item CATNIP_INCENSE = new BlockItem(ModBlocks.CATNIP_INCENSE, new Item.Properties());
    public static final Item SNOW_INCENSE = new BlockItem(ModBlocks.SNOW_INCENSE, new Item.Properties());
    public static final Item BUTTERFLY_INCENSE = new BlockItem(ModBlocks.BUTTERFLY_INCENSE, new Item.Properties());
    public static final Item FIREFLY_INCENSE = new BlockItem(ModBlocks.FIREFLY_INCENSE, new Item.Properties());
    // 桌子
    public static final Item TABLE = new BlockItem(ModBlocks.TABLE, new Item.Properties());

    // 展板
    public static final Item BASE_SANDWICH_BOARD = new SandwichBoardBlockItem(ModBlocks.BASE_SANDWICH_BOARD);
    public static final Item GRASS_SANDWICH_BOARD = new SandwichBoardBlockItem(ModBlocks.GRASS_SANDWICH_BOARD);
    public static final Item ALLIUM_SANDWICH_BOARD = new SandwichBoardBlockItem(ModBlocks.ALLIUM_SANDWICH_BOARD);
    public static final Item AZURE_BLUET_SANDWICH_BOARD = new SandwichBoardBlockItem(ModBlocks.AZURE_BLUET_SANDWICH_BOARD);
    public static final Item CORNFLOWER_SANDWICH_BOARD = new SandwichBoardBlockItem(ModBlocks.CORNFLOWER_SANDWICH_BOARD);
    public static final Item ORCHID_SANDWICH_BOARD = new SandwichBoardBlockItem(ModBlocks.ORCHID_SANDWICH_BOARD);
    public static final Item PEONY_SANDWICH_BOARD = new SandwichBoardBlockItem(ModBlocks.PEONY_SANDWICH_BOARD);
    public static final Item PINK_PETALS_SANDWICH_BOARD = new SandwichBoardBlockItem(ModBlocks.PINK_PETALS_SANDWICH_BOARD);
    public static final Item PITCHER_PLANT_SANDWICH_BOARD = new SandwichBoardBlockItem(ModBlocks.PITCHER_PLANT_SANDWICH_BOARD);
    public static final Item POPPY_SANDWICH_BOARD = new SandwichBoardBlockItem(ModBlocks.POPPY_SANDWICH_BOARD);
    public static final Item SUNFLOWER_SANDWICH_BOARD = new SandwichBoardBlockItem(ModBlocks.SUNFLOWER_SANDWICH_BOARD);
    public static final Item TORCHFLOWER_SANDWICH_BOARD = new SandwichBoardBlockItem(ModBlocks.TORCHFLOWER_SANDWICH_BOARD);
    public static final Item TULIP_SANDWICH_BOARD = new SandwichBoardBlockItem(ModBlocks.TULIP_SANDWICH_BOARD);
    public static final Item WITHER_ROSE_SANDWICH_BOARD = new SandwichBoardBlockItem(ModBlocks.WITHER_ROSE_SANDWICH_BOARD);
    public static final Item EYEBLOSSOM_SANDWICH_BOARD = new SandwichBoardBlockItem(ModBlocks.EYEBLOSSOM_SANDWICH_BOARD);

    // 彩灯
    public static final Item STRING_LIGHTS_COLORLESS = new StringLightsBlockItem(ModBlocks.STRING_LIGHTS_COLORLESS);
    public static final Item STRING_LIGHTS_WHITE = new StringLightsBlockItem(ModBlocks.STRING_LIGHTS_WHITE);
    public static final Item STRING_LIGHTS_LIGHT_GRAY = new StringLightsBlockItem(ModBlocks.STRING_LIGHTS_LIGHT_GRAY);
    public static final Item STRING_LIGHTS_GRAY = new StringLightsBlockItem(ModBlocks.STRING_LIGHTS_GRAY);
    public static final Item STRING_LIGHTS_BLACK = new StringLightsBlockItem(ModBlocks.STRING_LIGHTS_BLACK);
    public static final Item STRING_LIGHTS_BROWN = new StringLightsBlockItem(ModBlocks.STRING_LIGHTS_BROWN);
    public static final Item STRING_LIGHTS_RED = new StringLightsBlockItem(ModBlocks.STRING_LIGHTS_RED);
    public static final Item STRING_LIGHTS_ORANGE = new StringLightsBlockItem(ModBlocks.STRING_LIGHTS_ORANGE);
    public static final Item STRING_LIGHTS_YELLOW = new StringLightsBlockItem(ModBlocks.STRING_LIGHTS_YELLOW);
    public static final Item STRING_LIGHTS_LIME = new StringLightsBlockItem(ModBlocks.STRING_LIGHTS_LIME);
    public static final Item STRING_LIGHTS_GREEN = new StringLightsBlockItem(ModBlocks.STRING_LIGHTS_GREEN);
    public static final Item STRING_LIGHTS_CYAN = new StringLightsBlockItem(ModBlocks.STRING_LIGHTS_CYAN);
    public static final Item STRING_LIGHTS_LIGHT_BLUE = new StringLightsBlockItem(ModBlocks.STRING_LIGHTS_LIGHT_BLUE);
    public static final Item STRING_LIGHTS_BLUE = new StringLightsBlockItem(ModBlocks.STRING_LIGHTS_BLUE);
    public static final Item STRING_LIGHTS_PURPLE = new StringLightsBlockItem(ModBlocks.STRING_LIGHTS_PURPLE);
    public static final Item STRING_LIGHTS_MAGENTA = new StringLightsBlockItem(ModBlocks.STRING_LIGHTS_MAGENTA);
    public static final Item STRING_LIGHTS_PINK = new StringLightsBlockItem(ModBlocks.STRING_LIGHTS_PINK);

    // 挂画
    public static final Item YSBB_PAINTING = new PaintingBlockItem(ModBlocks.YSBB_PAINTING);
    public static final Item TARTARIC_ACID_PAINTING = new PaintingBlockItem(ModBlocks.TARTARIC_ACID_PAINTING);
    public static final Item CR019_PAINTING = new PaintingBlockItem(ModBlocks.CR019_PAINTING);
    public static final Item UNKNOWN_PAINTING = new PaintingBlockItem(ModBlocks.UNKNOWN_PAINTING);
    public static final Item MASTER_MARISA_PAINTING = new PaintingBlockItem(ModBlocks.MASTER_MARISA_PAINTING);
    public static final Item SON_OF_MAN_PAINTING = new PaintingBlockItem(ModBlocks.SON_OF_MAN_PAINTING);
    public static final Item DAVID_PAINTING = new PaintingBlockItem(ModBlocks.DAVID_PAINTING);
    public static final Item GIRL_WITH_PEARL_EARRING_PAINTING = new PaintingBlockItem(ModBlocks.GIRL_WITH_PEARL_EARRING_PAINTING);
    public static final Item STARRY_NIGHT_PAINTING = new PaintingBlockItem(ModBlocks.STARRY_NIGHT_PAINTING);
    public static final Item VAN_GOGH_SELF_PORTRAIT_PAINTING = new PaintingBlockItem(ModBlocks.VAN_GOGH_SELF_PORTRAIT_PAINTING);
    public static final Item FATHER_PAINTING = new PaintingBlockItem(ModBlocks.FATHER_PAINTING);
    public static final Item GREAT_WAVE_PAINTING = new PaintingBlockItem(ModBlocks.GREAT_WAVE_PAINTING);
    public static final Item MONA_LISA_PAINTING = new PaintingBlockItem(ModBlocks.MONA_LISA_PAINTING);
    public static final Item MONDRIAN_PAINTING = new PaintingBlockItem(ModBlocks.MONDRIAN_PAINTING);
    public static final Item NIGHT_EPIPHANY_PAINTING = new PaintingBlockItem(ModBlocks.NIGHT_EPIPHANY_PAINTING);
    public static final Item DOBELRING_PAINTING = new PaintingBlockItem(ModBlocks.DOBELRING_PAINTING);

    // 吧台
    public static final Item BAR_COUNTER = new BlockItem(ModBlocks.BAR_COUNTER, new Item.Properties());
    // 人字梯
    public static final Item STEPLADDER = new BlockItem(ModBlocks.STEPLADDER, new Item.Properties());
    // 藤架
    public static final Item TRELLIS = new TooltipBlockItem(
            ModBlocks.TRELLIS,
            new Item.Properties(),
            "tooltip.kaleidoscope_tavern.trellis.1",
            "tooltip.kaleidoscope_tavern.trellis.2"
    );
    // 果盆
    public static final Item PRESSING_TUB = new BlockItem(ModBlocks.PRESSING_TUB, new Item.Properties());
    // 龙头
    public static final Item TAP = new BlockItem(ModBlocks.TAP, new Item.Properties());
    // 酒桶
    public static final Item BARREL = new BlockItem(ModBlocks.BARREL, new Item.Properties());
    // 燃烧瓶
    public static final Item MOLOTOV = new MolotovBlockItem(ModBlocks.MOLOTOV);
    // 酒柜
    public static final Item BAR_CABINET = new BlockItem(ModBlocks.BAR_CABINET, new Item.Properties());
    public static final Item GLASS_BAR_CABINET = new BlockItem(ModBlocks.GLASS_BAR_CABINET, new Item.Properties());
    public static final Item CELLAR_CABINET = new BlockItem(ModBlocks.CELLAR_CABINET, new Item.Properties());
    // 酒架
    public static final Item TILTED_RACK = new BlockItem(ModBlocks.TILTED_RACK, new Item.Properties());
    public static final Item CIRCULAR_RACK = new BlockItem(ModBlocks.CIRCULAR_RACK, new Item.Properties());
    public static final Item HOLDER = new BlockItem(ModBlocks.HOLDER, new Item.Properties());
    // 雪克杯
    public static final Item SHAKER = new ShakerItem();
    // 酒杯架
    public static final Item GLASSWARE_HOLDER = new BlockItem(ModBlocks.GLASSWARE_HOLDER, new Item.Properties());
    // 酒
    public static final Item WINE = new DrinkBlockItem(ModBlocks.WINE);
    public static final Item CHAMPAGNE = new DrinkBlockItem(ModBlocks.CHAMPAGNE);
    public static final Item VODKA = new DrinkBlockItem(ModBlocks.VODKA);
    public static final Item BRANDY = new DrinkBlockItem(ModBlocks.BRANDY);
    public static final Item CARIGNAN = new DrinkBlockItem(ModBlocks.CARIGNAN);
    public static final Item SAKURA_WINE = new DrinkBlockItem(ModBlocks.SAKURA_WINE);
    public static final Item PLUM_WINE = new DrinkBlockItem(ModBlocks.PLUM_WINE);
    public static final Item WHISKEY = new DrinkBlockItem(ModBlocks.WHISKEY);
    public static final Item ICE_WINE = new DrinkBlockItem(ModBlocks.ICE_WINE);
    public static final Item VINEGAR = new DrinkBlockItem(ModBlocks.VINEGAR);
    public static final Item POLARIS_SWEET_WHITE = new DrinkBlockItem(ModBlocks.POLARIS_SWEET_WHITE);
    public static final Item MOTHER_SNOW = new DrinkBlockItem(ModBlocks.MOTHER_SNOW);
    public static final Item SHERRY = new DrinkBlockItem(ModBlocks.SHERRY);
    public static final Item SWEET_BERRY_WINE = new DrinkBlockItem(ModBlocks.SWEET_BERRY_WINE);
    public static final Item RED_QUEEN = new DrinkBlockItem(ModBlocks.RED_QUEEN);
    public static final Item RUM = new DrinkBlockItem(ModBlocks.RUM);
    public static final Item MINERS_STAR = new DrinkBlockItem(ModBlocks.MINERS_STAR);
    public static final Item HONEY_WINE = new DrinkBlockItem(ModBlocks.HONEY_WINE);
    public static final Item MADAME_SHEXIANG = new DrinkBlockItem(ModBlocks.MADAME_SHEXIANG);
    public static final Item SUNSET_GLOW = new DrinkBlockItem(ModBlocks.SUNSET_GLOW);
    public static final Item SAUVIGNON_BLANC_DRY_WHITE = new DrinkBlockItem(ModBlocks.SAUVIGNON_BLANC_DRY_WHITE);
    public static final Item RIESLING_DRY_WHITE = new DrinkBlockItem(ModBlocks.RIESLING_DRY_WHITE);
    public static final Item LUMINOUS_BRIDE = new DrinkBlockItem(ModBlocks.LUMINOUS_BRIDE);
    public static final Item GLOWFLOWER_BREW = new DrinkBlockItem(ModBlocks.GLOWFLOWER_BREW);
    public static final Item WATERMELON_JUICE = new DrinkBlockItem(ModBlocks.WATERMELON_JUICE);

    public static void registerItems() {
        // 已存在的物品（确保全部注册）
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "grape"), GRAPE);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "ice_grape"), ICE_GRAPE);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "gold_grape"), GOLD_GRAPE);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "green_grape"), GREEN_GRAPE);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "grapevine"), GRAPEVINE);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "grape_bucket"), GRAPE_BUCKET);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "sweet_berries_bucket"), SWEET_BERRIES_BUCKET);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "glow_berries_bucket"), GLOW_BERRIES_BUCKET);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "ice_grape_bucket"), ICE_GRAPE_BUCKET);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "gold_grape_bucket"), GOLD_GRAPE_BUCKET);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "green_grape_bucket"), GREEN_GRAPE_BUCKET);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "empty_bottle"), EMPTY_BOTTLE);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "empty_glassware"), EMPTY_GLASSWARE);

        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "signature_cocktail"), SIGNATURE_COCKTAIL);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "mystery_cocktail"), MYSTERY_COCKTAIL );
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "white_lady"), WHITE_LADY);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "emerald"), EMERALD);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "brass_heart"), BRASS_HEART);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "godfather"), GODFATHER);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "grasshopper"), GRASSHOPPER);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "screwdriver"), SCREWDRIVER);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "mojito"), MOJITO);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "allium_garden"), ALLIUM_GARDEN);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "depth_charge"), DEPTH_CHARGE);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "nether_special"), NETHER_SPECIAL);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "bloody_mary"), BLOODY_MARY);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "sculk_special"), SCULK_SPECIAL);

        // 沙发
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "white_sofa"), WHITE_SOFA);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "light_gray_sofa"), LIGHT_GRAY_SOFA);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "gray_sofa"), GRAY_SOFA);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "black_sofa"), BLACK_SOFA);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "brown_sofa"), BROWN_SOFA);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "red_sofa"), RED_SOFA);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "orange_sofa"), ORANGE_SOFA);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "yellow_sofa"), YELLOW_SOFA);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "lime_sofa"), LIME_SOFA);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "green_sofa"), GREEN_SOFA);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "cyan_sofa"), CYAN_SOFA);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "light_blue_sofa"), LIGHT_BLUE_SOFA);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "blue_sofa"), BLUE_SOFA);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "purple_sofa"), PURPLE_SOFA);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "magenta_sofa"), MAGENTA_SOFA);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "pink_sofa"), PINK_SOFA);

        // 高脚凳
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "white_bar_stool"), WHITE_BAR_STOOL);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "light_gray_bar_stool"), LIGHT_GRAY_BAR_STOOL);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "gray_bar_stool"), GRAY_BAR_STOOL);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "black_bar_stool"), BLACK_BAR_STOOL);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "brown_bar_stool"), BROWN_BAR_STOOL);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "red_bar_stool"), RED_BAR_STOOL);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "orange_bar_stool"), ORANGE_BAR_STOOL);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "yellow_bar_stool"), YELLOW_BAR_STOOL);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "lime_bar_stool"), LIME_BAR_STOOL);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "green_bar_stool"), GREEN_BAR_STOOL);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "cyan_bar_stool"), CYAN_BAR_STOOL);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "light_blue_bar_stool"), LIGHT_BLUE_BAR_STOOL);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "blue_bar_stool"), BLUE_BAR_STOOL);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "purple_bar_stool"), PURPLE_BAR_STOOL);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "magenta_bar_stool"), MAGENTA_BAR_STOOL);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "pink_bar_stool"), PINK_BAR_STOOL);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "bell_pendant_lamp"), BELL_PENDANT_LAMP);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "yellow_pendant_lamp"), YELLOW_PENDANT_LAMP);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "blue_pendant_lamp"), BLUE_PENDANT_LAMP);

        // 黑板
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "chalkboard"), CHALKBOARD);
        // 香薰
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "sakura_incense"), SAKURA_INCENSE);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "pine_incense"), PINE_INCENSE);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "ginkgo_incense"), GINKGO_INCENSE);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "spore_incense"), SPORE_INCENSE);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "catnip_incense"), CATNIP_INCENSE);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "snow_incense"), SNOW_INCENSE);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "butterfly_incense"), BUTTERFLY_INCENSE);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "firefly_incense"), FIREFLY_INCENSE);
        // 桌子
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "table"), TABLE);

        // 展板
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "base_sandwich_board"), BASE_SANDWICH_BOARD);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "grass_sandwich_board"), GRASS_SANDWICH_BOARD);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "allium_sandwich_board"), ALLIUM_SANDWICH_BOARD);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "azure_bluet_sandwich_board"), AZURE_BLUET_SANDWICH_BOARD);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "cornflower_sandwich_board"), CORNFLOWER_SANDWICH_BOARD);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "orchid_sandwich_board"), ORCHID_SANDWICH_BOARD);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "peony_sandwich_board"), PEONY_SANDWICH_BOARD);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "pink_petals_sandwich_board"), PINK_PETALS_SANDWICH_BOARD);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "pitcher_plant_sandwich_board"), PITCHER_PLANT_SANDWICH_BOARD);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "poppy_sandwich_board"), POPPY_SANDWICH_BOARD);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "sunflower_sandwich_board"), SUNFLOWER_SANDWICH_BOARD);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "torchflower_sandwich_board"), TORCHFLOWER_SANDWICH_BOARD);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "tulip_sandwich_board"), TULIP_SANDWICH_BOARD);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "wither_rose_sandwich_board"), WITHER_ROSE_SANDWICH_BOARD);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "eyeblossom_sandwich_board"), EYEBLOSSOM_SANDWICH_BOARD);

        // 彩灯
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "string_lights_colorless"), STRING_LIGHTS_COLORLESS);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "string_lights_white"), STRING_LIGHTS_WHITE);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "string_lights_light_gray"), STRING_LIGHTS_LIGHT_GRAY);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "string_lights_gray"), STRING_LIGHTS_GRAY);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "string_lights_black"), STRING_LIGHTS_BLACK);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "string_lights_brown"), STRING_LIGHTS_BROWN);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "string_lights_red"), STRING_LIGHTS_RED);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "string_lights_orange"), STRING_LIGHTS_ORANGE);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "string_lights_yellow"), STRING_LIGHTS_YELLOW);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "string_lights_lime"), STRING_LIGHTS_LIME);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "string_lights_green"), STRING_LIGHTS_GREEN);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "string_lights_cyan"), STRING_LIGHTS_CYAN);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "string_lights_light_blue"), STRING_LIGHTS_LIGHT_BLUE);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "string_lights_blue"), STRING_LIGHTS_BLUE);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "string_lights_purple"), STRING_LIGHTS_PURPLE);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "string_lights_magenta"), STRING_LIGHTS_MAGENTA);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "string_lights_pink"), STRING_LIGHTS_PINK);

        // 挂画
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "ysbb_painting"), YSBB_PAINTING);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "tartaric_acid_painting"), TARTARIC_ACID_PAINTING);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "cr019_painting"), CR019_PAINTING);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "unknown_painting"), UNKNOWN_PAINTING);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "master_marisa_painting"), MASTER_MARISA_PAINTING);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "son_of_man_painting"), SON_OF_MAN_PAINTING);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "david_painting"), DAVID_PAINTING);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "girl_with_pearl_earring_painting"), GIRL_WITH_PEARL_EARRING_PAINTING);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "starry_night_painting"), STARRY_NIGHT_PAINTING);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "van_gogh_self_portrait_painting"), VAN_GOGH_SELF_PORTRAIT_PAINTING);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "father_painting"), FATHER_PAINTING);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "great_wave_painting"), GREAT_WAVE_PAINTING);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "mona_lisa_painting"), MONA_LISA_PAINTING);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "mondrian_painting"), MONDRIAN_PAINTING);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "night_epiphany_painting"), NIGHT_EPIPHANY_PAINTING);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "dobelring_painting"), DOBELRING_PAINTING);

        // 其他方块物品
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "bar_counter"), BAR_COUNTER);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "stepladder"), STEPLADDER);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "trellis"), TRELLIS);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "pressing_tub"), PRESSING_TUB);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "tap"), TAP);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "barrel"), BARREL);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "molotov"), MOLOTOV);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "bar_cabinet"), BAR_CABINET);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "glass_bar_cabinet"), GLASS_BAR_CABINET);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "cellar_cabinet"), CELLAR_CABINET);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "tilted_rack"), TILTED_RACK);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "circular_rack"), CIRCULAR_RACK);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "holder"), HOLDER);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "shaker"), SHAKER);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "glassware_holder"), GLASSWARE_HOLDER);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "wine"), WINE);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "champagne"), CHAMPAGNE);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "vodka"), VODKA);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "brandy"), BRANDY);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "carignan"), CARIGNAN);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "sakura_wine"), SAKURA_WINE);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "plum_wine"), PLUM_WINE);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "whiskey"), WHISKEY);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "ice_wine"), ICE_WINE);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "vinegar"), VINEGAR);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "polaris_sweet_white"), POLARIS_SWEET_WHITE);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "honey_wine"), HONEY_WINE);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "red_queen"), RED_QUEEN);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "sherry"), SHERRY);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "mother_snow"), MOTHER_SNOW);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "rum"), RUM);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "sweet_berry_wine"), SWEET_BERRY_WINE);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "miners_star"), MINERS_STAR);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "madame_shexiang"), MADAME_SHEXIANG);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "sauvignon_blanc_dry_white"), SAUVIGNON_BLANC_DRY_WHITE);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "watermelon_juice"), WATERMELON_JUICE);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "sunset_glow"), SUNSET_GLOW);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "riesling_dry_white"), RIESLING_DRY_WHITE);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "luminous_bride"), LUMINOUS_BRIDE);
        Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "glowflower_brew"), GLOWFLOWER_BREW);

        CompostingChanceRegistry.INSTANCE.add(GRAPEVINE, 0.25F);
        CompostingChanceRegistry.INSTANCE.add(GRAPE, 0.5F);
        CompostingChanceRegistry.INSTANCE.add(ICE_GRAPE, 0.5F);
        CompostingChanceRegistry.INSTANCE.add(GOLD_GRAPE, 0.5F);
        CompostingChanceRegistry.INSTANCE.add(GREEN_GRAPE, 0.5F);
        VillagerInteractionRegistries.registerCompostable(GRAPEVINE);
        VillagerInteractionRegistries.registerCompostable(GRAPE);
        VillagerInteractionRegistries.registerCompostable(ICE_GRAPE);
        VillagerInteractionRegistries.registerCompostable(GOLD_GRAPE);
        VillagerInteractionRegistries.registerCompostable(GREEN_GRAPE);
    }
}
