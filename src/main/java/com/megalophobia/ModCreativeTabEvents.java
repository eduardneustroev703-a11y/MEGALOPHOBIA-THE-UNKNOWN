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
        if (event.getTabKey() == CreativeModeTabs.SPAWN_EGGS) {
            event.accept(ModItems.GIANT_SPAWN_EGG);
            event.accept(ModItems.LEVIATHAN_SPAWN_EGG);
            event.accept(ModItems.STATUE_SPAWN_EGG);
        }
    }

    private ModCreativeTabEvents() {}
}
