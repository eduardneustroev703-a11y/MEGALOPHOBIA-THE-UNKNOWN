package com.megalophobia.client.model;

import com.megalophobia.MegalophobiaMod;
import com.megalophobia.entity.StatueEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class StatueModel extends GeoModel<StatueEntity> {
    @Override
    public ResourceLocation getModelResource(StatueEntity entity) {
        return new ResourceLocation(MegalophobiaMod.MOD_ID, "geo/statue.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(StatueEntity entity) {
        return new ResourceLocation(MegalophobiaMod.MOD_ID, "textures/entity/statue.png");
    }

    @Override
    public ResourceLocation getAnimationResource(StatueEntity entity) {
        return new ResourceLocation(MegalophobiaMod.MOD_ID, "animations/statue.animation.json");
    }
}
