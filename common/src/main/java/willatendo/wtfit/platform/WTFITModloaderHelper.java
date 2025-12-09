package willatendo.wtfit.platform;

import net.minecraft.world.level.block.state.BlockState;
import willatendo.simplelibrary.server.util.SimpleUtils;

public interface WTFITModloaderHelper {
    WTFITModloaderHelper INSTANCE = SimpleUtils.loadModloaderHelper(WTFITModloaderHelper.class);

    String getModName(String modId);

    boolean needsWoodTool(BlockState blockState);

    boolean needsGoldTool(BlockState blockState);

    boolean needsNetheriteTool(BlockState blockState);
}
