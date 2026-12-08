package com.enderdevelopment.wasteland;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;

public final class SurvivalEvents {
    private static final Map<UUID, Integer> THIRST = new HashMap<>();

    private SurvivalEvents() {
    }

    public static void init() {
        ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> {
            ServerPlayer player = handler.getPlayer();
            THIRST.putIfAbsent(player.getUUID(), 20);
            player.sendSystemMessage(Component.literal("Wasteland online. Find water, manage hunger, and scavenge smart."));
        });
        ServerTickEvents.END_SERVER_TICK.register(server -> {
            if (server.getTickCount() % 600 != 0) {
                return;
            }
            for (ServerPlayer player : server.getPlayerList().getPlayers()) {
                int thirst = Math.max(0, getThirst(player) - 1);
                THIRST.put(player.getUUID(), thirst);
                if (thirst == 0) {
                    player.hurtServer((net.minecraft.server.level.ServerLevel) player.level(), player.damageSources().starve(), 1.0F);
                    player.sendSystemMessage(Component.literal("You are dehydrated. Drink water immediately."));
                }
            }
        });
        ServerLivingEntityEvents.AFTER_DEATH.register((entity, damageSource) -> {
            if (damageSource.getEntity() instanceof Player player && entity.getType().toString().contains("zombie")) {
                player.sendSystemMessage(Component.literal("Infected down. Search the area for supplies."));
            }
        });
    }

    public static int getThirst(Player player) {
        return THIRST.getOrDefault(player.getUUID(), 20);
    }
}
