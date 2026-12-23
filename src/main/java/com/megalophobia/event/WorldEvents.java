package com.megalophobia.event;

import com.megalophobia.MegalophobiaMod;
import com.megalophobia.item.FlashlightItem;
import com.megalophobia.item.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LightBlock;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = MegalophobiaMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public final class WorldEvents {
    private static final String STARTER_KIT_TAG = "MegalophobiaStarterKit";
    private static final String FLASHLIGHT_POS_TAG = "MegalophobiaFlashlightPos";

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

    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END || event.player.level().isClientSide) return;

        Player player = event.player;
        ItemStack main = player.getMainHandItem();
        ItemStack off = player.getOffhandItem();
        boolean active = isActive(main) || isActive(off);

        CompoundTag data = player.getPersistentData();
        BlockPos oldPos = data.contains(FLASHLIGHT_POS_TAG)
                ? BlockPos.of(data.getLong(FLASHLIGHT_POS_TAG)) : null;

        if (!active) {
            removeLight(player, oldPos);
            data.remove(FLASHLIGHT_POS_TAG);
            return;
        }

        BlockPos target = BlockPos.containing(player.getX(), player.getEyeY() - 0.15D, player.getZ());
        if (target.equals(oldPos)) return;

        removeLight(player, oldPos);
        if (player.level().isEmptyBlock(target)) {
            player.level().setBlock(target,
                    Blocks.LIGHT.defaultBlockState().setValue(LightBlock.LEVEL, 15), 3);
            data.putLong(FLASHLIGHT_POS_TAG, target.asLong());
        } else {
            data.remove(FLASHLIGHT_POS_TAG);
        }
    }

    @SubscribeEvent
    public static void onLogout(PlayerEvent.PlayerLoggedOutEvent event) {
        Player player = event.getEntity();
        if (player.level().isClientSide) return;
        CompoundTag data = player.getPersistentData();
        if (data.contains(FLASHLIGHT_POS_TAG)) {
            removeLight(player, BlockPos.of(data.getLong(FLASHLIGHT_POS_TAG)));
            data.remove(FLASHLIGHT_POS_TAG);
        }
    }

    private static boolean isActive(ItemStack stack) {
        return stack.getItem() instanceof FlashlightItem
                && stack.getOrCreateTag().getBoolean("LightOn");
    }

    private static void removeLight(Player player, BlockPos pos) {
        if (pos != null && player.level().getBlockState(pos).is(Blocks.LIGHT)) {
            player.level().setBlock(pos, Blocks.AIR.defaultBlockState(), 3);
        }
    }

    private static void give(Player player, ItemStack stack) {
        if (!player.getInventory().add(stack)) player.drop(stack, false);
    }

    private WorldEvents() {}
}
