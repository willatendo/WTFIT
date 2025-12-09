package willatendo.wtfit.platform;

import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.common.Tags;

public class WTFITNeoforgeHelper implements WTFITModloaderHelper {
    @Override
    public String getModName(String modId) {
        return ModList.get().getModContainerById(modId).get().getModInfo().getDisplayName();
    }

    @Override
    public boolean needsWoodTool(BlockState blockState) {
        return blockState.is(Tags.Blocks.NEEDS_WOOD_TOOL);
    }

    @Override
    public boolean needsGoldTool(BlockState blockState) {
        return blockState.is(Tags.Blocks.NEEDS_GOLD_TOOL);
    }

    @Override
    public boolean needsNetheriteTool(BlockState blockState) {
        return blockState.is(Tags.Blocks.NEEDS_NETHERITE_TOOL);
    }
}
