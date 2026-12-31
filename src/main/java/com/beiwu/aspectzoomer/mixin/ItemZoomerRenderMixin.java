package com.beiwu.aspectzoomer.mixin;

import com.beiwu.aspectzoomer.client.ZoomPreviewOverlay;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(targets = "com.imeetake.itemzoomer.render.ZoomedItemRenderer")
public abstract class ItemZoomerRenderMixin {
    @Inject(method = "renderItemCount(Lnet/minecraft/client/gui/GuiGraphicsExtractor;Lnet/minecraft/client/Minecraft;Lnet/minecraft/world/item/ItemStack;FFFFF)V", at = @At("HEAD"), require = 0)
    private static void aspectzoomer$drawAspectOverlay(GuiGraphicsExtractor graphics, Minecraft minecraft, ItemStack stack,
            float x, float y, float width, float height, float alpha, CallbackInfo ci) {
        ZoomPreviewOverlay.renderOnItem(graphics, stack, x, y, width, height, alpha);
    }
}
