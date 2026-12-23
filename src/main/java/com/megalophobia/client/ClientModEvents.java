package com.megalophobia.client;

import com.megalophobia.MegalophobiaMod;
import com.megalophobia.client.renderer.GiantRenderer;
import com.megalophobia.client.renderer.LeviathanRenderer;
import com.megalophobia.client.renderer.StatueRenderer;
import com.megalophobia.entity.ModEntities;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(
        modid = MegalophobiaMod.MOD_ID,
        bus = Mod.EventBusSubscriber.Bus.MOD,
        value = Dist.CLIENT
)
public final class ClientModEvents {
    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModEntities.GIANT_OF_HORIZON.get(), GiantRenderer::new);
        event.registerEntityRenderer(ModEntities.LEVIATHAN.get(), LeviathanRenderer::new);
        event.registerEntityRenderer(ModEntities.STATUE.get(), StatueRenderer::new);
    }

    private ClientModEvents() {}
}
