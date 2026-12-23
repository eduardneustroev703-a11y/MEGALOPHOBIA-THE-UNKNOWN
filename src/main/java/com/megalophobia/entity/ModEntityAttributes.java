package com.megalophobia.entity;

import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import com.megalophobia.MegalophobiaMod;

@Mod.EventBusSubscriber(
    modid = MegalophobiaMod.MOD_ID,
    bus = Mod.EventBusSubscriber.Bus.MOD
)
public class ModEntityAttributes {

    @SubscribeEvent
    public static void registerAttributes(
            EntityAttributeCreationEvent event) {

        event.put(
            ModEntities.GIANT_OF_HORIZON.get(),
            GiantEntity.createAttributes().build()
        );
    }
}
