package com.beiwu.aspectzoomer.client;

import com.beiwu.aspectzoomer.AspectZoomer;
import com.beiwu.aspectzoomer.config.AspectZoomerConfig;
import com.beiwu.aspectzoomer.config.AspectZoomerConfig.Position;
import com.leclowndu93150.thaumaturge.api.aspect.AspectInstance;
import com.leclowndu93150.thaumaturge.api.aspect.AspectList;
import com.leclowndu93150.thaumaturge.api.aspect.IAspect;
import com.leclowndu93150.thaumaturge.api.essentia.EssentiaCapabilities;
import com.leclowndu93150.thaumaturge.api.essentia.EssentiaList;
import com.leclowndu93150.thaumaturge.api.essentia.IItemEssentia;
import com.leclowndu93150.thaumaturge.client.render.aspect.AspectTagRenderer;
import com.leclowndu93150.thaumaturge.registry.TTDataComponents;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.core.Holder;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.inventory.Slot;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ContainerScreenEvent;

@EventBusSubscriber(modid = AspectZoomer.MODID, value = Dist.CLIENT)
public final class ContainerOverlayHandler {
    private static final int SLOT_SIZE = 16;
    private static final float ICON_Z = 300.0F;

    @SubscribeEvent
    public static void onForeground(ContainerScreenEvent.Render.Foreground event) {
        float alpha = AspectZoomerConfig.ALPHA.get().floatValue();
        if (!AspectZoomerConfig.ENABLED.get() || alpha <= 0.0F) return;
        float scale = AspectZoomerConfig.SCALE.get().floatValue();
        Position position = AspectZoomerConfig.POSITION.get();
        GuiGraphics graphics = event.getGuiGraphics();

        for (Slot slot : event.getContainerScreen().getMenu().slots) {
            if (!slot.isActive()) continue;
            Holder<IAspect> aspect = firstAspect(slot.getItem());
            if (aspect != null) draw(graphics, slot.x, slot.y, aspect, alpha, scale, position);
        }
    }

    static void draw(GuiGraphics graphics, int x, int y, Holder<IAspect> aspect, float alpha, float scale, Position position) {
        int size = Math.max(1, Math.round(SLOT_SIZE * scale));
        float factor = size / 16.0F;
        PoseStack pose = graphics.pose();
        pose.pushPose();
        pose.translate(x + offsetX(position, size), y + offsetY(position, size), ICON_Z);
        pose.scale(factor, factor, 1.0F);
        AspectTagRenderer.render(graphics, 0, 0, aspect, 0.0F, 0, alpha, false);
        pose.popPose();
    }

    private static int offsetX(Position position, int size) {
        return switch (position) {
            case TOP_LEFT, BOTTOM_LEFT -> 0;
            case TOP_RIGHT, BOTTOM_RIGHT -> SLOT_SIZE - size;
            case CENTER -> (SLOT_SIZE - size) / 2;
        };
    }

    private static int offsetY(Position position, int size) {
        return switch (position) {
            case TOP_LEFT, TOP_RIGHT -> 0;
            case BOTTOM_LEFT, BOTTOM_RIGHT -> SLOT_SIZE - size;
            case CENTER -> (SLOT_SIZE - size) / 2;
        };
    }

    static Holder<IAspect> firstAspect(ItemStack stack) {
        if (stack == null || stack.isEmpty()) return null;
        IItemEssentia container = stack.getCapability(EssentiaCapabilities.CONTAINER);
        if (container != null) {
            if (!container.countsTowardItemAspects()) return null;
            Holder<IAspect> aspect = firstAspect(container.getAspects());
            if (aspect != null) return aspect;
        }
        EssentiaList contents = stack.get(TTDataComponents.ESSENTIA_CONTENTS.get());
        return contents == null ? null : firstAspect(contents.contents());
    }

    private static Holder<IAspect> firstAspect(AspectList aspects) {
        if (aspects == null) return null;
        for (AspectInstance instance : aspects.entries())
            if (instance != null && instance.aspect() != null) return instance.aspect();
        return null;
    }
}
