package com.docepesadelo;

import net.minecraftforge.common.ForgeConfigSpec;

public class Config {
    public static final ForgeConfigSpec SPEC;
    private static final ForgeConfigSpec.IntValue TRANSFORM_CHANCE;
    private static final ForgeConfigSpec.BooleanValue HORROR_EVENTS;
    private static final ForgeConfigSpec.IntValue HORROR_INTERVAL;
    private static final int DEFAULT_TRANSFORM_CHANCE = 1200;
    private static final int DEFAULT_HORROR_INTERVAL = 60;

    static {
        ForgeConfigSpec.Builder builder = new ForgeConfigSpec.Builder();
        builder.push("fofinho");
        TRANSFORM_CHANCE = builder.comment(
                        "One in N chance per tick for a Fofinho to turn into a Pesadelo at night (lower = more often)")
                .defineInRange("transformChance", DEFAULT_TRANSFORM_CHANCE, 20, 24000);
        builder.pop();
        builder.push("horror");
        HORROR_EVENTS = builder.comment("Enable random horror events (whispers, eyes in the dark, footsteps)")
                .define("enabled", true);
        HORROR_INTERVAL = builder.comment("Average seconds between horror event attempts per server")
                .defineInRange("intervalSeconds", DEFAULT_HORROR_INTERVAL, 10, 3600);
        builder.pop();
        SPEC = builder.build();
    }

    public static int transformChance() {
        return SPEC.isLoaded() ? TRANSFORM_CHANCE.get() : DEFAULT_TRANSFORM_CHANCE;
    }

    public static boolean horrorEventsEnabled() {
        return !SPEC.isLoaded() || HORROR_EVENTS.get();
    }

    public static int horrorIntervalTicks() {
        return (SPEC.isLoaded() ? HORROR_INTERVAL.get() : DEFAULT_HORROR_INTERVAL) * 20;
    }
}
