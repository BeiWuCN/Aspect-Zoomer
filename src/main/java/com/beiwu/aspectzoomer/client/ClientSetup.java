package com.beiwu.aspectzoomer.client;

import com.beiwu.aspectzoomer.AspectZoomer;
import com.beiwu.aspectzoomer.config.AspectZoomerConfig;
import com.electronwill.nightconfig.toml.TomlParser;
import java.nio.file.Files;
import java.nio.file.Path;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.loading.FMLPaths;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.neoforged.neoforge.common.NeoForge;

public final class ClientSetup {
    private static final Path CONFIG_FILE = FMLPaths.CONFIGDIR.get().resolve(AspectZoomer.MODID + "-client.toml");
    private static long lastModified = -1L, lastSize = -1L;
    private static int ticks;

    public static void register(ModContainer container) {
        container.registerExtensionPoint(IConfigScreenFactory.class, (modContainer, parent) -> new ConfigurationScreen(modContainer, parent));
        NeoForge.EVENT_BUS.addListener(ClientTickEvent.Post.class, event -> tick());
    }

    private static void tick() {
        if (++ticks < 20) return;
        ticks = 0;
        try {
            if (!Files.isRegularFile(CONFIG_FILE)) return;
            long modified = Files.getLastModifiedTime(CONFIG_FILE).toMillis(), size = Files.size(CONFIG_FILE);
            if (modified == lastModified && size == lastSize) return;
            try (var reader = Files.newBufferedReader(CONFIG_FILE)) {
                var parsed = new TomlParser().parse(reader);
                AspectZoomerConfig.SPEC.correct(parsed);
                lastModified = modified;
                lastSize = size;
                AspectZoomerConfig.ENABLED.set(parsed.get("enabled"));
                AspectZoomerConfig.SCALE.set(parsed.<Number>get("scale").doubleValue());
                AspectZoomerConfig.ALPHA.set(parsed.<Number>get("alpha").doubleValue());
                AspectZoomerConfig.POSITION.set(parsed.getEnumOrElse("position", AspectZoomerConfig.POSITION.getDefault()));
            }
        } catch (Exception ignored) {}
    }
}
