package willatendo.wtfit.platform;

import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.world.level.block.state.BlockState;

public class WTFITFabricHelper implements WTFITModloaderHelper {
    @Override
    public String getModName(String modId) {
        return FabricLoader.getInstance().getModContainer(modId).get().getMetadata().getName();
    }

    @Override
    public boolean needsWoodTool(BlockState blockState) {
        return false;
    }

    @Override
    public boolean needsGoldTool(BlockState blockState) {
        return false;
    }

    @Override
    public boolean needsNetheriteTool(BlockState blockState) {
        return false;
    }
}
