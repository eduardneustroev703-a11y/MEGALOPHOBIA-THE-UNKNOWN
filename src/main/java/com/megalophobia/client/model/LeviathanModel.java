package com.megalophobia.client.model;

import com.megalophobia.MegalophobiaMod;
import com.megalophobia.entity.LeviathanEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class LeviathanModel extends GeoModel<LeviathanEntity> {
    @Override
    public ResourceLocation getModelResource(LeviathanEntity entity) {
        return new ResourceLocation(MegalophobiaMod.MOD_ID, "geo/leviathan.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(LeviathanEntity entity) {
        return new ResourceLocation(MegalophobiaMod.MOD_ID, "textures/entity/leviathan.png");
    }

    @Override
    public ResourceLocation getAnimationResource(LeviathanEntity entity) {
        return new ResourceLocation(MegalophobiaMod.MOD_ID, "animations/leviathan.animation.json");
    }
}
