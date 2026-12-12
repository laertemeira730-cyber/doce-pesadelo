package com.docepesadelo;

import net.minecraftforge.common.ForgeConfigSpec;

public class Config {
    public static final ForgeConfigSpec SPEC;
    private static final ForgeConfigSpec.IntValue TRANSFORM_CHANCE;
    private static final int DEFAULT_TRANSFORM_CHANCE = 1200;

    static {
        ForgeConfigSpec.Builder builder = new ForgeConfigSpec.Builder();
        builder.push("fofinho");
        TRANSFORM_CHANCE = builder.comment(
                        "One in N chance per tick for a Fofinho to turn into a Pesadelo at night (lower = more often)")
                .defineInRange("transformChance", DEFAULT_TRANSFORM_CHANCE, 20, 24000);
        builder.pop();
        SPEC = builder.build();
    }

    public static int transformChance() {
        return SPEC.isLoaded() ? TRANSFORM_CHANCE.get() : DEFAULT_TRANSFORM_CHANCE;
    }
}
