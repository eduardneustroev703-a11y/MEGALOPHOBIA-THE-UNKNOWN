package com.megalophobia;

import com.megalophobia.item.ModItems;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(
        modid = MegalophobiaMod.MOD_ID,
        bus = Mod.EventBusSubscriber.Bus.MOD
)
public final class ModCreativeTabEvents {
    @SubscribeEvent
    public static void addItems(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey().equals(CreativeModeTabs.SPAWN_EGGS)) {
            event.accept(ModItems.GIANT_SPAWN_EGG);
            event.accept(ModItems.LEVIATHAN_SPAWN_EGG);
            event.accept(ModItems.STATUE_SPAWN_EGG);
        }

        if (event.getTabKey().equals(CreativeModeTabs.INGREDIENTS)) {
            event.accept(ModItems.WATCHTOWER_BLUEPRINT);
            event.accept(ModItems.SURVEILLANCE_COMPUTER);
            event.accept(ModItems.FLASHLIGHT);
            event.accept(ModItems.FLASHLIGHT_BATTERY);
            event.accept(ModItems.ABYSSAL_SHARD);
            event.accept(ModItems.GIANT_BONE);
            event.accept(ModItems.LEVIATHAN_SCALE);
            event.accept(ModItems.STATUE_FRAGMENT);
            event.accept(ModItems.VOID_ESSENCE);
            event.accept(ModItems.HUNTERS_JOURNAL);
            event.accept(ModItems.WARDING_CHARM);
            event.accept(ModItems.ANCIENT_RELIC);
        }
    }

    private ModCreativeTabEvents() {}
}
