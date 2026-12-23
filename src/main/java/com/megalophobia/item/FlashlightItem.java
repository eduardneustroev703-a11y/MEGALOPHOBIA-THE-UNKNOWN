package com.megalophobia.item;

import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class FlashlightItem extends Item {
    public FlashlightItem(Properties properties) {
        super(properties.stacksTo(1));
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        boolean enabled = !stack.getOrCreateTag().getBoolean("LightOn");
        stack.getOrCreateTag().putBoolean("LightOn", enabled);
        player.playSound(SoundEvents.LEVER_CLICK, 0.6F, enabled ? 1.35F : 0.75F);
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide);
    }
}
