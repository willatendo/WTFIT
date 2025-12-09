package willatendo.wtfit.client;

import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.LayeredDraw;
import net.minecraft.client.gui.screens.inventory.tooltip.TooltipRenderUtil;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import willatendo.wtfit.api.BlockOverrides;
import willatendo.wtfit.api.ResourceEfficiency;
import willatendo.wtfit.api.ToolEfficiency;
import willatendo.wtfit.api.Tools;
import willatendo.wtfit.platform.WTFITModloaderHelper;

import java.util.List;

public class WhatTheFuckIsThatLayer implements LayeredDraw.Layer {
    private static final ResourceLocation BAR_BACKGROUND = ResourceLocation.withDefaultNamespace("boss_bar/red_background");
    private static final ResourceLocation BAR_PROGRESS = ResourceLocation.withDefaultNamespace("boss_bar/red_progress");

    @Override
    public void render(GuiGraphics guiGraphics, DeltaTracker deltaTracker) {
        Minecraft minecraft = Minecraft.getInstance();
        if (!minecraft.options.hideGui) {
            HitResult hitResult = minecraft.hitResult;
            if (hitResult != null && hitResult.getType() != HitResult.Type.MISS) {
                Font font = minecraft.font;
                if (hitResult instanceof BlockHitResult blockHitResult) {
                    BlockState blockState = minecraft.level.getBlockState(blockHitResult.getBlockPos());
                    ItemStack itemStack = BlockOverrides.overrideIconOrDefault(blockState.getBlock());
                    if (!itemStack.isEmpty()) {
                        List<ToolEfficiency> toolEfficiencies = Tools.applyTools(blockState);
                        String namespace = WTFITModloaderHelper.INSTANCE.getModName(BuiltInRegistries.ITEM.getKey(itemStack.getItem()).getNamespace());

                        this.renderWTF(guiGraphics, font, itemStack, itemStack.getHoverName(), namespace, toolEfficiencies.size() * (16 + 5), 0, (fullWidth, leftPos, drawnLeftPos, topPos, drawnTopPos) -> {
                            ResourceEfficiency resourceEfficiency = Tools.applyResources(blockState);

                            for (int i = 0; i < toolEfficiencies.size(); i++) {
                                if (Tools.has(toolEfficiencies.get(i), resourceEfficiency)) {
                                    Tools.get(toolEfficiencies.get(i), resourceEfficiency).drawTool(guiGraphics, drawnLeftPos + 5 + (i * (16 + 5)), 6);
                                }
                            }
                        });
                    }
                } else if (hitResult instanceof EntityHitResult entityHitResult) {
                    Entity entity = entityHitResult.getEntity();
                    String namespace = WTFITModloaderHelper.INSTANCE.getModName(BuiltInRegistries.ENTITY_TYPE.getKey(entity.getType()).getNamespace());
                    ItemStack spawnEggItemStack = entity.getPickResult();
                    if (spawnEggItemStack == null) {
                        spawnEggItemStack = new ItemStack(Items.BARRIER);
                    }
                    this.renderWTF(guiGraphics, font, spawnEggItemStack, entity.getDisplayName(), namespace, 0, 5, (fullWidth, leftPos, drawnLeftPos, topPos, drawnTopPos) -> {
                        if (entity instanceof LivingEntity livingEntity) {
                            this.drawBar(guiGraphics, drawnTopPos + 2, fullWidth, Mth.clamp(livingEntity.getHealth() / livingEntity.getMaxHealth(), 0.0F, 1.0F));
                        }
                    });
                }
            }
        }
    }

    private void renderWTF(GuiGraphics guiGraphics, Font font, ItemStack displayItemStack, Component name, String modName, int extraWidth, int extraHeight, DrawExtra drawExtra) {
        int nameWidth = font.width(name);
        int nameSpaceWidth = font.width(modName);
        int requiredWidth = Math.max(nameWidth, nameSpaceWidth);
        int requiredHeight = (font.lineHeight * 2);
        int screenCenter = guiGraphics.guiWidth() / 2;

        int fullWidth = requiredWidth + 21 + extraWidth;
        int fullHeight = requiredHeight + extraHeight;

        int leftPos = screenCenter - (fullWidth / 2);
        int topPos = 5;
        TooltipRenderUtil.renderTooltipBackground(guiGraphics, leftPos, topPos, fullWidth, fullHeight, 0, null);

        guiGraphics.renderItem(displayItemStack, leftPos, topPos + 1);
        guiGraphics.drawCenteredString(font, name, leftPos + (requiredWidth / 2) + 21, topPos, 16777215);
        guiGraphics.drawCenteredString(font, modName, leftPos + (requiredWidth / 2) + 21, topPos + 11, 5592575);
        drawExtra.drawExtra(fullWidth, leftPos, leftPos + requiredWidth + 21, topPos, topPos + requiredHeight);
    }

    private void drawBar(GuiGraphics guiGraphics, int y, int width, float health) {
        int finalWidth = Math.min(width, 182);
        int x = (guiGraphics.guiWidth() / 2) - (finalWidth / 2);
        guiGraphics.blitSprite(RenderType::guiTextured, BAR_BACKGROUND, 182, 5, 0, 0, x, y, finalWidth - 4, 5);
        guiGraphics.blitSprite(RenderType::guiTextured, BAR_BACKGROUND, 182, 5, 178, 0, x + finalWidth - 4, y, 4, 5);
        int progress = Mth.lerpDiscrete(health, 0, finalWidth);
        if (progress > 0) {
            this.drawBar(guiGraphics, x, y, progress, finalWidth, BAR_PROGRESS);
        }
    }

    private void drawBar(GuiGraphics guiGraphics, int x, int y, int progress, int finalWidth, ResourceLocation barProgressSprites) {
        boolean finalStretch = progress > finalWidth - 4;
        guiGraphics.blitSprite(RenderType::guiTextured, barProgressSprites, 182, 5, 0, 0, x, y, finalStretch ? finalWidth - 4 : progress, 5);
        if (finalStretch) {
            int finalProgress = (progress + 4) - finalWidth;
            guiGraphics.blitSprite(RenderType::guiTextured, barProgressSprites, 182, 5, 178, 0, x + finalWidth - 4, y, finalProgress, 5);
        }
    }

    @FunctionalInterface
    interface DrawExtra {
        void drawExtra(int fullWidth, int leftPos, int drawnLeftPos, int topPos, int drawnTopPos);
    }
}
