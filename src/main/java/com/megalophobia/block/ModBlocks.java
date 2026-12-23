package com.megalophobia.block;

import com.megalophobia.MegalophobiaMod;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.material.MapColor;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, MegalophobiaMod.MOD_ID);

    public static final RegistryObject<Block> SURVEILLANCE_COMPUTER = BLOCKS.register(
            "surveillance_computer", SurveillanceComputerBlock::new
    );

    public static final RegistryObject<Block> GIANT_FOOTPRINT = BLOCKS.register(
            "giant_footprint",
            () -> new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_BROWN)
                    .strength(0.1F)
                    .noCollission()
                    .noOcclusion()
                    .sound(SoundType.MUD)
                    .pushReaction(net.minecraft.world.level.material.PushReaction.DESTROY))
    );

    private ModBlocks() {}
}
