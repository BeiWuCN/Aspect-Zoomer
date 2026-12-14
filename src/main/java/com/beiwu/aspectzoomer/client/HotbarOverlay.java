package com.beiwu.aspectzoomer.client;

import com.beiwu.aspectzoomer.AspectZoomer;
import com.beiwu.aspectzoomer.config.AspectZoomerConfig;
import com.beiwu.aspectzoomer.config.AspectZoomerConfig.Position;
import com.leclowndu93150.thaumaturge.api.aspect.IAspect;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.GameType;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterGuiLayersEvent;
import net.neoforged.neoforge.client.gui.VanillaGuiLayers;

@EventBusSubscriber(modid = AspectZoomer.MODID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class HotbarOverlay {
    private static final ResourceLocation LAYER_ID = ResourceLocation.fromNamespaceAndPath(AspectZoomer.MODID, "hotbar_aspects");

    @SubscribeEvent
    public static void onRegister(RegisterGuiLayersEvent event) {
        event.registerAbove(VanillaGuiLayers.HOTBAR, LAYER_ID, HotbarOverlay::render);
    }

    private static void render(GuiGraphics graphics, DeltaTracker delta) {
        float alpha = AspectZoomerConfig.ALPHA.get().floatValue();
        Minecraft minecraft = Minecraft.getInstance();
        Player player = minecraft.player;
        if (!AspectZoomerConfig.ENABLED.get() || alpha <= 0.0F || player == null
                || minecraft.options.hideGui || minecraft.gameMode.getPlayerMode() == GameType.SPECTATOR) return;
        float scale = AspectZoomerConfig.SCALE.get().floatValue();
        Position position = AspectZoomerConfig.POSITION.get();
        int x = graphics.guiWidth() / 2 - 88;
        int y = graphics.guiHeight() - 19;
        for (int i = 0; i < 9; i++) {
            Holder<IAspect> aspect = ContainerOverlayHandler.firstAspect(player.getInventory().getItem(i));
            if (aspect != null) ContainerOverlayHandler.draw(graphics, x + i * 20, y, aspect, alpha, scale, position);
        }
    }
}
