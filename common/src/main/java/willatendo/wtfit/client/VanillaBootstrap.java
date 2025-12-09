package willatendo.wtfit.client;

import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.SmithingTemplateItem;
import net.minecraft.world.level.block.Blocks;
import willatendo.wtfit.api.*;
import willatendo.wtfit.platform.WTFITModloaderHelper;
import willatendo.wtfit.server.utils.WTFITUtils;

public final class VanillaBootstrap {
    public static final ResourceEfficiency WOOD = EfficiencyRegistries.registerResourceEfficiency(WTFITUtils.mc("wood"), WTFITModloaderHelper.INSTANCE::needsWoodTool);
    public static final ResourceEfficiency STONE = EfficiencyRegistries.registerResourceEfficiency(WTFITUtils.mc("stone"), blockState -> blockState.is(BlockTags.NEEDS_STONE_TOOL));
    public static final ResourceEfficiency IRON = EfficiencyRegistries.registerResourceEfficiency(WTFITUtils.mc("iron"), blockState -> blockState.is(BlockTags.NEEDS_IRON_TOOL));
    public static final ResourceEfficiency GOLD = EfficiencyRegistries.registerResourceEfficiency(WTFITUtils.mc("gold"), WTFITModloaderHelper.INSTANCE::needsGoldTool);
    public static final ResourceEfficiency DIAMOND = EfficiencyRegistries.registerResourceEfficiency(WTFITUtils.mc("diamond"), blockState -> blockState.is(BlockTags.NEEDS_DIAMOND_TOOL));
    public static final ResourceEfficiency NETHERITE = EfficiencyRegistries.registerResourceEfficiency(WTFITUtils.mc("netherite"), WTFITModloaderHelper.INSTANCE::needsNetheriteTool);
    public static final ResourceEfficiency ANY = EfficiencyRegistries.registerResourceEfficiency(WTFITUtils.mc("any"), blockState -> true);

    public static final ToolEfficiency SWORD = EfficiencyRegistries.registerToolEfficiency(WTFITUtils.mc("sword"), blockState -> blockState.is(BlockTags.SWORD_EFFICIENT));
    public static final ToolEfficiency PICKAXE = EfficiencyRegistries.registerToolEfficiency(WTFITUtils.mc("pickaxe"), blockState -> blockState.is(BlockTags.MINEABLE_WITH_PICKAXE));
    public static final ToolEfficiency AXE = EfficiencyRegistries.registerToolEfficiency(WTFITUtils.mc("axe"), blockState -> blockState.is(BlockTags.MINEABLE_WITH_AXE));
    public static final ToolEfficiency SHOVEL = EfficiencyRegistries.registerToolEfficiency(WTFITUtils.mc("shovel"), blockState -> blockState.is(BlockTags.MINEABLE_WITH_SHOVEL));
    public static final ToolEfficiency HOE = EfficiencyRegistries.registerToolEfficiency(WTFITUtils.mc("hoe"), blockState -> blockState.is(BlockTags.MINEABLE_WITH_HOE));
    public static final ToolEfficiency SHEARS = EfficiencyRegistries.registerToolEfficiency(WTFITUtils.mc("shears"), blockState -> blockState.is(BlockTags.LEAVES) || blockState.is(Blocks.COBWEB) || blockState.is(Blocks.SHORT_GRASS) || blockState.is(Blocks.FERN) || blockState.is(Blocks.DEAD_BUSH) || blockState.is(Blocks.HANGING_ROOTS) || blockState.is(Blocks.VINE) || blockState.is(Blocks.TRIPWIRE) || blockState.is(BlockTags.WOOL));

    public static void initVanilla() {
        Tools.registerItemStack(VanillaBootstrap.SWORD, VanillaBootstrap.WOOD, () -> new ItemStack(Items.WOODEN_SWORD));
        Tools.registerItemStack(VanillaBootstrap.SWORD, VanillaBootstrap.STONE, () -> new ItemStack(Items.STONE_SWORD));
        Tools.registerItemStack(VanillaBootstrap.SWORD, VanillaBootstrap.IRON, () -> new ItemStack(Items.IRON_SWORD));
        Tools.registerItemStack(VanillaBootstrap.SWORD, VanillaBootstrap.GOLD, () -> new ItemStack(Items.GOLDEN_SWORD));
        Tools.registerItemStack(VanillaBootstrap.SWORD, VanillaBootstrap.DIAMOND, () -> new ItemStack(Items.DIAMOND_SWORD));
        Tools.registerItemStack(VanillaBootstrap.SWORD, VanillaBootstrap.NETHERITE, () -> new ItemStack(Items.NETHERITE_SWORD));
        Tools.registerSprite(VanillaBootstrap.SWORD, VanillaBootstrap.ANY, SmithingTemplateItem.EMPTY_SLOT_SWORD);

        Tools.registerItemStack(VanillaBootstrap.PICKAXE, VanillaBootstrap.WOOD, () -> new ItemStack(Items.WOODEN_PICKAXE));
        Tools.registerItemStack(VanillaBootstrap.PICKAXE, VanillaBootstrap.STONE, () -> new ItemStack(Items.STONE_PICKAXE));
        Tools.registerItemStack(VanillaBootstrap.PICKAXE, VanillaBootstrap.IRON, () -> new ItemStack(Items.IRON_PICKAXE));
        Tools.registerItemStack(VanillaBootstrap.PICKAXE, VanillaBootstrap.GOLD, () -> new ItemStack(Items.GOLDEN_PICKAXE));
        Tools.registerItemStack(VanillaBootstrap.PICKAXE, VanillaBootstrap.DIAMOND, () -> new ItemStack(Items.DIAMOND_PICKAXE));
        Tools.registerItemStack(VanillaBootstrap.PICKAXE, VanillaBootstrap.NETHERITE, () -> new ItemStack(Items.NETHERITE_PICKAXE));
        Tools.registerSprite(VanillaBootstrap.PICKAXE, VanillaBootstrap.ANY, SmithingTemplateItem.EMPTY_SLOT_PICKAXE);

        Tools.registerItemStack(VanillaBootstrap.AXE, VanillaBootstrap.WOOD, () -> new ItemStack(Items.WOODEN_AXE));
        Tools.registerItemStack(VanillaBootstrap.AXE, VanillaBootstrap.STONE, () -> new ItemStack(Items.STONE_AXE));
        Tools.registerItemStack(VanillaBootstrap.AXE, VanillaBootstrap.IRON, () -> new ItemStack(Items.IRON_AXE));
        Tools.registerItemStack(VanillaBootstrap.AXE, VanillaBootstrap.GOLD, () -> new ItemStack(Items.GOLDEN_AXE));
        Tools.registerItemStack(VanillaBootstrap.AXE, VanillaBootstrap.DIAMOND, () -> new ItemStack(Items.DIAMOND_AXE));
        Tools.registerItemStack(VanillaBootstrap.AXE, VanillaBootstrap.NETHERITE, () -> new ItemStack(Items.NETHERITE_AXE));
        Tools.registerSprite(VanillaBootstrap.AXE, VanillaBootstrap.ANY, SmithingTemplateItem.EMPTY_SLOT_AXE);

        Tools.registerItemStack(VanillaBootstrap.SHOVEL, VanillaBootstrap.WOOD, () -> new ItemStack(Items.WOODEN_SHOVEL));
        Tools.registerItemStack(VanillaBootstrap.SHOVEL, VanillaBootstrap.STONE, () -> new ItemStack(Items.STONE_SHOVEL));
        Tools.registerItemStack(VanillaBootstrap.SHOVEL, VanillaBootstrap.IRON, () -> new ItemStack(Items.IRON_SHOVEL));
        Tools.registerItemStack(VanillaBootstrap.SHOVEL, VanillaBootstrap.GOLD, () -> new ItemStack(Items.GOLDEN_SHOVEL));
        Tools.registerItemStack(VanillaBootstrap.SHOVEL, VanillaBootstrap.DIAMOND, () -> new ItemStack(Items.DIAMOND_SHOVEL));
        Tools.registerItemStack(VanillaBootstrap.SHOVEL, VanillaBootstrap.NETHERITE, () -> new ItemStack(Items.NETHERITE_SHOVEL));
        Tools.registerSprite(VanillaBootstrap.SHOVEL, VanillaBootstrap.ANY, SmithingTemplateItem.EMPTY_SLOT_SHOVEL);

        Tools.registerItemStack(VanillaBootstrap.HOE, VanillaBootstrap.WOOD, () -> new ItemStack(Items.WOODEN_HOE));
        Tools.registerItemStack(VanillaBootstrap.HOE, VanillaBootstrap.STONE, () -> new ItemStack(Items.STONE_HOE));
        Tools.registerItemStack(VanillaBootstrap.HOE, VanillaBootstrap.IRON, () -> new ItemStack(Items.IRON_HOE));
        Tools.registerItemStack(VanillaBootstrap.HOE, VanillaBootstrap.GOLD, () -> new ItemStack(Items.GOLDEN_HOE));
        Tools.registerItemStack(VanillaBootstrap.HOE, VanillaBootstrap.DIAMOND, () -> new ItemStack(Items.DIAMOND_HOE));
        Tools.registerItemStack(VanillaBootstrap.HOE, VanillaBootstrap.NETHERITE, () -> new ItemStack(Items.NETHERITE_HOE));
        Tools.registerSprite(VanillaBootstrap.HOE, VanillaBootstrap.ANY, SmithingTemplateItem.EMPTY_SLOT_HOE);

        Tools.registerSprite(VanillaBootstrap.SHEARS, VanillaBootstrap.ANY, WTFITUtils.resource("container/slot/shears"));

        BlockOverrides.registerIconOverride(Blocks.POTTED_TORCHFLOWER, new ItemStack(Items.FLOWER_POT));
        BlockOverrides.registerIconOverride(Blocks.POTTED_OAK_SAPLING, new ItemStack(Items.FLOWER_POT));
        BlockOverrides.registerIconOverride(Blocks.POTTED_SPRUCE_SAPLING, new ItemStack(Items.FLOWER_POT));
        BlockOverrides.registerIconOverride(Blocks.POTTED_BIRCH_SAPLING, new ItemStack(Items.FLOWER_POT));
        BlockOverrides.registerIconOverride(Blocks.POTTED_JUNGLE_SAPLING, new ItemStack(Items.FLOWER_POT));
        BlockOverrides.registerIconOverride(Blocks.POTTED_ACACIA_SAPLING, new ItemStack(Items.FLOWER_POT));
        BlockOverrides.registerIconOverride(Blocks.POTTED_CHERRY_SAPLING, new ItemStack(Items.FLOWER_POT));
        BlockOverrides.registerIconOverride(Blocks.POTTED_DARK_OAK_SAPLING, new ItemStack(Items.FLOWER_POT));
        BlockOverrides.registerIconOverride(Blocks.POTTED_PALE_OAK_SAPLING, new ItemStack(Items.FLOWER_POT));
        BlockOverrides.registerIconOverride(Blocks.POTTED_MANGROVE_PROPAGULE, new ItemStack(Items.FLOWER_POT));
        BlockOverrides.registerIconOverride(Blocks.POTTED_FERN, new ItemStack(Items.FLOWER_POT));
        BlockOverrides.registerIconOverride(Blocks.POTTED_DANDELION, new ItemStack(Items.FLOWER_POT));
        BlockOverrides.registerIconOverride(Blocks.POTTED_POPPY, new ItemStack(Items.FLOWER_POT));
        BlockOverrides.registerIconOverride(Blocks.POTTED_BLUE_ORCHID, new ItemStack(Items.FLOWER_POT));
        BlockOverrides.registerIconOverride(Blocks.POTTED_ALLIUM, new ItemStack(Items.FLOWER_POT));
        BlockOverrides.registerIconOverride(Blocks.POTTED_AZURE_BLUET, new ItemStack(Items.FLOWER_POT));
        BlockOverrides.registerIconOverride(Blocks.POTTED_RED_TULIP, new ItemStack(Items.FLOWER_POT));
        BlockOverrides.registerIconOverride(Blocks.POTTED_ORANGE_TULIP, new ItemStack(Items.FLOWER_POT));
        BlockOverrides.registerIconOverride(Blocks.POTTED_WHITE_TULIP, new ItemStack(Items.FLOWER_POT));
        BlockOverrides.registerIconOverride(Blocks.POTTED_PINK_TULIP, new ItemStack(Items.FLOWER_POT));
        BlockOverrides.registerIconOverride(Blocks.POTTED_OXEYE_DAISY, new ItemStack(Items.FLOWER_POT));
        BlockOverrides.registerIconOverride(Blocks.POTTED_CORNFLOWER, new ItemStack(Items.FLOWER_POT));
        BlockOverrides.registerIconOverride(Blocks.POTTED_LILY_OF_THE_VALLEY, new ItemStack(Items.FLOWER_POT));
        BlockOverrides.registerIconOverride(Blocks.POTTED_WITHER_ROSE, new ItemStack(Items.FLOWER_POT));
        BlockOverrides.registerIconOverride(Blocks.POTTED_RED_MUSHROOM, new ItemStack(Items.FLOWER_POT));
        BlockOverrides.registerIconOverride(Blocks.POTTED_BROWN_MUSHROOM, new ItemStack(Items.FLOWER_POT));
        BlockOverrides.registerIconOverride(Blocks.POTTED_DEAD_BUSH, new ItemStack(Items.FLOWER_POT));
        BlockOverrides.registerIconOverride(Blocks.POTTED_BAMBOO, new ItemStack(Items.FLOWER_POT));
        BlockOverrides.registerIconOverride(Blocks.POTTED_CRIMSON_FUNGUS, new ItemStack(Items.FLOWER_POT));
        BlockOverrides.registerIconOverride(Blocks.POTTED_WARPED_FUNGUS, new ItemStack(Items.FLOWER_POT));
        BlockOverrides.registerIconOverride(Blocks.POTTED_CRIMSON_ROOTS, new ItemStack(Items.FLOWER_POT));
        BlockOverrides.registerIconOverride(Blocks.POTTED_WARPED_ROOTS, new ItemStack(Items.FLOWER_POT));
        BlockOverrides.registerIconOverride(Blocks.POTTED_AZALEA, new ItemStack(Items.FLOWER_POT));
        BlockOverrides.registerIconOverride(Blocks.POTTED_FLOWERING_AZALEA, new ItemStack(Items.FLOWER_POT));
        BlockOverrides.registerIconOverride(Blocks.POTTED_OPEN_EYEBLOSSOM, new ItemStack(Items.FLOWER_POT));
        BlockOverrides.registerIconOverride(Blocks.POTTED_CLOSED_EYEBLOSSOM, new ItemStack(Items.FLOWER_POT));
        BlockOverrides.registerIconOverride(Blocks.POTTED_CACTUS, new ItemStack(Items.FLOWER_POT));

        BlockOverrides.registerIconOverride(Blocks.CANDLE_CAKE, new ItemStack(Items.CAKE));
        BlockOverrides.registerIconOverride(Blocks.RED_CANDLE_CAKE, new ItemStack(Items.CAKE));
        BlockOverrides.registerIconOverride(Blocks.WHITE_CANDLE_CAKE, new ItemStack(Items.CAKE));
        BlockOverrides.registerIconOverride(Blocks.ORANGE_CANDLE_CAKE, new ItemStack(Items.CAKE));
        BlockOverrides.registerIconOverride(Blocks.MAGENTA_CANDLE_CAKE, new ItemStack(Items.CAKE));
        BlockOverrides.registerIconOverride(Blocks.LIGHT_BLUE_CANDLE_CAKE, new ItemStack(Items.CAKE));
        BlockOverrides.registerIconOverride(Blocks.YELLOW_CANDLE_CAKE, new ItemStack(Items.CAKE));
        BlockOverrides.registerIconOverride(Blocks.LIME_CANDLE_CAKE, new ItemStack(Items.CAKE));
        BlockOverrides.registerIconOverride(Blocks.PINK_CANDLE_CAKE, new ItemStack(Items.CAKE));
        BlockOverrides.registerIconOverride(Blocks.GRAY_CANDLE_CAKE, new ItemStack(Items.CAKE));
        BlockOverrides.registerIconOverride(Blocks.LIGHT_GRAY_CANDLE_CAKE, new ItemStack(Items.CAKE));
        BlockOverrides.registerIconOverride(Blocks.CYAN_CANDLE_CAKE, new ItemStack(Items.CAKE));
        BlockOverrides.registerIconOverride(Blocks.PURPLE_CANDLE_CAKE, new ItemStack(Items.CAKE));
        BlockOverrides.registerIconOverride(Blocks.BLUE_CANDLE_CAKE, new ItemStack(Items.CAKE));
        BlockOverrides.registerIconOverride(Blocks.BROWN_CANDLE_CAKE, new ItemStack(Items.CAKE));
        BlockOverrides.registerIconOverride(Blocks.GREEN_CANDLE_CAKE, new ItemStack(Items.CAKE));
        BlockOverrides.registerIconOverride(Blocks.RED_CANDLE_CAKE, new ItemStack(Items.CAKE));
        BlockOverrides.registerIconOverride(Blocks.BLACK_CANDLE_CAKE, new ItemStack(Items.CAKE));

        BlockOverrides.registerIconOverride(Blocks.PISTON_HEAD, new ItemStack(Items.PISTON));

        BlockOverrides.registerIconOverride(Blocks.TALL_SEAGRASS, new ItemStack(Items.SEAGRASS));
        BlockOverrides.registerIconOverride(Blocks.KELP_PLANT, new ItemStack(Items.KELP));
    }
}
