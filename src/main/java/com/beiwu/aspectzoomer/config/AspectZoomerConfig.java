package com.beiwu.aspectzoomer.config;

import net.neoforged.neoforge.common.ModConfigSpec;

public final class AspectZoomerConfig {
    public enum Position { TOP_LEFT, TOP_RIGHT, BOTTOM_LEFT, BOTTOM_RIGHT, CENTER }

    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    public static final ModConfigSpec.BooleanValue ENABLED = BUILDER.define("enabled", true);
    public static final ModConfigSpec.DoubleValue SCALE = BUILDER.defineInRange("scale", 0.5, 0.0625, 1.0);
    public static final ModConfigSpec.DoubleValue ALPHA = BUILDER.defineInRange("alpha", 1.0, 0.0, 1.0);
    public static final ModConfigSpec.EnumValue<Position> POSITION = BUILDER.defineEnum("position", Position.TOP_RIGHT);

    public static final ModConfigSpec SPEC = BUILDER.build();
}
