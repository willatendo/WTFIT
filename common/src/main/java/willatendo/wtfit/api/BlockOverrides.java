package willatendo.wtfit.api;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;

import java.util.HashMap;
import java.util.Map;

public final class BlockOverrides {
    private static final Map<Block, ItemStack> ICON_OVERRIDE = new HashMap<>();

    public static void registerIconOverride(Block block, ItemStack itemStack) {
        ICON_OVERRIDE.put(block, itemStack);
    }

    public static ItemStack overrideIconOrDefault(Block block) {
        return ICON_OVERRIDE.getOrDefault(block, new ItemStack(block.asItem()));
    }
}
