package com.beiwu.aspectzoomer;

import com.beiwu.aspectzoomer.client.ClientSetup;
import com.beiwu.aspectzoomer.config.AspectZoomerConfig;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.loading.FMLEnvironment;

@Mod(AspectZoomer.MODID)
public final class AspectZoomer {
    public static final String MODID = "aspect_zoomer";

    public AspectZoomer(IEventBus modEventBus, ModContainer modContainer) {
        modContainer.registerConfig(ModConfig.Type.CLIENT, AspectZoomerConfig.SPEC);
        if (FMLEnvironment.getDist() == Dist.CLIENT) ClientSetup.register(modContainer);
    }
}
