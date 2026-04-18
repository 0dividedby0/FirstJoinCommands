package com.dividedby0.firstjoincommands;

import java.util.List;
import net.minecraftforge.common.ForgeConfigSpec;

public class FirstJoinCommandsConfig {
    public static final ForgeConfigSpec SPEC;
    public static final ForgeConfigSpec.BooleanValue ENABLED;
    public static final ForgeConfigSpec.ConfigValue<List<? extends String>> COMMANDS;
    public static final ForgeConfigSpec.ConfigValue<List<? extends String>> NON_HOST_COMMANDS;

    static {
        ForgeConfigSpec.Builder builder = new ForgeConfigSpec.Builder();

        builder.push("first_join");

        ENABLED = builder
            .comment("Whether first-join commands should run for new players.")
            .define("enabled", true);

        COMMANDS = builder
            .comment(
                "Commands to execute once for each player's first world login.",
                "Supports placeholders: <player>, <uuid>",
                "Leading slash is optional."
            )
            .defineListAllowEmpty(
                List.of("commands"),
                List.of("starterkit give <player> default"),
                value -> value instanceof String
            );

        NON_HOST_COMMANDS = builder
            .comment(
                "Commands to execute only for non-host players on first login.",
                "In singleplayer/LAN, the world host is skipped.",
                "On dedicated servers, all players count as non-host.",
                "Supports placeholders: <player>, <uuid>",
                "Leading slash is optional."
            )
            .defineListAllowEmpty(
                List.of("nonHostCommands"),
                List.of(),
                value -> value instanceof String
            );

        builder.pop();

        SPEC = builder.build();
    }

    private FirstJoinCommandsConfig() {
    }
}
