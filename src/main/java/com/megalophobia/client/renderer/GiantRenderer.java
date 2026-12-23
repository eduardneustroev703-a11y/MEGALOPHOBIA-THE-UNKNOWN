package com.megalophobia.client.renderer;

import com.megalophobia.client.model.GiantModel;
import com.megalophobia.entity.GiantEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class GiantRenderer extends GeoEntityRenderer<GiantEntity> {
    public GiantRenderer(EntityRendererProvider.Context context) {
        super(context, new GiantModel());
        this.withScale(4.5F, 4.5F);
        this.shadowRadius = 3.0F;
    }
}
