package com.enderdevelopment.wasteland;

import com.mojang.brigadier.Command;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;

public final class SurvivalCommands {
    private SurvivalCommands() {
    }

    public static void init() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            dispatcher.register(Commands.literal("scavenge").executes(context -> {
                ServerPlayer player = context.getSource().getPlayerOrException();
                player.getInventory().add(new ItemStack(ModItems.SCRAP, 2));
                player.getInventory().add(new ItemStack(ModItems.AMMO, 4));
                player.getInventory().add(new ItemStack(ModItems.BANDAGE));
                player.sendSystemMessage(Component.literal("Scavenged a useful cache: scrap, ammunition, and a bandage."));
                return Command.SINGLE_SUCCESS;
            }));
            dispatcher.register(Commands.literal("survival").then(Commands.literal("status").executes(context -> {
                ServerPlayer player = context.getSource().getPlayerOrException();
                player.sendSystemMessage(Component.literal("Vitals — hunger: " + player.getFoodData().getFoodLevel()
                        + "/20, thirst: " + SurvivalEvents.getThirst(player) + "/20"));
                return Command.SINGLE_SUCCESS;
            })));
        });
    }
}
