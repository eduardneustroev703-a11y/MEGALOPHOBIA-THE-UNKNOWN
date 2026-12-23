package com.megalophobia.item;

import com.megalophobia.MegalophobiaMod;
import com.megalophobia.entity.ModEntities;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, MegalophobiaMod.MOD_ID);

    public static final RegistryObject<Item> GIANT_SPAWN_EGG =
            ITEMS.register("giant_of_horizon_spawn_egg",
                    () -> new SpawnEggItem(ModEntities.GIANT_OF_HORIZON.get(),
                            0x171717, 0x756B60, new Item.Properties()));

    public static final RegistryObject<Item> LEVIATHAN_SPAWN_EGG =
            ITEMS.register("leviathan_spawn_egg",
                    () -> new SpawnEggItem(ModEntities.LEVIATHAN.get(),
                            0x071D28, 0xD5A64A, new Item.Properties()));

    public static final RegistryObject<Item> STATUE_SPAWN_EGG =
            ITEMS.register("statue_spawn_egg",
                    () -> new SpawnEggItem(ModEntities.STATUE.get(),
                            0x77736A, 0x292B2B, new Item.Properties()));

    private ModItems() {}
}
