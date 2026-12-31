package com.beiwu.aspectzoomer.client;

import com.beiwu.aspectzoomer.config.AspectZoomerConfig;
import com.leclowndu93150.thaumaturge.api.aspect.IAspect;
import com.leclowndu93150.thaumaturge.client.render.aspect.AspectTagRenderer;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.core.Holder;
import net.minecraft.world.item.ItemStack;

public final class ZoomPreviewOverlay {
    private static final int MARGIN = 8;
    private static final float ICON_Z = 300.0F;

    private ZoomPreviewOverlay() {
    }

    public static void renderOnItem(GuiGraphics graphics, ItemStack stack) {
        if (!AspectZoomerConfig.ENABLED.get()) return;
        float alpha = AspectZoomerConfig.ALPHA.get().floatValue();
        if (alpha <= 0) return;
        var aspect = ContainerOverlayHandler.firstAspect(stack);
        if (aspect == null) return;
        ContainerOverlayHandler.draw(graphics, 0, 0, aspect, alpha,
                AspectZoomerConfig.SCALE.get().floatValue(), AspectZoomerConfig.POSITION.get());
    }

    public static void render(GuiGraphics graphics, int areaX, int areaY, int areaWidth, int areaHeight, ItemStack stack) {
        if (!AspectZoomerConfig.ENABLED.get()) return;
        float alpha = AspectZoomerConfig.ALPHA.get().floatValue();
        if (alpha <= 0.0F) return;
        Holder<IAspect> aspect = ContainerOverlayHandler.firstAspect(stack);
        if (aspect == null) return;
        float scale = AspectZoomerConfig.SCALE.get().floatValue();
        int size = Math.max(16, Math.min(64, Math.round(16.0F * scale * 5.0F)));
        if (areaWidth < size + MARGIN * 2 || areaHeight < size + MARGIN * 2) return;
        int x = areaX + areaWidth - MARGIN - size;
        int y = areaY + MARGIN;
        PoseStack pose = graphics.pose();
        pose.pushPose();
        pose.translate(x, y, ICON_Z);
        pose.scale(size / 16.0F, size / 16.0F, 1.0F);
        AspectTagRenderer.render(graphics, 0, 0, aspect, 0.0F, 0, alpha, false);
        pose.popPose();
    }
}
