package com.dividedby0.firstjoincommands;

import java.util.List;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public class FirstJoinCommandHandler {
    private static final String FIRST_JOIN_EXECUTED_KEY = "FirstJoinCommands_Executed";

    public static void init() {
        MinecraftForge.EVENT_BUS.register(FirstJoinCommandHandler.class);
    }

    @SubscribeEvent
    public static void onPlayerLoggedIn(PlayerEvent.PlayerLoggedInEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) {
            return;
        }

        if (!FirstJoinCommandsConfig.ENABLED.get()) {
            return;
        }

        CompoundTag modData = getModData(player);
        if (modData.getBoolean(FIRST_JOIN_EXECUTED_KEY)) {
            return;
        }

        runConfiguredCommands(player);
        modData.putBoolean(FIRST_JOIN_EXECUTED_KEY, true);
    }

    @SubscribeEvent
    public static void onPlayerClone(PlayerEvent.Clone event) {
        CompoundTag originalData = event.getOriginal().getPersistentData().getCompound(Player.PERSISTED_NBT_TAG);
        if (!originalData.isEmpty()) {
            event.getEntity().getPersistentData().put(Player.PERSISTED_NBT_TAG, originalData.copy());
        }
    }

    private static void runConfiguredCommands(ServerPlayer player) {
        executeCommands(player, FirstJoinCommandsConfig.COMMANDS.get());

        if (isNonHostPlayer(player)) {
            executeCommands(player, FirstJoinCommandsConfig.NON_HOST_COMMANDS.get());
        }
    }

    private static void executeCommands(ServerPlayer player, List<? extends String> commands) {
        if (commands.isEmpty()) {
            return;
        }

        for (String rawCommand : commands) {
            String command = formatCommand(rawCommand, player);
            if (command.isBlank()) {
                continue;
            }

            String normalized = command.startsWith("/") ? command.substring(1) : command;
            player.server.getCommands().performPrefixedCommand(
                player.server.createCommandSourceStack().withSuppressedOutput().withPermission(4),
                normalized
            );
        }
    }

    private static boolean isNonHostPlayer(ServerPlayer player) {
        return !player.server.isSingleplayerOwner(player.getGameProfile());
    }

    private static String formatCommand(String commandTemplate, ServerPlayer player) {
        if (commandTemplate == null) {
            return "";
        }

        return commandTemplate
            .replace("<player>", player.getGameProfile().getName())
            .replace("<uuid>", player.getStringUUID())
            .trim();
    }

    private static CompoundTag getModData(Player player) {
        CompoundTag persisted = player.getPersistentData().getCompound(Player.PERSISTED_NBT_TAG);
        player.getPersistentData().put(Player.PERSISTED_NBT_TAG, persisted);
        return persisted;
    }
}
