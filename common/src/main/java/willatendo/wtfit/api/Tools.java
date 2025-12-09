package willatendo.wtfit.api;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import org.apache.commons.lang3.tuple.Pair;
import willatendo.wtfit.client.VanillaBootstrap;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

public final class Tools {
    private static final Map<Pair<ToolEfficiency, ResourceEfficiency>, DrawTool> EFFICIENCY_TO_TOOL = new HashMap<>();

    public static void registerItemStack(ToolEfficiency toolEfficiency, ResourceEfficiency resourceEfficiency, Supplier<ItemStack> toolItemStack) {
        EFFICIENCY_TO_TOOL.put(Pair.of(toolEfficiency, resourceEfficiency), (guiGraphics, x, y) -> guiGraphics.renderItem(toolItemStack.get(), x, y));
    }

    public static void registerSprite(ToolEfficiency toolEfficiency, ResourceEfficiency resourceEfficiency, ResourceLocation sprite) {
        EFFICIENCY_TO_TOOL.put(Pair.of(toolEfficiency, resourceEfficiency), (guiGraphics, x, y) -> guiGraphics.blitSprite(RenderType::guiTextured, sprite, x, y, 16, 16));
    }

    public static boolean has(ToolEfficiency toolEfficiency, ResourceEfficiency resourceEfficiency) {
        return EFFICIENCY_TO_TOOL.containsKey(Pair.of(toolEfficiency, resourceEfficiency));
    }

    public static DrawTool get(ToolEfficiency toolEfficiency, ResourceEfficiency resourceEfficiency) {
        return EFFICIENCY_TO_TOOL.get(Pair.of(toolEfficiency, resourceEfficiency));
    }

    public interface DrawTool {
        void drawTool(GuiGraphics guiGraphics, int x, int y);
    }

    public static List<ToolEfficiency> applyTools(BlockState blockState) {
        List<ToolEfficiency> efficiencies = new ArrayList<>();
        for (ResourceLocation resourceLocation : EfficiencyRegistries.toolEfficiencies()) {
            if (EfficiencyRegistries.getToolEfficiencyApplication(resourceLocation).apply(blockState)) {
                efficiencies.add(EfficiencyRegistries.getToolEfficiency(resourceLocation));
            }
        }
        return efficiencies;
    }

    public static ResourceEfficiency applyResources(BlockState blockState) {
        for (ResourceLocation resourceLocation : EfficiencyRegistries.resourceEfficiencies()) {
            if (EfficiencyRegistries.getResourceEfficiencyApplication(resourceLocation).apply(blockState)) {
                return EfficiencyRegistries.getResourceEfficiency(resourceLocation);
            }
        }
        return blockState.requiresCorrectToolForDrops() ? VanillaBootstrap.WOOD : VanillaBootstrap.ANY;
    }
}
