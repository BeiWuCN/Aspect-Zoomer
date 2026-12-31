package com.beiwu.aspectzoomer.client;

import com.beiwu.aspectzoomer.config.AspectZoomerConfig;
import com.leclowndu93150.thaumaturge.api.aspect.IAspect;
import com.leclowndu93150.thaumaturge.client.render.aspect.AspectTagRenderer;
import org.joml.Matrix3x2fStack;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.core.Holder;
import net.minecraft.world.item.ItemStack;

public final class ZoomPreviewOverlay {
    private static final int MARGIN = 8;

    private ZoomPreviewOverlay() {
    }

    public static void renderOnItem(GuiGraphicsExtractor graphics, ItemStack stack, float x, float y,
            float width, float height, float opacity) {
        if (!AspectZoomerConfig.ENABLED.get()) return;
        float alpha = AspectZoomerConfig.ALPHA.get().floatValue() * opacity;
        if (alpha <= 0 || width <= 0 || height <= 0) return;
        var aspect = ContainerOverlayHandler.firstAspect(stack);
        if (aspect == null) return;
        var pose = graphics.pose();
        pose.pushMatrix();
        try {
            pose.translate(x, y);
            pose.scale(width / 16f, height / 16f);
            ContainerOverlayHandler.draw(graphics, 0, 0, aspect, alpha,
                    AspectZoomerConfig.SCALE.get().floatValue(), AspectZoomerConfig.POSITION.get());
        } finally {
            pose.popMatrix();
        }
    }

    public static void render(GuiGraphicsExtractor graphics, int areaX, int areaY, int areaWidth, int areaHeight, ItemStack stack) {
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
        Matrix3x2fStack pose = graphics.pose();
        pose.pushMatrix();
        pose.translate(x, y);
        pose.scale(size / 16.0F, size / 16.0F);
        AspectTagRenderer.render(graphics, 0, 0, aspect, 0.0F, 0, alpha, false);
        pose.popMatrix();
    }
}
