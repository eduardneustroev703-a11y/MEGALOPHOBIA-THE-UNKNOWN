package com.megalophobia.client.renderer;

import com.megalophobia.client.model.StatueModel;
import com.megalophobia.entity.StatueEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class StatueRenderer extends GeoEntityRenderer<StatueEntity> {
    public StatueRenderer(EntityRendererProvider.Context context) {
        super(context, new StatueModel());
        this.withScale(1.05F, 1.4F);
        this.shadowRadius = 0.7F;
    }
}
