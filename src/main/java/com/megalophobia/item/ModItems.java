package com.megalophobia.item;

import com.megalophobia.MegalophobiaMod;
import com.megalophobia.item.FlashlightItem;
import com.megalophobia.entity.ModEntities;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.BlockItem;
import com.megalophobia.block.ModBlocks;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, MegalophobiaMod.MOD_ID);

    public static final RegistryObject<Item> WATCHTOWER_BLUEPRINT = ITEMS.register("watchtower_blueprint",
            () -> new WatchtowerBlueprintItem(new Item.Properties()));
    public static final RegistryObject<Item> SURVEILLANCE_COMPUTER = ITEMS.register("surveillance_computer",
            () -> new BlockItem(ModBlocks.SURVEILLANCE_COMPUTER.get(), new Item.Properties()));

    public static final RegistryObject<Item> FLASHLIGHT = ITEMS.register("flashlight",
            () -> new FlashlightItem(new Item.Properties()));
    public static final RegistryObject<Item> FLASHLIGHT_BATTERY = register("flashlight_battery", stack(16));

    // Monster drops and crafting materials
    public static final RegistryObject<Item> ABYSSAL_SHARD = register("abyssal_shard",  stack(64));
    public static final RegistryObject<Item> GIANT_BONE = register("giant_bone", stack(64));
    public static final RegistryObject<Item> LEVIATHAN_SCALE = register("leviathan_scale", stack(64));
    public static final RegistryObject<Item> STATUE_FRAGMENT = register("statue_fragment", stack(64));
    public static final RegistryObject<Item> VOID_ESSENCE = register("void_essence", stack(16));

    // Exploration and survival artifacts
    public static final RegistryObject<Item> HUNTERS_JOURNAL = register("hunters_journal", stack(1));
    public static final RegistryObject<Item> WARDING_CHARM = register("warding_charm", stack(1));
    public static final RegistryObject<Item> ANCIENT_RELIC = register("ancient_relic", stack(1));

    public static final RegistryObject<Item> GIANT_SPAWN_EGG =
            ITEMS.register("giant_of_horizon_spawn_egg",
                    () -> new ForgeSpawnEggItem(ModEntities.GIANT_OF_HORIZON,
                            0x171717, 0x756B60, new Item.Properties()));

    public static final RegistryObject<Item> LEVIATHAN_SPAWN_EGG =
            ITEMS.register("leviathan_spawn_egg",
                    () -> new ForgeSpawnEggItem(ModEntities.LEVIATHAN,
                            0x071D28, 0xD5A64A, new Item.Properties()));

    public static final RegistryObject<Item> STATUE_SPAWN_EGG =
            ITEMS.register("statue_spawn_egg",
                    () -> new ForgeSpawnEggItem(ModEntities.STATUE,
                            0x77736A, 0x292B2B, new Item.Properties()));

    private static Item.Properties stack(int size) {
        return new Item.Properties().stacksTo(size);
    }

    private static RegistryObject<Item> register(String name, Item.Properties properties) {
        return ITEMS.register(name, () -> new Item(properties));
    }

    private ModItems() {}
}
