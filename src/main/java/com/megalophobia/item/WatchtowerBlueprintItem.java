package com.megalophobia.item;

import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;

public class WatchtowerBlueprintItem extends Item {
    public WatchtowerBlueprintItem(Properties properties) {
        super(properties.stacksTo(1));
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        if (level.isClientSide) return InteractionResult.SUCCESS;

        BlockPos base = context.getClickedPos().relative(context.getClickedFace()).above();
        if (!level.getBlockState(base).canBeReplaced()) return InteractionResult.FAIL;

        // A 5x5, 12-block-tall lookout tower with an enclosed observation deck.
        for (int y = 0; y <= 11; y++) {
            for (int x = -2; x <= 2; x++) {
                for (int z = -2; z <= 2; z++) {
                    BlockPos p = base.offset(x, y, z);
                    boolean corner = Math.abs(x) == 2 && Math.abs(z) == 2;
                    boolean floor = y == 0 || y == 8 || y == 11;
                    boolean wall = (Math.abs(x) == 2 || Math.abs(z) == 2) && y > 0;
                    if (floor) {
                        level.setBlock(p, Blocks.SPRUCE_PLANKS.defaultBlockState(), 3);
                    } else if (corner && y < 9) {
                        level.setBlock(p, Blocks.SPRUCE_LOG.defaultBlockState(), 3);
                    } else if (wall && y >= 9 && y <= 10) {
                        level.setBlock(p, Blocks.GLASS_PANE.defaultBlockState(), 3);
                    } else if (wall && y < 8 && x == -2 && z == 0) {
                        level.setBlock(p, Blocks.LADDER.defaultBlockState()
                                .setValue(net.minecraft.world.level.block.LadderBlock.FACING,
                                        net.minecraft.core.Direction.SOUTH), 3);
                    }
                }
            }
        }

        // Access ladder, roof trim, lights, and the surveillance terminal.
        for (int y = 1; y < 8; y++) {
            BlockPos ladder = base.offset(0, y, 2);
            level.setBlock(ladder, Blocks.LADDER.defaultBlockState()
                    .setValue(net.minecraft.world.level.block.LadderBlock.FACING,
                            net.minecraft.core.Direction.NORTH), 3);
        }
        for (int x = -2; x <= 2; x++) {
            for (int z = -2; z <= 2; z++) {
                if (Math.abs(x) == 2 || Math.abs(z) == 2) {
                    level.setBlock(base.offset(x, 12, z), Blocks.DARK_OAK_SLAB.defaultBlockState(), 3);
                }
            }
        }
        level.setBlock(base.offset(0, 9, 0),
                com.megalophobia.block.ModBlocks.SURVEILLANCE_COMPUTER.get().defaultBlockState(), 3);
        level.setBlock(base.offset(-1, 9, -1), Blocks.LANTERN.defaultBlockState(), 3);
        level.setBlock(base.offset(1, 9, -1), Blocks.LANTERN.defaultBlockState(), 3);

        if (!context.getPlayer().getAbilities().instabuild) {
            context.getItemInHand().shrink(1);
        }
        return InteractionResult.CONSUME;
    }
}
