package com.megalophobia.event;

import com.megalophobia.MegalophobiaMod;
import com.megalophobia.item.ModItems;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = MegalophobiaMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public final class WorldEvents {
    private static final String STARTER_KIT_TAG = "MegalophobiaStarterKit";

    @SubscribeEvent
    public static void onFirstJoin(PlayerEvent.PlayerLoggedInEvent event) {
        Player player = event.getEntity();
        if (player.level().isClientSide) return;

        CompoundTag data = player.getPersistentData();
        if (data.getBoolean(STARTER_KIT_TAG)) return;

        give(player, new ItemStack(ModItems.FLASHLIGHT.get()));
        give(player, new ItemStack(ModItems.HUNTERS_JOURNAL.get()));
        give(player, new ItemStack(ModItems.WARDING_CHARM.get()));
        give(player, new ItemStack(ModItems.FLASHLIGHT_BATTERY.get(), 4));
        data.putBoolean(STARTER_KIT_TAG, true);
    }

    private static void give(Player player, ItemStack stack) {
        if (!player.getInventory().add(stack)) player.drop(stack, false);
    }

    private WorldEvents() {}
}
