package com.megalophobia.block;

import com.megalophobia.entity.GiantEntity;
import com.megalophobia.entity.LeviathanEntity;
import com.megalophobia.entity.StatueEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.phys.BlockHitResult;

public class SurveillanceComputerBlock extends Block {
    public SurveillanceComputerBlock() {
        super(BlockBehaviour.Properties.of().strength(3.0F).noOcclusion());
    }

    @Override
    public InteractionResult use(BlockState state, Level level, BlockPos pos,
                                 Player player, InteractionHand hand, BlockHitResult hit) {
        if (!level.isClientSide) {
            int giants = level.getEntitiesOfClass(GiantEntity.class,
                    player.getBoundingBox().inflate(256)).size();
            int leviathans = level.getEntitiesOfClass(LeviathanEntity.class,
                    player.getBoundingBox().inflate(256)).size();
            int statues = level.getEntitiesOfClass(StatueEntity.class,
                    player.getBoundingBox().inflate(128)).size();

            player.displayClientMessage(Component.literal("§8[ SURVEILLANCE TERMINAL ]"), false);
            player.displayClientMessage(Component.literal("§7AREA SCAN: §aCOMPLETE"), false);
            player.displayClientMessage(Component.literal("§cGIANT SIGNATURES: §f" + giants), false);
            player.displayClientMessage(Component.literal("§3LEVIATHAN SIGNATURES: §f" + leviathans), false);
            player.displayClientMessage(Component.literal("§6STATUE SIGNATURES: §f" + statues), false);
            player.displayClientMessage(Component.literal("§7RANGE: 256 blocks  |  STAY ALERT"), false);
        }
        return InteractionResult.sidedSuccess(level.isClientSide);
    }
}
