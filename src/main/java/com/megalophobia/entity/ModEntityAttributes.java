package com.megalophobia.entity;

import com.megalophobia.MegalophobiaMod;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(
        modid = MegalophobiaMod.MOD_ID,
        bus = Mod.EventBusSubscriber.Bus.MOD
)
public final class ModEntityAttributes {
    @SubscribeEvent
    public static void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(ModEntities.GIANT_OF_HORIZON.get(), GiantEntity.createAttributes().build());
        event.put(ModEntities.LEVIATHAN.get(), LeviathanEntity.createAttributes().build());
        event.put(ModEntities.STATUE.get(), StatueEntity.createAttributes().build());
    }

    private ModEntityAttributes() {}
}
