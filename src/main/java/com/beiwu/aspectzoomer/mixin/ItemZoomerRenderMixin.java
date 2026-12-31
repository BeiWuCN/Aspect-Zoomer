package com.beiwu.aspectzoomer.mixin;

import com.beiwu.aspectzoomer.client.ZoomPreviewOverlay;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(targets = "com.imeetake.itemzoomer.render.ZoomedItemRenderer")
public abstract class ItemZoomerRenderMixin {
    @Inject(method = "renderItemContent", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/gui/GuiGraphics;renderItem(Lnet/minecraft/world/item/ItemStack;II)V"), require = 0)
    private static void aspectzoomer$alignPreview(GuiGraphics graphics, Minecraft minecraft, ItemStack stack,
            float itemX, float itemY, int itemSize, float scale, float rotation, CallbackInfo ci) {
        if (rotation != 0 || scale != 1) return;
        var id = BuiltInRegistries.ITEM.getKey(stack.getItem());
        if (!id.getNamespace().equals("thaumaturge")
                || !(id.getPath().equals("phial") || id.getPath().equals("essentia_crystal"))) return;

        // Half-pixel edges can sample the neighboring atlas sprite at high zoom.
        var window = minecraft.getWindow();
        float sx = (float) window.getWidth() / window.getGuiScaledWidth();
        float sy = (float) window.getHeight() / window.getGuiScaledHeight();
        var pose = graphics.pose().last().pose();
        float x = pose.m30();
        float y = pose.m31();
        pose.m30(Math.round(x * sx) / sx).m31(Math.round(y * sy) / sy);
        pose.m00((Math.round((x + itemSize) * sx) / sx - pose.m30()) / 16f);
        pose.m11((Math.round((y + itemSize) * sy) / sy - pose.m31()) / 16f);
    }

    @Inject(method = "renderItemContent", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/gui/GuiGraphics;renderItem(Lnet/minecraft/world/item/ItemStack;II)V",
            shift = At.Shift.AFTER), require = 0)
    private static void aspectzoomer$drawAspectOverlay(GuiGraphics graphics, Minecraft minecraft, ItemStack stack,
            float itemX, float itemY, int itemSize, float scale, float rotation, CallbackInfo ci) {
        ZoomPreviewOverlay.renderOnItem(graphics, stack);
    }
}
