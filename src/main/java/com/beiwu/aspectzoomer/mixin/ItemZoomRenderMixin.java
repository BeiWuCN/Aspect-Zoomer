package com.beiwu.aspectzoomer.mixin;

import com.beiwu.aspectzoomer.client.ZoomPreviewOverlay;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.Rect2i;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(targets = "mezz.itemzoom.client.RenderHandler")
public abstract class ItemZoomRenderMixin {
    @Inject(method = "renderZoomedStack", at = @At("RETURN"), require = 0)
    private void aspectzoomer$drawAspectOverlay(GuiGraphicsExtractor graphics, ItemStack stack, Rect2i area, Minecraft minecraft,
            CallbackInfoReturnable<Boolean> cir) {
        if (cir.getReturnValueZ()) {
            ZoomPreviewOverlay.render(graphics, area.getX(), area.getY(), area.getWidth(), area.getHeight(), stack);
        }
    }
}
