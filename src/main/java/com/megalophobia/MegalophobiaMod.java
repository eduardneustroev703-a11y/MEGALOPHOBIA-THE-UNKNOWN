package com.megalophobia;

import com.megalophobia.entity.ModEntities;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(MegalophobiaMod.MOD_ID)
public class MegalophobiaMod {

    public static final String MOD_ID = "megalophobia";

    public MegalophobiaMod() {

        IEventBus modEventBus =
                FMLJavaModLoadingContext.get().getModEventBus();

        ModEntities.ENTITY_TYPES.register(modEventBus);

        System.out.println("================================");
        System.out.println(" MEGALOPHOBIA: THE UNKNOWN");
        System.out.println(" GIANT OF THE HORIZON");
        System.out.println("================================");
    }
}
