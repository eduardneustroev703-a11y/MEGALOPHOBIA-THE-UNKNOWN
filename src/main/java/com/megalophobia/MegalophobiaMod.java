package com.megalophobia;

import com.megalophobia.entity.ModEntities;
import com.megalophobia.ModCreativeTabs;
import com.megalophobia.block.ModBlocks;
import com.megalophobia.item.ModItems;

import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import software.bernie.geckolib.GeckoLib;

@Mod(MegalophobiaMod.MOD_ID)
public class MegalophobiaMod {

    public static final String MOD_ID = "megalophobia";

    public MegalophobiaMod() {
        GeckoLib.initialize();

        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        ModEntities.ENTITY_TYPES.register(bus);
        ModCreativeTabs.TABS.register(bus);
        ModBlocks.BLOCKS.register(bus);
        ModItems.ITEMS.register(bus);

        System.out.println("MEGALOPHOBIA: THE UNKNOWN");
        System.out.println("THE GIANT IS WATCHING YOU.");
    }
}
