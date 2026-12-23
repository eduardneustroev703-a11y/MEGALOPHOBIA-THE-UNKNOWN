package com.megalophobia.client.model;

import com.megalophobia.MegalophobiaMod;
import com.megalophobia.entity.GiantEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class GiantModel extends GeoModel<GiantEntity> {
    @Override
    public ResourceLocation getModelResource(GiantEntity entity) {
        return new ResourceLocation(MegalophobiaMod.MOD_ID, "geo/giant_of_horizon.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(GiantEntity entity) {
        return new ResourceLocation(MegalophobiaMod.MOD_ID, "textures/entity/giant_of_horizon.png");
    }

    @Override
    public ResourceLocation getAnimationResource(GiantEntity entity) {
        return new ResourceLocation(MegalophobiaMod.MOD_ID, "animations/giant_of_horizon.animation.json");
    }
}
