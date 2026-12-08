package com.enderdevelopment.wasteland;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;

public final class ModItems {
    public static final Item SCRAP = register("scrap", new Item.Properties());
    public static final Item BANDAGE = register("bandage", new Item.Properties());
    public static final Item CANNED_FOOD = register("canned_food", new Item.Properties());
    public static final Item WATER_BOTTLE = register("water_bottle", new Item.Properties());
    public static final Item AMMO = register("ammo", new Item.Properties());
    public static final Item MACHETE = register("machete", new Item.Properties());

    private ModItems() {
    }

    private static Item register(String name, Item.Properties properties) {
        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM,
                Identifier.fromNamespaceAndPath(WastelandMod.MOD_ID, name));
        return Registry.register(BuiltInRegistries.ITEM, key, new Item(properties.setId(key)));
    }

    public static void init() {
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS).register(output -> {
            output.accept(SCRAP);
            output.accept(BANDAGE);
            output.accept(CANNED_FOOD);
            output.accept(WATER_BOTTLE);
            output.accept(AMMO);
            output.accept(MACHETE);
        });
    }
}
